package com.yunke.enterprise.service.common.manager;
public class YkPackageManager {
    private static final java.util.Comparator PACKAGE_VERSION_DATA_COMPARATOR = None;
    private static final String TAG = "YkPackageManager";

    static YkPackageManager()
    {
        com.yunke.enterprise.service.common.manager.YkPackageManager.PACKAGE_VERSION_DATA_COMPARATOR = new com.yunke.enterprise.service.common.manager.YkPackageManager$$ExternalSyntheticLambda0();
        return;
    }

    public YkPackageManager()
    {
        return;
    }

    public static String getPackage(android.content.Context p0, String p1)
    {
        return com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData.-$$Nest$fgetpkg(com.yunke.enterprise.service.common.manager.YkPackageManager.getPackageVersionData(p0, p1));
    }

    public static com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData getPackageVersionData(android.content.Context p3, String p4)
    {
        com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData v3_1 = com.yunke.enterprise.service.common.manager.YkPackageManager.getPackageVersionDataList(p3, p4);
        if (!v3_1.isEmpty()) {
            return ((com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData) v3_1.get(0));
        } else {
            return new com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData("", 0, 0);
        }
    }

    public static java.util.List getPackageVersionDataList(android.content.Context p7, String p8)
    {
        try {
            java.util.Comparator v7_1 = p7.getPackageManager();
            java.util.Iterator v0_6 = v7_1.queryIntentActivities(new android.content.Intent(p8), 65536);
        } catch (java.util.Comparator v7_4) {
            com.yunke.enterprise.service.common.YLog.e("YkPackageManager", new StringBuilder("getPackagesSortedByVersion e: ").append(v7_4).append(" action: ").append(p8).toString());
            return java.util.Collections.emptyList();
        }
        if (!v0_6.isEmpty()) {
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            java.util.Iterator v0_0 = v0_6.iterator();
            while (v0_0.hasNext()) {
                String v2_2 = ((android.content.pm.ResolveInfo) v0_0.next());
                if (v2_2.activityInfo != null) {
                    String v2_4 = v2_2.activityInfo.packageName;
                    if (!android.text.TextUtils.isEmpty(v2_4)) {
                        long v3_5;
                        long v3_3 = v7_1.getPackageInfo(v2_4, 0);
                        if (android.os.Build$VERSION.SDK_INT < 28) {
                            v3_5 = ((long) v3_3.versionCode);
                        } else {
                            v3_5 = v3_3.getLongVersionCode();
                        }
                        v1_1.add(new com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData(v2_4, v3_5, 0));
                    }
                } else {
                }
            }
            java.util.Collections.sort(v1_1, com.yunke.enterprise.service.common.manager.YkPackageManager.PACKAGE_VERSION_DATA_COMPARATOR);
            return v1_1;
        } else {
            return java.util.Collections.emptyList();
        }
    }

    static synthetic int lambda$static$0(com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData p4, com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData p5)
    {
        int v0_1 = Long.compare(com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData.-$$Nest$fgetversionCode(p5), com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData.-$$Nest$fgetversionCode(p4));
        if (v0_1 == 0) {
            return com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData.-$$Nest$fgetpkg(p4).compareTo(com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData.-$$Nest$fgetpkg(p5));
        } else {
            return v0_1;
        }
    }
}
