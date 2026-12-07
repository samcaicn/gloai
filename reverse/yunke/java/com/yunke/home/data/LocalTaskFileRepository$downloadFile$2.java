package com.yunke.home.data;
final class LocalTaskFileRepository$downloadFile$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $fileName;
    final synthetic String $type;
    final synthetic String $url;
    int label;

    public LocalTaskFileRepository$downloadFile$2(String p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.$type = p1;
        this.$fileName = p2;
        this.$url = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.LocalTaskFileRepository$downloadFile$2(this.$type, this.$fileName, this.$url, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.LocalTaskFileRepository$downloadFile$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Throwable v6_3 = new IllegalStateException;
            v6_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v6_3;
        } else {
            kotlin.e.b(p7);
            String v7_2 = 0;
            Throwable v0_1 = new java.io.File(com.yunke.home.data.LocalTaskFileRepository$Companion.access$buildFilePath(com.yunke.home.data.LocalTaskFileRepository.Companion, com.yunke.base.YKAppContext.Companion.getContext(), this.$type, this.$fileName));
            java.io.InputStream v1_2 = v0_1.getParentFile();
            if (v1_2 != null) {
                d4.a.a(v1_2.mkdirs());
            }
            Throwable v6_2 = new java.net.URL(this.$url).openConnection();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_2, "null cannot be cast to non-null type java.net.HttpURLConnection");
            Throwable v6_4 = ((java.net.HttpURLConnection) v6_2);
            v6_4.setConnectTimeout(15000);
            v6_4.setReadTimeout(15000);
            v6_4.setInstanceFollowRedirects(1);
            v6_4.connect();
            try {
                java.io.InputStream v1_9 = v6_4.getInputStream();
                try {
                    Throwable v2_3 = new java.io.FileOutputStream(v0_1);
                    try {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_9);
                        kotlin.io.a.b(v1_9, v2_3, 0, 2, 0);
                    } catch (Throwable v0_3) {
                        try {
                            throw v0_3;
                        } catch (Throwable v3_2) {
                            kotlin.io.b.a(v2_3, v0_3);
                            throw v3_2;
                        }
                    }
                    kotlin.io.b.a(v2_3, 0);
                    kotlin.io.b.a(v1_9, 0);
                    v7_2 = v0_1.getAbsolutePath();
                    v6_4.disconnect();
                    return v7_2;
                } catch (Throwable v0_4) {
                    try {
                        throw v0_4;
                    } catch (Throwable v2_4) {
                        kotlin.io.b.a(v1_9, v0_4);
                        throw v2_4;
                    }
                }
            } catch (Throwable v0_5) {
                Throwable v0_2 = v6_4;
                Throwable v6_5 = v0_5;
                try {
                    timber.log.Timber.a.s(v6_5);
                } catch (Throwable v6_6) {
                    v7_2 = v0_2;
                    if (v7_2 != null) {
                        v7_2.disconnect();
                    }
                    throw v6_6;
                }
                if (v0_2 != null) {
                    v0_2.disconnect();
                }
                return v7_2;
            } catch (String v7_3) {
                v7_2 = v6_4;
                v6_6 = v7_3;
            }
        }
    }
}
