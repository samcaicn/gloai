package com.yunke.home.ui.alai.document;
final class ALCreateDocumentFragment$handleFileSelected$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.net.Uri $uri;
    int label;
    final synthetic com.yunke.home.ui.alai.document.ALCreateDocumentFragment this$0;

    public ALCreateDocumentFragment$handleFileSelected$1(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p1, android.net.Uri p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$uri = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$handleFileSelected$1(this.this$0, this.$uri, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.alai.document.ALCreateDocumentFragment$handleFileSelected$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        android.widget.TextView v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p4);
            String v4_5 = this.this$0;
            int v1_4 = this.$uri;
            this.label = 1;
            p4 = com.yunke.home.ui.alai.document.ALCreateDocumentFragment.C(v4_5, v1_4, this);
            if (p4 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        if (((java.io.File) p4) != null) {
            com.yunke.home.ui.alai.document.ALCreateDocumentFragment.G(this.this$0, ((java.io.File) p4).getAbsolutePath());
            com.yunke.home.ui.alai.document.ALCreateDocumentFragment.F(this.this$0, ((java.io.File) p4).getName());
            ((com.yunke.home.databinding.FragmentCreateDocumentAlBinding) this.this$0.getVb()).tvFileName.setVisibility(0);
            ((com.yunke.home.databinding.FragmentCreateDocumentAlBinding) this.this$0.getVb()).tvFileName.setText(((java.io.File) p4).getName());
            return kotlin.l.a;
        } else {
            kotlin.l v3_8 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v3_8, "无法读取该文件，请重试");
            return kotlin.l.a;
        }
    }
}
