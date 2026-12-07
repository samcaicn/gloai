package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$updateAgent$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;
    final synthetic int d;
    final synthetic String e;
    final synthetic com.yunke.repository.model.UpdateAgentBodyModel f;

    HostingSettingsRepository$updateAgent$2(String p1, String p2, int p3, String p4, com.yunke.repository.model.UpdateAgentBodyModel p5, kotlin.coroutines.Continuation p6)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$updateAgent$2(this.b, this.c, this.d, this.e, this.f, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$updateAgent$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            IllegalStateException v10_2 = com.yunke.common.net.d.z().o(this.b, this.c, kotlin.coroutines.jvm.internal.Boxing.boxInt(this.d), this.e, this.f);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "witchSZYGTwo().updateAge…otId, type, userId, body)");
            this.a = 1;
            IllegalStateException v10_3 = com.yunke.helper.utils.CallAwaitKt.awaitBody(v10_2, this);
            if (v10_3 != v0_0) {
                return v10_3;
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
