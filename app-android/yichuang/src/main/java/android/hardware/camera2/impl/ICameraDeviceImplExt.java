package android.hardware.camera2.impl;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface ICameraDeviceImplExt {
    default void extendParseSessionParameters(CaptureRequest sessionParams) {
    }

    default boolean extendPrivilegedAppList(String packageName) {
        return false;
    }

    default boolean extendSession() {
        return false;
    }

    default void extendsetInfo(String cameraId, long connectTime) {
    }

    default void extendsetCloseInfo(String cameraId, long connectTime) {
    }

    default void extendaddCaptureInfo(String cameraId, CameraCharacteristics characteristics, TotalCaptureResult resultAsCapture) {
    }
}
