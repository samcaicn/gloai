package com.bytedance.sdk.component.a.b.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.t;
import com.bytedance.sdk.component.a.b.v;
import com.bytedance.sdk.component.a.b.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: ConnectInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a implements t {
    public final v a;

    public a(v vVar) {
        this.a = vVar;
    }

    @Override // com.bytedance.sdk.component.a.b.t
    public aa a(t.a aVar) throws IOException {
        t.a aVar2 = (t.a) ZeusTransformUtils.wrapperContextForParams(aVar, t.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.sdk.component.a.b.a.c.g gVar = (com.bytedance.sdk.component.a.b.a.c.g) ZeusTransformUtils.preCheckCast(aVar2, com.bytedance.sdk.component.a.b.a.c.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        y a = gVar.a();
        g f = gVar.f();
        return gVar.a(a, f, f.a(this.a, aVar2, !a.b().equals("GET")), f.b());
    }
}
