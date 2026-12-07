package com.yunke.base.model;
final class OssUploadManager$uploadAudioFile$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $filePath;
    int label;

    public OssUploadManager$uploadAudioFile$2(String p1, kotlin.coroutines.c p2)
    {
        this.$filePath = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.base.model.OssUploadManager$uploadAudioFile$2(this.$filePath, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.base.model.OssUploadManager$uploadAudioFile$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            int v5_1 = new IllegalStateException;
            v5_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_1;
        } else {
            kotlin.e.b(p6);
            Exception v6_1 = com.yunke.base.utils.j.a.b();
            timber.log.Timber$a v0_1 = System.currentTimeMillis();
            String v2_1 = com.android.lib.base.utils.f.a(this.$filePath);
            Object[] v3_1 = new StringBuilder();
            v3_1.append("livem/app/audio/");
            v3_1.append(v6_1);
            v3_1.append("/");
            v3_1.append(v0_1);
            v3_1.append("/");
            v3_1.append(v2_1);
            v3_1.append(".mp3");
            Exception v6_4 = v3_1.toString();
            try {
                timber.log.Timber$a v0_4 = com.yunke.base.YKAppContext.Companion.getContext().getOSSClient().putObject(new com.alibaba.sdk.android.oss.model.PutObjectRequest("yk-livem", v6_4, this.$filePath));
                String v2_3 = new StringBuilder();
                v2_3.append("upload:");
                v2_3.append(v0_4);
                Object[] v3_3 = new Object[0];
                timber.log.Timber.a.a(v2_3.toString(), v3_3);
            } catch (Exception v6_6) {
                int v5_4 = new Object[0];
                timber.log.Timber.a.t(v6_6, "uploadFile error", v5_4);
                return 0;
            }
            if (v0_4 == null) {
                return 0;
            } else {
                return v6_4;
            }
        }
    }
}
