package com.bytedance.sdk.component.b.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.t;
import com.bytedance.sdk.component.a.b.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: TncHostInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f implements t {
    private int a;

    @Override // com.bytedance.sdk.component.a.b.t
    public aa a(t.a aVar) throws IOException {
        aa aaVar;
        t.a aVar2 = (t.a) ZeusTransformUtils.wrapperContextForParams(aVar, t.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        y a = aVar2.a();
        if (g.a().a(this.a).b() != null) {
            g.a().a(this.a).b().d();
        }
        String sVar = a.a().toString();
        String a2 = g.a().a(this.a).a(sVar);
        if (!sVar.equals(a2)) {
            a = a.e().a(a2).b();
        }
        try {
            aaVar = aVar2.a(a);
        } catch (Exception e) {
            g.a().a(this.a).a(a, e);
            aaVar = null;
        }
        g.a().a(this.a).a(a, aaVar);
        return aaVar == null ? aVar2.a(a) : aaVar;
    }
}
