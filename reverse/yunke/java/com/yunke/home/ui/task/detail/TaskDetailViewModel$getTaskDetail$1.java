package com.yunke.home.ui.task.detail;
final class TaskDetailViewModel$getTaskDetail$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $taskId;
    int label;
    final synthetic com.yunke.home.ui.task.detail.TaskDetailViewModel this$0;

    public TaskDetailViewModel$getTaskDetail$1(com.yunke.home.ui.task.detail.TaskDetailViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$taskId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.task.detail.TaskDetailViewModel$getTaskDetail$1(this.this$0, this.$taskId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.task.detail.TaskDetailViewModel$getTaskDetail$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                com.android.lib.base.data.Resource v4_7 = com.yunke.home.ui.task.detail.TaskDetailViewModel.a(this.this$0);
                Object[] v1_4 = this.$taskId;
                this.label = 1;
                p4 = v4_7.X(v1_4, this);
                if (p4 != v0_0) {
                    com.yunke.home.ui.task.detail.TaskDetailViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((com.yunke.api.live.model.CurrentTaskResponse) p4)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v3_1 = new IllegalStateException;
                    v3_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v3_1;
                } else {
                    kotlin.e.b(p4);
                }
            }
        } catch (com.android.lib.base.data.Resource v4_2) {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.f(v4_2, "获取任务详情失败", v1_2);
            com.yunke.home.ui.task.detail.TaskDetailViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v4_2));
        }
        return kotlin.l.a;
    }
}
