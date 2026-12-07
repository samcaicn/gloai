package com.yunke.common;
 class SelectUpdateAppDialog$b implements android.view.View$OnClickListener {
    final synthetic com.yunke.common.SelectUpdateAppDialog a;

    SelectUpdateAppDialog$b(com.yunke.common.SelectUpdateAppDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p1)
    {
        if (com.yunke.common.SelectUpdateAppDialog.a(this.a) != null) {
            com.yunke.common.SelectUpdateAppDialog.a(this.a).onUpdate();
        }
        return;
    }
}
