package com.yunke.login;
 class EnterpriseRegisterActivity$c implements android.text.TextWatcher {
    final synthetic com.yunke.login.EnterpriseRegisterActivity a;

    EnterpriseRegisterActivity$c(com.yunke.login.EnterpriseRegisterActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        this.a.f.setVisibility(8);
        int v2_4 = this.a;
        v2_4.s.setEnabled((android.text.TextUtils.isEmpty(v2_4.d.getText()) ^ 1));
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
