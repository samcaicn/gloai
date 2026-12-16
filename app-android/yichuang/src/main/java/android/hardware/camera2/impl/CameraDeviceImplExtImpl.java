package android.hardware.camera2.impl;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.OplusCameraManager;
import android.hardware.camera2.TotalCaptureResult;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class CameraDeviceImplExtImpl implements ICameraDeviceImplExt {
    private static final String TAG = "CameraDeviceImplExtImpl";

    public CameraDeviceImplExtImpl(Object base) {
    }

    public void extendParseSessionParameters(CaptureRequest sessionParams) {
        OplusCameraManager.getInstance().parseSessionParameters(sessionParams);
    }

    public boolean extendPrivilegedAppList(String packageName) {
        return OplusCameraManager.getInstance().isPrivilegedApp(packageName);
    }

    public boolean extendSession() {
        return OplusCameraManager.getInstance().isCameraUnitSession();
    }

    public void extendsetInfo(String cameraId, long connectTime) {
    }

    public void extendsetCloseInfo(String cameraId, long connectTime) {
    }

    public void extendaddCaptureInfo(String cameraId, CameraCharacteristics characteristics, TotalCaptureResult resultAsCapture) {
    }
}
