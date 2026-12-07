package com.yunke.helper.ui.newMain.material.sync;
final class MaterialSyncer$runSession$data$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.common.net.request.phrasery.UpdateTimeListBody b;

    MaterialSyncer$runSession$data$1$1(com.yunke.common.net.request.phrasery.UpdateTimeListBody p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$runSession$data$1$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$runSession$data$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            x2.b v4_1 = com.yunke.common.net.d.witchNewWxz().e1(this.b);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "witchNewWxz().getNewPhraseryUpdateTimeList(body)");
            this.a = 1;
            p4 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v4_1, this);
            if (p4 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        return ((com.yunke.entity.YunkeDataEntity) p4).getData();
    }
}
