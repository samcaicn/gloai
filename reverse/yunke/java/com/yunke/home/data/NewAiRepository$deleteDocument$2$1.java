package com.yunke.home.data;
final class NewAiRepository$deleteDocument$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic com.yunke.home.model.response.Document $document;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$deleteDocument$2$1(com.yunke.home.data.NewAiRepository p1, com.yunke.home.model.response.Document p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$document = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.NewAiRepository$deleteDocument$2$1(this.this$0, this.$document, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.NewAiRepository$deleteDocument$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            String v7_3 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            com.yunke.home.model.request.DeleteDocumentRequest v5_1 = new com.yunke.home.model.request.DeleteDocumentRequest(this.$document.getDataset_id(), com.yunke.home.data.NewAiRepository.a(this.this$0), this.$document.getId());
            this.label = 1;
            IllegalStateException v6_1 = v7_3.j(v5_1, this);
            if (v6_1 != v0) {
                return v6_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
                return p7;
            }
        }
    }
}
