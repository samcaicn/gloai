package com.yunke.helper;
 class a0$b implements com.yunke.view.dialog.SelectOpenServiceDialog$a {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.helper.a0 b;

    a0$b(com.yunke.helper.a0 p1, android.app.Activity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a()
    {
        if (!"Meizu".equals(android.os.Build.MANUFACTURER)) {
            String v2_5 = new StringBuilder();
            v2_5.append("package:");
            v2_5.append(this.a.getPackageName());
            this.a.startActivity(new android.content.Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", android.net.Uri.parse(v2_5.toString())));
            return;
        } else {
            String v2_2 = new StringBuilder();
            v2_2.append("package:");
            v2_2.append(this.a.getPackageName());
            this.a.startActivity(new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS", android.net.Uri.parse(v2_2.toString())));
            return;
        }
    }
}
