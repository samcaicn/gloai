package p;

import io.netty.handler.codec.http2.Http2CodecUtil;
import java.nio.ByteBuffer;
import java.util.Objects;
import okio.ByteString;

/* compiled from: RealBufferedSink.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class m implements d {
    public final c a = new c();
    public final q b;
    public boolean c;

    public m(q qVar) {
        Objects.requireNonNull(qVar, "sink == null");
        this.b = qVar;
    }

    @Override // p.d
    public d B(ByteString byteString) {
        if (!this.c) {
            this.a.i0(byteString);
            return o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.d
    public d G(long j2) {
        if (!this.c) {
            this.a.m0(j2);
            o();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.d
    public c buffer() {
        return this.a;
    }

    @Override // p.q, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.c) {
            return;
        }
        try {
            c cVar = this.a;
            long j2 = cVar.b;
            if (j2 > 0) {
                this.b.t(cVar, j2);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.b.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.c = true;
        if (th == null) {
            return;
        }
        t.f(th);
        throw null;
    }

    @Override // p.q
    public s e() {
        return this.b.e();
    }

    @Override // p.d, p.q, java.io.Flushable
    public void flush() {
        if (!this.c) {
            c cVar = this.a;
            long j2 = cVar.b;
            if (j2 > 0) {
                this.b.t(cVar, j2);
            }
            this.b.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.d
    public d i() {
        if (!this.c) {
            long e0 = this.a.e0();
            if (e0 > 0) {
                this.b.t(this.a, e0);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.c;
    }

    @Override // p.d
    public d j(long j2) {
        if (!this.c) {
            this.a.r0(j2);
            o();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.d
    public d l(int i2) {
        if (!this.c) {
            this.a.p0(i2);
            o();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.d
    public d o() {
        if (!this.c) {
            long K = this.a.K();
            if (K > 0) {
                this.b.t(this.a, K);
            }
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.d
    public d r(String str) {
        if (!this.c) {
            this.a.v0(str);
            return o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.q
    public void t(c cVar, long j2) {
        if (!this.c) {
            this.a.t(cVar, j2);
            o();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public String toString() {
        return "buffer(" + this.b + ")";
    }

    @Override // p.d
    public d u(String str, int i2, int i3) {
        if (!this.c) {
            this.a.w0(str, i2, i3);
            o();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.d
    public long v(r rVar) {
        if (rVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j2 = 0;
        while (true) {
            long b = rVar.b(this.a, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE);
            if (b == -1) {
                return j2;
            }
            j2 += b;
            o();
        }
    }

    @Override // p.d
    public d w(long j2) {
        if (!this.c) {
            this.a.n0(j2);
            return o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.d
    public d write(byte[] bArr) {
        if (!this.c) {
            this.a.j0(bArr);
            return o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.d
    public d writeByte(int i2) {
        if (!this.c) {
            this.a.l0(i2);
            o();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.d
    public d writeInt(int i2) {
        if (!this.c) {
            this.a.o0(i2);
            return o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.d
    public d writeShort(int i2) {
        if (!this.c) {
            this.a.s0(i2);
            o();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p.d
    public d write(byte[] bArr, int i2, int i3) {
        if (!this.c) {
            this.a.k0(bArr, i2, i3);
            return o();
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (!this.c) {
            int write = this.a.write(byteBuffer);
            o();
            return write;
        }
        throw new IllegalStateException("closed");
    }
}
