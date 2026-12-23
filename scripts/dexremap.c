/* dex 资源 ID 批量重映射：哈希查表 + 单遍扫描 + 修复 dex 头校验和签名。
 *
 * 背景：预置 dex(yichuang-dex.jar) 由脱壳 dex 直接打包，Java 里的 R.layout.*
 * 等常量是「原易创包」的资源 ID（javac 已内联为字面量）。我们重新打包后
 * aapt2 会重新编号，于是 dex 按旧 ID 取到错误资源。这里把 dex 中出现的
 * 旧 ID 全部改写为本次构建的新 ID。
 *
 * 用法: dexremap <map_file> <in.dex> <out.dex>
 *   map_file 每行: <old_hex8> <new_hex8>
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
static uint32_t adler32_of(const unsigned char *p, size_t n) {
    uint32_t a = 1, b = 0;
    for (size_t i = 0; i < n; i++) { a = (a + p[i]) % 65521; b = (b + a) % 65521; }
    return (b << 16) | a;
}

/* ---- SHA-1（dex 头 signature 用） ---- */
typedef struct { uint32_t h[5]; } sha1_ctx;
static uint32_t rol(uint32_t x, int n) { return (x << n) | (x >> (32 - n)); }
static void sha1_block(sha1_ctx *c, const unsigned char *p) {
    static const uint32_t K[4] = {0x5A827999, 0x6ED9EBA1, 0x8F1BBCDC, 0xCA62C1D6};
    uint32_t w[80];
    for (int i = 0; i < 16; i++)
        w[i] = ((uint32_t)p[i * 4] << 24) | ((uint32_t)p[i * 4 + 1] << 16) | ((uint32_t)p[i * 4 + 2] << 8) | p[i * 4 + 3];
    for (int i = 16; i < 80; i++) w[i] = rol(w[i - 3] ^ w[i - 8] ^ w[i - 14] ^ w[i - 16], 1);
    uint32_t a = c->h[0], b = c->h[1], cc = c->h[2], d = c->h[3], e = c->h[4];
    for (int i = 0; i < 80; i++) {
        uint32_t f, k;
        if (i < 20) { f = (b & cc) | (~b & d); k = K[0]; }
        else if (i < 40) { f = b ^ cc ^ d; k = K[1]; }
        else if (i < 60) { f = (b & cc) | (b & d) | (cc & d); k = K[2]; }
        else { f = b ^ cc ^ d; k = K[3]; }
        uint32_t t = rol(a, 5) + f + e + k + w[i];
        e = d; d = cc; cc = rol(b, 30); b = a; a = t;
    }
    c->h[0] += a; c->h[1] += b; c->h[2] += cc; c->h[3] += d; c->h[4] += e;
}
static void sha1_compute(const unsigned char *data, size_t n, unsigned char out[20]) {
    sha1_ctx c;
    c.h[0] = 0x67452301; c.h[1] = 0xEFCDAB89; c.h[2] = 0x98BADCFE; c.h[3] = 0x10325476; c.h[4] = 0xC3D2E1F0;
    size_t off = 0;
    while (off + 64 <= n) { sha1_block(&c, data + off); off += 64; }
    unsigned char last[128];
    size_t rem = n - off;
    memcpy(last, data + off, rem);
    last[rem] = 0x80;
    size_t padlen = (rem < 56) ? (56 - rem) : (120 - rem);
    memset(last + rem + 1, 0, padlen - 1);
    uint64_t bits = (uint64_t)n * 8;
    for (int i = 0; i < 8; i++) last[rem + padlen + i] = (bits >> (56 - i * 8)) & 0xff;
    size_t total = rem + padlen + 8;
    for (size_t i = 0; i < total; i += 64) sha1_block(&c, last + i);
    for (int i = 0; i < 5; i++) {
        out[i * 4] = (c.h[i] >> 24) & 0xff;
        out[i * 4 + 1] = (c.h[i] >> 16) & 0xff;
        out[i * 4 + 2] = (c.h[i] >> 8) & 0xff;
        out[i * 4 + 3] = c.h[i] & 0xff;
    }
}

static void hinsert(uint32_t k, uint32_t v) {
    uint32_t i = (k * 2654435761u) & (HSIZE - 1);
    while (HUSED[i]) i = (i + 1) & (HSIZE - 1);
    HUSED[i] = 1; HK[i] = k; HV[i] = v;
}
static int hfind(uint32_t k, uint32_t *v) {
    uint32_t i = (k * 2654435761u) & (HSIZE - 1);
    while (HUSED[i]) {
        if (HK[i] == k) { *v = HV[i]; return 1; }
        i = (i + 1) & (HSIZE - 1);
    }
    return 0;
}

int main(int argc, char **argv) {
    if (argc < 4) { fprintf(stderr, "usage: %s map in out\n", argv[0]); return 2; }
    FILE *mf = fopen(argv[1], "r");
    if (!mf) { perror("map"); return 2; }
    char line[128];
    int np = 0;
    while (fgets(line, sizeof(line), mf)) {
        unsigned int o, n;
        if (sscanf(line, "%x %x", &o, &n) == 2 && o != n) { hinsert(o, n); np++; }
    }
    fclose(mf);
    fprintf(stderr, "map entries %d\n", np);

    FILE *f = fopen(argv[2], "rb");
    if (!f) { perror("in"); return 2; }
    fseek(f, 0, SEEK_END);
    long sz = ftell(f);
    fseek(f, 0, SEEK_SET);
    unsigned char *buf = malloc(sz);
    if (!buf || fread(buf, 1, sz, f) != (size_t)sz) return 2;
    fclose(f);

    /* 逐字节步长：dex 里 4 字节值可能出现在任意字节偏移（指令操作数 2 字节对齐、
     * encoded_array 的 int 值为 1+4 字节紧凑排布常落奇偏移），必须单相位全覆盖，
     * 否则 R 类字段初始值等奇偏移数据会漏改。C 实现下 300MB 量级仍在秒级。 */
    long hits = 0;
    for (long i = 0; i + 4 <= sz; i++) {
        uint32_t v = rd32(buf + i), nv;
        if (hfind(v, &nv)) { wr32(buf + i, nv); hits++; }
    }

    unsigned char sig[20];
    sha1_compute(buf + 32, sz - 32, sig);
    memcpy(buf + 12, sig, 20);
    wr32(buf + 8, adler32_of(buf + 12, sz - 12));

    FILE *o = fopen(argv[3], "wb");
    if (!o) { perror("out"); return 2; }
    fwrite(buf, 1, sz, o);
    fclose(o);
    fprintf(stderr, "%s: %ld replacements\n", argv[2], hits);
    free(buf);
    return 0;
}
