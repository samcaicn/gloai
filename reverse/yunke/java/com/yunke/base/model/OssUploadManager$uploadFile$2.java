package com.yunke.base.model;
final class OssUploadManager$uploadFile$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $filePath;
    int label;

    public OssUploadManager$uploadFile$2(String p1, kotlin.coroutines.c p2)
    {
        this.$filePath = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.base.model.OssUploadManager$uploadFile$2(this.$filePath, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.base.model.OssUploadManager$uploadFile$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Exception v8_1 = new IllegalStateException;
            v8_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v8_1;
        } else {
            kotlin.e.b(p9);
            Object[] v1_0 = ".faq.xlsx";
            if (!kotlin.text.t.t(this.$filePath, ".faq.xlsx", 0, 2, 0)) {
                timber.log.Timber$a v9_3 = kotlin.text.StringsKt__StringsKt.L0(this.$filePath, 46, "");
                if (kotlin.text.StringsKt__StringsKt.W(v9_3)) {
                    v9_3 = "unknown";
                }
                String v0_4 = new StringBuilder();
                v0_4.append(".");
                v0_4.append(v9_3);
                v1_0 = v0_4.toString();
            }
            timber.log.Timber$a v9_5 = com.yunke.base.utils.j.a.b();
            Object[] v4_0 = System.currentTimeMillis();
            String v0_6 = com.android.lib.base.utils.f.a(this.$filePath);
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("livem/app/misc/");
            v6_1.append(v9_5);
            v6_1.append("/");
            v6_1.append(v4_0);
            v6_1.append("/");
            v6_1.append(v0_6);
            v6_1.append(v1_0);
            timber.log.Timber$a v9_8 = v6_1.toString();
            try {
                Exception v8_6 = com.yunke.base.YKAppContext.Companion.getContext().getOSSClient().putObject(new com.alibaba.sdk.android.oss.model.PutObjectRequest("yk-livem", v9_8, this.$filePath));
                Object[] v1_5 = new StringBuilder();
                v1_5.append("upload:");
                v1_5.append(v8_6);
                Object[] v4_2 = new Object[0];
                timber.log.Timber.a.a(v1_5.toString(), v4_2);
            } catch (Exception v8_7) {
                Object[] v1_7 = new Object[0];
                timber.log.Timber.a.t(v8_7, "uploadFile error", v1_7);
                return 0;
            }
            if (v8_6 == null) {
                return 0;
            } else {
                return v9_8;
            }
        }
    }
}
