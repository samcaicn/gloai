package com.bytedance.android.annie.bridge.method;

import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: CanIUseMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0094\u0002J\b\u0010\f\u001a\u00020\bH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/CanIUseMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lorg/json/JSONObject;", "", "jsBridgeManager", "Lcom/bytedance/android/annie/bridge/JSBridgeManager;", "(Lcom/bytedance/android/annie/bridge/JSBridgeManager;)V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CanIUseMethod extends com.bytedance.ies.web.jsbridge2.e<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final JSBridgeManager f1121a;

    public void onTerminate() {
    }

    public CanIUseMethod(JSBridgeManager jSBridgeManager) {
        this.f1121a = jSBridgeManager;
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        List<String> e;
        kotlin.jvm.internal.l.d(jSONObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String optString = jSONObject.optString("method");
        JSONObject jSONObject2 = new JSONObject();
        JSBridgeManager jSBridgeManager = this.f1121a;
        jSONObject2.put("isAvailable", (jSBridgeManager == null || (e = jSBridgeManager.e()) == null || !e.contains(optString)) ? 0 : 1);
        finishWithResult(jSONObject2);
    }
}
