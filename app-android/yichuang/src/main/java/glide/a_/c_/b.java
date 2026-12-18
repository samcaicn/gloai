package glide.a_.c_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ac;
import glide.u_;
import g.r;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: CallServerInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b implements u {
    private final boolean a;

    public b(boolean z) {
        this.a = z;
    }

    @Override // glide.u
    public ac intercept(u.a aVar) throws IOException {
        ac a2;
        g gVar = (g) ZeusTransformUtils.preCheckCast((u.a) ZeusTransformUtils.wrapperContextForParams(aVar, u.a.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite");
        c g2 = gVar.g();
        glide.a_.b_.g f2 = gVar.f();
        glide.a_.b_.c cVar = (glide.a_.b_.c) ZeusTransformUtils.preCheckCast(gVar.b(), glide.a_.b_.c.class, "com.byted.broadcast.lite");
        aa a3 = gVar.a();
        long currentTimeMillis = System.currentTimeMillis();
        gVar.h().requestHeadersStart(gVar.call());
        g2.a(a3);
        gVar.h().requestHeadersEnd(gVar.call(), a3);
        ac.a aVar2 = null;
        if (glide.c(a3.b()) && a3.d() != null) {
            if ("100-continue".equalsIgnoreCase(a3.b("Expect"))) {
                g2.a();
                gVar.h().responseHeadersStart(gVar.call());
                aVar2 = g2.a(true);
            }
            if (aVar2 == null) {
                gVar.h().requestBodyStart(gVar.call());
                a aVar3 = new a(g2.a(a3, a3.d().contentLength()));
                g.d a4 = g.l.a(aVar3);
                a3.d().writeTo(a4);
                a4.close();
                gVar.h().requestBodyEnd(gVar.call(), aVar3.a);
            } else if (!cVar.e()) {
                f2.e();
            }
        }
        g2.b();
        if (aVar2 == null) {
            gVar.h().responseHeadersStart(gVar.call());
            aVar2 = g2.a(false);
        }
        ac a5 = aVar2.a(a3).a(f2.c().d()).a(currentTimeMillis).b(System.currentTimeMillis()).a();
        int c = a5.c();
        if (c == 100) {
            a5 = g2.a(false).a(a3).a(f2.c().d()).a(currentTimeMillis).b(System.currentTimeMillis()).a();
            c = a5.c();
        }
        gVar.h().responseHeadersEnd(gVar.call(), a5);
        if (this.a && c == 101) {
            a2 = a5.i().a(glide.a_.c_.c).a();
        } else {
            a2 = a5.i().a(g2.a(a5)).a();
        }
        if ("close".equalsIgnoreCase(a2.a().b("Connection")) || "close".equalsIgnoreCase(a2.a("Connection"))) {
            f2.e();
        }
        if ((c != 204 && c != 205) || a2.h().b() <= 0) {
            return a2;
        }
        throw new ProtocolException("HTTP " + c + " had non-zero Content-Length: " + a2.h().b());
    }

    /* compiled from: CallServerInterceptor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class a extends g.g {
        long a;

        a(r rVar) {
            super((r) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, "com.byted.broadcast.lite"));
        }

        @Override // g.g, g.r
        public void a_(g.c cVar, long j) throws IOException {
            super.a_(cVar, j);
            this.a += j;
        }
    }
}
