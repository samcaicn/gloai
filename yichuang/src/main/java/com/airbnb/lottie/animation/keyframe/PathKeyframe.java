package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class PathKeyframe extends Keyframe<PointF> {
    private Path path;
    private final Keyframe<PointF> pointKeyFrame;

    public PathKeyframe(LottieComposition lottieComposition, Keyframe<PointF> keyframe) {
        super(lottieComposition, keyframe.startValue, keyframe.endValue, keyframe.interpolator, keyframe.startFrame, keyframe.endFrame);
        this.pointKeyFrame = keyframe;
        createPath();
    }

    public void createPath() {
        boolean z = (this.endValue == 0 || this.startValue == 0 || !((PointF) ZeusTransformUtils.preCheckCast(this.startValue, PointF.class, "com.byted.broadcast.lite")).equals(((PointF) ZeusTransformUtils.preCheckCast(this.endValue, PointF.class, "com.byted.broadcast.lite")).x, ((PointF) ZeusTransformUtils.preCheckCast(this.endValue, PointF.class, "com.byted.broadcast.lite")).y)) ? false : true;
        if (this.endValue == 0 || z) {
            return;
        }
        this.path = Utils.createPath((PointF) ZeusTransformUtils.preCheckCast(this.startValue, PointF.class, "com.byted.broadcast.lite"), (PointF) ZeusTransformUtils.preCheckCast(this.endValue, PointF.class, "com.byted.broadcast.lite"), this.pointKeyFrame.pathCp1, this.pointKeyFrame.pathCp2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Path getPath() {
        return this.path;
    }
}
