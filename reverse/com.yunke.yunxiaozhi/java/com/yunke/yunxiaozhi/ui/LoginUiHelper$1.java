package com.yunke.yunxiaozhi.ui;
 class LoginUiHelper$1 implements android.text.TextWatcher {
    final synthetic android.view.View val$clearButton;
    final synthetic Runnable val$onAfterChanged;

    LoginUiHelper$1(android.view.View p1, Runnable p2)
    {
        this.val$clearButton = p1;
        this.val$onAfterChanged = p2;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        if ((p2 == null) || (p2.length() <= 0)) {
            Runnable v2_2 = 8;
        } else {
            v2_2 = 0;
        }
        this.val$clearButton.setVisibility(v2_2);
        Runnable v2_3 = this.val$onAfterChanged;
        if (v2_3 != null) {
            v2_3.run();
        }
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
