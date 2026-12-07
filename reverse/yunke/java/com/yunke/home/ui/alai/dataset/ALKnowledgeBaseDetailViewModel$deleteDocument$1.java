package com.yunke.home.ui.alai.dataset;
final class ALKnowledgeBaseDetailViewModel$deleteDocument$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $datasetId;
    final synthetic com.yunke.home.model.response.Document $document;
    int label;
    final synthetic com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel this$0;

    public ALKnowledgeBaseDetailViewModel$deleteDocument$1(com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel p1, com.yunke.home.model.response.Document p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$document = p2;
        this.$datasetId = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel$deleteDocument$1(this.this$0, this.$document, this.$datasetId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel$deleteDocument$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.android.lib.base.data.Resource v6_1;
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p6);
            com.android.lib.base.data.Resource v6_7 = com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel.a(this.this$0);
            Object[] v1_4 = this.$document;
            this.label = 1;
            v6_1 = v6_7.l(v1_4, this);
            if (v6_1 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
                v6_1 = ((kotlin.Result) p6).unbox-impl();
            }
        }
        com.android.lib.base.data.Resource$Companion v0_1 = this.this$0;
        Object[] v1_1 = this.$datasetId;
        if (kotlin.Result.isSuccess-impl(v6_1)) {
            com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel.b(v0_1).setValue(com.android.lib.base.data.Resource.Companion.success(kotlin.l.a));
            v0_1.h(v1_1);
        }
        kotlin.l v5_2 = this.this$0;
        com.android.lib.base.data.Resource v6_4 = kotlin.Result.exceptionOrNull-impl(v6_1);
        if (v6_4 != null) {
            Object[] v1_3 = new Object[0];
            timber.log.Timber.a.f(v6_4, "删除AL知识库文件失败", v1_3);
            com.yunke.home.ui.alai.dataset.ALKnowledgeBaseDetailViewModel.b(v5_2).setValue(com.android.lib.base.data.Resource.Companion.error(v6_4));
        }
        return kotlin.l.a;
    }
}
