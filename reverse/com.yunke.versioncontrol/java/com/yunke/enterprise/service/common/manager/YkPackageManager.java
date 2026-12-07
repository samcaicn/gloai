package com.yunke.enterprise.service.common.manager;
public class YkPackageManager {
    private static final java.util.Comparator PACKAGE_VERSION_DATA_COMPARATOR = None;
    private static final String TAG = "YkPackageManager";

    static YkPackageManager()
    {
        com.yunke.enterprise.service.common.manager.YkPackageManager.PACKAGE_VERSION_DATA_COMPARATOR = new G0.b(4);
        return;
    }

    public YkPackageManager()
    {
        return;
    }

    public static synthetic int a(com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData p0, com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData p1)
    {
        return com.yunke.enterprise.service.common.manager.YkPackageManager.lambda$static$0(p0, p1);
    }

    public static String getPackage(android.content.Context p0, String p1)
    {
        return com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData.a(com.yunke.enterprise.service.common.manager.YkPackageManager.getPackageVersionData(p0, p1));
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
        java.util.Comparator v7_1 = p7.getPackageManager();
        StringBuilder v0_5 = v7_1.queryIntentActivities(new android.content.Intent(p8), 65536);
        if (!v0_5.isEmpty()) {
            String v1_1 = new java.util.ArrayList();
            StringBuilder v0_0 = v0_5.iterator();
            while (v0_0.hasNext()) {
                String v2_3 = ((android.content.pm.ResolveInfo) v0_0.next()).activityInfo;
                if (v2_3 != null) {
                    String v2_4 = v2_3.packageName;
                    if (!android.text.TextUtils.isEmpty(v2_4)) {
                        long v4_2;
                        long v4_0 = v7_1.getPackageInfo(v2_4, 0);
                        if (android.os.Build$VERSION.SDK_INT < 28) {
                            v4_2 = ((long) v4_0.versionCode);
                        } else {
                            v4_2 = com.bumptech.glide.load.resource.a.c(v4_0);
                        }
                        v1_1.add(new com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData(v2_4, v4_2, 0));
                    }
                } else {
                }
            }
            java.util.Collections.sort(v1_1, com.yunke.enterprise.service.common.manager.YkPackageManager.PACKAGE_VERSION_DATA_COMPARATOR);
            return v1_1;
        } else {
            return java.util.Collections.EMPTY_LIST;
        }
    }

    private static synthetic int lambda$static$0(com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData p4, com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData p5)
    {
        int v0_1 = Long.compare(com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData.b(p5), com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData.b(p4));
        if (v0_1 == 0) {
            return com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData.a(p4).compareTo(com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData.a(p5));
        } else {
            return v0_1;
        }
    }
}
