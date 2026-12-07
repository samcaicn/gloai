package com.yunke.login;
 class SaleRegisterActivity$e implements android.text.TextWatcher {
    final synthetic com.yunke.login.SaleRegisterActivity a;

    SaleRegisterActivity$e(com.yunke.login.SaleRegisterActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p3)
    {
        this.a.h.setBackgroundResource(com.yunke.login.R$drawable.et_underline_selector);
        com.yunke.login.SaleRegisterActivity.V(this.a);
        if (com.yunke.login.SaleRegisterActivity.S(this.a).length() <= 0) {
            this.a.j.setVisibility(8);
        } else {
            this.a.j.setVisibility(0);
        }
        this.a.l.setVisibility(8);
        this.a.k.setVisibility(8);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        com.yunke.login.SaleRegisterActivity.U(this.a, p1);
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
