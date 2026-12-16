package com.oplus.screenshot;

import android.graphics.Rect;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusScrollCaptureCallbacks {
    void onCaptureEnded();

    void onCaptureStarted();

    default void onImageRequestCompleted(int flags, Rect capturedArea) {
    }

    default void onImageRequestCompleted(int flags, Rect capturedArea, Rect screenArea) {
        onImageRequestCompleted(flags, capturedArea);
    }
}
