package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$setSelected$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic int c;
    final synthetic int d;

    HostingSettingsRepository$setSelected$2(String p1, int p2, int p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$setSelected$2(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$setSelected$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            IllegalStateException v10_5 = com.yunke.common.net.d.witchNewWxz();
            com.yunke.repository.model.ChooseEnterpriseBodyModelType v3_0 = new com.yunke.repository.model.ChooseEnterpriseBodyModelType(0, 0, 0, 7, 0);
            int v4_1 = this.c;
            int v5_1 = this.d;
            v3_0.setRobotId(this.b);
            v3_0.setType(v4_1);
            v3_0.setRobotType(v5_1);
            IllegalStateException v10_1 = v10_5.R(v3_0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "witchNewWxz()\n          …     },\n                )");
            this.a = 1;
            IllegalStateException v10_2 = com.yunke.helper.utils.CallAwaitKt.awaitBody(v10_1, this);
            if (v10_2 != v0_0) {
                return v10_2;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
                return p10;
            }
        }
    }
}
