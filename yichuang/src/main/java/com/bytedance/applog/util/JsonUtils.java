package com.bytedance.applog.util;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.log.LoggerImpl;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class JsonUtils {
    private static boolean commonCompare(Object obj, Object obj2, String str) {
        return (obj != null || obj2 == null) && (obj == null || obj2 != null);
    }

    public static boolean compareJsons(JSONObject jSONObject, JSONObject jSONObject2, String str) throws JSONException {
        if (!commonCompare(jSONObject, jSONObject2, str)) {
            return false;
        }
        if (jSONObject != null && jSONObject.length() != jSONObject2.length()) {
            return false;
        }
        Iterator<String> keys = jSONObject.keys();
        boolean z = true;
        while (keys.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            z = compareJsons(jSONObject.get(str2), jSONObject2.get(str2), str2);
            if (!z) {
                break;
            }
        }
        return z;
    }

    private static boolean compareJsons(Object obj, Object obj2, String str) throws JSONException {
        if (!commonCompare(obj, obj2, str)) {
            return false;
        }
        if (ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
            return compareJsons((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (JSONObject) ZeusTransformUtils.preCheckCast(obj2, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
        }
        if (ZeusTransformUtils.instanceOf(obj, JSONArray.class)) {
            return compareJsons((JSONArray) ZeusTransformUtils.preCheckCast(obj, JSONArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (JSONArray) ZeusTransformUtils.preCheckCast(obj2, JSONArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
        }
        if (obj.getClass() != obj2.getClass()) {
            return false;
        }
        return compareJsons(obj.toString(), obj2.toString(), str);
    }

    private static boolean compareJsons(JSONArray jSONArray, JSONArray jSONArray2, String str) throws JSONException {
        if (!commonCompare(jSONArray, jSONArray2, str)) {
            return false;
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object obj = jSONArray.get(i);
            if (hashMap.containsKey(obj) && hashMap.get(obj) != null) {
                hashMap.put(obj, Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(hashMap.get(obj), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() + 1));
            } else {
                hashMap.put(obj, 1);
            }
        }
        HashMap hashMap2 = new HashMap();
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            Object obj2 = jSONArray2.get(i2);
            if (hashMap2.containsKey(obj2) && hashMap2.get(obj2) != null) {
                hashMap2.put(obj2, Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(hashMap2.get(obj2), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() + 1));
            } else {
                hashMap2.put(obj2, 1);
            }
        }
        if (hashMap.size() != hashMap2.size()) {
            return false;
        }
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!((Integer) ZeusTransformUtils.preCheckCast(entry.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equals((Integer) ZeusTransformUtils.preCheckCast(hashMap2.get(entry.getKey()), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return false;
            }
        }
        return true;
    }

    private static boolean compareJsons(String str, String str2, String str3) {
        return commonCompare(str, str2, str3) && str.equals(str2);
    }

    public static boolean paramValueCheck(JSONObject jSONObject, Class<?>[] clsArr, Class<?>[] clsArr2) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            Object obj = jSONObject.get((String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (obj == null) {
                return false;
            }
            if (ZeusTransformUtils.instanceOf(obj, JSONArray.class)) {
                JSONArray jSONArray = (JSONArray) ZeusTransformUtils.preCheckCast(obj, JSONArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object obj2 = jSONArray.get(i);
                    if (clsArr2 != null && !arrayContains(clsArr2, obj2.getClass())) {
                        return false;
                    }
                }
            } else if (clsArr != null && !arrayContains(clsArr, obj.getClass())) {
                return false;
            }
        }
        return true;
    }

    private static <T> boolean arrayContains(T[] tArr, T t) {
        for (T t2 : tArr) {
            if (t2 == t) {
                return true;
            }
        }
        return false;
    }

    public static JSONObject mergeJsonObject(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return jSONObject2;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                jSONObject2.put(str, jSONObject.opt(str));
            } catch (JSONException e) {
                LoggerImpl.global().error(Collections.singletonList("JsonUtils"), "Merge json interrupted.", e, new Object[0]);
            }
        }
        return jSONObject2;
    }

    public static boolean isJsonArrayEmpty(JSONArray jSONArray) {
        return jSONArray == null || jSONArray.length() == 0;
    }

    public static boolean jsonContainsAll(JSONObject jSONObject, Set<String> set) {
        Iterator it = ((Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            if (!jSONObject.has((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return false;
            }
        }
        return true;
    }
}
