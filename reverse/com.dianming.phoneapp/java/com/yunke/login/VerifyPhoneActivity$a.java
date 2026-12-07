package com.yunke.login;
 class VerifyPhoneActivity$a implements android.text.TextWatcher {
    final synthetic com.yunke.login.VerifyPhoneActivity a;

    VerifyPhoneActivity$a(com.yunke.login.VerifyPhoneActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p3)
    {
        if ((android.text.TextUtils.isEmpty(com.yunke.login.VerifyPhoneActivity.J(this.a).editCodePhone.getText().toString())) || (com.yunke.login.VerifyPhoneActivity.J(this.a).editCodePhone.getText().toString().length() != 11)) {
            int v0_8 = 0;
        } else {
            v0_8 = 1;
        }
        com.yunke.login.VerifyPhoneActivity.J(this.a).tvSend.setEnabled(v0_8);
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
