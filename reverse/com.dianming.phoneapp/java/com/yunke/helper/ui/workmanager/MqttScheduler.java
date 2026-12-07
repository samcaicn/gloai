package com.yunke.helper.ui.workmanager;
public final class MqttScheduler {
    public static final com.yunke.helper.ui.workmanager.MqttScheduler a = None;
    private static final String b = "PERIODIC_DETECTION_WORK";
    private static final String c = "save_log_time";
    private static final long d = 21600000;
    public static final int e;

    static MqttScheduler()
    {
        com.yunke.helper.ui.workmanager.MqttScheduler.a = new com.yunke.helper.ui.workmanager.MqttScheduler();
        return;
    }

    private MqttScheduler()
    {
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.workmanager.MqttScheduler p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.d(p1);
        return;
    }

    public final void a(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        androidx.work.WorkManager.getInstance(p2).cancelUniqueWork("PERIODIC_DETECTION_WORK");
        return;
    }

    public final void b()
    {
        if ((System.currentTimeMillis() - com.yunke.common.utils.b0.f("save_log_time", 0)) >= 21600000) {
            String v4_3;
            long v2_0 = com.yunke.helper.UiApp.mContext;
            String v3_1 = v2_0.getPackageManager().getPackageInfo(v2_0.getPackageName(), 0);
            if (android.os.Build$VERSION.SDK_INT < 28) {
                v4_3 = ((long) v3_1.versionCode);
            } else {
                v4_3 = com.xiaomi.push.a0.a(v3_1);
            }
            String v3_2 = v3_1.versionName;
            if (v3_2 == null) {
                v3_2 = "unknown";
            }
            long v2_2 = v2_0.getPackageName();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("versionCode=");
            v6_1.append(v4_3);
            v6_1.append(", versionName=");
            v6_1.append(v3_2);
            v6_1.append(", packageName=");
            v6_1.append(v2_2);
            com.yunke.util.j.a("app详情", v6_1.toString());
            com.yunke.common.utils.b0.r("save_log_time", System.currentTimeMillis());
            return;
        } else {
        }
        return;
    }

    public final void c(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        try {
            androidx.work.WorkManager v8_1 = androidx.work.WorkManager.getInstance(p8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "getInstance(context)");
            v8_1.cancelUniqueWork("PERIODIC_DETECTION_WORK");
            androidx.work.PeriodicWorkRequest v1_4 = new androidx.work.Constraints$Builder().setRequiredNetworkType(androidx.work.NetworkType.CONNECTED).setRequiresBatteryNotLow(0).setRequiresDeviceIdle(0).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "Builder()\n              …                 .build()");
            androidx.work.PeriodicWorkRequest v1_9 = ((androidx.work.PeriodicWorkRequest$Builder) ((androidx.work.PeriodicWorkRequest$Builder) new androidx.work.PeriodicWorkRequest$Builder(com.yunke.helper.ui.workmanager.MqttWorkManger, 15, java.util.concurrent.TimeUnit.MINUTES).setConstraints(v1_4)).setBackoffCriteria(androidx.work.BackoffPolicy.LINEAR, 10000, java.util.concurrent.TimeUnit.MILLISECONDS)).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "PeriodicWorkRequestBuild…                ).build()");
            v8_1.enqueueUniquePeriodicWork("PERIODIC_DETECTION_WORK", androidx.work.ExistingPeriodicWorkPolicy.REPLACE, ((androidx.work.PeriodicWorkRequest) v1_9));
        } catch (Exception) {
        }
        return;
    }

    public final void d(boolean p9)
    {
        android.app.Application v0_0 = com.yunke.helper.ui.workmanager.MqttWorkManger.a;
        com.yunke.common.net.entity.APPUser v1_2 = v0_0.a();
        String v2_2 = new StringBuilder();
        v2_2.append("22222222");
        v2_2.append(p9);
        v2_2.append("---MqttWorkManger.uid=");
        v2_2.append(v1_2);
        com.yunke.util.j.a("MqttClientManagerJar", v2_2.toString());
        this.b();
        com.yunke.common.net.entity.APPUser v1_1 = com.yunke.login.l0.C();
        if (v1_1 != null) {
            String v3_0 = v1_1.userId;
            String v4_1 = new StringBuilder();
            v4_1.append("userid=");
            v4_1.append(v3_0);
            com.yunke.util.j.a("MqttClientManagerJar", v4_1.toString());
            if (!android.text.TextUtils.isEmpty(v1_1.userId)) {
                if ((p9 != null) && (!android.text.TextUtils.isEmpty(v0_0.a()))) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0.a(), v1_1.userId)) {
                        com.yunke.helper.jq.JQAiUtils v9_5 = v1_1.userId;
                        String v5_2 = v0_0.a();
                        StringBuilder v6_1 = new StringBuilder();
                        v6_1.append("uid====");
                        v6_1.append(v9_5);
                        v6_1.append("---");
                        v6_1.append(v5_2);
                        com.yunke.util.j.a("MqttClientManagerJar", v6_1.toString());
                        com.yunke.helper.jq.JQAiUtils v9_8 = v1_1.userId;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_8, "it.userId");
                        v0_0.d(v9_8);
                        com.yunke.helper.mqtt.d.g().d();
                        android.app.Application v0_1 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "mContext");
                        com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil.a.k(v0_1);
                        android.app.Application v0_2 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "mContext");
                        com.yunke.helper.ui.newMain.material.sync.MaterialSyncer.a.d(v0_2);
                        com.yunke.helper.jq.JQAiUtils.a.a();
                        return;
                    }
                } else {
                    com.yunke.helper.jq.JQAiUtils v9_13 = v1_1.userId;
                    String v5_4 = new StringBuilder();
                    v5_4.append("首次赋值");
                    v5_4.append(v9_13);
                    com.yunke.util.j.a("MqttClientManagerJar", v5_4.toString());
                    com.yunke.helper.jq.JQAiUtils v9_15 = v1_1.userId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_15, "it.userId");
                    v0_0.d(v9_15);
                    com.yunke.helper.mqtt.d.g().d();
                    com.yunke.helper.jq.JQAiUtils.a.a();
                    android.app.Application v0_3 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "mContext");
                    com.yunke.helper.ui.workmanager.ScriptLibrarySyncUtil.a.k(v0_3);
                    android.app.Application v0_4 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "mContext");
                    com.yunke.helper.ui.newMain.material.sync.MaterialSyncer.a.d(v0_4);
                }
            }
        }
        return;
    }
}
