package p;

import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;
import okio.ByteString;

/* compiled from: RealBufferedSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class n implements e {
    public final c a = new c();
    public final r b;
    public boolean c;

    public n(r rVar) {
        Objects.requireNonNull(rVar, "source == null");
        this.b = rVar;
    }

    @Override // p.e
    public byte[] A(long j2) {
        F(j2);
        return this.a.A(j2);
    }

    @Override // p.e
    public short C() {
        F(2L);
        return this.a.C();
    }

    @Override // p.e
    public long D() {
        F(8L);
        return this.a.D();
    }

    @Override // p.e
    public long E(q qVar) {
        if (qVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        long j2 = 0;
        while (this.b.b(this.a, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) != -1) {
            long K = this.a.K();
            if (K > 0) {
                j2 += K;
                qVar.t(this.a, K);
            }
        }
        if (this.a.e0() <= 0) {
            return j2;
        }
        long e0 = j2 + this.a.e0();
        c cVar = this.a;
        qVar.t(cVar, cVar.e0());
        return e0;
    }

    @Override // p.e
    public void F(long j2) {
        if (!x(j2)) {
            throw new EOFException();
        }
    }

    @Override // p.e
    public long H(byte b) {
        return a(b, 0L, Long.MAX_VALUE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0032, code lost:
    
        if (r1 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r3)));
     */
    @Override // p.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long I() {
        /*
            r6 = this;
            r0 = 1
            r6.F(r0)
            r0 = 0
            r1 = 0
        L7:
            int r2 = r1 + 1
            long r3 = (long) r2
            boolean r3 = r6.x(r3)
            if (r3 == 0) goto L4a
            p.c r3 = r6.a
            long r4 = (long) r1
            byte r3 = r3.N(r4)
            r4 = 48
            if (r3 < r4) goto L1f
            r4 = 57
            if (r3 <= r4) goto L30
        L1f:
            r4 = 97
            if (r3 < r4) goto L27
            r4 = 102(0x66, float:1.43E-43)
            if (r3 <= r4) goto L30
        L27:
            r4 = 65
            if (r3 < r4) goto L32
            r4 = 70
            if (r3 <= r4) goto L30
            goto L32
        L30:
            r1 = r2
            goto L7
        L32:
            if (r1 == 0) goto L35
            goto L4a
        L35:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)
            r2[r0] = r3
            java.lang.String r0 = "Expected leading [0-9a-fA-F] character but was %#x"
            java.lang.String r0 = java.lang.String.format(r0, r2)
            r1.<init>(r0)
            throw r1
        L4a:
            p.c r0 = r6.a
            long r0 = r0.I()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p.n.I():long");
    }

    @Override // p.e
    public int J(l lVar) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        do {
            int d0 = this.a.d0(lVar, true);
            if (d0 == -1) {
                return -1;
            }
            if (d0 != -2) {
                this.a.skip(lVar.a[d0].size());
                return d0;
            }
        } while (this.b.b(this.a, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) != -1);
        return -1;
    }

    public long a(byte b, long j2, long j3) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (j2 < 0 || j3 < j2) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j2), Long.valueOf(j3)));
        }
        while (j2 < j3) {
            long O = this.a.O(b, j2, j3);
            if (O == -1) {
                c cVar = this.a;
                long j4 = cVar.b;
                if (j4 >= j3 || this.b.b(cVar, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) == -1) {
                    break;
                }
                j2 = Math.max(j2, j4);
            } else {
                return O;
            }
        }
        return -1L;
    }

    @Override // p.r
    public long b(c cVar, long j2) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j2 >= 0) {
            if (!this.c) {
                c cVar2 = this.a;
                if (cVar2.b == 0 && this.b.b(cVar2, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) == -1) {
                    return -1L;
                }
                return this.a.b(cVar, Math.min(j2, this.a.b));
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException("byteCount < 0: " + j2);
    }

    @Override // p.e, p.d
    public c buffer() {
        return this.a;
    }

    public long c(ByteString byteString, long j2) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long P = this.a.P(byteString, j2);
            if (P != -1) {
                return P;
            }
            c cVar = this.a;
            long j3 = cVar.b;
            if (this.b.b(cVar, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) == -1) {
                return -1L;
            }
            j2 = Math.max(j2, (j3 - byteString.size()) + 1);
        }
    }

    @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.close();
        this.a.c();
    }

    public long d(ByteString byteString, long j2) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long Q = this.a.Q(byteString, j2);
            if (Q != -1) {
                return Q;
            }
            c cVar = this.a;
            long j3 = cVar.b;
            if (this.b.b(cVar, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) == -1) {
                return -1L;
            }
            j2 = Math.max(j2, j3);
        }
    }

    @Override // p.r
    public s e() {
        return this.b.e();
    }

    @Override // p.e
    public InputStream f() {
        return new a();
    }

    @Override // p.e
    public String g(long j2) {
        F(j2);
        return this.a.g(j2);
    }

    @Override // p.e
    public c getBuffer() {
        return this.a;
    }

    @Override // p.e
    public ByteString h(long j2) {
        F(j2);
        return this.a.h(j2);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.c;
    }

    @Override // p.e
    public long k(ByteString byteString) {
        return c(byteString, 0L);
    }

    @Override // p.e
    public boolean m() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        return this.a.m() && this.b.b(this.a, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) == -1;
    }

    @Override // p.e
    public long n(ByteString byteString) {
        return d(byteString, 0L);
    }

    @Override // p.e
    public long p() {
        byte N;
        F(1L);
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (!x(i3)) {
                break;
            }
            N = this.a.N(i2);
            if ((N < 48 || N > 57) && !(i2 == 0 && N == 45)) {
                break;
            }
            i2 = i3;
        }
        if (i2 == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(N)));
        }
        return this.a.p();
    }

    @Override // p.e
    public String q(long j2) {
        if (j2 >= 0) {
            long j3 = j2 == Long.MAX_VALUE ? Long.MAX_VALUE : j2 + 1;
            long a2 = a((byte) 10, 0L, j3);
            if (a2 != -1) {
                return this.a.c0(a2);
            }
            if (j3 < Long.MAX_VALUE && x(j3) && this.a.N(j3 - 1) == 13 && x(1 + j3) && this.a.N(j3) == 10) {
                return this.a.c0(j3);
            }
            c cVar = new c();
            c cVar2 = this.a;
            cVar2.L(cVar, 0L, Math.min(32L, cVar2.e0()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.a.e0(), j2) + " content=" + cVar.Y().hex() + (char) 8230);
        }
        throw new IllegalArgumentException("limit < 0: " + j2);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        c cVar = this.a;
        if (cVar.b == 0 && this.b.b(cVar, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) == -1) {
            return -1;
        }
        return this.a.read(byteBuffer);
    }

    @Override // p.e
    public byte readByte() {
        F(1L);
        return this.a.readByte();
    }

    @Override // p.e
    public void readFully(byte[] bArr) {
        try {
            F(bArr.length);
            this.a.readFully(bArr);
        } catch (EOFException e) {
            int i2 = 0;
            while (true) {
                c cVar = this.a;
                long j2 = cVar.b;
                if (j2 > 0) {
                    int read = cVar.read(bArr, i2, (int) j2);
                    if (read == -1) {
                        throw new AssertionError();
                    }
                    i2 += read;
                } else {
                    throw e;
                }
            }
        }
    }

    @Override // p.e
    public int readInt() {
        F(4L);
        return this.a.readInt();
    }

    @Override // p.e
    public short readShort() {
        F(2L);
        return this.a.readShort();
    }

    @Override // p.e
    public String s(Charset charset) {
        if (charset != null) {
            this.a.v(this.b);
            return this.a.s(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // p.e
    public void skip(long j2) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (j2 > 0) {
            c cVar = this.a;
            if (cVar.b == 0 && this.b.b(cVar, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j2, this.a.e0());
            this.a.skip(min);
            j2 -= min;
        }
    }

    public String toString() {
        return "buffer(" + this.b + ")";
    }

    @Override // p.e
    public boolean x(long j2) {
        c cVar;
        if (j2 >= 0) {
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            do {
                cVar = this.a;
                if (cVar.b >= j2) {
                    return true;
                }
            } while (this.b.b(cVar, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) != -1);
            return false;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j2);
    }

    @Override // p.e
    public String y() {
        return q(Long.MAX_VALUE);
    }

    @Override // p.e
    public int z() {
        F(4L);
        return this.a.z();
    }

    /* compiled from: RealBufferedSource.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() {
            n nVar = n.this;
            if (!nVar.c) {
                return (int) Math.min(nVar.a.b, 2147483647L);
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            n.this.close();
        }

        @Override // java.io.InputStream
        public int read() {
            n nVar = n.this;
            if (!nVar.c) {
                c cVar = nVar.a;
                if (cVar.b == 0 && nVar.b.b(cVar, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) == -1) {
                    return -1;
                }
                return n.this.a.readByte() & 255;
            }
            throw new IOException("closed");
        }

        public String toString() {
            return n.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) {
            if (!n.this.c) {
                t.b(bArr.length, i2, i3);
                n nVar = n.this;
                c cVar = nVar.a;
                if (cVar.b == 0 && nVar.b.b(cVar, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE) == -1) {
                    return -1;
                }
                return n.this.a.read(bArr, i2, i3);
            }
            throw new IOException("closed");
        }
    }
}
