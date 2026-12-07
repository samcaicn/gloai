package com.yunke.home.data;
final class NewAiRepository$deleteAgent$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $agentId;
    final synthetic int $type;
    final synthetic String $userId;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$deleteAgent$2$1(com.yunke.home.data.NewAiRepository p1, String p2, int p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$agentId = p2;
        this.$type = p3;
        this.$userId = p4;
        super(1, p5);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p7)
    {
        return new com.yunke.home.data.NewAiRepository$deleteAgent$2$1(this.this$0, this.$agentId, this.$type, this.$userId, p7);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.NewAiRepository$deleteAgent$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p6);
            String v6_3 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            String v1_1 = this.$agentId;
            int v3 = this.$type;
            String v4 = this.$userId;
            this.label = 1;
            IllegalStateException v5_1 = v6_3.h(v1_1, v3, v4, this);
            if (v5_1 != v0) {
                return v5_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                IllegalStateException v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
                return p6;
            }
        }
    }
}
