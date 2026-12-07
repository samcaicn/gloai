package com.yunke.helper.ui;
public final class WindowFloatMenu$startAnimator$1$1 implements android.animation.Animator$AnimatorListener {
    final synthetic com.yunke.helper.ui.WindowFloatMenu a;

    WindowFloatMenu$startAnimator$1$1(com.yunke.helper.ui.WindowFloatMenu p1)
    {
        this.a = p1;
        return;
    }

    public void onAnimationCancel(android.animation.Animator p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        return;
    }

    public void onAnimationEnd(android.animation.Animator p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        return;
    }

    public void onAnimationRepeat(android.animation.Animator p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        return;
    }

    public void onAnimationStart(android.animation.Animator p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "animation");
        androidx.constraintlayout.widget.ConstraintLayout v7_7 = com.yunke.helper.ui.WindowFloatMenu.g(this.a);
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = 0;
        if (v7_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_7 = 0;
        }
        int v2 = 0;
        v7_7.clItem1.setVisibility(0);
        androidx.constraintlayout.widget.ConstraintLayout v7_3 = com.yunke.helper.ui.WindowFloatMenu.h(this.a);
        if (v7_3 == 2) {
            androidx.constraintlayout.widget.ConstraintLayout v7_6 = com.yunke.common.utils.b0.b("toggle_sns", 1);
            boolean v3_2 = com.yunke.common.utils.b0.b("key_sns_forwarding", 1);
            com.yunke.helper.ui.databinding.WindowFloatMenuBinding v5_2 = com.yunke.helper.ui.WindowFloatMenu.g(this.a);
            if (v5_2 != null) {
                v0_1 = v5_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if ((v7_6 == null) || (!v3_2)) {
                v2 = 8;
            }
            v0_1.clItem2.setVisibility(v2);
            return;
        } else {
            if (v7_3 == 4) {
                androidx.constraintlayout.widget.ConstraintLayout v7_9 = com.yunke.helper.ui.WindowFloatMenu.g(this.a);
                if (v7_9 != null) {
                    v0_1 = v7_9;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_1.clItem2.setVisibility(8);
                return;
            } else {
                androidx.constraintlayout.widget.ConstraintLayout v7_12 = com.yunke.helper.ui.WindowFloatMenu.g(this.a);
                if (v7_12 != null) {
                    v0_1 = v7_12;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_1.clItem2.setVisibility(0);
                return;
            }
        }
    }
}
