package com.yunke.module_auxiliary.util;
public abstract class OnClickAnimatorListener implements android.view.View$OnTouchListener {
    private final float ANIMATED_VALUE;
    private final long DURATION_TIME;
    private final int INTERVAL_TIME;
    private long lastTime;

    public OnClickAnimatorListener()
    {
        this.INTERVAL_TIME = 500;
        this.DURATION_TIME = 100;
        this.ANIMATED_VALUE = 1064682127;
        return;
    }

    public static synthetic void a(android.view.View p0, android.animation.ValueAnimator p1, android.animation.ValueAnimator p2)
    {
        com.yunke.module_auxiliary.util.OnClickAnimatorListener.startDownAnimator$lambda$1$lambda$0(p0, p1, p2);
        return;
    }

    public static final synthetic int access$getINTERVAL_TIME$p(com.yunke.module_auxiliary.util.OnClickAnimatorListener p0)
    {
        return p0.INTERVAL_TIME;
    }

    public static final synthetic long access$getLastTime$p(com.yunke.module_auxiliary.util.OnClickAnimatorListener p2)
    {
        return p2.lastTime;
    }

    public static final synthetic void access$setLastTime$p(com.yunke.module_auxiliary.util.OnClickAnimatorListener p0, long p1)
    {
        p0.lastTime = p1;
        return;
    }

    public static synthetic void b(android.view.View p0, android.animation.ValueAnimator p1, android.animation.ValueAnimator p2)
    {
        com.yunke.module_auxiliary.util.OnClickAnimatorListener.startUpAnimator$lambda$3$lambda$2(p0, p1, p2);
        return;
    }

    private final void startDownAnimator(android.view.View p6)
    {
        android.animation.ValueAnimator v0_1 = new float[2];
        v0_1[0] = 1065353216;
        v0_1[1] = this.ANIMATED_VALUE;
        android.animation.ValueAnimator v0_2 = android.animation.ValueAnimator.ofFloat(v0_1);
        v0_2.setDuration(this.DURATION_TIME);
        v0_2.addUpdateListener(new com.yunke.module_auxiliary.util.a(p6, v0_2, 0));
        v0_2.start();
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

    private final void startUpAnimator(android.view.View p6)
    {
        android.animation.ValueAnimator v0_1 = new float[2];
        v0_1[0] = this.ANIMATED_VALUE;
        v0_1[1] = 1065353216;
        android.animation.ValueAnimator v0_2 = android.animation.ValueAnimator.ofFloat(v0_1);
        v0_2.setDuration(this.DURATION_TIME);
        v0_2.addUpdateListener(new com.yunke.module_auxiliary.util.a(p6, v0_2, 1));
        v0_2.addListener(new com.yunke.module_auxiliary.util.OnClickAnimatorListener$startUpAnimator$1$2(this, p6));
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

    public abstract void onClickListener(android.view.View p0);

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
