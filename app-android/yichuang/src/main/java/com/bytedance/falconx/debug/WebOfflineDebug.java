package com.bytedance.falconx.debug;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WebOfflineDebug {
    private static boolean sIsDebug;

    public static boolean isDebug() {
        return sIsDebug;
    }

    public static void enable() {
        sIsDebug = true;
    }

    public static void disable() {
        sIsDebug = false;
    }
}
