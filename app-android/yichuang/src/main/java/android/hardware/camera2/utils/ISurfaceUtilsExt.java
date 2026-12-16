package android.hardware.camera2.utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface ISurfaceUtilsExt {
    default boolean extendSession() {
        return false;
    }

    default boolean isPrivilegedApp(String packageName) {
        return false;
    }
}
