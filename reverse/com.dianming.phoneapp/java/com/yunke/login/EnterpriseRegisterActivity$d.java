package com.yunke.login;
 class EnterpriseRegisterActivity$d implements android.text.TextWatcher {
    final synthetic com.yunke.login.EnterpriseRegisterActivity a;

    EnterpriseRegisterActivity$d(com.yunke.login.EnterpriseRegisterActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        android.widget.TextView v4_4;
        android.widget.TextView v4_0 = this.a;
        if ((android.text.TextUtils.isEmpty(v4_0.o.getText())) || (android.text.TextUtils.isEmpty(this.a.j.getText()))) {
            v4_4 = 0;
        } else {
            v4_4 = 1;
        }
        v4_0.r.setEnabled(v4_4);
        if (com.yunke.common.utils.g.k(this.a.o.getText().toString())) {
            this.a.n.setVisibility(8);
            this.a.q.setVisibility(8);
            this.a.o.setBackgroundResource(com.yunke.login.R$drawable.et_underline_selector);
        } else {
            this.a.q.setVisibility(0);
            this.a.n.setText("密码格式错误！");
            this.a.n.setVisibility(0);
            this.a.o.setBackgroundResource(com.yunke.login.R$drawable.et_underline_error);
        }
        this.a.m.setVisibility(8);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        com.yunke.login.EnterpriseRegisterActivity.S(this.a, p1);
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
