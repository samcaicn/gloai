package com.airbnb.lottie.value;

import android.view.animation.Interpolator;
import com.airbnb.lottie.utils.MiscUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LottieInterpolatedIntegerValue extends LottieInterpolatedValue<Integer> {
    @Override // com.airbnb.lottie.value.LottieInterpolatedValue
    /* synthetic */ Integer interpolateValue(Integer num, Integer num2, float f) {
        return interpolateValue2((Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, "com.byted.broadcast.lite"), (Integer) ZeusTransformUtils.preCheckCast(num2, Integer.class, "com.byted.broadcast.lite"), f);
    }

    public LottieInterpolatedIntegerValue(Integer num, Integer num2) {
        super(num, num2);
    }

    public LottieInterpolatedIntegerValue(Integer num, Integer num2, Interpolator interpolator) {
        super(num, num2, (Interpolator) ZeusTransformUtils.wrapperContextForParams(interpolator, Interpolator.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: interpolateValue, reason: avoid collision after fix types in other method */
    Integer interpolateValue2(Integer num, Integer num2, float f) {
        return Integer.valueOf(MiscUtils.lerp(num.intValue(), num2.intValue(), f));
    }
}
