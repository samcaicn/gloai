package com.yunke.login;
 class CodeLoginActivity$c$a implements com.yunke.login.LoginAgreementDialog$c {
    final synthetic com.yunke.login.CodeLoginActivity$c a;

    CodeLoginActivity$c$a(com.yunke.login.CodeLoginActivity$c p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        return;
    }

    public void b()
    {
        com.yunke.login.CodeLoginActivity.J(this.a.a).checkbox.setChecked(1);
        com.yunke.login.CodeLoginActivity v0_7 = this.a.a;
        v0_7.b = com.yunke.login.CodeLoginActivity.J(v0_7).editCode.getText().toString();
        com.yunke.login.CodeLoginActivity v0_3 = this.a.a;
        String v1_7 = com.yunke.login.CodeLoginActivity.J(v0_3).editCodePhone.getText().toString();
        String v2_1 = new StringBuilder();
        v2_1.append(System.currentTimeMillis());
        v2_1.append("");
        String v3_3 = this.a.a;
        com.yunke.login.CodeLoginActivity.K(v0_3, v1_7, v2_1.toString(), v3_3.c, com.yunke.login.CodeLoginActivity.J(v3_3).editCode.getText().toString());
        return;
    }

    public void c()
    {
        com.yunke.common.module.web.WebActivity.O(this.a.a, com.yunke.common.net.d.e(), "隐私政策");
        return;
    }

    public void d()
    {
        com.yunke.common.module.web.WebActivity.O(this.a.a, com.yunke.common.net.d.f(), "用户协议");
        return;
    }
}
