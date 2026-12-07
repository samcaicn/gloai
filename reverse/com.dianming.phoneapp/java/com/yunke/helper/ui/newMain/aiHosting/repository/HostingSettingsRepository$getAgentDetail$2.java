package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$getAgentDetail$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;
    final synthetic int d;
    final synthetic String e;

    HostingSettingsRepository$getAgentDetail$2(String p1, String p2, int p3, String p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAgentDetail$2(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getAgentDetail$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            IllegalStateException v7_1 = com.yunke.common.net.d.z().i(this.b, this.c, kotlin.coroutines.jvm.internal.Boxing.boxInt(this.d), this.e);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "witchSZYGTwo().getAgentD…y, robotId, type, userId)");
            this.a = 1;
            IllegalStateException v7_2 = com.yunke.helper.utils.CallAwaitKt.awaitBody(v7_1, this);
            if (v7_2 != v0_0) {
                return v7_2;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p7);
                return p7;
            }
        }
    }
}
