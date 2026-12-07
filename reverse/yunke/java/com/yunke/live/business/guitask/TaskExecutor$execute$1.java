package com.yunke.live.business.guitask;
final class TaskExecutor$execute$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $maxRounds;
    final synthetic boolean $showFloatingWindow;
    final synthetic String $taskDescription;
    final synthetic String $taskTitle;
    final synthetic long $timeoutMs;
    int label;
    final synthetic com.yunke.live.business.guitask.TaskExecutor this$0;

    public TaskExecutor$execute$1(com.yunke.live.business.guitask.TaskExecutor p1, String p2, String p3, boolean p4, int p5, long p6, kotlin.coroutines.c p8)
    {
        this.this$0 = p1;
        this.$taskDescription = p2;
        this.$taskTitle = p3;
        this.$showFloatingWindow = p4;
        this.$maxRounds = p5;
        this.$timeoutMs = p6;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.c create(Object p10, kotlin.coroutines.c p11)
    {
        return new com.yunke.live.business.guitask.TaskExecutor$execute$1(this.this$0, this.$taskDescription, this.$taskTitle, this.$showFloatingWindow, this.$maxRounds, this.$timeoutMs, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.guitask.TaskExecutor$execute$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_9 = this.label;
        try {
            if (v1_9 == null) {
                kotlin.e.b(p10);
                if (com.yunke.live.business.guitask.TaskExecutor.a(this.this$0).w()) {
                    com.yunke.live.business.guitask.TaskExecutor$ExecuteResult$Companion v10_25 = com.yunke.live.business.guitask.TaskExecutor.a(this.this$0).u();
                    if ((v10_25 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v10_25.getStatus(), "RUNNING"))) {
                        if (com.yunke.live.business.guitask.TaskExecutor.a(this.this$0).B(this.$taskDescription, this.$taskTitle, this.$showFloatingWindow, this.$maxRounds)) {
                            Object[] v3_5 = new Object[0];
                            timber.log.Timber.a.v("TaskExecutor").a("Task started, waiting for result...", v3_5);
                            com.yunke.live.business.guitask.TaskExecutor$ExecuteResult$Companion v10_38 = com.yunke.live.business.guitask.TaskExecutor.a(this.this$0);
                            Object[] v3_0 = this.$timeoutMs;
                            this.label = 3;
                            p10 = v10_38.F(v3_0, this);
                            if (p10 == v0_0) {
                                return v0_0;
                            }
                        } else {
                            return com.yunke.live.business.guitask.TaskExecutor$ExecuteResult.Companion.failure("任务启动失败");
                        }
                    } else {
                        com.yunke.live.business.guitask.TaskExecutor$ExecuteResult$Companion v10_28 = timber.log.Timber.a;
                        Object[] v7_2 = new Object[0];
                        v10_28.v("TaskExecutor").a("Found running task, stopping it first...", v7_2);
                        if (!com.yunke.live.business.guitask.TaskExecutor.a(this.this$0).C()) {
                            Object[] v3_2 = new Object[0];
                            v10_28.v("TaskExecutor").r("Failed to stop previous task, but continue...", v3_2);
                        } else {
                            Object[] v4_2 = new Object[0];
                            v10_28.v("TaskExecutor").a("Previous task stopped successfully", v4_2);
                            this.label = 2;
                            if (kotlinx.coroutines.DelayKt.b(500, this) != v0_0) {
                            } else {
                                return v0_0;
                            }
                        }
                    }
                } else {
                    Object[] v7_0 = new Object[0];
                    timber.log.Timber.a.v("TaskExecutor").a("Service not connected, connecting...", v7_0);
                    if (com.yunke.live.business.guitask.TaskExecutor.a(this.this$0).s()) {
                        this.label = 1;
                        if (kotlinx.coroutines.DelayKt.b(1000, this) != v0_0) {
                        } else {
                            return v0_0;
                        }
                    } else {
                        return com.yunke.live.business.guitask.TaskExecutor$ExecuteResult.Companion.failure("服务连接失败");
                    }
                }
            } else {
                if (v1_9 == 1) {
                    kotlin.e.b(p10);
                } else {
                    if (v1_9 == 2) {
                        kotlin.e.b(p10);
                    } else {
                        if (v1_9 != 3) {
                            com.yunke.live.business.guitask.TaskExecutor$ExecuteResult v9_3 = new IllegalStateException;
                            v9_3("call to \'resume\' before \'invoke\' with coroutine");
                            throw v9_3;
                        } else {
                            kotlin.e.b(p10);
                        }
                    }
                }
            }
        } catch (com.yunke.live.business.guitask.TaskExecutor$ExecuteResult v9_15) {
            String v0_7 = new Object[0];
            timber.log.Timber.a.v("TaskExecutor").t(v9_15, "execute error", v0_7);
            com.yunke.live.business.guitask.TaskExecutor$ExecuteResult v9_16 = v9_15.getMessage();
            String v0_9 = new StringBuilder();
            v0_9.append("执行异常: ");
            v0_9.append(v9_16);
            return com.yunke.live.business.guitask.TaskExecutor$ExecuteResult.Companion.failure(v0_9.toString());
        }
        if (((com.yunke.guitask.service.TaskResult) p10) != null) {
            if (!((com.yunke.guitask.service.TaskResult) p10).getSuccess()) {
                com.yunke.live.business.guitask.TaskExecutor$ExecuteResult v9_5 = ((com.yunke.guitask.service.TaskResult) p10).getErrorMessage();
                if (v9_5 == null) {
                    v9_5 = "任务执行失败";
                }
                com.yunke.live.business.guitask.TaskExecutor$ExecuteResult$Companion v10_7 = timber.log.Timber.a.v("TaskExecutor");
                String v0_2 = new StringBuilder();
                v0_2.append("Task failed: ");
                v0_2.append(v9_5);
                Object[] v1_1 = new Object[0];
                v10_7.r(v0_2.toString(), v1_1);
                return com.yunke.live.business.guitask.TaskExecutor$ExecuteResult.Companion.failure(v9_5);
            } else {
                com.yunke.live.business.guitask.TaskExecutor$ExecuteResult v9_8 = timber.log.Timber.a.v("TaskExecutor");
                String v0_4 = ((com.yunke.guitask.service.TaskResult) p10).getMessage();
                Object[] v1_3 = new StringBuilder();
                v1_3.append("Task completed successfully: ");
                v1_3.append(v0_4);
                Object[] v1_4 = new Object[0];
                v9_8.a(v1_3.toString(), v1_4);
                return com.yunke.live.business.guitask.TaskExecutor$ExecuteResult.Companion.success(((com.yunke.guitask.service.TaskResult) p10));
            }
        } else {
            Object[] v1_5 = new Object[0];
            timber.log.Timber.a.v("TaskExecutor").r("Task timeout, stopping task...", v1_5);
            com.yunke.live.business.guitask.TaskExecutor.a(this.this$0).C();
            return com.yunke.live.business.guitask.TaskExecutor$ExecuteResult.Companion.failure("等待任务结果超时");
        }
    }
}
