package com.yunke.login;
 class LoginPassActivity$c implements android.text.TextWatcher {
    final synthetic com.yunke.login.LoginPassActivity a;

    LoginPassActivity$c(com.yunke.login.LoginPassActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p3)
    {
        if ((com.yunke.login.LoginPassActivity.K(this.a).editPassPhone.getText().length() != 11) || (android.text.TextUtils.isEmpty(com.yunke.login.LoginPassActivity.K(this.a).editPass.getText()))) {
            int v0_6 = 0;
        } else {
            v0_6 = 1;
        }
        int v0_12;
        com.yunke.login.LoginPassActivity.K(this.a).tvLogin.setEnabled(v0_6);
        if (android.text.TextUtils.isEmpty(com.yunke.login.LoginPassActivity.K(this.a).editPass.getText())) {
            v0_12 = 8;
        } else {
            v0_12 = 4;
        }
        com.yunke.login.LoginPassActivity.K(this.a).ivClear.setVisibility(v0_12);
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
