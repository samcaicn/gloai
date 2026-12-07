package com.yunke.home.data;
final class ALRepository$createDocument$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $contentType;
    final synthetic String $datasetId;
    final synthetic String $title;
    final synthetic String $url;
    int label;
    final synthetic com.yunke.home.data.ALRepository this$0;

    public ALRepository$createDocument$2(String p1, String p2, String p3, String p4, com.yunke.home.data.ALRepository p5, kotlin.coroutines.c p6)
    {
        this.$url = p1;
        this.$contentType = p2;
        this.$datasetId = p3;
        this.$title = p4;
        this.this$0 = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.data.ALRepository$createDocument$2(this.$url, this.$contentType, this.$datasetId, this.$title, this.this$0, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.ALRepository$createDocument$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        com.yunke.home.model.response.Document v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p11);
            String v11_1 = new com.yunke.home.data.ALRepository$createDocument$2$response$1(this.this$0, this.$datasetId, this.$url, 0);
            this.label = 1;
            p11 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v11_1, this, 1, 0);
            if (p11 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                IllegalStateException v10_1 = new IllegalStateException;
                v10_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_1;
            } else {
                kotlin.e.b(p11);
            }
        }
        String v11_4 = ((com.yunke.home.model.response.ALBailianAddDocumentsResponse) p11).getJobId();
        if (v11_4 == null) {
            v11_4 = this.$url;
        }
        return new com.yunke.home.model.response.Document(v11_4, this.$contentType, this.$datasetId, this.$title, "PROCESSING", this.$url, "", "", kotlin.collections.o.j());
    }
}
