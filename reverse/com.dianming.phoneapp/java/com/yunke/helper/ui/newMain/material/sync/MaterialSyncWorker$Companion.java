package com.yunke.helper.ui.newMain.material.sync;
public final class MaterialSyncWorker$Companion {

    private MaterialSyncWorker$Companion()
    {
        return;
    }

    public synthetic MaterialSyncWorker$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    private final androidx.work.Constraints b()
    {
        androidx.work.Constraints v0_3 = new androidx.work.Constraints$Builder().setRequiredNetworkType(androidx.work.NetworkType.CONNECTED).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "Builder()\n            .s…TED)\n            .build()");
        return v0_3;
    }

    public final void a(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        androidx.work.WorkManager v2_1 = androidx.work.WorkManager.getInstance(p2);
        v2_1.cancelUniqueWork("material_sync_now");
        v2_1.cancelUniqueWork("material_sync_periodic");
        return;
    }

    public final void c(android.content.Context p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        String v0_8 = new androidx.work.OneTimeWorkRequest$Builder(com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker);
        String v1_0 = new kotlin.Pair[] {kotlin.TuplesKt.to("forceFull", Boolean.valueOf(p7))});
        androidx.work.ExistingWorkPolicy v2_1 = new androidx.work.Data$Builder();
        String v1_1 = v1_0[0];
        v2_1.put(((String) v1_1.getFirst()), v1_1.getSecond());
        String v1_3 = v2_1.build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "dataBuilder.build()");
        String v0_9 = ((androidx.work.OneTimeWorkRequest$Builder) ((androidx.work.OneTimeWorkRequest$Builder) ((androidx.work.OneTimeWorkRequest$Builder) v0_8.setInputData(v1_3)).setConstraints(this.b())).setBackoffCriteria(androidx.work.BackoffPolicy.LINEAR, 1, java.util.concurrent.TimeUnit.MINUTES)).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "OneTimeWorkRequestBuilde…\n                .build()");
        androidx.work.WorkManager.getInstance(p6).enqueueUniqueWork("material_sync_now", androidx.work.ExistingWorkPolicy.KEEP, ((androidx.work.OneTimeWorkRequest) v0_9));
        String v6_3 = new StringBuilder();
        v6_3.append("enqueue 立即同步 forceFull=");
        v6_3.append(p7);
        com.yunke.util.j.c("MaterialSyncWorker", v6_3.toString());
        return;
    }

    public final void d(android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        androidx.work.PeriodicWorkRequest v0_4 = java.util.concurrent.TimeUnit.MINUTES;
        androidx.work.PeriodicWorkRequest v0_3 = ((androidx.work.PeriodicWorkRequest$Builder) ((androidx.work.PeriodicWorkRequest$Builder) new androidx.work.PeriodicWorkRequest$Builder(com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker, 15, v0_4).setConstraints(this.b())).setBackoffCriteria(androidx.work.BackoffPolicy.LINEAR, 1, v0_4)).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "PeriodicWorkRequestBuild…\n                .build()");
        androidx.work.WorkManager.getInstance(p6).enqueueUniquePeriodicWork("material_sync_periodic", androidx.work.ExistingPeriodicWorkPolicy.KEEP, ((androidx.work.PeriodicWorkRequest) v0_3));
        return;
    }
}
