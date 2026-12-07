package com.yunke.helper.ui;
 class SelectLabelDialog$3 implements android.content.DialogInterface$OnClickListener {
    final synthetic com.yunke.helper.ui.SelectLabelDialog a;

    SelectLabelDialog$3(com.yunke.helper.ui.SelectLabelDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.content.DialogInterface p1, int p2)
    {
        if (com.yunke.helper.ui.SelectLabelDialog.b(this.a) != null) {
            com.yunke.helper.ui.SelectLabelDialog.b(this.a).onSelectCancel();
        }
        return;
    }
}
