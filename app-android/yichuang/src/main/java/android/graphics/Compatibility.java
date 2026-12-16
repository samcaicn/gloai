package android.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class Compatibility {
    private static int sTargetSdkVersion = 0;

    private Compatibility() {
    }

    public static void setTargetSdkVersion(int targetSdkVersion) {
        sTargetSdkVersion = targetSdkVersion;
        Canvas.setCompatibilityVersion(targetSdkVersion);
    }

    public static int getTargetSdkVersion() {
        return sTargetSdkVersion;
    }
}
