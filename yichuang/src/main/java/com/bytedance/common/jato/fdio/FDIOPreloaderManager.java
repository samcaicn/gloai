package com.bytedance.common.jato.fdio;

import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FDIOPreloaderManager {
    private static Map<String, b> sCacheMap = new HashMap();

    private static native void nativePreloadAll(String str);

    public static synchronized FDIOCollector getCollector(String str) {
        synchronized (FDIOPreloaderManager.class) {
            if (Build.VERSION.SDK_INT <= 22) {
                return null;
            }
            if (sCacheMap.containsKey(str)) {
                return (FDIOCollector) ZeusTransformUtils.preCheckCast(sCacheMap.get(str), FDIOCollector.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            FDIOCollector fDIOCollector = new FDIOCollector();
            sCacheMap.put(str, fDIOCollector);
            return (FDIOCollector) ZeusTransformUtils.preCheckCast(fDIOCollector, FDIOCollector.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public static synchronized b getPreloader(String str) {
        synchronized (FDIOPreloaderManager.class) {
            if (Build.VERSION.SDK_INT <= 22) {
                return null;
            }
            if (sCacheMap.containsKey(str)) {
                return (b) ZeusTransformUtils.preCheckCast(sCacheMap.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            FDIOPreloader fDIOPreloader = new FDIOPreloader();
            sCacheMap.put(str, fDIOPreloader);
            return fDIOPreloader;
        }
    }

    public static synchronized b getAndRemove(String str) {
        synchronized (FDIOPreloaderManager.class) {
            if (!sCacheMap.containsKey(str)) {
                return null;
            }
            b bVar = (b) ZeusTransformUtils.preCheckCast(sCacheMap.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            sCacheMap.remove(str);
            return bVar;
        }
    }

    public static synchronized void preloadAll(String str) {
        synchronized (FDIOPreloaderManager.class) {
            nativePreloadAll(str);
        }
    }

    private static void nativeCollectPageSize(int i, int i2) {
        a.a(i, i2);
    }

    private static void nativePreloadPageSize(int i, int i2) {
        a.b(i, i2);
    }

    private static void nativePreloadCost(int i) {
        a.a(i);
    }

    private static void nativeIsMincoreValid(int i) {
        a.b(i);
    }
}
