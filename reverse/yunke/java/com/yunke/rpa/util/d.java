package com.yunke.rpa.util;
public class d {

    static d()
    {
        return;
    }

    public d()
    {
        return;
    }

    public static String a(android.content.Context p2, String p3)
    {
        try {
            String v2_2 = p2.getPackageManager().getPackageInfo(p3, 0);
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return "";
        }
        if (v2_2 != null) {
            return v2_2.versionName;
        } else {
            return "";
        }
    }

    public static String b(android.content.Context p3, String p4)
    {
        String v3_1 = p3.getPackageManager();
        java.util.Iterator v0_2 = v3_1.getInstalledApplications(128).iterator();
        while (v0_2.hasNext()) {
            android.content.pm.ApplicationInfo v1_1 = ((android.content.pm.ApplicationInfo) v0_2.next());
            if (v3_1.getApplicationLabel(v1_1).toString().equals(p4)) {
                return v1_1.packageName;
            }
        }
        return 0;
    }

    public static boolean c(android.accessibilityservice.AccessibilityService p4)
    {
        if (p4 != 0) {
            java.util.Iterator v1_4 = ((android.view.accessibility.AccessibilityManager) p4.getSystemService("accessibility"));
            int v4_2 = p4.getServiceInfo();
            if (v4_2 != 0) {
                java.util.Iterator v1_1 = v1_4.getEnabledAccessibilityServiceList(16).iterator();
                while (v1_1.hasNext()) {
                    if (((android.accessibilityservice.AccessibilityServiceInfo) v1_1.next()).getId().equals(v4_2.getId())) {
                        return 1;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean d(android.content.Context p2, String p3)
    {
        Object[] v3_5 = p2.getPackageManager().getLaunchIntentForPackage(p3);
        if (v3_5 != null) {
            v3_5.setFlags(268435456);
            p2.startActivity(v3_5);
            return 1;
        } else {
            Object[] v3_1 = new Object[0];
            timber.log.Timber.h("AppUtils launchPackage intent=null", v3_1);
            return 0;
        }
    }

    public static boolean e(android.content.Context p3, String p4)
    {
        try {
            android.content.Intent v0_1 = new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            v0_1.addCategory("android.intent.category.DEFAULT");
            v0_1.addFlags(268435456);
            v0_1.addFlags(67108864);
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("package:");
            v1_1.append(p4);
            v0_1.setData(android.net.Uri.parse(v1_1.toString()));
            p3.startActivity(v0_1);
            return 1;
        } catch (android.content.ActivityNotFoundException) {
            return 0;
        }
    }
}
