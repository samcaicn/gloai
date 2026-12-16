package com.bytedance.android.annie.bridge.method;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.annie.service.scheme.AnnieSchemeHandlerService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: OpenLiveMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class r implements com.bytedance.ies.web.a.d {

    /* renamed from: a, reason: collision with root package name */
    protected WeakReference<Context> f1208a;

    public r(WeakReference<Context> weakReference) {
        this.f1208a = weakReference;
    }

    public void call(com.bytedance.ies.web.a.h hVar, JSONObject jSONObject) throws Exception {
        jSONObject.put("code", 0);
        String optString = hVar.d.optString("type");
        if (TextUtils.isEmpty(optString)) {
            jSONObject.put("code", 0);
            return;
        }
        JSONObject jSONObject2 = hVar.d.has("args") ? hVar.d.getJSONObject("args") : null;
        if ("scheme".equals(optString)) {
            a(jSONObject2, jSONObject);
        }
    }

    private void a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject == null) {
            jSONObject2.put("code", 0);
            return;
        }
        String string = jSONObject.getString("url");
        Context context = (Context) ZeusTransformUtils.preCheckCast(this.f1208a.get(), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            AnnieSchemeHandlerService.f1876a.a(context, Uri.parse(string));
        }
    }
}
