package com.yunke.live.data;
final class UploadLogRepository$doUploadFile$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic java.io.File $file;
    final synthetic okhttp3.MultipartBody$Part $filePart;
    final synthetic okhttp3.MediaType $textPlainType;
    int label;
    final synthetic com.yunke.live.data.UploadLogRepository this$0;

    public UploadLogRepository$doUploadFile$2$1(com.yunke.live.data.UploadLogRepository p1, okhttp3.MultipartBody$Part p2, okhttp3.MediaType p3, java.io.File p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$filePart = p2;
        this.$textPlainType = p3;
        this.$file = p4;
        super(1, p5);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p7)
    {
        return new com.yunke.live.data.UploadLogRepository$doUploadFile$2$1(this.this$0, this.$filePart, this.$textPlainType, this.$file, p7);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.live.data.UploadLogRepository$doUploadFile$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p18)
    {
        IllegalStateException v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p18);
            Object v1_2 = com.yunke.live.data.UploadLogRepository.a(this.this$0);
            int v3_0 = com.yunke.base.utils.j.a;
            String v4 = v3_0.d();
            okhttp3.MultipartBody$Part v5 = this.$filePart;
            okhttp3.RequestBody v6_0 = okhttp3.RequestBody.Companion;
            okhttp3.RequestBody v7_1 = v6_0.create("1", this.$textPlainType);
            okhttp3.RequestBody v8_1 = v6_0.create("1", this.$textPlainType);
            okhttp3.RequestBody v9_2 = this.$file.getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "getName(...)");
            okhttp3.RequestBody v9_3 = v6_0.create(v9_2, this.$textPlainType);
            int v3_2 = v6_0.create(v3_0.d(), this.$textPlainType);
            okhttp3.RequestBody v10_3 = com.android.lib.base.utils.a.d();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "getAppVersionName(...)");
            okhttp3.RequestBody v10_4 = v6_0.create(v10_3, this.$textPlainType);
            okhttp3.RequestBody v11_2 = com.android.lib.base.utils.DeviceBuild.b();
            okhttp3.RequestBody v12_0 = com.android.lib.base.utils.DeviceBuild.c();
            okhttp3.RequestBody v13_0 = com.android.lib.base.utils.DeviceBuild.d();
            int v15_1 = new StringBuilder();
            v15_1.append(v11_2);
            v15_1.append(" ");
            v15_1.append(v12_0);
            v15_1.append(" ");
            v15_1.append(v13_0);
            okhttp3.RequestBody v11_5 = v6_0.create(v15_1.toString(), this.$textPlainType);
            okhttp3.RequestBody v12_2 = com.android.lib.base.utils.DeviceBuild.b();
            okhttp3.RequestBody v13_1 = com.android.lib.base.utils.DeviceBuild.c();
            int v15_3 = new StringBuilder();
            v15_3.append(v12_2);
            v15_3.append(v13_1);
            okhttp3.RequestBody v12_4 = v6_0.create(v15_3.toString(), this.$textPlainType);
            okhttp3.RequestBody v13_4 = System.getProperty("os.version");
            if (v13_4 == null) {
                v13_4 = "";
            }
            okhttp3.RequestBody v13_5 = v6_0.create(v13_4, this.$textPlainType);
            this.label = 1;
            Object v1_3 = com.yunke.live.data.b$a.b(v1_2, 0, 0, v4, v5, v7_1, v8_1, v9_3, v3_2, v10_4, v11_5, v12_4, v13_5, this, 3, 0);
            if (v1_3 != v0_0) {
                return v1_3;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.e.b(p18);
                return p18;
            }
        }
    }
}
