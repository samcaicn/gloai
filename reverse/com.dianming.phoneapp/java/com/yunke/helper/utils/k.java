package com.yunke.helper.utils;
public class k {
    private static final String a = "com.yunke.enterprisep";
    private static final String b = "com.wxz.service";
    public static final String c = "com.yunke.enterprisep.miui";
    public static final String d = "com.yunke.enterprisep.service";
    private static final String e = "com.yunke.enterprisep.service";
    private static final String f = "com.yunke.enterprisep.companymode";
    public static final String g = "com.google.android.projection.gearhead";

    public k()
    {
        return;
    }

    private boolean a()
    {
        int v0_2 = com.yunke.helper.a0.n().p().a().getPackageManager().getInstalledPackages(128).iterator();
        while (v0_2.hasNext()) {
            if ("com.wxz.service".equals(((android.content.pm.PackageInfo) v0_2.next()).packageName)) {
                return 1;
            }
        }
        return 0;
    }

    public static boolean b(android.content.Context p1, String p2)
    {
        try {
            if (p1.getPackageManager().getPackageInfo(p2, 0) == null) {
                return 0;
            } else {
                com.yunke.common.utils.b0.q("key_work_phone_install", 1);
                return 1;
            }
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    public static boolean c()
    {
        android.content.pm.PackageManager v0_0 = com.yunke.helper.UiApp.mContext;
        if (v0_0 != null) {
            android.content.pm.PackageManager v0_1 = v0_0.getPackageManager();
            int v3_0 = 0;
            while (v3_0 < 5) {
                try {
                    if (v0_1.getPackageInfo(new String[] {"com.yunke.enterprisep", "com.yunke.enterprisep.miui", "com.yunke.enterprisep.service", "com.yunke.enterprisep.service", "com.yunke.enterprisep.companymode"})[v3_0], 0) != null) {
                        com.yunke.common.utils.b0.q("key_work_phone_install", 1);
                        return 1;
                    }
                    v3_0++;
                } catch (String v4_3) {
                    StringBuilder v6_1 = new StringBuilder();
                    v6_1.append("----获取异常---");
                    v6_1.append(v4_3.getMessage());
                    com.yunke.util.LogUtils.a.c(v6_1.toString());
                }
            }
        }
        return 0;
    }

    public static boolean d(android.content.Context p5)
    {
        try {
            android.content.pm.PackageManager vtmp2 = p5.getPackageManager();
            int v2_0 = 0;
        } catch (Exception) {
            return 0;
        }
        while (v2_0 < 5) {
            try {
                if (vtmp2.getPackageInfo(new String[] {"com.yunke.enterprisep", "com.yunke.enterprisep.miui", "com.yunke.enterprisep.service", "com.yunke.enterprisep.service", "com.yunke.enterprisep.companymode"})[v2_0], 0) == null) {
                    v2_0++;
                } else {
                    com.yunke.common.utils.b0.q("key_work_phone_install", 1);
                    return 1;
                }
            } catch (android.content.pm.PackageManager$NameNotFoundException) {
            }
        }
        return 0;
    }

    public static boolean e(android.content.Context p2)
    {
        try {
            if (p2.getPackageManager().getPackageInfo("com.yunke.enterprisep", 0) == null) {
                return 0;
            } else {
                return 1;
            }
        } catch (Exception) {
            return 0;
        }
    }

    public static boolean f()
    {
        int v2_1 = com.yunke.common.utils.b0.e("key_work_phone_install", 0);
        if (v2_1 <= 0) {
            int v2_0;
            if (!com.yunke.helper.utils.k.c()) {
                v2_0 = 2;
            } else {
                v2_0 = 1;
            }
            com.yunke.common.utils.b0.q("key_work_phone_install", v2_0);
            if (v2_0 != 1) {
                return 0;
            } else {
                return 1;
            }
        } else {
            if (v2_1 != 1) {
                return 0;
            } else {
                return 1;
            }
        }
    }
}
