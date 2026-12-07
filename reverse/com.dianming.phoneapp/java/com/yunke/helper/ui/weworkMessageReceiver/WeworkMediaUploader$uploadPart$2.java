package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMediaUploader$uploadPart$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo b;
    final synthetic String c;
    final synthetic long d;
    final synthetic okhttp3.MultipartBody$Part e;

    WeworkMediaUploader$uploadPart$2(com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p1, String p2, long p3, okhttp3.MultipartBody$Part p5, kotlin.coroutines.Continuation p6)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        return new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadPart$2(this.b, this.c, this.d, this.e, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadPart$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p12);
                com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadPart$2$url$1 v4_0 = new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadPart$2$url$1(this.e, this.b, this.c, this.d, 0);
                this.a = 1;
                p12 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(60000, v4_0, this);
                if (p12 == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p12);
                }
            }
        } catch (String v0_8) {
            int v12_4 = v0_8;
            String v0_10 = this.b.N();
            int v12_5 = v12_4.getMessage();
            String v1_3 = new StringBuilder();
            v1_3.append("上传流程异常: dedupKey=");
            v1_3.append(v0_10);
            v1_3.append(", ");
            v1_3.append(v12_5);
            com.yunke.util.j.c("WeworkMediaUploader", v1_3.toString());
            return 0;
        }
        if (((String) p12) == null) {
            String v0_3 = this.b.Z();
            String v1_1 = this.c;
            long v3_0 = this.d;
            String v5_2 = this.b.N();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("上传超时(60s)或中途失败，丢弃: category=");
            v6_1.append(v0_3);
            v6_1.append(", name=");
            v6_1.append(v1_1);
            v6_1.append(", size=");
            v6_1.append(v3_0);
            v6_1.append(", dedupKey=");
            v6_1.append(v5_2);
            com.yunke.util.j.c("WeworkMediaUploader", v6_1.toString());
        }
        return ((String) p12);
    }
}
