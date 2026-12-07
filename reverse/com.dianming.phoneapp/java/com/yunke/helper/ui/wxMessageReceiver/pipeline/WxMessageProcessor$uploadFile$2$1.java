package com.yunke.helper.ui.wxMessageReceiver.pipeline;
final class WxMessageProcessor$uploadFile$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    Object c;
    int d;
    final synthetic String e;
    final synthetic byte[] f;
    final synthetic com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor g;

    WxMessageProcessor$uploadFile$2$1(String p1, byte[] p2, com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor p3, kotlin.coroutines.Continuation p4)
    {
        this.e = p1;
        this.f = p2;
        this.g = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadFile$2$1(this.e, this.f, this.g, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadFile$2$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_0 = this.d;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p12);
            IllegalStateException v12_7 = this.e;
            String v4_1 = this.f;
            Object v1_2 = this.g;
            this.a = v12_7;
            this.b = v4_1;
            this.c = v1_2;
            this.d = 1;
            kotlinx.coroutines.CancellableContinuationImpl v10_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this), 1);
            v10_1.initCancellability();
            IllegalStateException v12_3 = com.yunke.common.net.d.witchNewWxz().e0(kotlin.collections.CollectionsKt.listOf(okhttp3.MultipartBody$Part.Companion.createFormData("files", v12_7, okhttp3.RequestBody$Companion.create$default(okhttp3.RequestBody.Companion, v4_1, okhttp3.MediaType.Companion.parse("application/octet-stream"), 0, 0, 6, 0))));
            v10_1.invokeOnCancellation(new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadFile$2$1$1$1(v12_3));
            v12_3.enqueue(new com.yunke.helper.ui.wxMessageReceiver.pipeline.WxMessageProcessor$uploadFile$2$1$1$2(v10_1, v1_2));
            IllegalStateException v12_4 = v10_1.getResult();
            if (v12_4 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (v12_4 != v0_0) {
                return v12_4;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                String v0 = ((byte[]) this.b);
                kotlin.ResultKt.throwOnFailure(p12);
                return p12;
            }
        }
    }
}
