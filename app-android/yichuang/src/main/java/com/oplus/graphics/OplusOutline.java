package com.oplus.graphics;

import android.graphics.Outline;
import android.graphics.Rect;
import com.oplus.view.OplusSmoothRoundedManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusOutline {
    private static final String TAG = "OplusOutline";
    private final boolean mIsSmoothOn = OplusSmoothRoundedManager.isSmoothRadiusOn();
    private final Outline mOutline;

    public OplusOutline(Outline outline) {
        this.mOutline = outline;
    }

    public void setSmoothRoundRect(int left, int top, int right, int bottom, float radius, float weight) {
        if (this.mIsSmoothOn) {
            this.mOutline.getWrapper().getExtImpl().setSmoothRoundRect(left, top, right, bottom, radius, weight);
        } else {
            this.mOutline.setRoundRect(left, top, right, bottom, radius);
        }
    }

    public void setSmoothRoundRect(int left, int top, int right, int bottom, float radius) {
        if (this.mIsSmoothOn) {
            this.mOutline.getWrapper().getExtImpl().setSmoothRoundRect(left, top, right, bottom, radius);
        } else {
            this.mOutline.setRoundRect(left, top, right, bottom, radius);
        }
    }

    public void setSmoothRoundRect(Rect rect, float radius, float weight) {
        setSmoothRoundRect(rect.left, rect.top, rect.right, rect.bottom, radius, weight);
    }

    public void setSmoothRoundRect(Rect rect, float radius) {
        setSmoothRoundRect(rect.left, rect.top, rect.right, rect.bottom, radius);
    }
}
