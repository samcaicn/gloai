package com.airbnb.lottie.value;

import android.graphics.PointF;
import com.airbnb.lottie.utils.MiscUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LottieRelativePointValueCallback extends LottieValueCallback<PointF> {
    private final PointF point;

    public LottieRelativePointValueCallback() {
        this.point = new PointF();
    }

    public LottieRelativePointValueCallback(PointF pointF) {
        super(pointF);
        this.point = new PointF();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.airbnb.lottie.value.LottieValueCallback
    public final PointF getValue(LottieFrameInfo<PointF> lottieFrameInfo) {
        this.point.set(MiscUtils.lerp(((PointF) ZeusTransformUtils.preCheckCast(lottieFrameInfo.getStartValue(), PointF.class, "com.byted.broadcast.lite")).x, ((PointF) ZeusTransformUtils.preCheckCast(lottieFrameInfo.getEndValue(), PointF.class, "com.byted.broadcast.lite")).x, lottieFrameInfo.getInterpolatedKeyframeProgress()), MiscUtils.lerp(((PointF) ZeusTransformUtils.preCheckCast(lottieFrameInfo.getStartValue(), PointF.class, "com.byted.broadcast.lite")).y, ((PointF) ZeusTransformUtils.preCheckCast(lottieFrameInfo.getEndValue(), PointF.class, "com.byted.broadcast.lite")).y, lottieFrameInfo.getInterpolatedKeyframeProgress()));
        PointF offset = getOffset(lottieFrameInfo);
        this.point.offset(offset.x, offset.y);
        return this.point;
    }

    public PointF getOffset(LottieFrameInfo<PointF> lottieFrameInfo) {
        if (this.value == 0) {
            throw new IllegalArgumentException("You must provide a static value in the constructor , call setValue, or override getValue.");
        }
        return (PointF) ZeusTransformUtils.preCheckCast(this.value, PointF.class, "com.byted.broadcast.lite");
    }
}
