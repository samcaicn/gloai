package com.yunke.home.data;
final class HomeLiveRepository$saveStopLive$4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $taskId;
    int label;
    final synthetic com.yunke.home.data.HomeLiveRepository this$0;

    public HomeLiveRepository$saveStopLive$4(com.yunke.home.data.HomeLiveRepository p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$taskId = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.data.HomeLiveRepository$saveStopLive$4(this.this$0, this.$taskId, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeLiveRepository$saveStopLive$4) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_3 = new IllegalStateException;
            v2_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_3;
        } else {
            kotlin.e.b(p3);
            com.yunke.home.data.HomeLiveRepository.f(this.this$0).stopByUser(this.$taskId);
            com.yunke.home.data.HomeLiveRepository.e(this.this$0).updateStatus(this.$taskId, 2);
            return kotlin.l.a;
        }
    }
}
