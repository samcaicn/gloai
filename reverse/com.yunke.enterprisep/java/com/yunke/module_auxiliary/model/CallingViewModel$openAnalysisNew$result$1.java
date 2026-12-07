package com.yunke.module_auxiliary.model;
final class CallingViewModel$openAnalysisNew$result$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $phone;
    final synthetic String $userId;
    int label;
    final synthetic com.yunke.module_auxiliary.model.CallingViewModel this$0;

    public CallingViewModel$openAnalysisNew$result$1(com.yunke.module_auxiliary.model.CallingViewModel p1, String p2, String p3, kotlin.coroutines.Continuation p4)
    {
        this.this$0 = p1;
        this.$userId = p2;
        this.$phone = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.module_auxiliary.model.CallingViewModel$openAnalysisNew$result$1(this.this$0, this.$userId, this.$phone, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.module_auxiliary.model.CallingViewModel$openAnalysisNew$result$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            String v1_2 = com.yunke.module_auxiliary.model.CallingViewModel.access$getAuthorization(this.this$0);
            String v3 = this.$userId;
            String v4 = this.$phone;
            this.label = 1;
            p6 = com.yunke.module_auxiliary.http.api.ApiServiceImpl.INSTANCE.openAnalysis(v1_2, v3, v4, this);
            if (p6 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return p6;
    }
}
