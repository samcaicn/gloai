package com.yunke.helper.ui.newMain.material.sync;
public final class MaterialSyncWorker extends androidx.work.CoroutineWorker {
    public static final com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker$Companion a = None;
    public static final int b = 0;
    private static final String c = "MaterialSyncWorker";
    private static final String d = "material_sync_now";
    private static final String e = "material_sync_periodic";
    private static final String f = "forceFull";

    static MaterialSyncWorker()
    {
        com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker.a = new com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker$Companion(0);
        return;
    }

    public MaterialSyncWorker(android.content.Context p2, androidx.work.WorkerParameters p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "params");
        super(p2, p3);
        return;
    }

    public Object doWork(kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker$doWork$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker$doWork$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker$doWork$1) p6);
            Object v1_2 = ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker$doWork$1) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker$doWork$1) p6).d = (v1_2 - -2147483648);
            }
        }
        String v0_3;
        androidx.work.ListenableWorker$Result v6_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.material.sync.MaterialSyncer v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            androidx.work.ListenableWorker$Result v6_3 = this.getInputData().getBoolean("forceFull", 0);
            v0_2.a = this;
            v0_2.d = 1;
            v6_1 = com.yunke.helper.ui.newMain.material.sync.MaterialSyncer.a.h(v6_3, v0_2);
            if (v6_1 != v1_1) {
                v0_3 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_3 = ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        if (!((Boolean) v6_1).booleanValue()) {
            if (v0_3.getRunAttemptCount() >= 2) {
                androidx.work.ListenableWorker$Result v6_9 = androidx.work.ListenableWorker$Result.failure();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_9, "failure()");
                return v6_9;
            } else {
                androidx.work.ListenableWorker$Result v6_10 = androidx.work.ListenableWorker$Result.retry();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_10, "retry()");
                return v6_10;
            }
        } else {
            androidx.work.ListenableWorker$Result v6_11 = androidx.work.ListenableWorker$Result.success();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_11, "success()");
            return v6_11;
        }
    }
}
