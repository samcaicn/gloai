package com.yunke.helper.ui.function;
public final class FunctionUiHelper$switchTab$1 implements android.view.animation.Animation$AnimationListener {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic String b;
    final synthetic android.view.View c;
    final synthetic android.view.animation.Animation d;

    FunctionUiHelper$switchTab$1(kotlin.jvm.functions.Function1 p1, String p2, android.view.View p3, android.view.animation.Animation p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void onAnimationEnd(android.view.animation.Animation p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        this.a.invoke(this.b);
        this.c.startAnimation(this.d);
        return;
    }

    public void onAnimationRepeat(android.view.animation.Animation p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        return;
    }

    public void onAnimationStart(android.view.animation.Animation p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        return;
    }
}
