package com.bytedance.frameworks.baselib.network.http.util;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UrlBuilder {
    private final Map<String, List<String>> mParamMap;
    private String mUrl;

    public UrlBuilder() {
        this.mParamMap = new LinkedHashMap();
        this.mUrl = null;
    }

    public UrlBuilder(String str) {
        this.mParamMap = new LinkedHashMap();
        this.mUrl = str;
    }

    public void addParam(String str, double d) {
        List<String> list = (List) ZeusTransformUtils.preCheckCast(this.mParamMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list == null) {
            list = new LinkedList<>();
        }
        list.add(String.valueOf(d));
        this.mParamMap.put(str, list);
    }

    public void addParam(String str, int i) {
        List<String> list = (List) ZeusTransformUtils.preCheckCast(this.mParamMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list == null) {
            list = new LinkedList<>();
        }
        list.add(String.valueOf(i));
        this.mParamMap.put(str, list);
    }

    public void addParam(String str, long j) {
        List<String> list = (List) ZeusTransformUtils.preCheckCast(this.mParamMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list == null) {
            list = new LinkedList<>();
        }
        list.add(String.valueOf(j));
        this.mParamMap.put(str, list);
    }

    public void addParam(String str, String str2) {
        List<String> list = (List) ZeusTransformUtils.preCheckCast(this.mParamMap.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list == null) {
            list = new LinkedList<>();
        }
        list.add(String.valueOf(str2));
        this.mParamMap.put(str, list);
    }

    public String build() {
        StringBuilder sb;
        String str;
        if (this.mParamMap.isEmpty()) {
            return this.mUrl;
        }
        String format = UrlUtils.format(this.mParamMap, "UTF-8");
        String str2 = this.mUrl;
        if (str2 == null || str2.length() == 0) {
            return format;
        }
        if (this.mUrl.indexOf(63) >= 0) {
            sb = new StringBuilder();
            sb.append(this.mUrl);
            str = "&";
        } else {
            sb = new StringBuilder();
            sb.append(this.mUrl);
            str = "?";
        }
        sb.append(str);
        sb.append(format);
        return sb.toString();
    }

    public Map<String, String> getParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, List<String>> map = this.mParamMap;
        if (map != null && map.size() > 0) {
            Iterator<Map.Entry<String, List<String>>> it = this.mParamMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!StringUtils.isEmpty(str)) {
                    List list = (List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    linkedHashMap.put(str, (list == null || list.size() <= 0) ? "" : (String) ZeusTransformUtils.preCheckCast(list.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
        }
        return linkedHashMap;
    }

    public Map<String, List<String>> getParamsWithValueList() {
        return this.mParamMap;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public String toString() {
        return build();
    }
}
