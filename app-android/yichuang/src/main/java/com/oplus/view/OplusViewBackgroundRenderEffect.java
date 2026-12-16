package com.oplus.view;

import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusViewBackgroundRenderEffect {
    private static final String TAG = "OplusViewBackgroundRenderEffect";
    public static final int TYPE_VFX_BOOTREG_RIPPLE = 1024;
    public static final int TYPE_VFX_CHARGING_RIPPLE = 512;
    public static final int TYPE_VFX_CLOSE = 0;
    public static final int TYPE_VFX_DISPLAY_RIPPLE = 64;
    public static final int TYPE_VFX_FP_RIPPLE = 256;
    public static final int TYPE_VFX_HSL_ANIMATION = 2;
    public static final int TYPE_VFX_INSTALL_RIPPLE = 128;
    public static final int TYPE_VFX_OVAL_FP = 4;
    public static final int TYPE_VFX_OVAL_USB = 8;
    public static final int TYPE_VFX_OVAL_WIRELESS = 16;
    public static final int TYPE_VFX_RUNNING = 1;
    public static final int TYPE_VFX_SINGLE_RIPPLE = 32;

    private OplusViewBackgroundRenderEffect() {
    }

    public static void setBackgroundRenderEffect(RenderEffect renderEffect, View view) {
        RenderNode renderNode;
        if (view != null && (renderNode = view.getViewWrapper().getRenderNode()) != null && renderNode.setBackgroundRenderEffect(renderEffect)) {
            view.getViewWrapper().getViewExt().invalidateViewProperty(true, true);
        }
    }

    public static boolean startVfxAnimationBySurfaceController(SurfaceControl.Transaction transaction, int type, float effectDegree, float[] center, float startRadius, float endRadius, SurfaceControl surfaceControl) {
        if (!isParametersCompliant(transaction, effectDegree, center, startRadius, endRadius)) {
            return false;
        }
        if (surfaceControl == null) {
            Log.e(TAG, "startVfxAnimationBySurfaceController surfaceControl cannot null");
            return false;
        }
        transaction.startVfxAnimation(surfaceControl, type, effectDegree, center, startRadius, endRadius);
        return true;
    }

    public static boolean startVfxAnimationByView(SurfaceControl.Transaction transaction, int type, float effectDegree, float[] center, float startRadius, float endRadius, View target) {
        if (!isParametersCompliant(transaction, effectDegree, center, startRadius, endRadius)) {
            return false;
        }
        if (target == null) {
            Log.e(TAG, "startVfxAnimationByView target cannot null");
            return false;
        }
        if (!target.isAttachedToWindow()) {
            Log.e(TAG, "startVfxAnimationByView view not attached to window");
            return false;
        }
        transaction.startVfxAnimation(target.getViewRootImpl().getSurfaceControl(), type, effectDegree, center, startRadius, endRadius);
        return true;
    }

    private static boolean isParametersCompliant(SurfaceControl.Transaction transaction, float effectDegree, float[] center, float startRadius, float endRadius) {
        if (transaction == null) {
            Log.e(TAG, "isParametersCompliant transaction cannot null");
            return false;
        }
        if (center == null) {
            Log.e(TAG, "isParametersCompliant center cannot null");
            return false;
        }
        if (center.length != 2) {
            Log.e(TAG, "isParametersCompliant center point length cannot 2");
            return false;
        }
        if (effectDegree < 0.0f) {
            Log.e(TAG, "isParametersCompliant effectDegree cannot  < 0");
            return false;
        }
        if (startRadius < 0.0f) {
            Log.e(TAG, "isParametersCompliant startRadius cannot  < 0");
            return false;
        }
        if (endRadius < 0.0f) {
            Log.e(TAG, "isParametersCompliant endRadius cannot  < 0");
            return false;
        }
        return true;
    }
}
