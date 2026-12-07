package com.yunke.home.ui.alai.document;
final class ALCreateDocumentFragment$copyUriToCacheFile$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.net.Uri $uri;
    int label;
    final synthetic com.yunke.home.ui.alai.document.ALCreateDocumentFragment this$0;

    public ALCreateDocumentFragment$copyUriToCacheFile$2(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p1, android.net.Uri p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$uri = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$copyUriToCacheFile$2(this.this$0, this.$uri, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.alai.document.ALCreateDocumentFragment$copyUriToCacheFile$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Throwable v0_0 = "";
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            long v8_1 = new IllegalStateException;
            v8_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v8_1;
        } else {
            kotlin.e.b(p9);
            Throwable v2_1 = com.yunke.home.ui.alai.document.ALCreateDocumentFragment.D(this.this$0, this.$uri);
            if (v2_1 == null) {
                Throwable v2_2 = System.currentTimeMillis();
                long v4_1 = new StringBuilder();
                v4_1.append("al_doc_");
                v4_1.append(v2_2);
                v2_1 = v4_1.toString();
            }
            Throwable v2_3 = kotlin.text.StringsKt__StringsKt.L0(v2_1, 46, "");
            long v4_4 = this.this$0.requireContext().getCacheDir();
            long v5_1 = System.currentTimeMillis();
            if (v2_3.length() > 0) {
                Throwable v0_2 = new StringBuilder();
                v0_2.append(".");
                v0_2.append(v2_3);
                v0_0 = v0_2.toString();
            }
            Throwable v2_5 = new StringBuilder();
            v2_5.append("al_create_doc_");
            v2_5.append(v5_1);
            v2_5.append(v0_0);
            Throwable v3_3 = new java.io.File(v4_4, v2_5.toString());
            long v8_3 = this.this$0.requireContext().getContentResolver().openInputStream(this.$uri);
            if (v8_3 != 0) {
                try {
                    Throwable v0_8 = new java.io.FileOutputStream(v3_3);
                    try {
                        long v4_5 = kotlin.io.a.b(v8_3, v0_8, 0, 2, 0);
                    } catch (Throwable v2_7) {
                        try {
                            throw v2_7;
                        } catch (Throwable v3_4) {
                            kotlin.io.b.a(v0_8, v2_7);
                            throw v3_4;
                        }
                    }
                    kotlin.io.b.a(v0_8, 0);
                    d4.a.d(v4_5);
                    kotlin.io.b.a(v8_3, 0);
                } catch (Throwable v0_9) {
                    try {
                        throw v0_9;
                    } catch (Throwable v2_8) {
                        kotlin.io.b.a(v8_3, v0_9);
                        throw v2_8;
                    }
                }
            }
            if ((!v3_3.exists()) || (v3_3.length() <= 0)) {
                return 0;
            } else {
                return v3_3;
            }
        }
    }
}
