package com.bytedance.sdk.component.a.b.a_.c_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.impl.SSCookieHandler;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.m;
import com.bytedance.sdk.component.a.b.t;
import com.bytedance.sdk.component.a.b.u;
import com.bytedance.sdk.component.a.b.y;
import com.bytedance.sdk.component.a.b.z;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.List;

/* compiled from: BridgeInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a implements t {
    private final m a;

    public a(m mVar) {
        this.a = (m) ZeusTransformUtils.wrapperContextForParams(mVar, m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.sdk.component.a.b.t
    public aa a(t.a aVar) throws IOException {
        t.a aVar2 = (t.a) ZeusTransformUtils.wrapperContextForParams(aVar, t.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        y a = aVar2.a();
        y.a e = a.e();
        z d = a.d();
        if (d != null) {
            u a2 = d.a();
            if (a2 != null) {
                e.a(UrlUtils.CONTENT_TYPE, a2.toString());
            }
            long b = d.b();
            if (b != -1) {
                e.a("Content-Length", Long.toString(b));
                e.b("Transfer-Encoding");
            } else {
                e.a("Transfer-Encoding", "chunked");
                e.b("Content-Length");
            }
        }
        boolean z = false;
        if (a.a("Host") == null) {
            e.a("Host", com.bytedance.sdk.component.a.b.a_.c_.a(a.a(), false));
        }
        if (a.a("Connection") == null) {
            e.a("Connection", "Keep-Alive");
        }
        if (a.a("Accept-Encoding") == null && a.a("Range") == null) {
            z = true;
            e.a("Accept-Encoding", "gzip");
        }
        List<com.bytedance.sdk.component.a.b.l> a3 = this.a.a(a.a());
        if (!a3.isEmpty()) {
            e.a(SSCookieHandler.COOKIE, a(a3));
        }
        if (a.a("User-Agent") == null) {
            e.a("User-Agent", com.bytedance.sdk.component.a.b.a_.d_.a());
        }
        aa a4 = aVar2.a(e.b());
        e.a(this.a, a.a(), a4.g());
        aa.a a5 = a4.i().a(a);
        if (z && "gzip".equalsIgnoreCase(a4.a("Content-Encoding")) && e.c(a4)) {
            com.bytedance.sdk.component.a.a.j jVar = new com.bytedance.sdk.component.a.a.j(a4.h().c());
            a5.a(a4.g().b().b("Content-Encoding").b("Content-Length").a());
            a5.a(new h(a4.a(UrlUtils.CONTENT_TYPE), -1L, com.bytedance.sdk.component.a.a.l.a(jVar)));
        }
        return a5.a();
    }

    private String a(List<com.bytedance.sdk.component.a.b.l> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        StringBuilder sb = new StringBuilder();
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            com.bytedance.sdk.component.a.b.l lVar = (com.bytedance.sdk.component.a.b.l) ZeusTransformUtils.preCheckCast(list2.get(i), com.bytedance.sdk.component.a.b.l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            sb.append(lVar.a());
            sb.append('=');
            sb.append(lVar.b());
        }
        return sb.toString();
    }
}
