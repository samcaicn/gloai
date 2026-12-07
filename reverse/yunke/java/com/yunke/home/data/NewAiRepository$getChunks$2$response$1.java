package com.yunke.home.data;
final class NewAiRepository$getChunks$2$response$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $datasetId;
    final synthetic String $documentId;
    final synthetic int $limit;
    final synthetic int $offset;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$getChunks$2$response$1(com.yunke.home.data.NewAiRepository p1, String p2, String p3, int p4, int p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$datasetId = p2;
        this.$documentId = p3;
        this.$limit = p4;
        this.$offset = p5;
        super(1, p6);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p8)
    {
        return new com.yunke.home.data.NewAiRepository$getChunks$2$response$1(this.this$0, this.$datasetId, this.$documentId, this.$limit, this.$offset, p8);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.NewAiRepository$getChunks$2$response$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.NewAiRepository v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p10);
            String v10_3 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            com.yunke.home.model.request.GetChunksRequest v3_0 = new com.yunke.home.model.request.GetChunksRequest(this.$datasetId, com.yunke.home.data.NewAiRepository.a(this.this$0), this.$documentId, this.$limit, this.$offset);
            this.label = 1;
            IllegalStateException v9_1 = v10_3.q(v3_0, this);
            if (v9_1 != v0) {
                return v9_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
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
