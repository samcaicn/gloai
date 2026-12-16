package com.apmplus.sdk.cloudmessage.a;

import com.monitor.cloudmessage.h.d;
import org.json.JSONObject;

/* compiled from: AlogMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b {
    public static void a(String str) {
        if (d.a()) {
            d.a("AlogUploadTag", new String[]{str, ""});
        }
    }

    public static JSONObject a(boolean z, int i, Exception exc, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("success", z);
            jSONObject.put("code", i);
            if (exc != null) {
                jSONObject.put("exception", exc.getMessage() + com.monitor.cloudmessage.h.a.a(exc));
                jSONObject.put("exception_object", exc);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
