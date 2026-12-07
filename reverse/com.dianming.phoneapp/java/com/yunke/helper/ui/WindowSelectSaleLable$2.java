package com.yunke.helper.ui;
 class WindowSelectSaleLable$2 implements android.transition.Transition$TransitionListener {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.WindowSelectSaleLable b;

    WindowSelectSaleLable$2(com.yunke.helper.ui.WindowSelectSaleLable p1, int p2)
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
            com.yunke.helper.ui.WindowSelectSaleLable.f(this.b, p2);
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
