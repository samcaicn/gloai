package com.yunke.helper.dialog;
public final synthetic class y implements android.view.View$OnClickListener {
    public final synthetic android.widget.EditText a;
    public final synthetic android.widget.TextView b;
    public final synthetic com.yunke.helper.dialog.AwtPhoneDialog c;

    public synthetic y(android.widget.EditText p1, android.widget.TextView p2, com.yunke.helper.dialog.AwtPhoneDialog p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p4)
    {
        com.yunke.helper.dialog.AwtPhoneDialog.W(this.a, this.b, this.c, p4);
        return;
    }
}
