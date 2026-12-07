package com.yunke.api.live.errlog;
final class ErrorLogUploadRepository$uploadErrorWithUrl$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $errorText;
    final synthetic String $errorType;
    final synthetic String $imageUrl;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic String $taskRoomId;
    int label;
    final synthetic com.yunke.api.live.errlog.ErrorLogUploadRepository this$0;

    public ErrorLogUploadRepository$uploadErrorWithUrl$2(com.yunke.api.live.errlog.ErrorLogUploadRepository p1, com.yunke.api.live.model.LivePlatform p2, String p3, String p4, String p5, String p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$livePlatform = p2;
        this.$taskRoomId = p3;
        this.$errorType = p4;
        this.$errorText = p5;
        this.$imageUrl = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadErrorWithUrl$2(this.this$0, this.$livePlatform, this.$taskRoomId, this.$errorType, this.$errorText, this.$imageUrl, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadErrorWithUrl$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Exception v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        try {
            if (v1 == 0) {
                kotlin.e.b(p12);
                com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadErrorWithUrl$2$1 v3_0 = new com.yunke.api.live.errlog.ErrorLogUploadRepository$uploadErrorWithUrl$2$1(this.this$0, this.$livePlatform, this.$taskRoomId, this.$errorType, this.$errorText, this.$imageUrl, 0);
                this.label = 1;
                kotlin.l v11_1 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v3_0, this, 1, 0);
                if (v11_1 != v0_0) {
                    return v11_1;
                } else {
                    return v0_0;
                }
            } else {
                if (v1 != 1) {
                    kotlin.l v11_2 = new IllegalStateException;
                    v11_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v11_2;
                } else {
                    kotlin.e.b(p12);
                    return p12;
                }
            }
        } catch (Exception v0_1) {
            timber.log.Timber.a.s(v0_1);
            return kotlin.l.a;
        }
    }
}
