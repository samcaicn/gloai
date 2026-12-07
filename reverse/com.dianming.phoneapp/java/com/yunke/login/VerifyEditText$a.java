package com.yunke.login;
 class VerifyEditText$a implements android.text.TextWatcher {
    final synthetic com.yunke.login.VerifyEditText a;

    VerifyEditText$a(com.yunke.login.VerifyEditText p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.login.VerifyEditText$b v3_10 = com.yunke.login.VerifyEditText.c(this.a).iterator();
            while (v3_10.hasNext()) {
                com.yunke.login.VerifyEditText v0_2 = ((com.yunke.login.HelperEditText) v3_10.next());
                if (android.text.TextUtils.isEmpty(v0_2.getText())) {
                    v0_2.requestFocus();
                    this.a.i();
                    return;
                }
            }
            if (com.yunke.login.VerifyEditText.d(this.a) != null) {
                com.yunke.login.VerifyEditText v0_0 = this.a;
                com.yunke.login.VerifyEditText.d(this.a).b(v0_0, v0_0.getContent());
            }
        }
        this.a.i();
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
