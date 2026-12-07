package com.yunke.login;
 class EnterpriseRegisterActivity$e implements android.text.TextWatcher {
    final synthetic com.yunke.login.EnterpriseRegisterActivity a;

    EnterpriseRegisterActivity$e(com.yunke.login.EnterpriseRegisterActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p3)
    {
        android.widget.TextView v3_4;
        android.widget.TextView v3_0 = this.a;
        if ((android.text.TextUtils.isEmpty(v3_0.o.getText())) || (android.text.TextUtils.isEmpty(this.a.j.getText()))) {
            v3_4 = 0;
        } else {
            v3_4 = 1;
        }
        v3_0.r.setEnabled(v3_4);
        if (com.yunke.common.utils.g.k(this.a.j.getText().toString())) {
            this.a.l.setVisibility(8);
            this.a.m.setVisibility(8);
            this.a.j.setBackgroundResource(com.yunke.login.R$drawable.et_underline_selector);
        } else {
            this.a.l.setVisibility(0);
            this.a.m.setVisibility(0);
            this.a.m.setText("密码格式错误！");
            this.a.j.setBackgroundResource(com.yunke.login.R$drawable.et_underline_error);
        }
        this.a.n.setVisibility(8);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        com.yunke.login.EnterpriseRegisterActivity.T(this.a, p1);
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
