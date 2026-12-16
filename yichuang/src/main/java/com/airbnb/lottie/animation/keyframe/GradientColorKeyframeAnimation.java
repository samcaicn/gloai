package com.airbnb.lottie.animation.keyframe;

import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.value.Keyframe;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class GradientColorKeyframeAnimation extends KeyframeAnimation<GradientColor> {
    private final GradientColor gradientColor;

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    /* bridge */ /* synthetic */ Object getValue(Keyframe keyframe, float f) {
        return getValue((Keyframe<GradientColor>) keyframe, f);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GradientColorKeyframeAnimation(java.util.List<com.airbnb.lottie.value.Keyframe<com.airbnb.lottie.model.content.GradientColor>> r4) {
        /*
            r3 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            java.util.List r4 = (java.util.List) r4
            r3.<init>(r4)
            r0 = 0
            java.lang.Object r4 = r4.get(r0)
            java.lang.Class<com.airbnb.lottie.value.Keyframe> r2 = com.airbnb.lottie.value.Keyframe.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r2, r1)
            com.airbnb.lottie.value.Keyframe r4 = (com.airbnb.lottie.value.Keyframe) r4
            T r4 = r4.startValue
            java.lang.Class<com.airbnb.lottie.model.content.GradientColor> r2 = com.airbnb.lottie.model.content.GradientColor.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r2, r1)
            com.airbnb.lottie.model.content.GradientColor r4 = (com.airbnb.lottie.model.content.GradientColor) r4
            if (r4 != 0) goto L27
            goto L2b
        L27:
            int r0 = r4.getSize()
        L2b:
            com.airbnb.lottie.model.content.GradientColor r4 = new com.airbnb.lottie.model.content.GradientColor
            float[] r1 = new float[r0]
            int[] r0 = new int[r0]
            r4.<init>(r1, r0)
            r3.gradientColor = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.animation.keyframe.GradientColorKeyframeAnimation.<init>(java.util.List):void");
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    GradientColor getValue(Keyframe<GradientColor> keyframe, float f) {
        this.gradientColor.lerp((GradientColor) ZeusTransformUtils.preCheckCast(keyframe.startValue, GradientColor.class, "com.byted.broadcast.lite"), (GradientColor) ZeusTransformUtils.preCheckCast(keyframe.endValue, GradientColor.class, "com.byted.broadcast.lite"), f);
        return this.gradientColor;
    }
}
