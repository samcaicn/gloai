package com.yunke.module_auxiliary.model;
final class CallingViewModel$getPlanCustomer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $phone;
    int label;
    final synthetic com.yunke.module_auxiliary.model.CallingViewModel this$0;

    public CallingViewModel$getPlanCustomer$1(String p1, com.yunke.module_auxiliary.model.CallingViewModel p2, kotlin.coroutines.Continuation p3)
    {
        this.$phone = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.module_auxiliary.model.CallingViewModel$getPlanCustomer$1(this.$phone, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.module_auxiliary.model.CallingViewModel$getPlanCustomer$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.yunke.module_auxiliary.model.CallingViewModel v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            String v1_2 = this.$phone;
            this.label = 1;
            p5 = com.yunke.module_auxiliary.http.api.ApiServiceImpl.INSTANCE.getPlanCustomer(v1_2, this);
            if (p5 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        com.yunke.module_auxiliary.model.CallingViewModel v0_2 = this.this$0;
        String v1_1 = this.$phone;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_auxiliary.http.bean.ResultBean) p5).getCode(), com.yunke.module_auxiliary.http.Status.SUCCESS.getType())) || (((com.yunke.module_auxiliary.http.bean.ResultBean) p5).getData() == null)) {
            v0_2.incomingCall(v1_1, "");
        } else {
            kotlin.Unit v5_5 = ((com.yunke.module_auxiliary.http.bean.ResultBean) p5).getData();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_5);
            v0_2.incomingCall(v1_1, ((com.yunke.module_auxiliary.http.bean.CustomerBean) v5_5).getId());
        }
        return kotlin.Unit.INSTANCE;
    }
}
