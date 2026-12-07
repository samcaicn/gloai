package com.yunke.login;
 class WechatBindPhoneActivity$a implements android.text.TextWatcher {
    final synthetic com.yunke.login.WechatBindPhoneActivity a;

    WechatBindPhoneActivity$a(com.yunke.login.WechatBindPhoneActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p3)
    {
        if ((com.yunke.login.WechatBindPhoneActivity.J(this.a).editCodePhone.getText().length() != 11) || (com.yunke.login.WechatBindPhoneActivity.J(this.a).editCode.getText().length() < 4)) {
            int v0_6 = 0;
        } else {
            v0_6 = 1;
        }
        com.yunke.login.WechatBindPhoneActivity.J(this.a).tvLogin.setEnabled(v0_6);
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
