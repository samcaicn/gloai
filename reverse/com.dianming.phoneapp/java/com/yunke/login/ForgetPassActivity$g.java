package com.yunke.login;
 class ForgetPassActivity$g implements android.text.TextWatcher {
    final synthetic com.yunke.login.ForgetPassActivity a;

    ForgetPassActivity$g(com.yunke.login.ForgetPassActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p3)
    {
        android.widget.TextView v3_4;
        android.widget.TextView v3_0 = this.a;
        if ((android.text.TextUtils.isEmpty(v3_0.r.getText())) || (android.text.TextUtils.isEmpty(this.a.o.getText()))) {
            v3_4 = 0;
        } else {
            v3_4 = 1;
        }
        v3_0.g.setEnabled(v3_4);
        if ((android.text.TextUtils.isEmpty(this.a.o.getText())) || (com.yunke.common.utils.g.k(this.a.o.getText().toString()))) {
            this.a.q.setVisibility(8);
            this.a.u.setVisibility(8);
            this.a.o.setBackgroundResource(com.yunke.login.R$drawable.et_underline_selector);
        } else {
            this.a.q.setVisibility(0);
            this.a.u.setVisibility(0);
            this.a.u.setText("密码格式错误！");
            this.a.o.setBackgroundResource(com.yunke.login.R$drawable.et_underline_error);
        }
        this.a.v.setVisibility(8);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
