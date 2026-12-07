package com.yunke.helper.utils;
public class i {
    private static com.yunke.helper.utils.i a;

    public i()
    {
        return;
    }

    public static com.yunke.helper.utils.i a()
    {
        if (com.yunke.helper.utils.i.a == null) {
            if (com.yunke.helper.utils.i.a == null) {
                com.yunke.helper.utils.i.a = new com.yunke.helper.utils.i();
            }
        }
        return com.yunke.helper.utils.i.a;
    }

    private String b(String p2)
    {
        return com.yunke.helper.utils.q.c().a(p2);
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
