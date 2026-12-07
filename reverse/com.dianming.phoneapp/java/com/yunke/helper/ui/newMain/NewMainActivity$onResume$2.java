package com.yunke.helper.ui.newMain;
final class NewMainActivity$onResume$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;

    NewMainActivity$onResume$2(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.ui.newMain.NewMainActivity$onResume$2(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.NewMainActivity$onResume$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        IllegalStateException v0_1;
        IllegalStateException v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = this.b;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            Throwable v5_6 = com.yunke.helper.ui.newMain.NewMainActivity.N();
            this.a = v5_6;
            this.b = 1;
            if (v5_6.lock(0, this) != v0_0) {
                v0_1 = v5_6;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_1 = ((kotlinx.coroutines.sync.Mutex) this.a);
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        try {
            com.yunke.helper.ui.workmanager.MqttScheduler.a.d(1);
            v0_1.unlock(0);
            return kotlin.Unit.INSTANCE;
        } catch (Throwable v5_5) {
            v0_1.unlock(0);
            throw v5_5;
        }
    }
}
