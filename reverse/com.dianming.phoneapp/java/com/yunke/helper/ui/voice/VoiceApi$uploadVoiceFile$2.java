package com.yunke.helper.ui.voice;
final class VoiceApi$uploadVoiceFile$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.io.File b;

    VoiceApi$uploadVoiceFile$2(java.io.File p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.voice.VoiceApi$uploadVoiceFile$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.voice.VoiceApi$uploadVoiceFile$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            String v7_2 = okhttp3.MultipartBody$Part.Companion.createFormData("file", this.b.getName(), okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("*/*"), this.b));
            String v1_3 = com.yunke.common.i.d();
            String v7_3 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(v1_3.getUserId(), v1_3.getToken(), v7_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "getRetrofit2()\n         …userId, user.token, part)");
            this.a = 1;
            p7 = com.yunke.helper.ui.voice.VoiceApi.a.a(v7_3, this);
            if (p7 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p7);
            }
        }
        if (((com.yunke.entity.YunkeDataEntity) p7) != null) {
            String v7_8 = ((com.yunke.common.net.entity.FileEntity) ((com.yunke.entity.YunkeDataEntity) p7).getData());
            if (v7_8 != null) {
                return v7_8.getFilePath();
            }
        }
        return 0;
    }
}
