package com.yunke.helper.ui.wxcontacts.frag;
public final class FollowInformationFragment$initView$1$onPageFinished$1 implements java.lang.Runnable {
    private int a;
    final synthetic com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment b;

    FollowInformationFragment$initView$1$onPageFinished$1(com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment p1)
    {
        this.b = p1;
        this.a = 1;
        return;
    }

    public final int a()
    {
        return this.a;
    }

    public final void b(int p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        if (this.a > 0) {
            this.b.s().web.loadUrl("javascript:App.resize(document.documentElement.clientWidth, document.getElementById(\'timeline\')?.scrollHeight)");
            this.b.u().postDelayed(this, 1000);
            this.a = (this.a - 1);
        }
        return;
    }
}
