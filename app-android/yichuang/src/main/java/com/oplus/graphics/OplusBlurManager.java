package com.oplus.graphics;

import android.app.ActivityThread;
import android.app.IActivityThreadExt;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusBlurManager {
    private static final String TAG = "OplusBlurManager";

    private OplusBlurManager() {
    }

    public static void setBackgroundBlurRadius(SurfaceControl.Transaction transaction, SurfaceControl sc, int radius) {
        IActivityThreadExt oplusActivityThreadExt = ActivityThread.currentActivityThread().mOplusActivityThreadExt;
        oplusActivityThreadExt.setBackgroundBlurRadius(transaction, sc, radius);
    }

    public static void setBackgroundBlurRadius(SurfaceControl.Transaction transaction, SurfaceControl sc, int radius, OplusBlurParam params) {
        transaction.setBackgroundBlurRadius(sc, radius, params.toFloatArray());
    }

    public static void setBackgroundBlurRadius(View view, int radius, OplusBlurParam params) {
        if (view != null && view.getViewRootImpl() != null) {
            view.getViewRootImpl().getWrapper().getExtImpl().setBackgroundBlurRadius(radius, params.toFloatArray());
        } else {
            Log.d(TAG, "failed to attach window");
        }
    }
}
