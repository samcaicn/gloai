package com.bytedance.android.annie.bridge;

import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.o;
import kotlin.p;
import org.json.JSONObject;

/* compiled from: BridgePiperDataOptimization.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/annie/bridge/BridgePiperDataOptimization;", "", "()V", "MODE_NORMAL", "", "MODE_PIPER_DATA", "REQUEST_INVOKE_BACK_MODE", "", "RESPONSE_INVOKE_BACK_MODE", "addFlag", "", "params", "Lcom/google/gson/JsonObject;", "response", "Lorg/json/JSONObject;", "openInvokeBackOpt", "", "mode", "(Ljava/lang/Integer;)Z", "usePiperData", "data", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class BridgePiperDataOptimization {

    /* renamed from: a, reason: collision with root package name */
    public static final BridgePiperDataOptimization f991a = new BridgePiperDataOptimization();

    private BridgePiperDataOptimization() {
    }

    public final void a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            o.a aVar = o.a;
            if (f991a.a(jSONObject != null ? Integer.valueOf(jSONObject.optInt("jsb_invoke_back_mode", 0)) : null) && jSONObject2 != null) {
                jSONObject2.putOpt("__jsb_invoke_back_mode", 1);
            }
            o.f(ab.a);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
    }

    public final void a(JsonObject jsonObject, JsonObject jsonObject2) {
        JsonPrimitive asJsonPrimitive;
        Number asNumber;
        try {
            o.a aVar = o.a;
            ab abVar = null;
            if (jsonObject != null && (asJsonPrimitive = jsonObject.getAsJsonPrimitive("jsb_invoke_back_mode")) != null) {
                if (!asJsonPrimitive.isNumber()) {
                    asJsonPrimitive = null;
                }
                if (asJsonPrimitive != null && (asNumber = asJsonPrimitive.getAsNumber()) != null) {
                    if (!f991a.a(Integer.valueOf(asNumber.intValue()))) {
                        asNumber = null;
                    }
                    if (asNumber != null && jsonObject2 != null) {
                        jsonObject2.addProperty("__jsb_invoke_back_mode", asNumber);
                        abVar = ab.a;
                    }
                }
            }
            o.f(abVar);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
    }

    private final boolean a(Integer num) {
        return num != null && num.intValue() > 0;
    }

    public final boolean a(JSONObject jSONObject) {
        kotlin.jvm.internal.l.d(jSONObject, "data");
        try {
            o.a aVar = o.a;
            return f991a.a(Integer.valueOf(jSONObject.optInt("__jsb_invoke_back_mode", 0)));
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
            return false;
        }
    }
}
