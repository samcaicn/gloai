package com.oplus.view;

import android.graphics.PointF;
import android.view.IViewGroupWrapper;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusViewGroup {
    private final ViewGroup mViewGroup;

    public OplusViewGroup(ViewGroup viewGroup) {
        this.mViewGroup = viewGroup;
    }

    public boolean isTransformedTouchPointInView(float x, float y, View child, PointF outLocalPoint) {
        IViewGroupWrapper viewGroupWrapper = this.mViewGroup.getViewGroupWrapper();
        return viewGroupWrapper.isTransformedTouchPointInView(x, y, child, outLocalPoint);
    }

    public void dispatchGetDisplayList() {
        IViewGroupWrapper viewGroupWrapper = this.mViewGroup.getViewGroupWrapper();
        viewGroupWrapper.dispatchGetDisplayList();
    }
}
