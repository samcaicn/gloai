package com.yunke.home.data;
final class ALRepository$getAgentList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $limit;
    final synthetic int $offset;
    int label;
    final synthetic com.yunke.home.data.ALRepository this$0;

    public ALRepository$getAgentList$2(int p1, int p2, com.yunke.home.data.ALRepository p3, kotlin.coroutines.c p4)
    {
        this.$offset = p1;
        this.$limit = p2;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.ALRepository$getAgentList$2(this.$offset, this.$limit, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.ALRepository$getAgentList$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        java.util.ArrayList v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.response.Agent v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p7);
            com.yunke.home.model.response.Agent v1_7 = this.$limit;
            com.yunke.home.data.ALRepository$getAgentList$2$response$1 v4_1 = new com.yunke.home.data.ALRepository$getAgentList$2$response$1(this.this$0, ((this.$offset / v1_7) + 1), v1_7, 0);
            this.label = 1;
            p7 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v4_1, this, 1, 0);
            if (p7 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                com.yunke.home.data.ALRepository v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                kotlin.e.b(p7);
            }
        }
        java.util.Iterator v7_4 = ((com.yunke.home.model.response.ALPageResponse) p7).getList();
        if (v7_4 == null) {
            v7_4 = kotlin.collections.o.j();
        }
        com.yunke.home.data.ALRepository v6_2 = this.this$0;
        java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.p.t(v7_4, 10));
        java.util.Iterator v7_5 = v7_4.iterator();
        while (v7_5.hasNext()) {
            v0_2.add(com.yunke.home.data.ALRepository.v(v6_2, ((com.yunke.home.model.response.ALDigitalEmployee) v7_5.next()), 0, 1, 0));
        }
        return v0_2;
    }
}
