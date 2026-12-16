package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.value.Keyframe;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class PathKeyframeAnimation extends KeyframeAnimation<PointF> {
    private PathMeasure pathMeasure;
    private PathKeyframe pathMeasureKeyframe;
    private final PointF point;
    private final float[] pos;

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public /* bridge */ /* synthetic */ Object getValue(Keyframe keyframe, float f) {
        return getValue((Keyframe<PointF>) keyframe, f);
    }

    public PathKeyframeAnimation(List<? extends Keyframe<PointF>> list) {
        super((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        this.point = new PointF();
        this.pos = new float[2];
        if (OptConfig.AB.optSwitch) {
            this.pathMeasure = new PathMeasure();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public PointF getValue(Keyframe<PointF> keyframe, float f) {
        PathMeasure pathMeasure;
        PathKeyframe pathKeyframe = (PathKeyframe) ZeusTransformUtils.preCheckCast(keyframe, PathKeyframe.class, "com.byted.broadcast.lite");
        Path path = pathKeyframe.getPath();
        if (path == null) {
            return (PointF) ZeusTransformUtils.preCheckCast(keyframe.startValue, PointF.class, "com.byted.broadcast.lite");
        }
        if (this.valueCallback != null) {
            return (PointF) ZeusTransformUtils.preCheckCast(this.valueCallback.getValueInternal(pathKeyframe.startFrame, pathKeyframe.endFrame.floatValue(), pathKeyframe.startValue, pathKeyframe.endValue, getLinearCurrentKeyframeProgress(), f, getProgress()), PointF.class, "com.byted.broadcast.lite");
        }
        if (this.pathMeasureKeyframe != pathKeyframe) {
            if (OptConfig.AB.optSwitch && (pathMeasure = this.pathMeasure) != null) {
                pathMeasure.setPath(path, false);
            } else {
                this.pathMeasure = new PathMeasure(path, false);
            }
            this.pathMeasureKeyframe = pathKeyframe;
        }
        PathMeasure pathMeasure2 = this.pathMeasure;
        pathMeasure2.getPosTan(f * pathMeasure2.getLength(), this.pos, null);
        PointF pointF = this.point;
        float[] fArr = this.pos;
        pointF.set(fArr[0], fArr[1]);
        return this.point;
    }
}
