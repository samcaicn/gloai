package com.yunke.home.data;
final class LiveTaskRepository$getTaskByStatus$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $status;
    int label;
    final synthetic com.yunke.home.data.LiveTaskRepository this$0;

    public LiveTaskRepository$getTaskByStatus$2(com.yunke.home.data.LiveTaskRepository p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$status = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.LiveTaskRepository$getTaskByStatus$2(this.this$0, this.$status, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.LiveTaskRepository$getTaskByStatus$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v3_4 = new IllegalStateException;
            v3_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_4;
        } else {
            kotlin.e.b(p4);
            IllegalStateException v3_2 = com.yunke.home.data.LiveTaskRepository.a(this.this$0).queryTaskByStatus(this.$status);
            String v4_3 = new java.util.ArrayList();
            IllegalStateException v3_3 = v3_2.iterator();
            while (v3_3.hasNext()) {
                com.yunke.api.live.model.LiveInfo v0_6 = ((com.yunke.api.live.model.LiveInfo) com.yunke.base.utils.JsonUtils.a.a(((com.yunke.home.model.db.livetask.LiveInfoEntity) v3_3.next()).getContent(), com.yunke.api.live.model.LiveInfo));
                if (v0_6 != null) {
                    v4_3.add(v0_6);
                }
            }
            return v4_3;
        }
    }
}
