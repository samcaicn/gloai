package com.yunke.base.data;
public final class b {
    public static final com.yunke.base.data.b a;
    public static final android.net.Uri b;

    static b()
    {
        com.yunke.base.data.b.a = new com.yunke.base.data.b();
        com.yunke.base.data.b.b = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/phoneConfig/query");
        return;
    }

    private b()
    {
        return;
    }

    public final Object a(kotlin.coroutines.c p7)
    {
        try {
            String v1_0 = com.yunke.base.YKAppContext.Companion.getContext().getContentResolver().query(com.yunke.base.data.b.b, new String[] {"config"}), "configType=?", new String[] {"phoneConfig"}), 0);
        } catch (Throwable v0_5) {
            timber.log.Timber.a.s(v0_5);
            return 0;
        }
        if (v1_0 != null) {
            try {
                if (v1_0.moveToFirst()) {
                    String v6_2 = v1_0.getString(v1_0.getColumnIndexOrThrow("config"));
                    kotlin.io.b.a(v1_0, 0);
                    return v6_2;
                } else {
                    Throwable v0_2 = new Object[0];
                    timber.log.Timber.a.r("getPhoneConfig .moveToFirst() = false", v0_2);
                    kotlin.io.b.a(v1_0, 0);
                    return 0;
                }
            } catch (Throwable v0_3) {
                String v6_4 = v0_3;
                try {
                    throw v6_4;
                } catch (Throwable v0_4) {
                    kotlin.io.b.a(v1_0, v6_4);
                    throw v0_4;
                }
            }
        } else {
            Throwable v0_7 = new Object[0];
            timber.log.Timber.a.r("getPhoneConfig = null", v0_7);
            return 0;
        }
    }
}
