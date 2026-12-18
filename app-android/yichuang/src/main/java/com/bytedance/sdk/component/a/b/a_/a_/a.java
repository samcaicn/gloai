package com.bytedance.sdk.component.a.b.a_.a_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.HttpStatus;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.sdk.component.a.a.l;
import com.bytedance.sdk.component.a.a.s;
import com.bytedance.sdk.component.a.b.a_.a_.c;
import com.bytedance.sdk.component.a.b.a_.c_.h;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.ab;
import com.bytedance.sdk.component.a.b.t;
import com.bytedance.sdk.component.a.b.w;
import com.bytedance.sdk.component.a.b.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import com.bytedance.sdk.component.a.a.r;
import com.bytedance.sdk.component.a.b.r;

/* compiled from: CacheInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a implements t {
    final f a;

    public a(f fVar) {
        this.a = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.sdk.component.a.b.t
    public aa a(t.a aVar) throws IOException {
        t.a aVar2 = (t.a) ZeusTransformUtils.wrapperContextForParams(aVar, t.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        f fVar = this.a;
        aa a = fVar != null ? fVar.a(aVar2.a()) : null;
        c a2 = new c.a(System.currentTimeMillis(), aVar2.a(), a).a();
        y yVar = a2.a;
        aa aaVar = a2.b;
        f fVar2 = this.a;
        if (fVar2 != null) {
            fVar2.a(a2);
        }
        if (a != null && aaVar == null) {
            com.bytedance.sdk.component.a.b.a_.c_.a(a.h());
        }
        if (yVar == null && aaVar == null) {
            return new aa.a().a(aVar2.a()).a(w.HTTP_1_1).a(HttpStatus.SC_GATEWAY_TIMEOUT).a("Unsatisfiable Request (only-if-cached)").a(com.bytedance.sdk.component.a.b.a_.c_.c).a(-1L).b(System.currentTimeMillis()).a();
        }
        if (yVar == null) {
            return aaVar.i().b(a(aaVar)).a();
        }
        try {
            aa a3 = aVar2.a(yVar);
            if (a3 == null && a != null) {
            }
            if (aaVar != null) {
                if (a3.c() == 304) {
                    aa a4 = aaVar.i().a(a(aaVar.g(), a3.g())).a(a3.m()).b(a3.n()).b(a(aaVar)).a(a(a3)).a();
                    a3.h().close();
                    this.a.a();
                    this.a.update(aaVar, a4);
                    return a4;
                }
                com.bytedance.sdk.component.a.b.a_.c_.a(aaVar.h());
            }
            aa a5 = a3.i().b(a(aaVar)).a(a(a3)).a();
            if (this.a != null) {
                if (com.bytedance.sdk.component.a.b.a_.c_.e.c(a5) && c.a(a5, yVar)) {
                    return a(this.a.a(a5), a5);
                }
                if (com.bytedance.sdk.component.a.b.a_.c_.f.a(yVar.b())) {
                    try {
                        this.a.b(yVar);
                    } catch (IOException unused) {
                    }
                }
            }
            return a5;
        } finally {
            if (a != null) {
                com.bytedance.sdk.component.a.b.a_.c_.a(a.h());
            }
        }
    }

    private static aa a(aa aaVar) {
        return (aaVar == null || aaVar.h() == null) ? aaVar : aaVar.i().a((ab) null).a();
    }

    private aa a(b bVar, aa aaVar) throws IOException {
        r a;
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar2 == null || (a = bVar2.a()) == null) {
            return aaVar;
        }
        return aaVar.i().a(new h(aaVar.a(UrlUtils.CONTENT_TYPE), aaVar.h().b(), l.a(new s(this, aaVar.h().c(), bVar2, l.a(a)) { // from class: com.bytedance.sdk.component.a.b.a_.a_.a.1
            boolean a;
            final /* synthetic */ com.bytedance.sdk.component.a.a.e b;
            final /* synthetic */ b c;
            final /* synthetic */ com.bytedance.sdk.component.a.a.d d;
            final /* synthetic */ a e;

            {
                com.bytedance.sdk.component.a.a.e eVar = (com.bytedance.sdk.component.a.a.e) ZeusTransformUtils.wrapperContextForParams(r4, com.bytedance.sdk.component.a.a.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                b bVar3 = (b) ZeusTransformUtils.wrapperContextForParams(bVar2, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.bytedance.sdk.component.a.a.d dVar = (com.bytedance.sdk.component.a.a.d) ZeusTransformUtils.wrapperContextForParams(r6, com.bytedance.sdk.component.a.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.e = this;
                this.b = eVar;
                this.c = bVar3;
                this.d = dVar;
            }

            @Override // com.bytedance.sdk.component.a.a.s
            public long a(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
                try {
                    long a2 = this.b.a(cVar, j);
                    if (a2 == -1) {
                        if (!this.a) {
                            this.a = true;
                            this.d.close();
                        }
                        return -1L;
                    }
                    cVar.a(this.d.c(), cVar.b() - a2, a2);
                    this.d.t();
                    return a2;
                } catch (IOException e) {
                    if (!this.a) {
                        this.a = true;
                        this.c.b();
                    }
                    throw e;
                }
            }

            @Override // com.bytedance.sdk.component.a.a.s
            public com.bytedance.sdk.component.a.a.t a() {
                return this.b.a();
            }

            @Override // com.bytedance.sdk.component.a.a.s, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (!this.a && !com.bytedance.sdk.component.a.b.a_.c_.a(this, 100, TimeUnit.MILLISECONDS)) {
                    this.a = true;
                    this.c.b();
                }
                this.b.close();
            }
        }))).a();
    }

    private static com.bytedance.sdk.component.a.b.r a(com.bytedance.sdk.component.a.b.r rVar, com.bytedance.sdk.component.a.b.r rVar2) {
        r.a aVar = new r.a();
        int a = rVar.a();
        for (int i = 0; i < a; i++) {
            String a2 = rVar.a(i);
            String b = rVar.b(i);
            if ((!"Warning".equalsIgnoreCase(a2) || !b.startsWith("1")) && (!a(a2) || rVar2.a(a2) == null)) {
                com.bytedance.sdk.component.a.b.a_.a_.a.a(aVar, a2, b);
            }
        }
        int a3 = rVar2.a();
        for (int i2 = 0; i2 < a3; i2++) {
            String a4 = rVar2.a(i2);
            if (!"Content-Length".equalsIgnoreCase(a4) && a(a4)) {
                com.bytedance.sdk.component.a.b.a_.a_.a.a(aVar, a4, rVar2.b(i2));
            }
        }
        return aVar.a();
    }

    static boolean a(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }
}
