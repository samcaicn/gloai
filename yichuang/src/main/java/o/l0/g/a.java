package o.l0.g;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import o.a0;
import o.g0;
import o.i0;
import o.l0.g.c;
import o.l0.i.h;
import o.y;
import okhttp3.Protocol;
import p.k;
import p.q;
import p.r;
import p.s;

/* compiled from: CacheInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a implements a0 {

    @Nullable
    public final f a;

    /* compiled from: CacheInterceptor.java */
    /* renamed from: o.l0.g.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class C0035a implements r {
        public boolean a;
        public final /* synthetic */ p.e b;
        public final /* synthetic */ b c;
        public final /* synthetic */ p.d d;

        public C0035a(a aVar, p.e eVar, b bVar, p.d dVar) {
            this.b = eVar;
            this.c = bVar;
            this.d = dVar;
        }

        @Override // p.r
        public long b(p.c cVar, long j2) {
            try {
                long b = this.b.b(cVar, j2);
                if (b == -1) {
                    if (!this.a) {
                        this.a = true;
                        this.d.close();
                    }
                    return -1L;
                }
                cVar.L(this.d.buffer(), cVar.e0() - b, b);
                this.d.o();
                return b;
            } catch (IOException e) {
                if (!this.a) {
                    this.a = true;
                    this.c.a();
                }
                throw e;
            }
        }

        @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.a && !o.l0.e.o(this, 100, TimeUnit.MILLISECONDS)) {
                this.a = true;
                this.c.a();
            }
            this.b.close();
        }

        @Override // p.r
        public s e() {
            return this.b.e();
        }
    }

    public a(@Nullable f fVar) {
        this.a = fVar;
    }

    public static y c(y yVar, y yVar2) {
        y.a aVar = new y.a();
        int h2 = yVar.h();
        for (int i2 = 0; i2 < h2; i2++) {
            String e = yVar.e(i2);
            String i3 = yVar.i(i2);
            if ((!HttpHeaders.Names.WARNING.equalsIgnoreCase(e) || !i3.startsWith("1")) && (d(e) || !e(e) || yVar2.c(e) == null)) {
                o.l0.c.a.b(aVar, e, i3);
            }
        }
        int h3 = yVar2.h();
        for (int i4 = 0; i4 < h3; i4++) {
            String e2 = yVar2.e(i4);
            if (!d(e2) && e(e2)) {
                o.l0.c.a.b(aVar, e2, yVar2.i(i4));
            }
        }
        return aVar.f();
    }

    public static boolean d(String str) {
        return "Content-Length".equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }

    public static boolean e(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || HttpHeaders.Names.PROXY_AUTHORIZATION.equalsIgnoreCase(str) || HttpHeaders.Names.TE.equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || HttpHeaders.Names.TRANSFER_ENCODING.equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static i0 f(i0 i0Var) {
        if (i0Var == null || i0Var.a() == null) {
            return i0Var;
        }
        i0.a R = i0Var.R();
        R.b(null);
        return R.c();
    }

    @Override // o.a0
    public i0 a(a0.a aVar) {
        f fVar = this.a;
        i0 e = fVar != null ? fVar.e(aVar.S()) : null;
        c c = new c.a(System.currentTimeMillis(), aVar.S(), e).c();
        g0 g0Var = c.a;
        i0 i0Var = c.b;
        f fVar2 = this.a;
        if (fVar2 != null) {
            fVar2.b(c);
        }
        if (e != null && i0Var == null) {
            o.l0.e.f(e.a());
        }
        if (g0Var == null && i0Var == null) {
            i0.a aVar2 = new i0.a();
            aVar2.r(aVar.S());
            aVar2.o(Protocol.HTTP_1_1);
            aVar2.g(504);
            aVar2.l("Unsatisfiable Request (only-if-cached)");
            aVar2.b(o.l0.e.d);
            aVar2.s(-1L);
            aVar2.p(System.currentTimeMillis());
            return aVar2.c();
        }
        if (g0Var == null) {
            i0.a R = i0Var.R();
            R.d(f(i0Var));
            return R.c();
        }
        try {
            i0 c2 = aVar.c(g0Var);
            if (c2 == null && e != null) {
            }
            if (i0Var != null) {
                if (c2.d() == 304) {
                    i0.a R2 = i0Var.R();
                    R2.j(c(i0Var.N(), c2.N()));
                    R2.s(c2.W());
                    R2.p(c2.U());
                    R2.d(f(i0Var));
                    R2.m(f(c2));
                    i0 c3 = R2.c();
                    c2.a().close();
                    this.a.a();
                    this.a.f(i0Var, c3);
                    return c3;
                }
                o.l0.e.f(i0Var.a());
            }
            i0.a R3 = c2.R();
            R3.d(f(i0Var));
            R3.m(f(c2));
            i0 c4 = R3.c();
            if (this.a != null) {
                if (o.l0.i.e.c(c4) && c.a(c4, g0Var)) {
                    return b(this.a.d(c4), c4);
                }
                if (o.l0.i.f.a(g0Var.g())) {
                    try {
                        this.a.c(g0Var);
                    } catch (IOException unused) {
                    }
                }
            }
            return c4;
        } finally {
            if (e != null) {
                o.l0.e.f(e.a());
            }
        }
    }

    public final i0 b(b bVar, i0 i0Var) {
        q b;
        if (bVar == null || (b = bVar.b()) == null) {
            return i0Var;
        }
        C0035a c0035a = new C0035a(this, i0Var.a().Q(), bVar, k.c(b));
        String L = i0Var.L("Content-Type");
        long L2 = i0Var.a().L();
        i0.a R = i0Var.R();
        R.b(new h(L, L2, k.d(c0035a)));
        return R.c();
    }
}
