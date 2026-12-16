package com.bytedance.android.live.browser.jsbridge.state.p001b;

import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.BaseStaticState;
import com.bytedance.android.livesdk.u.c.p;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: LogState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0014\u0010\u0004\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/state/static/LogState;", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseStaticState;", "Lcom/google/gson/JsonObject;", "()V", "stateType", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StaticState;", "getStateType", "()Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StaticState;", "currentValue", "params", "Lcom/google/gson/JsonElement;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.h.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LogState extends BaseStaticState<JsonObject> {
    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseState
    public /* synthetic */ IStateObservingService.e d() {
        return (IStateObservingService.e) ZeusTransformUtils.preCheckCast(b(), IStateObservingService.e.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseState
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public JsonObject b(JsonElement jsonElement) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        JsonObject jsonObject = new JsonObject();
        h.a().a(s.class).a(map);
        h.a().a(Room.class).a(map);
        h.a().a(p.class).a(map);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")) != null) {
                jsonObject.addProperty((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            }
        }
        return jsonObject;
    }

    public IStateObservingService.f b() {
        return IStateObservingService.f.LOG;
    }
}
