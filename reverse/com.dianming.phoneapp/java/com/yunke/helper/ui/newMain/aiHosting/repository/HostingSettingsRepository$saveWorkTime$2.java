package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$saveWorkTime$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;
    final synthetic int d;
    final synthetic String e;

    HostingSettingsRepository$saveWorkTime$2(String p1, String p2, int p3, String p4, kotlin.coroutines.Continuation p5)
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
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveWorkTime$2(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$saveWorkTime$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p11);
            IllegalStateException v11_5 = com.yunke.common.net.d.witchNewWxz();
            com.yunke.common.net.request.hosting.HostingWorkTimeBody v3_0 = new com.yunke.common.net.request.hosting.HostingWorkTimeBody(0, 0, 0, 0, 15, 0);
            String v4_1 = this.c;
            int v5_1 = this.d;
            String v6_1 = this.e;
            v3_0.setWorkStart(this.b);
            v3_0.setWorkEnd(v4_1);
            v3_0.setIdleTime(v5_1);
            v3_0.setHostingFuncIds(v6_1);
            IllegalStateException v11_1 = v11_5.p0(v3_0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "witchNewWxz()\n          …     },\n                )");
            this.a = 1;
            IllegalStateException v11_2 = com.yunke.helper.utils.CallAwaitKt.awaitBody(v11_1, this);
            if (v11_2 != v0_0) {
                return v11_2;
            } else {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p11);
                return p11;
            }
        }
    }
}
