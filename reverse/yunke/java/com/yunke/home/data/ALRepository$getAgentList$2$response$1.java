package com.yunke.home.data;
final class ALRepository$getAgentList$2$response$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic int $limit;
    final synthetic int $pageNum;
    int label;
    final synthetic com.yunke.home.data.ALRepository this$0;

    public ALRepository$getAgentList$2$response$1(com.yunke.home.data.ALRepository p1, int p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$limit = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.ALRepository$getAgentList$2$response$1(this.this$0, this.$pageNum, this.$limit, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.ALRepository$getAgentList$2$response$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p10);
            String v10_3 = com.yunke.home.data.ALRepository.a(this.this$0);
            com.yunke.home.model.request.ALDigitalEmployeeListRequest v3_0 = new com.yunke.home.model.request.ALDigitalEmployeeListRequest(this.$pageNum, this.$limit, 0, 4, 0);
            this.label = 1;
            IllegalStateException v9_1 = v10_3.k(v3_0, this);
            if (v9_1 != v0) {
                return v9_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v9_2 = new IllegalStateException;
                v9_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_2;
            } else {
                kotlin.e.b(p10);
                return p10;
            }
        }
    }
}
