package com.bytedance.android.livesdk.jsbridge.methods;

import android.content.Context;
import com.bytedance.android.live.core.verify.b.c;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: OcrUploadPhotoMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class v extends com.bytedance.ies.web.jsbridge2.e<a, JSONObject> {

    /* compiled from: OcrUploadPhotoMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        @SerializedName("type")
        public String a;

        @SerializedName("params")
        public com.bytedance.android.livesdk.ar.b.a b;

        @SerializedName("compress")
        public int c;
    }

    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        com.bytedance.android.live.core.verify.c.c.a(0).a(new c.a().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(aVar.b != null ? aVar.b.c : null).d(aVar.b != null ? aVar.b.b : "identity_code").c(aVar.b != null ? aVar.b.a : null).a(aVar.c).b(aVar.a).a(new IHostOCRApiProxy.OCRProxyCallback() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$v$FabYh0htV6n49Jx3XVllENBTg9I
            @Override // com.bytedance.android.livehostapi.business.IHostOCRApiProxy.OCRProxyCallback
            public final void onDetectOCRFinish(int i, int i2, String str, JSONObject jSONObject) {
                v.this.a(i, i2, str, jSONObject);
            }
        }).a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, int i2, String str, JSONObject jSONObject) {
        if (i == -10000 && str.equals("error_ocr_system")) {
            finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(-1000, "ocr service proxy is unavaliable"));
        } else if (jSONObject == null) {
            finishWithResult(a(i, str));
        } else {
            finishWithResult(a(i, str, jSONObject));
        }
    }

    private JSONObject a(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status_code", i);
            jSONObject.put("message", str);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private JSONObject a(int i, String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("status_code", i);
            jSONObject2.put("message", str);
            jSONObject2.put("data", jSONObject);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }
}
