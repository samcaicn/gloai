package com.yunke.module_base.vm;
final class BaseViewModel$httpRequest$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic kotlin.jvm.functions.Function1 $failure;
    final synthetic boolean $isDialogTips;
    final synthetic boolean $isMessage;
    final synthetic boolean $isShowDialog;
    final synthetic String $loadingMessage;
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
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;
    final synthetic com.yunke.module_base.vm.BaseViewModel this$0;

    public BaseViewModel$httpRequest$2(boolean p1, com.yunke.module_base.vm.BaseViewModel p2, String p3, kotlin.jvm.functions.Function2 p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function1 p6, boolean p7, boolean p8, kotlin.coroutines.Continuation p9)
    {
        this.$isShowDialog = p1;
        this.this$0 = p2;
        this.$loadingMessage = p3;
        this.$tryBlock = p4;
        this.$success = p5;
        this.$failure = p6;
        this.$isDialogTips = p7;
        this.$isMessage = p8;
        super(2, p9);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.module_base.vm.BaseViewModel$httpRequest$2 v0_1 = new com.yunke.module_base.vm.BaseViewModel$httpRequest$2(this.$isShowDialog, this.this$0, this.$loadingMessage, this.$tryBlock, this.$success, this.$failure, this.$isDialogTips, this.$isMessage, p12);
        v0_1.L$0 = p11;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.module_base.vm.BaseViewModel$httpRequest$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p24)
    {
        Object v4_0;
        com.yunke.lib_http.bean.ResultBean v12_2;
        boolean v7_2;
        Throwable v0_14;
        kotlin.jvm.functions.Function1 v13_1;
        boolean v11_1;
        com.yunke.module_base.view.activity.bean.TipMsgBean v10_2;
        com.yunke.module_base.vm.BaseViewModel v15_1;
        int v6_3;
        Throwable v0_23;
        String v14_1;
        int v2_5 = ((kotlinx.coroutines.CoroutineScope) this.L$0);
        Object v3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Throwable v0_30 = this.label;
        try {
            if (v0_30 == null) {
                kotlin.ResultKt.throwOnFailure(p24);
                boolean v11_0 = this.$tryBlock;
                if (this.$isShowDialog) {
                    this.this$0.getShowLoading().postValue(this.$loadingMessage);
                }
                this.L$0 = v2_5;
                this.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_5);
                this.I$0 = 0;
                this.label = 1;
                v0_23 = v11_0.invoke(v2_5, this);
                if (v0_23 != v3) {
                    Throwable v0_26 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v0_23));
                    v4_0 = v0_26;
                    v15_1 = this.this$0;
                    v11_1 = this.$isShowDialog;
                    v14_1 = this.$loadingMessage;
                    v13_1 = this.$failure;
                    v10_2 = this.$isDialogTips;
                    v7_2 = this.$isMessage;
                    if (!kotlin.Result.isSuccess-impl(v4_0)) {
                        Throwable v0_16 = this.this$0;
                        androidx.lifecycle.MutableLiveData v5_6 = this.$failure;
                        int v6_0 = this.$isShowDialog;
                        boolean v7_1 = this.$loadingMessage;
                        int v8_2 = kotlin.Result.exceptionOrNull-impl(v4_0);
                        if (v8_2 != 0) {
                            if (!(v8_2 instanceof java.net.UnknownHostException)) {
                                v0_16.getTipMsgLd().postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(0, v8_2.getMessage(), 0, 0, 13, 0));
                            }
                            v5_6.invoke(com.yunke.lib_http.http.ExceptionHandle.INSTANCE.handleException(v8_2));
                            this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_5);
                            this.L$1 = v4_0;
                            this.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v8_2);
                            this.I$0 = 0;
                            this.label = 4;
                            if (v0_16.requestComplete(v6_0, v7_1, this) == v3) {
                                return v3;
                            }
                        }
                    } else {
                        v12_2 = ((com.yunke.lib_http.bean.ResultBean) v4_0);
                        try {
                            int v6_2 = new com.yunke.module_base.vm.BaseViewModel$httpRequest$2$2$1$1(this.$success, 0);
                            this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_5);
                            this.L$1 = v4_0;
                            this.L$2 = v15_1;
                            this.L$3 = v14_1;
                            this.L$4 = v13_1;
                            this.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v12_2);
                            this.L$6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_5);
                            this.Z$0 = v11_1;
                            this.Z$1 = v10_2;
                            this.Z$2 = v7_2;
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.label = 2;
                        } catch (Throwable v0_5) {
                            v6_3 = 0;
                            Throwable v0_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
                            Throwable v0_7 = kotlin.Result.exceptionOrNull-impl(v0_4);
                            if (v0_7 != null) {
                                com.yunke.lib_common.util.LogUtil.w("请求code错误 手动抛异常 ApiException", String.valueOf(v0_7));
                                v13_1.invoke(com.yunke.lib_http.http.ExceptionHandle.INSTANCE.handleException(v0_7));
                                if (v10_2 == null) {
                                    if (v7_2) {
                                        v15_1.getToastLd().postValue(v0_7.getMessage());
                                    }
                                } else {
                                    v15_1.getTipMsgLd().postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(0, v0_7.getMessage(), 0, 0, 13, 0));
                                }
                            }
                            this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_5);
                            this.L$1 = v4_0;
                            this.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v12_2);
                            this.L$3 = 0;
                            this.L$4 = 0;
                            this.L$5 = 0;
                            this.L$6 = 0;
                            this.I$0 = v6_3;
                            this.label = 3;
                            if (v15_1.requestComplete(v11_1, v14_1, this) != v3) {
                                v0_14 = v4_0;
                                v4_0 = v0_14;
                            }
                        }
                        if (com.yunke.module_base.http.HttpScope.INSTANCE.executeResponse(v12_2, v6_2, this) != v3) {
                            v6_3 = 0;
                            v0_4 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        }
                    }
                } else {
                    return v3;
                }
            } else {
                if (v0_30 == 1) {
                    kotlin.ResultKt.throwOnFailure(p24);
                    v0_23 = p24;
                } else {
                    if (v0_30 == 2) {
                        v6_3 = this.I$0;
                        v7_2 = this.Z$2;
                        v10_2 = this.Z$1;
                        v11_1 = this.Z$0;
                        v12_2 = ((com.yunke.lib_http.bean.ResultBean) this.L$5);
                        v13_1 = ((kotlin.jvm.functions.Function1) this.L$4);
                        v14_1 = ((String) this.L$3);
                        v15_1 = ((com.yunke.module_base.vm.BaseViewModel) this.L$2);
                        v4_0 = this.L$1;
                        kotlin.ResultKt.throwOnFailure(p24);
                    } else {
                        if (v0_30 == 3) {
                            v0_14 = this.L$1;
                            kotlin.ResultKt.throwOnFailure(p24);
                        } else {
                            if (v0_30 != 4) {
                                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                                return 0;
                            } else {
                                kotlin.ResultKt.throwOnFailure(p24);
                            }
                        }
                    }
                }
            }
        } catch (Throwable v0_27) {
            v0_26 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_27));
        } catch (Throwable v0_5) {
        }
        return kotlin.Unit.INSTANCE;
    }
}
