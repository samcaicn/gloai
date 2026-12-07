package com.yunke.login;
 class PassLoginActivity$a implements android.text.TextWatcher {
    final synthetic com.yunke.login.PassLoginActivity a;

    PassLoginActivity$a(com.yunke.login.PassLoginActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        String v4_9;
        String v4_0 = this.a;
        if ((v4_0.g.getText().length() != 11) || (android.text.TextUtils.isEmpty(this.a.h.getText()))) {
            v4_9 = 0;
        } else {
            v4_9 = 1;
        }
        v4_0.f.setEnabled(v4_9);
        if (this.a.g.getText().toString().length() <= 11) {
            this.a.g.setBackgroundResource(com.yunke.login.R$drawable.et_underline_selector);
            this.a.b.setText("");
            this.a.b.setVisibility(8);
        } else {
            this.a.b.setText("请输入正确的手机格式！");
            this.a.b.setVisibility(0);
            this.a.g.setBackgroundResource(com.yunke.login.R$drawable.et_underline_error);
        }
        if ((!android.text.TextUtils.isEmpty(this.a.g.getText().toString())) && (this.a.g.getText().toString().length() == 11)) {
            com.yunke.common.net.d.C().b(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.CheckPhoneBody().phone(this.a.g.getText().toString())).enqueue(new com.yunke.login.PassLoginActivity$a$a(this));
            if (!android.text.TextUtils.isEmpty(this.a.h.getText().toString())) {
                com.yunke.common.utils.b0.w(this.a.g.getText().toString());
            }
        }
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
