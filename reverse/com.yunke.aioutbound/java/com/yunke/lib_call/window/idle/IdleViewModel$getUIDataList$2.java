package com.yunke.lib_call.window.idle;
final class IdleViewModel$getUIDataList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic android.content.Context $context;
    final synthetic kotlin.jvm.functions.Function0 $isAnalyzeCompleted;
    final synthetic String $phone;
    int I$0;
    private synthetic Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final synthetic com.yunke.lib_call.window.idle.IdleViewModel this$0;

    public IdleViewModel$getUIDataList$2(com.yunke.lib_call.window.idle.IdleViewModel p1, android.content.Context p2, String p3, kotlin.jvm.functions.Function0 p4, kotlin.coroutines.Continuation p5)
    {
        this.this$0 = p1;
        this.$context = p2;
        this.$phone = p3;
        this.$isAnalyzeCompleted = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.lib_call.window.idle.IdleViewModel$getUIDataList$2 v0_1 = new com.yunke.lib_call.window.idle.IdleViewModel$getUIDataList$2(this.this$0, this.$context, this.$phone, this.$isAnalyzeCompleted, p8);
        v0_1.L$0 = p7;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.idle.IdleViewModel$getUIDataList$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v12_24;
        com.yunke.lib_call.window.idle.IdleViewModel v9_0;
        com.yunke.lib_call.window.idle.IdleViewModel v8_0;
        String v4_2;
        String v7_1;
        String v0_4;
        int v2_1;
        com.yunke.lib_call.window.idle.IdleViewModel v8_2;
        String v1_1;
        int v2_6;
        com.yunke.lib_call.window.idle.IdleViewModel v10_0;
        String v7_3;
        String v0_1 = ((kotlinx.coroutines.CoroutineScope) this.L$0);
        String v1_13 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_7 = this.label;
        String v5 = 0;
        String v6_1 = 1;
        try {
            if (v2_7 == 0) {
                kotlin.ResultKt.throwOnFailure(p12);
                v10_0 = this.this$0;
                v9_0 = this.$phone;
                v8_0 = this.$isAnalyzeCompleted;
                v10_0.getShowLoading().postValue(this.$context.getString(com.yunke.lib_common.R$string.under_analysis_please_wait_moment));
                this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_1);
                this.L$1 = v10_0;
                this.L$2 = v9_0;
                this.L$3 = v8_0;
                this.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_1);
                this.I$0 = 0;
                this.label = 1;
                if (com.yunke.lib_call.window.idle.IdleViewModel.access$getTagList(v10_0, this) != v1_13) {
                    v2_6 = 0;
                    v7_1 = v0_1;
                    this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_1);
                    this.L$1 = v10_0;
                    this.L$2 = v9_0;
                    this.L$3 = v8_0;
                    this.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v7_1);
                    this.I$0 = v2_6;
                    this.label = 2;
                    if (com.yunke.lib_call.window.idle.IdleViewModel.access$getGroupList(v10_0, this) != v1_13) {
                        v12_24 = v2_6;
                        v4_2 = v7_1;
                        v7_3 = v8_0;
                        v8_2 = v9_0;
                        v2_1 = v10_0;
                        this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_1);
                        this.L$1 = v2_1;
                        this.L$2 = v8_2;
                        this.L$3 = v7_3;
                        this.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v4_2);
                        this.I$0 = v12_24;
                        this.label = 3;
                        if (com.yunke.lib_call.window.idle.IdleViewModel.access$allProgresses(v2_1, this) != v1_13) {
                            v0_4 = v7_3;
                            v1_1 = v8_2;
                            Object v12_2 = com.yunke.module_db.manage.CustomerDbManage.INSTANCE.query(v1_1);
                            if ((v12_2 == null) || ((((java.util.Collection) v12_2).isEmpty() ^ v6_1) != v6_1)) {
                                v2_1.getCustomerLd().postValue(0);
                            } else {
                                v2_1.getCustomerLd().postValue(kotlin.collections.CollectionsKt.first(v12_2));
                            }
                            com.yunke.lib_call.window.idle.IdleViewModel.access$getPhoneConf(v2_1);
                            if (((Boolean) v0_4.invoke()).booleanValue()) {
                                v2_1.getDismissLoading().postValue(0);
                            }
                            Object v12_12 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } else {
                            return v1_13;
                        }
                    } else {
                        return v1_13;
                    }
                } else {
                    return v1_13;
                }
            } else {
                if (v2_7 == 1) {
                    v2_6 = this.I$0;
                    v7_1 = ((kotlinx.coroutines.CoroutineScope) this.L$4);
                    v8_0 = ((kotlin.jvm.functions.Function0) this.L$3);
                    v9_0 = ((String) this.L$2);
                    v10_0 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.L$1);
                    kotlin.ResultKt.throwOnFailure(p12);
                } else {
                    if (v2_7 == 2) {
                        int v2_8 = this.I$0;
                        v4_2 = ((kotlinx.coroutines.CoroutineScope) this.L$4);
                        v7_3 = ((kotlin.jvm.functions.Function0) this.L$3);
                        v8_2 = ((String) this.L$2);
                        com.yunke.lib_call.window.idle.IdleViewModel v9_3 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.L$1);
                        kotlin.ResultKt.throwOnFailure(p12);
                        v12_24 = v2_8;
                        v2_1 = v9_3;
                    } else {
                        if (v2_7 != 3) {
                            br2.j("call to \'resume\' before \'invoke\' with coroutine");
                            return 0;
                        } else {
                            v0_4 = ((kotlin.jvm.functions.Function0) this.L$3);
                            v1_1 = ((String) this.L$2);
                            v2_1 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.L$1);
                            kotlin.ResultKt.throwOnFailure(p12);
                        }
                    }
                }
            }
        } catch (Object v12_10) {
            v12_12 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v12_10));
        }
        String v0_5 = this.this$0;
        String v11_2 = this.$context;
        Object v12_14 = kotlin.Result.exceptionOrNull-impl(v12_12);
        if (v12_14 != null) {
            v0_5.getDismissLoading().postValue(0);
            String v1_8 = v0_5.getTAG();
            v1_8.getClass();
            qq0.s("挂机弹屏 UI 数据异常 source=", com.yunke.lib_call.window.idle.IdleViewModel.access$getCancelSource$p(v0_5), " message=", v12_14.getMessage(), v1_8);
            if (!(v12_14 instanceof java.util.concurrent.CancellationException)) {
                String v1_10 = v0_5.getAnalyzeErrorLd();
                if (v11_2 != null) {
                    v5 = v11_2.getString(com.yunke.lib_common.R$string.ai_analyze_data_error_manual_submit);
                }
                v1_10.postValue(v5);
                String v11_3 = v0_5.getTAG();
                v11_3.getClass();
                qq0.s("挂机弹屏数据异常 source=", com.yunke.lib_call.window.idle.IdleViewModel.access$getCancelSource$p(v0_5), " message=", v12_14.getMessage(), v11_3);
            } else {
                String v11_4 = v0_5.getTAG();
                v11_4.getClass();
                qq0.s("挂机弹屏协程取消 source=", com.yunke.lib_call.window.idle.IdleViewModel.access$getCancelSource$p(v0_5), " message=", v12_14.getMessage(), v11_4);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
