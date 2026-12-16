package com.android.internal.graphics.drawable;

import com.android.internal.graphics.drawable.BackgroundBlurDrawable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IBackgroundBlurDrawableWrapper {
    default IBackgroundBlurDrawableExt getExtImpl() {
        return null;
    }

    default BackgroundBlurDrawable.Aggregator getAggregator() {
        return null;
    }

    default void updatePathWhenWeightChange() {
    }
}
