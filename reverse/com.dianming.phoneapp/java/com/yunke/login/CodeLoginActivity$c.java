package com.yunke.login;
 class CodeLoginActivity$c implements android.view.View$OnClickListener {
    final synthetic com.yunke.login.CodeLoginActivity a;

    CodeLoginActivity$c(com.yunke.login.CodeLoginActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p5)
    {
        this.a.hideIM();
        if (com.yunke.login.CodeLoginActivity.J(this.a).checkbox.isChecked()) {
            com.yunke.login.CodeLoginActivity v5_12 = this.a;
            v5_12.b = com.yunke.login.CodeLoginActivity.J(v5_12).editCode.getText().toString();
            com.yunke.login.CodeLoginActivity v5_1 = this.a;
            String v0_7 = com.yunke.login.CodeLoginActivity.J(v5_1).editCodePhone.getText().toString();
            String v1_1 = new StringBuilder();
            v1_1.append(System.currentTimeMillis());
            v1_1.append("");
            String v2_2 = this.a;
            com.yunke.login.CodeLoginActivity.K(v5_1, v0_7, v1_1.toString(), v2_2.c, com.yunke.login.CodeLoginActivity.J(v2_2).editCode.getText().toString());
            return;
        } else {
            String v0_9 = Boolean.FALSE;
            new com.lxj.xpopup.XPopup$Builder(this.a).M(v0_9).N(v0_9).O(0).r(new com.yunke.login.LoginAgreementDialog(this.a).Y(new com.yunke.login.CodeLoginActivity$c$a(this))).P();
            return;
        }
    }
}
