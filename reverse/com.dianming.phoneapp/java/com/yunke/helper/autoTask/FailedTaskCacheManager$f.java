package com.yunke.helper.autoTask;
final class FailedTaskCacheManager$f extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    int c;
    final synthetic java.util.List d;
    final synthetic String e;
    final synthetic com.yunke.repository.db.dao.PendingTasksDao f;

    FailedTaskCacheManager$f(java.util.List p1, String p2, com.yunke.repository.db.dao.PendingTasksDao p3, kotlin.coroutines.Continuation p4)
    {
        this.d = p1;
        this.e = p2;
        this.f = p3;
        super(2, p4);
        return;
    }

    public static synthetic void a(java.util.List p0, com.yunke.repository.db.dao.PendingTasksDao p1, String p2, java.util.List p3, kotlin.jvm.internal.Ref$IntRef p4)
    {
        com.yunke.helper.autoTask.FailedTaskCacheManager$f.b(p0, p1, p2, p3, p4);
        return;
    }

    private static final void b(java.util.List p29, com.yunke.repository.db.dao.PendingTasksDao p30, String p31, java.util.List p32, kotlin.jvm.internal.Ref$IntRef p33)
    {
        java.util.Iterator v6 = p29.iterator();
        while (v6.hasNext()) {
            String v7_3 = ((com.yunke.common.net.entity.TaskEntity) v6.next());
            int v0_8 = v7_3.getTaskKey();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p31, "userId");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "taskKey");
            StringBuilder v8_6 = p30.getPendingTasks(p31, v0_8);
            if (v8_6 == null) {
                com.yunke.repository.db.table.PendingTasksModel v11_1 = new com.yunke.repository.db.table.PendingTasksModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
                v11_1.setTaskKey(v0_8);
                v11_1.setUserId(p31);
                StringBuilder v8_7 = v7_3.getTaskType();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_7, "taskEntity.taskType");
                v11_1.setTaskType(v8_7);
                v11_1.setTaskTypeQ(v7_3.getTaskTypeQ());
                v11_1.setCondition(v7_3.getIsCondition());
                v11_1.setTaskEntity(com.yunke.util.GsonUtils.a.d(v7_3));
                v11_1.setTaskStatus("1");
                v11_1.setUpdateTime(new java.util.Date());
                StringBuilder v8_14 = v7_3.getTaskName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_14, "taskEntity.taskName");
                v11_1.setTaskName(v8_14);
                p30.pendingTasksInsert(v11_1);
                p32.add(v0_8);
                StringBuilder v8_16 = new StringBuilder();
                v8_16.append("新增任务: taskKey=");
                v8_16.append(v0_8);
                v8_16.append(", userId=");
                v8_16.append(p31);
                com.yunke.util.j.a("FailedTaskCacheManager", v8_16.toString());
            } else {
                com.yunke.repository.db.table.PendingTasksModel v11_2 = v8_6.getFailCount();
                if (v11_2 <= 2) {
                    StringBuilder v8_18 = new StringBuilder();
                    v8_18.append("任务保持原样: taskKey=");
                    v8_18.append(v0_8);
                    v8_18.append(", userId=");
                    v8_18.append(p31);
                    v8_18.append(", failCount=");
                    v8_18.append(v11_2);
                    com.yunke.util.j.a("FailedTaskCacheManager", v8_18.toString());
                } else {
                    v8_6.setFailCount(0);
                    v8_6.setUpdateTime(new java.util.Date());
                    v8_6.setTaskStatus("1");
                    p30.pendingTasksInsert(v8_6);
                    p32.add(v0_8);
                    StringBuilder v8_1 = new StringBuilder();
                    v8_1.append("重置并更新任务: taskKey=");
                    v8_1.append(v0_8);
                    v8_1.append(", userId=");
                    v8_1.append(p31);
                    v8_1.append(", 原failCount=");
                    v8_1.append(v11_2);
                    com.yunke.util.j.a("FailedTaskCacheManager", v8_1.toString());
                }
            }
            p33.element = (p33.element + 1);
        }
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.autoTask.FailedTaskCacheManager$f(this.d, this.e, this.f, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.FailedTaskCacheManager$f) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p18)
    {
        int v1_1;
        int v0_1;
        int v0_7;
        Object v6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v0_18 = this.c;
        int v10 = 0;
        try {
            if (v0_18 == 0) {
                kotlin.ResultKt.throwOnFailure(p18);
                kotlin.jvm.internal.Ref$IntRef v16_1 = new kotlin.jvm.internal.Ref$IntRef();
                v0_1 = new java.util.ArrayList();
                java.util.ArrayList v15_1 = new java.util.ArrayList();
                int v2_7 = this.d.size();
                int v4_3 = new StringBuilder();
                v4_3.append("开始处理任务实体列表，共 ");
                v4_3.append(v2_7);
                v4_3.append(" 个");
                com.yunke.util.j.a("FailedTaskCacheManager", v4_3.toString());
                int v2_10 = this.d;
                int v4_4 = this.e;
                int v5_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_10, 10));
                int v2_11 = v2_10.iterator();
                while (v2_11.hasNext()) {
                    String v11_2 = ((com.yunke.common.net.entity.TaskEntity) v2_11.next()).getTaskKey();
                    java.util.concurrent.ConcurrentHashMap v12_1 = new StringBuilder();
                    v12_1.append(v4_4);
                    v12_1.append("_");
                    v12_1.append(v11_2);
                    v5_4.add(v12_1.toString());
                }
                int v2_13 = com.yunke.helper.autoTask.FailedTaskCacheManager.a().readLock();
                v2_13.lock();
                int v4_5 = v5_4.iterator();
                while (v4_5.hasNext()) {
                    int v5_9 = ((String) v4_5.next());
                    if (com.yunke.helper.autoTask.FailedTaskCacheManager.c().containsKey(v5_9)) {
                        v0_1.add(v5_9);
                    }
                }
                v2_13.unlock();
                int v4_6 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "mContext");
                String v11_13 = v16_1;
                com.yunke.repository.db.AppDB.Companion.get(v4_6).runInTransaction(new com.yunke.helper.autoTask.j(this.d, this.f, this.e, v15_1, v16_1));
                if (v15_1.isEmpty()) {
                    v1_1 = v11_13;
                    if (v0_1.isEmpty()) {
                        int v0_12 = v1_1.element;
                        int v2_6 = new StringBuilder();
                        v2_6.append("任务处理完成: 成功 ");
                        v2_6.append(v0_12);
                        v2_6.append(" 个");
                        com.yunke.util.j.a("FailedTaskCacheManager", v2_6.toString());
                        v10 = v1_1.element;
                    } else {
                        int v5_1;
                        int v2_1 = com.yunke.helper.autoTask.FailedTaskCacheManager.a();
                        int v4_0 = v2_1.readLock();
                        if (v2_1.getWriteHoldCount() != 0) {
                            v5_1 = 0;
                        } else {
                            v5_1 = v2_1.getReadHoldCount();
                        }
                        String v11_4 = 0;
                        while (v11_4 < v5_1) {
                            v4_0.unlock();
                            v11_4++;
                        }
                        int v2_2 = v2_1.writeLock();
                        v2_2.lock();
                        int v0_3 = v0_1.iterator();
                        while (v0_3.hasNext()) {
                            com.yunke.helper.autoTask.FailedTaskCacheManager.c().remove(((String) v0_3.next()));
                        }
                        int v0_4 = 0;
                        while (v0_4 < v5_1) {
                            v4_0.lock();
                            v0_4++;
                        }
                        v2_2.unlock();
                        this.a = v1_1;
                        this.b = 0;
                        this.c = 2;
                        if (com.yunke.helper.autoTask.FailedTaskCacheManager.d(com.yunke.helper.autoTask.FailedTaskCacheManager.a, this) != v6) {
                            v0_7 = v1_1;
                            v1_1 = v0_7;
                        } else {
                            return v6;
                        }
                    }
                } else {
                    this.a = v11_13;
                    this.b = v0_1;
                    this.c = 1;
                    if (com.yunke.helper.autoTask.FailedTaskCacheManager.u(com.yunke.helper.autoTask.FailedTaskCacheManager.a, 0, v15_1, this, 1, 0) != v6) {
                        v1_1 = v11_13;
                    } else {
                        return v6;
                    }
                }
            } else {
                if (v0_18 == 1) {
                    v0_1 = ((java.util.List) this.b);
                    v1_1 = ((kotlin.jvm.internal.Ref$IntRef) this.a);
                    kotlin.ResultKt.throwOnFailure(p18);
                } else {
                    if (v0_18 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_7 = ((kotlin.jvm.internal.Ref$IntRef) this.a);
                        kotlin.ResultKt.throwOnFailure(p18);
                    }
                }
            }
        } catch (int v0_14) {
            int v0_15 = v0_14.getMessage();
            int v1_5 = new StringBuilder();
            v1_5.append("批量处理任务实体异常: ");
            v1_5.append(v0_15);
            com.yunke.util.j.c("FailedTaskCacheManager", v1_5.toString());
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v10);
    }
}
