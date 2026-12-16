package com.oplus.wrapper.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceControl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SurfaceView {
    private final android.view.SurfaceView mTarget;

    public SurfaceView(android.view.SurfaceView surfaceView) {
        this.mTarget = surfaceView;
    }

    public SurfaceView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes, boolean disableBackgroundLayer) {
        this.mTarget = new android.view.SurfaceView(context, attrs, defStyleAttr, defStyleRes, disableBackgroundLayer);
    }

    public boolean isZOrderedOnTop() {
        return this.mTarget.isZOrderedOnTop();
    }

    public void setUseAlpha() {
        this.mTarget.setUseAlpha();
    }

    public void setResizeBackgroundColor(SurfaceControl.Transaction t, int bgColor) {
        this.mTarget.setResizeBackgroundColor(t, bgColor);
    }

    public void setExcludeSnapshot(boolean exclude) {
        this.mTarget.setExcludeSnapshot(exclude);
    }
}
