package com.yunke.home.data;
final class NewAiRepository$createDocument$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $contentType;
    final synthetic String $datasetId;
    final synthetic java.util.List $tags;
    final synthetic String $title;
    final synthetic boolean $toVector;
    final synthetic String $url;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$createDocument$2(com.yunke.home.data.NewAiRepository p1, String p2, String p3, boolean p4, java.util.List p5, String p6, String p7, kotlin.coroutines.c p8)
    {
        this.this$0 = p1;
        this.$datasetId = p2;
        this.$title = p3;
        this.$toVector = p4;
        this.$tags = p5;
        this.$url = p6;
        this.$contentType = p7;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.c create(Object p10, kotlin.coroutines.c p11)
    {
        return new com.yunke.home.data.NewAiRepository$createDocument$2(this.this$0, this.$datasetId, this.$title, this.$toVector, this.$tags, this.$url, this.$contentType, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.NewAiRepository$createDocument$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p13);
            com.yunke.home.data.NewAiRepository$createDocument$2$1 v3_0 = new com.yunke.home.data.NewAiRepository$createDocument$2$1(this.this$0, this.$datasetId, this.$title, this.$toVector, this.$tags, this.$url, this.$contentType, 0);
            this.label = 1;
            IllegalStateException v12_1 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v3_0, this, 1, 0);
            if (v12_1 != v0) {
                return v12_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v12_2 = new IllegalStateException;
                v12_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v12_2;
            } else {
                kotlin.e.b(p13);
                return p13;
            }
        }
    }
}
