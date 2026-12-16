package com.bytedance.applog.monitor;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.ILogReportMonitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LogReportMonitor {
    public static final String DB_DELETE_LOG_ERROR = "DB_DELETE_LOG_ERROR";
    public static final String DB_DELETE_LOG_ERROR_1 = "DB_DELETE_LOG_ERROR_1";
    public static final String DB_DELETE_LOG_FAILED = "DB_DELETE_LOG_FAILED";
    public static final String DB_DELETE_LOG_FAILED_1 = "DB_DELETE_LOG_FAILED_1";
    public static final String REQUEST_FAILED_ENCRYPT_EXCEPTION = "REQUEST_FAILED_ENCRYPT_EXCEPTION";
    public static final String REQUEST_FAILED_EXCEPTION = "REQUEST_FAILED_EXCEPTION";
    public static final String REQUEST_FAILED_RESPONSE_EMPTY = "REQUEST_FAILED_RESPONSE_EMPTY";
    public static final String REQUEST_FAILED_RESPONSE_INVALID = "REQUEST_FAILED_RESPONSE_INVALID";
    private final CopyOnWriteArraySet<ILogReportMonitor> observers = new CopyOnWriteArraySet<>();

    public void onRequestFailed(String str, String str2) {
        Iterator<ILogReportMonitor> it = this.observers.iterator();
        while (it.hasNext()) {
            ((ILogReportMonitor) ZeusTransformUtils.preCheckCast(it.next(), ILogReportMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onRequestFailed(str, str2);
        }
    }

    public void onDbError(String str, String str2) {
        Iterator<ILogReportMonitor> it = this.observers.iterator();
        while (it.hasNext()) {
            ((ILogReportMonitor) ZeusTransformUtils.preCheckCast(it.next(), ILogReportMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onDbError(str, str2);
        }
    }

    public void addMonitor(ILogReportMonitor iLogReportMonitor) {
        ILogReportMonitor iLogReportMonitor2 = (ILogReportMonitor) ZeusTransformUtils.wrapperContextForParams(iLogReportMonitor, ILogReportMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iLogReportMonitor2 == null) {
            return;
        }
        this.observers.add(iLogReportMonitor2);
    }

    public void removeMonitor(ILogReportMonitor iLogReportMonitor) {
        ILogReportMonitor iLogReportMonitor2 = (ILogReportMonitor) ZeusTransformUtils.wrapperContextForParams(iLogReportMonitor, ILogReportMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iLogReportMonitor2 == null) {
            return;
        }
        this.observers.remove(iLogReportMonitor2);
    }
}
