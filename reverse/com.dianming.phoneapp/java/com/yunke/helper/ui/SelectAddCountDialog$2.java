package com.yunke.helper.ui;
 class SelectAddCountDialog$2 extends java.util.TimerTask {
    final synthetic com.yunke.helper.ui.SelectAddCountDialog a;

    SelectAddCountDialog$2(com.yunke.helper.ui.SelectAddCountDialog p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        ((android.view.inputmethod.InputMethodManager) com.yunke.helper.ui.SelectAddCountDialog.a(this.a).getContext().getSystemService("input_method")).showSoftInput(com.yunke.helper.ui.SelectAddCountDialog.a(this.a), 0);
        return;
    }
}
