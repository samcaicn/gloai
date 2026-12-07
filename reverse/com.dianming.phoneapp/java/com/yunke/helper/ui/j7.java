package com.yunke.helper.ui;
public final synthetic class j7 implements android.content.DialogInterface$OnClickListener {
    public final synthetic android.widget.EditText a;
    public final synthetic android.widget.EditText b;
    public final synthetic com.yunke.helper.ui.UiTestActivity c;
    public final synthetic android.widget.EditText d;

    public synthetic j7(android.widget.EditText p1, android.widget.EditText p2, com.yunke.helper.ui.UiTestActivity p3, android.widget.EditText p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void onClick(android.content.DialogInterface p7, int p8)
    {
        com.yunke.helper.ui.UiTestActivity.b0(this.a, this.b, this.c, this.d, p7, p8);
        return;
    }
}
