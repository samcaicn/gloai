package com.yunke.home.data;
final class NewAiRepository$updateAgent$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $agentId;
    final synthetic com.yunke.home.model.request.CreateAgentRequest $request;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$updateAgent$2$1(com.yunke.home.data.NewAiRepository p1, com.yunke.home.model.request.CreateAgentRequest p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$request = p2;
        this.$agentId = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.NewAiRepository$updateAgent$2$1(this.this$0, this.$request, this.$agentId, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.NewAiRepository$updateAgent$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p12);
            com.yunke.home.data.k v3 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            String v6 = this.$request.getUser_id();
            String v4 = this.$agentId;
            com.yunke.home.model.request.CreateAgentRequest v7 = this.$request;
            this.label = 1;
            IllegalStateException v11_1 = com.yunke.home.data.k$a.c(v3, v4, 0, v6, v7, this, 2, 0);
            if (v11_1 != v0) {
                return v11_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v11_2 = new IllegalStateException;
                v11_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_2;
            } else {
                kotlin.e.b(p12);
                return p12;
            }
        }
    }
}
