package com.yunke.home.data;
final class ALRepository$updateAgent$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic long $employeeId;
    final synthetic com.yunke.home.model.request.CreateAgentRequest $request;
    int label;
    final synthetic com.yunke.home.data.ALRepository this$0;

    public ALRepository$updateAgent$2$1(com.yunke.home.data.ALRepository p1, com.yunke.home.model.request.CreateAgentRequest p2, long p3, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$request = p2;
        this.$employeeId = p3;
        super(1, p5);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p7)
    {
        return new com.yunke.home.data.ALRepository$updateAgent$2$1(this.this$0, this.$request, this.$employeeId, p7);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.ALRepository$updateAgent$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.request.ALDigitalEmployeeSaveRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            String v7_3 = com.yunke.home.data.ALRepository.a(this.this$0);
            com.yunke.home.model.request.ALDigitalEmployeeSaveRequest v1_0 = com.yunke.home.data.ALRepository.b(this.this$0, this.$request, d4.a.d(this.$employeeId));
            this.label = 1;
            IllegalStateException v6_1 = v7_3.i(v1_0, this);
            if (v6_1 != v0) {
                return v6_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
                return p7;
            }
        }
    }
}
