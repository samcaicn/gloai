package com.bytedance.applog.sampling;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.log.LoggerImpl;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class EventSamplingLoader {
    public static final String DEFAULT_SP_NAME = "sampling_list";
    public static final String KEY_SAMPLING_ITEM_ARRAY = "samplings";
    private static final String KEY_SAMPLING_ITEM_EVENTS = "events";
    private static final String KEY_SAMPLING_ITEM_METHOD = "sampling_method";
    private static final String KEY_SAMPLING_ITEM_PARAM_KEYS = "param_keys";
    private static final String KEY_SAMPLING_ITEM_PARAM_KEY_VALUES = "param_key_values";
    public static final String KEY_SAMPLING_ITEM_RATE = "sampling_rate";
    public static final String KEY_SAMPLING_LIST = "sampling_list";
    private static final String TAG = "EventSamplingLoader";

    public static EventSampling parseEventSamplingFromJson(Context context, String str, JSONObject jSONObject, EventSampling eventSampling) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jSONObject == null) {
            return eventSampling;
        }
        try {
            EventSampling eventSampling2 = new EventSampling();
            eventSampling2.setSamplingVersion(jSONObject.optInt(EventSampling.KEY_SAMPLING_VERSION, 0));
            JSONArray optJSONArray = jSONObject.optJSONArray(KEY_SAMPLING_ITEM_ARRAY);
            loadSamplingMapFromJsonArray(eventSampling2, optJSONArray);
            if (eventSampling == null || eventSampling2.getSamplingVersion() > eventSampling.getSamplingVersion()) {
                if (TextUtils.isEmpty(str)) {
                    str = "sampling_list";
                }
                SharedPreferences.Editor edit = context2.getSharedPreferences(str, 0).edit();
                edit.putInt(EventSampling.KEY_SAMPLING_VERSION, eventSampling2.getSamplingVersion());
                if (optJSONArray != null) {
                    edit.putString(KEY_SAMPLING_ITEM_ARRAY, optJSONArray.toString());
                }
                edit.apply();
                return eventSampling2;
            }
        } catch (Throwable th) {
            LoggerImpl.global().error(12, "parseEventSamplingFromServer", th, new Object[0]);
        }
        return eventSampling;
    }

    public static EventSampling parseEventSamplingFromLocal(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        EventSampling eventSampling = new EventSampling();
        if (TextUtils.isEmpty(str)) {
            str = "sampling_list";
        }
        SharedPreferences sharedPreferences = context2.getSharedPreferences(str, 0);
        eventSampling.setSamplingVersion(sharedPreferences.getInt(EventSampling.KEY_SAMPLING_VERSION, 0));
        String string = sharedPreferences.getString(KEY_SAMPLING_ITEM_ARRAY, null);
        if (!TextUtils.isEmpty(string)) {
            try {
                loadSamplingMapFromJsonArray(eventSampling, new JSONArray(string));
            } catch (Throwable th) {
                LoggerImpl.global().error(12, "parseEventSamplingFromLocal", th, new Object[0]);
            }
        }
        return eventSampling;
    }

    private static void loadSamplingMapFromJsonArray(EventSampling eventSampling, JSONArray jSONArray) {
        JSONObject jSONObject;
        Iterator<String> it;
        JSONObject jSONObject2;
        Iterator<String> it2;
        Object opt;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2 == null || jSONArray.length() <= 0) {
            return;
        }
        eventSampling.setConfigJson(jSONArray);
        int i = 0;
        while (i < jSONArray.length()) {
            try {
                JSONObject optJSONObject = jSONArray2.optJSONObject(i);
                if (optJSONObject != null) {
                    int optInt = optJSONObject.optInt(KEY_SAMPLING_ITEM_RATE);
                    int optInt2 = optJSONObject.optInt(KEY_SAMPLING_ITEM_METHOD);
                    HashSet hashSet = new HashSet();
                    JSONArray optJSONArray = optJSONObject.optJSONArray("events");
                    if (optJSONArray != null && optJSONArray.length() > 0) {
                        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                            String optString = optJSONArray.optString(i2);
                            if (!TextUtils.isEmpty(optString)) {
                                hashSet.add(optString);
                            }
                        }
                    }
                    HashMap hashMap = new HashMap();
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject(KEY_SAMPLING_ITEM_PARAM_KEYS);
                    if (optJSONObject2 != null) {
                        Iterator<String> keys = optJSONObject2.keys();
                        while (keys.hasNext()) {
                            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (!TextUtils.isEmpty(str)) {
                                JSONArray optJSONArray2 = optJSONObject2.optJSONArray(str);
                                if (optJSONArray2 == null || optJSONArray2.length() <= 0) {
                                    jSONObject3 = optJSONObject2;
                                } else {
                                    ArrayList arrayList = new ArrayList();
                                    int i3 = 0;
                                    while (i3 < optJSONArray2.length()) {
                                        JSONArray optJSONArray3 = optJSONArray2.optJSONArray(i3);
                                        if (optJSONArray3 == null || optJSONArray3.length() <= 0) {
                                            jSONObject4 = optJSONObject2;
                                        } else {
                                            HashSet hashSet2 = new HashSet();
                                            jSONObject4 = optJSONObject2;
                                            for (int i4 = 0; i4 < optJSONArray3.length(); i4++) {
                                                String optString2 = optJSONArray3.optString(i4);
                                                if (!TextUtils.isEmpty(optString2)) {
                                                    hashSet2.add(optString2);
                                                }
                                            }
                                            arrayList.add(hashSet2);
                                        }
                                        i3++;
                                        optJSONObject2 = jSONObject4;
                                    }
                                    jSONObject3 = optJSONObject2;
                                    hashMap.put(str, arrayList);
                                }
                                optJSONObject2 = jSONObject3;
                            }
                        }
                    }
                    HashMap hashMap2 = new HashMap();
                    JSONObject optJSONObject3 = optJSONObject.optJSONObject(KEY_SAMPLING_ITEM_PARAM_KEY_VALUES);
                    if (optJSONObject3 != null) {
                        Iterator<String> keys2 = optJSONObject3.keys();
                        while (keys2.hasNext()) {
                            String str2 = (String) ZeusTransformUtils.preCheckCast(keys2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (!TextUtils.isEmpty(str2)) {
                                JSONArray optJSONArray4 = optJSONObject3.optJSONArray(str2);
                                if (optJSONArray4 == null || optJSONArray4.length() <= 0) {
                                    jSONObject = optJSONObject3;
                                    it = keys2;
                                } else {
                                    ArrayList arrayList2 = new ArrayList();
                                    int i5 = 0;
                                    while (i5 < optJSONArray4.length()) {
                                        JSONObject optJSONObject4 = optJSONArray4.optJSONObject(i5);
                                        if (optJSONObject4 != null) {
                                            HashMap hashMap3 = new HashMap();
                                            Iterator<String> keys3 = optJSONObject4.keys();
                                            while (keys3.hasNext()) {
                                                JSONObject jSONObject5 = optJSONObject3;
                                                Iterator<String> it3 = keys2;
                                                String str3 = (String) ZeusTransformUtils.preCheckCast(keys3.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                                if (!TextUtils.isEmpty(str3) && (opt = optJSONObject4.opt(str3)) != null) {
                                                    hashMap3.put(str3, opt);
                                                }
                                                optJSONObject3 = jSONObject5;
                                                keys2 = it3;
                                            }
                                            jSONObject2 = optJSONObject3;
                                            it2 = keys2;
                                            arrayList2.add(hashMap3);
                                        } else {
                                            jSONObject2 = optJSONObject3;
                                            it2 = keys2;
                                        }
                                        i5++;
                                        optJSONObject3 = jSONObject2;
                                        keys2 = it2;
                                    }
                                    jSONObject = optJSONObject3;
                                    it = keys2;
                                    hashMap2.put(str2, arrayList2);
                                }
                                optJSONObject3 = jSONObject;
                                keys2 = it;
                            }
                        }
                    }
                    eventSampling.addSamplingStrategy(optInt, optInt2, hashSet, hashMap, hashMap2);
                }
                i++;
                jSONArray2 = jSONArray;
            } catch (Throwable th) {
                LoggerImpl.global().error(12, "loadSamplingMapFromJsonArray error", th, new Object[0]);
                return;
            }
        }
    }
}
