package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMessageUploadManager$uploadMessagesToServer$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    Object c;
    int d;
    final synthetic String e;
    final synthetic String f;
    final synthetic java.util.List g;

    WeworkMessageUploadManager$uploadMessagesToServer$2$1(String p1, String p2, java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        this.e = p1;
        this.f = p2;
        this.g = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessagesToServer$2$1(this.e, this.f, this.g, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessagesToServer$2$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p23)
    {
        IllegalStateException v1_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = this.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(p23);
            String v2_4 = this.e;
            String v4 = this.f;
            java.util.List v5 = this.g;
            this.a = v2_4;
            this.b = v4;
            this.c = v5;
            this.d = 1;
            kotlinx.coroutines.CancellableContinuationImpl v6_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(this), 1);
            v6_1.initCancellability();
            Object v3_0 = com.yunke.common.net.d.A();
            com.yunke.repository.model.GetCommentContentModel v7_2 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
            v7_2.setAnalysisType("13");
            v7_2.setRobotId(v2_4);
            v7_2.setRobotType(v4);
            v7_2.setMsgReplys(v5);
            String v2_1 = v3_0.b(v7_2);
            v2_1.enqueue(new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessagesToServer$2$1$1$1(v6_1));
            v6_1.invokeOnCancellation(new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessagesToServer$2$1$1$2(v2_1));
            String v2_2 = v6_1.getResult();
            if (v2_2 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (v2_2 != v1_0) {
                return v2_2;
            } else {
                return v1_0;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                IllegalStateException v1 = ((String) this.b);
                kotlin.ResultKt.throwOnFailure(p23);
                return p23;
            }
        }
    }
}
