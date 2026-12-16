package com.bytedance.applog.monitor;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.monitor.Monitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class TransformUtils {
    static final String DATE = "date";
    static final String DURATION = "duration";
    static final String KEY = "key";
    static final String MONITOR_DEFAULT_KEY = "monitor_default";
    static final String STATE = "state";
    static final String TOTAL = "total";

    TransformUtils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, Map<String, Monitor.Record>> jsonToMap(List<JSONObject> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (list2 != null && list2.size() != 0) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(it.next(), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                try {
                    String optString = jSONObject.optString("key", MONITOR_DEFAULT_KEY);
                    String optString2 = jSONObject.optString(STATE, MONITOR_DEFAULT_KEY);
                    int optInt = jSONObject.optInt(TOTAL, 0);
                    long optLong = jSONObject.optLong("duration", -1L);
                    long optLong2 = jSONObject.optLong(DATE, 0L);
                    if (optLong2 != 0) {
                        Monitor.Record record = new Monitor.Record(optLong2);
                        record.total = optInt;
                        record.duration = optLong;
                        Map map = (Map) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(optString), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (map == null) {
                            map = new ConcurrentHashMap();
                            concurrentHashMap.put(optString, map);
                        }
                        map.put(optString2, record);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return concurrentHashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<JSONObject> mapToJson(Map<String, Map<String, Monitor.Record>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map3 != null && map3.size() != 0) {
                Iterator it2 = map3.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    String str = (String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Monitor.Record record = (Monitor.Record) ZeusTransformUtils.preCheckCast(entry2.getValue(), Monitor.Record.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (record != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("key", entry.getKey());
                            jSONObject.put(STATE, str);
                            jSONObject.put(TOTAL, record.total);
                            jSONObject.put(DATE, record.ts);
                            if (record.duration != -1) {
                                jSONObject.put("duration", record.duration);
                            }
                            jSONObject.put("params_for_special", "applog_trace");
                            arrayList.add(jSONObject);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<ReportData> getReportDataLists(Map<String, Map<String, Monitor.Record>> map) {
        List<JSONObject> mapToJson = mapToJson((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ArrayList arrayList = new ArrayList();
        Iterator<JSONObject> it = mapToJson.iterator();
        while (it.hasNext()) {
            arrayList.add(new ReportData((JSONObject) ZeusTransformUtils.preCheckCast(it.next(), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, Map<String, Monitor.Record>> mergeRecords(Map<String, Map<String, Monitor.Record>>... mapArr) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map<String, Map<String, Monitor.Record>> map : mapArr) {
            Iterator<Map.Entry<String, Map<String, Monitor.Record>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(entry.getValue(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (map2 != null && map2.size() != 0) {
                    Iterator it2 = map2.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String str2 = (String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        Monitor.Record record = (Monitor.Record) ZeusTransformUtils.preCheckCast(entry2.getValue(), Monitor.Record.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        Map map3 = (Map) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (map3 == null) {
                            map3 = new ConcurrentHashMap(4);
                            concurrentHashMap.put(str, map3);
                        }
                        Monitor.Record record2 = (Monitor.Record) ZeusTransformUtils.preCheckCast(map3.get(str2), Monitor.Record.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (record2 == null) {
                            record2 = new Monitor.Record();
                            record2.duration = -1L;
                        }
                        if (record != null) {
                            record2.total += record.total;
                            if (record2.duration == -1) {
                                record2.duration = record.duration;
                            } else {
                                long j = record.duration;
                                long j2 = record2.duration;
                                if (j != -1) {
                                    j2 += record.duration;
                                }
                                record2.duration = j2;
                            }
                            map3.put(str2, record2);
                        }
                    }
                }
            }
        }
        return concurrentHashMap;
    }
}
