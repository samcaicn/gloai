package android.hardware;

import android.hardware.Camera;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface ICameraExt {
    default String getComponentName() {
        return "";
    }

    default int getNumPhysicalCameras(String packageName, int defaultNum) {
        return defaultNum;
    }

    default void extendCamera(int cameraId, long connectTime) {
    }

    default void extendRelease(long disconnectTime) {
    }

    default void extendtakePicture(Camera.Parameters parameters) {
    }

    default void extendstopPreview(Camera.Parameters parameters) {
    }

    default void extendhandleMessage(int curFaceCount) {
    }

    default boolean interceptTakePicture() {
        return false;
    }

    default boolean interceptOpenWithCameraId() {
        return false;
    }

    default boolean interceptOpen() {
        return false;
    }

    default boolean interceptOpenLegacy() {
        return false;
    }
}
