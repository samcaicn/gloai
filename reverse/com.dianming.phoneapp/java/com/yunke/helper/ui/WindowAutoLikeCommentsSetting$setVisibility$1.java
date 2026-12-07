package com.yunke.helper.ui;
public final class WindowAutoLikeCommentsSetting$setVisibility$1 implements android.transition.Transition$TransitionListener {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.WindowAutoLikeCommentsSetting b;

    WindowAutoLikeCommentsSetting$setVisibility$1(int p1, com.yunke.helper.ui.WindowAutoLikeCommentsSetting p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onTransitionCancel(android.transition.Transition p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "transition");
        return;
    }

    public void onTransitionEnd(android.transition.Transition p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "transition");
        int v2_1 = this.a;
        if (v2_1 == 4) {
            com.yunke.helper.ui.WindowAutoLikeCommentsSetting.f(this.b, v2_1);
        }
        return;
    }

    public void onTransitionPause(android.transition.Transition p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "transition");
        return;
    }

    public void onTransitionResume(android.transition.Transition p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "transition");
        return;
    }

    public void onTransitionStart(android.transition.Transition p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "transition");
        return;
    }
}
