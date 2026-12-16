package com.bytedance.ies.web.jsbridge2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: LegacyMethodImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ac implements com.bytedance.ies.web.a.d {
    private Set<String> a;
    private al b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ac(al alVar, Set<String> set) {
        this.a = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = alVar;
    }

    @Override // com.bytedance.ies.web.a.d
    public void call(com.bytedance.ies.web.a.h hVar, JSONObject jSONObject) throws Exception {
        if (this.a.contains(hVar.c)) {
            jSONObject.put("code", "-1");
            return;
        }
        hVar.i = false;
        this.b.a(x.a().c(hVar.c).b(hVar.a).d(hVar.d.toString()).e(hVar.b).a(String.valueOf(hVar.e)).f(hVar.f).g(hVar.g).a());
        j.a("Legacy call forwarded to new bridge: " + hVar.toString());
    }
}
