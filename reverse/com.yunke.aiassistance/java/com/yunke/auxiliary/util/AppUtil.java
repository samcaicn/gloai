package com.yunke.auxiliary.util;
public final class AppUtil {
    public static final com.yunke.auxiliary.util.AppUtil INSTANCE;
    private static com.yunke.auxiliary.bean.PhoneBrandEnum cachedPhoneType;

    static AppUtil()
    {
        com.yunke.auxiliary.util.AppUtil.INSTANCE = new com.yunke.auxiliary.util.AppUtil();
        return;
    }

    private AppUtil()
    {
        return;
    }

    public static final String getDeviceBrand()
    {
        return android.os.Build.BRAND;
    }

    public static final com.yunke.auxiliary.bean.PhoneBrandEnum getPhoneType()
    {
        com.yunke.auxiliary.bean.PhoneBrandEnum v0_0 = com.yunke.auxiliary.util.AppUtil.cachedPhoneType;
        if (v0_0 == null) {
            com.yunke.auxiliary.bean.PhoneBrandEnum v0_2;
            com.yunke.auxiliary.bean.PhoneBrandEnum v0_5 = com.yunke.auxiliary.util.AppUtil.getDeviceBrand();
            android.util.Log.w("PhoneBrandEnum", new StringBuilder("手机型号 AppUtil.getDeviceBrand()=").append(v0_5).toString());
            if (v0_5 == null) {
                v0_2 = com.yunke.auxiliary.bean.PhoneBrandEnum.OPPO;
            } else {
                switch (v0_5.hashCode()) {
                    case -934971466:
                        if (v0_5.equals("realme")) {
                            v0_2 = com.yunke.auxiliary.bean.PhoneBrandEnum.REALME;
                        }
                        break;
                    case -759499589:
                        if (v0_5.equals("xiaomi")) {
                        }
                        break;
                    case -151542385:
                        if (v0_5.equals("motorola")) {
                            v0_2 = com.yunke.auxiliary.bean.PhoneBrandEnum.MOTOROLA;
                        }
                        break;
                    case 2432928:
                        if (v0_5.equals("OPPO")) {
                            v0_2 = com.yunke.auxiliary.bean.PhoneBrandEnum.OPPO;
                        }
                        break;
                    case 78837197:
                        if (!v0_5.equals("Redmi")) {
                        } else {
                        }
                        break;
                    case 2141820391:
                        if (v0_5.equals("HUAWEI")) {
                            v0_2 = com.yunke.auxiliary.bean.PhoneBrandEnum.HUAWEI;
                        }
                        break;
                    default:
                }
                v0_2 = com.yunke.auxiliary.bean.PhoneBrandEnum.XIAOMI;
            }
            com.yunke.auxiliary.util.AppUtil.cachedPhoneType = v0_2;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            return v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            return v0_0;
        }
    }

    public final int getVersionCode(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            android.content.pm.PackageManager$NameNotFoundException v3_4 = p3.getPackageManager().getPackageInfo(p3.getPackageName(), 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "getPackageInfo(...)");
            return v3_4.versionCode;
        } catch (android.content.pm.PackageManager$NameNotFoundException v3_2) {
            v3_2.printStackTrace();
            return 0;
        }
    }

    public final String getVersionName(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        try {
            android.content.pm.PackageManager$NameNotFoundException v4_4 = p4.getPackageManager().getPackageInfo(p4.getPackageName(), 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "getPackageInfo(...)");
            android.content.pm.PackageManager$NameNotFoundException v4_1 = v4_4.versionName;
        } catch (android.content.pm.PackageManager$NameNotFoundException v4_2) {
            v4_2.printStackTrace();
            return "";
        }
        if (v4_1 != null) {
            return v4_1;
        } else {
            return "";
        }
    }
}
