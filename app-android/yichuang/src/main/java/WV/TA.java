package WV;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TA {
    public UA a;
    public ValueAnimator b;
    public boolean c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;

    public final void a() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.b = ofFloat;
        ofFloat.setDuration(100L);
        this.b.setInterpolator(new LinearInterpolator());
        this.b.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: WV.SA
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                TA ta = TA.this;
                float f = ta.f;
                ta.d = (valueAnimator.getAnimatedFraction() * (ta.h - f)) + f;
                float f2 = ta.g;
                float animatedFraction = (valueAnimator.getAnimatedFraction() * (ta.i - f2)) + f2;
                ta.e = animatedFraction;
                ta.a.a(ta.d, animatedFraction);
            }
        });
    }
}
