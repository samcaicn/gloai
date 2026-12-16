package com.oplus.view;

import android.view.IViewExt;
import android.view.IViewWrapper;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusView {
    private final View mView;

    public OplusView(View view) {
        this.mView = view;
    }

    public boolean canReceivePointerEvents() {
        IViewWrapper viewWrapper = this.mView.getViewWrapper();
        return viewWrapper.canReceivePointerEvents();
    }

    public boolean setFrame(int left, int top, int right, int bottom) {
        IViewWrapper viewWrapper = this.mView.getViewWrapper();
        return viewWrapper.setFrame(left, top, right, bottom);
    }

    public void damageInParent() {
        IViewWrapper viewWrapper = this.mView.getViewWrapper();
        viewWrapper.damageInParent();
    }

    public void setOverrideLightSourceGeometry(float lightX, float lightY, float lightZ, float lightRadius, float blurRadius) {
        IViewExt viewExt = this.mView.getViewWrapper().getViewExt();
        if (viewExt != null) {
            viewExt.setOverrideLightSourceGeometry(lightX, lightY, lightZ, lightRadius, blurRadius);
        }
    }
}
