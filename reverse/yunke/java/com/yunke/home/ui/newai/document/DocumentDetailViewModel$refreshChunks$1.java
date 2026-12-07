package com.yunke.home.ui.newai.document;
final class DocumentDetailViewModel$refreshChunks$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $datasetId;
    final synthetic String $documentId;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.newai.document.DocumentDetailViewModel this$0;

    public DocumentDetailViewModel$refreshChunks$1(com.yunke.home.ui.newai.document.DocumentDetailViewModel p1, String p2, String p3, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$datasetId = p2;
        this.$documentId = p3;
        this.$pageSize = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.newai.document.DocumentDetailViewModel$refreshChunks$1(this.this$0, this.$datasetId, this.$documentId, this.$pageSize, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.document.DocumentDetailViewModel$refreshChunks$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        boolean v8;
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p10);
            try {
                com.yunke.home.data.NewAiRepository v3 = com.yunke.home.ui.newai.document.DocumentDetailViewModel.a(this.this$0);
                String v4 = this.$datasetId;
                String v5 = this.$documentId;
                int v6 = this.$pageSize;
                this.label = 1;
                v8 = this;
            } catch (com.android.lib.base.data.Resource$Companion v0_1) {
                v8 = this;
                com.android.lib.base.data.Resource$Companion v10_2 = v0_1;
                com.android.lib.base.data.Resource$Companion v0_5 = new Object[0];
                timber.log.Timber.a.f(v10_2, "刷新切片列表失败", v0_5);
                com.yunke.home.ui.newai.document.DocumentDetailViewModel.b(v8.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v10_2));
            }
            p10 = v3.k(v4, v5, v6, 0, this);
            if (p10 != v0_0) {
                if (((java.util.List) p10).isEmpty()) {
                    com.yunke.home.ui.newai.document.DocumentDetailViewModel.b(v8.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                } else {
                    com.yunke.home.ui.newai.document.DocumentDetailViewModel.b(v8.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) p10)));
                }
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v9_1 = new IllegalStateException;
                v9_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_1;
            } else {
                try {
                    kotlin.e.b(p10);
                    v8 = this;
                } catch (com.android.lib.base.data.Resource$Companion v0_2) {
                    v10_2 = v0_2;
                    v8 = this;
                }
            }
        }
        return kotlin.l.a;
    }
}
