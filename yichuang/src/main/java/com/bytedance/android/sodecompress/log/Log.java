package com.bytedance.android.sodecompress.log;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Log {
    private static final ILogger DEFAULT_LOGGER;
    private static ILogger logger;

    static {
        ILogger iLogger = new ILogger() { // from class: com.bytedance.android.sodecompress.log.Log.1
            @Override // com.bytedance.android.sodecompress.log.ILogger
            public void i(String str, String str2) {
                android.util.Log.i(str, str2);
            }

            @Override // com.bytedance.android.sodecompress.log.ILogger
            public void d(String str, String str2) {
                android.util.Log.d(str, str2);
            }

            @Override // com.bytedance.android.sodecompress.log.ILogger
            public void w(String str, String str2) {
                android.util.Log.w(str, str2);
            }

            @Override // com.bytedance.android.sodecompress.log.ILogger
            public void e(String str, String str2) {
                android.util.Log.e(str, str2);
            }

            @Override // com.bytedance.android.sodecompress.log.ILogger
            public void v(String str, String str2) {
                android.util.Log.v(str, str2);
            }
        };
        DEFAULT_LOGGER = iLogger;
        logger = iLogger;
    }

    public static void v(String str, String str2) {
        getLogger().v(str, str2);
    }

    public static void e(String str, String str2) {
        getLogger().e(str, str2);
    }

    public static void i(String str, String str2) {
        getLogger().i(str, str2);
    }

    public static void d(String str, String str2) {
        getLogger().d(str, str2);
    }

    public static void w(String str, String str2) {
        getLogger().w(str, str2);
    }

    private static ILogger getLogger() {
        ILogger iLogger = logger;
        return iLogger == null ? DEFAULT_LOGGER : iLogger;
    }

    public static void setLogger(ILogger iLogger) {
        logger = (ILogger) ZeusTransformUtils.wrapperContextForParams(iLogger, ILogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
