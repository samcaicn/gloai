package com.yunke.enterprise.service.common;
public class AppUtils {
    private static final String TAG = "AppUtils";

    public AppUtils()
    {
        return;
    }

    public static long getAppVersionCode(android.content.Context p6, String p7)
    {
        try {
            int v3 = 0;
            long v6_5 = p6.getPackageManager().getPackageInfo(p7, 0);
            StringBuilder vtmp4 = new StringBuilder("isAppInstalled packageName:").append(p7).append(" isInstall: ");
        } catch (Throwable) {
            return -1;
        }
        if (v6_5 != 0) {
            v3 = 1;
        }
        com.elvishew.xlog.XLog$Log.d("AppUtils", vtmp4.append(v3).toString());
        if (v6_5 != 0) {
            if (android.os.Build$VERSION.SDK_INT < 28) {
                return ((long) v6_5.versionCode);
            } else {
                return v6_5.getLongVersionCode();
            }
        } else {
            return -1;
        }
    }

    public static android.view.inputmethod.InputMethodInfo getImeComponentByComponent(android.content.Context p3, android.content.ComponentName p4)
    {
        if (p4 != null) {
            try {
                java.util.Iterator v3_7 = ((android.view.inputmethod.InputMethodManager) p3.getSystemService("input_method")).getInputMethodList();
            } catch (java.util.Iterator v3_2) {
                com.elvishew.xlog.XLog$Log.e("AppUtils", new StringBuilder("getImeComponentByComponent err: ").append(v3_2).toString());
                return 0;
            }
            if (!v3_7.isEmpty()) {
                java.util.Iterator v3_1 = v3_7.iterator();
                while (v3_1.hasNext()) {
                    android.view.inputmethod.InputMethodInfo v1_2 = ((android.view.inputmethod.InputMethodInfo) v3_1.next());
                    if (p4.equals(v1_2.getComponent())) {
                        return v1_2;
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

    public static android.view.inputmethod.InputMethodInfo getImeComponentByPackage(android.content.Context p3, String p4)
    {
        try {
            java.util.Iterator v3_7 = ((android.view.inputmethod.InputMethodManager) p3.getSystemService("input_method")).getInputMethodList();
        } catch (java.util.Iterator v3_2) {
            com.elvishew.xlog.XLog$Log.e("AppUtils", new StringBuilder("getImeComponentByPackage err: ").append(v3_2).toString());
            return 0;
        }
        if (!v3_7.isEmpty()) {
            java.util.Iterator v3_1 = v3_7.iterator();
            while (v3_1.hasNext()) {
                android.view.inputmethod.InputMethodInfo v1_3 = ((android.view.inputmethod.InputMethodInfo) v3_1.next());
                if (p4.equals(v1_3.getPackageName())) {
                    return v1_3;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static java.util.List getImeComponentsExceptPackage(android.content.Context p3, String p4)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        try {
            java.util.Iterator v3_7 = ((android.view.inputmethod.InputMethodManager) p3.getSystemService("input_method")).getInputMethodList();
        } catch (java.util.Iterator v3_2) {
            com.elvishew.xlog.XLog$Log.e("AppUtils", new StringBuilder("getImeComponentsExceptPackage err: ").append(v3_2).toString());
            return v0_1;
        }
        if (!v3_7.isEmpty()) {
            java.util.Iterator v3_1 = v3_7.iterator();
            while (v3_1.hasNext()) {
                android.view.inputmethod.InputMethodInfo v1_2 = ((android.view.inputmethod.InputMethodInfo) v3_1.next());
                if ((p4 == null) || (!p4.equals(v1_2.getPackageName()))) {
                    v0_1.add(v1_2);
                } else {
                }
            }
            return v0_1;
        } else {
            return v0_1;
        }
    }

    public static java.util.List getLauncherActivitiesFromPackage(android.content.Context p9, String p10)
    {
        android.content.pm.PackageManager$NameNotFoundException v9_1 = p9.getPackageManager();
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        try {
            android.content.pm.ActivityInfo[] v1_1 = v9_1.getPackageInfo(p10, 1);
        } catch (android.content.pm.PackageManager$NameNotFoundException v9_2) {
            v9_2.printStackTrace();
            return v0_1;
        }
        if (v1_1.activities == null) {
            return v0_1;
        } else {
            android.content.pm.ActivityInfo[] v1_2 = v1_1.activities;
            int v2_0 = v1_2.length;
            int v4 = 0;
            while (v4 < v2_0) {
                String v5_0 = v1_2[v4];
                android.content.ComponentName v6_1 = new android.content.Intent("android.intent.action.MAIN");
                v6_1.addCategory("android.intent.category.LAUNCHER");
                v6_1.setComponent(new android.content.ComponentName(p10, v5_0.name));
                if (v9_1.resolveActivity(v6_1, 0) != null) {
                    v0_1.add(new android.content.ComponentName(p10, v5_0.name));
                }
                v4++;
            }
            return v0_1;
        }
    }

    public static java.util.List getLauncherComponents(android.content.Context p3, String p4)
    {
        java.util.Iterator v3_1 = p3.getPackageManager();
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        android.content.ComponentName v1_3 = new android.content.Intent("android.intent.action.MAIN");
        v1_3.addCategory("android.intent.category.LAUNCHER");
        v1_3.setPackage(p4);
        java.util.Iterator v3_3 = v3_1.queryIntentActivities(v1_3, 0).iterator();
        while (v3_3.hasNext()) {
            String v4_4 = ((android.content.pm.ResolveInfo) v3_3.next());
            v0_1.add(new android.content.ComponentName(v4_4.activityInfo.packageName, v4_4.activityInfo.name));
        }
        return v0_1;
    }

    public static java.util.List getLauncherInfos(android.content.Context p6, String p7)
    {
        android.content.pm.PackageManager v6_1 = p6.getPackageManager();
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        boolean v1_5 = new android.content.Intent("android.intent.action.MAIN");
        v1_5.addCategory("android.intent.category.LAUNCHER");
        v1_5.setPackage(p7);
        java.util.Iterator v7_3 = v6_1.queryIntentActivities(v1_5, 0).iterator();
        while (v7_3.hasNext()) {
            boolean v1_2 = ((android.content.pm.ResolveInfo) v7_3.next());
            com.yunke.enterprise.service.common.LauncherInfo v2_1 = new com.yunke.enterprise.service.common.LauncherInfo();
            v2_1.componentName = new android.content.ComponentName(v1_2.activityInfo.packageName, v1_2.activityInfo.name);
            v2_1.label = v1_2.loadLabel(v6_1).toString();
            v2_1.icon = v1_2.loadIcon(v6_1);
            v2_1.priority = v1_2.priority;
            v2_1.isDefault = v1_2.isDefault;
            v0_1.add(v2_1);
        }
        return v0_1;
    }

    public static android.content.ComponentName getMainLauncherActivity(android.content.Context p0, String p1)
    {
        int v0_1 = com.yunke.enterprise.service.common.AppUtils.getLauncherComponents(p0, p1);
        if (v0_1.isEmpty()) {
            return 0;
        } else {
            return ((android.content.ComponentName) v0_1.get(0));
        }
    }

    public static boolean hasLauncherActivity(android.content.Context p0, String p1)
    {
        return (com.yunke.enterprise.service.common.AppUtils.getLauncherComponents(p0, p1).isEmpty() ^ 1);
    }

    public static boolean isAppInstalled(android.content.Context p4, String p5)
    {
        int v1 = 0;
        try {
            int v3_0;
            android.content.pm.PackageInfo v4_2 = p4.getPackageManager().getPackageInfo(p5, 0);
            StringBuilder vtmp4 = new StringBuilder("isAppInstalled packageName:").append(p5).append(" isInstall: ");
        } catch (Throwable) {
            return v1;
        }
        if (v4_2 == null) {
            v3_0 = 0;
        } else {
            v3_0 = 1;
        }
        com.elvishew.xlog.XLog$Log.d("AppUtils", vtmp4.append(v3_0).toString());
        if (v4_2 == null) {
            return v1;
        } else {
            v1 = 1;
            return v1;
        }
    }

    public static boolean launchApp(android.content.Context p2, String p3)
    {
        int v3_1 = com.yunke.enterprise.service.common.AppUtils.getMainLauncherActivity(p2, p3);
        if (v3_1 != 0) {
            try {
                android.content.Intent v1_1 = new android.content.Intent();
                v1_1.setComponent(v3_1);
                v1_1.setFlags(268435456);
                p2.startActivity(v1_1);
                return 1;
            } catch (Exception) {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean launchAppHome(android.content.Context p2, String p3)
    {
        int v3_1 = com.yunke.enterprise.service.common.AppUtils.getMainLauncherActivity(p2, p3);
        if (v3_1 != 0) {
            try {
                android.content.Intent v1_1 = new android.content.Intent();
                v1_1.setComponent(v3_1);
                v1_1.setFlags(268468224);
                p2.startActivity(v1_1);
                return 1;
            } catch (Exception) {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean launchByComponent(android.content.Context p1, android.content.ComponentName p2)
    {
        try {
            android.content.Intent v0_1 = new android.content.Intent();
            v0_1.setComponent(p2);
            v0_1.setFlags(268435456);
            p1.startActivity(v0_1);
            return 1;
        } catch (int v1_3) {
            v1_3.printStackTrace();
            return 0;
        }
    }
}
