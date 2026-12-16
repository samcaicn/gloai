package com.oplus.wrapper.hardware.camera2.impl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class CameraMetadataNative {
    private final android.hardware.camera2.impl.CameraMetadataNative mCameraMetadataNative;

    public CameraMetadataNative(android.hardware.camera2.impl.CameraMetadataNative cameraMetadataNative) {
        this.mCameraMetadataNative = cameraMetadataNative;
    }

    public long getMetadataPtr() {
        return this.mCameraMetadataNative.getMetadataPtr();
    }

    public static int getTag(String key, long vendorId) {
        return android.hardware.camera2.impl.CameraMetadataNative.getTag(key, vendorId);
    }
}
