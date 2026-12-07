package com.yunke.login;
 class PassLoginActivity$b implements android.text.TextWatcher {
    final synthetic com.yunke.login.PassLoginActivity a;

    PassLoginActivity$b(com.yunke.login.PassLoginActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        android.widget.TextView v4_5;
        android.widget.TextView v4_0 = this.a;
        if ((v4_0.g.getText().length() != 11) || (android.text.TextUtils.isEmpty(this.a.h.getText()))) {
            v4_5 = 0;
        } else {
            v4_5 = 1;
        }
        v4_0.f.setEnabled(v4_5);
        this.a.c.setVisibility(0);
        this.a.e.setVisibility(8);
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
