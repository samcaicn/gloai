package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$createRobot$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.common.net.request.hosting.CreateRobotBody b;

    HostingSettingsRepository$createRobot$2(com.yunke.common.net.request.hosting.CreateRobotBody p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createRobot$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createRobot$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            IllegalStateException v4_1 = com.yunke.common.net.d.witchNewWxz().V2(this.b);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "witchNewWxz().updateEnte…iseV2DetailsSetting(body)");
            this.a = 1;
            IllegalStateException v4_2 = com.yunke.helper.utils.CallAwaitKt.awaitBody(v4_1, this);
            if (v4_2 != v0_0) {
                return v4_2;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
                return p4;
            }
        }
    }
}
