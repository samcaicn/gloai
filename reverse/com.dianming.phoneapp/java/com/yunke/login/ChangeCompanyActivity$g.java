package com.yunke.login;
 class ChangeCompanyActivity$g implements android.text.TextWatcher {
    final synthetic com.yunke.login.ChangeCompanyActivity a;

    ChangeCompanyActivity$g(com.yunke.login.ChangeCompanyActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p3)
    {
        if (com.yunke.login.ChangeCompanyActivity.R(this.a).length() <= 0) {
            this.a.q.setVisibility(8);
        } else {
            this.a.q.setVisibility(0);
            this.a.g.setClickable(1);
            this.a.g.setBackgroundResource(com.yunke.login.R$drawable.login_button_bg_selector);
        }
        this.a.r.setVisibility(8);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        com.yunke.login.ChangeCompanyActivity.U(this.a, p1);
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
