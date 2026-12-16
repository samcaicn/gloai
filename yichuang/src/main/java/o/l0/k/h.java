package o.l0.k;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import o.l0.k.b;
import okhttp3.internal.http2.ErrorCode;

/* compiled from: Http2Writer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class h implements Closeable {

    /* renamed from: g, reason: collision with root package name */
    public static final Logger f410g = Logger.getLogger(c.class.getName());
    public final p.d a;
    public final boolean b;
    public final p.c c;
    public int d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final b.C0038b f411f;

    public h(p.d dVar, boolean z) {
        this.a = dVar;
        this.b = z;
        p.c cVar = new p.c();
        this.c = cVar;
        this.f411f = new b.C0038b(cVar);
        this.d = 16384;
    }

    public static void V(p.d dVar, int i2) {
        dVar.writeByte((i2 >>> 16) & 255);
        dVar.writeByte((i2 >>> 8) & 255);
        dVar.writeByte(i2 & 255);
    }

    public void K(int i2, byte b, p.c cVar, int i3) {
        L(i2, i3, (byte) 0, b);
        if (i3 > 0) {
            this.a.t(cVar, i3);
        }
    }

    public void L(int i2, int i3, byte b, byte b2) {
        Logger logger = f410g;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(c.b(false, i2, i3, b, b2));
        }
        int i4 = this.d;
        if (i3 > i4) {
            c.c("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf(i4), Integer.valueOf(i3));
            throw null;
        }
        if ((Integer.MIN_VALUE & i2) != 0) {
            c.c("reserved bit set: %s", Integer.valueOf(i2));
            throw null;
        }
        V(this.a, i3);
        this.a.writeByte(b & 255);
        this.a.writeByte(b2 & 255);
        this.a.writeInt(i2 & Integer.MAX_VALUE);
    }

    public synchronized void M(int i2, ErrorCode errorCode, byte[] bArr) {
        if (!this.e) {
            if (errorCode.httpCode != -1) {
                L(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.a.writeInt(i2);
                this.a.writeInt(errorCode.httpCode);
                if (bArr.length > 0) {
                    this.a.write(bArr);
                }
                this.a.flush();
            } else {
                c.c("errorCode.httpCode == -1", new Object[0]);
                throw null;
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void N(boolean z, int i2, List<a> list) {
        if (!this.e) {
            this.f411f.g(list);
            long e0 = this.c.e0();
            int min = (int) Math.min(this.d, e0);
            long j2 = min;
            byte b = e0 == j2 ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            L(i2, min, (byte) 1, b);
            this.a.t(this.c, j2);
            if (e0 > j2) {
                U(i2, e0 - j2);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public int O() {
        return this.d;
    }

    public synchronized void P(boolean z, int i2, int i3) {
        if (!this.e) {
            L(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.a.writeInt(i2);
            this.a.writeInt(i3);
            this.a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void Q(int i2, int i3, List<a> list) {
        if (!this.e) {
            this.f411f.g(list);
            long e0 = this.c.e0();
            int min = (int) Math.min(this.d - 4, e0);
            long j2 = min;
            L(i2, min + 4, (byte) 5, e0 == j2 ? (byte) 4 : (byte) 0);
            this.a.writeInt(i3 & Integer.MAX_VALUE);
            this.a.t(this.c, j2);
            if (e0 > j2) {
                U(i2, e0 - j2);
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void R(int i2, ErrorCode errorCode) {
        if (!this.e) {
            if (errorCode.httpCode != -1) {
                L(i2, 4, (byte) 3, (byte) 0);
                this.a.writeInt(errorCode.httpCode);
                this.a.flush();
            } else {
                throw new IllegalArgumentException();
            }
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void S(k kVar) {
        if (!this.e) {
            int i2 = 0;
            L(0, kVar.j() * 6, (byte) 4, (byte) 0);
            while (i2 < 10) {
                if (kVar.g(i2)) {
                    this.a.writeShort(i2 == 4 ? 3 : i2 == 7 ? 4 : i2);
                    this.a.writeInt(kVar.b(i2));
                }
                i2++;
            }
            this.a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void T(int i2, long j2) {
        if (this.e) {
            throw new IOException("closed");
        }
        if (j2 != 0 && j2 <= 2147483647L) {
            L(i2, 4, (byte) 8, (byte) 0);
            this.a.writeInt((int) j2);
            this.a.flush();
        } else {
            c.c("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j2));
            throw null;
        }
    }

    public final void U(int i2, long j2) {
        while (j2 > 0) {
            int min = (int) Math.min(this.d, j2);
            long j3 = min;
            j2 -= j3;
            L(i2, min, (byte) 9, j2 == 0 ? (byte) 4 : (byte) 0);
            this.a.t(this.c, j3);
        }
    }

    public synchronized void a(k kVar) {
        if (!this.e) {
            this.d = kVar.f(this.d);
            if (kVar.c() != -1) {
                this.f411f.e(kVar.c());
            }
            L(0, 0, (byte) 4, (byte) 1);
            this.a.flush();
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void c() {
        if (!this.e) {
            if (this.b) {
                Logger logger = f410g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(o.l0.e.p(">> CONNECTION %s", c.a.hex()));
                }
                this.a.write(c.a.toByteArray());
                this.a.flush();
                return;
            }
            return;
        }
        throw new IOException("closed");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.e = true;
        this.a.close();
    }

    public synchronized void d(boolean z, int i2, p.c cVar, int i3) {
        if (!this.e) {
            K(i2, z ? (byte) 1 : (byte) 0, cVar, i3);
        } else {
            throw new IOException("closed");
        }
    }

    public synchronized void flush() {
        if (!this.e) {
            this.a.flush();
        } else {
            throw new IOException("closed");
        }
    }
}
