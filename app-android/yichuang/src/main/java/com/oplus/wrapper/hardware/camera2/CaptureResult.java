package com.oplus.wrapper.hardware.camera2;

import android.hardware.camera2.CaptureResult;
import com.oplus.wrapper.hardware.camera2.impl.CameraMetadataNative;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class CaptureResult {
    private final android.hardware.camera2.CaptureResult mCaptureResult;

    public CaptureResult(android.hardware.camera2.CaptureResult captureResult) {
        this.mCaptureResult = captureResult;
    }

    public CameraMetadataNative getNativeMetadata() {
        android.hardware.camera2.impl.CameraMetadataNative metadataNative = this.mCaptureResult.getNativeMetadata();
        if (metadataNative == null) {
            return null;
        }
        return new CameraMetadataNative(metadataNative);
    }

    public CameraMetadataNative getNativeCopy() {
        android.hardware.camera2.impl.CameraMetadataNative metadataNative = this.mCaptureResult.getNativeCopy();
        if (metadataNative == null) {
            return null;
        }
        return new CameraMetadataNative(metadataNative);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Key<T> {
        private final CaptureResult.Key<T> mKey;

        public Key(CaptureResult.Key<T> key) {
            this.mKey = key;
        }

        public Key(String name, Class<T> type, long vendorId) {
            this.mKey = new CaptureResult.Key<>(name, type, vendorId);
        }

        public Key(String name, Class<T> type) {
            this.mKey = new CaptureResult.Key<>(name, type);
        }

        public Key(String name, String fallbackName, Class<T> type) {
            this.mKey = new CaptureResult.Key<>(name, fallbackName, type);
        }

        public CaptureResult.Key<T> getKey() {
            return this.mKey;
        }

        public long getVendorId() {
            return this.mKey.getVendorId();
        }
    }
}
