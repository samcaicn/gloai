package com.yunke.login;
 class SaleRegisterActivity$c implements android.text.TextWatcher {
    final synthetic com.yunke.login.SaleRegisterActivity a;

    SaleRegisterActivity$c(com.yunke.login.SaleRegisterActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        this.a.f.setVisibility(8);
        this.a.d.setBackgroundResource(com.yunke.login.R$drawable.et_underline_selector);
        com.yunke.login.SaleRegisterActivity.V(this.a);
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
