package com.oplus.wrapper.view;

import android.view.animation.Interpolator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InsetsController {
    public static final int ANIMATION_DURATION_RESIZE = getAnimationDurationResize();

    private InsetsController() {
    }

    private static int getAnimationDurationResize() {
        return 300;
    }

    public static Interpolator getResizeInterpolator() {
        return android.view.InsetsController.RESIZE_INTERPOLATOR;
    }
}
