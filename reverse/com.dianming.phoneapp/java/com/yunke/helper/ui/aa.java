package com.yunke.helper.ui;
public final synthetic class aa implements android.widget.PopupMenu$OnMenuItemClickListener {
    public final synthetic com.yunke.helper.ui.WindowSelectCustomerLable a;
    public final synthetic String b;
    public final synthetic String c;

    public synthetic aa(com.yunke.helper.ui.WindowSelectCustomerLable p1, String p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final boolean onMenuItemClick(android.view.MenuItem p4)
    {
        return com.yunke.helper.ui.WindowSelectCustomerLable.c(this.a, this.b, this.c, p4);
    }
}
