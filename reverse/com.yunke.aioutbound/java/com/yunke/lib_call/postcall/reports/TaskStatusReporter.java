package com.yunke.lib_call.postcall.reports;
public final class TaskStatusReporter {
    public static final kotlinx.coroutines.CoroutineScope f;
    public static final java.util.concurrent.ConcurrentHashMap$KeySetView g;
    public final gv3 a;
    public final com.yunke.lib_call.postcall.ReportStep b;
    public final String c;
    public volatile boolean d;
    public volatile Integer e;

    static TaskStatusReporter()
    {
        com.yunke.lib_call.postcall.reports.TaskStatusReporter.f = ax3.y(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0));
        com.yunke.lib_call.postcall.reports.TaskStatusReporter.g = java.util.concurrent.ConcurrentHashMap.newKeySet();
        return;
    }

    public TaskStatusReporter()
    {
        this(0, 1, 0);
        return;
    }

    public TaskStatusReporter(gv3 p1)
    {
        this.a = p1;
        this.b = com.yunke.lib_call.postcall.ReportStep.TASK_STATUS;
        this.c = "TaskStatusReporter";
        return;
    }

    public synthetic TaskStatusReporter(gv3 p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static final Object a(com.yunke.lib_call.postcall.reports.TaskStatusReporter p18, String p19, String p20, long p21, int p23, boolean p24, kotlin.coroutines.jvm.internal.ContinuationImpl p25)
    {
        String v3_1;
        String v2 = p18.c;
        if (!(p25 instanceof com.yunke.lib_call.postcall.reports.v)) {
            v3_1 = new com.yunke.lib_call.postcall.reports.v(p18, p25);
        } else {
            v3_1 = ((com.yunke.lib_call.postcall.reports.v) p25);
            int v4_10 = ((com.yunke.lib_call.postcall.reports.v) p25).label;
            if ((v4_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.v) p25).label = (v4_10 - -2147483648);
            }
        }
        int v8_2;
        Integer v10_1;
        boolean v9_0;
        int v11_0;
        boolean v9_1;
        int v11_1;
        int v4_0;
        int v11_2;
        String v0_13;
        Integer v12_1;
        boolean v6_1;
        Integer v13_0;
        Integer v13_1;
        boolean v6_3;
        int v4_7;
        int v4_9;
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v14_0;
        int v7_1;
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v14_1;
        int v7_3;
        int v15_0;
        String v3_7;
        Integer v10_0;
        int v8_0;
        int v15_1;
        int v15_2;
        int v8_1;
        String v0_2 = v3_1.result;
        kotlin.Unit v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_5 = v3_1.label;
        int v5_4 = 0;
        try {
            if (v4_5 == 0) {
                kotlin.ResultKt.throwOnFailure(v0_2);
                v8_1 = p21;
                v15_1 = p23;
                v6_3 = p24;
                v11_1 = kotlin.collections.CollectionsKt.arrayListOf(new String[] {p19, p19}));
                v14_1 = v3_1;
                v10_0 = 3;
                v7_3 = 0;
                v3_7 = p19;
                v4_9 = p20;
                if (v7_3 >= v10_0) {
                    v1_1 = kotlin.Unit.INSTANCE;
                } else {
                    try {
                        Integer v13_4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v15_1);
                        v14_1.L$0 = v3_7;
                        v14_1.L$1 = v4_9;
                        v14_1.L$2 = v11_1;
                        v14_1.J$0 = v8_1;
                        v14_1.I$0 = v15_1;
                        v14_1.Z$0 = v6_3;
                        v14_1.I$1 = v10_0;
                        v14_1.I$2 = v7_3;
                        v14_1.I$3 = v7_3;
                        v14_1.I$4 = v5_4;
                        v14_1.label = 1;
                        int v5_1 = v7_3;
                        int v16_0 = v10_0;
                        v10_0 = com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED;
                        boolean v17_1 = v6_3;
                        boolean v6_0 = qe.a;
                        try {
                            v0_2 = v6_0.x0("", v8_1, v10_0, v11_1, 0, v13_4, v14_1);
                        } catch (String v0_1) {
                            v7_1 = v3_7;
                            v6_1 = v4_9;
                            v3_1 = v14_1;
                            v12_1 = v15_1;
                            v10_0 = v16_0;
                            v4_0 = 0;
                            v13_0 = v8_1;
                            v15_0 = v11_1;
                            v11_0 = v17_1;
                            v8_0 = v5_1;
                            v9_0 = v8_0;
                            String v19_1 = v3_1;
                            int v20_1 = v4_0;
                            s12.s("未接通原因补报异常 attempt=", (v8_0 + 1), " err=", v0_1.getMessage(), v2);
                            v3_1 = v19_1;
                            String v0_11 = v20_1;
                            v4_7 = v9_0;
                            v9_1 = v11_0;
                            if (v8_0 >= 2) {
                                v6_3 = v9_1;
                                v8_1 = v13_0;
                                v11_1 = v15_0;
                                v14_0 = v6_1;
                                v0_13 = v3_1;
                                v3_7 = v7_1;
                                v15_1 = v12_1;
                                v7_3 = (v4_7 + 1);
                                v4_9 = v14_0;
                                v5_4 = 0;
                                v14_1 = v0_13;
                            } else {
                                v3_1.L$0 = v7_1;
                                v3_1.L$1 = v6_1;
                                v3_1.L$2 = v15_0;
                                v3_1.J$0 = v13_0;
                                v3_1.I$0 = v12_1;
                                v3_1.Z$0 = v9_1;
                                v3_1.I$1 = v10_0;
                                v3_1.I$2 = v4_7;
                                v3_1.I$3 = v8_0;
                                v3_1.I$4 = v0_11;
                                v3_1.label = 2;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v3_1) != v1_1) {
                                    v8_2 = v10_0;
                                    v10_1 = v12_1;
                                    v11_2 = v13_0;
                                    v13_1 = v15_0;
                                    v14_0 = v6_1;
                                    v15_2 = v7_1;
                                    v0_13 = v3_1;
                                    v6_3 = v9_1;
                                    v3_7 = v15_2;
                                    v15_1 = v10_1;
                                    v10_0 = v8_2;
                                    v8_1 = v11_2;
                                    v11_1 = v13_1;
                                }
                            }
                        }
                        if (v0_2 != v1_1) {
                            v7_1 = v3_7;
                            v6_1 = v4_9;
                            v3_1 = v14_1;
                            v12_1 = v15_1;
                            v10_0 = v16_0;
                            v4_0 = 0;
                            v13_0 = v8_1;
                            v15_0 = v11_1;
                            v11_0 = v17_1;
                            v8_0 = v5_1;
                            v9_0 = v8_0;
                            try {
                                String v0_3 = ((com.yunke.lib_http.bean.ResultBean) v0_2);
                                int v5_2 = (v8_0 + 1);
                                v19_1 = v3_1;
                                try {
                                    String v3_3 = new StringBuilder();
                                    v20_1 = v4_0;
                                } catch (String v0_1) {
                                    v3_1 = v19_1;
                                }
                                v3_3.append("未接通原因补报 category=");
                                v3_3.append(v12_1);
                                v3_3.append(" attempt=");
                                v3_3.append(v5_2);
                                v3_3.append(" ");
                                v3_3.append(v0_3);
                                com.yunke.lib_common.util.LogUtil.w(v2, v3_3.toString());
                                if (!g75.D(v0_3)) {
                                } else {
                                    if ((v11_0 != 0) && (com.yunke.module_db.manage.PendingTaskSubStatusDbManage.INSTANCE.delete(v7_1, v6_1) > 0)) {
                                        String v0_8 = new StringBuilder();
                                        v0_8.append("未接通原因补报成功 → pending deleted taskSubId=");
                                        v0_8.append(v7_1);
                                        com.yunke.lib_common.util.LogUtil.w(v2, v0_8.toString());
                                    }
                                    com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_task_detail_list").postLiveData(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                                    v1_1 = kotlin.Unit.INSTANCE;
                                }
                            } catch (String v0_1) {
                                p20 = v4_0;
                            }
                        }
                    } catch (String v0_1) {
                        v17_1 = v6_0;
                        v5_1 = "";
                        v7_1 = v3_7;
                        v6_1 = v4_9;
                        v3_1 = v14_1;
                        v12_1 = v15_1;
                    }
                }
            } else {
                if (v4_5 == 1) {
                    v4_0 = v3_1.I$4;
                    v8_0 = v3_1.I$3;
                    v9_0 = v3_1.I$2;
                    v10_0 = v3_1.I$1;
                    v11_0 = v3_1.Z$0;
                    v12_1 = v3_1.I$0;
                    v13_0 = v3_1.J$0;
                    v15_0 = ((java.util.ArrayList) v3_1.L$2);
                    v6_1 = ((String) v3_1.L$1);
                    v7_1 = ((String) v3_1.L$0);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_2);
                    } catch (String v0_1) {
                    }
                } else {
                    if (v4_5 != 2) {
                        br2.j("call to \'resume\' before \'invoke\' with coroutine");
                        return 0;
                    } else {
                        v4_7 = v3_1.I$2;
                        v8_2 = v3_1.I$1;
                        v9_1 = v3_1.Z$0;
                        v10_1 = v3_1.I$0;
                        v11_2 = v3_1.J$0;
                        v13_1 = ((java.util.ArrayList) v3_1.L$2);
                        v14_0 = ((String) v3_1.L$1);
                        v15_2 = ((String) v3_1.L$0);
                        kotlin.ResultKt.throwOnFailure(v0_2);
                    }
                }
            }
        } catch (String v0_15) {
            throw v0_15;
        }
        return v1_1;
    }

    public final Object b(com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload p24, kotlin.coroutines.jvm.internal.ContinuationImpl p25)
    {
        yr4 v2_2;
        kotlin.Result$Companion v1_0 = this;
        if (!(p25 instanceof com.yunke.lib_call.postcall.reports.t)) {
            v2_2 = new com.yunke.lib_call.postcall.reports.t(this, p25);
        } else {
            v2_2 = ((com.yunke.lib_call.postcall.reports.t) p25);
            kotlin.Unit v3_14 = ((com.yunke.lib_call.postcall.reports.t) p25).label;
            if ((v3_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.t) p25).label = (v3_14 - -2147483648);
            }
        }
        com.yunke.lib_call.postcall.reports.t v8 = v2_2;
        try {
            Object v10_0;
            kotlin.Unit v3_5;
            String v4_4;
            Object v9_3;
            com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload v11_0;
            String v4_1;
            int v5_2;
            yr4 v2_7;
            yr4 v2_8;
            kotlin.Result$Companion v1_2;
            Object v15_0;
            Object v19;
            String v7_0;
            Object v0_3 = v8.result;
            kotlin.Result$Companion v13_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (v8.label) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    if (p24.getTaskSubId().length() <= 0) {
                        v1_2 = v13_0;
                        if (!p24.isBaiRongSingle()) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            Object v0_46 = p24.getBaiRongRequestId();
                            if ((v0_46 != null) && (v0_46.length() != 0)) {
                                Object v0_49;
                                if (!p24.getCustomerConnected()) {
                                    v0_49 = com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED;
                                } else {
                                    v0_49 = com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED;
                                }
                                String v4_0 = p24.getBaiRongRequestId();
                                int v5_1 = v0_49.getStatus();
                                v8.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p24);
                                v8.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_49);
                                v8.label = 6;
                                v0_3 = qe.a.h(v5_1, v4_0, v8);
                                if (v0_3 != v1_2) {
                                    Object v0_4 = ((com.yunke.lib_http.bean.ResultBean) v0_3);
                                    if (!g75.D(v0_4)) {
                                        br2.j(g75.b(v0_4));
                                        return 0;
                                    } else {
                                        return kotlin.Unit.INSTANCE;
                                    }
                                } else {
                                }
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    } else {
                        Object v0_7;
                        if (!p24.getCustomerConnected()) {
                            v0_7 = com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED;
                        } else {
                            v0_7 = com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED;
                        }
                        if (v0_7 != com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED) {
                            Object v6_1 = v0_7;
                            v5_2 = p24.getTaskSubId();
                            v4_1 = p24.getCellphone();
                            Object v9_0 = p24.getStartCallTime();
                            v8.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p24);
                            v8.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v6_1);
                            v8.L$2 = this;
                            v7_0 = "";
                            v8.L$3 = "";
                            v8.L$4 = v6_1;
                            v8.L$5 = v5_2;
                            v8.L$6 = v4_1;
                            v8.J$0 = v9_0;
                            v8.label = 4;
                            Object v0_11 = p24.getNotConnectedReason();
                            if (v0_11 == null) {
                                Object v0_12 = p24.getUnconnectedRecordPath();
                                if ((v0_12 != null) && (v0_12.length() != 0)) {
                                    v0_3 = yr4.a.b(v0_12, v8);
                                } else {
                                    v0_3 = 0;
                                }
                            } else {
                                v0_3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_11.intValue());
                            }
                            if (v0_3 != v13_0) {
                                v11_0 = p24;
                                v15_0 = v6_1;
                                v19 = v9_0;
                                v10_0 = v15_0;
                                String v17 = v4_1;
                                long v16_0 = v5_2;
                                String v14_0 = v7_0;
                                Integer v21_1 = ((Integer) v0_3);
                                v8.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v11_0);
                                v8.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v10_0);
                                v8.L$2 = 0;
                                v8.L$3 = 0;
                                v8.L$4 = 0;
                                v8.L$5 = 0;
                                v8.L$6 = 0;
                                v8.label = 5;
                                v1_2 = v13_0;
                                if (v1_0.h(v14_0, v15_0, v16_0, v17, 0, v19, v21_1, v8) != v1_2) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                }
                            } else {
                                v1_2 = v13_0;
                            }
                        } else {
                            yr4 v2_6 = p24.getActionId();
                            String v4_2 = p24.getTaskSubId();
                            int v5_3 = p24.getCellphone();
                            Object v6_2 = p24.getBaiRongRequestId();
                            Object v9_1 = p24.getStartCallTime();
                            v8.L$0 = p24;
                            v8.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_7);
                            v8.label = 1;
                            kotlin.Unit v3_2 = v0_7;
                            Object v10_1 = v8;
                            v8 = v10_1;
                            if (this.h(v2_6, v3_2, v4_2, v5_3, v6_2, v9_1, 0, v10_1) != v13_0) {
                                v2_7 = p24;
                                v9_3 = v3_2;
                                if (v2_7.getHangUpTypeApi().length() <= 0) {
                                    Object v6_7 = com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(kotlin.coroutines.jvm.internal.Boxing.boxLong(v2_7.getStartConnectedTime()), new String[] {"yyyy-MM-dd HH:mm:ss"}));
                                    String v4_7 = v2_7.getTaskSubId();
                                    int v5_7 = v2_7.getActionId();
                                    long v16_1 = v2_7.getCallDurationMs();
                                    v8.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_7);
                                    v8.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v9_3);
                                    v8.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v6_7);
                                    v8.L$3 = this;
                                    v8.I$0 = 0;
                                    v8.label = 3;
                                    v0_3 = qe.a.r0(v4_7, v5_7, v6_7, v16_1, v8);
                                    if (v0_3 != v13_0) {
                                        Object v0_35 = ((com.yunke.lib_http.bean.ResultBean) v0_3);
                                        if (!g75.D(v0_35)) {
                                            kotlin.Result$Companion v1_7 = v1_0.c;
                                            yr4 v2_11 = v0_35.getCode();
                                            Object v0_36 = g75.b(v0_35);
                                            kotlin.Unit v3_10 = new StringBuilder("retry turnOnTimeCallDuration business fail code=");
                                            v3_10.append(v2_11);
                                            v3_10.append(" msg=");
                                            v3_10.append(v0_36);
                                            com.yunke.lib_common.util.LogUtil.w(v1_7, v3_10.toString());
                                        }
                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                        return kotlin.Unit.INSTANCE;
                                    } else {
                                    }
                                } else {
                                    try {
                                        int v5_4 = v2_7.getActionId();
                                        Object v6_4 = v2_7.getTaskSubId();
                                        String v7_4 = v2_7.getHangUpTypeApi();
                                        String v4_3 = v2_7.getDialogueRounds();
                                        v8.L$0 = v2_7;
                                        v8.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v9_3);
                                        v8.L$2 = this;
                                        v8.I$0 = 0;
                                        v8.label = 2;
                                        v0_3 = qe.a.u0(v4_3, v5_4, v6_4, v7_4, v8);
                                    } catch (Object v0_24) {
                                        v4_4 = v2_7;
                                        v3_5 = v9_3;
                                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_24));
                                        v9_3 = v3_5;
                                        v2_7 = v4_4;
                                    }
                                    if (v0_3 != v13_0) {
                                        v4_4 = v2_7;
                                        v3_5 = v9_3;
                                        v2_8 = this;
                                        Object v0_25 = ((com.yunke.lib_http.bean.ResultBean) v0_3);
                                        if (!g75.D(v0_25)) {
                                            yr4 v2_9 = v2_8.c;
                                            int v5_6 = v0_25.getCode();
                                            Object v0_26 = g75.b(v0_25);
                                            Object v6_6 = new StringBuilder("retry updateHangUpType business fail code=");
                                            v6_6.append(v5_6);
                                            v6_6.append(" msg=");
                                            v6_6.append(v0_26);
                                            com.yunke.lib_common.util.LogUtil.w(v2_9, v6_6.toString());
                                        }
                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                    }
                case 1:
                    yr4 v2_19 = ((com.yunke.module_api.bean.TaskCallStatusEnum) v8.L$1);
                    kotlin.Unit v3_13 = ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) v8.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v9_3 = v2_19;
                    v2_7 = v3_13;
                    break;
                case 2:
                    v2_8 = ((com.yunke.lib_call.postcall.reports.TaskStatusReporter) v8.L$2);
                    v3_5 = ((com.yunke.module_api.bean.TaskCallStatusEnum) v8.L$1);
                    v4_4 = ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) v8.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    break;
                case 3:
                    v1_0 = ((com.yunke.lib_call.postcall.reports.TaskStatusReporter) v8.L$3);
                    yr4 v2 = ((com.yunke.module_api.bean.TaskCallStatusEnum) v8.L$1);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    break;
                case 4:
                    kotlin.Result$Companion v1_8 = v8.J$0;
                    v4_1 = ((String) v8.L$6);
                    v5_2 = ((String) v8.L$5);
                    Object v6_9 = ((com.yunke.module_api.bean.TaskCallStatusEnum) v8.L$4);
                    v7_0 = ((String) v8.L$3);
                    Object v9_6 = ((com.yunke.lib_call.postcall.reports.TaskStatusReporter) v8.L$2);
                    v10_0 = ((com.yunke.module_api.bean.TaskCallStatusEnum) v8.L$1);
                    v11_0 = ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) v8.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v19 = v1_8;
                    v15_0 = v6_9;
                    v1_0 = v9_6;
                    break;
                case 5:
                    kotlin.Result$Companion v1 = ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) v8.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    return kotlin.Unit.INSTANCE;
                case 6:
                    v1 = ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) v8.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    break;
                default:
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
            }
        } catch (Object v0_24) {
        } catch (Object v0_39) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_39));
            return kotlin.Unit.INSTANCE;
        }
        return v1_2;
    }

    public final Object c(com.yunke.lib_call.postcall.CallEndReportSnapshot p21, kotlin.coroutines.jvm.internal.ContinuationImpl p22)
    {
        String v3_4;
        com.yunke.lib_call.postcall.reports.TaskStatusReporter v1_0 = this;
        String v0_0 = p21;
        if (!(p22 instanceof com.yunke.lib_call.postcall.reports.u)) {
            v3_4 = new com.yunke.lib_call.postcall.reports.u(this, p22);
        } else {
            v3_4 = ((com.yunke.lib_call.postcall.reports.u) p22);
            String v4_0 = ((com.yunke.lib_call.postcall.reports.u) p22).label;
            if ((v4_0 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.u) p22).label = (v4_0 - -2147483648);
            }
        }
        com.yunke.lib_call.postcall.reports.u v10 = v3_4;
        long v11_0;
        String v0_30;
        String v3_5;
        String v3_10;
        int v13_0;
        String v12_3;
        String v19;
        Object v2_15;
        String v4_10;
        String v12_0;
        String v0_16;
        String v12_1;
        String v3_9;
        Object v2_0;
        String v8_0;
        String v3_8;
        long v11_1;
        com.yunke.lib_call.postcall.reports.TaskStatusReporter v1_5;
        String v18;
        Object v2_4 = v10.result;
        Object v14 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v6_7 = this.c;
        switch (v10.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_4);
                if (p21.getTaskSubId().length() <= 0) {
                    v12_0 = v6_7;
                    if (!p21.isBaiRongSingle()) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        com.yunke.lib_call.postcall.reports.TaskStatusReporter v1_2 = p21.getBaiRongRequestId();
                        if ((v1_2 != null) && (v1_2.length() != 0)) {
                            if (!p21.getCustomerConnected()) {
                                v1_5 = com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED;
                            } else {
                                v1_5 = com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED;
                            }
                            String v3_0 = p21.getBaiRongRequestId();
                            int v5_1 = v1_5.getStatus();
                            v10.L$0 = p21;
                            v10.L$1 = v1_5;
                            v10.label = 6;
                            v2_4 = qe.a.h(v5_1, v3_0, v10);
                            if (v2_4 != v14) {
                                Object v2_5 = ((com.yunke.lib_http.bean.ResultBean) v2_4);
                                if (!g75.D(v2_5)) {
                                    br2.j(g75.b(v2_5));
                                    return 0;
                                } else {
                                    String v0_2 = v0_0.getBaiRongRequestId();
                                    Object v2_7 = new StringBuilder("baiRongCallFinish status=");
                                    v2_7.append(v1_5);
                                    v2_7.append(" requestId=");
                                    v2_7.append(v0_2);
                                    com.yunke.lib_common.util.LogUtil.w(v12_0, v2_7.toString());
                                    return kotlin.Unit.INSTANCE;
                                }
                            } else {
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                } else {
                    Object v2_9;
                    if (!p21.getCustomerConnected()) {
                        v2_9 = com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED;
                    } else {
                        v2_9 = com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED;
                    }
                    v3_5 = v2_9;
                    if (v3_5 != com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED) {
                        v11_1 = 0;
                        Object v2_11 = p21.getUnconnectedRecordPath();
                        v10.L$0 = p21;
                        v10.L$1 = v3_5;
                        v10.L$2 = v2_11;
                        v10.label = 4;
                        String v4_3 = this.d(v2_11, v10);
                        if (v4_3 != v14) {
                            v12_1 = p21;
                            v13_0 = v2_11;
                            v2_4 = v4_3;
                            int v9_1 = ((Integer) v2_4);
                            try {
                                String v4_4 = v12_1.getTaskSubId();
                                try {
                                    int v5_2 = v12_1.getPhone();
                                    long v7_0 = v12_1.getStartCallTime();
                                    v10.L$0 = v12_1;
                                    v10.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v3_5);
                                    v10.L$2 = v13_0;
                                    v10.L$3 = v9_1;
                                    v10.I$0 = v11_1;
                                    v10.label = 5;
                                    String v15_0 = 1;
                                    try {
                                        if (this.h("", v3_5, v4_4, v5_2, 0, v7_0, v9_1, v10) != v14) {
                                            v3_8 = v9_1;
                                            v8_0 = v12_1;
                                            v2_15 = v13_0;
                                            this.g(v2_15, v3_8, v8_0.getTaskSubId(), v8_0.getPhone(), v8_0.getStartCallTime(), 1);
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    } catch (String v0_4) {
                                        String v3_6 = v9_1;
                                        long v7_1 = v11_1;
                                        v8_0 = v12_1;
                                        Object v2_14 = v13_0;
                                        String v4_5 = v8_0.getTaskSubId();
                                        int v5_3 = v8_0.getPhone();
                                        String v8_1 = v8_0.getStartCallTime();
                                        if (v7_1 == 0) {
                                            int v6_4 = v8_1;
                                            String v8_2 = v11_1;
                                        } else {
                                            v6_4 = v8_1;
                                            v8_2 = v15_0;
                                        }
                                        this.g(v2_14, v3_6, v4_5, v5_3, v6_4, v8_2);
                                        throw v0_4;
                                    }
                                } catch (String v0_4) {
                                    v15_0 = 0;
                                }
                            } catch (String v0_4) {
                                v15_0 = 1;
                            }
                        } else {
                        }
                    } else {
                        Object v2_16 = p21.getCallActionId();
                        String v4_8 = p21.getTaskSubId();
                        String v8_4 = p21.getPhone();
                        int v9_2 = v6_7;
                        int v6_6 = p21.getBaiRongRequestId();
                        String v16 = v8_4;
                        long v7_2 = p21.getStartCallTime();
                        v10.L$0 = p21;
                        v10.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v3_5);
                        v10.label = 1;
                        v19 = v9_2;
                        v18 = "turnOnTimeCallDuration business fail code=";
                        v11_0 = 0;
                        v1_0 = this;
                        if (this.h(v2_16, v3_5, v4_8, v16, v6_6, v7_2, 0, v10) != v14) {
                            v2_0 = v3_5;
                            v3_9 = p21;
                            if (v3_9.getHangUpTypeApi().length() <= 0) {
                                v12_3 = v19;
                                long v7_5 = com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(kotlin.coroutines.jvm.internal.Boxing.boxLong(v3_9.getStartConnectedTime()), new String[] {"yyyy-MM-dd HH:mm:ss"}));
                                int v5_13 = v3_9.getTaskSubId();
                                int v6_13 = v3_9.getCallActionId();
                                String v8_6 = v3_9.getCallDurationMs();
                                v10.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v3_9);
                                v10.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_0);
                                v10.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v7_5);
                                v10.L$3 = v1_0;
                                v10.I$0 = v11_0;
                                v10.label = 3;
                                v2_4 = qe.a.r0(v5_13, v6_13, v7_5, v8_6, v10);
                                if (v2_4 != v14) {
                                    v0_30 = v1_0;
                                    Object v2_24 = ((com.yunke.lib_http.bean.ResultBean) v2_4);
                                    if (!g75.D(v2_24)) {
                                        String v0_31 = v0_30.c;
                                        com.yunke.lib_call.postcall.reports.TaskStatusReporter v1_14 = v2_24.getCode();
                                        Object v2_25 = g75.b(v2_24);
                                        String v3_12 = new StringBuilder(v18);
                                        v3_12.append(v1_14);
                                        v3_12.append(" msg=");
                                        v3_12.append(v2_25);
                                        com.yunke.lib_common.util.LogUtil.w(v0_31, v3_12.toString());
                                    }
                                    String v0_33 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                    com.yunke.lib_call.postcall.reports.TaskStatusReporter v1_16 = kotlin.Result.exceptionOrNull-impl(v0_33);
                                    if (v1_16 != null) {
                                        ec4.w("turnOnTimeCallDuration failed: ", v1_16.getMessage(), v12_3);
                                    }
                                    kotlin.Result.box-impl(v0_33);
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                }
                            } else {
                                try {
                                    int v6_8 = v3_9.getCallActionId();
                                    long v7_4 = v3_9.getTaskSubId();
                                    String v8_5 = v3_9.getHangUpTypeApi();
                                    int v5_7 = v3_9.getDialogueRounds();
                                    v10.L$0 = v3_9;
                                    v10.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_0);
                                    v10.L$2 = v1_0;
                                    v10.I$0 = v11_0;
                                    v10.label = 2;
                                    int v9_4 = v10;
                                    try {
                                        String v0_14 = qe.a.u0(v5_7, v6_8, v7_4, v8_5, v9_4);
                                        v10 = v9_4;
                                    } catch (String v0_13) {
                                        v10 = v9_4;
                                        v4_10 = v3_9;
                                        v3_10 = v2_0;
                                        String v0_20 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_13));
                                        v2_0 = v3_10;
                                        v3_9 = v4_10;
                                        String v0_22 = kotlin.Result.exceptionOrNull-impl(v0_20);
                                        if (v0_22 == null) {
                                        } else {
                                            v12_3 = v19;
                                            ec4.w("updateHangUpType failed: ", v0_22.getMessage(), v12_3);
                                        }
                                    }
                                    if (v0_14 != v14) {
                                        v4_10 = v3_9;
                                        v3_10 = v2_0;
                                        v2_4 = v0_14;
                                        v0_16 = v1_0;
                                        Object v2_18 = ((com.yunke.lib_http.bean.ResultBean) v2_4);
                                        if (!g75.D(v2_18)) {
                                            String v0_17 = v0_16.c;
                                            int v5_9 = v2_18.getCode();
                                            Object v2_19 = g75.b(v2_18);
                                            int v6_10 = new StringBuilder("updateHangUpType business fail code=");
                                            v6_10.append(v5_9);
                                            v6_10.append(" msg=");
                                            v6_10.append(v2_19);
                                            com.yunke.lib_common.util.LogUtil.w(v0_17, v6_10.toString());
                                        } else {
                                            String v0_18 = v0_16.c;
                                            Object v2_21 = v4_10.getCallActionId();
                                            int v5_10 = v4_10.getDialogueRounds();
                                            int v6_12 = new StringBuilder("updateHangUpType actionId=");
                                            v6_12.append(v2_21);
                                            v6_12.append(" rounds=");
                                            v6_12.append(v5_10);
                                            com.yunke.lib_common.util.LogUtil.w(v0_18, v6_12.toString());
                                        }
                                        v0_20 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                    } else {
                                    }
                                } catch (String v0_13) {
                                }
                            }
                        } else {
                        }
                    }
                }
            case 1:
                String v0_46 = ((com.yunke.module_api.bean.TaskCallStatusEnum) v10.L$1);
                v3_9 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v10.L$0);
                kotlin.ResultKt.throwOnFailure(v2_4);
                v2_0 = v0_46;
                v19 = v6_7;
                v18 = "turnOnTimeCallDuration business fail code=";
                v11_0 = 0;
                break;
            case 2:
                v0_16 = ((com.yunke.lib_call.postcall.reports.TaskStatusReporter) v10.L$2);
                v3_10 = ((com.yunke.module_api.bean.TaskCallStatusEnum) v10.L$1);
                v4_10 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v10.L$0);
                try {
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v19 = v6_7;
                    v18 = "turnOnTimeCallDuration business fail code=";
                    v11_0 = 0;
                } catch (String v0_13) {
                    v19 = v6_7;
                    v18 = 0;
                    v11_0 = 0;
                }
                break;
            case 3:
                v0_30 = ((com.yunke.lib_call.postcall.reports.TaskStatusReporter) v10.L$3);
                com.yunke.lib_call.postcall.reports.TaskStatusReporter v1 = ((com.yunke.module_api.bean.TaskCallStatusEnum) v10.L$1);
                try {
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v12_3 = v6_7;
                    v18 = "turnOnTimeCallDuration business fail code=";
                } catch (String v0_34) {
                    v12_3 = v6_7;
                    v0_33 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_34));
                }
                break;
            case 4:
                String v0_42 = ((String) v10.L$2);
                v3_5 = ((com.yunke.module_api.bean.TaskCallStatusEnum) v10.L$1);
                String v4_19 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v10.L$0);
                kotlin.ResultKt.throwOnFailure(v2_4);
                v13_0 = v0_42;
                v12_1 = v4_19;
                v11_1 = 0;
                break;
            case 5:
                String v4_17 = ((Integer) v10.L$3);
                int v6_15 = ((String) v10.L$2);
                v8_0 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v10.L$0);
                try {
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v3_8 = v4_17;
                    v2_15 = v6_15;
                } catch (String v0_4) {
                    v15_0 = 1;
                    v2_14 = v6_15;
                    v11_1 = 0;
                    v7_1 = v3_8;
                    v3_6 = v4_17;
                }
                break;
            case 6:
                String v0_15 = ((com.yunke.module_api.bean.TaskCallStatusEnum) v10.L$1);
                com.yunke.lib_call.postcall.reports.TaskStatusReporter v1_12 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v10.L$0);
                kotlin.ResultKt.throwOnFailure(v2_4);
                v1_5 = v0_15;
                v0_0 = v1_12;
                v12_0 = v6_7;
                break;
            default:
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
        }
        return v14;
    }

    public final Object d(String p6, kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        boolean v0_6;
        if (!(p7 instanceof com.yunke.lib_call.postcall.reports.w)) {
            v0_6 = new com.yunke.lib_call.postcall.reports.w(this, p7);
        } else {
            v0_6 = ((com.yunke.lib_call.postcall.reports.w) p7);
            String v1_4 = ((com.yunke.lib_call.postcall.reports.w) p7).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.w) p7).label = (v1_4 - -2147483648);
            }
        }
        Object v6_2;
        boolean v7_2 = v0_6.result;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_1 = v0_6.label;
        Integer v4_0 = 0;
        try {
            if (v2_1 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_2);
                boolean v7_6 = this.e;
                if (!v7_6) {
                    if (!this.d) {
                        this.d = 1;
                        if (tm2.T()) {
                            if ((p6 != null) && (p6.length() != 0)) {
                                try {
                                    v0_6.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p6);
                                    v0_6.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(this);
                                    v0_6.L$2 = this;
                                    v0_6.I$0 = 0;
                                    v0_6.label = 1;
                                    v7_2 = yr4.a.a(p6, 15000, v0_6);
                                } catch (boolean v7_4) {
                                    v6_2 = this;
                                    boolean v7_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v7_4));
                                }
                                if (v7_2 != v1_3) {
                                    v6_2 = this;
                                    v7_3 = kotlin.Result.constructor-impl(((Integer) v7_2));
                                } else {
                                    return v1_3;
                                }
                            } else {
                                com.yunke.lib_common.util.LogUtil.w(this.c, "未接通原因取不到：本通没有未接通录音");
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        if (p6 != null) {
                            if (p6.length() <= 0) {
                                p6 = 0;
                            }
                            if ((p6 != null) && (p6.length() != 0)) {
                                try {
                                    Object v6_5 = ((kotlinx.coroutines.Deferred) yr4.m.get(p6));
                                } catch (Throwable v5_7) {
                                    throw v5_7;
                                }
                                if ((v6_5 != null) && ((v6_5.isCompleted()) && (!v6_5.isCancelled()))) {
                                    try {
                                        Object v6_9 = kotlin.Result.constructor-impl(((ss4) v6_5.getCompleted()).b);
                                    } catch (Object v6_10) {
                                        v6_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_10));
                                    }
                                    if (!kotlin.Result.isFailure-impl(v6_9)) {
                                        v4_0 = v6_9;
                                    }
                                    v4_0 = ((Integer) v4_0);
                                }
                            }
                        }
                        if (v4_0 != null) {
                            this.e = v4_0;
                        }
                        return this.e;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(v7_6.intValue());
                }
            } else {
                if (v2_1 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v6_2 = ((com.yunke.lib_call.postcall.reports.TaskStatusReporter) v0_6.L$2);
                    boolean v0 = ((String) v0_6.L$0);
                    kotlin.ResultKt.throwOnFailure(v7_2);
                }
            }
        } catch (boolean v7_4) {
        }
        boolean v0_2 = kotlin.Result.exceptionOrNull-impl(v7_3);
        if (v0_2) {
            ec4.w("未接通原因解析失败: ", v0_2.getMessage(), this.c);
        }
        if (!kotlin.Result.isFailure-impl(v7_3)) {
            v4_0 = v7_3;
        }
        v6_2.e = ((Integer) v4_0);
        return this.e;
    }

    public final Object e(int p24, kotlin.coroutines.jvm.internal.ContinuationImpl p25)
    {
        com.yunke.lib_call.postcall.reports.x v2_1;
        if (!(p25 instanceof com.yunke.lib_call.postcall.reports.x)) {
            v2_1 = new com.yunke.lib_call.postcall.reports.x(this, p25);
        } else {
            v2_1 = ((com.yunke.lib_call.postcall.reports.x) p25);
            Object v3_2 = ((com.yunke.lib_call.postcall.reports.x) p25).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.x) p25).label = (v3_2 - -2147483648);
            }
        }
        int v4_2;
        int v7_5;
        java.util.ArrayList v10_0;
        int v7_0;
        java.util.Iterator v9_1;
        int v4_0;
        com.yunke.module_db.bean.ReportStepRetryRecord v8_5;
        int v11_0;
        Exception v0_5 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v2_1.label;
        try {
            if (v4_1 == 0) {
                kotlin.ResultKt.throwOnFailure(v0_5);
                v4_2 = p24;
                Exception v0_8 = com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.queryPending(p24);
                if (v0_8 != null) {
                    int v7_2 = ((Iterable) v0_8);
                    com.yunke.module_db.bean.ReportStepRetryRecord v8_2 = new java.util.ArrayList();
                    int v7_3 = v7_2.iterator();
                    while (v7_3.hasNext()) {
                        java.util.Iterator v9_2 = v7_3.next();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_db.bean.ReportStepRetryRecord) this).getStep(), this.b.name())) {
                            v8_2.add(v9_2);
                        }
                    }
                    v11_0 = v0_8;
                    v9_1 = v8_2.iterator();
                    v10_0 = v8_2;
                    v7_5 = 0;
                    while (v9_1.hasNext()) {
                        Exception v0_15 = v9_1.next();
                        v8_5 = ((com.yunke.module_db.bean.ReportStepRetryRecord) v0_15);
                        if (v8_5.getRetryCount() < 20) {
                            com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload v12_3 = ((com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload) com.yunke.lib_common.util.GSonUtil.fromJson(v8_5.getPayload(), com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload));
                            if (v12_3 != null) {
                                try {
                                    v2_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v11_0);
                                    v2_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v10_0);
                                    v2_1.L$2 = v9_1;
                                    v2_1.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_15);
                                    v2_1.L$4 = v8_5;
                                    v2_1.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v12_3);
                                    v2_1.I$0 = v4_2;
                                    v2_1.I$1 = v7_5;
                                    v2_1.I$2 = 0;
                                    v2_1.label = 1;
                                } catch (Exception v0_4) {
                                    v7_0 = v4_2;
                                    v4_0 = v7_5;
                                }
                                if (this.b(v12_3, v2_1) != v3_1) {
                                    v7_0 = v4_2;
                                    v4_0 = v7_5;
                                    com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v8_5.getId(), 1, (v8_5.getRetryCount() + 1), "", System.currentTimeMillis());
                                    v7_5 = v4_0;
                                    v4_2 = v7_0;
                                } else {
                                    return v3_1;
                                }
                            }
                        } else {
                            com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v8_5.getId(), 2, v8_5.getRetryCount(), "exhausted", System.currentTimeMillis());
                        }
                    }
                    return kotlin.Unit.INSTANCE;
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v4_1 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v4_0 = v2_1.I$1;
                    v7_0 = v2_1.I$0;
                    v8_5 = ((com.yunke.module_db.bean.ReportStepRetryRecord) v2_1.L$4);
                    v9_1 = ((java.util.Iterator) v2_1.L$2);
                    v10_0 = ((Iterable) v2_1.L$1);
                    v11_0 = ((java.util.List) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                }
            }
        } catch (Exception v0_4) {
        }
        Object v13_4 = v8_5.getId();
        int v16_0 = (v8_5.getRetryCount() + 1);
        Exception v0_6 = v0_4.getMessage();
        if (v0_6 == null) {
            v0_6 = "";
        }
        com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v13_4, 0, v16_0, v0_6, System.currentTimeMillis());
    }

    public final Object f(jv3 p25, kotlin.coroutines.jvm.internal.ContinuationImpl p26)
    {
        long v3_2;
        jv3 v2_0 = p25;
        if (!(p26 instanceof com.yunke.lib_call.postcall.reports.y)) {
            v3_2 = new com.yunke.lib_call.postcall.reports.y(this, p26);
        } else {
            v3_2 = ((com.yunke.lib_call.postcall.reports.y) p26);
            String v4_6 = ((com.yunke.lib_call.postcall.reports.y) p26).label;
            if ((v4_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.y) p26).label = (v4_6 - -2147483648);
            }
        }
        dk4 v0_4 = v3_2.result;
        String v4_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_5 = v3_2.label;
        try {
            if (v5_5 == 0) {
                kotlin.ResultKt.throwOnFailure(v0_4);
                dk4 v0_8 = p25.a;
                if (v0_8.getTaskSubId().length() == 0) {
                    if (v0_8.isBaiRongSingle()) {
                        int v5_9 = v0_8.getBaiRongRequestId();
                        if ((v5_9 != 0) && (v5_9.length() != 0)) {
                            v3_2.L$0 = p25;
                            v3_2.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_8);
                            v3_2.label = 1;
                            if (this.c(v0_8, v3_2) != v4_3) {
                                v2_0.d(this.b, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
                            } else {
                                return v4_3;
                            }
                        }
                    }
                    ec4.w("skip task status: no taskSubId reportId=", v0_8.getReportId(), this.c);
                    p25.d(this.b, com.yunke.lib_call.postcall.StepStatus.SKIPPED, 0);
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v5_5 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v2_0 = ((jv3) v3_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                }
            }
        } catch (dk4 v0_14) {
            ec4.w("task status network/error: ", v0_14.getMessage(), this.c);
            v2_0.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, v0_14.getMessage());
            dk4 v0_15 = v0_14.getMessage();
            long v3_11 = v2_0.a;
            String v4_0 = new com.yunke.lib_call.postcall.retry.TaskStatusRetryPayload(0, v3_11.getCallActionId(), v3_11.getTaskSubId(), v3_11.getPhone(), v3_11.getBaiRongRequestId(), v3_11.isBaiRongSingle(), v3_11.getCustomerConnected(), v3_11.getHangUpTypeApi(), v3_11.getDialogueRounds(), v3_11.getStartCallTime(), v3_11.getStartConnectedTime(), v3_11.getCallDurationMs(), this.e, v3_11.getUnconnectedRecordPath(), 1, 0);
            com.yunke.lib_call.postcall.ReportStep v8_0 = v3_11.getReportId();
            String v9_0 = v3_11.getCallActionId();
            String v10_0 = this.b.name();
            long v3_3 = com.yunke.lib_common.util.GSonUtil.toJson(v4_0);
            if (v3_3 != 0) {
                String v13_0 = v3_3;
            } else {
                v13_0 = "";
            }
            if (v0_15 != null) {
                kotlin.Unit v14_0 = v0_15;
            } else {
                v14_0 = "";
            }
            long v3_4 = com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.insert(new com.yunke.module_db.bean.ReportStepRetryRecord(0, v8_0, v9_0, v10_0, 0, 0, v13_0, v14_0, System.currentTimeMillis(), System.currentTimeMillis(), 1, 0));
            gv3 v6_1 = this.a;
            if (v6_1 != null) {
                gv3.b(v6_1, v2_0.a.getReportId(), this.b, new dk4(this, v2_0, v3_4, 0), 28);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void g(String p11, Integer p12, String p13, String p14, long p15, boolean p17)
    {
        if ((p12 == 0) && ((p11 != 0) && ((p11.length() != 0) && (tm2.T())))) {
            ck4 v0_1;
            if (p11.length() != 0) {
                try {
                    v0_1 = yr4.m.containsKey(p11);
                } catch (ck4 v0_2) {
                    throw v0_2;
                }
            } else {
                v0_1 = 0;
            }
            if ((v0_1 != null) && (com.yunke.lib_call.postcall.reports.TaskStatusReporter.g.add(p11))) {
                com.yunke.lib_common.util.LogUtil.w(this.c, "未接通原因未就绪，通话状态先上报，检测完成后补报 path=".concat(p11));
                kotlinx.coroutines.BuildersKt.launch$default(com.yunke.lib_call.postcall.reports.TaskStatusReporter.f, 0, 0, new ck4(p11, this, p13, p14, p15, p17, 0), 3, 0);
                return;
            }
        }
        return;
    }

    public final Object h(String p25, com.yunke.module_api.bean.TaskCallStatusEnum p26, String p27, String p28, String p29, long p30, Integer p32, kotlin.coroutines.jvm.internal.ContinuationImpl p33)
    {
        String v6_1;
        if (!(p33 instanceof com.yunke.lib_call.postcall.reports.z)) {
            v6_1 = new com.yunke.lib_call.postcall.reports.z(this, p33);
        } else {
            v6_1 = ((com.yunke.lib_call.postcall.reports.z) p33);
            String v7_0 = ((com.yunke.lib_call.postcall.reports.z) p33).label;
            if ((v7_0 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.z) p33).label = (v7_0 - -2147483648);
            }
        }
        String v13_0;
        StringBuilder v1_1;
        Exception v3_0;
        com.yunke.module_api.bean.TaskCallStatusEnum v8_1;
        Exception v20;
        Exception v0_10;
        com.yunke.lib_call.postcall.reports.z v12_0;
        String v10_0;
        String v19_2;
        String v17;
        String v11_1;
        Object v21;
        String v7_3;
        Exception v0_7;
        Object v5_0;
        com.yunke.module_api.bean.TaskCallStatusEnum v18_2;
        String v7_4;
        int v9_3;
        com.yunke.lib_call.postcall.reports.z v15 = v6_1;
        StringBuilder v1_2 = v15.result;
        String v6_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v7_12 = v15.label;
        String v16 = 0;
        v8_1 = " status=";
        com.yunke.lib_call.postcall.reports.z v12_1 = this.c;
        if (v7_12 == null) {
            kotlin.ResultKt.throwOnFailure(v1_2);
            try {
                Exception v0_30 = kotlin.collections.CollectionsKt.arrayListOf(new String[] {p27, p27}));
                v15.L$0 = p25;
                v15.L$1 = p26;
                v15.L$2 = p27;
                v15.L$3 = p28;
                v15.L$4 = p29;
                v15.L$5 = p32;
                v15.L$6 = v0_30;
                v18_2 = " status=";
                try {
                    v15.J$0 = p30;
                    try {
                        v15.label = 1;
                        v17 = 1;
                        v19_2 = "updateTaskSubStatus business fail taskSubId=";
                        v1_1 = " cellphone=";
                        v3_0 = v12_1;
                        com.yunke.lib_call.postcall.reports.z v12_2 = v0_30;
                        try {
                            String v7_17 = qe.a.x0(p25, p30, p26, v12_2, p29, p32, v15);
                        } catch (Exception v0_5) {
                            v8_1 = " status=";
                            v13_0 = p26;
                            v9_3 = p27;
                            v7_4 = p28;
                            v5_0 = p30;
                        }
                        if (v7_17 != v6_2) {
                            v8_1 = p26;
                            v9_3 = p27;
                            v11_1 = p28;
                            v10_0 = p29;
                            v13_0 = p30;
                            v21 = v7_17;
                            v20 = v12_2;
                            v7_3 = p25;
                            v12_0 = p32;
                            try {
                                v0_7 = ((com.yunke.lib_http.bean.ResultBean) v21);
                                int v25_1 = v7_3;
                                String v7_6 = new StringBuilder("updateTaskSubStatus notConnectedReason=");
                                v7_6.append(v12_0);
                                v7_6.append(" ");
                                v7_6.append(v0_7);
                                com.yunke.lib_common.util.LogUtil.w(v3_0, v7_6.toString());
                            } catch (Exception v0_5) {
                                Object v5_4 = v8_1;
                                v8_1 = v18_2;
                                Object v22_0 = v13_0;
                                v13_0 = v5_4;
                                v5_0 = v22_0;
                                v7_4 = v11_1;
                            }
                            if (g75.D(v0_7)) {
                                Object v22_1 = v13_0;
                                v13_0 = v8_1;
                                v5_0 = v22_1;
                                v7_4 = v11_1;
                                if (!g75.D(v0_7)) {
                                    String v11_2;
                                    if (v13_0 != com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED) {
                                        v11_2 = 0;
                                    } else {
                                        v11_2 = v17;
                                    }
                                    Object v29_2 = v5_0;
                                    String v26_2 = v7_4;
                                    int v25_2 = v9_3;
                                    try {
                                        com.yunke.module_db.manage.PendingTaskSubStatusDbManage.INSTANCE.upsert(v25_2, v26_2, 2, v11_2, v29_2);
                                    } catch (Exception v0_5) {
                                        v9_3 = v25_2;
                                        v7_4 = v26_2;
                                        v5_0 = v29_2;
                                        v8_1 = v18_2;
                                    }
                                    IllegalStateException v2_2 = g75.b(v0_7);
                                    StringBuilder v4_5 = new StringBuilder(v19_2);
                                    v4_5.append(v9_3);
                                    v4_5.append(v1_1);
                                    v4_5.append(v7_4);
                                    v8_1 = v18_2;
                                    try {
                                        v4_5.append(v8_1);
                                        v4_5.append(v13_0);
                                        v4_5.append(" msg=");
                                        v4_5.append(v2_2);
                                        com.yunke.lib_common.util.LogUtil.w(v3_0, v4_5.toString());
                                        throw new IllegalStateException(g75.b(v0_7));
                                    } catch (Exception v0_5) {
                                    }
                                } else {
                                    if (com.yunke.module_db.manage.PendingTaskSubStatusDbManage.INSTANCE.delete(v9_3, v7_4) > 0) {
                                        Exception v0_25 = new StringBuilder("updateTaskSubStatus success → pending deleted taskSubId=");
                                        v0_25.append(v9_3);
                                        v0_25.append(v1_1);
                                        v0_25.append(v7_4);
                                        com.yunke.lib_common.util.LogUtil.w(v3_0, v0_25.toString());
                                    }
                                    com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_task_detail_list").postLiveData(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17));
                                    return kotlin.Unit.INSTANCE;
                                }
                            } else {
                                v15.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v25_1);
                                v15.L$1 = v8_1;
                                v15.L$2 = v9_3;
                                v15.L$3 = v11_1;
                                v15.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v10_0);
                                v15.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v12_0);
                                v7_4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v20);
                                v15.L$6 = v7_4;
                                v15.L$7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_7);
                                v15.J$0 = v13_0;
                                v15.label = 2;
                                String v28_1 = v8_1;
                                String v26_1 = v13_0;
                                v0_10 = qe.a.x0(v25_1, v26_1, v28_1, v20, v10_0, v12_0, v15);
                                if (v0_10 != v6_2) {
                                    v13_0 = v28_1;
                                    v5_0 = v26_1;
                                    v7_4 = v11_1;
                                    v0_7 = ((com.yunke.lib_http.bean.ResultBean) v0_10);
                                    com.yunke.module_api.bean.TaskCallStatusEnum v8_3 = new StringBuilder("updateTaskSubStatus retry ");
                                    v8_3.append(v0_7);
                                    com.yunke.lib_common.util.LogUtil.w(v3_0, v8_3.toString());
                                } else {
                                    return v6_2;
                                }
                            }
                        }
                    } catch (Exception v0_5) {
                        v17 = " cellphone=";
                        v1_1 = " cellphone=";
                        v3_0 = v12_2;
                    }
                } catch (Exception v0_5) {
                    v1_1 = " cellphone=";
                    v3_0 = v12_1;
                    v8_1 = " status=";
                    v17 = 1;
                }
            } catch (Exception v0_5) {
                v1_1 = " cellphone=";
                v3_0 = v12_1;
            }
        } else {
            if (v7_12 == 1) {
                v13_0 = v15.J$0;
                String v7_2 = ((Integer) v15.L$5);
                int v9_1 = ((String) v15.L$4);
                v11_1 = ((String) v15.L$3);
                Boolean v24_1 = ((java.util.ArrayList) v15.L$6);
                com.yunke.module_api.bean.TaskCallStatusEnum v18_1 = ((String) v15.L$2);
                String v19_1 = ((com.yunke.module_api.bean.TaskCallStatusEnum) v15.L$1);
                Exception v0_4 = ((String) v15.L$0);
                try {
                    kotlin.ResultKt.throwOnFailure(v1_2);
                    v20 = v24_1;
                    v21 = v1_2;
                    v1_1 = " cellphone=";
                    v17 = 1;
                    v10_0 = v9_1;
                    v9_3 = v18_1;
                    v18_2 = " status=";
                    v8_1 = v19_1;
                    v19_2 = "updateTaskSubStatus business fail taskSubId=";
                    v3_0 = v12_1;
                    v12_0 = v7_2;
                    v7_3 = v0_4;
                } catch (Exception v0_5) {
                    v1_1 = v10_0;
                    v7_4 = v11_1;
                    v3_0 = v12_0;
                    v5_0 = v13_0;
                    v9_3 = " status=";
                    v13_0 = "updateTaskSubStatus business fail taskSubId=";
                    v17 = 1;
                }
            } else {
                if (v7_12 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v5_0 = v15.J$0;
                    Exception v0 = ((java.util.ArrayList) v15.L$6);
                    v0 = ((String) v15.L$4);
                    v7_4 = ((String) v15.L$3);
                    v9_3 = ((String) v15.L$2);
                    v13_0 = ((com.yunke.module_api.bean.TaskCallStatusEnum) v15.L$1);
                    try {
                        kotlin.ResultKt.throwOnFailure(v1_2);
                        v0_10 = v1_2;
                        v19_2 = "updateTaskSubStatus business fail taskSubId=";
                        v18_2 = " status=";
                        v1_1 = " cellphone=";
                        v17 = 1;
                        v3_0 = v12_1;
                    } catch (Exception v0_5) {
                        v1_1 = " cellphone=";
                        v17 = 1;
                        v3_0 = v12_1;
                    }
                }
            }
        }
        if (v13_0 == com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED) {
            v16 = v17;
        }
        StringBuilder v4_8 = com.yunke.module_db.manage.PendingTaskSubStatusDbManage.INSTANCE.upsert(v9_3, v7_4, 2, v16, v5_0);
        IllegalStateException v2_7 = v0_5.getMessage();
        StringBuilder v1_3 = qq0.m("updateTaskSubStatus fail → pending upsert taskSubId=", v9_3, v1_1, v7_4, " id=");
        v1_3.append(v4_8);
        v1_3.append(v8_1);
        v1_3.append(v13_0);
        s12.y(v1_3, " err=", v2_7, v3_0);
        throw v0_5;
    }
}
