package com.yunke.base.network.protocol;
public final class a {
    public static final com.yunke.base.network.protocol.a a;
    public static volatile String b;
    public static volatile String c;
    public static volatile long d;

    static a()
    {
        com.yunke.base.network.protocol.a.a = new com.yunke.base.network.protocol.a();
        return;
    }

    private a()
    {
        return;
    }

    public static synthetic void e(com.yunke.base.network.protocol.a p6, String p7, String p8, String p9, long p10, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = 3300000;
        }
        p6.d(p7, p8, p9, p10);
        return;
    }

    public final void a()
    {
        com.yunke.base.network.protocol.a.b = 0;
        com.yunke.base.network.protocol.a.c = 0;
        com.yunke.base.network.protocol.a.d = 0;
        return;
    }

    public final String b(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "owner");
        String v5_1 = com.yunke.base.network.protocol.a.b;
        if (v5_1 != null) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p6, com.yunke.base.network.protocol.a.c)) {
                if (System.currentTimeMillis() < com.yunke.base.network.protocol.a.d) {
                    return v5_1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final Long c(String p5)
    {
        int v0_1 = 0;
        while (v0_1 < 4) {
            try {
                java.text.SimpleDateFormat v2_1 = new java.text.SimpleDateFormat(new String[] {"yyyy-MM-dd\'T\'HH:mm:ssXXX", "yyyy-MM-dd\'T\'HH:mm:ss.SSSXXX", "yyyy-MM-dd\'T\'HH:mm:ss\'Z\'", "yyyy-MM-dd\'T\'HH:mm:ss.SSS\'Z\'"})[v0_1], java.util.Locale.US);
                v2_1.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
                long v1_4 = v2_1.parse(p5);
            } catch (IllegalArgumentException) {
                v0_1++;
            }
            if (v1_4 == 0) {
            } else {
                return Long.valueOf(v1_4.getTime());
            }
        }
        return 0;
    }

    public final void d(String p2, String p3, String p4, long p5)
    {
        long v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "expiresAt");
        com.yunke.base.network.protocol.a.c = p2;
        com.yunke.base.network.protocol.a.b = p3;
        long v1_3 = this.c(p4);
        if (v1_3 == 0) {
            v1_2 = (System.currentTimeMillis() + p5);
        } else {
            v1_2 = v1_3.longValue();
        }
        com.yunke.base.network.protocol.a.d = v1_2;
        return;
    }
}
