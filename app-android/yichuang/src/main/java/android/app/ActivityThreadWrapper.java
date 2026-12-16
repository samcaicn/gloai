package android.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ActivityThreadWrapper {
    public static Application currentApplication() {
        return ActivityThread.currentApplication();
    }

    public static String currentPackageName() {
        return ActivityThread.currentPackageName();
    }

    public static String currentProcessName() {
        return ActivityThread.currentProcessName();
    }
}
