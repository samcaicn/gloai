package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import com.airbnb.lottie.value.ScaleXY;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ScaleKeyframeAnimation extends KeyframeAnimation<ScaleXY> {
    private final ScaleXY scaleXY;

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public /* bridge */ /* synthetic */ Object getValue(Keyframe keyframe, float f) {
        return getValue((Keyframe<ScaleXY>) keyframe, f);
    }

    public ScaleKeyframeAnimation(List<Keyframe<ScaleXY>> list) {
        super((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        if (OptConfig.AB.optSwitch) {
            this.scaleXY = new ScaleXY();
        } else {
            this.scaleXY = null;
        }
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public ScaleXY getValue(Keyframe<ScaleXY> keyframe, float f) {
        ScaleXY scaleXY;
        if (keyframe.startValue == null || keyframe.endValue == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        ScaleXY scaleXY2 = (ScaleXY) ZeusTransformUtils.preCheckCast(keyframe.startValue, ScaleXY.class, "com.byted.broadcast.lite");
        ScaleXY scaleXY3 = (ScaleXY) ZeusTransformUtils.preCheckCast(keyframe.endValue, ScaleXY.class, "com.byted.broadcast.lite");
        if (this.valueCallback != null) {
            return (ScaleXY) ZeusTransformUtils.preCheckCast(this.valueCallback.getValueInternal(keyframe.startFrame, keyframe.endFrame.floatValue(), scaleXY2, scaleXY3, f, getLinearCurrentKeyframeProgress(), getProgress()), ScaleXY.class, "com.byted.broadcast.lite");
        }
        if (OptConfig.AB.optSwitch && (scaleXY = this.scaleXY) != null) {
            scaleXY.set(MiscUtils.lerp(scaleXY2.getScaleX(), scaleXY3.getScaleX(), f), MiscUtils.lerp(scaleXY2.getScaleY(), scaleXY3.getScaleY(), f));
            return this.scaleXY;
        }
        return new ScaleXY(MiscUtils.lerp(scaleXY2.getScaleX(), scaleXY3.getScaleX(), f), MiscUtils.lerp(scaleXY2.getScaleY(), scaleXY3.getScaleY(), f));
    }
}
