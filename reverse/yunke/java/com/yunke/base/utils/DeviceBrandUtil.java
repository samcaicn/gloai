package com.yunke.base.utils;
public final class DeviceBrandUtil {
    public static final com.yunke.base.utils.DeviceBrandUtil a;
    public static final kotlin.c b;
    public static final kotlin.c c;
    public static final kotlin.c d;
    public static final kotlin.c e;
    public static final kotlin.c f;

    static DeviceBrandUtil()
    {
        com.yunke.base.utils.DeviceBrandUtil.a = new com.yunke.base.utils.DeviceBrandUtil();
        com.yunke.base.utils.DeviceBrandUtil.b = kotlin.d.a(com.yunke.base.utils.DeviceBrandUtil$isXiaomi$2.INSTANCE);
        com.yunke.base.utils.DeviceBrandUtil.c = kotlin.d.a(com.yunke.base.utils.DeviceBrandUtil$isHonor$2.INSTANCE);
        com.yunke.base.utils.DeviceBrandUtil.d = kotlin.d.a(com.yunke.base.utils.DeviceBrandUtil$isHuawei$2.INSTANCE);
        com.yunke.base.utils.DeviceBrandUtil.e = kotlin.d.a(com.yunke.base.utils.DeviceBrandUtil$isOPPO$2.INSTANCE);
        com.yunke.base.utils.DeviceBrandUtil.f = kotlin.d.a(com.yunke.base.utils.DeviceBrandUtil$isMoto$2.INSTANCE);
        return;
    }

    private DeviceBrandUtil()
    {
        return;
    }

    public final String a()
    {
        return com.android.lib.base.utils.DeviceBuild.a();
    }

    public final String b()
    {
        return com.android.lib.base.utils.DeviceBuild.b();
    }

    public final String c()
    {
        return com.android.lib.base.utils.DeviceBuild.c();
    }

    public final boolean d()
    {
        return kotlin.text.t.u("honor", this.b(), 1);
    }

    public final boolean e()
    {
        if ((!kotlin.text.t.u("huawei", this.a(), 1)) && ((!kotlin.text.t.u("huawei", this.b(), 1)) && ((!kotlin.text.t.u("huawei", this.b(), 1)) || (!kotlin.text.t.u("honor", this.a(), 1))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean f()
    {
        if ((!kotlin.text.t.u("oppo", this.a(), 1)) && ((!kotlin.text.t.u("realme", this.a(), 1)) && ((!kotlin.text.t.u("oneplus", this.a(), 1)) && ((!kotlin.text.t.u("oppo", this.b(), 1)) && ((!kotlin.text.t.u("realme", this.b(), 1)) && (!kotlin.text.t.u("oneplus", this.b(), 1))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean g()
    {
        if ((!kotlin.text.t.u("xiaomi", this.a(), 1)) && (!kotlin.text.t.u("xiaomi", this.b(), 1))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean h()
    {
        return ((Boolean) com.yunke.base.utils.DeviceBrandUtil.f.getValue()).booleanValue();
    }

    public final boolean i()
    {
        if ((!kotlin.text.t.u("motorola", this.b(), 1)) && (!kotlin.text.t.u("lenovo", this.b(), 1))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean j()
    {
        if ((!kotlin.text.t.u("oppo", this.a(), 1)) && ((!kotlin.text.t.u("oneplus", this.a(), 1)) && ((!kotlin.text.t.u("oppo", this.b(), 1)) && (!kotlin.text.t.u("oneplus", this.b(), 1))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean k()
    {
        return this.h();
    }
}
