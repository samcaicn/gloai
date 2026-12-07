package com.yunke.lib_call.window.idle;
final class IdleViewModel$received$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic long $bookingTime;
    final synthetic String $cellphone;
    final synthetic Integer $customerGroupId;
    final synthetic long $dbId;
    final synthetic String $dialogueSummary;
    final synthetic Integer $fallbackTipType;
    final synthetic String $nextContactTime;
    final synthetic Integer $progress;
    final synthetic String $taskSubId;
    final synthetic java.util.List $typeList;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final synthetic com.yunke.lib_call.window.idle.IdleViewModel this$0;

    public IdleViewModel$received$1(long p1, String p3, com.yunke.lib_call.window.idle.IdleViewModel p4, java.util.List p5, Integer p6, String p7, Integer p8, long p9, String p11, Integer p12, String p13, kotlin.coroutines.Continuation p14)
    {
        this.$dbId = p1;
        this.$taskSubId = p3;
        this.this$0 = p4;
        this.$typeList = p5;
        this.$fallbackTipType = p6;
        this.$cellphone = p7;
        this.$customerGroupId = p8;
        this.$bookingTime = p9;
        this.$dialogueSummary = p11;
        this.$progress = p12;
        this.$nextContactTime = p13;
        super(2, p14);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p16, kotlin.coroutines.Continuation p17)
    {
        return new com.yunke.lib_call.window.idle.IdleViewModel$received$1(this.$dbId, this.$taskSubId, this.this$0, this.$typeList, this.$fallbackTipType, this.$cellphone, this.$customerGroupId, this.$bookingTime, this.$dialogueSummary, this.$progress, this.$nextContactTime, p17);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.idle.IdleViewModel$received$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p26)
    {
        kotlin.Unit v3_5;
        int v2_4;
        Integer v0_6;
        kotlin.Unit v16_1;
        Integer v0_14;
        Object v1_12;
        com.yunke.lib_call.window.idle.IdleViewModel$received$1 v7_0 = this;
        Object v11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Integer v0_12 = this.label;
        if (v0_12 == null) {
            kotlin.ResultKt.throwOnFailure(p26);
            Integer v0_2 = com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.query(this.$dbId);
            Object v1_2 = this.$taskSubId;
            if (v1_2 == null) {
                if (v0_2 != null) {
                    v1_2 = v0_2.getTaskSubId();
                    if (v1_2 != null) {
                        if (v1_2.length() != 0) {
                            v3_5 = v1_2;
                            String v4_2;
                            v2_4 = com.yunke.lib_call.window.idle.IdleViewModel.access$getTipType(this.this$0, this.$typeList, this.$fallbackTipType);
                            if (v0_2 == null) {
                                v4_2 = "";
                            } else {
                                v4_2 = v0_2.getActionId();
                                if (v4_2 == null) {
                                }
                            }
                            int v5_1 = this.$cellphone;
                            long v6_1 = this.$customerGroupId;
                            kotlin.Unit v16_0 = this.$bookingTime;
                            String v9_0 = this.$dialogueSummary;
                            this.L$0 = v0_2;
                            this.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v3_5);
                            this.I$0 = v2_4;
                            this.I$1 = 1;
                            this.label = 1;
                            v16_1 = v0_2;
                            v0_14 = qe.a.f0(v4_2, v2_4, v3_5, v5_1, 1, v6_1, v16_0, v9_0, this);
                            v7_0 = this;
                            if (v0_14 != v11) {
                                v1_12 = 1;
                                int v22;
                                String v4_4 = v7_0.$dbId;
                                long v6_2 = v7_0.this$0;
                                int v8_6 = v7_0.$cellphone;
                                String v9_1 = v7_0.$customerGroupId;
                                String v10_5 = v7_0.$progress;
                                int v15_2 = v7_0.$nextContactTime;
                                Long v12_4 = v7_0.$bookingTime;
                                com.yunke.lib_http.bean.ResultBean v19_1 = ((com.yunke.lib_http.bean.ResultBean) v0_14);
                                String v26_1 = v3_5;
                                if (kotlin.jvm.internal.Intrinsics.areEqual(v19_1.getCode(), "0")) {
                                    v22 = 0;
                                } else {
                                    v22 = 0;
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v19_1.getCode(), com.yunke.lib_http.enums.Status.SUCCESS.getType())) {
                                        v6_2.getSaveLd().postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                                if (v1_12 != null) {
                                    com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.updateReceivedStatus(v4_4, 1);
                                }
                                kotlin.Unit v3_3;
                                if (v8_6 != 0) {
                                    v3_3 = v8_6;
                                } else {
                                    v3_3 = "";
                                }
                                int v8_2;
                                if (v10_5 == null) {
                                    int v8_0;
                                    if (v16_1 == null) {
                                        v8_0 = 0;
                                    } else {
                                        v8_0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v16_1.getProgress());
                                    }
                                    if (v8_0 == 0) {
                                        v8_2 = v22;
                                    } else {
                                        v8_2 = v8_0.intValue();
                                    }
                                } else {
                                    v8_2 = v10_5.intValue();
                                }
                                String v10_0;
                                if (v15_2 == 0) {
                                    v10_0 = 0;
                                } else {
                                    v10_0 = kotlin.text.StringsKt.trim(v15_2).toString();
                                }
                                if (v10_0 == null) {
                                    v10_0 = "";
                                }
                                if (v10_0.length() == 0) {
                                    String v13_0;
                                    if (v12_4 <= 0) {
                                        v13_0 = "";
                                    } else {
                                        v13_0 = com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(kotlin.coroutines.jvm.internal.Boxing.boxLong(v12_4), new String[] {"yyyy-MM-dd HH:mm:ss"}));
                                    }
                                    v10_0 = v13_0;
                                }
                                v7_0.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v16_1);
                                v7_0.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v26_1);
                                v7_0.L$2 = v0_14;
                                v7_0.L$3 = v6_2;
                                v7_0.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v19_1);
                                v7_0.I$0 = v2_4;
                                v7_0.I$1 = v1_12;
                                v7_0.I$2 = v22;
                                v7_0.label = 2;
                                v0_6 = v6_2;
                                if (com.yunke.lib_call.window.idle.IdleViewModel.access$syncCustomerCrmFromIdle(v0_6, v4_4, v3_3, v9_1, v8_2, v10_0, v7_0) != v11) {
                                    int v15_0;
                                    Object v1_7 = v0_6.getToastLd();
                                    int v2_1 = v0_6.getContext();
                                    if (v2_1 == 0) {
                                        v15_0 = 0;
                                    } else {
                                        v15_0 = v2_1.getString(com.yunke.lib_common.R$string.save_success);
                                    }
                                    v1_7.postValue(v15_0);
                                    v0_6.getSaveLd().postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                                } else {
                                    return v11;
                                }
                            }
                            return kotlin.Unit.INSTANCE;
                        } else {
                            v1_2 = 0;
                        }
                    }
                }
                v3_5 = 0;
            } else {
                if (v1_2.length() == 0) {
                    v1_2 = 0;
                }
                if (v1_2 == null) {
                }
            }
        } else {
            if (v0_12 == 1) {
                Integer v0_15 = this.I$1;
                Object v1_13 = this.I$0;
                int v2_6 = ((String) this.L$1);
                kotlin.Unit v3_7 = ((com.yunke.module_db.bean.CallRecordDbBean) this.L$0);
                kotlin.ResultKt.throwOnFailure(p26);
                v16_1 = v3_7;
                v3_5 = v2_6;
                v2_4 = v1_13;
                v1_12 = v0_15;
                v0_14 = p26;
            } else {
                if (v0_12 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v0_6 = ((com.yunke.lib_call.window.idle.IdleViewModel) this.L$3);
                    Object v1 = ((com.yunke.module_db.bean.CallRecordDbBean) this.L$0);
                    kotlin.ResultKt.throwOnFailure(p26);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
