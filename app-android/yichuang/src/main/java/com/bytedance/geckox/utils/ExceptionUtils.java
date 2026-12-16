package com.bytedance.geckox.utils;

import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ExceptionUtils {
    public static void throwIfDebug(Throwable th) {
        if (GeckoStrictMode.isEnable()) {
            GeckoLogger.e(GeckoClient.TAG, "throwIfDebug:", th);
            throw new RuntimeException(th);
        }
        GeckoLogger.w(GeckoClient.TAG, "throwIfDebug:", th);
    }
}
