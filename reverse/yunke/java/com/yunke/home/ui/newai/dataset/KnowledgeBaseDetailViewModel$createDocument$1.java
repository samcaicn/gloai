package com.yunke.home.ui.newai.dataset;
final class KnowledgeBaseDetailViewModel$createDocument$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $contentType;
    final synthetic String $datasetId;
    final synthetic java.util.List $tags;
    final synthetic String $title;
    final synthetic boolean $toVector;
    final synthetic String $url;
    int label;
    final synthetic com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel this$0;

    public KnowledgeBaseDetailViewModel$createDocument$1(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel p1, String p2, String p3, java.util.List p4, String p5, boolean p6, String p7, kotlin.coroutines.c p8)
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
        return new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel$createDocument$1(this.this$0, this.$datasetId, this.$title, this.$tags, this.$url, this.$toVector, this.$contentType, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel$createDocument$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        androidx.lifecycle.MutableLiveData v10;
        Exception v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p12);
            try {
                com.yunke.home.data.NewAiRepository v3 = com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel.a(this.this$0);
                String v4 = this.$datasetId;
                String v5 = this.$title;
                java.util.List v6 = this.$tags;
                String v7 = this.$url;
                boolean v8 = this.$toVector;
                String v9 = this.$contentType;
                this.label = 1;
                v10 = this;
                try {
                    p12 = v3.g(v4, v5, v6, v7, v8, v9, this);
                } catch (Exception v0_1) {
                    com.android.lib.base.data.Resource$Companion v12_1 = v0_1;
                    Exception v0_4 = new Object[0];
                    timber.log.Timber.a.f(v12_1, "创建文档失败", v0_4);
                    com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel.b(v10.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v12_1));
                }
                if (p12 != v0_0) {
                    com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel.b(v10.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((com.yunke.home.model.response.Document) p12)));
                } else {
                    return v0_0;
                }
            } catch (Exception v0_1) {
                v10 = this;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v11_1 = new IllegalStateException;
                v11_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_1;
            } else {
                try {
                    kotlin.e.b(p12);
                    v10 = this;
                } catch (Exception v0_2) {
                    v12_1 = v0_2;
                    v10 = this;
                }
            }
        }
        return kotlin.l.a;
    }
}
