package com.yunke.home.ui.newai.document;
final class CreateDocumentViewModel$createDocument$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $contentType;
    final synthetic String $datasetId;
    final synthetic java.util.List $tags;
    final synthetic String $title;
    final synthetic boolean $toVector;
    final synthetic String $url;
    int label;
    final synthetic com.yunke.home.ui.newai.document.CreateDocumentViewModel this$0;

    public CreateDocumentViewModel$createDocument$1$1(com.yunke.home.ui.newai.document.CreateDocumentViewModel p1, String p2, String p3, java.util.List p4, String p5, boolean p6, String p7, kotlin.coroutines.c p8)
    {
        this.this$0 = p1;
        this.$datasetId = p2;
        this.$title = p3;
        this.$tags = p4;
        this.$url = p5;
        this.$toVector = p6;
        this.$contentType = p7;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.c create(Object p10, kotlin.coroutines.c p11)
    {
        return new com.yunke.home.ui.newai.document.CreateDocumentViewModel$createDocument$1$1(this.this$0, this.$datasetId, this.$title, this.$tags, this.$url, this.$toVector, this.$contentType, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.document.CreateDocumentViewModel$createDocument$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p12);
            com.yunke.home.data.NewAiRepository v3 = com.yunke.home.ui.newai.document.CreateDocumentViewModel.a(this.this$0);
            String v4 = this.$datasetId;
            String v5 = this.$title;
            java.util.List v6 = this.$tags;
            String v7 = this.$url;
            boolean v8 = this.$toVector;
            String v9 = this.$contentType;
            this.label = 1;
            IllegalStateException v11_1 = v3.g(v4, v5, v6, v7, v8, v9, this);
            if (v11_1 != v0) {
                return v11_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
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
