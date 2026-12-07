package com.yunke.helper;
 class a0$c implements com.yunke.view.dialog.SelectOpenServiceDialog$a {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.helper.a0 b;

    a0$c(com.yunke.helper.a0 p1, android.app.Activity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a()
    {
        com.hjq.permissions.g0.a0(this.a).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.a0$c$a(this));
        return;
    }
}
