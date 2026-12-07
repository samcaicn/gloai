package com.yunke.util;
public class a {
    private static com.yunke.util.a a;

    public a()
    {
        return;
    }

    public static com.yunke.util.a a()
    {
        if (com.yunke.util.a.a == null) {
            if (com.yunke.util.a.a == null) {
                com.yunke.util.a.a = new com.yunke.util.a();
            }
        }
        return com.yunke.util.a.a;
    }

    private String b(String p2)
    {
        return com.yunke.util.i.c().a(p2);
    }

    public final boolean c()
    {
        int v0_0 = android.os.Build.MANUFACTURER;
        if ((android.text.TextUtils.isEmpty(v0_0)) || (!v0_0.contains("HUAWEI"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean d()
    {
        if (android.text.TextUtils.isEmpty(this.b("ro.miui.ui.version.name"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean e()
    {
        if (!"oppo".equalsIgnoreCase(android.os.Build.MANUFACTURER)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean f()
    {
        if (!"samsung".equalsIgnoreCase(android.os.Build.MANUFACTURER)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean g()
    {
        if (android.text.TextUtils.isEmpty(this.b("ro.vivo.os.name"))) {
            return 0;
        } else {
            return 1;
        }
    }
}
