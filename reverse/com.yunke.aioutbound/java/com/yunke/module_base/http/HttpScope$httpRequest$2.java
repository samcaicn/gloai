package com.yunke.module_base.http;
final class HttpScope$httpRequest$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic androidx.lifecycle.MutableLiveData $dismissLoading;
    final synthetic kotlin.jvm.functions.Function1 $failure;
    final synthetic boolean $isShowDialog;
    final synthetic String $loadingMessage;
    final synthetic kotlinx.coroutines.CoroutineScope $scope;
    final synthetic androidx.lifecycle.MutableLiveData $showLoading;
    final synthetic androidx.lifecycle.MutableLiveData $showMessage;
    final synthetic kotlin.jvm.functions.Function1 $success;
    final synthetic kotlin.jvm.functions.Function2 $tryBlock;
    int I$0;
    int I$1;
    private synthetic Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    boolean Z$0;
    int label;

    public HttpScope$httpRequest$2(boolean p1, androidx.lifecycle.MutableLiveData p2, String p3, kotlin.jvm.functions.Function2 p4, androidx.lifecycle.MutableLiveData p5, kotlin.jvm.functions.Function1 p6, kotlin.jvm.functions.Function1 p7, androidx.lifecycle.MutableLiveData p8, kotlinx.coroutines.CoroutineScope p9, kotlin.coroutines.Continuation p10)
    {
        this.$isShowDialog = p1;
        this.$showLoading = p2;
        this.$loadingMessage = p3;
        this.$tryBlock = p4;
        this.$dismissLoading = p5;
        this.$success = p6;
        this.$failure = p7;
        this.$showMessage = p8;
        this.$scope = p9;
        super(2, p10);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.module_base.http.HttpScope$httpRequest$2 v0_1 = new com.yunke.module_base.http.HttpScope$httpRequest$2(this.$isShowDialog, this.$showLoading, this.$loadingMessage, this.$tryBlock, this.$dismissLoading, this.$success, this.$failure, this.$showMessage, this.$scope, p13);
        v0_1.L$0 = p12;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.module_base.http.HttpScope$httpRequest$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p17)
    {
        kotlin.jvm.functions.Function1 v5_1;
        String v8_1;
        String v2_4;
        String v0_18;
        androidx.lifecycle.MutableLiveData v9_1;
        kotlinx.coroutines.CoroutineScope v3_1;
        int v4_1;
        Object v10_0;
        String v2_2 = ((kotlinx.coroutines.CoroutineScope) this.L$0);
        kotlinx.coroutines.CoroutineScope v3_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v0_25 = this.label;
        try {
            if (v0_25 == null) {
                kotlin.ResultKt.throwOnFailure(p17);
                Object v10_1 = this.$tryBlock;
                if (this.$isShowDialog) {
                    this.$showLoading.postValue(this.$loadingMessage);
                }
                this.L$0 = v2_2;
                this.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_2);
                this.I$0 = 0;
                this.label = 1;
                v0_18 = v10_1.invoke(v2_2, this);
                if (v0_18 != v3_3) {
                    String v0_21 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v0_18));
                    v10_0 = v0_21;
                    String v8_3 = this.$isShowDialog;
                    v9_1 = this.$dismissLoading;
                    String v11 = this.$loadingMessage;
                    kotlin.jvm.functions.Function1 v12 = this.$failure;
                    androidx.lifecycle.MutableLiveData v13 = this.$showMessage;
                    kotlinx.coroutines.CoroutineScope v14 = this.$scope;
                    if (kotlin.Result.isSuccess-impl(v10_0)) {
                        com.yunke.lib_http.bean.ResultBean v15_2 = ((com.yunke.lib_http.bean.ResultBean) v10_0);
                        try {
                            int v4_6 = new com.yunke.module_base.http.HttpScope$httpRequest$2$2$1$1(this.$success, 0);
                            this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_2);
                            this.L$1 = v10_0;
                            this.L$2 = v9_1;
                            this.L$3 = v11;
                            this.L$4 = v12;
                            this.L$5 = v13;
                            this.L$6 = v14;
                            this.L$7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v15_2);
                            this.L$8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_2);
                            this.Z$0 = v8_3;
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.label = 2;
                        } catch (String v0_9) {
                            v2_4 = v8_3;
                            v8_1 = v11;
                            v5_1 = v12;
                            v4_1 = v13;
                            v3_1 = v14;
                            String v0_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_9));
                            String v0_12 = kotlin.Result.exceptionOrNull-impl(v0_8);
                            if (v0_12 != null) {
                                v5_1.invoke(com.yunke.lib_http.http.ExceptionHandle.INSTANCE.handleException(v0_12));
                                v4_1.postValue(v0_12.getMessage());
                                kotlinx.coroutines.CoroutineScopeKt.cancel$default(v3_1, 0, 1, 0);
                            }
                            if (v2_4 != null) {
                                v9_1.postValue(v8_1);
                            }
                        }
                        if (com.yunke.module_base.http.HttpScope.INSTANCE.executeResponse(v15_2, v4_6, this) != v3_3) {
                            v2_4 = v8_3;
                            v8_1 = v11;
                            v5_1 = v12;
                            v4_1 = v13;
                            v3_1 = v14;
                            v0_8 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } else {
                            return v3_3;
                        }
                    }
                } else {
                    return v3_3;
                }
            } else {
                if (v0_25 == 1) {
                    kotlin.ResultKt.throwOnFailure(p17);
                    v0_18 = p17;
                } else {
                    if (v0_25 != 2) {
                        br2.j("call to \'resume\' before \'invoke\' with coroutine");
                        return 0;
                    } else {
                        v2_4 = this.Z$0;
                        String v0 = ((com.yunke.lib_http.bean.ResultBean) this.L$7);
                        v3_1 = ((kotlinx.coroutines.CoroutineScope) this.L$6);
                        v4_1 = ((androidx.lifecycle.MutableLiveData) this.L$5);
                        v5_1 = ((kotlin.jvm.functions.Function1) this.L$4);
                        v8_1 = ((String) this.L$3);
                        v9_1 = ((androidx.lifecycle.MutableLiveData) this.L$2);
                        v10_0 = this.L$1;
                        kotlin.ResultKt.throwOnFailure(p17);
                    }
                }
            }
        } catch (String v0_22) {
            v0_21 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_22));
        } catch (String v0_9) {
        }
        String v0_14 = this.$isShowDialog;
        String v2_0 = this.$dismissLoading;
        kotlinx.coroutines.CoroutineScope v3_2 = this.$loadingMessage;
        int v4_3 = this.$showMessage;
        kotlinx.coroutines.CoroutineScope v1_1 = this.$scope;
        kotlin.jvm.functions.Function1 v5_2 = kotlin.Result.exceptionOrNull-impl(v10_0);
        if (v5_2 != null) {
            if (v0_14 != null) {
                v2_0.postValue(v3_2);
            }
            v4_3.postValue(v5_2.getMessage());
            kotlinx.coroutines.CoroutineScopeKt.cancel$default(v1_1, 0, 1, 0);
        }
        return kotlin.Unit.INSTANCE;
    }
}
