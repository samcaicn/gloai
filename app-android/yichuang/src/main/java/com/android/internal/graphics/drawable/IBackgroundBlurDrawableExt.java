package com.android.internal.graphics.drawable;

import android.graphics.Path;
import android.graphics.Rect;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IBackgroundBlurDrawableExt {
    default BackgroundBlurDrawable.BlurRegion[] sortBlurRegionsIfNeeded(BackgroundBlurDrawable.BlurRegion[] tmpBlurRegions) {
        return tmpBlurRegions;
    }

    default void setPackageName(String packageName) {
    }

    default void setBlurParams(Object blurParams) {
    }

    default float[] blurParamToFloatArray() {
        return new float[0];
    }

    default void buildRectPathWithSmoothWeight(Path path, Rect bounds, float[] tmpRadii, Path.Direction dir) {
    }
}
