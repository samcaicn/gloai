package com.yunke.home.data;
final class HomeLiveRepository$setErrorTask$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $taskId;
    int label;
    final synthetic com.yunke.home.data.HomeLiveRepository this$0;

    public HomeLiveRepository$setErrorTask$2(com.yunke.home.data.HomeLiveRepository p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$taskId = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.data.HomeLiveRepository$setErrorTask$2(this.this$0, this.$taskId, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeLiveRepository$setErrorTask$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v3_2 = new IllegalStateException;
            v3_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_2;
        } else {
            kotlin.e.b(p4);
            com.yunke.home.data.HomeLiveRepository.f(this.this$0).updateStatus(this.$taskId, 3);
            com.yunke.home.data.HomeLiveRepository.e(this.this$0).updateStatus(this.$taskId, 3);
            return kotlin.l.a;
        }
    }
}
