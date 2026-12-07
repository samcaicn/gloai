package com.yunke.home.ui.newai.dataset;
final class KnowledgeBaseDetailViewModel$refreshDocumentList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $datasetId;
    int label;
    final synthetic com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel this$0;

    public KnowledgeBaseDetailViewModel$refreshDocumentList$1(com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$datasetId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel$refreshDocumentList$1(this.this$0, this.$datasetId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel$refreshDocumentList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p5);
                androidx.lifecycle.MutableLiveData v5_9 = com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel.a(this.this$0);
                com.android.lib.base.data.Resource$Companion v1_0 = this.$datasetId;
                this.label = 1;
                p5 = v5_9.n(v1_0, 50, 0, this);
                if (p5 != v0_0) {
                    if (((java.util.List) p5).isEmpty()) {
                        com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                    } else {
                        com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) p5)));
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v5_6) {
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.f(v5_6, "刷新文档列表失败", v2_1);
            com.yunke.home.ui.newai.dataset.KnowledgeBaseDetailViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v5_6));
        }
        return kotlin.l.a;
    }
}
