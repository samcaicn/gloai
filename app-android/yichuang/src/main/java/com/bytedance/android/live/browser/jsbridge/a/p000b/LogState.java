package com.bytedance.android.live.browser.jsbridge.a.p000b;

import com.bytedance.android.annie.api.d.subscribe.IDataProvider;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.livesdk.u.c.p;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LogState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\f\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/annie_state/static/LogState;", "Lcom/bytedance/android/annie/api/data/subscribe/IDataProvider;", "Lcom/google/gson/JsonObject;", "()V", "currentValue", "key", "", "split", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.a.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LogState implements IDataProvider<JsonObject> {
    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public char b() {
        return ',';
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement a(String str, JsonElement jsonElement) {
        l.d(str, "keyParam");
        l.d(jsonElement, "element");
        return IDataProvider.b.a(this, str, jsonElement);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement a(List<String> list, JsonElement jsonElement) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "paths");
        l.d(jsonElement, "element");
        return IDataProvider.b.a(this, (List<String>) list2, jsonElement);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement b(String str) {
        l.d(str, "key");
        return IDataProvider.b.a(this, str);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public IDataProvider<JsonObject> c() {
        return IDataProvider.b.b(this);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public JsonObject d() {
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

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public String c_() {
        return IStateObservingService.f.LOG.getI();
    }
}
