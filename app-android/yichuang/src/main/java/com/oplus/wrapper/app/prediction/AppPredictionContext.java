package com.oplus.wrapper.app.prediction;

import android.app.prediction.AppPredictionContext;
import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AppPredictionContext {
    private final android.app.prediction.AppPredictionContext mAppPredictionContext;

    private AppPredictionContext(android.app.prediction.AppPredictionContext appPredictionContext) {
        this.mAppPredictionContext = appPredictionContext;
    }

    public android.app.prediction.AppPredictionContext getAppPredictionContext() {
        return this.mAppPredictionContext;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Builder {
        private final AppPredictionContext.Builder mTarget;

        public Builder(Context context) {
            this.mTarget = new AppPredictionContext.Builder(context);
        }

        public AppPredictionContext build() {
            return new AppPredictionContext(this.mTarget.build());
        }

        public Builder setUiSurface(String uiSurface) {
            this.mTarget.setUiSurface(uiSurface);
            return this;
        }
    }
}
