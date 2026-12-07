package com.yunke.home.data;
final class HomeLiveRepository$saveDestroyTask$4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $liveTaskId;
    int label;
    final synthetic com.yunke.home.data.HomeLiveRepository this$0;

    public HomeLiveRepository$saveDestroyTask$4(com.yunke.home.data.HomeLiveRepository p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$liveTaskId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.HomeLiveRepository$saveDestroyTask$4(this.this$0, this.$liveTaskId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeLiveRepository$saveDestroyTask$4) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            com.yunke.home.data.HomeLiveRepository.f(this.this$0).updateStatusByLiveTaskId(this.$liveTaskId, 4);
            com.yunke.home.data.HomeLiveRepository.e(this.this$0).updateStatusByLiveTaskId(this.$liveTaskId, 4);
            return kotlin.l.a;
        }
    }
}
