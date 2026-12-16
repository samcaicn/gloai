package com.bytedance.android.live.browser.jsbridge.state.p001b;

import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.BaseStaticState;
import com.bytedance.ies.sdk.widgets.a;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DouPlusState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/state/static/DouPlusState;", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseStaticState;", "Lcom/google/gson/JsonObject;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "stateType", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StaticState;", "getStateType", "()Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StaticState;", "currentValue", "params", "Lcom/google/gson/JsonElement;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.h.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DouPlusState extends BaseStaticState<JsonObject> {

    /* renamed from: b, reason: collision with root package name */
    private final a f2683b;

    public DouPlusState(a aVar) {
        l.d(aVar, "dataCenter");
        this.f2683b = aVar;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseState
    public /* synthetic */ IStateObservingService.e d() {
        return (IStateObservingService.e) ZeusTransformUtils.preCheckCast(b(), IStateObservingService.e.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseState
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public JsonObject b(JsonElement jsonElement) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("enter_from_dou_plus", (Boolean) ZeusTransformUtils.preCheckCast(this.f2683b.b("enter_from_dou_plus", false), Boolean.class, "com.byted.broadcast.lite"));
        jsonObject.addProperty("enter_from_effect_ad", (Boolean) ZeusTransformUtils.preCheckCast(this.f2683b.b("enter_from_effect_ad", false), Boolean.class, "com.byted.broadcast.lite"));
        HashMap hashMap = (HashMap) ZeusTransformUtils.preCheckCast(this.f2683b.b("live_douplus_log_extra", new HashMap()), HashMap.class, "com.byted.broadcast.lite");
        if (hashMap == null) {
            hashMap = new HashMap();
        }
        JsonElement jsonTree = c().toJsonTree(hashMap);
        l.b(jsonTree, "gson.toJsonTree(douPlusExtra)");
        jsonObject.add("live_douplus_log_extra", (JsonElement) ZeusTransformUtils.preCheckCast(jsonTree.getAsJsonObject(), JsonElement.class, "com.byted.broadcast.lite"));
        HashMap hashMap2 = (HashMap) ZeusTransformUtils.preCheckCast(this.f2683b.b("live_effect_ad_log_extra_map", new HashMap()), HashMap.class, "com.byted.broadcast.lite");
        if (hashMap2 == null) {
            hashMap2 = new HashMap();
        }
        JsonElement jsonTree2 = c().toJsonTree(hashMap2);
        l.b(jsonTree2, "gson.toJsonTree(adLogExtra)");
        jsonObject.add("live_effect_ad_log_extra_map", (JsonElement) ZeusTransformUtils.preCheckCast(jsonTree2.getAsJsonObject(), JsonElement.class, "com.byted.broadcast.lite"));
        return jsonObject;
    }

    public IStateObservingService.f b() {
        return IStateObservingService.f.DOU_PLUS;
    }
}
