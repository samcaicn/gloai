/* dex 资源 ID 精确重映射（指令级）：只替换 code_item.insns 区域内的 32 位字面量。
 *
 * 与 dexremap.c 的暴力全文件扫描不同，本工具先解析 class_def/class_data 拿到全部
 * code_item 偏移，只在每个 code_item 的 insns 字节范围内做 4 字节替换，
 * 因此不会破坏 encoded_catch_handlers、encoded_array、注解等指令区外的数据。
 *
 * 用法: dexremap2 <map_file> <in.dex> <out.dex>     map 每行: old_hex8 new_hex8
 */
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <stdint.h>

#define HSIZE (1 << 17)
static uint32_t HK[HSIZE], HV[HSIZE];
static unsigned char HUSED[HSIZE];

static uint32_t rd32(const unsigned char *p) {
    return (uint32_t)p[0] | ((uint32_t)p[1] << 8) | ((uint32_t)p[2] << 16) | ((uint32_t)p[3] << 24);
}
static void wr32(unsigned char *p, uint32_t v) {
    p[0] = v & 0xff; p[1] = (v >> 8) & 0xff; p[2] = (v >> 16) & 0xff; p[3] = (v >> 24) & 0xff;
}
static uint16_t rd16(const unsigned char *p) {
    return (uint16_t)(p[0] | (p[1] << 8));
}
static uint32_t adler32_of(const unsigned char *p, size_t n) {
    uint32_t a = 1, b = 0;
    for (size_t i = 0; i < n; i++) { a = (a + p[i]) % 65521; b = (b + a) % 65521; }
    return (b << 16) | a;
}

typedef struct { uint32_t h[5]; } sha1_ctx;
static uint32_t rol(uint32_t x, int n) { return (x << n) | (x >> (32 - n)); }
static void sha1_block(sha1_ctx *c, const unsigned char *p) {
    static const uint32_t K[4] = {0x5A827999, 0x6ED9EBA1, 0x8F1BBCDC, 0xCA62C1D6};
    uint32_t w[80];
    for (int i = 0; i < 16; i++)
        w[i] = ((uint32_t)p[i*4] << 24) | ((uint32_t)p[i*4+1] << 16) | ((uint32_t)p[i*4+2] << 8) | p[i*4+3];
    for (int i = 16; i < 80; i++) w[i] = rol(w[i-3] ^ w[i-8] ^ w[i-14] ^ w[i-16], 1);
    uint32_t a=c->h[0], b=c->h[1], cc=c->h[2], d=c->h[3], e=c->h[4];
    for (int i = 0; i < 80; i++) {
        uint32_t f, k;
        if (i < 20)      { f=(b&cc)|(~b&d);          k=K[0]; }
        else if (i < 40) { f=b^cc^d;                k=K[1]; }
        else if (i < 60) { f=(b&cc)|(b&d)|(cc&d);   k=K[2]; }
        else             { f=b^cc^d;                k=K[3]; }
        uint32_t t = rol(a,5)+f+e+k+w[i];
        e=d; d=cc; cc=rol(b,30); b=a; a=t;
    }
    c->h[0]+=a; c->h[1]+=b; c->h[2]+=cc; c->h[3]+=d; c->h[4]+=e;
}
static void sha1_compute(const unsigned char *data, size_t n, unsigned char out[20]) {
    sha1_ctx c = {{0x67452301,0xEFCDAB89,0x98BADCFE,0x10325476,0xC3D2E1F0}};
    size_t off = 0;
    while (off + 64 <= n) { sha1_block(&c, data+off); off += 64; }
    unsigned char last[128];
    size_t rem = n - off;
    memcpy(last, data+off, rem);
    last[rem] = 0x80;
    size_t padlen = (rem < 56) ? (56 - rem) : (120 - rem);
    memset(last+rem+1, 0, padlen-1);
    uint64_t bits = (uint64_t)n * 8;
    for (int i = 0; i < 8; i++) last[rem+padlen+i] = (bits >> (56 - i*8)) & 0xff;
    size_t total = rem + padlen + 8;
    for (size_t i = 0; i < total; i += 64) sha1_block(&c, last+i);
    for (int i = 0; i < 5; i++) {
        out[i*4]=(c.h[i]>>24)&0xff; out[i*4+1]=(c.h[i]>>16)&0xff;
        out[i*4+2]=(c.h[i]>>8)&0xff; out[i*4+3]=c.h[i]&0xff;
    }
}

