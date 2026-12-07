package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMessageUploadManager$uploadMessagesToServer$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;
    final synthetic java.util.List d;

    WeworkMessageUploadManager$uploadMessagesToServer$2(String p1, String p2, java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessagesToServer$2(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessagesToServer$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessagesToServer$2$1 v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            IllegalStateException v8_4 = kotlinx.coroutines.Dispatchers.getIO();
            com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessagesToServer$2$1 v1_0 = new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessagesToServer$2$1(this.b, this.c, this.d, 0);
            this.a = 1;
            IllegalStateException v8_1 = kotlinx.coroutines.BuildersKt.withContext(v8_4, v1_0, this);
            if (v8_1 != v0_0) {
                return v8_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p8);
                return p8;
            }
        }
    }
}
