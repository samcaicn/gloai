package com.yunke.helper.rgx;
 class SampleApplicationLike$1 extends com.yunke.view.a {
    final synthetic com.yunke.helper.rgx.SampleApplicationLike this$0;

    SampleApplicationLike$1(com.yunke.helper.rgx.SampleApplicationLike p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onCreateBefore(android.app.Activity p1, android.os.Bundle p2)
    {
        super.onCreateBefore(p1, p2);
        com.yunke.common.utils.a.g(p1);
        return;
    }

    public void onDestroyBefore(android.app.Activity p1)
    {
        super.onDestroyBefore(p1);
        com.yunke.common.utils.a.h(p1);
        return;
    }

    public void onPauseAfter(android.app.Activity p1)
    {
        super.onPauseAfter(p1);
        return;
    }

    public void onPauseBefore(android.app.Activity p3)
    {
        super.onPauseBefore(p3);
        com.yunke.common.utils.a.i(p3);
        if ((!"com.yunke.helper.ui.SplashActivity".equals(p3.getClass().getName())) && (!"com.yunke.login.OneKeyLoginCheckActivity".equals(p3.getClass().getName()))) {
            com.yunke.helper.ui.FloatWindowUtil.Q().a0(this.this$0.getApplication().getApplicationContext());
        }
        return;
    }

    public void onResumeAfter(android.app.Activity p1)
    {
        super.onResumeAfter(p1);
        com.yunke.helper.ui.FloatWindowUtil.Q().h0();
        com.yunke.helper.ui.FloatWindowUtil.Q().j0();
        return;
    }

    public void onResumeBefore(android.app.Activity p1)
    {
        super.onResumeBefore(p1);
        com.yunke.common.utils.a.j(p1);
        return;
    }
}
