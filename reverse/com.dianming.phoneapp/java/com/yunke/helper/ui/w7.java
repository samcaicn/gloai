package com.yunke.helper.ui;
public final synthetic class w7 implements android.content.DialogInterface$OnClickListener {
    public final synthetic android.widget.EditText a;
    public final synthetic android.widget.EditText b;
    public final synthetic android.widget.EditText c;
    public final synthetic com.yunke.helper.ui.UiTestActivity d;

    public synthetic w7(android.widget.EditText p1, android.widget.EditText p2, android.widget.EditText p3, com.yunke.helper.ui.UiTestActivity p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void onClick(android.content.DialogInterface p7, int p8)
    {
        com.yunke.helper.ui.UiTestActivity.c0(this.a, this.b, this.c, this.d, p7, p8);
        return;
    }
}
