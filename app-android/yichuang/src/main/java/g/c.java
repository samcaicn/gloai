package g;

import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.ttm.player.C;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* compiled from: Buffer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c implements d, e, Cloneable, ByteChannel {
    private static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    @Nullable
    o a;
    long b;

    @Override // g.d, g.e
    public c c() {
        return this;
    }

    @Override // g.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // g.d
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public c y() {
        return this;
    }

    @Override // g.d
    public d f() {
        return this;
    }

    @Override // g.d, g.r, java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public long b() {
        return this.b;
    }

    @Override // g.d
    public OutputStream d() {
        return new OutputStream() { // from class: g.c.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
            }

            @Override // java.io.OutputStream
            public void write(int i) {
                c.this.k((int) ((byte) i));
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                c.this.c(bArr, i, i2);
            }

            public String toString() {
                return c.this + ".outputStream()";
            }
        };
    }

    @Override // g.e
    public boolean g() {
        return this.b == 0;
    }

    @Override // g.e
    public void a(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    @Override // g.e
    public InputStream h() {
        return new InputStream() { // from class: g.c.2
            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                if (c.this.b > 0) {
                    return c.this.j() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                return c.this.a(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(c.this.b, 2147483647L);
            }

            public String toString() {
                return c.this + ".inputStream()";
            }
        };
    }

    public c a(c cVar, long j, long j2) {
        if (cVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        u.a(this.b, j, j2);
        if (j2 == 0) {
            return this;
        }
        cVar.b += j2;
        o oVar = this.a;
        while (j >= oVar.c - oVar.b) {
            j -= oVar.c - oVar.b;
            oVar = oVar.f1632f;
        }
        while (j2 > 0) {
            o a2 = oVar.a();
            a2.b = (int) (a2.b + j);
            a2.c = Math.min(a2.b + ((int) j2), a2.c);
            o oVar2 = cVar.a;
            if (oVar2 == null) {
                a2.f1633g = a2;
                a2.f1632f = a2;
                cVar.a = a2;
            } else {
                oVar2.f1633g.a(a2);
            }
            j2 -= a2.c - a2.b;
            oVar = oVar.f1632f;
            j = 0;
        }
        return this;
    }

    public long i() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        o oVar = this.a.f1633g;
        return (oVar.c >= 8192 || !oVar.f1631e) ? j : j - (oVar.c - oVar.b);
    }

    @Override // g.e
    public byte j() {
        if (this.b == 0) {
            throw new IllegalStateException("size == 0");
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        int i3 = i + 1;
        byte b = oVar.a[i];
        this.b--;
        if (i3 == i2) {
            this.a = oVar.c();
            p.a(oVar);
        } else {
            oVar.b = i3;
        }
        return b;
    }

    public byte b(long j) {
        u.a(this.b, j, 1L);
        long j2 = this.b;
        if (j2 - j > j) {
            o oVar = this.a;
            while (true) {
                long j3 = oVar.c - oVar.b;
                if (j >= j3) {
                    j -= j3;
                    oVar = oVar.f1632f;
                } else {
                    return oVar.a[oVar.b + ((int) j)];
                }
            }
        } else {
            long j4 = j - j2;
            o oVar2 = this.a;
            do {
                oVar2 = oVar2.f1633g;
                j4 += oVar2.c - oVar2.b;
            } while (j4 < 0);
            return oVar2.a[oVar2.b + ((int) j4)];
        }
    }

    @Override // g.e
    public short k() {
        if (this.b < 2) {
            throw new IllegalStateException("size < 2: " + this.b);
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        if (i2 - i < 2) {
            return (short) (((j() & 255) << 8) | (j() & 255));
        }
        byte[] bArr = oVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        this.b -= 2;
        if (i4 == i2) {
            this.a = oVar.c();
            p.a(oVar);
        } else {
            oVar.b = i4;
        }
        return (short) i5;
    }

    @Override // g.e
    public int l() {
        if (this.b < 4) {
            throw new IllegalStateException("size < 4: " + this.b);
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        if (i2 - i < 4) {
            return ((j() & 255) << 24) | ((j() & 255) << 16) | ((j() & 255) << 8) | (j() & 255);
        }
        byte[] bArr = oVar.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.b -= 4;
        if (i8 == i2) {
            this.a = oVar.c();
            p.a(oVar);
        } else {
            oVar.b = i8;
        }
        return i9;
    }

    @Override // g.e
    public long m() {
        if (this.b < 8) {
            throw new IllegalStateException("size < 8: " + this.b);
        }
        o oVar = this.a;
        int i = oVar.b;
        int i2 = oVar.c;
        if (i2 - i < 8) {
            return ((l() & 4294967295L) << 32) | (4294967295L & l());
        }
        byte[] bArr = oVar.a;
        long j = (bArr[i] & 255) << 56;
        int i3 = i + 1 + 1 + 1;
        long j2 = j | ((bArr[r8] & 255) << 48) | ((bArr[r1] & 255) << 40);
        long j3 = j2 | ((bArr[i3] & 255) << 32) | ((bArr[r1] & 255) << 24);
        long j4 = j3 | ((bArr[r6] & 255) << 16);
        long j5 = j4 | ((bArr[r1] & 255) << 8);
        int i4 = i3 + 1 + 1 + 1 + 1 + 1;
        long j6 = (bArr[r6] & 255) | j5;
        this.b -= 8;
        if (i4 == i2) {
            this.a = oVar.c();
            p.a(oVar);
        } else {
            oVar.b = i4;
        }
        return j6;
    }

    @Override // g.e
    public short n() {
        return u.a(k());
    }

    @Override // g.e
    public int o() {
        return u.a(l());
    }

    @Override // g.e
    public long p() {
        return u.a(m());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5 A[EDGE_INSN: B:41:0x00a5->B:38:0x00a5 BREAK  A[LOOP:0: B:4:0x000b->B:40:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009d  */
    @Override // g.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long q() {
        /*
            r15 = this;
            long r0 = r15.b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Lac
            r0 = 0
            r4 = r2
            r1 = 0
        Lb:
            g.o r6 = r15.a
            byte[] r7 = r6.a
            int r8 = r6.b
            int r9 = r6.c
        L13:
            if (r8 >= r9) goto L91
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L3a
        L22:
            r11 = 97
            if (r10 < r11) goto L2f
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2f
            int r11 = r10 + (-97)
        L2c:
            int r11 = r11 + 10
            goto L3a
        L2f:
            r11 = 65
            if (r10 < r11) goto L72
            r11 = 70
            if (r10 > r11) goto L72
            int r11 = r10 + (-65)
            goto L2c
        L3a:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L4a
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L4a:
            g.c r0 = new g.c
            r0.<init>()
            g.c r0 = r0.m(r4)
            g.c r0 = r0.k(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.s()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L72:
            if (r0 == 0) goto L76
            r1 = 1
            goto L91
        L76:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L91:
            if (r8 != r9) goto L9d
            g.o r7 = r6.c()
            r15.a = r7
            g.p.a(r6)
            goto L9f
        L9d:
            r6.b = r8
        L9f:
            if (r1 != 0) goto La5
            g.o r6 = r15.a
            if (r6 != 0) goto Lb
        La5:
            long r1 = r15.b
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.b = r1
            return r4
        Lac:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g.c.q():long");
    }

    public f r() {
        return new f(u());
    }

    @Override // g.e
    public f c(long j) throws EOFException {
        return new f(g(j));
    }

    @Override // g.e
    public void b(c cVar, long j) throws EOFException {
        long j2 = this.b;
        if (j2 < j) {
            cVar.a_(this, j2);
            throw new EOFException();
        }
        cVar.a_(this, j);
    }

    public String s() {
        try {
            return a(this.b, u.a);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // g.e
    public String d(long j) throws EOFException {
        return a(j, u.a);
    }

    @Override // g.e
    public String a(Charset charset) {
        try {
            return a(this.b, charset);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    public String a(long j, Charset charset) throws EOFException {
        u.a(this.b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        o oVar = this.a;
        if (oVar.b + j > oVar.c) {
            return new String(g(j), charset);
        }
        String str = new String(oVar.a, oVar.b, (int) j, charset);
        oVar.b = (int) (oVar.b + j);
        this.b -= j;
        if (oVar.b == oVar.c) {
            this.a = oVar.c();
            p.a(oVar);
        }
        return str;
    }

    @Override // g.e
    public String t() throws EOFException {
        return e(Long.MAX_VALUE);
    }

    @Override // g.e
    public String e(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long a2 = a((byte) 10, 0L, j2);
        if (a2 != -1) {
            return f(a2);
        }
        if (j2 < b() && b(j2 - 1) == 13 && b(j2) == 10) {
            return f(j2);
        }
        c cVar = new c();
        a(cVar, 0L, Math.min(32L, b()));
        throw new EOFException("\\n not found: limit=" + Math.min(b(), j) + " content=" + cVar.r().e() + (char) 8230);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String f(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (b(j2) == 13) {
                String d2 = d(j2);
                h(2L);
                return d2;
            }
        }
        String d3 = d(j);
        h(1L);
        return d3;
    }

    public byte[] u() {
        try {
            return g(this.b);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // g.e
    public byte[] g(long j) throws EOFException {
        u.a(this.b, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        byte[] bArr = new byte[(int) j];
        a(bArr);
        return bArr;
    }

    @Override // g.e
    public void a(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int a2 = a(bArr, i, bArr.length - i);
            if (a2 == -1) {
                throw new EOFException();
            }
            i += a2;
        }
    }

    public int a(byte[] bArr, int i, int i2) {
        u.a(bArr.length, i, i2);
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int min = Math.min(i2, oVar.c - oVar.b);
        System.arraycopy(oVar.a, oVar.b, bArr, i, min);
        oVar.b += min;
        this.b -= min;
        if (oVar.b == oVar.c) {
            this.a = oVar.c();
            p.a(oVar);
        }
        return min;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), oVar.c - oVar.b);
        byteBuffer.put(oVar.a, oVar.b, min);
        oVar.b += min;
        this.b -= min;
        if (oVar.b == oVar.c) {
            this.a = oVar.c();
            p.a(oVar);
        }
        return min;
    }

    public void v() {
        try {
            h(this.b);
        } catch (EOFException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // g.e
    public void h(long j) throws EOFException {
        while (j > 0) {
            if (this.a == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j, r0.c - this.a.b);
            long j2 = min;
            this.b -= j2;
            j -= j2;
            this.a.b += min;
            if (this.a.b == this.a.c) {
                o oVar = this.a;
                this.a = oVar.c();
                p.a(oVar);
            }
        }
    }

    @Override // g.d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c b(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        fVar.a(this);
        return this;
    }

    @Override // g.d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c b(String str) {
        return a(str, 0, str.length());
    }

    public c a(String str, int i, int i2) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt < 128) {
                o f2 = f(1);
                byte[] bArr = f2.a;
                int i3 = f2.c - i;
                int min = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) charAt;
                while (i4 < min) {
                    char charAt2 = str.charAt(i4);
                    if (charAt2 >= 128) {
                        break;
                    }
                    bArr[i4 + i3] = (byte) charAt2;
                    i4++;
                }
                int i5 = (i3 + i4) - f2.c;
                f2.c += i5;
                this.b += i5;
                i = i4;
            } else {
                if (charAt < 2048) {
                    k((charAt >> 6) | MediaPlayer.MEDIA_PLAYER_OPTION_SET_KSY_FRAME_WAIT);
                    k((charAt & '?') | MainDexIgnore.IGNORE_METHODS_STATIC);
                } else if (charAt < 55296 || charAt > 57343) {
                    k((charAt >> '\f') | MediaPlayer.MEDIA_PLAYER_OPTION_CLOCK_RESUME_RESET_EOF);
                    k(((charAt >> 6) & 63) | MainDexIgnore.IGNORE_METHODS_STATIC);
                    k((charAt & '?') | MainDexIgnore.IGNORE_METHODS_STATIC);
                } else {
                    int i6 = i + 1;
                    char charAt3 = i6 < i2 ? str.charAt(i6) : (char) 0;
                    if (charAt > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                        k(63);
                        i = i6;
                    } else {
                        int i7 = (((charAt & 10239) << 10) | (9215 & charAt3)) + 65536;
                        k((i7 >> 18) | MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
                        k(((i7 >> 12) & 63) | MainDexIgnore.IGNORE_METHODS_STATIC);
                        k(((i7 >> 6) & 63) | MainDexIgnore.IGNORE_METHODS_STATIC);
                        k((i7 & 63) | MainDexIgnore.IGNORE_METHODS_STATIC);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    public c a(int i) {
        if (i < 128) {
            k(i);
        } else if (i < 2048) {
            k((i >> 6) | MediaPlayer.MEDIA_PLAYER_OPTION_SET_KSY_FRAME_WAIT);
            k((i & 63) | MainDexIgnore.IGNORE_METHODS_STATIC);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                k(63);
            } else {
                k((i >> 12) | MediaPlayer.MEDIA_PLAYER_OPTION_CLOCK_RESUME_RESET_EOF);
                k(((i >> 6) & 63) | MainDexIgnore.IGNORE_METHODS_STATIC);
                k((i & 63) | MainDexIgnore.IGNORE_METHODS_STATIC);
            }
        } else if (i <= 1114111) {
            k((i >> 18) | MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
            k(((i >> 12) & 63) | MainDexIgnore.IGNORE_METHODS_STATIC);
            k(((i >> 6) & 63) | MainDexIgnore.IGNORE_METHODS_STATIC);
            k((i & 63) | MainDexIgnore.IGNORE_METHODS_STATIC);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    public c a(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 <= str.length()) {
            if (charset == null) {
                throw new IllegalArgumentException("charset == null");
            }
            if (charset.equals(u.a)) {
                return a(str, i, i2);
            }
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            return c(bytes, 0, bytes.length);
        }
        throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
    }

    @Override // g.d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c c(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        return c(bArr, 0, bArr.length);
    }

    @Override // g.d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c c(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        u.a(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            o f2 = f(1);
            int min = Math.min(i3 - i, 8192 - f2.c);
            System.arraycopy(bArr, i, f2.a, f2.c, min);
            i += min;
            f2.c += min;
        }
        this.b += j;
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            o f2 = f(1);
            int min = Math.min(i, 8192 - f2.c);
            byteBuffer.get(f2.a, f2.c, min);
            i -= min;
            f2.c += min;
        }
        this.b += remaining;
        return remaining;
    }

    @Override // g.d
    public long a(s sVar) throws IOException {
        s sVar2 = (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, "com.byted.broadcast.lite");
        if (sVar2 == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long a2 = sVar2.a(this, 8192L);
            if (a2 == -1) {
                return j;
            }
            j += a2;
        }
    }

    @Override // g.d
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c k(int i) {
        o f2 = f(1);
        byte[] bArr = f2.a;
        int i2 = f2.c;
        f2.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    @Override // g.d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public c j(int i) {
        o f2 = f(2);
        byte[] bArr = f2.a;
        int i2 = f2.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        f2.c = i3 + 1;
        this.b += 2;
        return this;
    }

    @Override // g.d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public c i(int i) {
        o f2 = f(4);
        byte[] bArr = f2.a;
        int i2 = f2.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        f2.c = i5 + 1;
        this.b += 4;
        return this;
    }

    @Override // g.d
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public c h(int i) {
        return i(u.a(i));
    }

    public c i(long j) {
        o f2 = f(8);
        byte[] bArr = f2.a;
        int i = f2.c;
        int i2 = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        bArr[i8] = (byte) (j & 255);
        f2.c = i8 + 1;
        this.b += 8;
        return this;
    }

    @Override // g.d
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public c o(long j) {
        return i(u.a(j));
    }

    @Override // g.d
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public c n(long j) {
        if (j == 0) {
            return k(48);
        }
        boolean z = false;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return b("-9223372036854775808");
            }
            z = true;
        }
        if (j >= 100000000) {
            i = j < 1000000000000L ? j < 10000000000L ? j < C.NANOS_PER_SECOND ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < C.MICROS_PER_SECOND ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        o f2 = f(i);
        byte[] bArr = f2.a;
        int i2 = f2.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = c[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        f2.c += i;
        this.b += i;
        return this;
    }

    @Override // g.d
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public c m(long j) {
        if (j == 0) {
            return k(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        o f2 = f(numberOfTrailingZeros);
        byte[] bArr = f2.a;
        int i = f2.c;
        for (int i2 = (f2.c + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = c[(int) (15 & j)];
            j >>>= 4;
        }
        f2.c += numberOfTrailingZeros;
        this.b += numberOfTrailingZeros;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o f(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        o oVar = this.a;
        if (oVar == null) {
            o a2 = p.a();
            this.a = a2;
            a2.f1633g = a2;
            a2.f1632f = a2;
            return a2;
        }
        o oVar2 = oVar.f1633g;
        return (oVar2.c + i > 8192 || !oVar2.f1631e) ? oVar2.a(p.a()) : oVar2;
    }

    @Override // g.r
    public void a_(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (cVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        u.a(cVar.b, 0L, j);
        while (j > 0) {
            if (j < cVar.a.c - cVar.a.b) {
                o oVar = this.a;
                o oVar2 = oVar != null ? oVar.f1633g : null;
                if (oVar2 != null && oVar2.f1631e) {
                    if ((oVar2.c + j) - (oVar2.f1630d ? 0 : oVar2.b) <= 8192) {
                        cVar.a.a(oVar2, (int) j);
                        cVar.b -= j;
                        this.b += j;
                        return;
                    }
                }
                cVar.a = cVar.a.a((int) j);
            }
            o oVar3 = cVar.a;
            long j2 = oVar3.c - oVar3.b;
            cVar.a = oVar3.c();
            o oVar4 = this.a;
            if (oVar4 == null) {
                this.a = oVar3;
                oVar3.f1633g = oVar3;
                oVar3.f1632f = oVar3;
            } else {
                oVar4.f1633g.a(oVar3).d();
            }
            cVar.b -= j2;
            this.b += j2;
            j -= j2;
        }
    }

    @Override // g.s
    public long a(c cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        cVar.a_(this, j);
        return j;
    }

    @Override // g.e
    public long a(byte b) {
        return a(b, 0L, Long.MAX_VALUE);
    }

    public long a(byte b, long j, long j2) {
        o oVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.b), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.b;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (oVar = this.a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                oVar = oVar.f1633g;
                j4 -= oVar.c - oVar.b;
            }
        } else {
            while (true) {
                long j6 = (oVar.c - oVar.b) + j3;
                if (j6 >= j) {
                    break;
                }
                oVar = oVar.f1632f;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = oVar.a;
            int min = (int) Math.min(oVar.c, (oVar.b + j5) - j4);
            for (int i = (int) ((oVar.b + j7) - j4); i < min; i++) {
                if (bArr[i] == b) {
                    return (i - oVar.b) + j4;
                }
            }
            j4 += oVar.c - oVar.b;
            oVar = oVar.f1632f;
            j7 = j4;
        }
        return -1L;
    }

    @Override // g.e
    public boolean a(long j, f fVar) {
        return a(j, fVar, 0, fVar.g());
    }

    public boolean a(long j, f fVar, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.b - j < i2 || fVar.g() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (b(i3 + j) != fVar.a(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // g.r
    public t a() {
        return t.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, c.class)) {
            return false;
        }
        c cVar = (c) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite");
        long j = this.b;
        if (j != cVar.b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        o oVar = this.a;
        o oVar2 = cVar.a;
        int i = oVar.b;
        int i2 = oVar2.b;
        while (j2 < this.b) {
            long min = Math.min(oVar.c - i, oVar2.c - i2);
            int i3 = 0;
            while (i3 < min) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (oVar.a[i] != oVar2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == oVar.c) {
                oVar = oVar.f1632f;
                i = oVar.b;
            }
            if (i2 == oVar2.c) {
                oVar2 = oVar2.f1632f;
                i2 = oVar2.b;
            }
            j2 += min;
        }
        return true;
    }

    public int hashCode() {
        o oVar = this.a;
        if (oVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = oVar.c;
            for (int i3 = oVar.b; i3 < i2; i3++) {
                i = (i * 31) + oVar.a[i3];
            }
            oVar = oVar.f1632f;
        } while (oVar != this.a);
        return i;
    }

    public String toString() {
        return x().toString();
    }

    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public c clone() {
        c cVar = new c();
        if (this.b == 0) {
            return cVar;
        }
        o a2 = this.a.a();
        cVar.a = a2;
        a2.f1633g = a2;
        a2.f1632f = a2;
        o oVar = this.a;
        while (true) {
            oVar = oVar.f1632f;
            if (oVar != this.a) {
                cVar.a.f1633g.a(oVar.a());
            } else {
                cVar.b = this.b;
                return cVar;
            }
        }
    }

    public f x() {
        long j = this.b;
        if (j > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
        }
        return g((int) j);
    }

    public f g(int i) {
        if (i == 0) {
            return glide.b_;
        }
        return new q(this, i);
    }

    public a a(a aVar) {
        if (aVar.a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVar.a = this;
        aVar.b = true;
        return aVar;
    }

    /* compiled from: Buffer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a implements Closeable {
        public c a;
        public boolean b;

        /* renamed from: d, reason: collision with root package name */
        public byte[] f1621d;

        /* renamed from: g, reason: collision with root package name */
        private o f1624g;
        public long c = -1;

        /* renamed from: e, reason: collision with root package name */
        public int f1622e = -1;

        /* renamed from: f, reason: collision with root package name */
        public int f1623f = -1;

        public int a() {
            if (this.c == this.a.b) {
                throw new IllegalStateException();
            }
            long j = this.c;
            return j == -1 ? a(0L) : a(j + (this.f1623f - this.f1622e));
        }

        public int a(long j) {
            if (j < -1 || j > this.a.b) {
                throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.a.b)));
            }
            if (j == -1 || j == this.a.b) {
                this.f1624g = null;
                this.c = j;
                this.f1621d = null;
                this.f1622e = -1;
                this.f1623f = -1;
                return -1;
            }
            long j2 = 0;
            long j3 = this.a.b;
            o oVar = this.a.a;
            o oVar2 = this.a.a;
            if (this.f1624g != null) {
                long j4 = this.c - (this.f1622e - r6.b);
                if (j4 > j) {
                    oVar2 = this.f1624g;
                    j3 = j4;
                } else {
                    oVar = this.f1624g;
                    j2 = j4;
                }
            }
            if (j3 - j > j - j2) {
                while (j >= (oVar.c - oVar.b) + j2) {
                    j2 += oVar.c - oVar.b;
                    oVar = oVar.f1632f;
                }
            } else {
                while (j3 > j) {
                    oVar2 = oVar2.f1633g;
                    j3 -= oVar2.c - oVar2.b;
                }
                j2 = j3;
                oVar = oVar2;
            }
            if (this.b && oVar.f1630d) {
                o b = oVar.b();
                if (this.a.a == oVar) {
                    this.a.a = b;
                }
                oVar = oVar.a(b);
                oVar.f1633g.c();
            }
            this.f1624g = oVar;
            this.c = j;
            this.f1621d = oVar.a;
            this.f1622e = oVar.b + ((int) (j - j2));
            int i = oVar.c;
            this.f1623f = i;
            return i - this.f1622e;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.a = null;
            this.f1624g = null;
            this.c = -1L;
            this.f1621d = null;
            this.f1622e = -1;
            this.f1623f = -1;
        }
    }
}
