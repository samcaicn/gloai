package com.yunke.home.data;
final class NewAiRepository$getDatasets$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic int $limit;
    final synthetic int $offset;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$getDatasets$2$1(com.yunke.home.data.NewAiRepository p1, int p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$limit = p2;
        this.$offset = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.NewAiRepository$getDatasets$2$1(this.this$0, this.$limit, this.$offset, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.NewAiRepository$getDatasets$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.NewAiRepository v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p11);
            String v11_3 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            com.yunke.home.model.request.GetDatasetListRequest v3_0 = new com.yunke.home.model.request.GetDatasetListRequest(com.yunke.home.data.NewAiRepository.a(this.this$0), 0, this.$limit, this.$offset, 2, 0);
            this.label = 1;
            IllegalStateException v10_1 = v11_3.d(v3_0, this);
            if (v10_1 != v0) {
                return v10_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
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
