package com.bytedance.applog.filter;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLogInstance;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.MonitorState;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class AbstractEventFilter implements IEventFilter {
    private static final String KEY_EVENTS = "events";
    private static final String KEY_EVENT_LIST = "event_list";
    private static final String KEY_IS_BLOCK = "is_block";
    private static final String KEY_PARAMS = "params";
    public static final String SP_FILTER_NAME = "sp_filter_name";
    protected final AppLogInstance appLogInstance;
    protected final HashSet<String> mEventSet;
    protected final HashMap<String, HashSet<String>> mParamMap;

    public abstract boolean interceptEventName(String str);

    public abstract boolean interceptEventParam(HashSet<String> hashSet, String str);

    public AbstractEventFilter(AppLogInstance appLogInstance, HashSet<String> hashSet, HashMap<String, HashSet<String>> hashMap) {
        this.appLogInstance = appLogInstance;
        this.mEventSet = hashSet;
        this.mParamMap = hashMap;
    }

    @Override // com.bytedance.applog.filter.IEventFilter
    public boolean filterAndDiscardEvent(MonitorKey monitorKey, String str, String str2) {
        if (!MonitorKey.event_v3.equals(monitorKey)) {
            return false;
        }
        boolean z = !filter(str, str2);
        if (z) {
            this.appLogInstance.getMonitor().record(monitorKey, MonitorState.f_filter);
            this.appLogInstance.getMonitor().recordCustomState(MonitorKey.filtered_event, str);
        }
        return z;
    }

    boolean filter(String str, String str2) {
        HashMap<String, HashSet<String>> hashMap;
        HashSet<String> hashSet;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        HashSet<String> hashSet2 = this.mEventSet;
        if (hashSet2 != null && !hashSet2.isEmpty()) {
            if (interceptEventName(str)) {
                return false;
            }
            if (!TextUtils.isEmpty(str2) && (hashMap = this.mParamMap) != null && !hashMap.isEmpty() && this.mParamMap.containsKey(str) && (hashSet = (HashSet) ZeusTransformUtils.preCheckCast(this.mParamMap.get(str), HashSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && !hashSet.isEmpty()) {
                JSONObject jSONObject = null;
                try {
                    jSONObject = new JSONObject(str2);
                } catch (Throwable unused) {
                }
                if (jSONObject == null) {
                    return true;
                }
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    if (interceptEventParam(hashSet, (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                        try {
                            keys.remove();
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
        }
        return true;
    }

    public static AbstractEventFilter parseFilterFromServer(AppLogInstance appLogInstance, String str, JSONObject jSONObject) {
        JSONObject optJSONObject;
        AbstractEventFilter allowEventFilter;
        try {
            SharedPreferences.Editor edit = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(appLogInstance.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences(str, 0).edit();
            edit.clear().apply();
            if (jSONObject == null || !jSONObject.has(KEY_EVENT_LIST) || (optJSONObject = jSONObject.optJSONObject(KEY_EVENT_LIST)) == null) {
                return null;
            }
            int optInt = optJSONObject.optInt(KEY_IS_BLOCK, 0);
            edit.putInt(KEY_IS_BLOCK, optInt);
            HashSet hashSet = new HashSet();
            JSONArray optJSONArray = optJSONObject.optJSONArray("events");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    String optString = optJSONArray.optString(i);
                    if (!TextUtils.isEmpty(optString)) {
                        hashSet.add(optString);
                    }
                }
            }
            if (hashSet.size() > 0) {
                edit.putStringSet("events", hashSet);
            }
            HashMap hashMap = new HashMap();
            JSONObject optJSONObject2 = optJSONObject.optJSONObject("params");
            if (optJSONObject2 != null) {
                Iterator<String> keys = optJSONObject2.keys();
                while (keys.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!TextUtils.isEmpty(str2)) {
                        HashSet hashSet2 = new HashSet();
                        JSONArray optJSONArray2 = optJSONObject2.optJSONArray(str2);
                        if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                                String optString2 = optJSONArray2.optString(i2);
                                if (!TextUtils.isEmpty(optString2)) {
                                    hashSet2.add(optString2);
                                }
                            }
                        }
                        if (hashSet2.size() > 0) {
                            hashMap.put(str2, hashSet2);
                        }
                    }
                }
            }
            if (hashMap.size() > 0) {
                Iterator it = hashMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    edit.putStringSet((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
            edit.commit();
            if (optInt > 0) {
                allowEventFilter = new BlockEventFilter(appLogInstance, hashSet, hashMap);
            } else {
                allowEventFilter = new AllowEventFilter(appLogInstance, hashSet, hashMap);
            }
            return allowEventFilter;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static AbstractEventFilter parseFilterFromLocal(AppLogInstance appLogInstance, String str) {
        Map<String, ?> map;
        AbstractEventFilter allowEventFilter;
        Set set;
        Set set2;
        try {
            SharedPreferences sharedPreferences = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(appLogInstance.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences(str, 0);
            HashSet hashSet = new HashSet();
            HashMap hashMap = new HashMap();
            try {
                map = sharedPreferences.getAll();
            } catch (Throwable unused) {
                map = null;
            }
            if (map != null && map.size() > 0) {
                Iterator<Map.Entry<String, ?>> it = map.entrySet().iterator();
                int i = 0;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (entry != null) {
                        String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (KEY_IS_BLOCK.equals(str2)) {
                            i = sharedPreferences.getInt(KEY_IS_BLOCK, 0);
                        } else if ("events".equals(str2)) {
                            try {
                                set2 = (Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            } catch (Throwable unused2) {
                                set2 = null;
                            }
                            if (set2 != null && set2.size() > 0) {
                                hashSet.addAll(set2);
                            }
                        } else if (!TextUtils.isEmpty(str2)) {
                            HashSet hashSet2 = new HashSet();
                            try {
                                set = (Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            } catch (Throwable unused3) {
                                set = null;
                            }
                            if (set != null && set.size() > 0) {
                                hashSet2.addAll(set);
                            }
                            if (hashSet2.size() > 0) {
                                hashMap.put(str2, hashSet2);
                            }
                        }
                    }
                }
                if (i > 0) {
                    allowEventFilter = new BlockEventFilter(appLogInstance, hashSet, hashMap);
                } else {
                    allowEventFilter = new AllowEventFilter(appLogInstance, hashSet, hashMap);
                }
                return allowEventFilter;
            }
            return null;
        } catch (Throwable unused4) {
            return null;
        }
    }

    public static AbstractEventFilter parseFilterFromClient(AppLogInstance appLogInstance, List<String> list, boolean z) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 != null && !list2.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                if (z) {
                    return new BlockEventFilter(appLogInstance, hashSet, null);
                }
                return new AllowEventFilter(appLogInstance, hashSet, null);
            }
        }
        return null;
    }
}
