package com.yunke.helper.ui;
public final synthetic class c8 implements android.content.DialogInterface$OnClickListener {
    public final synthetic com.yunke.helper.ui.UiTestActivity a;
    public final synthetic String b;
    public final synthetic int c;
    public final synthetic String d;

    public synthetic c8(com.yunke.helper.ui.UiTestActivity p1, String p2, int p3, String p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void onClick(android.content.DialogInterface p7, int p8)
    {
        com.yunke.helper.ui.UiTestActivity.X(this.a, this.b, this.c, this.d, p7, p8);
        return;
    }
}
