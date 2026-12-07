package com.yunke.base.utils;
public final class k {
    public static final com.yunke.base.utils.k a;
    public static final android.net.Uri b;

    static k()
    {
        com.yunke.base.utils.k.a = new com.yunke.base.utils.k();
        android.net.Uri v0_3 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "parse(...)");
        com.yunke.base.utils.k.b = v0_3;
        return;
    }

    private k()
    {
        return;
    }

    public final boolean a(android.app.Application p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "application");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "apkPath");
        if (!com.yunke.base.utils.RootUtils.n()) {
            try {
                String v2_5 = new android.os.Bundle;
                v2_5();
                v2_5.putString("apk_path", p4);
                p3.getContentResolver().call(com.yunke.base.utils.k.b, "installPackage", 0, v2_5);
                return 1;
            } catch (String v2_2) {
                int v4_3 = new StringBuilder();
                v4_3.append("getIMEI caught > ");
                v4_3.append(v2_2);
                Object[] v0_4 = new Object[0];
                timber.log.Timber.a.d(v4_3.toString(), v0_4);
                return 0;
            }
        } else {
            return this.b(p4);
        }
    }

    public final boolean b(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "apkPath");
        com.yunke.base.utils.RootUtils.i("rm /data/local/tmp/app.apk");
        int v1_5 = new StringBuilder;
        v1_5();
        v1_5.append("cp ");
        v1_5.append(p2);
        v1_5.append(" /data/local/tmp/app.apk");
        com.yunke.base.utils.RootUtils.i(v1_5.toString());
        com.yunke.base.utils.RootUtils.i("pm install -r /data/local/tmp/app.apk");
        return 1;
    }
}
