package com.bytedance.ies.xbridge.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xbridge.model.idl.IDLXDynamic;
import com.bytedance.ies.xbridge.model.idl.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: JsonUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b2\u0006\u0010\u0005\u001a\u00020\nJ\u0014\u0010\u000b\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004J\u001a\u0010\r\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b¨\u0006\u000f"}, d2 = {"Lcom/bytedance/ies/xbridge/utils/JsonUtils;", "", "()V", "jsonToList", "", "json", "Lorg/json/JSONArray;", "jsonToMap", "", "", "Lorg/json/JSONObject;", "listToJSON", "list", "mapToJSON", "map", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class JsonUtils {
    public static final JsonUtils a = new JsonUtils();

    private JsonUtils() {
    }

    public final JSONObject a(Map<String, ? extends Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(map2, "map");
        JSONObject jSONObject = new JSONObject();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object value = entry.getValue();
            if (ZeusTransformUtils.instanceOf(value, Long.class)) {
                jSONObject.put(str, ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
            } else if (ZeusTransformUtils.instanceOf(value, Float.class)) {
                jSONObject.put(str, ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue());
            } else if (ZeusTransformUtils.instanceOf(value, Integer.class)) {
                jSONObject.put(str, ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
            } else if (ZeusTransformUtils.instanceOf(value, Double.class)) {
                jSONObject.put(str, ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doubleValue());
            } else if (ZeusTransformUtils.instanceOf(value, String.class)) {
                jSONObject.put(str, value);
            } else if (ZeusTransformUtils.instanceOf(value, Boolean.class)) {
                jSONObject.put(str, ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
            } else if (ZeusTransformUtils.instanceOf(value, Map.class)) {
                try {
                    jSONObject.put(str, a.a((Map<String, ? extends Object>) ZeusTransformUtils.preCheckCast(value, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                } catch (Exception unused) {
                }
            } else if (ZeusTransformUtils.instanceOf(value, List.class)) {
                jSONObject.put(str, a.a((List<? extends Object>) ZeusTransformUtils.preCheckCast(value, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            } else if (ZeusTransformUtils.instanceOf(value, IDLXDynamic.class)) {
                jSONObject.put(str, a.a((IDLXDynamic) ZeusTransformUtils.preCheckCast(value, IDLXDynamic.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            }
        }
        return jSONObject;
    }

    public final JSONArray a(List<? extends Object> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(list2, "list");
        JSONArray jSONArray = new JSONArray();
        for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
            if (ZeusTransformUtils.instanceOf(obj, Float.class)) {
                jSONArray.put(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue());
            } else if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
                jSONArray.put(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
            } else if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
                jSONArray.put(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
            } else if (ZeusTransformUtils.instanceOf(obj, Double.class)) {
                jSONArray.put(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doubleValue());
            } else if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                jSONArray.put(obj);
            } else if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
                jSONArray.put(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
            } else if (ZeusTransformUtils.instanceOf(obj, Map.class)) {
                try {
                    JsonUtils jsonUtils = a;
                    if (obj == null) {
                        throw new u("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    }
                    jSONArray.put(jsonUtils.a((Map<String, ? extends Object>) ZeusTransformUtils.preCheckCast(obj, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                } catch (Exception unused) {
                }
            } else if (ZeusTransformUtils.instanceOf(obj, List.class)) {
                JsonUtils jsonUtils2 = a;
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                }
                jSONArray.put(jsonUtils2.a((List<? extends Object>) ZeusTransformUtils.preCheckCast(obj, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            } else if (ZeusTransformUtils.instanceOf(obj, IDLXDynamic.class)) {
                jSONArray.put(a.a((IDLXDynamic) ZeusTransformUtils.preCheckCast(obj, IDLXDynamic.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            }
        }
        return jSONArray;
    }
}
