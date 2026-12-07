package com.yunke.versioncontrol.periodic;
public class PeriodicWorkScheduler {
    private static final long CATCH_UP_GRACE_MS = 60000;
    private static final String TAG = "PeriodicWorkScheduler";

    private PeriodicWorkScheduler()
    {
        return;
    }

    public static synthetic void access$000(android.content.Context p0)
    {
        com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.ensureScheduled(p0);
        return;
    }

    public static synthetic void access$100(android.content.Context p0)
    {
        com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.catchUpIfOverdue(p0);
        return;
    }

    public static synthetic String access$200()
    {
        return com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.TAG;
    }

    private static String bucketName(int p2)
    {
        if (p2 != 5) {
            int v0_1 = android.os.Build$VERSION.SDK_INT;
            if (v0_1 >= 28) {
                if (p2 == 10) {
                    return "ACTIVE";
                } else {
                    if (p2 == 20) {
                        return "WORKING_SET";
                    } else {
                        if (p2 == 30) {
                            return "FREQUENT";
                        } else {
                            if (p2 == 40) {
                                return "RARE";
                            }
                        }
                    }
                }
            }
            if (v0_1 >= 29) {
                if (p2 != 45) {
                    if (p2 == 50) {
                        return "NEVER";
                    }
                } else {
                    return "RESTRICTED";
                }
            }
            return B2.a.e(p2, "UNKNOWN(", ")");
        } else {
            return "EXEMPTED";
        }
    }

    private static void catchUpIfOverdue(android.content.Context p10)
    {
        String v0_0 = com.yunke.versioncontrol.VersionApp.mSharedPrefUtil;
        if (v0_0 != null) {
            String v0_3 = v0_0.getLong("last_execution_time", 0);
            long v4_2 = System.currentTimeMillis();
            String v2_3 = v0_3 cmp 0;
            if ((v2_3 <= null) || ((v4_2 - v0_3) >= 960000)) {
                long v4_0;
                if (v2_3 <= null) {
                    v4_0 = -1;
                } else {
                    v4_0 = ((v4_2 - v0_3) / 60000);
                }
                String v1_2 = new StringBuilder("missions overdue (last execution: ");
                v1_2.append(v4_0);
                v1_2.append(" min ago), catch up now");
                com.elvishew.xlog.XLog$Log.w(com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.TAG, v1_2.toString());
                com.yunke.versioncontrol.periodic.YunkePeriodicWork.doSilentWork(p10);
                return;
            }
        }
        return;
    }

    public static void enqueuePeriodicWork(android.content.Context p6)
    {
        try {
            androidx.work.WorkManager.getInstance(p6).enqueueUniquePeriodicWork("app_version_wakeup", androidx.work.ExistingPeriodicWorkPolicy.KEEP, ((androidx.work.PeriodicWorkRequest) ((androidx.work.PeriodicWorkRequest$Builder) ((androidx.work.PeriodicWorkRequest$Builder) new androidx.work.PeriodicWorkRequest$Builder(com.yunke.versioncontrol.periodic.YunkePeriodicWork, 900000, java.util.concurrent.TimeUnit.MILLISECONDS).addTag("app_version_wakeup")).setInitialDelay(3, java.util.concurrent.TimeUnit.SECONDS)).build()));
            return;
        } catch (Throwable v6_2) {
            B2.a.C(v6_2, new StringBuilder("enqueuePeriodicWork error: "), com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.TAG);
            return;
        }
    }

    private static void ensureScheduled(android.content.Context p4)
    {
        try {
            String v0_6 = ((java.util.List) androidx.work.WorkManager.getInstance(p4).getWorkInfosForUniqueWork("app_version_wakeup").get(5, java.util.concurrent.TimeUnit.SECONDS));
        } catch (Throwable v4_1) {
            B2.a.C(v4_1, new StringBuilder("ensureScheduled error: "), com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.TAG);
            return;
        }
        if (v0_6 != null) {
            String v0_1 = v0_6.iterator();
            while (v0_1.hasNext()) {
                androidx.work.WorkInfo$State v1_4 = ((androidx.work.WorkInfo) v0_1.next());
                if ((v1_4 != null) && ((v1_4.getState() != androidx.work.WorkInfo$State.CANCELLED) && (v1_4.getState() != androidx.work.WorkInfo$State.FAILED))) {
                    return;
                }
            }
        }
        com.elvishew.xlog.XLog$Log.w(com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.TAG, "periodic work missing or dead, re-enqueue");
        com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.enqueuePeriodicWork(p4);
        return;
    }

    public static void logDiagnostics(android.content.Context p6)
    {
        try {
            StringBuilder v1_1 = new StringBuilder("doWork diagnostics: ");
        } catch (String v6_7) {
            B2.a.C(v6_7, new StringBuilder("logDiagnostics error: "), com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.TAG);
            return;
        }
        if (android.os.Build$VERSION.SDK_INT >= 28) {
            long v2_0 = ((android.app.usage.UsageStatsManager) p6.getSystemService("usagestats"));
            if (v2_0 != 0) {
                v1_1.append("standbyBucket=");
                v1_1.append(com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.bucketName(com.bumptech.glide.load.resource.a.a(v2_0)));
                v1_1.append(", ");
            }
        }
        long v2_7 = ((android.os.PowerManager) p6.getSystemService("power"));
        if (v2_7 != 0) {
            v1_1.append("ignoreBatteryOpt=");
            v1_1.append(v2_7.isIgnoringBatteryOptimizations(p6.getPackageName()));
            v1_1.append(", deviceIdle=");
            v1_1.append(v2_7.isDeviceIdleMode());
        }
        String v6_4 = com.yunke.versioncontrol.VersionApp.mSharedPrefUtil;
        if (v6_4 != null) {
            long v2_10;
            long v4_0 = v6_4.getLong("last_execution_time", 0);
            v1_1.append(", minutesSinceLastRun=");
            if (v4_0 <= 0) {
                v2_10 = -1;
            } else {
                v2_10 = ((System.currentTimeMillis() - v4_0) / 60000);
            }
            v1_1.append(v2_10);
        }
        com.elvishew.xlog.XLog$Log.i(com.yunke.versioncontrol.periodic.PeriodicWorkScheduler.TAG, v1_1.toString());
        return;
    }

    public static void watchAsync(android.content.Context p2)
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.periodic.PeriodicWorkScheduler$1(p2.getApplicationContext()));
        return;
    }
}
