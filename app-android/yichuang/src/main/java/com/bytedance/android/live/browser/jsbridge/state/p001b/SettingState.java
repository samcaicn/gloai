package com.bytedance.android.live.browser.jsbridge.state.p001b;

import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.BaseStaticState;
import com.bytedance.android.live.core.setting.n;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SettingState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rR\u0014\u0010\u0004\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/state/static/SettingState;", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseStaticState;", "Lcom/google/gson/JsonObject;", "()V", "stateType", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StaticState;", "getStateType", "()Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StaticState;", "currentValue", "params", "Lcom/google/gson/JsonElement;", "getSettingValueFromKey", "key", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.h.b.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SettingState extends BaseStaticState<JsonObject> {
    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseState
    public /* synthetic */ IStateObservingService.e d() {
        return (IStateObservingService.e) ZeusTransformUtils.preCheckCast(b(), IStateObservingService.e.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseState
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public JsonObject b(JsonElement jsonElement) {
        if (jsonElement == null) {
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast((JsonArray) ZeusTransformUtils.preCheckCast(jsonElement, JsonArray.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            JsonElement jsonElement2 = (JsonElement) ZeusTransformUtils.preCheckCast(it.next(), JsonElement.class, "com.byted.broadcast.lite");
            l.b(jsonElement2, "je");
            String asString = jsonElement2.getAsString();
            String asString2 = jsonElement2.getAsString();
            l.b(asString2, "je.asString");
            jsonObject.add(asString, a(asString2));
        }
        return jsonObject;
    }

    public IStateObservingService.f b() {
        return IStateObservingService.f.SETTING;
    }

    public final JsonElement a(String str) {
        JsonElement jsonTree;
        l.d(str, "key");
        Gson c2 = n.c();
        Object a2 = n.a("key_ttlive_sdk_setting", str);
        JsonElement jsonElement = (JsonElement) ZeusTransformUtils.preCheckCast((Object) null, JsonElement.class, "com.byted.broadcast.lite");
        if (a2 == null) {
            return jsonElement;
        }
        if (ZeusTransformUtils.instanceOf(a2, JSONObject.class)) {
            jsonTree = c2.toJsonTree(c2.fromJson(a2.toString(), Object.class));
        } else if (ZeusTransformUtils.instanceOf(a2, JSONArray.class)) {
            jsonTree = c2.toJsonTree(c2.fromJson(a2.toString(), new a().getType()));
        } else if (ZeusTransformUtils.instanceOf(a2, Boolean.class)) {
            if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                jsonTree = c2.toJsonTree(1);
            } else {
                jsonTree = c2.toJsonTree(0);
            }
        } else {
            jsonTree = c2.toJsonTree(a2);
        }
        return jsonTree;
    }

    /* compiled from: SettingState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/browser/jsbridge/state/static/SettingState$getSettingValueFromKey$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h.b.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends TypeToken<List<? extends Object>> {
        a() {
        }
    }
}
