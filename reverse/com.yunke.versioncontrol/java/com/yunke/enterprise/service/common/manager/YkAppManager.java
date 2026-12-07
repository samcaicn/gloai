package com.yunke.enterprise.service.common.manager;
public class YkAppManager {
    private static final String TAG = "YkAppManager";

    public YkAppManager()
    {
        return;
    }

    public static int getAppVersionCode(android.content.Context p2, String p3)
    {
        try {
            int v2_3 = p2.getPackageManager().getPackageInfo(p3, 0);
        } catch (int v2_1) {
            B2.a.C(v2_1, new StringBuilder("getAppVersionCode error: "), "YkAppManager");
            return -1;
        }
        if (v2_3 != 0) {
            return v2_3.versionCode;
        } else {
            return -1;
        }
    }

    private static java.util.List getPidList(android.content.Context p2)
    {
        java.util.Iterator v2_3 = ((android.app.ActivityManager) p2.getSystemService("activity"));
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        try {
            if (v2_3 != null) {
                java.util.Iterator v2_4 = v2_3.getRunningAppProcesses();
                if (v2_4 != null) {
                    java.util.Iterator v2_1 = v2_4.iterator();
                    while (v2_1.hasNext()) {
                        v0_2.add(Integer.valueOf(((android.app.ActivityManager$RunningAppProcessInfo) v2_1.next()).pid));
                    }
                }
            }
        } catch (Exception) {
        }
        return v0_2;
    }

    public static java.util.List getProcesses(android.content.Context p4, String p5)
    {
        Integer v0_0 = p4.getPackageManager();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        if (v0_0 != null) {
            try {
                android.content.pm.PackageInfo v5_1 = v0_0.getPackageInfo(p5, 0);
            } catch (java.util.Iterator v4_5) {
                v4_5.printStackTrace();
            }
            if (v5_1 != null) {
                java.util.Iterator v4_2 = ((android.app.ActivityManager) p4.getSystemService("activity"));
                if (v4_2 != null) {
                    java.util.Iterator v4_3 = v4_2.getRunningAppProcesses();
                    if (v4_3 != null) {
                        if (!v4_3.isEmpty()) {
                            java.util.Iterator v4_4 = v4_3.iterator();
                            while (v4_4.hasNext()) {
                                Integer v0_4 = ((android.app.ActivityManager$RunningAppProcessInfo) v4_4.next());
                                int v2_1 = v5_1.applicationInfo;
                                if ((v2_1 != 0) && (v0_4.uid == v2_1.uid)) {
                                    v1_1.add(Integer.valueOf(v0_4.pid));
                                }
                            }
                            return v1_1;
                        } else {
                        }
                    }
                    return 0;
                } else {
                    return 0;
                }
            } else {
            }
        }
        return v1_1;
    }

    public static void killSelf(android.content.Context p3)
    {
        try {
            int v0_6 = java.util.Collections.singletonList(Integer.valueOf(android.os.Process.myPid()));
            java.util.Iterator v3_3 = com.yunke.enterprise.service.common.manager.YkAppManager.getPidList(p3).iterator();
        } catch (Exception) {
            return;
        }
        while (v3_3.hasNext()) {
            int v1_2 = ((Integer) v3_3.next());
            if (!v0_6.contains(v1_2)) {
                android.os.Process.killProcess(v1_2.intValue());
            }
        }
        java.util.Iterator v3_1 = v0_6.iterator();
        while (v3_1.hasNext()) {
            android.os.Process.killProcess(((Integer) v3_1.next()).intValue());
        }
        return;
    }

    public static boolean setComponentEnabledSetting(android.content.Context p9, android.content.ComponentName p10, boolean p11)
    {
        int v5;
        String v9_8 = p9.getPackageManager();
        int v3 = v9_8.getComponentEnabledSetting(p10);
        if (p11 == null) {
            v5 = 2;
        } else {
            v5 = 1;
        }
        String v7 = "disabled";
        if (v3 != v5) {
            v9_8.setComponentEnabledSetting(p10, v5, 1);
            String v9_2 = new StringBuilder("Set component ");
            if (p11 != null) {
                v7 = "enabled";
            }
            v9_2.append(v7);
            v9_2.append(": ");
            v9_2.append(p10);
            com.elvishew.xlog.XLog$Log.d("YkAppManager", v9_2.toString());
            return 1;
        } else {
            String v9_5 = new StringBuilder("Component state already ");
            if (p11 != null) {
                v7 = "enabled";
            }
            v9_5.append(v7);
            v9_5.append(": ");
            v9_5.append(p10);
            com.elvishew.xlog.XLog$Log.d("YkAppManager", v9_5.toString());
            return 1;
        }
    }

    public static boolean setComponentEnabledSetting(android.content.Context p1, String p2, String p3, boolean p4)
    {
        return com.yunke.enterprise.service.common.manager.YkAppManager.setComponentEnabledSetting(p1, new android.content.ComponentName(p2, p3), p4);
    }

    public static void startApp(android.content.Context p1, String p2)
    {
        com.yunke.enterprise.service.common.manager.YkAppManager.startApp(p1, p2, 0);
        return;
    }

    public static void startApp(android.content.Context p1, String p2, int p3)
    {
        try {
            android.content.Intent v2_1 = p1.getPackageManager().getLaunchIntentForPackage(p2);
            v2_1.setPackage(0);
            v2_1.setAction("android.intent.action.MAIN");
            v2_1.addFlags((p3 | 270532608));
            p1.startActivity(v2_1);
        } catch (Exception) {
        }
        return;
    }
}
