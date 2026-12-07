package com.yunke.helper.ui.workmanager;
public final class FunctionClickStatisticsUploadWorker extends androidx.work.CoroutineWorker {
    public static final com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$Companion a = None;
    public static final int b = 0;
    private static final String c = "FunctionClickStatisticsUploadWorker";
    private static final long d = 300000;
    private static final int e = 50;

    static FunctionClickStatisticsUploadWorker()
    {
        com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker.a = new com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$Companion(0);
        return;
    }

    public FunctionClickStatisticsUploadWorker(android.content.Context p2, androidx.work.WorkerParameters p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "params");
        super(p2, p3);
        return;
    }

    public static final synthetic boolean a(com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker p0)
    {
        return p0.d();
    }

    public static final synthetic Object b(com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.e(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f(p1, p2);
    }

    private final boolean d()
    {
        int v0 = "FunctionClickStatisticsUploadWorker";
        String v2_7 = com.yunke.login.l0.C().userId;
        if (v2_7 != null) {
            if (v2_7.length() != 0) {
                android.content.Context v3_0 = this.getApplicationContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "applicationContext");
                if (com.yunke.repository.db.AppDB.Companion.get(v3_0) != null) {
                    v0 = 1;
                    return 1;
                } else {
                    com.yunke.util.j.a("FunctionClickStatisticsUploadWorker", "数据库未初始化");
                    return 0;
                }
            } else {
            }
        }
        com.yunke.util.j.a("FunctionClickStatisticsUploadWorker", "LoginModule 未初始化或 userId 为空");
        return 0;
    }

    private final Object e(java.util.List p10, kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$uploadBatch$1)) {
            v0_2 = new com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$uploadBatch$1(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$uploadBatch$1) p11);
            Object v1_2 = ((com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$uploadBatch$1) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$uploadBatch$1) p11).d = (v1_2 - -2147483648);
            }
        }
        StringBuilder v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.Iterator v2_0 = v0_2.d;
        int v3_0 = 0;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v11_1);
                StringBuilder v11_2 = com.yunke.util.FunctionClickStatisticsHelper.s(p10);
                java.util.Iterator v2_1 = v11_2.iterator();
                while (v2_1.hasNext()) {
                    String v6_3 = com.yunke.util.GsonUtils.a.d(((com.yunke.common.net.request.UsageStatsBody) v2_1.next()));
                    StringBuilder v7_2 = new StringBuilder();
                    v7_2.append("详细数据---");
                    v7_2.append(v6_3);
                    com.yunke.util.j.a("FunctionClickStatisticsUploadWorker", v7_2.toString());
                }
                v0_2.a = p10;
                v0_2.d = 1;
                v11_1 = this.f(v11_2, v0_2);
                if (v11_1 != v1_1) {
                    if (!((Boolean) v11_1).booleanValue()) {
                        Boolean v10_4 = p10.size();
                        StringBuilder v11_7 = new StringBuilder();
                        v11_7.append("批量上传失败，数量: ");
                        v11_7.append(v10_4);
                        com.yunke.util.j.c("FunctionClickStatisticsUploadWorker", v11_7.toString());
                    } else {
                        Boolean v10_6 = p10.size();
                        StringBuilder v11_9 = new StringBuilder();
                        v11_9.append("批量上传成功，数量: ");
                        v11_9.append(v10_6);
                        com.yunke.util.j.a("FunctionClickStatisticsUploadWorker", v11_9.toString());
                        v3_0 = 1;
                    }
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p10 = ((java.util.List) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        } catch (Boolean v10_8) {
            Boolean v10_9 = v10_8.getMessage();
            StringBuilder v11_11 = new StringBuilder();
            v11_11.append("批量上传异常: ");
            v11_11.append(v10_9);
            com.yunke.util.j.c("FunctionClickStatisticsUploadWorker", v11_11.toString());
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    private final Object f(java.util.List p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$uploadToServer$2(p4, 0), p5);
    }

    public Object doWork(kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$doWork$1)) {
            v0_2 = new com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$doWork$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$doWork$1) p6);
            Object v1_2 = ((com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$doWork$1) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$doWork$1) p6).c = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$doWork$2 v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            IllegalStateException v6_2 = kotlinx.coroutines.Dispatchers.getIO();
            com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$doWork$2 v2_2 = new com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$doWork$2(this, 0);
            v0_2.c = 1;
            v6_1 = kotlinx.coroutines.BuildersKt.withContext(v6_2, v2_2, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "override suspend fun doW…success()\n        }\n    }");
        return v6_1;
    }
}
