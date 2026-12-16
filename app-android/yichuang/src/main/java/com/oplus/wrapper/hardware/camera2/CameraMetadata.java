package com.oplus.wrapper.hardware.camera2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class CameraMetadata<T> {
    private final android.hardware.camera2.CameraMetadata<T> mCameraMetadata;

    public CameraMetadata(android.hardware.camera2.CameraMetadata<T> cameraMetadata) {
        this.mCameraMetadata = cameraMetadata;
    }

    public long getNativeMetadataPtr() {
        return this.mCameraMetadata.getNativeMetadataPtr();
    }
}
