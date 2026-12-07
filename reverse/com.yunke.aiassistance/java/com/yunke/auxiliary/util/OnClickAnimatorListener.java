package com.yunke.auxiliary.util;
public abstract class OnClickAnimatorListener implements android.view.View$OnTouchListener {
    private final float ANIMATED_VALUE;
    private final long DURATION_TIME;
    private final int INTERVAL_TIME;
    private long lastTime;

    public static synthetic void $r8$lambda$3kR59jquAhqX-p4DUL7v2jYgIaY(android.view.View p0, android.animation.ValueAnimator p1, android.animation.ValueAnimator p2)
    {
        com.yunke.auxiliary.util.OnClickAnimatorListener.startDownAnimator$lambda$1$lambda$0(p0, p1, p2);
        return;
    }

    public static synthetic void $r8$lambda$dRqeRXs70tNStsFMLwFDPtDVmVM(android.view.View p0, android.animation.ValueAnimator p1, android.animation.ValueAnimator p2)
    {
        com.yunke.auxiliary.util.OnClickAnimatorListener.startUpAnimator$lambda$3$lambda$2(p0, p1, p2);
        return;
    }

    public OnClickAnimatorListener()
    {
        this.INTERVAL_TIME = 500;
        this.DURATION_TIME = 100;
        this.ANIMATED_VALUE = 1064682127;
        return;
    }

    public static final synthetic int access$getINTERVAL_TIME$p(com.yunke.auxiliary.util.OnClickAnimatorListener p0)
    {
        return p0.INTERVAL_TIME;
    }

    public static final synthetic long access$getLastTime$p(com.yunke.auxiliary.util.OnClickAnimatorListener p2)
    {
        return p2.lastTime;
    }

    public static final synthetic void access$setLastTime$p(com.yunke.auxiliary.util.OnClickAnimatorListener p0, long p1)
    {
        p0.lastTime = p1;
        return;
    }

    private final void startDownAnimator(android.view.View p5)
    {
        android.animation.ValueAnimator v0_0 = this.ANIMATED_VALUE;
        com.yunke.auxiliary.util.OnClickAnimatorListener$$ExternalSyntheticLambda0 v1_4 = new float[2];
        v1_4[0] = 1065353216;
        v1_4[1] = v0_0;
        android.animation.ValueAnimator v0_1 = android.animation.ObjectAnimator.ofFloat(v1_4);
        v0_1.setDuration(this.DURATION_TIME);
        v0_1.addUpdateListener(new com.yunke.auxiliary.util.OnClickAnimatorListener$$ExternalSyntheticLambda0(p5, v0_1));
        v0_1.start();
        return;
    }

    private static final void startDownAnimator$lambda$1$lambda$0(android.view.View p1, android.animation.ValueAnimator p2, android.animation.ValueAnimator p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        if (p1 != null) {
            float v0_1 = p2.getAnimatedValue();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type kotlin.Float");
            p1.setScaleX(((Float) v0_1).floatValue());
        }
        if (p1 != null) {
            float v2_1 = p2.getAnimatedValue();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type kotlin.Float");
            p1.setScaleY(((Float) v2_1).floatValue());
        }
        return;
    }

    private final void startUpAnimator(android.view.View p4)
    {
        android.animation.Animator$AnimatorListener v1_7 = new float[2];
        v1_7[0] = this.ANIMATED_VALUE;
        v1_7[1] = 1065353216;
        android.animation.ValueAnimator v0_2 = android.animation.ObjectAnimator.ofFloat(v1_7);
        v0_2.setDuration(this.DURATION_TIME);
        v0_2.addUpdateListener(new com.yunke.auxiliary.util.OnClickAnimatorListener$$ExternalSyntheticLambda1(p4, v0_2));
        v0_2.addListener(((android.animation.Animator$AnimatorListener) new com.yunke.auxiliary.util.OnClickAnimatorListener$startUpAnimator$1$2(this, p4)));
        v0_2.start();
        return;
    }

    private static final void startUpAnimator$lambda$3$lambda$2(android.view.View p1, android.animation.ValueAnimator p2, android.animation.ValueAnimator p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        if (p1 != null) {
            float v0_1 = p2.getAnimatedValue();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type kotlin.Float");
            p1.setScaleX(((Float) v0_1).floatValue());
        }
        if (p1 != null) {
            float v2_1 = p2.getAnimatedValue();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type kotlin.Float");
            p1.setScaleY(((Float) v2_1).floatValue());
        }
        return;
    }

    protected abstract void onClickListener(android.view.View p0);

    public boolean onTouch(android.view.View p3, android.view.MotionEvent p4)
    {
        int v4_1;
        if (p4 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = Integer.valueOf(p4.getAction());
        }
        if ((v4_1 == 0) || (v4_1.intValue() != 0)) {
            if ((v4_1 != 0) && (v4_1.intValue() == 1)) {
                this.startUpAnimator(p3);
            }
        } else {
            this.startDownAnimator(p3);
        }
        return 1;
    }
}
