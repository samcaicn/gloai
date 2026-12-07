package com.yunke.helper;
 class a0$f implements com.yunke.view.dialog.SelectOpenServiceDialog$a {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.helper.a0 b;

    a0$f(com.yunke.helper.a0 p1, android.app.Activity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a()
    {
        com.hjq.permissions.g0.a0(this.a).q(new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"})).s(new com.yunke.helper.a0$f$a(this));
        return;
    }
}
