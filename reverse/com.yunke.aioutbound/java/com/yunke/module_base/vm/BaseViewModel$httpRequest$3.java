package com.yunke.module_base.vm;
final class BaseViewModel$httpRequest$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic boolean $isShowDialog;
    final synthetic String $loadingMessage;
    final synthetic kotlin.jvm.functions.Function2 $tryBlock;
    int I$0;
    private synthetic Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.module_base.vm.BaseViewModel this$0;

    public BaseViewModel$httpRequest$3(boolean p1, com.yunke.module_base.vm.BaseViewModel p2, String p3, kotlin.jvm.functions.Function2 p4, kotlin.coroutines.Continuation p5)
    {
        this.$isShowDialog = p1;
        this.this$0 = p2;
        this.$loadingMessage = p3;
        this.$tryBlock = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.module_base.vm.BaseViewModel$httpRequest$3 v0_1 = new com.yunke.module_base.vm.BaseViewModel$httpRequest$3(this.$isShowDialog, this.this$0, this.$loadingMessage, this.$tryBlock, p8);
        v0_1.L$0 = p7;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.module_base.vm.BaseViewModel$httpRequest$3) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        androidx.lifecycle.MutableLiveData v0_1 = ((kotlinx.coroutines.CoroutineScope) this.L$0);
        Boolean v1_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = this.label;
        int v4 = 1;
        try {
            if (v2_1 == null) {
                kotlin.ResultKt.throwOnFailure(p9);
                kotlin.jvm.functions.Function2 v6 = this.$tryBlock;
                if (this.$isShowDialog) {
                    this.this$0.getShowLoading().postValue(this.$loadingMessage);
                }
                this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_1);
                this.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_1);
                this.I$0 = 0;
                this.label = 1;
                p9 = v6.invoke(v0_1, this);
                if (p9 != v1_0) {
                    Boolean v9_6 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) p9));
                } else {
                    return v1_0;
                }
            } else {
                if (v2_1 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(p9);
                }
            }
        } catch (Boolean v9_4) {
            v9_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v9_4));
        }
        Boolean v1_1 = this.this$0;
        if (kotlin.Result.isSuccess-impl(v9_6)) {
            com.yunke.lib_http.bean.ResultBean v5_3 = ((com.yunke.lib_http.bean.ResultBean) v9_6);
            if (this.$isShowDialog) {
                v1_1.getDismissLoading().postValue(this.$loadingMessage);
            }
            androidx.lifecycle.MutableLiveData v0_5 = v1_1.getHttpLiveData();
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getCode(), com.yunke.lib_http.enums.Status.SUCCESS.getType())) && (!v5_3.getSuccess())) {
                v4 = 0;
            }
            v0_5.postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4));
        }
        Boolean v1_6 = this.this$0;
        if (kotlin.Result.exceptionOrNull-impl(v9_6) != null) {
            if (this.$isShowDialog) {
                v1_6.getDismissLoading().postValue(this.$loadingMessage);
            }
            v1_6.getHttpLiveData().postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
        }
        return kotlin.Unit.INSTANCE;
    }
}
