package com.yunke.helper.ui.home;
public final synthetic class j implements com.yunke.common.SelectUpdateAppDialog$c {
    public final synthetic com.yunke.common.net.entity.UpdateAppEntity a;
    public final synthetic String b;
    public final synthetic com.yunke.helper.ui.home.MainActivity c;

    public synthetic j(com.yunke.common.net.entity.UpdateAppEntity p1, String p2, com.yunke.helper.ui.home.MainActivity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onUpdate()
    {
        com.yunke.helper.ui.home.MainActivity.K(this.a, this.b, this.c);
        return;
    }
}
