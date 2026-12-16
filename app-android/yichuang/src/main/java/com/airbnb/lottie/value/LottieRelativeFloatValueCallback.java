package com.airbnb.lottie.value;

import com.airbnb.lottie.utils.MiscUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LottieRelativeFloatValueCallback extends LottieValueCallback<Float> {
    public LottieRelativeFloatValueCallback() {
    }

    public LottieRelativeFloatValueCallback(Float f) {
        super(f);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.airbnb.lottie.value.LottieValueCallback
    public Float getValue(LottieFrameInfo<Float> lottieFrameInfo) {
        return Float.valueOf(MiscUtils.lerp(((Float) ZeusTransformUtils.preCheckCast(lottieFrameInfo.getStartValue(), Float.class, "com.byted.broadcast.lite")).floatValue(), ((Float) ZeusTransformUtils.preCheckCast(lottieFrameInfo.getEndValue(), Float.class, "com.byted.broadcast.lite")).floatValue(), lottieFrameInfo.getInterpolatedKeyframeProgress()) + getOffset(lottieFrameInfo).floatValue());
    }

    public Float getOffset(LottieFrameInfo<Float> lottieFrameInfo) {
        if (this.value == 0) {
            throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
        }
        return (Float) ZeusTransformUtils.preCheckCast(this.value, Float.class, "com.byted.broadcast.lite");
    }
}
