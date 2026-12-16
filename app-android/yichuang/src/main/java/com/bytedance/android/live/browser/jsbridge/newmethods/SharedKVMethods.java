package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.content.Context;
import android.content.SharedPreferences;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: SharedKVMethods.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0002J\u0019\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/SharedKVMethods;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lorg/json/JSONObject;", "()V", "spName", "", "getJSONResult", "code", "", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "property", "Landroid/content/SharedPreferences;", "propertyEditor", "Landroid/content/SharedPreferences$Editor;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bk, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SharedKVMethods extends com.bytedance.ies.web.jsbridge2.f<JSONObject, JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    private final String f2945a = "live_share_js_kv_methods";

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    private final SharedPreferences.Editor a(com.bytedance.ies.web.jsbridge2.g gVar) {
        SharedPreferences.Editor edit = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences(this.f2945a, 0).edit();
        kotlin.jvm.internal.l.b(edit, "context.context.getShare…text.MODE_PRIVATE).edit()");
        return edit;
    }

    private final SharedPreferences b(com.bytedance.ies.web.jsbridge2.g gVar) {
        SharedPreferences sharedPreferences = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSharedPreferences(this.f2945a, 0);
        kotlin.jvm.internal.l.b(sharedPreferences, "context.context.getShare…me, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    public JSONObject a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(jSONObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String optString = jSONObject.optString("key");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return a(0);
        }
        int optInt = jSONObject.optInt("action");
        if (optInt == 1) {
            a(gVar).putString(optString, jSONObject.optString("value")).commit();
            return a(1);
        }
        if (optInt == 2) {
            JSONObject a2 = a(this, 0, 1, null);
            a2.put("value", b(gVar).getString(optString, ""));
            return a2;
        }
        if (optInt == 3) {
            a(gVar).remove(optString).commit();
            return a(1);
        }
        return a(0);
    }

    static /* synthetic */ JSONObject a(SharedKVMethods sharedKVMethods, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return sharedKVMethods.a(i);
    }

    private final JSONObject a(int i) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        return jSONObject;
    }
}
