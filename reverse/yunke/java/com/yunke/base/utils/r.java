package com.yunke.base.utils;
public final class r {
    public static final com.yunke.base.utils.r a;

    static r()
    {
        com.yunke.base.utils.r.a = new com.yunke.base.utils.r();
        return;
    }

    private r()
    {
        return;
    }

    public final String a(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "defaultValue");
        try {
            Exception v2_6 = Class.forName("android.os.SystemProperties");
            Exception v2_1 = v2_6.getMethod("get", new Class[] {String})).invoke(v2_6, new Object[] {p3}));
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type kotlin.String");
            return ((String) v2_1);
        } catch (Exception v2_4) {
            v2_4.printStackTrace();
            return p4;
        }
    }

    public final void b()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", com.yunke.base.utils.r.a.a("sys.oplus.high.performance", "0"))) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.k("高性能模式未开启", v0_1);
            return;
        } else {
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.k("高性能模式已开启", v0_2);
            return;
        }
    }
}
