package g;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* compiled from: GzipSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class j implements s {
    private int a;
    private final e b;
    private final Inflater c;

    /* renamed from: d, reason: collision with root package name */
    private final k f1627d;

    /* renamed from: e, reason: collision with root package name */
    private final CRC32 f1628e;

    public j(s sVar) {
        s sVar2 = (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, "com.byted.broadcast.lite");
        this.a = 0;
        this.f1628e = new CRC32();
        if (sVar2 == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        e a = l.a(sVar2);
        this.b = a;
        this.f1627d = new k(a, inflater);
    }

    @Override // g.s
    public long a(c cVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return 0L;
        }
        if (this.a == 0) {
            b();
            this.a = 1;
        }
        if (this.a == 1) {
            long j2 = cVar.b;
            long a = this.f1627d.a(cVar, j);
            if (a != -1) {
                a(cVar, j2, a);
                return a;
            }
            this.a = 2;
        }
        if (this.a == 2) {
            c();
            this.a = 3;
            if (!this.b.g()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    private void b() throws IOException {
        this.b.a(10L);
        byte b = this.b.c().b(3L);
        boolean z = ((b >> 1) & 1) == 1;
        if (z) {
            a(this.b.c(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.b.k());
        this.b.h(8L);
        if (((b >> 2) & 1) == 1) {
            this.b.a(2L);
            if (z) {
                a(this.b.c(), 0L, 2L);
            }
            long n = this.b.c().n();
            this.b.a(n);
            if (z) {
                a(this.b.c(), 0L, n);
            }
            this.b.h(n);
        }
        if (((b >> 3) & 1) == 1) {
            long a = this.b.a((byte) 0);
            if (a == -1) {
                throw new EOFException();
            }
            if (z) {
                a(this.b.c(), 0L, a + 1);
            }
            this.b.h(a + 1);
        }
        if (((b >> 4) & 1) == 1) {
            long a2 = this.b.a((byte) 0);
            if (a2 == -1) {
                throw new EOFException();
            }
            if (z) {
                a(this.b.c(), 0L, a2 + 1);
            }
            this.b.h(a2 + 1);
        }
        if (z) {
            a("FHCRC", this.b.n(), (short) this.f1628e.getValue());
            this.f1628e.reset();
        }
    }

    private void c() throws IOException {
        a("CRC", this.b.o(), (int) this.f1628e.getValue());
        a("ISIZE", this.b.o(), (int) this.c.getBytesWritten());
    }

    @Override // g.s
    public t a() {
        return this.b.a();
    }

    @Override // g.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1627d.close();
    }

    private void a(c cVar, long j, long j2) {
        o oVar = cVar.a;
        while (j >= oVar.c - oVar.b) {
            j -= oVar.c - oVar.b;
            oVar = oVar.f1632f;
        }
        while (j2 > 0) {
            int min = (int) Math.min(oVar.c - r6, j2);
            this.f1628e.update(oVar.a, (int) (oVar.b + j), min);
            j2 -= min;
            oVar = oVar.f1632f;
            j = 0;
        }
    }

    private void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
