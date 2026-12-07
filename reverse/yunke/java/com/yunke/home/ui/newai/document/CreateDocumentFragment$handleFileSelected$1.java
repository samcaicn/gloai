package com.yunke.home.ui.newai.document;
final class CreateDocumentFragment$handleFileSelected$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.net.Uri $uri;
    int label;
    final synthetic com.yunke.home.ui.newai.document.CreateDocumentFragment this$0;

    public CreateDocumentFragment$handleFileSelected$1(com.yunke.home.ui.newai.document.CreateDocumentFragment p1, android.net.Uri p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$uri = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.newai.document.CreateDocumentFragment$handleFileSelected$1(this.this$0, this.$uri, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.document.CreateDocumentFragment$handleFileSelected$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        android.widget.TextView v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p8);
                String v8_8 = this.this$0;
                android.widget.TextView v1_0 = this.$uri;
                this.label = 1;
                p8 = com.yunke.home.ui.newai.document.CreateDocumentFragment.D(v8_8, v1_0, this);
                if (p8 != v0_0) {
                    String v0_2 = ((String) ((kotlin.Pair) p8).component1());
                    String v8_4 = ((String) ((kotlin.Pair) p8).component2());
                    if (v0_2 == null) {
                        String v0_4 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v0_4, "无法读取该文件，请重试");
                    } else {
                        int v5_0;
                        com.yunke.home.ui.newai.document.CreateDocumentFragment.J(this.this$0, v0_2);
                        com.yunke.home.ui.newai.document.CreateDocumentFragment.K(this.this$0, v0_2);
                        android.widget.TextView v1_4 = this.this$0;
                        if (v8_4 != null) {
                            v5_0 = v8_4;
                        } else {
                            v5_0 = new java.io.File(v0_2).getName();
                        }
                        com.yunke.home.ui.newai.document.CreateDocumentFragment.I(v1_4, v5_0);
                        ((com.yunke.home.databinding.FragmentCreateDocumentBinding) this.this$0.getVb()).tvFileName.setVisibility(0);
                        String v0_5 = new java.io.File(v0_2).getName();
                        if (v8_4 == null) {
                            v8_4 = v0_5;
                        } else {
                            if (!kotlin.text.StringsKt__StringsKt.W(v8_4)) {
                                int v5_5 = 0;
                                while (v5_5 < v8_4.length()) {
                                    if (Character.isDigit(((char) ((char) v8_4.charAt(v5_5))))) {
                                        v5_5++;
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                        ((com.yunke.home.databinding.FragmentCreateDocumentBinding) this.this$0.getVb()).tvFileName.setText(v8_4);
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v7_1 = new IllegalStateException;
                    v7_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_1;
                } else {
                    kotlin.e.b(p8);
                }
            }
        } catch (String v8_6) {
            Object[] v4_1 = new Object[0];
            timber.log.Timber.a.t(v8_6, "handleFileSelected", v4_1);
            kotlin.l v7_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v7_3, "无法读取该文件，请重试");
        }
        return kotlin.l.a;
    }
}
