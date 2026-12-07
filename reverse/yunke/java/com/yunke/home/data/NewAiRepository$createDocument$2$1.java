package com.yunke.home.data;
final class NewAiRepository$createDocument$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $contentType;
    final synthetic String $datasetId;
    final synthetic java.util.List $tags;
    final synthetic String $title;
    final synthetic boolean $toVector;
    final synthetic String $url;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$createDocument$2$1(com.yunke.home.data.NewAiRepository p1, String p2, String p3, boolean p4, java.util.List p5, String p6, String p7, kotlin.coroutines.c p8)
    {
        this.this$0 = p1;
        this.$datasetId = p2;
        this.$title = p3;
        this.$toVector = p4;
        this.$tags = p5;
        this.$url = p6;
        this.$contentType = p7;
        super(1, p8);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p10)
    {
        return new com.yunke.home.data.NewAiRepository$createDocument$2$1(this.this$0, this.$datasetId, this.$title, this.$toVector, this.$tags, this.$url, this.$contentType, p10);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.NewAiRepository$createDocument$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.NewAiRepository v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p12);
            String v12_3 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            com.yunke.home.model.request.AddDocumentRequest v3_0 = new com.yunke.home.model.request.AddDocumentRequest(this.$datasetId, com.yunke.home.data.NewAiRepository.a(this.this$0), this.$title, this.$toVector, this.$tags, this.$url, this.$contentType);
            this.label = 1;
            IllegalStateException v11_1 = v12_3.c(v3_0, this);
            if (v11_1 != v0) {
                return v11_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v11_2 = new IllegalStateException;
                v11_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_2;
            } else {
                kotlin.e.b(p12);
                return p12;
            }
        }
    }
}
