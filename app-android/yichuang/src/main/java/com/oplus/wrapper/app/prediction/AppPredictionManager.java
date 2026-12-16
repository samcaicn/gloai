package com.oplus.wrapper.app.prediction;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AppPredictionManager {
    private final android.app.prediction.AppPredictionManager mTarget;

    public AppPredictionManager(Context context) {
        this.mTarget = new android.app.prediction.AppPredictionManager(context);
    }

    public AppPredictor createAppPredictionSession(AppPredictionContext predictionContext) {
        return new AppPredictor(this.mTarget.createAppPredictionSession(predictionContext.getAppPredictionContext()));
    }
}
