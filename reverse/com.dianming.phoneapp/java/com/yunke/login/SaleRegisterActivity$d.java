package com.yunke.login;
 class SaleRegisterActivity$d implements android.text.TextWatcher {
    final synthetic com.yunke.login.SaleRegisterActivity a;

    SaleRegisterActivity$d(com.yunke.login.SaleRegisterActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p3)
    {
        this.a.m.setBackgroundResource(com.yunke.login.R$drawable.et_underline_selector);
        com.yunke.login.SaleRegisterActivity.V(this.a);
        if (com.yunke.login.SaleRegisterActivity.R(this.a).length() <= 0) {
            this.a.o.setVisibility(8);
        } else {
            this.a.o.setVisibility(0);
        }
        this.a.l.setVisibility(8);
        this.a.k.setVisibility(8);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        com.yunke.login.SaleRegisterActivity.T(this.a, p1);
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
