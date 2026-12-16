package com.bytedance.bdinstall.f;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HarmonyLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class q {
    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(JSONObject jSONObject) {
        boolean D = com.bytedance.bdinstall.l.p.D();
        try {
            jSONObject.put("os", D ? "Harmony" : "Android");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (D) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("os_api", com.bytedance.bdinstall.l.u.a("hw_sc.build.os.apiversion"));
                jSONObject2.put("os_version", com.bytedance.bdinstall.l.u.a("hw_sc.build.platform.version"));
                jSONObject2.put("release_type", com.bytedance.bdinstall.l.u.a("hw_sc.build.os.releasetype"));
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                jSONObject.put("harmony", jSONObject2);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }
}
