package com.yunke.helper.ui;
 class SelectLabel2Dialog$3 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.SelectLabel2Dialog a;

    SelectLabel2Dialog$3(com.yunke.helper.ui.SelectLabel2Dialog p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        com.yunke.helper.ui.SelectLabel2Dialog v4_3 = p4.toString().trim();
        String v1_2 = new StringBuilder();
        v1_2.append("String trim:  ");
        v1_2.append(v4_3);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        if (v4_3.length() <= 0) {
            com.yunke.helper.ui.SelectLabel2Dialog.b(this.a);
            return;
        } else {
            com.yunke.helper.ui.SelectLabel2Dialog.c(this.a, v4_3);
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
