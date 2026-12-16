package android.hardware.camera2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface ICameraManagerExt {
    default int getNumPhysicalCameras(String packageName) {
        return 0;
    }

    default void extendCameraManager(String packageName) {
    }

    default String extendGetComponentName() {
        return " ";
    }

    default void extendSetPackageName() {
    }

    default boolean interceptOpenCameraForUid() {
        return false;
    }
}
