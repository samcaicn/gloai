package com.yunke.home.data;
final class NewAiRepository$getDocumentList$2$response$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $datasetId;
    final synthetic int $limit;
    final synthetic int $offset;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$getDocumentList$2$response$1(com.yunke.home.data.NewAiRepository p1, String p2, int p3, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$datasetId = p2;
        this.$limit = p3;
        this.$offset = p4;
        super(1, p5);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p7)
    {
        return new com.yunke.home.data.NewAiRepository$getDocumentList$2$response$1(this.this$0, this.$datasetId, this.$limit, this.$offset, p7);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.NewAiRepository$getDocumentList$2$response$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.request.GetDocumentListRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p8);
            String v8_3 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            com.yunke.home.model.request.GetDocumentListRequest v1_0 = new com.yunke.home.model.request.GetDocumentListRequest(com.yunke.home.data.NewAiRepository.a(this.this$0), this.$datasetId, this.$limit, this.$offset);
            this.label = 1;
            IllegalStateException v7_1 = v8_3.f(v1_0, this);
            if (v7_1 != v0) {
                return v7_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v7_2 = new IllegalStateException;
                v7_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_2;
            } else {
                kotlin.e.b(p8);
                return p8;
            }
        }
    }
}
