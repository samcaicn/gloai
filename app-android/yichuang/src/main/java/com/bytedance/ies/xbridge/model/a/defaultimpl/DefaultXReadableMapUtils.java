package com.bytedance.ies.xbridge.model.a.defaultimpl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DefaultXReadableMapUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n2\u0006\u0010\u0007\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0002J\u001a\u0010\u000e\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/ies/xbridge/model/collections/defaultimpl/DefaultXReadableMapUtils;", "", "()V", "TAG", "", "jsonToList", "", "json", "Lorg/json/JSONArray;", "jsonToMap", "", "Lorg/json/JSONObject;", "listToJSON", "list", "mapToJSON", "map", "x-bridge-core-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xbridge.model.a.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DefaultXReadableMapUtils {
    public static final DefaultXReadableMapUtils a = new DefaultXReadableMapUtils();

    private DefaultXReadableMapUtils() {
    }

    public final Map<String, Object> a(JSONObject jSONObject) {
        l.d(jSONObject, "json");
        Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object opt = jSONObject.opt(str);
            if (ZeusTransformUtils.instanceOf(opt, Long.class)) {
                l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                map.put(str, Long.valueOf(jSONObject.optLong(str)));
            } else if (ZeusTransformUtils.instanceOf(opt, Double.class)) {
                l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                map.put(str, Double.valueOf(jSONObject.optDouble(str)));
            } else if (ZeusTransformUtils.instanceOf(opt, Integer.class)) {
                l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                map.put(str, Integer.valueOf(jSONObject.optInt(str)));
            } else if (ZeusTransformUtils.instanceOf(opt, String.class)) {
                l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                map.put(str, jSONObject.optString(str));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                DefaultXReadableMapUtils defaultXReadableMapUtils = a;
                JSONObject optJSONObject = jSONObject.optJSONObject(str);
                l.b(optJSONObject, "json.optJSONObject(key)");
                map.put(str, defaultXReadableMapUtils.a(optJSONObject));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONArray.class)) {
                l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                DefaultXReadableMapUtils defaultXReadableMapUtils2 = a;
                JSONArray optJSONArray = jSONObject.optJSONArray(str);
                l.b(optJSONArray, "json.optJSONArray(key)");
                map.put(str, defaultXReadableMapUtils2.a(optJSONArray));
            } else if (ZeusTransformUtils.instanceOf(opt, Boolean.class)) {
                l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                map.put(str, Boolean.valueOf(jSONObject.optBoolean(str)));
            } else {
                l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
                map.put(str, null);
            }
        }
        return map;
    }

    public final List<Object> a(JSONArray jSONArray) {
        l.d(jSONArray, "json");
        List<Object> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object opt = jSONArray.opt(i);
            if (ZeusTransformUtils.instanceOf(opt, Long.class)) {
                list.add(Long.valueOf(jSONArray.optLong(i)));
            } else if (ZeusTransformUtils.instanceOf(opt, Double.class)) {
                list.add(Double.valueOf(jSONArray.optDouble(i)));
            } else if (ZeusTransformUtils.instanceOf(opt, Integer.class)) {
                list.add(Integer.valueOf(jSONArray.getInt(i)));
            } else if (ZeusTransformUtils.instanceOf(opt, String.class)) {
                list.add(jSONArray.optString(i));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                DefaultXReadableMapUtils defaultXReadableMapUtils = a;
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                l.b(optJSONObject, "json.optJSONObject(index)");
                list.add(defaultXReadableMapUtils.a(optJSONObject));
            } else if (ZeusTransformUtils.instanceOf(opt, JSONArray.class)) {
                DefaultXReadableMapUtils defaultXReadableMapUtils2 = a;
                JSONArray optJSONArray = jSONArray.optJSONArray(i);
                l.b(optJSONArray, "json.optJSONArray(index)");
                list.add(defaultXReadableMapUtils2.a(optJSONArray));
            } else if (ZeusTransformUtils.instanceOf(opt, Boolean.class)) {
                list.add(Boolean.valueOf(jSONArray.optBoolean(i)));
            } else {
                list.add(null);
            }
        }
        return list;
    }
}
