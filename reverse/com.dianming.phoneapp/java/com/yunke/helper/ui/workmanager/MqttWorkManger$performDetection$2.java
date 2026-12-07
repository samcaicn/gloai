package com.yunke.helper.ui.workmanager;
final class MqttWorkManger$performDetection$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.ui.workmanager.MqttWorkManger c;

    MqttWorkManger$performDetection$2(com.yunke.helper.ui.workmanager.MqttWorkManger p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.ui.workmanager.MqttWorkManger$performDetection$2 v0_1 = new com.yunke.helper.ui.workmanager.MqttWorkManger$performDetection$2(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.workmanager.MqttWorkManger$performDetection$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p10);
            kotlin.Unit v10_2 = kotlinx.coroutines.BuildersKt.async$default(((kotlinx.coroutines.CoroutineScope) this.b), 0, 0, new com.yunke.helper.ui.workmanager.MqttWorkManger$performDetection$2$1(this.c, 0), 3, 0);
            this.a = 1;
            if (v10_2.await(this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
