package com.yunke.enterprise.service.common.usage;
public class YkUsageManager {
    private static final String TAG = "YkUsageManager";
    private static final long[] USAGE_PERIOD_TIME;
    public static final boolean USAGE_VERSION_ENABLED;
    private static android.app.usage.UsageStatsManager usm;

    static YkUsageManager()
    {
        com.yunke.enterprise.service.common.usage.YkUsageManager.USAGE_VERSION_ENABLED = 1;
        long[] v1_1 = new long[6];
        v1_1[0] = java.util.concurrent.TimeUnit.MILLISECONDS.convert(10, java.util.concurrent.TimeUnit.SECONDS);
        v1_1[1] = java.util.concurrent.TimeUnit.MILLISECONDS.convert(1, java.util.concurrent.TimeUnit.MINUTES);
        v1_1[2] = java.util.concurrent.TimeUnit.MILLISECONDS.convert(1, java.util.concurrent.TimeUnit.HOURS);
        v1_1[3] = java.util.concurrent.TimeUnit.MILLISECONDS.convert(1, java.util.concurrent.TimeUnit.DAYS);
        v1_1[4] = java.util.concurrent.TimeUnit.MILLISECONDS.convert(7, java.util.concurrent.TimeUnit.DAYS);
        v1_1[5] = 0;
        com.yunke.enterprise.service.common.usage.YkUsageManager.USAGE_PERIOD_TIME = v1_1;
        com.yunke.enterprise.service.common.usage.YkUsageManager.usm = 0;
        return;
    }

    public YkUsageManager()
    {
        return;
    }

    private static android.app.usage.UsageStatsManager get()
    {
        try {
            if (com.yunke.enterprise.service.common.usage.YkUsageManager.usm == null) {
                com.yunke.enterprise.service.common.usage.YkUsageManager.usm = ((android.app.usage.UsageStatsManager) com.yunke.enterprise.service.common.AppEnv.getContext().getSystemService("usagestats"));
            }
        } catch (android.app.usage.UsageStatsManager v0_4) {
            com.elvishew.xlog.XLog$Log.d("YkUsageManager", v0_4.getMessage());
        }
        return com.yunke.enterprise.service.common.usage.YkUsageManager.usm;
    }

    private static android.util.Pair getPeriodTime(int p5)
    {
        Long v2_2;
        Long v0_0 = System.currentTimeMillis();
        Long v2_1 = com.yunke.enterprise.service.common.usage.YkUsageManager.USAGE_PERIOD_TIME;
        if (p5 != (v2_1.length - 1)) {
            v2_2 = (v0_0 - v2_1[p5]);
        } else {
            v2_2 = 0;
        }
        return new android.util.Pair(Long.valueOf(v2_2), Long.valueOf(v0_0));
    }

    public static android.content.ComponentName getTopComp(android.content.Context p0)
    {
        return com.yunke.enterprise.service.common.usage.YkUsageManager.getTopCompPeriod(1);
    }

    private static android.content.ComponentName getTopCompByUsageEvent(boolean p9, int p10)
    {
        String v0_0 = "";
        int v1_1 = com.yunke.enterprise.service.common.usage.YkUsageManager.get();
        android.content.ComponentName v2 = 0;
        if (v1_1 != 0) {
            boolean v3_5 = com.yunke.enterprise.service.common.usage.YkUsageManager.getPeriodTime(p10);
            try {
                int v1_0 = v1_1.queryEvents(((Long) v3_5.first).longValue(), ((Long) v3_5.second).longValue());
                boolean v3_3 = new android.app.usage.UsageEvents$Event();
                String v5_1 = "";
                try {
                    while (v1_0.hasNextEvent()) {
                        v1_0.getNextEvent(v3_3);
                        if (v3_3.getEventType() == 1) {
                            v0_0 = v3_3.getPackageName();
                            v5_1 = v3_3.getClassName();
                        }
                    }
                } catch (String v0_1) {
                    v0_1.printStackTrace();
                    v0_0 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopPkgByUsageStats(p9, p10);
                    int v1_3 = 1;
                    if (android.text.TextUtils.isEmpty(v0_0)) {
                        if ((v1_3 == 0) && ((p9 != 0) && (p10 < (com.yunke.enterprise.service.common.usage.YkUsageManager.USAGE_PERIOD_TIME.length - 1)))) {
                            v2 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopCompByUsageEvent(1, (p10 + 1));
                        }
                        return v2;
                    } else {
                        return new android.content.ComponentName(v0_0, v5_1);
                    }
                }
                v1_3 = 0;
            } catch (int v1_2) {
                v5_1 = "";
                v0_1 = v1_2;
            }
        } else {
            return 0;
        }
    }

