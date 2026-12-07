package com.yunke.lib_common.listener;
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
        com.yunke.lib_common.listener.OnClickAnimatorListener.startUpAnimator$lambda$0$0(p0, p1, p2);
        return;
    }

    public static final synthetic int access$getINTERVAL_TIME$p(com.yunke.lib_common.listener.OnClickAnimatorListener p0)
    {
        return p0.INTERVAL_TIME;
    }

    public static final synthetic long access$getLastTime$p(com.yunke.lib_common.listener.OnClickAnimatorListener p2)
    {
        return p2.lastTime;
    }

    public static final synthetic void access$setLastTime$p(com.yunke.lib_common.listener.OnClickAnimatorListener p0, long p1)
    {
        p0.lastTime = p1;
        return;
    }

    public static synthetic void b(android.view.View p0, android.animation.ValueAnimator p1, android.animation.ValueAnimator p2)
    {
        com.yunke.lib_common.listener.OnClickAnimatorListener.startDownAnimator$lambda$0$0(p0, p1, p2);
        return;
    }

    private final void startDownAnimator(android.view.View p6)
    {
        android.animation.ValueAnimator v0_0 = this.ANIMATED_VALUE;
        float[] v1_1 = new float[2];
        v1_1[0] = 1065353216;
        v1_1[1] = v0_0;
        android.animation.ValueAnimator v0_1 = android.animation.ValueAnimator.ofFloat(v1_1);
        v0_1.setDuration(this.DURATION_TIME);
        p33 v5_1 = new p33;
        v5_1(p6, v0_1, 0);
        v0_1.addUpdateListener(v5_1);
        v0_1.start();
        return;
    }

    private static final void startDownAnimator$lambda$0$0(android.view.View p0, android.animation.ValueAnimator p1, android.animation.ValueAnimator p2)
    {
        p2.getClass();
        if (p0 != null) {
            float v2_1 = p1.getAnimatedValue();
            v2_1.getClass();
            p0.setScaleX(((Float) v2_1).floatValue());
        }
        if (p0 != null) {
            float v1_1 = p1.getAnimatedValue();
            v1_1.getClass();
            p0.setScaleY(((Float) v1_1).floatValue());
        }
        return;
    }

    private final void startUpAnimator(android.view.View p5, boolean p6)
    {
        android.animation.ValueAnimator v1_1 = new float[2];
        v1_1[0] = this.ANIMATED_VALUE;
        v1_1[1] = 1065353216;
        android.animation.ValueAnimator v1_2 = android.animation.ValueAnimator.ofFloat(v1_1);
        v1_2.setDuration(this.DURATION_TIME);
        v1_2.addUpdateListener(new p33(p5, v1_2, 1));
        v1_2.addListener(new com.yunke.lib_common.listener.OnClickAnimatorListener$startUpAnimator$1$2(p6, this, p5));
        v1_2.start();
        return;
    }

    private static final void startUpAnimator$lambda$0$0(android.view.View p0, android.animation.ValueAnimator p1, android.animation.ValueAnimator p2)
    {
        p2.getClass();
        if (p0 != null) {
            float v2_1 = p1.getAnimatedValue();
            v2_1.getClass();
            p0.setScaleX(((Float) v2_1).floatValue());
        }
        if (p0 != null) {
            float v1_1 = p1.getAnimatedValue();
            v1_1.getClass();
            p0.setScaleY(((Float) v1_1).floatValue());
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
            if ((v4_1 == 0) || (v4_1.intValue() != 1)) {
                if ((v4_1 != 0) && (v4_1.intValue() == 3)) {
                    this.startUpAnimator(p3, 1);
                }
            } else {
                this.startUpAnimator(p3, 0);
            }
        } else {
            this.startDownAnimator(p3);
        }
        return 1;
    }
}
