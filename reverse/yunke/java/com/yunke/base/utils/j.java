package com.yunke.base.utils;
public final class j {
    public static final com.yunke.base.utils.j a;
    public static String b;
    public static String c;
    public static final android.net.Uri d;

    static j()
    {
        com.yunke.base.utils.j.a = new com.yunke.base.utils.j();
        com.yunke.base.utils.j.b = "";
        com.yunke.base.utils.j.c = "";
        android.net.Uri v0_4 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "parse(...)");
        com.yunke.base.utils.j.d = v0_4;
        return;
    }

    private j()
    {
        return;
    }

    public final String a(int p3, android.app.Application p4)
    {
        try {
            String v2_0 = new android.os.Bundle;
            v2_0();
            v2_0.putInt("slot_id", p3);
            String v2_1 = p4.getContentResolver().call(com.yunke.base.utils.j.d, "getIMEI", 0, v2_0);
        } catch (String v2_2) {
            Object[] v4_2 = new StringBuilder();
            v4_2.append("getIMEI caught > ");
            v4_2.append(v2_2);
            Object[] v4_4 = new Object[0];
            timber.log.Timber.a.d(v4_2.toString(), v4_4);
            return "";
        }
        if (v2_1 == null) {
            return "";
        } else {
            return String.valueOf(v2_1.getString("imei"));
        }
    }

    public final String b()
    {
        if (com.yunke.base.utils.j.b.length() == 0) {
            com.yunke.base.YKAppContext$Companion v0_2 = com.yunke.base.YKAppContext.Companion;
            String v1_1 = v0_2.getContext().getStorageManager().g().b("base_imei_1");
            if ((v1_1 == null) || (v1_1.length() == 0)) {
                v1_1 = this.a(0, v0_2.getContext());
            }
            if (v1_1.length() > 0) {
                com.yunke.base.utils.j.b = v1_1;
                v0_2.getContext().getStorageManager().g().putString("base_imei_1", v1_1);
            }
        }
        return com.yunke.base.utils.j.b;
    }

    public final String c()
    {
        if (com.yunke.base.utils.j.c.length() == 0) {
            com.yunke.base.YKAppContext$Companion v0_2 = com.yunke.base.YKAppContext.Companion;
            String v1_1 = v0_2.getContext().getStorageManager().g().b("base_imei_2");
            if ((v1_1 == null) || (v1_1.length() == 0)) {
                v1_1 = this.a(1, v0_2.getContext());
            }
            if (v1_1.length() > 0) {
                com.yunke.base.utils.j.c = v1_1;
                v0_2.getContext().getStorageManager().g().putString("base_imei_2", v1_1);
            }
        }
        return com.yunke.base.utils.j.c;
    }

    public final String d()
    {
        long v3;
        Long v0_1 = kotlin.text.s.n(this.b());
        if (v0_1 == null) {
            v3 = 0;
        } else {
            v3 = v0_1.longValue();
        }
        long v5;
        String v7_2 = kotlin.text.s.n(this.c());
        if (v7_2 == null) {
            v5 = 0;
        } else {
            v5 = v7_2.longValue();
        }
        if ((v3 <= v5) || (v5 == 0)) {
            return com.yunke.base.utils.j.b;
        } else {
            return com.yunke.base.utils.j.c;
        }
    }
}
