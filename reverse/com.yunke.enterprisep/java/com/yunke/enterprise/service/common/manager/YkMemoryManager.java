package com.yunke.enterprise.service.common.manager;
public class YkMemoryManager {
    private static final String TAG = "YkMemoryManager";

    public YkMemoryManager()
    {
        return;
    }

    private static String getAppLabel(android.content.pm.PackageManager p1, android.content.pm.ApplicationInfo p2)
    {
        try {
            return p1.getApplicationLabel(p2).toString();
        } catch (String v1_3) {
            com.elvishew.xlog.XLog$Log.e("YkMemoryManager", "getAppLabel cause error: ", v1_3);
            return "";
        }
    }

    public static com.yunke.enterprise.service.common.manager.YkMemoryManager$MemoryUsage getAppsMemUsage(android.content.Context p10, String p11)
    {
        try {
            String v1_0 = p10.getPackageManager();
        } catch (com.yunke.enterprise.service.common.manager.YkMemoryManager$MemoryUsage v10_6) {
            com.elvishew.xlog.XLog$Log.e("YkMemoryManager", "getAppsMemUsage cause error: ", v10_6);
            return 0;
        }
        if (v1_0 != null) {
            android.content.pm.ApplicationInfo v2_0 = 0;
            String v11_2 = v1_0.getPackageInfo(p11, 0);
            if (v11_2 != null) {
                int v3_6 = v11_2.applicationInfo;
                if (v3_6 != 0) {
                    int v3_0 = v3_6.uid;
                    com.yunke.enterprise.service.common.manager.YkMemoryManager$MemoryUsage v10_2 = ((android.app.ActivityManager) p10.getSystemService("activity"));
                    if (v10_2 != null) {
                        long v4_1 = v10_2.getRunningAppProcesses();
                        if (v4_1 != 0) {
                            if (!v4_1.isEmpty()) {
                                java.util.ArrayList v5_2 = new java.util.ArrayList();
                                long v4_2 = v4_1.iterator();
                                while (v4_2.hasNext()) {
                                    long v6_10 = ((android.app.ActivityManager$RunningAppProcessInfo) v4_2.next());
                                    if (v6_10.uid == v3_0) {
                                        v5_2.add(Integer.valueOf(v6_10.pid));
                                    }
                                }
                                if (!v5_2.isEmpty()) {
                                    int v3_3 = new int[v5_2.size()];
                                    long v4_3 = 0;
                                    while (v4_3 < v5_2.size()) {
                                        v3_3[v4_3] = ((Integer) v5_2.get(v4_3)).intValue();
                                        v4_3++;
                                    }
                                    com.yunke.enterprise.service.common.manager.YkMemoryManager$MemoryUsage v10_3 = v10_2.getProcessMemoryInfo(v3_3);
                                    if (v10_3 != null) {
                                        if (v10_3.length == v5_2.size()) {
                                            long v4_5 = 0;
                                            while (v2_0 < v10_3.length) {
                                                v4_5 += (((long) v10_3[v2_0].getTotalPss()) * 1024);
                                                v2_0++;
                                            }
                                            return new com.yunke.enterprise.service.common.manager.YkMemoryManager$MemoryUsage(v4_5, com.yunke.enterprise.service.common.manager.YkMemoryManager.getAppLabel(v1_0, v11_2.applicationInfo), v11_2.packageName);
                                        } else {
                                        }
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                            }
                        }
                    } else {
                        return 0;
                    }
                } else {
                }
            }
            return 0;
        } else {
            return 0;
        }
    }
}
