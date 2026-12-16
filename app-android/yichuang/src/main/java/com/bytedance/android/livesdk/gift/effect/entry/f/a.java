package com.bytedance.android.livesdk.gift.effect.entry.f;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.bytedance.android.livesdk.gift.effect.entry.a.b;

/* compiled from: AnimationUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static AnimatorSet a(View view, b bVar) {
        return a(view, bVar, -1);
    }

    public static AnimatorSet a(View view, b bVar, int i) {
        return b(view, bVar, 80.0f, 40.0f, i);
    }

    public static AnimatorSet a(View view, b bVar, float f, float f2) {
        return b(view, bVar, f, f2, -1);
    }

    public static AnimatorSet b(View view, b bVar) {
        return b(view, bVar, -1);
    }

    public static AnimatorSet b(View view, b bVar, int i) {
        return a(view, bVar, 50.0f, 0.0f, i);
    }

    public static AnimatorSet a(View view, final b bVar, float f, float f2, int i) {
        float x = view.getX();
        view.getY();
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationX", 750.0f, f).setDuration(666L);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "translationX", f, f2).setDuration(i > 0 ? i : 1334L);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "translationX", f2, -x).setDuration(333L);
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 0.0f).setDuration(200L);
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(666L);
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.effect.entry.f.a.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                b bVar2 = b.this;
                if (bVar2 != null) {
                    bVar2.a(animator);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(duration, duration2, duration3);
        animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(duration4, duration5);
        animatorSet3.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.playTogether(animatorSet2, animatorSet3);
        animatorSet.addListener(bVar);
        return animatorSet;
    }

    private static AnimatorSet b(View view, final b bVar, float f, float f2, int i) {
        float x = view.getX();
        view.getY();
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationX", x, f).setDuration(500L);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "translationX", f, f2).setDuration(2000L);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "translationX", f2, -x).setDuration(i > 0 ? i : 500L);
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.effect.entry.f.a.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                b bVar2 = b.this;
                if (bVar2 != null) {
                    bVar2.a(animator);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(duration, duration2, duration3);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(bVar);
        return animatorSet;
    }
}
