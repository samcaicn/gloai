package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMediaUploader$uploadPart$2$url$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    Object c;
    long d;
    int e;
    final synthetic okhttp3.MultipartBody$Part f;
    final synthetic com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo g;
    final synthetic String h;
    final synthetic long i;

    WeworkMediaUploader$uploadPart$2$url$1(okhttp3.MultipartBody$Part p1, com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p2, String p3, long p4, kotlin.coroutines.Continuation p6)
    {
        this.f = p1;
        this.g = p2;
        this.h = p3;
        this.i = p4;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        return new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadPart$2$url$1(this.f, this.g, this.h, this.i, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadPart$2$url$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = this.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            IllegalStateException v10_6 = this.f;
            com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo v4 = this.g;
            String v5 = this.h;
            long v6 = this.i;
            this.a = v10_6;
            this.b = v4;
            this.c = v5;
            this.d = v6;
            this.e = 1;
            kotlinx.coroutines.CancellableContinuationImpl v8_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this), 1);
            v8_1.initCancellability();
            IllegalStateException v10_2 = com.yunke.common.net.d.witchNewWxz().e0(kotlin.collections.CollectionsKt.listOf(v10_6));
            v8_1.invokeOnCancellation(new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadPart$2$url$1$1$1(v10_2));
            v10_2.enqueue(new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadPart$2$url$1$1$2(v4, v5, v6, v8_1));
            IllegalStateException v10_3 = v8_1.getResult();
            if (v10_3 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (v10_3 != v0_0) {
                return v10_3;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                String v0 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) this.b);
                kotlin.ResultKt.throwOnFailure(p10);
                return p10;
            }
        }
    }
}
