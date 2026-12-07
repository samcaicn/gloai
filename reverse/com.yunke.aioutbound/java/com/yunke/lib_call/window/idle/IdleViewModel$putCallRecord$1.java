package com.yunke.lib_call.window.idle;
final class IdleViewModel$putCallRecord$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic long $dbId;
    final synthetic boolean $dismissUi;
    final synthetic Integer $fallbackTipType;
    final synthetic boolean $isOrdinary;
    final synthetic String $nextContactTime;
    final synthetic String $normalTag;
    final synthetic Integer $progress;
    final synthetic String $summary;
    final synthetic String $taskSubId;
    final synthetic java.util.List $typeList;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.lib_call.window.idle.IdleViewModel this$0;

    public IdleViewModel$putCallRecord$1(com.yunke.lib_call.window.idle.IdleViewModel p1, String p2, long p3, java.util.List p5, Integer p6, String p7, String p8, boolean p9, String p10, Integer p11, boolean p12, kotlin.coroutines.Continuation p13)
    {
        this.this$0 = p1;
        this.$taskSubId = p2;
        this.$dbId = p3;
        this.$typeList = p5;
        this.$progress = p6;
        this.$nextContactTime = p7;
        this.$summary = p8;
        this.$isOrdinary = p9;
        this.$normalTag = p10;
        this.$fallbackTipType = p11;
        this.$dismissUi = p12;
        super(2, p13);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p15, kotlin.coroutines.Continuation p16)
    {
        return new com.yunke.lib_call.window.idle.IdleViewModel$putCallRecord$1(this.this$0, this.$taskSubId, this.$dbId, this.$typeList, this.$progress, this.$nextContactTime, this.$summary, this.$isOrdinary, this.$normalTag, this.$fallbackTipType, this.$dismissUi, p16);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.idle.IdleViewModel$putCallRecord$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p18)
    {
        Object v0_2;
        com.yunke.lib_call.window.idle.IdleViewModel$putCallRecord$1 v5_0 = this;
        Object v12 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v0_3 = this.label;
        if (v0_3 == null) {
            kotlin.ResultKt.throwOnFailure(p18);
            Object v0_9 = this.this$0;
            String v1_0 = this.$taskSubId;
            String v2_0 = this.$dbId;
            String v4_0 = this.$typeList;
            String v6_1 = this.$nextContactTime;
            java.util.List v7_1 = this.$summary;
            Integer v8_1 = this.$isOrdinary;
            com.yunke.module_db.manage.CallRecordDbManage v9_1 = this.$normalTag;
            com.yunke.lib_call.window.idle.IdleViewModel$putCallRecord$1 v11_0 = this.$progress;
            String v10_1 = this.$fallbackTipType;
            this.label = 1;
            v0_2 = v0_9.getCallRecord(v1_0, v2_0, v4_0, v11_0, v6_1, v7_1, v8_1, v9_1, v10_1, this);
            v5_0 = this;
            if (v0_2 != v12) {
                Object v0_4 = ((com.yunke.module_db.bean.CallRecordDbBean) v0_2);
                if (v0_4 != null) {
                    String v1_2 = v5_0.$dbId;
                    String v3_0 = v5_0.this$0;
                    String v4_1 = v5_0.$summary;
                    String v6_2 = v5_0.$taskSubId;
                    java.util.List v7_2 = v5_0.$typeList;
                    Integer v8_2 = v5_0.$fallbackTipType;
                    String v10_2 = com.yunke.lib_call.window.idle.IdleViewModel.access$getIntention$p(v3_0);
                    if (v4_1 == null) {
                        v4_1 = "";
                    }
                    com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.updateIntention(v1_2, v10_2, v4_1);
                    if (v6_2.length() > 0) {
                        String v4_4;
                        com.yunke.lib_call.postcall.DefaultDataReportService.a.getClass();
                        String v1_3 = com.yunke.lib_call.postcall.DefaultDataReportService.n(v1_2);
                        if (v1_3 == null) {
                            v4_4 = 0;
                        } else {
                            String v1_4 = v1_3.d;
                            if (v1_4 == null) {
                            } else {
                                v4_4 = v1_4.getWechatNumber();
                            }
                        }
                        String v2_1 = v0_4;
                        String v1_7 = v2_1.getActionId();
                        String v3_1 = com.yunke.lib_call.window.idle.IdleViewModel.access$getTipType1(v3_0, v7_2, v8_2);
                        v5_0.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_1);
                        v5_0.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v4_4);
                        v5_0.I$0 = 0;
                        v5_0.label = 2;
                        if (qe.a.y0(v1_7, v6_2, v3_1, v4_4, v5_0) == v12) {
                            return v12;
                        }
                    }
                }
            }
        } else {
            if (v0_3 == 1) {
                kotlin.ResultKt.throwOnFailure(p18);
                v0_2 = p18;
            } else {
                if (v0_3 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    Object v0 = ((com.yunke.module_db.bean.CallRecordDbBean) this.L$0);
                    kotlin.ResultKt.throwOnFailure(p18);
                }
            }
        }
        v5_0.this$0.getDismissLoading().postValue(0);
        if (v5_0.$dismissUi) {
            v5_0.this$0.getBackLd().postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
        }
        return kotlin.Unit.INSTANCE;
    }
}
