package com.yunke.live.data;
final class UploadLogRepository$doUploadFile$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $deleteAfterUpload;
    final synthetic java.io.File $file;
    final synthetic String $filePath;
    int label;
    final synthetic com.yunke.live.data.UploadLogRepository this$0;

    public UploadLogRepository$doUploadFile$2(java.io.File p1, boolean p2, com.yunke.live.data.UploadLogRepository p3, String p4, kotlin.coroutines.c p5)
    {
        this.$file = p1;
        this.$deleteAfterUpload = p2;
        this.this$0 = p3;
        this.$filePath = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.live.data.UploadLogRepository$doUploadFile$2(this.$file, this.$deleteAfterUpload, this.this$0, this.$filePath, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.data.UploadLogRepository$doUploadFile$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p18)
    {
        Object[] v2_5;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v2_3 = this.label;
        try {
            if (v2_3 == null) {
                kotlin.e.b(p18);
                okhttp3.MediaType$Companion v8 = okhttp3.MediaType.Companion;
                com.yunke.live.data.UploadLogRepository$doUploadFile$2$1 v11_1 = new com.yunke.live.data.UploadLogRepository$doUploadFile$2$1(this.this$0, okhttp3.MultipartBody$Part.Companion.createFormData("systemFile", this.$file.getName(), okhttp3.RequestBody.Companion.create(this.$file, v8.parse("multipart/form-data"))), v8.parse("text/plain"), this.$file, 0);
                this.label = 1;
                v2_5 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v11_1, this, 1, 0);
                if (v2_5 == v0_0) {
                    return v0_0;
                }
            } else {
                if (v2_3 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(p18);
                    v2_5 = p18;
                }
            }
        } catch (String v0_3) {
            if (this.$deleteAfterUpload) {
                if (this.$file.exists()) {
                    Object[] v2_10 = this.$file.delete();
                    timber.log.Timber$b v6_1 = timber.log.Timber.a.v(com.yunke.live.data.UploadLogRepository.b(this.this$0));
                    String v1_2 = this.$filePath;
                    StringBuilder v7_5 = new StringBuilder();
                    v7_5.append("删除临时压缩文件: ");
                    v7_5.append(v1_2);
                    v7_5.append(", 结果: ");
                    v7_5.append(v2_10);
                    Object[] v2_11 = new Object[0];
                    v6_1.a(v7_5.toString(), v2_11);
                }
            }
            throw v0_3;
        }
        if ((this.$deleteAfterUpload) && (this.$file.exists())) {
            String v0_8 = this.$file.delete();
            timber.log.Timber$b v6_4 = timber.log.Timber.a.v(com.yunke.live.data.UploadLogRepository.b(this.this$0));
            String v1_4 = this.$filePath;
            StringBuilder v7_9 = new StringBuilder();
            v7_9.append("删除临时压缩文件: ");
            v7_9.append(v1_4);
            v7_9.append(", 结果: ");
            v7_9.append(v0_8);
            String v1_5 = new Object[0];
            v6_4.a(v7_9.toString(), v1_5);
        }
        return v2_5;
    }
}
