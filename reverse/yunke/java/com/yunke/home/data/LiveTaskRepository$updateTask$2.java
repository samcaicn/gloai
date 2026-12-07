package com.yunke.home.data;
final class LiveTaskRepository$updateTask$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $status;
    final synthetic long $taskId;
    int label;
    final synthetic com.yunke.home.data.LiveTaskRepository this$0;

    public LiveTaskRepository$updateTask$2(com.yunke.home.data.LiveTaskRepository p1, long p2, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$taskId = p2;
        this.$status = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.data.LiveTaskRepository$updateTask$2(this.this$0, this.$taskId, this.$status, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.LiveTaskRepository$updateTask$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            com.yunke.home.data.LiveTaskRepository.a(this.this$0).updateStatus(this.$taskId, this.$status);
            return kotlin.l.a;
        }
    }
}
