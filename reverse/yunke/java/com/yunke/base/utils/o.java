package com.yunke.base.utils;
public final class o {
    public static final com.yunke.base.utils.o a;

    static o()
    {
        com.yunke.base.utils.o.a = new com.yunke.base.utils.o();
        return;
    }

    private o()
    {
        return;
    }

    public final boolean a()
    {
        return com.yunke.base.utils.DeviceBrandUtil.a.h();
    }

    public final boolean b()
    {
        int v3_0 = com.yunke.base.utils.DeviceBrandUtil.a;
        if ((!kotlin.text.t.u("oppo", v3_0.a(), 1)) && (!kotlin.text.t.u("oppo", v3_0.b(), 1))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean c()
    {
        int v2_3 = com.yunke.base.utils.DeviceBrandUtil.a.c();
        switch (v2_3.hashCode()) {
            case -1932313594:
                if (v2_3.equals("PLF110")) {
                    return 1;
                } else {
                }
            case -1932283772:
                if (v2_3.equals("PLG120")) {
                    return 1;
                } else {
                }
            case -1931539028:
                if (v2_3.equals("PMA110")) {
                    return 1;
                } else {
                }
            case -1931538997:
                if (v2_3.equals("PMA120")) {
                    return 1;
                } else {
                }
            case -1931419864:
                if (v2_3.equals("PME110")) {
                    return 1;
                } else {
                }
            case 2048147105:
                if (v2_3.equals("RMX3843")) {
                    return 1;
                } else {
                }
            default:
        }
        return 0;
    }

    public final boolean d()
    {
        int v2_0 = com.yunke.base.utils.DeviceBrandUtil.a;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_0.c(), "RMX5010")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_0.c(), "RMX5200"))) {
            return 0;
        } else {
            return 1;
        }
    }
}
