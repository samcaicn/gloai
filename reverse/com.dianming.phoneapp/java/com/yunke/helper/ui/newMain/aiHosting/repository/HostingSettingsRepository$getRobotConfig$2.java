package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$getRobotConfig$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic int c;

    HostingSettingsRepository$getRobotConfig$2(String p1, int p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getRobotConfig$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getRobotConfig$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            Object v6_1 = com.yunke.common.net.d.witchNewWxz().F0(new com.yunke.repository.model.ChooseEnterpriseBodyNewModel(this.b, this.c));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "witchNewWxz().getEnterpr…odel(robotId, robotType))");
            this.a = 1;
            p6 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v6_1, this);
            if (p6 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return ((com.yunke.entity.DataEntity) p6).getData();
    }
}
