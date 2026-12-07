package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$getLogHistory$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic int b;

    HostingSettingsRepository$getLogHistory$2(int p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getLogHistory$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getLogHistory$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            Object v5_1 = com.yunke.common.net.d.witchNewWxz().H0(new com.yunke.common.net.request.probe.MessageBody().setPageNum(this.b).setPageSize(10));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "witchNewWxz()\n          …ze(10),\n                )");
            this.a = 1;
            p5 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v5_1, this);
            if (p5 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        return ((com.yunke.entity.DataEntity) p5).getData();
    }
}
