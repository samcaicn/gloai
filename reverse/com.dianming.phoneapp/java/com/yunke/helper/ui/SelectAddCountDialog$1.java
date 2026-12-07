package com.yunke.helper.ui;
 class SelectAddCountDialog$1 implements android.view.View$OnFocusChangeListener {
    final synthetic com.yunke.helper.ui.SelectAddCountDialog a;

    SelectAddCountDialog$1(com.yunke.helper.ui.SelectAddCountDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onFocusChange(android.view.View p1, boolean p2)
    {
        if (p2 == 0) {
            com.yunke.helper.ui.SelectAddCountDialog.b(this.a).setVisibility(8);
            return;
        } else {
            com.yunke.helper.ui.SelectAddCountDialog.b(this.a).setVisibility(0);
            return;
        }
    }
}
