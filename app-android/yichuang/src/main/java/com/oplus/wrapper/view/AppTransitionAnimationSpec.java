package com.oplus.wrapper.view;

import android.graphics.Rect;
import android.hardware.HardwareBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AppTransitionAnimationSpec {
    private final android.view.AppTransitionAnimationSpec mTarget;

    public AppTransitionAnimationSpec(int taskId, HardwareBuffer buffer, Rect rect) {
        this.mTarget = new android.view.AppTransitionAnimationSpec(taskId, buffer, rect);
    }

    public AppTransitionAnimationSpec(android.view.AppTransitionAnimationSpec appTransitionAnimationSpec) {
        this.mTarget = appTransitionAnimationSpec;
    }

    public android.view.AppTransitionAnimationSpec getAppTransitionAnimationSpec() {
        return this.mTarget;
    }

    public static AppTransitionAnimationSpec[] getWrapperAppTransitionAnimationSpecs(android.view.AppTransitionAnimationSpec[] internalSpecs) {
        AppTransitionAnimationSpec[] wrapperSpecs = new AppTransitionAnimationSpec[internalSpecs.length];
        for (int i = 0; i < wrapperSpecs.length; i++) {
            wrapperSpecs[i] = new AppTransitionAnimationSpec(internalSpecs[i]);
        }
        return wrapperSpecs;
    }

    public static android.view.AppTransitionAnimationSpec[] getInternalAppTransitionAnimationSpecs(AppTransitionAnimationSpec[] wrapperSpecs) {
        android.view.AppTransitionAnimationSpec[] internalSpecs = new android.view.AppTransitionAnimationSpec[wrapperSpecs.length];
        for (int i = 0; i < wrapperSpecs.length; i++) {
            internalSpecs[i] = wrapperSpecs[i].getAppTransitionAnimationSpec();
        }
        return internalSpecs;
    }
}
