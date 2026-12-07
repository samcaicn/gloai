package com.yunke.helper.ui.tiktok.adapter;
public final synthetic class c implements android.view.View$OnFocusChangeListener {
    public final synthetic android.widget.EditText a;

    public synthetic c(android.widget.EditText p1)
    {
        this.a = p1;
        return;
    }

    public final void onFocusChange(android.view.View p2, boolean p3)
    {
        com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyChannelProvider.a(this.a, p2, p3);
        return;
    }
}
