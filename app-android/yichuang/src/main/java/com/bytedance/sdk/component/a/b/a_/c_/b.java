package com.bytedance.sdk.component.a.b.a_.c_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.a.r;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.t;
import com.bytedance.sdk.component.a.b.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: CallServerInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class b implements t {
    private final boolean a;

    public b(boolean z) {
        this.a = z;
    }

    @Override // com.bytedance.sdk.component.a.b.t
    public aa a(t.a aVar) throws IOException {
        aa a2;
        g gVar = (g) ZeusTransformUtils.preCheckCast((t.a) ZeusTransformUtils.wrapperContextForParams(aVar, t.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c g = gVar.g();
        com.bytedance.sdk.component.a.b.a_.b_.g f = gVar.f();
        com.bytedance.sdk.component.a.b.a_.b_.c cVar = (com.bytedance.sdk.component.a.b.a_.b_.c) ZeusTransformUtils.preCheckCast(gVar.e(), com.bytedance.sdk.component.a.b.a_.b_.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        y a3 = gVar.a();
        long currentTimeMillis = System.currentTimeMillis();
        gVar.h().c(gVar.call());
        g.a(a3);
        gVar.h().a(gVar.call(), a3);
        aa.a aVar2 = null;
        if (glide.c(a3.b()) && a3.d() != null) {
            if ("100-continue".equalsIgnoreCase(a3.a("Expect"))) {
                g.a();
                gVar.h().e(gVar.call());
                aVar2 = g.a(true);
            }
            if (aVar2 == null) {
                gVar.h().d(gVar.call());
                a aVar3 = new a(g.a(a3, a3.d().b()));
                com.bytedance.sdk.component.a.a.d a4 = com.bytedance.sdk.component.a.a.l.a(aVar3);
                a3.d().a(a4);
                a4.close();
                gVar.h().a(gVar.call(), aVar3.a);
            } else if (!cVar.d()) {
                glide.d();
            }
        }
        g.b();
        if (aVar2 == null) {
            gVar.h().e(gVar.call());
            aVar2 = g.a(false);
        }
        aa a5 = aVar2.a(a3).a(glide.b().c()).a(currentTimeMillis).b(System.currentTimeMillis()).a();
        gVar.h().a(gVar.call(), a5);
        int c = a5.c();
        if (this.a && c == 101) {
            a2 = a5.i().a(com.bytedance.sdk.component.a.b.a_.c_.c).a();
        } else {
            a2 = a5.i().a(g.a(a5)).a();
        }
        if ("close".equalsIgnoreCase(a2.a().a("Connection")) || "close".equalsIgnoreCase(a2.a("Connection"))) {
            glide.d();
        }
        if ((c != 204 && c != 205) || a2.h().b() <= 0) {
            return a2;
        }
        throw new ProtocolException("HTTP " + c + " had non-zero Content-Length: " + a2.h().b());
    }

    /* compiled from: CallServerInterceptor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends com.bytedance.sdk.component.a.a.g {
        long a;

        a(r rVar) {
            super((r) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // com.bytedance.sdk.component.a.a.g, com.bytedance.sdk.component.a.a.r
        public void a_(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
            super.a_(cVar, j);
            this.a += j;
        }
    }
}
