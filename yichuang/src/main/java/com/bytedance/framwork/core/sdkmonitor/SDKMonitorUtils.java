package com.bytedance.framwork.core.sdkmonitor;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.geckox.net.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SDKMonitorUtils {
    private static ConcurrentHashMap<String, SDKMonitor> sAidToMonitorCommon = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, List<String>> sAidToDefaultReportUrl = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, List<String>> sAidToConfigUrl = new ConcurrentHashMap<>();

    public static String getSdkVersion() {
        return "2.0.36-rc.4";
    }

    public static synchronized void setConfigUrl(String str, List<String> list) {
        synchronized (SDKMonitorUtils.class) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str) && !com.bytedance.framwork.core.e.c.d.a(list2)) {
                LinkedList linkedList = new LinkedList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    try {
                        linkedList.add((Api.SCHEMA_HTTPS + new URL((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHost()) + "/monitor/appmonitor/v4/settings");
                    } catch (MalformedURLException e) {
                        e.printStackTrace();
                    }
                }
                sAidToConfigUrl.put(str, linkedList);
            }
        }
    }

    @Deprecated
    public static synchronized void setDeafultReportUrl(String str, List<String> list) {
        synchronized (SDKMonitorUtils.class) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str) && !com.bytedance.framwork.core.e.c.d.a(list2)) {
                sAidToDefaultReportUrl.put(str, convertReportUrl(list2));
            }
        }
    }

    public static synchronized void setDefaultReportUrl(String str, List<String> list) {
        synchronized (SDKMonitorUtils.class) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str) && !com.bytedance.framwork.core.e.c.d.a(list2)) {
                sAidToDefaultReportUrl.put(str, convertReportUrl(list2));
            }
        }
    }

    public static List<String> convertReportUrl(List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LinkedList linkedList = new LinkedList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            try {
                linkedList.add((Api.SCHEMA_HTTPS + new URL((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHost()) + Api.MONITOR_REPORT);
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
        return linkedList;
    }

    @Deprecated
    public static synchronized void init(Context context, String str, JSONObject jSONObject, SDKMonitor.b bVar) {
        synchronized (SDKMonitorUtils.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SDKMonitor.b bVar2 = (SDKMonitor.b) ZeusTransformUtils.wrapperContextForParams(bVar, SDKMonitor.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (context2 == null) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("param 'aid' is not allowed to assigned empty string");
            }
            if (jSONObject == null) {
                throw new IllegalArgumentException("param 'headerInfo' is not allowed to be null");
            }
            if (sAidToMonitorCommon.get(str) == null || !((SDKMonitor) ZeusTransformUtils.preCheckCast(sAidToMonitorCommon.get(str), SDKMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isHasInit()) {
                SDKMonitor sDKMonitor = (SDKMonitor) ZeusTransformUtils.preCheckCast(sAidToMonitorCommon.get(str), SDKMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (sDKMonitor == null) {
                    sDKMonitor = new SDKMonitor(str);
                    sAidToMonitorCommon.put(str, sDKMonitor);
                }
                sDKMonitor.resetConfigUrls((List) ZeusTransformUtils.preCheckCast(sAidToConfigUrl.remove(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                sDKMonitor.resetReportUrls((List) ZeusTransformUtils.preCheckCast(sAidToDefaultReportUrl.remove(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                sDKMonitor.init(context2, jSONObject, bVar2);
            }
        }
    }

    public static synchronized void initMonitor(Context context, String str, JSONObject jSONObject, SDKMonitor.IGetExtendParams iGetExtendParams) {
        synchronized (SDKMonitorUtils.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SDKMonitor.IGetExtendParams iGetExtendParams2 = (SDKMonitor.IGetExtendParams) ZeusTransformUtils.wrapperContextForParams(iGetExtendParams, SDKMonitor.IGetExtendParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (context2 == null) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("param 'aid' is not allowed to assigned empty string");
            }
            if (jSONObject == null) {
                throw new IllegalArgumentException("param 'headerInfo' is not allowed to be null");
            }
            if (sAidToMonitorCommon.get(str) == null || !((SDKMonitor) ZeusTransformUtils.preCheckCast(sAidToMonitorCommon.get(str), SDKMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isHasInit()) {
                SDKMonitor sDKMonitor = (SDKMonitor) ZeusTransformUtils.preCheckCast(sAidToMonitorCommon.get(str), SDKMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (sDKMonitor == null) {
                    sDKMonitor = new SDKMonitor(str);
                    sAidToMonitorCommon.put(str, sDKMonitor);
                }
                sDKMonitor.resetConfigUrls((List) ZeusTransformUtils.preCheckCast(sAidToConfigUrl.remove(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                sDKMonitor.resetReportUrls((List) ZeusTransformUtils.preCheckCast(sAidToDefaultReportUrl.remove(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                sDKMonitor.init(context2, jSONObject, iGetExtendParams2);
            }
        }
    }

    public static SDKMonitor getInstance(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("param 'aid' is not allowed to assigned empty string");
        }
        if (sAidToMonitorCommon.get(str) == null) {
            synchronized (SDKMonitorUtils.class) {
                if (sAidToMonitorCommon.get(str) == null) {
                    sAidToMonitorCommon.put(str, new SDKMonitor(str));
                }
            }
        }
        return (SDKMonitor) ZeusTransformUtils.preCheckCast(sAidToMonitorCommon.get(str), SDKMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
