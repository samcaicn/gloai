package com.yunke.helper.ui;
 class WindowContactInfo$3 implements android.transition.Transition$TransitionListener {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.WindowContactInfo b;

    WindowContactInfo$3(com.yunke.helper.ui.WindowContactInfo p1, int p2)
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
        com.yunke.helper.action.WechatCurrentActivity v2_0 = this.a;
        if (v2_0 == 4) {
            com.yunke.helper.ui.WindowContactInfo.l(this.b, v2_0);
            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.chatting.ChattingUI");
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
