package com.yunke.helper.dialog;
 class PushTextDialog$b extends java.util.TimerTask {
    final synthetic com.yunke.helper.dialog.PushTextDialog a;

    PushTextDialog$b(com.yunke.helper.dialog.PushTextDialog p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        ((android.view.inputmethod.InputMethodManager) com.yunke.helper.dialog.PushTextDialog.a(this.a).getContext().getSystemService("input_method")).showSoftInput(com.yunke.helper.dialog.PushTextDialog.a(this.a), 0);
        return;
    }
}
