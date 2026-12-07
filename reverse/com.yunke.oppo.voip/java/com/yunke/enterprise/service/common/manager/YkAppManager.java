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
            int v2_6 = p2.getPackageManager().getPackageInfo(p3, 0);
        } catch (int v2_1) {
            com.elvishew.xlog.XLog$Log.e("YkAppManager", new StringBuilder("getAppVersionCode error: ").append(v2_1.getMessage()).toString());
            return -1;
        }
        if (v2_6 != 0) {
            return v2_6.versionCode;
        } else {
            return -1;
        }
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
                return v1_1;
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
                                if ((v5_1.applicationInfo != null) && (v0_4.uid == v5_1.applicationInfo.uid)) {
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
