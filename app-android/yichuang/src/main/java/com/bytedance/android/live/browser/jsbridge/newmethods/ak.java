package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.monitor.a.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: LynxMonitorMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ak extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        String optString = jSONObject.optString("url");
        JSONObject optJSONObject = jSONObject.optJSONObject("metrics");
        JSONObject optJSONObject2 = jSONObject.optJSONObject("extra");
        String optString2 = optJSONObject2 != null ? optJSONObject2.optString("event_name") : "";
        com.bytedance.android.monitor.g.d.b().a(a.a());
        com.bytedance.android.monitor.g.d.b().a(optString, optString2, (JSONObject) null, (JSONObject) null, optJSONObject, optJSONObject2, 3);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LynxMonitorMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a extends b.a {

        /* renamed from: c, reason: collision with root package name */
        private static a f2881c;

        private a() {
            this.b = com.bytedance.android.monitor.g.e.b();
            this.b.a("");
            this.a = new com.bytedance.android.monitor.g.c() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.ak.a.1
                public void a(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
                    com.bytedance.android.live.core.monitor.f.a(str, i, jSONObject, jSONObject2);
                }
            };
            this.a.a(String.valueOf(((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appId()));
        }

        public static a a() {
            if (f2881c == null) {
                synchronized (a.class) {
                    if (f2881c == null) {
                        f2881c = new a();
                    }
                }
            }
            return f2881c;
        }
    }
}
