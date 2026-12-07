package com.yunke.home.data;
final class ALRepository$getDocumentList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $datasetId;
    final synthetic int $limit;
    final synthetic int $offset;
    int label;
    final synthetic com.yunke.home.data.ALRepository this$0;

    public ALRepository$getDocumentList$2(int p1, int p2, com.yunke.home.data.ALRepository p3, String p4, kotlin.coroutines.c p5)
    {
        this.$offset = p1;
        this.$limit = p2;
        this.this$0 = p3;
        this.$datasetId = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.data.ALRepository$getDocumentList$2(this.$offset, this.$limit, this.this$0, this.$datasetId, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.ALRepository$getDocumentList$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        com.yunke.home.data.ALRepository v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.ArrayList v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p10);
            int v7 = this.$limit;
            com.yunke.home.data.ALRepository$getDocumentList$2$response$1 v3_1 = new com.yunke.home.data.ALRepository$getDocumentList$2$response$1(this.this$0, this.$datasetId, ((this.$offset / v7) + 1), v7, 0);
            this.label = 1;
            p10 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v3_1, this, 1, 0);
            if (p10 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                String v9_1 = new IllegalStateException;
                v9_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_1;
            } else {
                kotlin.e.b(p10);
            }
        }
        java.util.Iterator v10_4 = ((com.yunke.home.model.response.ALBailianDocumentListResponse) p10).getDocuments();
        if (v10_4 == null) {
            v10_4 = kotlin.collections.o.j();
        }
        com.yunke.home.data.ALRepository v0_1 = this.this$0;
        String v9_2 = this.$datasetId;
        java.util.ArrayList v1_2 = new java.util.ArrayList(kotlin.collections.p.t(v10_4, 10));
        java.util.Iterator v10_5 = v10_4.iterator();
        while (v10_5.hasNext()) {
            v1_2.add(com.yunke.home.data.ALRepository.f(v0_1, ((com.yunke.home.model.response.ALBailianDocument) v10_5.next()), v9_2));
        }
        return v1_2;
    }
}
