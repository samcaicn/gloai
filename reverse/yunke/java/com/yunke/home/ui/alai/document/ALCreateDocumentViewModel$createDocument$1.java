package com.yunke.home.ui.alai.document;
final class ALCreateDocumentViewModel$createDocument$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $contentType;
    final synthetic String $datasetId;
    final synthetic String $title;
    final synthetic String $url;
    int label;
    final synthetic com.yunke.home.ui.alai.document.ALCreateDocumentViewModel this$0;

    public ALCreateDocumentViewModel$createDocument$1(com.yunke.home.ui.alai.document.ALCreateDocumentViewModel p1, String p2, String p3, String p4, String p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$datasetId = p2;
        this.$title = p3;
        this.$url = p4;
        this.$contentType = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.ui.alai.document.ALCreateDocumentViewModel$createDocument$1(this.this$0, this.$datasetId, this.$title, this.$url, this.$contentType, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.alai.document.ALCreateDocumentViewModel$createDocument$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        androidx.lifecycle.MutableLiveData v8;
        Exception v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p10);
            try {
                com.yunke.home.data.ALRepository v3 = com.yunke.home.ui.alai.document.ALCreateDocumentViewModel.a(this.this$0);
                String v4 = this.$datasetId;
                String v5 = this.$title;
                String v6 = this.$url;
                String v7 = this.$contentType;
                this.label = 1;
                v8 = this;
                try {
                    if (v3.i(v4, v5, v6, v7, this) != v0_0) {
                        com.yunke.home.ui.alai.document.ALCreateDocumentViewModel.b(v8.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
                    } else {
                        return v0_0;
                    }
                } catch (Exception v0_1) {
                    com.android.lib.base.data.Resource$Companion v10_1 = v0_1;
                    Exception v0_4 = new Object[0];
                    timber.log.Timber.a.t(v10_1, "创建AL文档失败", v0_4);
                    com.yunke.home.ui.alai.document.ALCreateDocumentViewModel.b(v8.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v10_1));
                }
            } catch (Exception v0_1) {
                v8 = this;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v9_2 = new IllegalStateException;
                v9_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_2;
            } else {
                try {
                    kotlin.e.b(p10);
                    v8 = this;
                } catch (Exception v0_2) {
                    v10_1 = v0_2;
                    v8 = this;
                }
            }
        }
        return kotlin.l.a;
    }
}
