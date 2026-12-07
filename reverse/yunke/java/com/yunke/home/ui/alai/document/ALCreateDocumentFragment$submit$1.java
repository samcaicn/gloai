package com.yunke.home.ui.alai.document;
final class ALCreateDocumentFragment$submit$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $contentType;
    final synthetic com.yunke.home.model.response.Dataset $currentDataset;
    final synthetic String $docTitle;
    final synthetic String $path;
    int label;
    final synthetic com.yunke.home.ui.alai.document.ALCreateDocumentFragment this$0;

    public ALCreateDocumentFragment$submit$1(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p1, com.yunke.home.model.response.Dataset p2, String p3, String p4, String p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$currentDataset = p2;
        this.$docTitle = p3;
        this.$contentType = p4;
        this.$path = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$submit$1(this.this$0, this.$currentDataset, this.$docTitle, this.$contentType, this.$path, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.alai.document.ALCreateDocumentFragment$submit$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.yunke.home.ui.alai.document.ALCreateDocumentViewModel v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p6);
                this.this$0.showLoadingDialog("上传文件中...", 1);
                String v6_1 = kotlinx.coroutines.x0.b();
                String v1_1 = new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$submit$1$objectKey$1(this.$path, 0);
                this.label = 1;
                p6 = kotlinx.coroutines.g.e(v6_1, v1_1, this);
                if (p6 != v0_0) {
                    if ((((String) p6) == null) || (kotlin.text.StringsKt__StringsKt.W(((String) p6)))) {
                        throw new IllegalStateException("empty object key");
                    } else {
                        com.yunke.home.ui.alai.document.ALCreateDocumentViewModel v0_4 = new StringBuilder();
                        v0_4.append("https://yk-livem-cdn.yunkecn.com/");
                        v0_4.append(((String) p6));
                        com.yunke.home.ui.alai.document.ALCreateDocumentFragment.E(this.this$0).c(this.$currentDataset.getId(), this.$docTitle, v0_4.toString(), this.$contentType);
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (Exception) {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.alai.document.ALCreateDocumentFragment.H(this.this$0, 0);
            ((com.yunke.home.databinding.FragmentCreateDocumentAlBinding) this.this$0.getVb()).slBtn.setEnabled(1);
            kotlin.l v5_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v5_3, "上传失败，请重试");
        }
        return kotlin.l.a;
    }
}
