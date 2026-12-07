package com.yunke.login;
 class CodeLoginActivity$h extends android.text.style.ClickableSpan {
    final synthetic int a;
    final synthetic com.yunke.login.CodeLoginActivity b;

    CodeLoginActivity$h(com.yunke.login.CodeLoginActivity p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.common.module.web.WebActivity.O(this.b, com.yunke.common.net.d.e(), "隐私政策");
        return;
    }

    public void updateDrawState(android.text.TextPaint p2)
    {
        super.updateDrawState(p2);
        p2.setUnderlineText(0);
        p2.setColor(this.a);
        return;
    }
}
