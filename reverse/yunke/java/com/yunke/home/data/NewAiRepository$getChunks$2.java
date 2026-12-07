package com.yunke.home.data;
final class NewAiRepository$getChunks$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $datasetId;
    final synthetic String $documentId;
    final synthetic int $limit;
    final synthetic int $offset;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$getChunks$2(com.yunke.home.data.NewAiRepository p1, String p2, String p3, int p4, int p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$datasetId = p2;
        this.$documentId = p3;
        this.$limit = p4;
        this.$offset = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.data.NewAiRepository$getChunks$2(this.this$0, this.$datasetId, this.$documentId, this.$limit, this.$offset, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.NewAiRepository$getChunks$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p11);
            com.yunke.home.data.NewAiRepository$getChunks$2$response$1 v3_0 = new com.yunke.home.data.NewAiRepository$getChunks$2$response$1(this.this$0, this.$datasetId, this.$documentId, this.$limit, this.$offset, 0);
            this.label = 1;
            p11 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v3_0, this, 1, 0);
            if (p11 == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
                java.util.List v10_1 = new IllegalStateException;
                v10_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_1;
            } else {
                kotlin.e.b(p11);
            }
        }
        return ((com.yunke.home.model.response.ChunksResponse) p11).getDocument_chunks();
    }
}
