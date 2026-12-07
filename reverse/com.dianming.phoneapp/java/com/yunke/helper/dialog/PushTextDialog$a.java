package com.yunke.helper.dialog;
 class PushTextDialog$a implements android.view.View$OnFocusChangeListener {
    final synthetic com.yunke.helper.dialog.PushTextDialog a;

    PushTextDialog$a(com.yunke.helper.dialog.PushTextDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onFocusChange(android.view.View p1, boolean p2)
    {
        if (p2 == 0) {
            com.yunke.helper.dialog.PushTextDialog.b(this.a).setVisibility(8);
            return;
        } else {
            com.yunke.helper.dialog.PushTextDialog.b(this.a).setVisibility(0);
            return;
        }
    }
}
