package com.yunke.material;
 class h0$b implements android.text.TextWatcher {
    final synthetic com.yunke.material.h0 a;

    h0$b(com.yunke.material.h0 p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        com.yunke.material.h0 v2_2 = p2.toString().trim();
        if (v2_2.length() <= 0) {
            com.yunke.material.h0.b(this.a);
            return;
        } else {
            com.yunke.material.h0.d(this.a, v2_2);
            return;
        }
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
