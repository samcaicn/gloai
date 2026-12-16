package p;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* compiled from: GzipSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class i implements r {
    public final e b;
    public final Inflater c;
    public final j d;
    public int a = 0;
    public final CRC32 e = new CRC32();

    public i(r rVar) {
        if (rVar != null) {
            Inflater inflater = new Inflater(true);
            this.c = inflater;
            e d = k.d(rVar);
            this.b = d;
            this.d = new j(d, inflater);
            return;
        }
        throw new IllegalArgumentException("source == null");
    }

    public final void K(c cVar, long j2, long j3) {
        o oVar = cVar.a;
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
            int min = (int) Math.min(oVar.c - r7, j3);
            this.e.update(oVar.a, (int) (oVar.b + j2), min);
            j3 -= min;
            oVar = oVar.f462f;
            j2 = 0;
        }
    }

    public final void a(String str, int i2, int i3) {
        if (i3 != i2) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i3), Integer.valueOf(i2)));
        }
    }

    @Override // p.r
    public long b(c cVar, long j2) {
        if (j2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        }
        if (j2 == 0) {
            return 0L;
        }
        if (this.a == 0) {
            c();
            this.a = 1;
        }
        if (this.a == 1) {
            long j3 = cVar.b;
            long b = this.d.b(cVar, j2);
            if (b != -1) {
                K(cVar, j3, b);
                return b;
            }
            this.a = 2;
        }
        if (this.a == 2) {
            d();
            this.a = 3;
            if (!this.b.m()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    public final void c() {
        this.b.F(10L);
        byte N = this.b.buffer().N(3L);
        boolean z = ((N >> 1) & 1) == 1;
        if (z) {
            K(this.b.buffer(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.b.readShort());
        this.b.skip(8L);
        if (((N >> 2) & 1) == 1) {
            this.b.F(2L);
            if (z) {
                K(this.b.buffer(), 0L, 2L);
            }
            long C = this.b.buffer().C();
            this.b.F(C);
            if (z) {
                K(this.b.buffer(), 0L, C);
            }
            this.b.skip(C);
        }
        if (((N >> 3) & 1) == 1) {
            long H = this.b.H((byte) 0);
            if (H != -1) {
                if (z) {
                    K(this.b.buffer(), 0L, H + 1);
                }
                this.b.skip(H + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((N >> 4) & 1) == 1) {
            long H2 = this.b.H((byte) 0);
            if (H2 != -1) {
                if (z) {
                    K(this.b.buffer(), 0L, H2 + 1);
                }
                this.b.skip(H2 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z) {
            a("FHCRC", this.b.C(), (short) this.e.getValue());
            this.e.reset();
        }
    }

    @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.d.close();
    }

    public final void d() {
        a("CRC", this.b.z(), (int) this.e.getValue());
        a("ISIZE", this.b.z(), (int) this.c.getBytesWritten());
    }

    @Override // p.r
    public s e() {
        return this.b.e();
    }
}
