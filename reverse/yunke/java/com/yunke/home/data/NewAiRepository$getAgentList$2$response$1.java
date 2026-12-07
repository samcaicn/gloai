package com.yunke.home.data;
final class NewAiRepository$getAgentList$2$response$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic int $limit;
    final synthetic int $offset;
    final synthetic int $type;
    final synthetic String $userId;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$getAgentList$2$response$1(com.yunke.home.data.NewAiRepository p1, int p2, int p3, int p4, String p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$type = p2;
        this.$offset = p3;
        this.$limit = p4;
        this.$userId = p5;
        super(1, p6);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p8)
    {
        return new com.yunke.home.data.NewAiRepository$getAgentList$2$response$1(this.this$0, this.$type, this.$offset, this.$limit, this.$userId, p8);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.NewAiRepository$getAgentList$2$response$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p13);
            com.yunke.home.data.k v3 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            int v5 = this.$type;
            int v6 = this.$offset;
            int v7 = this.$limit;
            String v8 = this.$userId;
            this.label = 1;
            IllegalStateException v12_1 = com.yunke.home.data.k$a.a(v3, 0, v5, v6, v7, v8, this, 1, 0);
            if (v12_1 != v0) {
                return v12_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v12_2 = new IllegalStateException;
                v12_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v12_2;
            } else {
                kotlin.e.b(p13);
                return p13;
            }
        }
    }
}
