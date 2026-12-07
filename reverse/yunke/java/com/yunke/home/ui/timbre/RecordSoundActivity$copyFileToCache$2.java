package com.yunke.home.ui.timbre;
final class RecordSoundActivity$copyFileToCache$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.io.File $source;
    int label;
    final synthetic com.yunke.home.ui.timbre.RecordSoundActivity this$0;

    public RecordSoundActivity$copyFileToCache$2(java.io.File p1, com.yunke.home.ui.timbre.RecordSoundActivity p2, kotlin.coroutines.c p3)
    {
        this.$source = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.timbre.RecordSoundActivity$copyFileToCache$2(this.$source, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.timbre.RecordSoundActivity$copyFileToCache$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            String v7_1 = new IllegalStateException;
            v7_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v7_1;
        } else {
            kotlin.e.b(p8);
            try {
                if ((this.$source.exists()) && (this.$source.canRead())) {
                    java.io.FileInputStream v8_6;
                    java.io.FileInputStream v8_5 = kotlin.io.i.i(this.$source);
                    if (v8_5 == null) {
                        v8_6 = "";
                    } else {
                        if (v8_5.length() != 0) {
                            Throwable v1_2 = new StringBuilder();
                            v1_2.append(".");
                            v1_2.append(v8_5);
                            v8_6 = v1_2.toString();
                        } else {
                        }
                    }
                    if (v8_6.length() == 0) {
                        v8_6 = ".audio";
                    }
                    long v2_2 = this.this$0.getCacheDir();
                    int v3_0 = System.currentTimeMillis();
                    StringBuilder v5_1 = new StringBuilder();
                    v5_1.append("record_upload_");
                    v5_1.append(v3_0);
                    v5_1.append(v8_6);
                    Throwable v1_5 = new java.io.File(v2_2, v5_1.toString());
                    java.io.FileInputStream v8_10 = new java.io.FileInputStream(this.$source);
                    try {
                        String v7_3 = new java.io.FileOutputStream;
                        v7_3(v1_5);
                        try {
                            kotlin.io.a.b(v8_10, v7_3, 0, 2, 0);
                        } catch (Throwable v1_6) {
                            try {
                                throw v1_6;
                            } catch (long v2_4) {
                                kotlin.io.b.a(v7_3, v1_6);
                                throw v2_4;
                            }
                        }
                        kotlin.io.b.a(v7_3, 0);
                        kotlin.io.b.a(v8_10, 0);
                        if ((!v1_5.exists()) || (v1_5.length() <= 0)) {
                            return 0;
                        } else {
                            return v1_5.getAbsolutePath();
                        }
                    } catch (String v7_4) {
                        try {
                            throw v7_4;
                        } catch (Throwable v1_7) {
                            kotlin.io.b.a(v8_10, v7_4);
                            throw v1_7;
                        }
                    }
                } else {
                    return 0;
                }
            } catch (Exception) {
                return 0;
            }
        }
    }
}
