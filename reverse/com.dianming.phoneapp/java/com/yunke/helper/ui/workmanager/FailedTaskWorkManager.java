package com.yunke.helper.ui.workmanager;
public final class FailedTaskWorkManager extends androidx.work.CoroutineWorker {
    public static final com.yunke.helper.ui.workmanager.FailedTaskWorkManager$Companion a = None;
    public static final int b = 0;
    private static final String c = "FailedTaskWorkManager";
    private static volatile boolean d;

    static FailedTaskWorkManager()
    {
        com.yunke.helper.ui.workmanager.FailedTaskWorkManager.a = new com.yunke.helper.ui.workmanager.FailedTaskWorkManager$Companion(0);
        com.yunke.helper.ui.workmanager.FailedTaskWorkManager.d = 1;
        return;
    }

    public FailedTaskWorkManager(android.content.Context p2, androidx.work.WorkerParameters p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "workerParams");
        super(p2, p3);
        return;
    }

    public static final synthetic Object a(com.yunke.helper.ui.workmanager.FailedTaskWorkManager p0, kotlin.coroutines.Continuation p1)
    {
        return p0.b(p1);
    }

    private final Object b(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.workmanager.FailedTaskWorkManager$performFailedTaskProcessing$1)) {
            v0_2 = new com.yunke.helper.ui.workmanager.FailedTaskWorkManager$performFailedTaskProcessing$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.workmanager.FailedTaskWorkManager$performFailedTaskProcessing$1) p7);
            Object v1_2 = ((com.yunke.helper.ui.workmanager.FailedTaskWorkManager$performFailedTaskProcessing$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.workmanager.FailedTaskWorkManager$performFailedTaskProcessing$1) p7).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.workmanager.FailedTaskWorkManager$performFailedTaskProcessing$2 v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.util.j.a("FailedTaskWorkManager", "开始执行失败任务定时处理");
            kotlin.Unit v7_3 = kotlinx.coroutines.Dispatchers.getIO();
            com.yunke.helper.ui.workmanager.FailedTaskWorkManager$performFailedTaskProcessing$2 v2_2 = new com.yunke.helper.ui.workmanager.FailedTaskWorkManager$performFailedTaskProcessing$2(0);
            v0_2.c = 1;
            if (kotlinx.coroutines.BuildersKt.withContext(v7_3, v2_2, v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.util.j.a("FailedTaskWorkManager", "失败任务定时处理完成");
        return kotlin.Unit.INSTANCE;
    }

    public Object doWork(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.ui.workmanager.FailedTaskWorkManager$doWork$1)) {
            v0_2 = new com.yunke.helper.ui.workmanager.FailedTaskWorkManager$doWork$1(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.ui.workmanager.FailedTaskWorkManager$doWork$1) p8);
            String v1_2 = ((com.yunke.helper.ui.workmanager.FailedTaskWorkManager$doWork$1) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.workmanager.FailedTaskWorkManager$doWork$1) p8).c = (v1_2 - -2147483648);
            }
        }
        androidx.work.ListenableWorker$Result v8_9;
        androidx.work.ListenableWorker$Result v8_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v8_1);
                if (!com.yunke.helper.ui.workmanager.FailedTaskWorkManager.d) {
                    long v5 = kotlin.time.DurationKt.toDuration(5, kotlin.time.DurationUnit.MINUTES);
                    androidx.work.ListenableWorker$Result v8_5 = new com.yunke.helper.ui.workmanager.FailedTaskWorkManager$doWork$2(this, 0);
                    v0_2.c = 1;
                    if (kotlinx.coroutines.TimeoutKt.withTimeout-KLykuaI(v5, v8_5, v0_2) != v1_1) {
                        v8_9 = androidx.work.ListenableWorker$Result.success();
                    } else {
                        return v1_1;
                    }
                } else {
                    com.yunke.helper.ui.workmanager.FailedTaskWorkManager.d = 0;
                    com.yunke.util.j.a("FailedTaskWorkManager", "首次执行，跳过处理");
                    v8_9 = androidx.work.ListenableWorker$Result.success();
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        } catch (androidx.work.ListenableWorker$Result v8_16) {
            androidx.work.ListenableWorker$Result v8_17 = v8_16.getMessage();
            String v0_8 = new StringBuilder();
            v0_8.append("处理超时: ");
            v0_8.append(v8_17);
            com.yunke.util.j.c("FailedTaskWorkManager", v0_8.toString());
            androidx.work.ListenableWorker$Result v8_15 = androidx.work.ListenableWorker$Result.failure();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_15, "{\n            XLogHelper…esult.failure()\n        }");
            return v8_15;
        } catch (androidx.work.ListenableWorker$Result v8_12) {
            androidx.work.ListenableWorker$Result v8_13 = v8_12.getMessage();
            String v0_5 = new StringBuilder();
            v0_5.append("处理异常: ");
            v0_5.append(v8_13);
            com.yunke.util.j.c("FailedTaskWorkManager", v0_5.toString());
            v8_15 = androidx.work.ListenableWorker$Result.retry();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_15, "{\n            XLogHelper… Result.retry()\n        }");
            return v8_15;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_9, "override suspend fun doW…t.retry()\n        }\n    }");
        return v8_9;
    }
}
