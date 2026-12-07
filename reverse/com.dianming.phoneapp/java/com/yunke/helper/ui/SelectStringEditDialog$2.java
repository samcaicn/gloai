package com.yunke.helper.ui;
 class SelectStringEditDialog$2 extends java.util.TimerTask {
    final synthetic com.yunke.helper.ui.SelectStringEditDialog a;

    SelectStringEditDialog$2(com.yunke.helper.ui.SelectStringEditDialog p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        ((android.view.inputmethod.InputMethodManager) com.yunke.helper.ui.SelectStringEditDialog.a(this.a).getContext().getSystemService("input_method")).showSoftInput(com.yunke.helper.ui.SelectStringEditDialog.a(this.a), 0);
        return;
    }
}
