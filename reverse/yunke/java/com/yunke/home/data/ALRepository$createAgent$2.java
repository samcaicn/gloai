package com.yunke.home.data;
final class ALRepository$createAgent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.request.CreateAgentRequest $request;
    Object L$0;
    int label;
    final synthetic com.yunke.home.data.ALRepository this$0;

    public ALRepository$createAgent$2(com.yunke.home.data.ALRepository p1, com.yunke.home.model.request.CreateAgentRequest p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$request = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.ALRepository$createAgent$2(this.this$0, this.$request, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.ALRepository$createAgent$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_1;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p6);
            com.yunke.home.model.response.ALDigitalEmployee v6_3 = this.this$0;
            Object v1_0 = new com.yunke.home.data.ALRepository$createAgent$2$1(v6_3, this.$request, 0);
            this.L$0 = v6_3;
            this.label = 1;
            Object v1_1 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v1_0, this, 1, 0);
            if (v1_1 != v0_0) {
                v0_1 = v6_3;
                p6 = v1_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                com.yunke.home.model.response.Agent v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                v0_1 = ((com.yunke.home.data.ALRepository) this.L$0);
                kotlin.e.b(p6);
            }
        }
        return com.yunke.home.data.ALRepository.d(v0_1, ((com.yunke.home.model.response.ALDigitalEmployee) p6), this.$request);
    }
}
