package com.yunke.helper.utils;
final class CrashLogUploadSyncManager$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic android.content.Context b;

    CrashLogUploadSyncManager$a(android.content.Context p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.utils.CrashLogUploadSyncManager$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.CrashLogUploadSyncManager$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p12);
            String v12_13 = com.yunke.repository.db.AppDB.Companion;
            String v0_6 = v12_13.get(this.b).getCrashLogUploadDao();
            String v2_1 = com.yunke.common.utils.e.s();
            boolean v3_0 = System.currentTimeMillis();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "yestoday");
            String v2_2 = v0_6.getByDayKey(v2_1);
            if (v2_2 == null) {
                return kotlin.Unit.INSTANCE;
            } else {
                android.content.Context v6 = this.b;
                com.yunke.helper.utils.CrashLogUploadSyncManager v5_2 = new StringBuilder();
                v5_2.append("---当前有昨天待上传信息------准备压缩--");
                v5_2.append(v3_0);
                com.yunke.util.j.c("CrashLogUploadSyncManager", v5_2.toString());
                if (v0_6.tryMarkStartUpload(v2_2.getDayKey()) > 0) {
                    boolean v3_5 = new java.util.ArrayList();
                    com.yunke.helper.utils.CrashLogUploadSyncManager v5_3 = com.yunke.helper.utils.CrashLogUploadSyncManager.a;
                    StringBuilder v4_1 = v5_3.f(v2_2.getDayKey(), com.yunke.helper.utils.CrashLogUploadSyncManager.a());
                    if (v4_1 != null) {
                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_5.add(v4_1));
                    }
                    StringBuilder v4_4 = v5_3.f(v2_2.getDayKey(), com.yunke.helper.utils.CrashLogUploadSyncManager.b());
                    if (v4_4 != null) {
                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_5.add(v4_4));
                    }
                    if (!v3_5.isEmpty()) {
                        String v12_9 = com.yunke.helper.utils.CrashLogUploadSyncManager.c();
                        String v7_3 = System.currentTimeMillis();
                        StringBuilder v4_8 = new StringBuilder();
                        v4_8.append(v12_9);
                        v4_8.append("crash-");
                        v4_8.append(v7_3);
                        v4_8.append("-log.zip");
                        String v12_12 = v4_8.toString();
                        if (com.blankj.utilcode.util.a2.q(v3_5, v12_12)) {
                            com.yunke.helper.utils.CrashLogUploadSyncManager.d(v5_3, v6, v2_2.getDayKey(), new java.io.File(v12_12), v2_2.getCrashCount(), v2_2.getScriptErrorCount());
                            return kotlin.Unit.INSTANCE;
                        } else {
                            com.yunke.util.j.c("CrashLogUploadSyncManager", "---压缩失败---");
                            v0_6.markUploadFailure(v2_2.getDayKey());
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        com.yunke.util.j.c("CrashLogUploadSyncManager", "---待上传文件列表为空---");
                        v12_13.get(v6).getCrashLogUploadDao().markUploadFailure(v2_2.getDayKey());
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    com.yunke.util.j.c("CrashLogUploadSyncManager", "---任务已被占用或状态非待上传，跳过---");
                    return kotlin.Unit.INSTANCE;
                }
            }
        }
    }
}
