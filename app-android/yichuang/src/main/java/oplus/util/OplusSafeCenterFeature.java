package oplus.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSafeCenterFeature {
    private static boolean mAssociateStartFeature = true;

    public static boolean isAssociationStartEnabled() {
        return mAssociateStartFeature;
    }

    public static void setAssociationStartFeature(boolean enabled) {
        mAssociateStartFeature = enabled;
    }

    public static boolean isLaunchRecordEnabled() {
        return true;
    }
}
