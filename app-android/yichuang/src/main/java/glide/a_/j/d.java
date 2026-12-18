package glide.a_.j;

import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import g.c;
import g.f;
import g.r;
import g.t;
import java.io.IOException;
import java.util.Objects;
import java.util.Random;

/* compiled from: WebSocketWriter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class d {
    final boolean a;
    final Random b;
    final g.d c;

    /* renamed from: d, reason: collision with root package name */
    final g.c f1522d;

    /* renamed from: e, reason: collision with root package name */
    boolean f1523e;

    /* renamed from: f, reason: collision with root package name */
    final g.c f1524f;

    /* renamed from: g, reason: collision with root package name */
    final a f1525g;
    boolean h;
    private final byte[] i;
    private final c.a j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(boolean z, g.d dVar, Random random) {
        g.d dVar2 = (g.d) ZeusTransformUtils.wrapperContextForParams(dVar, g.d.class, "com.byted.broadcast.lite");
        this.f1524f = new g.c();
        this.f1525g = new a();
        Objects.requireNonNull(dVar2, "sink == null");
        Objects.requireNonNull(random, "random == null");
        this.a = z;
        this.c = dVar2;
        this.f1522d = dVar2.c();
        this.b = random;
        this.i = z ? new byte[4] : null;
        this.j = z ? new c.a() : null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(f fVar) throws IOException {
        b(9, fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(f fVar) throws IOException {
        b(10, fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, f fVar) throws IOException {
        f fVar2 = glide.b_;
        if (i != 0 || fVar != null) {
            if (i != 0) {
                b.b(i);
            }
            g.c cVar = new g.c();
            cVar.j(i);
            if (fVar != null) {
                cVar.b(fVar);
            }
            fVar2 = cVar.r();
        }
        try {
            b(8, fVar2);
        } finally {
            this.f1523e = true;
        }
    }

    private void b(int i, f fVar) throws IOException {
        if (this.f1523e) {
            throw new IOException("closed");
        }
        int g2 = fVar.g();
        if (g2 > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.f1522d.k(i | MainDexIgnore.IGNORE_METHODS_STATIC);
        if (this.a) {
            this.f1522d.k(g2 | MainDexIgnore.IGNORE_METHODS_STATIC);
            this.b.nextBytes(this.i);
            this.f1522d.c(this.i);
            if (g2 > 0) {
                long b = this.f1522d.b();
                this.f1522d.b(fVar);
                this.f1522d.a(this.j);
                this.j.a(b);
                b.a(this.j, this.i);
                this.j.close();
            }
        } else {
            this.f1522d.k(g2);
            this.f1522d.b(fVar);
        }
        this.c.flush();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r a(int i, long j) {
        if (this.h) {
            throw new IllegalStateException("Another message writer is active. Did you call close()?");
        }
        this.h = true;
        this.f1525g.a = i;
        this.f1525g.b = j;
        this.f1525g.c = true;
        this.f1525g.f1526d = false;
        return this.f1525g;
    }

    void a(int i, long j, boolean z, boolean z2) throws IOException {
        if (this.f1523e) {
            throw new IOException("closed");
        }
        if (!z) {
            i = 0;
        }
        if (z2) {
            i |= MainDexIgnore.IGNORE_METHODS_STATIC;
        }
        this.f1522d.k(i);
        int i2 = this.a ? MainDexIgnore.IGNORE_METHODS_STATIC : 0;
        if (j <= 125) {
            this.f1522d.k(((int) j) | i2);
        } else if (j <= 65535) {
            this.f1522d.k(i2 | 126);
            this.f1522d.j((int) j);
        } else {
            this.f1522d.k(i2 | 127);
            this.f1522d.i(j);
        }
        if (this.a) {
            this.b.nextBytes(this.i);
            this.f1522d.c(this.i);
            if (j > 0) {
                long b = this.f1522d.b();
                this.f1522d.a_(this.f1524f, j);
                this.f1522d.a(this.j);
                this.j.a(b);
                b.a(this.j, this.i);
                this.j.close();
            }
        } else {
            this.f1522d.a_(this.f1524f, j);
        }
        this.c.f();
    }

    /* compiled from: WebSocketWriter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    final class a implements r {
        int a;
        long b;
        boolean c;

        /* renamed from: d, reason: collision with root package name */
        boolean f1526d;

        a() {
        }

        @Override // g.r
        public void a_(g.c cVar, long j) throws IOException {
            if (this.f1526d) {
                throw new IOException("closed");
            }
            d.this.f1524f.a_(cVar, j);
            boolean z = this.c && this.b != -1 && d.this.f1524f.b() > this.b - 8192;
            long i = d.this.f1524f.i();
            if (i <= 0 || z) {
                return;
            }
            d.this.a(this.a, i, this.c, false);
            this.c = false;
        }

        @Override // g.r, java.io.Flushable
        public void flush() throws IOException {
            if (this.f1526d) {
                throw new IOException("closed");
            }
            d dVar = d.this;
            dVar.a(this.a, dVar.f1524f.b(), this.c, false);
            this.c = false;
        }

        @Override // g.r
        public t a() {
            return d.this.c.a();
        }

        @Override // g.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f1526d) {
                throw new IOException("closed");
            }
            d dVar = d.this;
            dVar.a(this.a, dVar.f1524f.b(), this.c, true);
            this.f1526d = true;
            d.this.h = false;
        }
    }
}
