package com.oplus.wrapper.view;

import android.graphics.Rect;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class CompositionSamplingListener {
    private final android.view.CompositionSamplingListener mCompositionSamplingListener;

    public abstract void onSampleCollected(float f);

    public CompositionSamplingListener(Executor executor) {
        this.mCompositionSamplingListener = new android.view.CompositionSamplingListener(executor) { // from class: com.oplus.wrapper.view.CompositionSamplingListener.1
            public void onSampleCollected(float v) {
                CompositionSamplingListener.this.onSampleCollected(v);
            }
        };
    }

    android.view.CompositionSamplingListener getCompositionSamplingListener() {
        return this.mCompositionSamplingListener;
    }

    public void destroy() {
        this.mCompositionSamplingListener.destroy();
    }

    public static void register(CompositionSamplingListener listener, int displayId, android.view.SurfaceControl stopLayer, Rect samplingArea) {
        android.view.CompositionSamplingListener.register(listener.getCompositionSamplingListener(), displayId, stopLayer, samplingArea);
    }

    public static void unregister(CompositionSamplingListener listener) {
        android.view.CompositionSamplingListener.unregister(listener.getCompositionSamplingListener());
    }
}
