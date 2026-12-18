package glide.i_.a.a.a.c;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* compiled from: AlphaInAnimation.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a implements b {
    public final float a;

    public a(float f2) {
        this.a = f2;
    }

    @Override // glide.i_.a.a.a.c.b
    public Animator[] a(View view) {
        l.m.b.f.f(view, "view");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", this.a, 1.0f);
        l.m.b.f.b(ofFloat, "animator");
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(new LinearInterpolator());
        return new Animator[]{ofFloat};
    }

    public /* synthetic */ a(float f2, int i, l.m.b.d dVar) {
        this((i & 1) != 0 ? 0.0f : f2);
    }
}
