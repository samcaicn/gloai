package com.yunke.login;
 class LoginPassActivity$a implements android.view.View$OnClickListener {
    final synthetic com.yunke.login.LoginPassActivity a;

    LoginPassActivity$a(com.yunke.login.LoginPassActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        this.a.hideIM();
        if (com.yunke.login.LoginPassActivity.K(this.a).checkbox.isChecked()) {
            this.a.S();
            return;
        } else {
            com.yunke.login.LoginAgreementDialog v0_1 = Boolean.FALSE;
            new com.lxj.xpopup.XPopup$Builder(this.a).M(v0_1).N(v0_1).O(0).r(new com.yunke.login.LoginAgreementDialog(this.a).Y(new com.yunke.login.LoginPassActivity$a$a(this))).P();
            return;
        }
    }
}
