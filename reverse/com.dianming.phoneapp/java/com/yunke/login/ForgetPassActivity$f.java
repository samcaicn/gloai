package com.yunke.login;
 class ForgetPassActivity$f implements android.text.TextWatcher {
    final synthetic com.yunke.login.ForgetPassActivity a;

    ForgetPassActivity$f(com.yunke.login.ForgetPassActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        android.widget.TextView v4_4;
        android.widget.TextView v4_0 = this.a;
        if ((android.text.TextUtils.isEmpty(v4_0.r.getText())) || (android.text.TextUtils.isEmpty(this.a.o.getText()))) {
            v4_4 = 0;
        } else {
            v4_4 = 1;
        }
        v4_0.g.setEnabled(v4_4);
        if ((android.text.TextUtils.isEmpty(this.a.r.getText())) || (com.yunke.common.utils.g.k(this.a.r.getText().toString()))) {
            this.a.v.setVisibility(8);
            this.a.t.setVisibility(8);
            this.a.r.setBackgroundResource(com.yunke.login.R$drawable.et_underline_selector);
        } else {
            this.a.t.setVisibility(0);
            this.a.v.setText("密码格式错误！");
            this.a.v.setVisibility(0);
            this.a.r.setBackgroundResource(com.yunke.login.R$drawable.et_underline_error);
        }
        this.a.u.setVisibility(8);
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
