package com.bytedance.geckox.utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GeckoStrictMode {
    private static boolean sIsEnable = false;

    public static void enable() {
        sIsEnable = true;
    }

    public static void disable() {
        sIsEnable = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isEnable() {
        return sIsEnable;
    }
}
