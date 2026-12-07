package com.yunke.login;
 class LoginAgreementDialog$b extends android.text.style.ClickableSpan {
    final synthetic int a;
    final synthetic com.yunke.login.LoginAgreementDialog b;

    LoginAgreementDialog$b(com.yunke.login.LoginAgreementDialog p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p1)
    {
        if (com.yunke.login.LoginAgreementDialog.X(this.b) != null) {
            com.yunke.login.LoginAgreementDialog.X(this.b).c();
        }
        this.b.t();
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
