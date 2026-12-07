package com.yunke.helper.ui.windows;
public final class WindowWWSessionRecord$setVisibility$1 implements android.view.animation.Animation$AnimationListener {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.windows.WindowWWSessionRecord b;

    WindowWWSessionRecord$setVisibility$1(int p1, com.yunke.helper.ui.windows.WindowWWSessionRecord p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onAnimationEnd(android.view.animation.Animation p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "animation");
        int v2_1 = this.a;
        if (v2_1 == 4) {
            com.yunke.helper.ui.windows.WindowWWSessionRecord.b(this.b, v2_1);
        }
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
