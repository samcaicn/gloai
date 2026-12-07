package com.yunke.home.data;
final class ALRepository$updateAgent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $agentId;
    final synthetic long $employeeId;
    final synthetic com.yunke.home.model.request.CreateAgentRequest $request;
    int label;
    final synthetic com.yunke.home.data.ALRepository this$0;

    public ALRepository$updateAgent$2(com.yunke.home.data.ALRepository p1, com.yunke.home.model.request.CreateAgentRequest p2, String p3, long p4, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$request = p2;
        this.$agentId = p3;
        this.$employeeId = p4;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.data.ALRepository$updateAgent$2(this.this$0, this.$request, this.$agentId, this.$employeeId, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.ALRepository$updateAgent$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        com.yunke.home.model.request.CreateAgentRequest v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p10);
            com.yunke.home.data.ALRepository$updateAgent$2$1 v3_0 = new com.yunke.home.data.ALRepository$updateAgent$2$1(this.this$0, this.$request, this.$employeeId, 0);
            this.label = 1;
            if (com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v3_0, this, 1, 0) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                com.yunke.home.model.response.Agent v9_1 = new IllegalStateException;
                v9_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_1;
            } else {
                kotlin.e.b(p10);
            }
        }
        return com.yunke.home.data.ALRepository.c(this.this$0, this.$request, this.$agentId);
    }
}
