package com.bytedance.android.live.browser.jsbridge.a.p000b;

import com.bytedance.android.annie.api.d.subscribe.IDataProvider;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SettingsState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/annie_state/static/SettingsState;", "Lcom/bytedance/android/annie/api/data/subscribe/IDataProvider;", "Lcom/google/gson/JsonObject;", "()V", "currentValue", "getSettingValueFromKey", "Lcom/google/gson/JsonElement;", "key", "", "getValueByKey", "split", "", "toFrozenState", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.a.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SettingsState implements IDataProvider<JsonObject> {
    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public char b() {
        return ':';
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public JsonObject d() {
        return null;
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
    public IDataProvider<JsonObject> c() {
        return (IDataProvider) ZeusTransformUtils.preCheckCast(this, IDataProvider.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement b(String str) {
        l.d(str, "key");
        JsonObject jsonObject = new JsonObject();
        Iterator a2 = s.r((Iterable) ZeusTransformUtils.preCheckCast(n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), new String[]{":"}, false, 0, 6, (Object) null), Iterable.class, "com.byted.broadcast.lite")).a();
        while (a2.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(a2.next(), String.class, "com.byted.broadcast.lite");
            jsonObject.add(str2, a(str2));
        }
        return (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject, JsonElement.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public String c_() {
        return IStateObservingService.f.SETTING.getI();
    }

    private final JsonElement a(String str) {
        JsonElement jsonTree;
        Gson c2 = com.bytedance.android.live.core.setting.n.c();
        Object a2 = com.bytedance.android.live.core.setting.n.a("key_ttlive_sdk_setting", str);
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

    /* compiled from: SettingsState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/browser/jsbridge/annie_state/static/SettingsState$getSettingValueFromKey$1", "Lcom/google/gson/reflect/TypeToken;", "", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.a.b.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends TypeToken<List<? extends Object>> {
        a() {
        }
    }
}