    private static android.content.ComponentName getTopCompPeriod(boolean p1)
    {
        try {
            int v1_1 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopCompByUsageEvent(p1, 0);
        } catch (int v1_2) {
            v1_2.printStackTrace();
            v1_1 = 0;
        }
        return v1_1;
    }

    private static String getTopPackage(boolean p2)
    {
        try {
            String v2_1;
            int v0_0 = com.yunke.enterprise.service.common.AppEnv.getContext();
        } catch (String v2_2) {
            v2_2.printStackTrace();
            v2_1 = 0;
            return v2_1;
        }
        if (!com.yunke.enterprise.service.common.usage.YkUsageManager.USAGE_VERSION_ENABLED) {
            v2_1 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopPkgByTask(v0_0);
            return v2_1;
        } else {
            v2_1 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopPkgByUsageEvent(p2, 0);
            return v2_1;
        }
    }

    public static String getTopPkg(android.content.Context p0)
    {
        return com.yunke.enterprise.service.common.usage.YkUsageManager.getTopPackage(1);
    }

    public static String getTopPkgByTask(android.content.Context p2)
    {
        String v0 = 0;
        try {
            String v2_8 = ((android.app.ActivityManager) p2.getSystemService("activity")).getRunningTasks(1);
        } catch (String v2_3) {
            v2_3.printStackTrace();
            return v0;
        }
        if ((v2_8 == null) || (v2_8.isEmpty())) {
            return v0;
        } else {
            String v2_2 = ((android.app.ActivityManager$RunningTaskInfo) v2_8.get(0));
            if ((v2_2 == null) || (v2_2.topActivity == null)) {
                return v0;
            } else {
                v0 = v2_2.topActivity.getPackageName();
                return v0;
            }
        }
    }

    private static String getTopPkgByUsageEvent(boolean p8, int p9)
    {
        int v0_0 = com.yunke.enterprise.service.common.usage.YkUsageManager.get();
        String v1 = 0;
        if (v0_0 != 0) {
            boolean v2_5 = com.yunke.enterprise.service.common.usage.YkUsageManager.getPeriodTime(p9);
            try {
                int v0_1 = v0_0.queryEvents(((Long) v2_5.first).longValue(), ((Long) v2_5.second).longValue());
                boolean v2_3 = new android.app.usage.UsageEvents$Event();
            } catch (int v0_3) {
                v0_3.printStackTrace();
                v1 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopPkgByUsageStats(p8, p9);
                int v0_2 = 1;
                if (android.text.TextUtils.isEmpty(v1)) {
                    if ((v0_2 == 0) && ((p8 != 0) && (p9 < (com.yunke.enterprise.service.common.usage.YkUsageManager.USAGE_PERIOD_TIME.length - 1)))) {
                        v1 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopPkgByUsageEvent(1, (p9 + 1));
                    }
                    return v1;
                } else {
                    return v1;
                }
            }
            while (v0_1.hasNextEvent()) {
                v0_1.getNextEvent(v2_3);
                if (v2_3.getEventType() == 1) {
                    v1 = v2_3.getPackageName();
                }
            }
            v0_2 = 0;
        } else {
            return 0;
        }
    }

    private static String getTopPkgByUsageStats(boolean p8, int p9)
    {
        int v0_0 = com.yunke.enterprise.service.common.usage.YkUsageManager.getPeriodTime(p9);
        long v1_2 = com.yunke.enterprise.service.common.usage.YkUsageManager.get();
        String v7 = 0;
        if (v1_2 != 0) {
            try {
                int v0_3 = v1_2.queryUsageStats(3, ((Long) v0_0.first).longValue(), ((Long) v0_0.second).longValue());
            } catch (int v0_5) {
                v0_5.printStackTrace();
                if (android.text.TextUtils.isEmpty(v7)) {
                    if ((p8 != 0) && (p9 <= (com.yunke.enterprise.service.common.usage.YkUsageManager.USAGE_PERIOD_TIME.length - 1))) {
                        v7 = com.yunke.enterprise.service.common.usage.YkUsageManager.getTopPkgByUsageStats(1, (p9 + 1));
                    }
                    return v7;
                } else {
                    return v7;
                }
            }
            if ((v0_3 == 0) || (v0_3.size() <= 0)) {
            } else {
                int v0_4 = v0_3.iterator();
                long v1_1 = 0;
                while (v0_4.hasNext()) {
                    android.app.usage.UsageStats v3_3 = ((android.app.usage.UsageStats) v0_4.next());
                    if (v1_1 < v3_3.getLastTimeUsed()) {
                        v1_1 = v3_3.getLastTimeUsed();
                        v7 = v3_3.getPackageName();
                    }
                }
            }
        } else {
            return 0;
        }
    }

    public static String getTopPkgByUsages()
    {
        return com.yunke.enterprise.service.common.usage.YkUsageManager.getTopPkgByUsageEvent(1, 0);
    }
}