static void hinsert(uint32_t k, uint32_t v) {
    uint32_t i = (k * 2654435761u) & (HSIZE - 1);
    while (HUSED[i]) i = (i + 1) & (HSIZE - 1);
    HUSED[i]=1; HK[i]=k; HV[i]=v;
}
static int hfind(uint32_t k, uint32_t *v) {
    uint32_t i = (k * 2654435761u) & (HSIZE - 1);
    while (HUSED[i]) {
        if (HK[i]==k) { *v=HV[i]; return 1; }
        i = (i + 1) & (HSIZE - 1);
    }
    return 0;
}

/* uleb128，越界返回 -1 */
static long ureb(const unsigned char *b, long sz, long off, uint32_t *out) {
    long r = 0, s = 0, n = 0;
    while (n < 5) {
        if (off >= sz) return -1;
        unsigned x = b[off++];
        r |= (long)(x & 0x7f) << s;
        if (!(x & 0x80)) { *out = (uint32_t)r; return off; }
        s += 7; n++;
    }
    return -1;
}

int main(int argc, char **argv) {
    if (argc < 4) { fprintf(stderr, "usage: %s map in out\n", argv[0]); return 2; }
    FILE *mf = fopen(argv[1], "r");
    if (!mf) { perror("map"); return 2; }
    char line[128];
    int np = 0;
    while (fgets(line, sizeof(line), mf)) {
        unsigned o, n;
        if (sscanf(line, "%x %x", &o, &n) == 2 && o != n) { hinsert(o, n); np++; }
    }
    fclose(mf);

    FILE *f = fopen(argv[2], "rb");
    if (!f) { perror("in"); return 2; }
    fseek(f, 0, SEEK_END); long sz = ftell(f); fseek(f, 0, SEEK_SET);
    unsigned char *buf = malloc(sz);
    if (!buf || fread(buf, 1, sz, f) != (size_t)sz) { fprintf(stderr, "read fail\n"); return 2; }
    fclose(f);

    uint32_t class_defs_size = rd32(buf + 0x60), class_defs_off = rd32(buf + 0x64);
    long hits = 0, items = 0;

    for (uint32_t ci = 0; ci < class_defs_size; ci++) {
        long base = (long)class_defs_off + (long)ci * 32;
        if (base + 32 > sz) break;
        uint32_t cdo = rd32(buf + base + 24);
        if (!cdo) continue;
        uint32_t sn, in, dn, vn, v;
        long p = ureb(buf, sz, cdo, &sn);            if (p < 0) continue;
        p = ureb(buf, sz, p, &in);                   if (p < 0) continue;
        p = ureb(buf, sz, p, &dn);                   if (p < 0) continue;
        p = ureb(buf, sz, p, &vn);                   if (p < 0) continue;
        if (sn + in > 200000 || dn + vn > 200000) continue;
        for (uint32_t k = 0; k < sn + in; k++) {     /* 字段：idx_diff + access */
            p = ureb(buf, sz, p, &v); if (p < 0) break;
            p = ureb(buf, sz, p, &v); if (p < 0) break;
        }
        for (uint32_t gi = 0; gi < 2; gi++) {
            uint32_t cnt = gi ? vn : dn;
            long last = 0;
            for (uint32_t k = 0; k < cnt; k++) {
                p = ureb(buf, sz, p, &v); if (p < 0) break;
                last += (long)v;
                p = ureb(buf, sz, p, &v); if (p < 0) break;
                uint32_t co = 0;
                p = ureb(buf, sz, p, &co); if (p < 0) break;
                if (!co) continue;
                items++;
                /* code_item: registers(2) ins(2) outs(2) tries(2) dbg_off(4) insns_size(4) insns... */
                /* insns_size 字段位于 code_item 偏移 12；insns 区从偏移 16 开始 */
                if ((long)co + 16 > sz) continue;
                uint32_t insns_size = rd32(buf + co + 12);
                long ibeg = (long)co + 16;
                long iend = ibeg + (long)insns_size * 2;
                if (iend > sz) iend = sz;
                /* insns 区起点 4 字节对齐（code_item 8 字节对齐 + 16 头偏移），步长 2 覆盖所有对齐 */
                for (long o = ibeg; o + 4 <= iend; o += 2) {
                    unsigned char hi = buf[o + 3];
                    if (hi != 0x7f) continue;
                    uint32_t val = rd32(buf + o), nv;
                    if (hfind(val, &nv)) { wr32(buf + o, nv); hits++; }
                }
            }
        }
    }

    unsigned char sig[20];
    sha1_compute(buf + 32, sz - 32, sig);
    memcpy(buf + 12, sig, 20);
    wr32(buf + 8, adler32_of(buf + 12, sz - 12));

    FILE *o = fopen(argv[3], "wb");
    if (!o) { perror("out"); return 2; }
    fwrite(buf, 1, sz, o);
    fclose(o);
    fprintf(stderr, "%s: code_items=%ld replacements=%ld\n", argv[2], items, hits);
    free(buf);
    return 0;
}
