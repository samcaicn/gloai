package com.airbnb.lottie.value;

import android.view.animation.Interpolator;
import com.airbnb.lottie.utils.MiscUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LottieInterpolatedFloatValue extends LottieInterpolatedValue<Float> {
    @Override // com.airbnb.lottie.value.LottieInterpolatedValue
    /* synthetic */ Float interpolateValue(Float f, Float f2, float f3) {
        return interpolateValue2((Float) ZeusTransformUtils.preCheckCast(f, Float.class, "com.byted.broadcast.lite"), (Float) ZeusTransformUtils.preCheckCast(f2, Float.class, "com.byted.broadcast.lite"), f3);
    }

    public LottieInterpolatedFloatValue(Float f, Float f2) {
        super(f, f2);
    }

    public LottieInterpolatedFloatValue(Float f, Float f2, Interpolator interpolator) {
        super(f, f2, (Interpolator) ZeusTransformUtils.wrapperContextForParams(interpolator, Interpolator.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: interpolateValue, reason: avoid collision after fix types in other method */
    Float interpolateValue2(Float f, Float f2, float f3) {
        return Float.valueOf(MiscUtils.lerp(f.floatValue(), f2.floatValue(), f3));
    }
}
