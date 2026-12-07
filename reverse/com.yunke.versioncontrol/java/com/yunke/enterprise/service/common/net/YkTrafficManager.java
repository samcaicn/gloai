package com.yunke.enterprise.service.common.net;
public class YkTrafficManager {
    private static final int ALL_UID = 255;
    public static final long ONE_KB = 1024;
    private static final Object lock;
    private static android.app.usage.NetworkStatsManager nm;

    static YkTrafficManager()
    {
        com.yunke.enterprise.service.common.net.YkTrafficManager.lock = new Object();
        return;
    }

    public YkTrafficManager()
    {
        return;
    }

    private static boolean checkCellDataPermission()
    {
        return 1;
    }

    private static long getAppCellData(android.content.Context p7, int p8, String p9, int p10)
    {
        android.app.usage.NetworkStats v7_1 = com.yunke.enterprise.service.common.net.YkTrafficManager.getNetManager(p7).querySummary(p8, p9, 0, System.currentTimeMillis());
        long v8_1 = 0;
        if (v7_1 != null) {
            android.app.usage.NetworkStats$Bucket v0_2 = new android.app.usage.NetworkStats$Bucket();
            do {
                v7_1.getNextBucket(v0_2);
                if ((p10 == v0_2.getUid()) || (p10 == -1)) {
                    v8_1 = ((v0_2.getTxBytes() + v0_2.getRxBytes()) + v8_1);
                }
            } while(v7_1.hasNextBucket());
            v7_1.close();
            return v8_1;
        } else {
            return 0;
        }
    }

    public static java.util.List getAppsCellData(android.content.Context p10, java.util.ArrayList p11)
    {
        try {
            if (com.yunke.enterprise.service.common.net.YkTrafficManager.checkCellDataPermission()) {
                if (p11 != null) {
                    if (!p11.isEmpty()) {
                        android.content.pm.PackageManager v1_2 = p10.getPackageManager();
                        java.util.ArrayList v2_1 = new java.util.ArrayList();
                        int v4 = p11.size();
                        int v7 = 0;
                        while (v7 < v4) {
                            String v8_0 = p11.get(v7);
                            v7++;
                            String v8_1 = ((android.content.pm.PackageInfo) v8_0);
                            try {
                                String v3 = v8_1.applicationInfo.loadLabel(v1_2).toString();
                                long v5 = com.yunke.enterprise.service.common.net.YkTrafficManager.getCellData(p10, v8_1.applicationInfo.uid);
                            } catch (com.yunke.enterprise.service.common.net.YkTrafficManager$TrafficUsage v9_4) {
                                v9_4.printStackTrace();
                            }
                            v2_1.add(new com.yunke.enterprise.service.common.net.YkTrafficManager$TrafficUsage(v5, v3, v8_1.packageName));
                        }
                        return v2_1;
                    } else {
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } catch (Throwable v10_1) {
            v10_1.printStackTrace();
            return 0;
        }
    }

    private static long getCellData(android.content.Context p4, int p5)
    {
        try {
            return (com.yunke.enterprise.service.common.net.YkTrafficManager.getAppCellData(p4, 1, "", p5) + com.yunke.enterprise.service.common.net.YkTrafficManager.getAppCellData(p4, 0, com.yunke.enterprise.service.common.net.YkTrafficManager.getDefaultIMSI(p4), p5));
        } catch (long v4_1) {
            v4_1.printStackTrace();
            return 0;
        }
    }

    public static String getDefaultIMSI(android.content.Context p1)
    {
        return ((android.telephony.TelephonyManager) p1.getSystemService("phone")).getSubscriberId();
    }

    private static android.app.usage.NetworkStatsManager getNetManager(android.content.Context p2)
    {
        Object v0 = com.yunke.enterprise.service.common.net.YkTrafficManager.nm;
        if (v0 == null) {
            if (com.yunke.enterprise.service.common.net.YkTrafficManager.nm == null) {
                com.yunke.enterprise.service.common.net.YkTrafficManager.nm = ((android.app.usage.NetworkStatsManager) p2.getSystemService("netstats"));
            }
            return com.yunke.enterprise.service.common.net.YkTrafficManager.nm;
        } else {
            return v0;
        }
    }
}
