package com.yunke.common.utils;
public class g {

    public g()
    {
        return;
    }

    public static void a()
    {
        android.content.ClipboardManager v0_3 = ((android.content.ClipboardManager) com.yunke.common.i.c().a().getSystemService("clipboard"));
        try {
            if (v0_3 != null) {
                v0_3.setPrimaryClip(v0_3.getPrimaryClip());
                v0_3.setText(0);
            }
        } catch (Exception) {
        }
        return;
    }

    public static boolean b(String p1)
    {
        p1.matches("^[\一-\龥A-Za-z0-9_%&\'.,;=?@*$#!^$\\x22]+$");
        return p1.matches("^[\一-\龥A-Za-z0-9_%&\'.,;=?@*$#!^$\\x22]+$");
    }

    public static boolean c(String p1)
    {
        p1.matches("^[a-zA-Z0-9_%&\',;=?]$");
        return p1.matches("^[a-zA-Z0-9_%&\'.,;=?@*$#!^]{1,}$");
    }

    public static String d(android.content.ClipboardManager p2)
    {
        String v2_1 = p2.getPrimaryClip();
        if (v2_1 != null) {
            String v2_4 = v2_1.getItemAt(0);
            if ((v2_4 != null) && (!android.text.TextUtils.isEmpty(v2_4.getText()))) {
                return v2_4.getText().toString();
            }
        }
        return 0;
    }

    public static Boolean e(String p1)
    {
        if ((!p1.equals("用户未注册")) && ((!p1.equals("用户不存在")) && (!p1.equals("账号未注册")))) {
            return Boolean.FALSE;
        } else {
            return Boolean.TRUE;
        }
    }

    public static int f()
    {
        try {
            int v0_1 = com.yunke.common.i.c().a().getPackageManager().getPackageInfo(com.yunke.common.i.c().a().getPackageName(), 0);
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            v0_1 = 0;
        }
        return v0_1.versionCode;
    }

    public static String g()
    {
        try {
            String v0_1 = com.yunke.common.i.c().a().getPackageManager().getPackageInfo(com.yunke.common.i.c().a().getPackageName(), 0);
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            v0_1 = 0;
        }
        return v0_1.versionName;
    }

    public static String h()
    {
        return android.os.Build.MANUFACTURER;
    }

    public static boolean i(String p1)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            return p1.matches("^((13[0-9])|(14[0-9])|(15[0-9])|(18[0-9])|(16[0-9])|(19[0-9])|(17[0-9]))\\d{8}$");
        } else {
            return 0;
        }
    }

    public static boolean j(String p1)
    {
        return p1.matches("[0-9\\+\\-\\ ]*");
    }

    public static boolean k(String p1)
    {
        return p1.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!\"#$%&\'()*+,-./:;<=>?@\\[\\]^_`{|}~\\-·~！￥…（）—【】、；：‘’“”，。《》？]).{8,}$");
    }
}
