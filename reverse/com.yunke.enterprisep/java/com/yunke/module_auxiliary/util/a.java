package com.yunke.module_auxiliary.util;
public final synthetic class a implements android.animation.ValueAnimator$AnimatorUpdateListener {
    public final synthetic int a;
    public final synthetic android.view.KeyEvent$Callback b;
    public final synthetic android.animation.ValueAnimator c;

    public synthetic a(android.view.KeyEvent$Callback p1, android.animation.ValueAnimator p2, int p3)
    {
        this.a = p3;
        this.b = p1;
        this.c = p2;
        return;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator p4)
    {
        android.animation.ValueAnimator v1 = this.c;
        com.yunke.module_auxiliary.window.DragFloatingWindow v2_1 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.module_auxiliary.util.OnClickAnimatorListener.a(((android.view.View) v2_1), v1, p4);
                return;
            case 1:
                com.yunke.module_auxiliary.util.OnClickAnimatorListener.b(((android.view.View) v2_1), v1, p4);
                return;
            default:
                com.yunke.module_auxiliary.window.DragFloatingWindow.a(((com.yunke.module_auxiliary.window.DragFloatingWindow) v2_1), v1, p4);
                return;
        }
    }
}
