package com.yunke.auxiliary.model;
final class CallingViewModel$getPlanCustomer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $phone;
    int label;
    final synthetic com.yunke.auxiliary.model.CallingViewModel this$0;

    CallingViewModel$getPlanCustomer$1(String p1, com.yunke.auxiliary.model.CallingViewModel p2, kotlin.coroutines.Continuation p3)
    {
        this.$phone = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return ((kotlin.coroutines.Continuation) new com.yunke.auxiliary.model.CallingViewModel$getPlanCustomer$1(this.$phone, this.this$0, p4));
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.auxiliary.model.CallingViewModel$getPlanCustomer$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            String v1_6 = this.$phone;
            this.label = 1;
            p7 = com.yunke.auxiliary.http.api.ApiServiceImpl.INSTANCE.getPlanCustomer(v1_6, ((kotlin.coroutines.Continuation) this));
            if (p7 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p7);
            }
        }
        androidx.lifecycle.MutableLiveData v0_2 = this.this$0;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.auxiliary.http.bean.ResultBean) p7).getCode(), com.yunke.auxiliary.http.Status.SUCCESS.getType())) || (((com.yunke.auxiliary.http.bean.ResultBean) p7).getData() == null)) {
            String v1_4 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(v0_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "access$getTAG$p(...)");
            com.yunke.auxiliary.util.LogUtil.w(v1_4, new StringBuilder("getPlanCustomer failed: code=").append(((com.yunke.auxiliary.http.bean.ResultBean) p7).getCode()).append(", message=").append(((com.yunke.auxiliary.http.bean.ResultBean) p7).getMessage()).toString());
            v0_2.getCustomerLd().postValue(0);
        } else {
            String v1_5 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(v0_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "access$getTAG$p(...)");
            com.yunke.auxiliary.util.LogUtil.w(v1_5, new StringBuilder("getPlanCustomer success: ").append(((com.yunke.auxiliary.http.bean.ResultBean) p7).getData()).append(", code=").append(((com.yunke.auxiliary.http.bean.ResultBean) p7).getCode()).toString());
            v0_2.getCustomerLd().postValue(((com.yunke.auxiliary.http.bean.ResultBean) p7).getData());
        }
        return kotlin.Unit.INSTANCE;
    }
}
