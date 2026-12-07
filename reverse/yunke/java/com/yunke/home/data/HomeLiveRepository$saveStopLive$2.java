package com.yunke.home.data;
final class HomeLiveRepository$saveStopLive$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.TaskInfo $taskInfo;
    int label;
    final synthetic com.yunke.home.data.HomeLiveRepository this$0;

    public HomeLiveRepository$saveStopLive$2(com.yunke.home.data.HomeLiveRepository p1, com.yunke.api.live.model.TaskInfo p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$taskInfo = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.HomeLiveRepository$saveStopLive$2(this.this$0, this.$taskInfo, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeLiveRepository$saveStopLive$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_4 = new IllegalStateException;
            v2_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_4;
        } else {
            kotlin.e.b(p3);
            com.yunke.home.data.HomeLiveRepository.f(this.this$0).stopByUser(this.$taskInfo.getTaskId());
            com.yunke.home.data.HomeLiveRepository.e(this.this$0).updateStatus(this.$taskInfo.getTaskId(), 2);
            return kotlin.l.a;
        }
    }
}
