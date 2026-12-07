package com.yunke.home.data;
final class ALRepository$getDocumentList$2$response$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $datasetId;
    final synthetic int $limit;
    final synthetic int $pageNum;
    int label;
    final synthetic com.yunke.home.data.ALRepository this$0;

    public ALRepository$getDocumentList$2$response$1(com.yunke.home.data.ALRepository p1, String p2, int p3, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$datasetId = p2;
        this.$pageNum = p3;
        this.$limit = p4;
        super(1, p5);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p7)
    {
        return new com.yunke.home.data.ALRepository$getDocumentList$2$response$1(this.this$0, this.$datasetId, this.$pageNum, this.$limit, p7);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.ALRepository$getDocumentList$2$response$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p11);
            String v11_3 = com.yunke.home.data.ALRepository.a(this.this$0);
            com.yunke.home.model.request.ALBailianDocumentListRequest v3_0 = new com.yunke.home.model.request.ALBailianDocumentListRequest(this.$datasetId, this.$pageNum, this.$limit, 0, 8, 0);
            this.label = 1;
            IllegalStateException v10_1 = v11_3.c(v3_0, this);
            if (v10_1 != v0) {
                return v10_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v10_2 = new IllegalStateException;
                v10_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_2;
            } else {
                kotlin.e.b(p11);
                return p11;
            }
        }
    }
}
