package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$getAlEmployees$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    HostingSettingsRepository$getAlEmployees$2(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAlEmployees$2(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAlEmployees$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            Object v11_1 = com.yunke.common.net.d.A().c("WXZ", new com.yunke.repository.model.PostALRoodModel(0, 0, 0, 0, 15, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "witchWll().getEnterprise…\"WXZ\", PostALRoodModel())");
            this.a = 1;
            p11 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v11_1, this);
            if (p11 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
            }
        }
        return ((com.yunke.entity.DataEntity) p11).getData();
    }
}
