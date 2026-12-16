package android.view;

import com.oplus.view.OplusRenderNodeAnimator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusClipAnimator extends OplusRenderNodeAnimator {
    public OplusClipAnimator(OplusRenderNodeAnimator.SpringProperty clipProperty, OplusRenderNodeAnimator.SpringProperty radiusProperty, OplusRenderNodeAnimator.SpringProperty alphaProperty) {
        super(nCreateOplusClipAnimator(clipProperty, radiusProperty, alphaProperty));
    }

    public OplusClipAnimator(OplusRenderNodeAnimator.SpringProperty clipProperty, OplusRenderNodeAnimator.SpringProperty radiusProperty, float alphaProperty) {
        super(nCreateOplusClipAnimatorA(clipProperty, radiusProperty, alphaProperty));
    }

    public OplusClipAnimator(OplusRenderNodeAnimator.SpringProperty clipProperty, float radiusProperty, float alphaProperty) {
        super(nCreateOplusClipAnimatorRA(clipProperty, radiusProperty, alphaProperty));
    }
}
