package com.bytedance.ies.web.jsbridge2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: IESSupportRawMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class p extends d {
    private com.bytedance.ies.web.a.d b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(com.bytedance.ies.web.a.d dVar) {
        this.b = (com.bytedance.ies.web.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.ies.web.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.ies.web.jsbridge2.d
    public void a(x xVar, ad adVar) throws Exception {
        com.bytedance.ies.web.a.h hVar = new com.bytedance.ies.web.a.h();
        hVar.c = xVar.d;
        hVar.d = new JSONObject(xVar.e);
        hVar.b = xVar.f;
        hVar.a = xVar.c;
        hVar.e = 0;
        hVar.f = xVar.g;
        hVar.g = xVar.h;
        hVar.i = true;
        if (adVar.a() != null) {
            hVar.h = adVar.a().toString();
        }
        JSONObject jSONObject = new JSONObject();
        j.a("Invoking legacy method with: " + hVar.toString());
        try {
            this.b.call(hVar, jSONObject);
        } catch (Exception unused) {
        }
        if (!hVar.i) {
            j.a("No need for callback: " + hVar.toString());
            return;
        }
        adVar.a(jSONObject.toString());
        if (j.a()) {
            if (jSONObject.optInt("code", 0) == 1) {
                j.a("Method succeed with: " + hVar.toString());
                return;
            }
            j.a("No need for callback, but error occurred: " + hVar.toString());
        }
    }
}
