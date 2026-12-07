package com.yunke.home.ui.newai.document;
final class CreateDocumentFragment$copyUriToCacheFile$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.net.Uri $uri;
    int label;
    final synthetic com.yunke.home.ui.newai.document.CreateDocumentFragment this$0;

    public CreateDocumentFragment$copyUriToCacheFile$2(com.yunke.home.ui.newai.document.CreateDocumentFragment p1, android.net.Uri p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$uri = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.newai.document.CreateDocumentFragment$copyUriToCacheFile$2(this.this$0, this.$uri, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.document.CreateDocumentFragment$copyUriToCacheFile$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        String v0_0 = ".faq.xlsx";
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.Pair v11_7 = new IllegalStateException;
            v11_7("call to \'resume\' before \'invoke\' with coroutine");
            throw v11_7;
        } else {
            kotlin.e.b(p12);
            Throwable v2_3 = com.yunke.home.ui.newai.document.CreateDocumentFragment.E(this.this$0, this.$uri);
            long v5_1 = "";
            if ((v2_3 == null) || (kotlin.text.t.t(v2_3, ".faq.xlsx", 0, 2, 0) != 1)) {
                if (v2_3 != null) {
                    v0_0 = kotlin.text.StringsKt__StringsKt.L0(v2_3, 46, "");
                    if (v0_0 != null) {
                        String v6_1 = v0_0.length();
                        if ((1 > v6_1) || (v6_1 >= 11)) {
                            v0_0 = 0;
                        } else {
                        }
                        if (v0_0 != null) {
                            if (v0_0.length() == 0) {
                                String v0_10 = ((String) com.yunke.home.ui.newai.document.e.b().get(this.this$0.requireContext().getContentResolver().getType(this.$uri)));
                                if (v0_10 != null) {
                                    v0_0 = kotlin.text.StringsKt__StringsKt.m0(v0_10, ".");
                                    if (v0_0 != null) {
                                        Throwable v3_9 = this.this$0.requireContext().getCacheDir();
                                        long v8 = System.currentTimeMillis();
                                        if (v0_0.length() > 0) {
                                            long v5_3 = new StringBuilder();
                                            v5_3.append(".");
                                            v5_3.append(v0_0);
                                            v5_1 = v5_3.toString();
                                        }
                                        String v0_12 = new StringBuilder();
                                        v0_12.append("create_doc_");
                                        v0_12.append(v8);
                                        v0_12.append(v5_1);
                                        java.io.File v7_1 = new java.io.File(v3_9, v0_12.toString());
                                        kotlin.Pair v11_9 = this.this$0.requireContext().getContentResolver().openInputStream(this.$uri);
                                        if (v11_9 != null) {
                                            try {
                                                String v0_18 = new java.io.FileOutputStream(v7_1);
                                                try {
                                                    Throwable v3_10 = kotlin.io.a.b(v11_9, v0_18, 0, 2, 0);
                                                } catch (Throwable v2_4) {
                                                    try {
                                                        throw v2_4;
                                                    } catch (Throwable v3_11) {
                                                        kotlin.io.b.a(v0_18, v2_4);
                                                        throw v3_11;
                                                    }
                                                }
                                                kotlin.io.b.a(v0_18, 0);
                                                d4.a.d(v3_10);
                                                kotlin.io.b.a(v11_9, 0);
                                            } catch (String v0_1) {
                                                try {
                                                    throw v0_1;
                                                } catch (Throwable v2_0) {
                                                    kotlin.io.b.a(v11_9, v0_1);
                                                    throw v2_0;
                                                }
                                            }
                                        }
                                        if ((!v7_1.exists()) || (v7_1.length() <= 0)) {
                                            v7_1.delete();
                                            kotlin.Pair v11_3 = new kotlin.Pair;
                                            v11_3(0, 0);
                                            return v11_3;
                                        } else {
                                            kotlin.Pair v11_4 = new kotlin.Pair;
                                            v11_4(v7_1.getAbsolutePath(), v2_3);
                                            return v11_4;
                                        }
                                    }
                                }
                                v0_0 = "";
                            }
                        }
                    }
                }
                v0_0 = "";
            } else {
            }
        }
    }
}
