package p;

import io.netty.handler.codec.haproxy.HAProxyConstants;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import jxl.biff.BaseCompoundFile;
import okio.ByteString;
import okio.SegmentedByteString;

/* compiled from: Buffer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c implements e, d, Cloneable, ByteChannel {
    public static final byte[] c = {HAProxyConstants.AF_UNIX_BYTE, HAProxyConstants.TPAF_UNIX_STREAM_BYTE, HAProxyConstants.TPAF_UNIX_DGRAM_BYTE, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    @Nullable
    public o a;
    public long b;

    /* compiled from: Buffer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a extends OutputStream {
        public a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return c.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i2) {
            c.this.l0((byte) i2);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i2, int i3) {
            c.this.k0(bArr, i2, i3);
        }
    }

    /* compiled from: Buffer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b extends InputStream {
        public b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(c.this.b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            c cVar = c.this;
            if (cVar.b > 0) {
                return cVar.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return c.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) {
            return c.this.read(bArr, i2, i3);
        }
    }

    @Override // p.e
    public byte[] A(long j2) {
        t.b(this.b, 0L, j2);
        if (j2 <= 2147483647L) {
            byte[] bArr = new byte[(int) j2];
            readFully(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j2);
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d B(ByteString byteString) {
        i0(byteString);
        return this;
    }

    @Override // p.e
    public short C() {
        return t.e(readShort());
    }

    @Override // p.e
    public long D() {
        return t.d(Z());
    }

    @Override // p.e
    public long E(q qVar) {
        long j2 = this.b;
        if (j2 > 0) {
            qVar.t(this, j2);
        }
        return j2;
    }

    @Override // p.e
    public void F(long j2) {
        if (this.b < j2) {
            throw new EOFException();
        }
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d G(long j2) {
        m0(j2);
        return this;
    }

    @Override // p.e
    public long H(byte b2) {
        return O(b2, 0L, Long.MAX_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3 A[EDGE_INSN: B:41:0x00a3->B:38:0x00a3 BREAK  A[LOOP:0: B:4:0x000b->B:40:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
    @Override // p.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long I() {
        /*
            r15 = this;
            long r0 = r15.b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto Laa
            r0 = 0
            r4 = r2
            r1 = 0
        Lb:
            p.o r6 = r15.a
            byte[] r7 = r6.a
            int r8 = r6.b
            int r9 = r6.c
        L13:
            if (r8 >= r9) goto L8f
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
            if (r10 < r11) goto L70
            r11 = 70
            if (r10 > r11) goto L70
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
            p.c r0 = new p.c
            r0.<init>()
            r0.n0(r4)
            r0.l0(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.b0()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L70:
            if (r0 == 0) goto L74
            r1 = 1
            goto L8f
        L74:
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
        L8f:
            if (r8 != r9) goto L9b
            p.o r7 = r6.b()
            r15.a = r7
            p.p.a(r6)
            goto L9d
        L9b:
            r6.b = r8
        L9d:
            if (r1 != 0) goto La3
            p.o r6 = r15.a
            if (r6 != 0) goto Lb
        La3:
            long r1 = r15.b
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.b = r1
            return r4
        Laa:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p.c.I():long");
    }

    @Override // p.e
    public int J(l lVar) {
        int d0 = d0(lVar, false);
        if (d0 == -1) {
            return -1;
        }
        try {
            skip(lVar.a[d0].size());
            return d0;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public final long K() {
        long j2 = this.b;
        if (j2 == 0) {
            return 0L;
        }
        o oVar = this.a.f463g;
        return (oVar.c >= 8192 || !oVar.e) ? j2 : j2 - (r3 - oVar.b);
    }

    public final c L(c cVar, long j2, long j3) {
        if (cVar != null) {
            t.b(this.b, j2, j3);
            if (j3 == 0) {
                return this;
            }
            cVar.b += j3;
            o oVar = this.a;
            while (true) {
                int i2 = oVar.c;
                int i3 = oVar.b;
                if (j2 < i2 - i3) {
                    break;
                }
                j2 -= i2 - i3;
                oVar = oVar.f462f;
            }
            while (j3 > 0) {
                o d = oVar.d();
                int i4 = (int) (d.b + j2);
                d.b = i4;
                d.c = Math.min(i4 + ((int) j3), d.c);
                o oVar2 = cVar.a;
                if (oVar2 == null) {
                    d.f463g = d;
                    d.f462f = d;
                    cVar.a = d;
                } else {
                    oVar2.f463g.c(d);
                }
                j3 -= d.c - d.b;
                oVar = oVar.f462f;
                j2 = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    public c M() {
        return this;
    }

    public final byte N(long j2) {
        int i2;
        t.b(this.b, j2, 1L);
        long j3 = this.b;
        if (j3 - j2 > j2) {
            o oVar = this.a;
            while (true) {
                int i3 = oVar.c;
                int i4 = oVar.b;
                long j4 = i3 - i4;
                if (j2 < j4) {
                    return oVar.a[i4 + ((int) j2)];
                }
                j2 -= j4;
                oVar = oVar.f462f;
            }
        } else {
            long j5 = j2 - j3;
            o oVar2 = this.a;
            do {
                oVar2 = oVar2.f463g;
                int i5 = oVar2.c;
                i2 = oVar2.b;
                j5 += i5 - i2;
            } while (j5 < 0);
            return oVar2.a[i2 + ((int) j5)];
        }
    }

    public long O(byte b2, long j2, long j3) {
        o oVar;
        long j4 = 0;
        if (j2 >= 0 && j3 >= j2) {
            long j5 = this.b;
            long j6 = j3 > j5 ? j5 : j3;
            if (j2 == j6 || (oVar = this.a) == null) {
                return -1L;
            }
            if (j5 - j2 < j2) {
                while (j5 > j2) {
                    oVar = oVar.f463g;
                    j5 -= oVar.c - oVar.b;
                }
            } else {
                while (true) {
                    long j7 = (oVar.c - oVar.b) + j4;
                    if (j7 >= j2) {
                        break;
                    }
                    oVar = oVar.f462f;
                    j4 = j7;
                }
                j5 = j4;
            }
            long j8 = j2;
            while (j5 < j6) {
                byte[] bArr = oVar.a;
                int min = (int) Math.min(oVar.c, (oVar.b + j6) - j5);
                for (int i2 = (int) ((oVar.b + j8) - j5); i2 < min; i2++) {
                    if (bArr[i2] == b2) {
                        return (i2 - oVar.b) + j5;
                    }
                }
                j5 += oVar.c - oVar.b;
                oVar = oVar.f462f;
                j8 = j5;
            }
            return -1L;
        }
        throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.b), Long.valueOf(j2), Long.valueOf(j3)));
    }

    public long P(ByteString byteString, long j2) {
        byte[] bArr;
        if (byteString.size() == 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long j3 = 0;
        if (j2 >= 0) {
            o oVar = this.a;
            long j4 = -1;
            if (oVar == null) {
                return -1L;
            }
            long j5 = this.b;
            if (j5 - j2 < j2) {
                while (j5 > j2) {
                    oVar = oVar.f463g;
                    j5 -= oVar.c - oVar.b;
                }
            } else {
                while (true) {
                    long j6 = (oVar.c - oVar.b) + j3;
                    if (j6 >= j2) {
                        break;
                    }
                    oVar = oVar.f462f;
                    j3 = j6;
                }
                j5 = j3;
            }
            byte b2 = byteString.getByte(0);
            int size = byteString.size();
            long j7 = 1 + (this.b - size);
            long j8 = j2;
            o oVar2 = oVar;
            long j9 = j5;
            while (j9 < j7) {
                byte[] bArr2 = oVar2.a;
                int min = (int) Math.min(oVar2.c, (oVar2.b + j7) - j9);
                int i2 = (int) ((oVar2.b + j8) - j9);
                while (i2 < min) {
                    if (bArr2[i2] == b2) {
                        bArr = bArr2;
                        if (W(oVar2, i2 + 1, byteString, 1, size)) {
                            return (i2 - oVar2.b) + j9;
                        }
                    } else {
                        bArr = bArr2;
                    }
                    i2++;
                    bArr2 = bArr;
                }
                j9 += oVar2.c - oVar2.b;
                oVar2 = oVar2.f462f;
                j8 = j9;
                j4 = -1;
            }
            return j4;
        }
        throw new IllegalArgumentException("fromIndex < 0");
    }

    public long Q(ByteString byteString, long j2) {
        int i2;
        int i3;
        long j3 = 0;
        if (j2 >= 0) {
            o oVar = this.a;
            if (oVar == null) {
                return -1L;
            }
            long j4 = this.b;
            if (j4 - j2 < j2) {
                while (j4 > j2) {
                    oVar = oVar.f463g;
                    j4 -= oVar.c - oVar.b;
                }
            } else {
                while (true) {
                    long j5 = (oVar.c - oVar.b) + j3;
                    if (j5 >= j2) {
                        break;
                    }
                    oVar = oVar.f462f;
                    j3 = j5;
                }
                j4 = j3;
            }
            if (byteString.size() == 2) {
                byte b2 = byteString.getByte(0);
                byte b3 = byteString.getByte(1);
                while (j4 < this.b) {
                    byte[] bArr = oVar.a;
                    i2 = (int) ((oVar.b + j2) - j4);
                    int i4 = oVar.c;
                    while (i2 < i4) {
                        byte b4 = bArr[i2];
                        if (b4 == b2 || b4 == b3) {
                            i3 = oVar.b;
                            return (i2 - i3) + j4;
                        }
                        i2++;
                    }
                    j4 += oVar.c - oVar.b;
                    oVar = oVar.f462f;
                    j2 = j4;
                }
                return -1L;
            }
            byte[] internalArray = byteString.internalArray();
            while (j4 < this.b) {
                byte[] bArr2 = oVar.a;
                i2 = (int) ((oVar.b + j2) - j4);
                int i5 = oVar.c;
                while (i2 < i5) {
                    byte b5 = bArr2[i2];
                    for (byte b6 : internalArray) {
                        if (b5 == b6) {
                            i3 = oVar.b;
                            return (i2 - i3) + j4;
                        }
                    }
                    i2++;
                }
                j4 += oVar.c - oVar.b;
                oVar = oVar.f462f;
                j2 = j4;
            }
            return -1L;
        }
        throw new IllegalArgumentException("fromIndex < 0");
    }

    public OutputStream R() {
        return new a();
    }

    public final boolean W(o oVar, int i2, ByteString byteString, int i3, int i4) {
        int i5 = oVar.c;
        byte[] bArr = oVar.a;
        while (i3 < i4) {
            if (i2 == i5) {
                oVar = oVar.f462f;
                byte[] bArr2 = oVar.a;
                bArr = bArr2;
                i2 = oVar.b;
                i5 = oVar.c;
            }
            if (bArr[i2] != byteString.getByte(i3)) {
                return false;
            }
            i2++;
            i3++;
        }
        return true;
    }

    public byte[] X() {
        try {
            return A(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public ByteString Y() {
        return new ByteString(X());
    }

    public long Z() {
        long j2 = this.b;
        if (j2 >= 8) {
            o oVar = this.a;
            int i2 = oVar.b;
            int i3 = oVar.c;
            if (i3 - i2 < 8) {
                return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
            }
            byte[] bArr = oVar.a;
            long j3 = (bArr[i2] & 255) << 56;
            long j4 = ((bArr[r11] & 255) << 48) | j3;
            long j5 = j4 | ((bArr[r6] & 255) << 40);
            long j6 = j5 | ((bArr[r11] & 255) << 32) | ((bArr[r6] & 255) << 24);
            long j7 = j6 | ((bArr[r9] & 255) << 16);
            long j8 = j7 | ((bArr[r6] & 255) << 8);
            int i4 = i2 + 1 + 1 + 1 + 1 + 1 + 1 + 1 + 1;
            long j9 = j8 | (bArr[r9] & 255);
            this.b = j2 - 8;
            if (i4 == i3) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i4;
            }
            return j9;
        }
        throw new IllegalStateException("size < 8: " + this.b);
    }

    public String a0(long j2, Charset charset) {
        t.b(this.b, 0L, j2);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j2);
        }
        if (j2 == 0) {
            return "";
        }
        o oVar = this.a;
        if (oVar.b + j2 > oVar.c) {
            return new String(A(j2), charset);
        }
        String str = new String(oVar.a, oVar.b, (int) j2, charset);
        int i2 = (int) (oVar.b + j2);
        oVar.b = i2;
        this.b -= j2;
        if (i2 == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return str;
    }

    @Override // p.r
    public long b(c cVar, long j2) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j2 >= 0) {
            long j3 = this.b;
            if (j3 == 0) {
                return -1L;
            }
            if (j2 > j3) {
                j2 = j3;
            }
            cVar.t(this, j2);
            return j2;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j2);
    }

    public String b0() {
        try {
            return a0(this.b, t.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // p.e, p.d
    public c buffer() {
        return this;
    }

    public final void c() {
        try {
            skip(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public String c0(long j2) {
        if (j2 > 0) {
            long j3 = j2 - 1;
            if (N(j3) == 13) {
                String g2 = g(j3);
                skip(2L);
                return g2;
            }
        }
        String g3 = g(j2);
        skip(1L);
        return g3;
    }

    @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public c clone() {
        c cVar = new c();
        if (this.b == 0) {
            return cVar;
        }
        o d = this.a.d();
        cVar.a = d;
        d.f463g = d;
        d.f462f = d;
        o oVar = this.a;
        while (true) {
            oVar = oVar.f462f;
            if (oVar != this.a) {
                cVar.a.f463g.c(oVar.d());
            } else {
                cVar.b = this.b;
                return cVar;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0055, code lost:
    
        if (r19 == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0057, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0058, code lost:
    
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int d0(p.l r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 161
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p.c.d0(p.l, boolean):int");
    }

    @Override // p.r
    public s e() {
        return s.d;
    }

    public final long e0() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        long j2 = this.b;
        if (j2 != cVar.b) {
            return false;
        }
        long j3 = 0;
        if (j2 == 0) {
            return true;
        }
        o oVar = this.a;
        o oVar2 = cVar.a;
        int i2 = oVar.b;
        int i3 = oVar2.b;
        while (j3 < this.b) {
            long min = Math.min(oVar.c - i2, oVar2.c - i3);
            int i4 = 0;
            while (i4 < min) {
                int i5 = i2 + 1;
                int i6 = i3 + 1;
                if (oVar.a[i2] != oVar2.a[i3]) {
                    return false;
                }
                i4++;
                i2 = i5;
                i3 = i6;
            }
            if (i2 == oVar.c) {
                oVar = oVar.f462f;
                i2 = oVar.b;
            }
            if (i3 == oVar2.c) {
                oVar2 = oVar2.f462f;
                i3 = oVar2.b;
            }
            j3 += min;
        }
        return true;
    }

    @Override // p.e
    public InputStream f() {
        return new b();
    }

    public final ByteString f0() {
        long j2 = this.b;
        if (j2 <= 2147483647L) {
            return g0((int) j2);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.b);
    }

    @Override // p.d, p.q, java.io.Flushable
    public void flush() {
    }

    @Override // p.e
    public String g(long j2) {
        return a0(j2, t.a);
    }

    public final ByteString g0(int i2) {
        if (i2 == 0) {
            return ByteString.EMPTY;
        }
        return new SegmentedByteString(this, i2);
    }

    @Override // p.e
    public c getBuffer() {
        return this;
    }

    @Override // p.e
    public ByteString h(long j2) {
        return new ByteString(A(j2));
    }

    public o h0(int i2) {
        if (i2 >= 1 && i2 <= 8192) {
            o oVar = this.a;
            if (oVar == null) {
                o b2 = p.b();
                this.a = b2;
                b2.f463g = b2;
                b2.f462f = b2;
                return b2;
            }
            o oVar2 = oVar.f463g;
            if (oVar2.c + i2 <= 8192 && oVar2.e) {
                return oVar2;
            }
            o b3 = p.b();
            oVar2.c(b3);
            return b3;
        }
        throw new IllegalArgumentException();
    }

    public int hashCode() {
        o oVar = this.a;
        if (oVar == null) {
            return 0;
        }
        int i2 = 1;
        do {
            int i3 = oVar.c;
            for (int i4 = oVar.b; i4 < i3; i4++) {
                i2 = (i2 * 31) + oVar.a[i4];
            }
            oVar = oVar.f462f;
        } while (oVar != this.a);
        return i2;
    }

    @Override // p.d
    public d i() {
        return this;
    }

    public c i0(ByteString byteString) {
        if (byteString != null) {
            byteString.write(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d j(long j2) {
        r0(j2);
        return this;
    }

    public c j0(byte[] bArr) {
        if (bArr != null) {
            k0(bArr, 0, bArr.length);
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // p.e
    public long k(ByteString byteString) {
        return P(byteString, 0L);
    }

    public c k0(byte[] bArr, int i2, int i3) {
        if (bArr != null) {
            long j2 = i3;
            t.b(bArr.length, i2, j2);
            int i4 = i3 + i2;
            while (i2 < i4) {
                o h0 = h0(1);
                int min = Math.min(i4 - i2, 8192 - h0.c);
                System.arraycopy(bArr, i2, h0.a, h0.c, min);
                i2 += min;
                h0.c += min;
            }
            this.b += j2;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d l(int i2) {
        p0(i2);
        return this;
    }

    public c l0(int i2) {
        o h0 = h0(1);
        byte[] bArr = h0.a;
        int i3 = h0.c;
        h0.c = i3 + 1;
        bArr[i3] = (byte) i2;
        this.b++;
        return this;
    }

    @Override // p.e
    public boolean m() {
        return this.b == 0;
    }

    public c m0(long j2) {
        if (j2 == 0) {
            l0(48);
            return this;
        }
        boolean z = false;
        int i2 = 1;
        if (j2 < 0) {
            j2 = -j2;
            if (j2 < 0) {
                v0("-9223372036854775808");
                return this;
            }
            z = true;
        }
        if (j2 >= 100000000) {
            i2 = j2 < 1000000000000L ? j2 < 10000000000L ? j2 < 1000000000 ? 9 : 10 : j2 < 100000000000L ? 11 : 12 : j2 < 1000000000000000L ? j2 < 10000000000000L ? 13 : j2 < 100000000000000L ? 14 : 15 : j2 < 100000000000000000L ? j2 < 10000000000000000L ? 16 : 17 : j2 < 1000000000000000000L ? 18 : 19;
        } else if (j2 >= 10000) {
            i2 = j2 < 1000000 ? j2 < 100000 ? 5 : 6 : j2 < 10000000 ? 7 : 8;
        } else if (j2 >= 100) {
            i2 = j2 < 1000 ? 3 : 4;
        } else if (j2 >= 10) {
            i2 = 2;
        }
        if (z) {
            i2++;
        }
        o h0 = h0(i2);
        byte[] bArr = h0.a;
        int i3 = h0.c + i2;
        while (j2 != 0) {
            i3--;
            bArr[i3] = c[(int) (j2 % 10)];
            j2 /= 10;
        }
        if (z) {
            bArr[i3 - 1] = 45;
        }
        h0.c += i2;
        this.b += i2;
        return this;
    }

    @Override // p.e
    public long n(ByteString byteString) {
        return Q(byteString, 0L);
    }

    public c n0(long j2) {
        if (j2 == 0) {
            l0(48);
            return this;
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j2)) / 4) + 1;
        o h0 = h0(numberOfTrailingZeros);
        byte[] bArr = h0.a;
        int i2 = h0.c;
        for (int i3 = (i2 + numberOfTrailingZeros) - 1; i3 >= i2; i3--) {
            bArr[i3] = c[(int) (15 & j2)];
            j2 >>>= 4;
        }
        h0.c += numberOfTrailingZeros;
        this.b += numberOfTrailingZeros;
        return this;
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d o() {
        M();
        return this;
    }

    public c o0(int i2) {
        o h0 = h0(4);
        byte[] bArr = h0.a;
        int i3 = h0.c;
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i2 >>> 24) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i2 >>> 16) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((i2 >>> 8) & 255);
        bArr[i6] = (byte) (i2 & 255);
        h0.c = i6 + 1;
        this.b += 4;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        r1 = new p.c();
        r1.m0(r3);
        r1.l0(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        if (r8 != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        r1.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: " + r1.b0());
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b7, code lost:
    
        r17.b -= r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bd, code lost:
    
        if (r8 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c1, code lost:
    
        return -r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a7  */
    @Override // p.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long p() {
        /*
            r17 = this;
            r0 = r17
            long r1 = r0.b
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto Lc2
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            r5 = -7
            r7 = 0
            r8 = 0
            r9 = 0
        L14:
            p.o r10 = r0.a
            byte[] r11 = r10.a
            int r12 = r10.b
            int r13 = r10.c
        L1c:
            if (r12 >= r13) goto L9b
            r15 = r11[r12]
            r14 = 48
            if (r15 < r14) goto L68
            r14 = 57
            if (r15 > r14) goto L68
            int r14 = 48 - r15
            int r16 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r16 < 0) goto L3d
            if (r16 != 0) goto L36
            long r1 = (long) r14
            int r16 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r16 >= 0) goto L36
            goto L3d
        L36:
            r1 = 10
            long r3 = r3 * r1
            long r1 = (long) r14
            long r3 = r3 + r1
            goto L72
        L3d:
            p.c r1 = new p.c
            r1.<init>()
            r1.m0(r3)
            r1.l0(r15)
            if (r8 != 0) goto L4d
            r1.readByte()
        L4d:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Number too large: "
            r3.append(r4)
            java.lang.String r1 = r1.b0()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L68:
            r1 = 45
            if (r15 != r1) goto L7c
            if (r7 != 0) goto L7c
            r1 = 1
            long r5 = r5 - r1
            r8 = 1
        L72:
            int r12 = r12 + 1
            int r7 = r7 + 1
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            goto L1c
        L7c:
            if (r7 == 0) goto L80
            r9 = 1
            goto L9b
        L80:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Expected leading [0-9] or '-' character but was 0x"
            r2.append(r3)
            java.lang.String r3 = java.lang.Integer.toHexString(r15)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L9b:
            if (r12 != r13) goto La7
            p.o r1 = r10.b()
            r0.a = r1
            p.p.a(r10)
            goto La9
        La7:
            r10.b = r12
        La9:
            if (r9 != 0) goto Lb7
            p.o r1 = r0.a
            if (r1 != 0) goto Lb0
            goto Lb7
        Lb0:
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            goto L14
        Lb7:
            long r1 = r0.b
            long r5 = (long) r7
            long r1 = r1 - r5
            r0.b = r1
            if (r8 == 0) goto Lc0
            goto Lc1
        Lc0:
            long r3 = -r3
        Lc1:
            return r3
        Lc2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "size == 0"
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p.c.p():long");
    }

    public c p0(int i2) {
        o0(t.c(i2));
        return this;
    }

    @Override // p.e
    public String q(long j2) {
        if (j2 >= 0) {
            long j3 = j2 != Long.MAX_VALUE ? j2 + 1 : Long.MAX_VALUE;
            long O = O((byte) 10, 0L, j3);
            if (O != -1) {
                return c0(O);
            }
            if (j3 < e0() && N(j3 - 1) == 13 && N(j3) == 10) {
                return c0(j3);
            }
            c cVar = new c();
            L(cVar, 0L, Math.min(32L, e0()));
            throw new EOFException("\\n not found: limit=" + Math.min(e0(), j2) + " content=" + cVar.Y().hex() + (char) 8230);
        }
        throw new IllegalArgumentException("limit < 0: " + j2);
    }

    public c q0(long j2) {
        o h0 = h0(8);
        byte[] bArr = h0.a;
        int i2 = h0.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j2 >>> 56) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j2 >>> 48) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j2 >>> 40) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j2 >>> 32) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j2 >>> 24) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j2 >>> 16) & 255);
        int i9 = i8 + 1;
        bArr[i8] = (byte) ((j2 >>> 8) & 255);
        bArr[i9] = (byte) (j2 & 255);
        h0.c = i9 + 1;
        this.b += 8;
        return this;
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d r(String str) {
        v0(str);
        return this;
    }

    public c r0(long j2) {
        q0(t.d(j2));
        return this;
    }

    public int read(byte[] bArr, int i2, int i3) {
        t.b(bArr.length, i2, i3);
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int min = Math.min(i3, oVar.c - oVar.b);
        System.arraycopy(oVar.a, oVar.b, bArr, i2, min);
        int i4 = oVar.b + min;
        oVar.b = i4;
        this.b -= min;
        if (i4 == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return min;
    }

    @Override // p.e
    public byte readByte() {
        long j2 = this.b;
        if (j2 != 0) {
            o oVar = this.a;
            int i2 = oVar.b;
            int i3 = oVar.c;
            int i4 = i2 + 1;
            byte b2 = oVar.a[i2];
            this.b = j2 - 1;
            if (i4 == i3) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i4;
            }
            return b2;
        }
        throw new IllegalStateException("size == 0");
    }

    @Override // p.e
    public void readFully(byte[] bArr) {
        int i2 = 0;
        while (i2 < bArr.length) {
            int read = read(bArr, i2, bArr.length - i2);
            if (read == -1) {
                throw new EOFException();
            }
            i2 += read;
        }
    }

    @Override // p.e
    public int readInt() {
        long j2 = this.b;
        if (j2 >= 4) {
            o oVar = this.a;
            int i2 = oVar.b;
            int i3 = oVar.c;
            if (i3 - i2 < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = oVar.a;
            int i4 = i2 + 1;
            int i5 = i4 + 1;
            int i6 = ((bArr[i2] & 255) << 24) | ((bArr[i4] & 255) << 16);
            int i7 = i5 + 1;
            int i8 = i6 | ((bArr[i5] & 255) << 8);
            int i9 = i7 + 1;
            int i10 = i8 | (bArr[i7] & 255);
            this.b = j2 - 4;
            if (i9 == i3) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i9;
            }
            return i10;
        }
        throw new IllegalStateException("size < 4: " + this.b);
    }

    @Override // p.e
    public short readShort() {
        long j2 = this.b;
        if (j2 >= 2) {
            o oVar = this.a;
            int i2 = oVar.b;
            int i3 = oVar.c;
            if (i3 - i2 < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = oVar.a;
            int i4 = i2 + 1;
            int i5 = i4 + 1;
            int i6 = ((bArr[i2] & 255) << 8) | (bArr[i4] & 255);
            this.b = j2 - 2;
            if (i5 == i3) {
                this.a = oVar.b();
                p.a(oVar);
            } else {
                oVar.b = i5;
            }
            return (short) i6;
        }
        throw new IllegalStateException("size < 2: " + this.b);
    }

    @Override // p.e
    public String s(Charset charset) {
        try {
            return a0(this.b, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public c s0(int i2) {
        o h0 = h0(2);
        byte[] bArr = h0.a;
        int i3 = h0.c;
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i2 >>> 8) & 255);
        bArr[i4] = (byte) (i2 & 255);
        h0.c = i4 + 1;
        this.b += 2;
        return this;
    }

    @Override // p.e
    public void skip(long j2) {
        while (j2 > 0) {
            if (this.a != null) {
                int min = (int) Math.min(j2, r0.c - r0.b);
                long j3 = min;
                this.b -= j3;
                j2 -= j3;
                o oVar = this.a;
                int i2 = oVar.b + min;
                oVar.b = i2;
                if (i2 == oVar.c) {
                    this.a = oVar.b();
                    p.a(oVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // p.q
    public void t(c cVar, long j2) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (cVar != this) {
            t.b(cVar.b, 0L, j2);
            while (j2 > 0) {
                o oVar = cVar.a;
                if (j2 < oVar.c - oVar.b) {
                    o oVar2 = this.a;
                    o oVar3 = oVar2 != null ? oVar2.f463g : null;
                    if (oVar3 != null && oVar3.e) {
                        if ((oVar3.c + j2) - (oVar3.d ? 0 : oVar3.b) <= Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) {
                            oVar.f(oVar3, (int) j2);
                            cVar.b -= j2;
                            this.b += j2;
                            return;
                        }
                    }
                    cVar.a = oVar.e((int) j2);
                }
                o oVar4 = cVar.a;
                long j3 = oVar4.c - oVar4.b;
                cVar.a = oVar4.b();
                o oVar5 = this.a;
                if (oVar5 == null) {
                    this.a = oVar4;
                    oVar4.f463g = oVar4;
                    oVar4.f462f = oVar4;
                } else {
                    oVar5.f463g.c(oVar4);
                    oVar4.a();
                }
                cVar.b -= j3;
                this.b += j3;
                j2 -= j3;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    public c t0(String str, int i2, int i3, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i2 < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i2);
        }
        if (i3 >= i2) {
            if (i3 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i3 + " > " + str.length());
            }
            if (charset != null) {
                if (charset.equals(t.a)) {
                    w0(str, i2, i3);
                    return this;
                }
                byte[] bytes = str.substring(i2, i3).getBytes(charset);
                k0(bytes, 0, bytes.length);
                return this;
            }
            throw new IllegalArgumentException("charset == null");
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i3 + " < " + i2);
    }

    public String toString() {
        return f0().toString();
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d u(String str, int i2, int i3) {
        w0(str, i2, i3);
        return this;
    }

    public c u0(String str, Charset charset) {
        t0(str, 0, str.length(), charset);
        return this;
    }

    @Override // p.d
    public long v(r rVar) {
        if (rVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j2 = 0;
        while (true) {
            long b2 = rVar.b(this, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE);
            if (b2 == -1) {
                return j2;
            }
            j2 += b2;
        }
    }

    public c v0(String str) {
        w0(str, 0, str.length());
        return this;
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d w(long j2) {
        n0(j2);
        return this;
    }

    public c w0(String str, int i2, int i3) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i2);
        }
        if (i3 >= i2) {
            if (i3 > str.length()) {
                throw new IllegalArgumentException("endIndex > string.length: " + i3 + " > " + str.length());
            }
            while (i2 < i3) {
                char charAt = str.charAt(i2);
                if (charAt < 128) {
                    o h0 = h0(1);
                    byte[] bArr = h0.a;
                    int i4 = h0.c - i2;
                    int min = Math.min(i3, 8192 - i4);
                    int i5 = i2 + 1;
                    bArr[i2 + i4] = (byte) charAt;
                    while (i5 < min) {
                        char charAt2 = str.charAt(i5);
                        if (charAt2 >= 128) {
                            break;
                        }
                        bArr[i5 + i4] = (byte) charAt2;
                        i5++;
                    }
                    int i6 = h0.c;
                    int i7 = (i4 + i5) - i6;
                    h0.c = i6 + i7;
                    this.b += i7;
                    i2 = i5;
                } else {
                    if (charAt < 2048) {
                        l0((charAt >> 6) | 192);
                        l0((charAt & '?') | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
                    } else if (charAt >= 55296 && charAt <= 57343) {
                        int i8 = i2 + 1;
                        char charAt3 = i8 < i3 ? str.charAt(i8) : (char) 0;
                        if (charAt <= 56319 && charAt3 >= 56320 && charAt3 <= 57343) {
                            int i9 = (((charAt & 10239) << 10) | (9215 & charAt3)) + 65536;
                            l0((i9 >> 18) | 240);
                            l0(((i9 >> 12) & 63) | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
                            l0(((i9 >> 6) & 63) | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
                            l0((i9 & 63) | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
                            i2 += 2;
                        } else {
                            l0(63);
                            i2 = i8;
                        }
                    } else {
                        l0((charAt >> '\f') | 224);
                        l0(((charAt >> 6) & 63) | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
                        l0((charAt & '?') | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
                    }
                    i2++;
                }
            }
            return this;
        }
        throw new IllegalArgumentException("endIndex < beginIndex: " + i3 + " < " + i2);
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d write(byte[] bArr) {
        j0(bArr);
        return this;
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d writeByte(int i2) {
        l0(i2);
        return this;
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d writeInt(int i2) {
        o0(i2);
        return this;
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d writeShort(int i2) {
        s0(i2);
        return this;
    }

    @Override // p.e
    public boolean x(long j2) {
        return this.b >= j2;
    }

    public c x0(int i2) {
        if (i2 < 128) {
            l0(i2);
        } else if (i2 < 2048) {
            l0((i2 >> 6) | 192);
            l0((i2 & 63) | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
        } else if (i2 < 65536) {
            if (i2 >= 55296 && i2 <= 57343) {
                l0(63);
            } else {
                l0((i2 >> 12) | 224);
                l0(((i2 >> 6) & 63) | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
                l0((i2 & 63) | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
            }
        } else if (i2 <= 1114111) {
            l0((i2 >> 18) | 240);
            l0(((i2 >> 12) & 63) | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
            l0(((i2 >> 6) & 63) | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
            l0((i2 & 63) | BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i2));
        }
        return this;
    }

    @Override // p.e
    public String y() {
        return q(Long.MAX_VALUE);
    }

    @Override // p.e
    public int z() {
        return t.c(readInt());
    }

    @Override // p.d
    public /* bridge */ /* synthetic */ d write(byte[] bArr, int i2, int i3) {
        k0(bArr, i2, i3);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i2 = remaining;
            while (i2 > 0) {
                o h0 = h0(1);
                int min = Math.min(i2, 8192 - h0.c);
                byteBuffer.get(h0.a, h0.c, min);
                i2 -= min;
                h0.c += min;
            }
            this.b += remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        o oVar = this.a;
        if (oVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), oVar.c - oVar.b);
        byteBuffer.put(oVar.a, oVar.b, min);
        int i2 = oVar.b + min;
        oVar.b = i2;
        this.b -= min;
        if (i2 == oVar.c) {
            this.a = oVar.b();
            p.a(oVar);
        }
        return min;
    }
}
