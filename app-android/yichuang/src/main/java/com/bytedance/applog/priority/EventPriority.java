package com.bytedance.applog.priority;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.applog.util.JsonUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class EventPriority {
    public static final int PRIORITY_DEFAULT = -1;
    public static final int PRIORITY_REAL_TIME = 0;
    Map<String, Integer> mEventIndex;
    private Map<Integer, EventPriorityItem> mPriorityMap;
    private JSONArray priorityJson;
    int mPriorityVersion = 0;
    int mBaseInterval = 5;
    int mMaxPriority = -1;
    private final Set<String> priorityEventNames = new HashSet();
    boolean preferBatchEventInterval = false;

    public void setPriorityJson(JSONArray jSONArray) {
        this.priorityJson = jSONArray;
    }

    public JSONArray getPriorityJson() {
        return this.priorityJson;
    }

    public int getVersion() {
        return this.mPriorityVersion;
    }

    public boolean isValid() {
        Map<Integer, EventPriorityItem> map;
        EventPriorityItem eventPriorityItem;
        return this.mPriorityVersion >= 0 && this.mBaseInterval > 0 && (map = this.mPriorityMap) != null && !map.isEmpty() && map.containsKey(-1) && (eventPriorityItem = (EventPriorityItem) ZeusTransformUtils.preCheckCast(map.get(-1), EventPriorityItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && eventPriorityItem.mIntervalMultiple > 0;
    }

    public int getPriorityOfEvent(String str, String str2) {
        Map<Integer, EventPriorityItem> map;
        EventPriorityItem eventPriorityItem;
        List list;
        List list2;
        if (!isEventNameMatch(str)) {
            return -1;
        }
        Map<String, Integer> map2 = this.mEventIndex;
        if (map2 != null && map2.containsKey(str)) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.mEventIndex.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
        if (!TextUtils.isEmpty(str2) && (map = this.mPriorityMap) != null && !map.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                Iterator<Map.Entry<Integer, EventPriorityItem>> it = this.mPriorityMap.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    int intValue = ((Integer) ZeusTransformUtils.preCheckCast(entry.getKey(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                    if (-1 != intValue && (eventPriorityItem = (EventPriorityItem) ZeusTransformUtils.preCheckCast(entry.getValue(), EventPriorityItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                        if (eventPriorityItem.mEventParamKeyMap != null && !eventPriorityItem.mEventParamKeyMap.isEmpty() && eventPriorityItem.mEventParamKeyMap.containsKey(str) && (list2 = (List) ZeusTransformUtils.preCheckCast(eventPriorityItem.mEventParamKeyMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                Set set = (Set) ZeusTransformUtils.preCheckCast(it2.next(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                if (set != null && !set.isEmpty() && JsonUtils.jsonContainsAll(jSONObject, set)) {
                                    return intValue;
                                }
                            }
                        }
                        if (eventPriorityItem.mEventParamKeyValueMap != null && !eventPriorityItem.mEventParamKeyValueMap.isEmpty() && eventPriorityItem.mEventParamKeyValueMap.containsKey(str) && (list = (List) ZeusTransformUtils.preCheckCast(eventPriorityItem.mEventParamKeyValueMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && !list.isEmpty()) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                Map map3 = (Map) ZeusTransformUtils.preCheckCast(it3.next(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                if (map3 != null && !map3.isEmpty() && JsonUtils.jsonContainsAll(jSONObject, map3.keySet())) {
                                    boolean z = true;
                                    Iterator it4 = map3.entrySet().iterator();
                                    while (it4.hasNext()) {
                                        Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it4.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                        String str3 = (String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                                        Object value = entry2.getValue();
                                        if (TextUtils.isEmpty(str3) || value == null || !value.equals(jSONObject.opt(str3))) {
                                            z = false;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        return intValue;
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
            } catch (JSONException e) {
                LoggerImpl.global().error("Cannot parse event params", e, new Object[0]);
            }
        }
        return -1;
    }

    public EventPriorityItem getEventPriorityItem(int i) {
        Map<Integer, EventPriorityItem> map = this.mPriorityMap;
        if (map != null) {
            return (EventPriorityItem) ZeusTransformUtils.preCheckCast(map.get(Integer.valueOf(i)), EventPriorityItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public void setEventPriorityMap(Map<Integer, EventPriorityItem> map) {
        EventPriorityItem eventPriorityItem;
        this.mPriorityMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.priorityEventNames.clear();
        Map<Integer, EventPriorityItem> map2 = this.mPriorityMap;
        if (map2 == null) {
            return;
        }
        Iterator<Map.Entry<Integer, EventPriorityItem>> it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (-1 != ((Integer) ZeusTransformUtils.preCheckCast(entry.getKey(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() && (eventPriorityItem = (EventPriorityItem) ZeusTransformUtils.preCheckCast(entry.getValue(), EventPriorityItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                if (eventPriorityItem.mEventParamKeyMap != null && !eventPriorityItem.mEventParamKeyMap.isEmpty()) {
                    this.priorityEventNames.addAll(eventPriorityItem.mEventParamKeyMap.keySet());
                }
                if (eventPriorityItem.mEventParamKeyValueMap != null && !eventPriorityItem.mEventParamKeyValueMap.isEmpty()) {
                    this.priorityEventNames.addAll(eventPriorityItem.mEventParamKeyValueMap.keySet());
                }
            }
        }
    }

    public Map<Integer, EventPriorityItem> getEventPriorityItemMap() {
        return this.mPriorityMap;
    }

    private boolean isEventNameMatch(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Map<String, Integer> map = this.mEventIndex;
        if (map == null || !map.containsKey(str)) {
            return this.priorityEventNames.contains(str);
        }
        return true;
    }

    public boolean isPreferBatchEventInterval() {
        return this.preferBatchEventInterval;
    }

    public boolean isIntervalChanged(EventPriority eventPriority) {
        EventPriorityItem eventPriorityItem;
        if (eventPriority == null) {
            return true;
        }
        Map<Integer, EventPriorityItem> eventPriorityItemMap = eventPriority.getEventPriorityItemMap();
        Map<Integer, EventPriorityItem> eventPriorityItemMap2 = eventPriority.getEventPriorityItemMap();
        if (eventPriorityItemMap == null || eventPriorityItemMap2 == null || eventPriorityItemMap.size() != eventPriorityItemMap2.size()) {
            return true;
        }
        Iterator<Map.Entry<Integer, EventPriorityItem>> it = eventPriorityItemMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(entry.getKey(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            EventPriorityItem eventPriorityItem2 = (EventPriorityItem) ZeusTransformUtils.preCheckCast(entry.getValue(), EventPriorityItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num == null || eventPriorityItem2 == null || !eventPriorityItemMap2.containsKey(num) || (eventPriorityItem = (EventPriorityItem) ZeusTransformUtils.preCheckCast(eventPriorityItemMap2.get(num), EventPriorityItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || eventPriorityItem2.getEventInterval() != eventPriorityItem.getEventInterval()) {
                return true;
            }
        }
        return false;
    }
}
