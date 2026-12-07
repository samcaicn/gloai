package com.yunke.home.ui.newai.document;
final class CreateDocumentViewModel$createDocument$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $contentType;
    final synthetic String $datasetId;
    final synthetic java.util.List $tags;
    final synthetic String $title;
    final synthetic boolean $toVector;
    final synthetic String $url;
    int label;
    final synthetic com.yunke.home.ui.newai.document.CreateDocumentViewModel this$0;

    public CreateDocumentViewModel$createDocument$1(com.yunke.home.ui.newai.document.CreateDocumentViewModel p1, String p2, String p3, java.util.List p4, String p5, boolean p6, String p7, kotlin.coroutines.c p8)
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
        return new com.yunke.home.ui.newai.document.CreateDocumentViewModel$createDocument$1(this.this$0, this.$datasetId, this.$title, this.$tags, this.$url, this.$toVector, this.$contentType, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.document.CreateDocumentViewModel$createDocument$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p13);
                com.yunke.home.ui.newai.document.CreateDocumentViewModel$createDocument$1$1 v3_0 = new com.yunke.home.ui.newai.document.CreateDocumentViewModel$createDocument$1$1(this.this$0, this.$datasetId, this.$title, this.$tags, this.$url, this.$toVector, this.$contentType, 0);
                this.label = 1;
                if (kotlinx.coroutines.TimeoutKt.c(2000, v3_0, this) != v0_0) {
                    com.yunke.home.ui.newai.document.CreateDocumentViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v12_1 = new IllegalStateException;
                    v12_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_1;
                } else {
                    kotlin.e.b(p13);
                }
            }
        } catch (com.android.lib.base.data.Resource$Companion v0_1) {
            com.android.lib.base.data.Resource v13_3 = v0_1;
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.t(v13_3, "创建文档失败", v1_2);
            com.yunke.home.ui.newai.document.CreateDocumentViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v13_3));
        }
        return kotlin.l.a;
    }
}
