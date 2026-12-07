package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$getHostingFuncs$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    HostingSettingsRepository$getHostingFuncs$2(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getHostingFuncs$2(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getHostingFuncs$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            java.util.List v5_1 = com.yunke.common.net.d.witchNewWxz().g(new com.yunke.repository.model.ChooseEnterpriseBodyModel(""));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "witchNewWxz().getEnterpr…eEnterpriseBodyModel(\"\"))");
            this.a = 1;
            p5 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v5_1, this);
            if (p5 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        java.util.List v5_6 = ((java.util.List) ((com.yunke.entity.DataEntity) p5).getData());
        if (v5_6 == null) {
            v5_6 = kotlin.collections.CollectionsKt.emptyList();
        }
        return v5_6;
    }
}
