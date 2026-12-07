package com.yunke.module_auxiliary.model;
final class CallingViewModel$incomingCall$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $customerId;
    final synthetic String $phone;
    int label;
    final synthetic com.yunke.module_auxiliary.model.CallingViewModel this$0;

    public CallingViewModel$incomingCall$1(String p1, String p2, com.yunke.module_auxiliary.model.CallingViewModel p3, kotlin.coroutines.Continuation p4)
    {
        this.$phone = p1;
        this.$customerId = p2;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.module_auxiliary.model.CallingViewModel$incomingCall$1(this.$phone, this.$customerId, this.this$0, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.module_auxiliary.model.CallingViewModel$incomingCall$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v1_0 = this.label;
        int v2 = 1;
        if (!v1_0) {
            kotlin.ResultKt.throwOnFailure(p6);
            boolean v1_10 = this.$phone;
            int v3_8 = this.$customerId;
            this.label = 1;
            p6 = com.yunke.module_auxiliary.http.api.ApiServiceImpl.INSTANCE.incomingCall(v1_10, v3_8, this);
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
        androidx.lifecycle.MutableLiveData v0_2 = this.this$0;
        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_auxiliary.http.bean.ResultBean) p6).getCode(), com.yunke.module_auxiliary.http.Status.SUCCESS.getType())) {
            int v3_4;
            boolean v1_3 = v0_2.getLeadsIdLd();
            int v3_3 = ((com.yunke.module_auxiliary.http.bean.IncomingCallBean) ((com.yunke.module_auxiliary.http.bean.ResultBean) p6).getData());
            java.util.List v4 = 0;
            if (v3_3 == 0) {
                v3_4 = 0;
            } else {
                v3_4 = v3_3.getLeadsId();
            }
            int v3_7;
            v1_3.postValue(v3_4);
            boolean v1_4 = v0_2.getCustomerLd();
            int v3_6 = ((com.yunke.module_auxiliary.http.bean.IncomingCallBean) ((com.yunke.module_auxiliary.http.bean.ResultBean) p6).getData());
            if (v3_6 == 0) {
                v3_7 = 0;
            } else {
                v3_7 = v3_6.getData();
            }
            boolean v1_7;
            v1_4.postValue(v3_7);
            boolean v1_6 = ((com.yunke.module_auxiliary.http.bean.IncomingCallBean) ((com.yunke.module_auxiliary.http.bean.ResultBean) p6).getData());
            if (!v1_6) {
                v1_7 = 0;
            } else {
                v1_7 = v1_6.getLabel();
            }
            boolean v1_8 = ((java.util.Collection) v1_7);
            if ((v1_8) && (!v1_8.isEmpty())) {
                v2 = 0;
            }
            if (v2 == 0) {
                androidx.lifecycle.MutableLiveData v0_3 = v0_2.getLabelLd();
                com.yunke.module_auxiliary.http.bean.IncomingCallBean v6_6 = ((com.yunke.module_auxiliary.http.bean.IncomingCallBean) ((com.yunke.module_auxiliary.http.bean.ResultBean) p6).getData());
                if (v6_6 != null) {
                    v4 = v6_6.getLabel();
                }
                v0_3.postValue(v4);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
