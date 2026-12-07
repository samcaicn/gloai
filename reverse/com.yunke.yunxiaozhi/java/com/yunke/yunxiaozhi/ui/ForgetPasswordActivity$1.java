package com.yunke.yunxiaozhi.ui;
 class ForgetPasswordActivity$1 implements android.text.TextWatcher {
    final synthetic com.yunke.yunxiaozhi.ui.ForgetPasswordActivity this$0;

    ForgetPasswordActivity$1(com.yunke.yunxiaozhi.ui.ForgetPasswordActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        String v2_1;
        com.yunke.yunxiaozhi.ui.ForgetPasswordActivity v0 = this.this$0;
        if (p2 != null) {
            v2_1 = p2.toString();
        } else {
            v2_1 = "";
        }
        com.yunke.yunxiaozhi.ui.ForgetPasswordActivity.access$000(v0, v2_1);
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
