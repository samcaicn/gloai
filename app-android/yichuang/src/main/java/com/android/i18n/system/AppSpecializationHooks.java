package com.android.i18n.system;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class AppSpecializationHooks {
    private AppSpecializationHooks() {
    }

    public static void handleCompatChangesBeforeBindingApplication() {
        ZygoteHooks.handleCompatChangesBeforeBindingApplication();
    }
}
