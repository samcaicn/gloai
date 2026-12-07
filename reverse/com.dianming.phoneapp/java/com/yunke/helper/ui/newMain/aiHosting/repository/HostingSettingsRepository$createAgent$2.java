package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$createAgent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic com.yunke.repository.model.CreateAgentBodyModel c;

    HostingSettingsRepository$createAgent$2(String p1, com.yunke.repository.model.CreateAgentBodyModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createAgent$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$createAgent$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            IllegalStateException v5_1 = com.yunke.common.net.d.z().c(this.b, this.c);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "witchSZYGTwo().createNewModel(jqKey, body)");
            this.a = 1;
            IllegalStateException v5_2 = com.yunke.helper.utils.CallAwaitKt.awaitBody(v5_1, this);
            if (v5_2 != v0_0) {
                return v5_2;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
                return p5;
            }
        }
    }
}
