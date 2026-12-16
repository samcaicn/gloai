package com.bytedance.android.live.core.setting.v2.strategy;

import com.bytedance.android.live.core.setting.v2.cache.ICacheManger;
import com.bytedance.android.live.core.setting.v2.helper.SettingGsonHelper;
import com.bytedance.android.live.core.setting.v2.tools.SettingReportMonitor;
import com.bytedance.android.live.core.setting.v2.tools.SettingV2Monitor;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.android.live.core.setting.v2.vo.CacheSettingVo;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ColdUpdateStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016J@\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0016J&\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J2\u0010\u000e\u001a\u00020\f2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/strategy/ColdUpdateStrategy;", "Lcom/bytedance/android/live/core/setting/v2/strategy/IUpdateStrategy;", "()V", "printLog", "", "deleteMap", "", "", "", "updateOrAdd", "printMonitor", "isSuccess", "", "isFull", "update", "settings", "Lcom/google/gson/JsonObject;", "extra", "cacheSettingVo", "Lcom/bytedance/android/live/core/setting/v2/vo/CacheSettingVo;", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.a.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ColdUpdateStrategy implements IUpdateStrategy {
    public void a(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
    }

    @Override // com.bytedance.android.live.core.setting.v2.strategy.IUpdateStrategy
    public boolean update(JsonObject jsonObject, JsonObject jsonObject2, CacheSettingVo cacheSettingVo) {
        JsonElement jsonElement;
        SettingReportMonitor.f3543a.a("ColdStrategy_gson");
        boolean a2 = l.a((jsonObject2 == null || (jsonElement = jsonObject2.get("setting_update_mode")) == null) ? null : jsonElement.getAsString(), "full");
        if (a2) {
            SettingIncStrategy.f3547a.a().b();
        }
        Map<String, ? extends Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        if (jsonObject != null) {
            Object fromJson = SettingGsonHelper.f3529a.a().fromJson(jsonObject.toString(), new a().getType());
            l.b(fromJson, "SettingGsonHelper.mGson.…<String, Any>>() {}.type)");
            map = (Map) ZeusTransformUtils.preCheckCast(fromJson, Map.class, "com.byted.broadcast.lite");
            map.remove("_setting_extra");
        }
        if (jsonObject2 != null) {
            JsonObject asJsonObject = jsonObject2.getAsJsonObject("to_delete_keys");
            String jsonObject3 = asJsonObject != null ? asJsonObject.toString() : null;
            if (jsonObject3 != null) {
                Object fromJson2 = SettingGsonHelper.f3529a.a().fromJson(jsonObject3, new b().getType());
                l.b(fromJson2, "SettingGsonHelper.mGson.…<String, Any>>() {}.type)");
                map2 = (Map) ZeusTransformUtils.preCheckCast(fromJson2, Map.class, "com.byted.broadcast.lite");
            }
        }
        SettingReportMonitor.f3543a.b("ColdStrategy_gson");
        boolean update = update(map2, map);
        a(update, a2, map2, map);
        return update;
    }

    /* compiled from: ColdUpdateStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00050\u0001¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/core/setting/v2/strategy/ColdUpdateStrategy$update$1$1", "Lcom/google/gson/reflect/TypeToken;", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "live-setting_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.setting.a.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends TypeToken<HashMap<String, Object>> {
        a() {
        }
    }

    /* compiled from: ColdUpdateStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00050\u0001¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/core/setting/v2/strategy/ColdUpdateStrategy$update$2$1$1", "Lcom/google/gson/reflect/TypeToken;", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "live-setting_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.setting.a.d.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends TypeToken<HashMap<String, Object>> {
        b() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean update(Map<String, ? extends Object> deleteMap, Map<String, ? extends Object> updateOrAdd) {
        Map map;
        Map<String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(deleteMap, Map.class, "com.byted.broadcast.lite");
        Map<String, ? extends Object> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(updateOrAdd, Map.class, "com.byted.broadcast.lite");
        SettingReportMonitor.f3543a.a("ColdStrategy_update_SP");
        a(map2, map3);
        Map map4 = null;
        if (map2 != null) {
            map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            Iterator<Map.Entry<String, ? extends Object>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if ((entry.getKey() == null || entry.getValue() == null) ? false : true) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            map = null;
        }
        if (map3 != null) {
            map4 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            Iterator<Map.Entry<String, ? extends Object>> it2 = map3.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if ((entry2.getKey() == null || entry2.getValue() == null) ? false : true) {
                    map4.put(entry2.getKey(), entry2.getValue());
                }
            }
        }
        boolean update = map != null ? SettingIncStrategy.f3547a.a().update(ICacheManger.a.LOCAL_CACHE, ICacheManger.b.MINUS, map) : true;
        boolean update2 = map4 != null ? SettingIncStrategy.f3547a.a().update(ICacheManger.a.LOCAL_CACHE, ICacheManger.b.PLUS, map4) : true;
        SettingReportMonitor.f3543a.b("ColdStrategy_update_SP");
        SettingReportMonitor.f3543a.a("ColdStrategy_memory");
        if (map4 != null) {
            SettingIncStrategy.f3547a.a().update(ICacheManger.a.OBJECT, ICacheManger.b.MINUS, map4);
            SettingIncStrategy.f3547a.a().update(ICacheManger.a.TRANSIENT, ICacheManger.b.MINUS, map4);
        }
        if (map != null) {
            SettingIncStrategy.f3547a.a().update(ICacheManger.a.OBJECT, ICacheManger.b.MINUS, map);
            SettingIncStrategy.f3547a.a().update(ICacheManger.a.TRANSIENT, ICacheManger.b.MINUS, map);
        }
        SettingReportMonitor.f3543a.b("ColdStrategy_memory");
        return update2 && update;
    }

    public void a(boolean z, boolean z2, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        l.d(map3, "deleteMap");
        l.d(map4, "updateOrAdd");
        SettingV2Monitor.a(!z ? 1 : 0, z2 ? "full" : "incr", "clod", SettingReportMonitor.f3543a.c("ColdStrategy_gson"), map4.size(), map3.size(), "update数据");
    }
}
