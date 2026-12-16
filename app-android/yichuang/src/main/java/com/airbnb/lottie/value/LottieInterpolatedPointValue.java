package com.airbnb.lottie.value;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.utils.MiscUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LottieInterpolatedPointValue extends LottieInterpolatedValue<PointF> {
    private final PointF point;

    @Override // com.airbnb.lottie.value.LottieInterpolatedValue
    /* synthetic */ PointF interpolateValue(PointF pointF, PointF pointF2, float f) {
        return interpolateValue2((PointF) ZeusTransformUtils.preCheckCast(pointF, PointF.class, "com.byted.broadcast.lite"), (PointF) ZeusTransformUtils.preCheckCast(pointF2, PointF.class, "com.byted.broadcast.lite"), f);
    }

    public LottieInterpolatedPointValue(PointF pointF, PointF pointF2) {
        super(pointF, pointF2);
        this.point = new PointF();
    }

    public LottieInterpolatedPointValue(PointF pointF, PointF pointF2, Interpolator interpolator) {
        super(pointF, pointF2, (Interpolator) ZeusTransformUtils.wrapperContextForParams(interpolator, Interpolator.class, "com.byted.broadcast.lite"));
        this.point = new PointF();
    }

    /* renamed from: interpolateValue, reason: avoid collision after fix types in other method */
    PointF interpolateValue2(PointF pointF, PointF pointF2, float f) {
        this.point.set(MiscUtils.lerp(pointF.x, pointF2.x, f), MiscUtils.lerp(pointF.y, pointF2.y, f));
        return this.point;
    }
}
