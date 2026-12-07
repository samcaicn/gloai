package com.yunke.home.data;
final class NewAiRepository$getDocumentList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $datasetId;
    final synthetic int $limit;
    final synthetic int $offset;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$getDocumentList$2(com.yunke.home.data.NewAiRepository p1, String p2, int p3, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$datasetId = p2;
        this.$limit = p3;
        this.$offset = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.data.NewAiRepository$getDocumentList$2(this.this$0, this.$datasetId, this.$limit, this.$offset, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.NewAiRepository$getDocumentList$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p10);
            com.yunke.home.data.NewAiRepository$getDocumentList$2$response$1 v3_0 = new com.yunke.home.data.NewAiRepository$getDocumentList$2$response$1(this.this$0, this.$datasetId, this.$limit, this.$offset, 0);
            this.label = 1;
            p10 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v3_0, this, 1, 0);
            if (p10 == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
                java.util.List v9_1 = new IllegalStateException;
                v9_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_1;
            } else {
                kotlin.e.b(p10);
            }
        }
        return ((com.yunke.home.model.response.DocumentListResponse) p10).getDocuments();
    }
}
