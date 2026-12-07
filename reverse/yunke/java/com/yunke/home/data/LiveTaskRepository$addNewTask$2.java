package com.yunke.home.data;
final class LiveTaskRepository$addNewTask$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;
    final synthetic com.yunke.home.data.LiveTaskRepository this$0;

    public LiveTaskRepository$addNewTask$2(com.yunke.api.live.model.LiveInfo p1, com.yunke.home.data.LiveTaskRepository p2, kotlin.coroutines.c p3)
    {
        this.$liveInfo = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.LiveTaskRepository$addNewTask$2(this.$liveInfo, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.LiveTaskRepository$addNewTask$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Boolean v13_1 = new IllegalStateException;
            v13_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v13_1;
        } else {
            kotlin.e.b(p14);
            long v1 = this.$liveInfo.getTaskInfo().getTaskId();
            com.yunke.api.live.model.TaskInfo v14_3 = this.$liveInfo.getLiveTaskId();
            if (v14_3 == null) {
                v14_3 = "";
            }
            com.yunke.home.data.LiveTaskRepository.a(this.this$0).insert(new com.yunke.home.model.db.livetask.LiveInfoEntity(v1, v14_3, this.$liveInfo.getTaskInfo().getStartTime(), this.$liveInfo.getTaskInfo().getEndTime(), this.$liveInfo.getTaskInfo().getDuration(), 0, this.$liveInfo.getTaskInfo().getLivePlatform().getValue(), com.yunke.base.utils.JsonUtils.a.d(this.$liveInfo)));
            return d4.a.a(1);
        }
    }
}
