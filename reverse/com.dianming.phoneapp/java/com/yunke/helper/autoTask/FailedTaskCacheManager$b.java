package com.yunke.helper.autoTask;
final class FailedTaskCacheManager$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    int c;
    final synthetic int d;
    final synthetic java.util.List e;

    FailedTaskCacheManager$b(int p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        this.d = p1;
        this.e = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.autoTask.FailedTaskCacheManager$b(this.d, this.e, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.FailedTaskCacheManager$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p17)
    {
        boolean v12_0;
        Throwable v0_7;
        Throwable v0_6;
        Object v1_1;
        Object v6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Throwable v0_20 = this.c;
        String v10_2 = 0;
        try {
            if (v0_20 == null) {
                kotlin.ResultKt.throwOnFailure(p17);
                int v2_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
                int v2_3 = com.yunke.repository.db.AppDB.Companion.get(v2_0).getPendingTasksDao();
                java.util.concurrent.ConcurrentHashMap v11_2 = new kotlin.jvm.internal.Ref$IntRef();
                v12_0 = new java.util.ArrayList();
                int v4_4 = new java.util.ArrayList();
                Throwable v0_19 = this.d;
                int v5_5 = new StringBuilder();
                v5_5.append("开始回填今日任务，共 ");
                v5_5.append(v0_19);
                v5_5.append(" 个");
                com.yunke.util.j.a("FailedTaskCacheManager", v5_5.toString());
                int v5_6 = this.e.iterator();
                while (v5_6.hasNext()) {
                    StringBuilder v13_4 = ((com.yunke.helper.autoTask.entity.CachedPendingTaskModel) v5_6.next());
                    try {
                        Throwable v0_28 = v13_4.w();
                        v0_28.setFailCount(v10_2);
                        v0_28.setUpdateTime(new java.util.Date());
                        v0_28.setTaskStatus("1");
                        v2_3.pendingTasksInsert(v0_28);
                        Throwable v0_29 = v13_4.s();
                        String v14_4 = v13_4.q();
                        StringBuilder v15_1 = new StringBuilder();
                        v15_1.append(v0_29);
                        v15_1.append("_");
                        v15_1.append(v14_4);
                        v12_0.add(v15_1.toString());
                        v4_4.add(v13_4.q());
                        v11_2.element = (v11_2.element + 1);
                        Throwable v0_35 = v13_4.q();
                        String v14_5 = v13_4.s();
                        StringBuilder v15_3 = new StringBuilder();
                        v15_3.append("回填成功: taskKey=");
                        v15_3.append(v0_35);
                        v15_3.append(", userId=");
                        v15_3.append(v14_5);
                        com.yunke.util.j.a("FailedTaskCacheManager", v15_3.toString());
                    } catch (Throwable v0_1) {
                        String v10_0 = v13_4.q();
                        Throwable v0_2 = v0_1.getMessage();
                        StringBuilder v13_1 = new StringBuilder();
                        v13_1.append("回填失败: taskKey=");
                        v13_1.append(v10_0);
                        v13_1.append(", error=");
                        v13_1.append(v0_2);
                        com.yunke.util.j.c("FailedTaskCacheManager", v13_1.toString());
                    }
                    v10_2 = 0;
                }
                if (v4_4.isEmpty()) {
                    v0_7 = v11_2;
                    if (v12_0.isEmpty()) {
                        Throwable v0_16 = v0_7.element;
                        Object v1_11 = new StringBuilder();
                        v1_11.append("回填完成: 成功 ");
                        v1_11.append(v0_16);
                        v1_11.append(" 个");
                        com.yunke.util.j.a("FailedTaskCacheManager", v1_11.toString());
                        String v10_6 = this.d;
                    } else {
                        int v4_2;
                        Object v1_3 = com.yunke.helper.autoTask.FailedTaskCacheManager.a();
                        int v2_1 = v1_3.readLock();
                        if (v1_3.getWriteHoldCount() != 0) {
                            v4_2 = 0;
                        } else {
                            v4_2 = v1_3.getReadHoldCount();
                        }
                        int v5_0 = 0;
                        while (v5_0 < v4_2) {
                            v2_1.unlock();
                            v5_0++;
                        }
                        Object v1_4 = v1_3.writeLock();
                        v1_4.lock();
                        int v5_1 = v12_0.iterator();
                        while (v5_1.hasNext()) {
                            com.yunke.helper.autoTask.FailedTaskCacheManager.c().remove(((String) v5_1.next()));
                        }
                        int v5_2 = 0;
                        while (v5_2 < v4_2) {
                            v2_1.lock();
                            v5_2++;
                        }
                        v1_4.unlock();
                        this.a = v0_7;
                        this.b = 0;
                        this.c = 2;
                        if (com.yunke.helper.autoTask.FailedTaskCacheManager.d(com.yunke.helper.autoTask.FailedTaskCacheManager.a, this) != v6) {
                        } else {
                            return v6;
                        }
                    }
                } else {
                    this.a = v11_2;
                    this.b = v12_0;
                    this.c = 1;
                    if (com.yunke.helper.autoTask.FailedTaskCacheManager.u(com.yunke.helper.autoTask.FailedTaskCacheManager.a, 0, v4_4, this, 1, 0) != v6) {
                        v1_1 = v11_2;
                        v0_6 = v12_0;
                        v12_0 = v0_6;
                        v0_7 = v1_1;
                    } else {
                        return v6;
                    }
                }
            } else {
                if (v0_20 == 1) {
                    v0_6 = ((java.util.List) this.b);
                    v1_1 = ((kotlin.jvm.internal.Ref$IntRef) this.a);
                    kotlin.ResultKt.throwOnFailure(p17);
                } else {
                    if (v0_20 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_7 = ((kotlin.jvm.internal.Ref$IntRef) this.a);
                        kotlin.ResultKt.throwOnFailure(p17);
                    }
                }
            }
        } catch (Throwable v0_13) {
            Throwable v0_14 = v0_13.getMessage();
            Object v1_9 = new StringBuilder();
            v1_9.append("批量回填任务异常: ");
            v1_9.append(v0_14);
            com.yunke.util.j.c("FailedTaskCacheManager", v1_9.toString());
            v10_6 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v10_6);
    }
}
