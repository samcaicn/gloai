package com.yunke.helper.autoTask;
final class FailedTaskCacheManager$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    int c;
    final synthetic java.util.List d;
    final synthetic com.yunke.repository.db.dao.PendingTasksDao e;
    final synthetic String f;

    FailedTaskCacheManager$a(java.util.List p1, com.yunke.repository.db.dao.PendingTasksDao p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.d = p1;
        this.e = p2;
        this.f = p3;
        super(2, p4);
        return;
    }

    public static synthetic void a(java.util.List p0, com.yunke.repository.db.dao.PendingTasksDao p1, String p2, java.util.List p3, java.util.List p4, kotlin.jvm.internal.Ref$IntRef p5)
    {
        com.yunke.helper.autoTask.FailedTaskCacheManager$a.b(p0, p1, p2, p3, p4, p5);
        return;
    }

    private static final void b(java.util.List p5, com.yunke.repository.db.dao.PendingTasksDao p6, String p7, java.util.List p8, java.util.List p9, kotlin.jvm.internal.Ref$IntRef p10)
    {
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            String v1_5 = ((com.yunke.repository.db.table.PendingTasksModel) v5_1.next());
            try {
                v1_5.setFailCount(0);
                v1_5.setUpdateTime(new java.util.Date());
                v1_5.setTaskStatus("1");
                p6.pendingTasksInsert(v1_5);
                String v2_4 = v1_5.getTaskKey();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append(p7);
                v3_1.append("_");
                v3_1.append(v2_4);
                p8.add(v3_1.toString());
                p9.add(v1_5.getTaskKey());
                p10.element = (p10.element + 1);
                String v2_9 = v1_5.getTaskKey();
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("指定任务回填成功: taskId=");
                v3_3.append(v2_9);
                v3_3.append(", userId=");
                v3_3.append(p7);
                com.yunke.util.j.a("FailedTaskCacheManager", v3_3.toString());
            } catch (String v2_12) {
                String v1_1 = v1_5.getTaskKey();
                String v2_13 = v2_12.getMessage();
                StringBuilder v3_5 = new StringBuilder();
                v3_5.append("指定任务回填失败: taskId=");
                v3_5.append(v1_1);
                v3_5.append(", error=");
                v3_5.append(v2_13);
                com.yunke.util.j.c("FailedTaskCacheManager", v3_5.toString());
            }
        }
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.autoTask.FailedTaskCacheManager$a(this.d, this.e, this.f, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.FailedTaskCacheManager$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p20)
    {
        Throwable v0_0;
        Object v1_1;
        Throwable v0_20;
        boolean v16_0;
        Object v6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Throwable v0_12 = this.c;
        int v11 = 0;
        try {
            if (v0_12 == null) {
                kotlin.ResultKt.throwOnFailure(p20);
                kotlin.jvm.internal.Ref$IntRef v18_1 = new kotlin.jvm.internal.Ref$IntRef();
                boolean v16_2 = new java.util.ArrayList();
                java.util.ArrayList v17_1 = new java.util.ArrayList();
                Throwable v0_10 = this.d.size();
                java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock v2_5 = new StringBuilder();
                v2_5.append("开始回填指定任务，共 ");
                v2_5.append(v0_10);
                v2_5.append(" 个");
                com.yunke.util.j.a("FailedTaskCacheManager", v2_5.toString());
                Throwable v0_13 = this.d;
                java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock v2_6 = this.e;
                int v4_4 = this.f;
                java.util.concurrent.ConcurrentHashMap v13_2 = new java.util.ArrayList();
                int v5_4 = v0_13.iterator();
                while (v5_4.hasNext()) {
                    String v12_7 = ((String) v5_4.next());
                    try {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "userId");
                        Throwable v0_23 = v2_6.getPendingTasksBack(v4_4, v12_7);
                    } catch (Throwable v0_24) {
                        Throwable v0_25 = v0_24.getMessage();
                        StringBuilder v14_2 = new StringBuilder();
                        v14_2.append("获取任务失败: taskId=");
                        v14_2.append(v12_7);
                        v14_2.append(", error=");
                        v14_2.append(v0_25);
                        com.yunke.util.j.c("FailedTaskCacheManager", v14_2.toString());
                        v0_23 = 0;
                    }
                    if (v0_23 != null) {
                        v13_2.add(v0_23);
                    }
                }
                java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock v2_7 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "mContext");
                String v12_5 = v16_2;
                java.util.concurrent.ConcurrentHashMap v13_3 = v18_1;
                com.yunke.repository.db.AppDB.Companion.get(v2_7).runInTransaction(new com.yunke.helper.autoTask.i(v13_2, this.e, this.f, v16_2, v17_1, v18_1));
                if (v17_1.isEmpty()) {
                    v16_0 = v12_5;
                    v0_0 = v13_3;
                    if (v16_0.isEmpty()) {
                        Object v1_10 = v0_0.element;
                        java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock v2_3 = new StringBuilder();
                        v2_3.append("指定任务回填完成: 成功 ");
                        v2_3.append(v1_10);
                        v2_3.append(" 个");
                        com.yunke.util.j.a("FailedTaskCacheManager", v2_3.toString());
                        v11 = v0_0.element;
                    } else {
                        int v4_1;
                        Object v1_3 = com.yunke.helper.autoTask.FailedTaskCacheManager.a();
                        java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock v2_0 = v1_3.readLock();
                        if (v1_3.getWriteHoldCount() != 0) {
                            v4_1 = 0;
                        } else {
                            v4_1 = v1_3.getReadHoldCount();
                        }
                        int v5_0 = 0;
                        while (v5_0 < v4_1) {
                            v2_0.unlock();
                            v5_0++;
                        }
                        Object v1_4 = v1_3.writeLock();
                        v1_4.lock();
                        int v5_1 = v16_0.iterator();
                        while (v5_1.hasNext()) {
                            com.yunke.helper.autoTask.FailedTaskCacheManager.c().remove(((String) v5_1.next()));
                        }
                        int v5_2 = 0;
                        while (v5_2 < v4_1) {
                            v2_0.lock();
                            v5_2++;
                        }
                        v1_4.unlock();
                        this.a = v0_0;
                        this.b = 0;
                        this.c = 2;
                        if (com.yunke.helper.autoTask.FailedTaskCacheManager.d(com.yunke.helper.autoTask.FailedTaskCacheManager.a, this) != v6) {
                        } else {
                            return v6;
                        }
                    }
                } else {
                    this.a = v13_3;
                    this.b = v12_5;
                    this.c = 1;
                    if (com.yunke.helper.autoTask.FailedTaskCacheManager.u(com.yunke.helper.autoTask.FailedTaskCacheManager.a, 0, v17_1, this, 1, 0) != v6) {
                        v0_20 = v12_5;
                        v1_1 = v13_3;
                        v16_0 = v0_20;
                        v0_0 = v1_1;
                    } else {
                        return v6;
                    }
                }
            } else {
                if (v0_12 == 1) {
                    v0_20 = ((java.util.List) this.b);
                    v1_1 = ((kotlin.jvm.internal.Ref$IntRef) this.a);
                    kotlin.ResultKt.throwOnFailure(p20);
                } else {
                    if (v0_12 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_0 = ((kotlin.jvm.internal.Ref$IntRef) this.a);
                        kotlin.ResultKt.throwOnFailure(p20);
                    }
                }
            }
        } catch (Throwable v0_5) {
            Throwable v0_6 = v0_5.getMessage();
            Object v1_9 = new StringBuilder();
            v1_9.append("批量回填指定任务异常: ");
            v1_9.append(v0_6);
            com.yunke.util.j.c("FailedTaskCacheManager", v1_9.toString());
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v11);
    }
}
