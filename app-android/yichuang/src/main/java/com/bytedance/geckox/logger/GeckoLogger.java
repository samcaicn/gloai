package com.bytedance.geckox.logger;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GeckoLogger {
    private static boolean DEBUG;
    private static final List<Logger> loggerList = new CopyOnWriteArrayList();
    private static final DefaultLogger defaultLogger = new DefaultLogger();

    public static void enable() {
        DEBUG = true;
    }

    public static void disable() {
        DEBUG = false;
    }

    public static boolean isDebug() {
        return DEBUG;
    }

    public static void addLogger(Logger logger) {
        loggerList.add((Logger) ZeusTransformUtils.wrapperContextForParams(logger, Logger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void removeLogger(Logger logger) {
        loggerList.remove((Logger) ZeusTransformUtils.wrapperContextForParams(logger, Logger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void d(String str, Object... objArr) {
        if (DEBUG) {
            List<Logger> list = loggerList;
            if (list.size() == 0) {
                defaultLogger.d(str, objArr);
                return;
            }
            Iterator<Logger> it = list.iterator();
            while (it.hasNext()) {
                ((Logger) ZeusTransformUtils.preCheckCast(it.next(), Logger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d(str, objArr);
            }
        }
    }

    public static void w(String str, String str2, Throwable th) {
        if (DEBUG) {
            List<Logger> list = loggerList;
            if (list.size() == 0) {
                defaultLogger.w(str, str2, th);
                return;
            }
            Iterator<Logger> it = list.iterator();
            while (it.hasNext()) {
                ((Logger) ZeusTransformUtils.preCheckCast(it.next(), Logger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).w(str, str2, th);
            }
        }
    }

    public static void w(String str, String str2) {
        if (DEBUG) {
            List<Logger> list = loggerList;
            if (list.size() == 0) {
                defaultLogger.w(str, str2);
                return;
            }
            Iterator<Logger> it = list.iterator();
            while (it.hasNext()) {
                ((Logger) ZeusTransformUtils.preCheckCast(it.next(), Logger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).w(str, str2);
            }
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (DEBUG) {
            List<Logger> list = loggerList;
            if (list.size() == 0) {
                defaultLogger.e(str, str2, th);
                return;
            }
            Iterator<Logger> it = list.iterator();
            while (it.hasNext()) {
                ((Logger) ZeusTransformUtils.preCheckCast(it.next(), Logger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e(str, str2, th);
            }
        }
    }
}
