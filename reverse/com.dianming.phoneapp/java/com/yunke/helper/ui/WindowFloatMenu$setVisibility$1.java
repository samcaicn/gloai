package com.yunke.helper.ui;
public final class WindowFloatMenu$setVisibility$1 implements android.animation.Animator$AnimatorListener {
    final synthetic com.yunke.helper.ui.WindowFloatMenu a;
    final synthetic int b;

    WindowFloatMenu$setVisibility$1(com.yunke.helper.ui.WindowFloatMenu p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onAnimationCancel(android.animation.Animator p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        return;
    }

    public void onAnimationEnd(android.animation.Animator p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        com.yunke.helper.ui.WindowFloatMenu.i(this.a, this.b);
        return;
    }

    public void onAnimationRepeat(android.animation.Animator p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        return;
    }

    public void onAnimationStart(android.animation.Animator p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "animation");
        androidx.constraintlayout.widget.ConstraintLayout v4_6 = com.yunke.helper.ui.WindowFloatMenu.g(this.a);
        com.yunke.helper.ui.databinding.WindowFloatMenuBinding v0_1 = 0;
        if (v4_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_6 = 0;
        }
        v4_6.clItem1.setVisibility(8);
        androidx.constraintlayout.widget.ConstraintLayout v4_3 = com.yunke.helper.ui.WindowFloatMenu.g(this.a);
        if (v4_3 != null) {
            v0_1 = v4_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_1.clItem2.setVisibility(8);
        return;
    }
}
