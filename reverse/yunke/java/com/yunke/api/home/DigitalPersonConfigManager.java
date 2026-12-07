package com.yunke.api.home;
public final class DigitalPersonConfigManager {
    public static final com.yunke.api.home.DigitalPersonConfigManager a;
    public static volatile com.yunke.api.home.model.HBXDevInfo b;
    public static final kotlin.c c;
    public static Boolean d;

    static DigitalPersonConfigManager()
    {
        com.yunke.api.home.DigitalPersonConfigManager.a = new com.yunke.api.home.DigitalPersonConfigManager();
        com.yunke.api.home.DigitalPersonConfigManager.c = kotlin.d.a(com.yunke.api.home.DigitalPersonConfigManager$api$2.INSTANCE);
        return;
    }

    private DigitalPersonConfigManager()
    {
        return;
    }

    public static final synthetic com.yunke.base.data.a a(com.yunke.api.home.DigitalPersonConfigManager p0)
    {
        return p0.d();
    }

    public static final synthetic void b(com.yunke.api.home.DigitalPersonConfigManager p0, com.yunke.api.home.model.HBXDevInfo p1)
    {
        p0.i(p1);
        return;
    }

    public final void c()
    {
        this.i(0);
        return;
    }

    public final com.yunke.base.data.a d()
    {
        return ((com.yunke.base.data.a) com.yunke.api.home.DigitalPersonConfigManager.c.getValue());
    }

    public final declared_synchronized com.yunke.api.home.model.HBXDevInfo e()
    {
        if (com.yunke.api.home.DigitalPersonConfigManager.b != null) {
            com.yunke.api.home.model.HBXDevInfo v0_4 = com.yunke.api.home.DigitalPersonConfigManager.b;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
            if (v0_4.isValid()) {
                com.yunke.api.home.model.HBXDevInfo v0_16 = System.currentTimeMillis();
                int v2_3 = com.yunke.api.home.DigitalPersonConfigManager.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
                if ((v0_16 - v2_3.getLoadTime()) < 14400000) {
                    return com.yunke.api.home.DigitalPersonConfigManager.b;
                }
            }
        }
        com.yunke.api.home.DigitalPersonConfigManager.b = this.f();
        if (com.yunke.api.home.DigitalPersonConfigManager.b != null) {
            com.yunke.api.home.model.HBXDevInfo v0_6 = com.yunke.api.home.DigitalPersonConfigManager.b;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
            if (v0_6.isValid()) {
                return com.yunke.api.home.DigitalPersonConfigManager.b;
            }
        }
        return ((com.yunke.api.home.model.HBXDevInfo) kotlinx.coroutines.g.d(0, new com.yunke.api.home.DigitalPersonConfigManager$getDevInfo$1(0), 1, 0));
    }

    public final com.yunke.api.home.model.HBXDevInfo f()
    {
        return ((com.yunke.api.home.model.HBXDevInfo) com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().d("home_hbx_dev_info", com.yunke.api.home.model.HBXDevInfo));
    }

    public final android.content.SharedPreferences g()
    {
        android.content.SharedPreferences v2_2 = com.yunke.base.YKAppContext.Companion.getContext().getSharedPreferences("digital_person_config", 4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getSharedPreferences(...)");
        return v2_2;
    }

    public final boolean h()
    {
        if (com.yunke.api.home.DigitalPersonConfigManager.d == null) {
            com.yunke.api.home.DigitalPersonConfigManager.d = Boolean.valueOf(this.g().getBoolean("digital_enable", 0));
        }
        boolean v2_1 = com.yunke.api.home.DigitalPersonConfigManager.d;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
        return v2_1.booleanValue();
    }

    public final void i(com.yunke.api.home.model.HBXDevInfo p4)
    {
        com.yunke.api.home.DigitalPersonConfigManager.b = p4;
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().a("home_hbx_dev_info", p4, 14400000);
        return;
    }

    public final void j(boolean p2)
    {
        com.yunke.api.home.DigitalPersonConfigManager.d = Boolean.valueOf(p2);
        android.content.SharedPreferences$Editor v1_2 = this.g().edit();
        v1_2.putBoolean("digital_enable", p2);
        v1_2.commit();
        return;
    }
}
