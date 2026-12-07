package com.yunke.helper.ui;
 class WindowAutoCommentSetting$1 implements android.transition.Transition$TransitionListener {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.WindowAutoCommentSetting b;

    WindowAutoCommentSetting$1(com.yunke.helper.ui.WindowAutoCommentSetting p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onTransitionCancel(android.transition.Transition p1)
    {
        return;
    }

    public void onTransitionEnd(android.transition.Transition p2)
    {
        p2 = this.a;
        if (p2 == 4) {
            com.yunke.helper.ui.WindowAutoCommentSetting.e(this.b, p2);
        }
        return;
    }

    public void onTransitionPause(android.transition.Transition p1)
    {
        return;
    }

    public void onTransitionResume(android.transition.Transition p1)
    {
        return;
    }

    public void onTransitionStart(android.transition.Transition p1)
    {
        return;
    }
}
