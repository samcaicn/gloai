package com.yunke.helper.ui.newMain.aiHosting.repository;
final class HostingSettingsRepository$getEmployeeV1$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;

    HostingSettingsRepository$getEmployeeV1$2(String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeV1$2(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository$getEmployeeV1$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            java.util.List v5_1 = com.yunke.common.net.d.H().c(new com.yunke.common.net.request.GetEnterpriseListBody().getCode(this.b).getUid(this.c));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "withWeChat().getEnterpri…companyCode).getUid(uid))");
            this.a = 1;
            p5 = com.yunke.helper.utils.CallAwaitKt.awaitCB(v5_1, this);
            if (p5 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        return ((com.yunke.entity.YunkeDataListEntity) p5).getData();
    }
}
