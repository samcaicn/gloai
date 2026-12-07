package com.yunke.lib_call.postcall.reports;
public final class NonTaskCallReporter {
    public final gv3 a;
    public final com.yunke.lib_call.postcall.ReportStep b;
    public final String c;

    public NonTaskCallReporter()
    {
        this(0, 1, 0);
        return;
    }

    public NonTaskCallReporter(gv3 p1)
    {
        this.a = p1;
        this.b = com.yunke.lib_call.postcall.ReportStep.NON_TASK_CALL_REPORT;
        this.c = "NonTaskCallReporter";
        return;
    }

    public synthetic NonTaskCallReporter(gv3 p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static Object b(com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload p19, kotlin.coroutines.jvm.internal.ContinuationImpl p20)
    {
        Object v0_0 = qe.a;
        String v1_1 = p19.getCallId();
        String v2_3 = p19.getDirection();
        String v3 = p19.getPhone();
        java.util.HashMap v4_2 = p19.getCallTime();
        int v6 = p19.getCallStatus();
        long v7 = p19.getCallDuration();
        int v9 = p19.getHangupType();
        int v10 = p19.getDialogueRounds();
        Integer v11 = p19.getNotConnectReason();
        Integer v12 = p19.isTransferManual();
        int v13 = p19.getCustomerName();
        int v14 = p19.getCustomerCompany();
        com.yunke.module_api.service.ApiService v15 = p19.getCustomerPhone();
        int v16 = v2_3;
        String v2_1 = p19.getActionType();
        v0_0.getClass();
        long v17 = v4_2;
        java.util.HashMap v4_1 = new java.util.HashMap();
        v4_1.put("actionType", v2_1);
        v4_1.put("callId", v1_1);
        v4_1.put("direction", kotlin.coroutines.jvm.internal.Boxing.boxInt(v16));
        v4_1.put("phone", v3);
        v4_1.put("cellphone", v3);
        v4_1.put("callTime", kotlin.coroutines.jvm.internal.Boxing.boxLong(v17));
        v4_1.put("callStatus", kotlin.coroutines.jvm.internal.Boxing.boxInt(v6));
        v4_1.put("callDuration", kotlin.coroutines.jvm.internal.Boxing.boxLong(v7));
        v4_1.put("hangupType", kotlin.coroutines.jvm.internal.Boxing.boxInt(v9));
        v4_1.put("dialogueRounds", kotlin.coroutines.jvm.internal.Boxing.boxInt(v10));
        if (v11 != null) {
            v4_1.put("notConnectReason", v11);
            v4_1.put("notConnectedReason", v11);
        }
        if (v12 != null) {
            v4_1.put("isTransferManual", v12);
        }
        if (v13 != 0) {
            if (kotlin.text.StringsKt.isBlank(v13)) {
                v13 = 0;
            }
            if (v13 != 0) {
                v4_1.put("customerName", v13);
            }
        }
        if (v14 != 0) {
            if (kotlin.text.StringsKt.isBlank(v14)) {
                v14 = 0;
            }
            if (v14 != 0) {
                v4_1.put("customerCompany", v14);
            }
        }
        if (v15 != null) {
            if (kotlin.text.StringsKt.isBlank(v15)) {
                v15 = 0;
            }
            if (v15 != null) {
                v4_1.put("customerPhone", v15);
            }
        }
        return qe.t().reportCallRecord(v0_0.getResponseBody(v4_1), p20);
    }

    public final Object a(com.yunke.lib_call.postcall.CallEndReportSnapshot p27, kotlin.coroutines.jvm.internal.ContinuationImpl p28)
    {
        boolean v2_2;
        if (!(p28 instanceof com.yunke.lib_call.postcall.reports.p)) {
            v2_2 = new com.yunke.lib_call.postcall.reports.p(this, p28);
        } else {
            v2_2 = ((com.yunke.lib_call.postcall.reports.p) p28);
            long v3_6 = ((com.yunke.lib_call.postcall.reports.p) p28).label;
            if ((v3_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.p) p28).label = (v3_6 - -2147483648);
            }
        }
        String v1_6;
        boolean v0_3;
        String v1_3 = v2_2.result;
        long v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v2_2.label;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_3);
            if (!p27.getCustomerConnected()) {
                String v1_5 = p27.getUnconnectedRecordPath();
                v2_2.L$0 = p27;
                v2_2.label = 1;
                v1_3 = this.c(v1_5, v2_2);
                if (v1_3 != v3_1) {
                    v0_3 = p27;
                    v1_6 = ((Integer) v1_3);
                } else {
                    return v3_1;
                }
            } else {
                v0_3 = p27;
                v1_6 = 0;
            }
        } else {
            if (v4_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v0_3 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v2_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
            }
        }
        long v3_3;
        v0_3.getClass();
        boolean v2_8 = v0_3.getCustomerConnected();
        if (!v2_8) {
            v3_3 = com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED.getStatus();
        } else {
            v3_3 = com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED.getStatus();
        }
        int v13 = v3_3;
        int v19;
        if (!v2_8) {
            v19 = 0;
        } else {
            v19 = Integer.valueOf(v0_3.isTransferManual());
        }
        String v8 = v0_3.getCallActionId();
        int v9 = v0_3.getCallType().getType();
        long v3_9 = v0_3.getBusinessPhone();
        if (v3_9.length() == 0) {
            v3_9 = v0_3.getPhone();
        }
        String v10 = v3_9;
        long v11 = v0_3.getStartCallTime();
        long v3_10 = 0;
        if (v2_8) {
            v3_10 = kotlin.ranges.RangesKt.coerceAtLeast(v0_3.getCallDurationMs(), 0);
        }
        Integer v18;
        long v14 = v3_10;
        int v16 = v0_3.getHangUpType();
        int v17 = v0_3.getDialogueRounds();
        if (!v2_8) {
            v18 = v1_6;
        } else {
            v18 = 0;
        }
        int v20;
        String v1_7 = v0_3.getCustomerName();
        if (kotlin.text.StringsKt.isBlank(v1_7)) {
            v20 = 0;
        } else {
            v20 = v1_7;
        }
        int v21;
        String v1_1 = v0_3.getCustomerCompany();
        if (kotlin.text.StringsKt.isBlank(v1_1)) {
            v21 = 0;
        } else {
            v21 = v1_1;
        }
        String v22;
        String v1_2 = v0_3.getPhone();
        if ((kotlin.text.StringsKt.isBlank(v1_2)) || ((kotlin.text.StringsKt.isBlank(v0_3.getCustomerName())) && (kotlin.text.StringsKt.isBlank(v0_3.getCustomerCompany())))) {
            v22 = 0;
        } else {
            v22 = v1_2;
        }
        return new com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload(0, v8, v9, v10, v11, v13, v14, v16, v17, v18, v19, v20, v21, v22, 0, 16385, 0);
    }

    public final Object c(String p9, kotlin.coroutines.jvm.internal.ContinuationImpl p10)
    {
        com.yunke.lib_call.postcall.reports.q v0_2;
        if (!(p10 instanceof com.yunke.lib_call.postcall.reports.q)) {
            v0_2 = new com.yunke.lib_call.postcall.reports.q(this, p10);
        } else {
            v0_2 = ((com.yunke.lib_call.postcall.reports.q) p10);
            Object v1_2 = ((com.yunke.lib_call.postcall.reports.q) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.q) p10).label = (v1_2 - -2147483648);
            }
        }
        String v10_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_2.label;
        Integer v3_0 = 0;
        String v4 = this.c;
        int v5 = 1;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v10_1);
                if (tm2.T()) {
                    if ((p9) && (p9.length() != 0)) {
                        v0_2.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p9);
                        v0_2.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(this);
                        v0_2.I$0 = 0;
                        v0_2.label = 1;
                        v10_1 = yr4.a.a(p9, 15000, v0_2);
                        if (v10_1 != v1_1) {
                            Integer v8_11 = kotlin.Result.constructor-impl(((Integer) v10_1));
                        } else {
                            return v1_1;
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.w(v4, "未接通原因：无录音路径，用未识别");
                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(1);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(1);
                }
            } else {
                if (v2_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    this = ((String) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        } catch (Integer v8_9) {
            v8_11 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v8_9));
        }
        boolean v9_1 = kotlin.Result.exceptionOrNull-impl(v8_11);
        if (v9_1) {
            ec4.w("未接通原因解析失败: ", v9_1.getMessage(), v4);
        }
        if (!kotlin.Result.isFailure-impl(v8_11)) {
            v3_0 = v8_11;
        }
        Integer v3_2 = ((Integer) v3_0);
        if (v3_2 != null) {
            v5 = v3_2.intValue();
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v5);
    }

    public final Object d(int p22, kotlin.coroutines.jvm.internal.ContinuationImpl p23)
    {
        com.yunke.lib_call.postcall.reports.r v2_1;
        if (!(p23 instanceof com.yunke.lib_call.postcall.reports.r)) {
            v2_1 = new com.yunke.lib_call.postcall.reports.r(this, p23);
        } else {
            v2_1 = ((com.yunke.lib_call.postcall.reports.r) p23);
            Object v3_2 = ((com.yunke.lib_call.postcall.reports.r) p23).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.r) p23).label = (v3_2 - -2147483648);
            }
        }
        com.yunke.lib_http.bean.ResultBean v11_0;
        Exception v1_1;
        int v4_0;
        int v7_4;
        int v4_1;
        com.yunke.module_db.bean.ReportStepRetryRecord v8_1;
        java.util.ArrayList v10_0;
        java.util.Iterator v9_1;
        Exception v1_2 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_2 = v2_1.label;
        try {
            if (v4_2 == 0) {
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_0 = p22;
                Exception v1_5 = com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.queryPending(p22);
                if (v1_5 != null) {
                    int v7_6 = ((Iterable) v1_5);
                    com.yunke.module_db.bean.ReportStepRetryRecord v8_3 = new java.util.ArrayList();
                    int v7_7 = v7_6.iterator();
                    while (v7_7.hasNext()) {
                        java.util.Iterator v9_2 = v7_7.next();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_db.bean.ReportStepRetryRecord) this).getStep(), this.b.name())) {
                            v8_3.add(v9_2);
                        }
                    }
                    v9_1 = v8_3.iterator();
                    v11_0 = v1_5;
                    v1_1 = 0;
                    v10_0 = v8_3;
                    while (v9_1.hasNext()) {
                        Exception v0_4 = v9_1.next();
                        v8_1 = ((com.yunke.module_db.bean.ReportStepRetryRecord) v0_4);
                        if (v8_1.getRetryCount() < 20) {
                            int v7_3 = ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) com.yunke.lib_common.util.GSonUtil.fromJson(v8_1.getPayload(), com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload));
                            if (v7_3 != 0) {
                                try {
                                    v2_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v11_0);
                                    v2_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v10_0);
                                    v2_1.L$2 = v9_1;
                                    v2_1.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_4);
                                    v2_1.L$4 = v8_1;
                                    v2_1.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v7_3);
                                    v2_1.I$0 = v4_0;
                                    v2_1.I$1 = v1_1;
                                    v2_1.I$2 = 0;
                                    v2_1.label = 1;
                                    Exception v0_7 = com.yunke.lib_call.postcall.reports.NonTaskCallReporter.b(v7_3, v2_1);
                                } catch (Exception v0_1) {
                                    v7_4 = v4_0;
                                    v4_1 = v1_1;
                                }
                                if (v0_7 != v3_1) {
                                    v7_4 = v4_0;
                                    v4_1 = v1_1;
                                    v1_2 = v0_7;
                                    Exception v1_6 = ((com.yunke.lib_http.bean.ResultBean) v1_2);
                                    if (!g75.D(v1_6)) {
                                        com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v8_1.getId(), 0, (v8_1.getRetryCount() + 1), g75.b(v1_6), System.currentTimeMillis());
                                        v1_1 = v4_1;
                                        v4_0 = v7_4;
                                    } else {
                                        com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v8_1.getId(), 1, (v8_1.getRetryCount() + 1), "", System.currentTimeMillis());
                                    }
                                } else {
                                    return v3_1;
                                }
                            }
                        } else {
                            com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v8_1.getId(), 2, v8_1.getRetryCount(), "exhausted", System.currentTimeMillis());
                        }
                    }
                    return kotlin.Unit.INSTANCE;
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v4_2 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v4_1 = v2_1.I$1;
                    v7_4 = v2_1.I$0;
                    v8_1 = ((com.yunke.module_db.bean.ReportStepRetryRecord) v2_1.L$4);
                    v9_1 = ((java.util.Iterator) v2_1.L$2);
                    v10_0 = ((Iterable) v2_1.L$1);
                    v11_0 = ((java.util.List) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_2);
                }
            }
        } catch (Exception v0_1) {
        }
        com.yunke.module_db.manage.ReportStepRetryDbManage v13_0 = v8_1.getId();
        int v16_1 = (v8_1.getRetryCount() + 1);
        Exception v0_8 = v0_1.getMessage();
        if (v0_8 == null) {
            v0_8 = "";
        }
        com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v13_0, 0, v16_1, v0_8, System.currentTimeMillis());
    }

    public final Object e(jv3 p18, kotlin.coroutines.jvm.internal.ContinuationImpl p19)
    {
        long v4_3;
        if (!(p19 instanceof com.yunke.lib_call.postcall.reports.s)) {
            v4_3 = new com.yunke.lib_call.postcall.reports.s(this, p19);
        } else {
            v4_3 = ((com.yunke.lib_call.postcall.reports.s) p19);
            com.yunke.lib_call.postcall.StepStatus v5_7 = ((com.yunke.lib_call.postcall.reports.s) p19).label;
            if ((v5_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.s) p19).label = (v5_7 - -2147483648);
            }
        }
        com.yunke.lib_call.postcall.StepStatus v5_0;
        com.yunke.lib_call.postcall.ReportStep v10_5;
        com.yunke.lib_call.postcall.StepStatus v2_3;
        long v4_0;
        Exception v0_20;
        int v6_7;
        com.yunke.lib_call.postcall.StepStatus v2_0 = v4_3.result;
        com.yunke.lib_call.postcall.StepStatus v5_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v6_4 = v4_3.label;
        try {
            if (v6_4 == 0) {
                kotlin.ResultKt.throwOnFailure(v2_0);
                v6_7 = p18.a;
                if (kotlin.text.StringsKt.isBlank(v6_7.getTaskSubId())) {
                    com.yunke.lib_call.postcall.StepStatus v2_7 = v6_7.getCallActionId();
                    if (!kotlin.text.StringsKt.isBlank(v2_7)) {
                        v4_3.L$0 = p18;
                        v4_3.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v6_7);
                        v4_3.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_7);
                        v4_3.label = 1;
                        com.yunke.lib_call.postcall.ReportStep v10_4 = this.a(v6_7, v4_3);
                        if (v10_4 != v5_3) {
                            v10_5 = p18;
                            v0_20 = v2_7;
                            v2_0 = v10_4;
                            v2_3 = ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) v2_0);
                            try {
                                v4_3.L$0 = v10_5;
                                v4_3.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v6_7);
                                v4_3.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_20);
                                v4_3.L$3 = v2_3;
                                v4_3.label = 2;
                                Exception v0_25 = com.yunke.lib_call.postcall.reports.NonTaskCallReporter.b(v2_3, v4_3);
                            } catch (Exception v0_13) {
                                long v3_7 = v10_5;
                                ec4.w("reportCallRecord network/error: ", v0_13.getMessage(), this.c);
                                v3_7.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, v0_13.getMessage());
                                long v4_7 = this.f(v3_7, v2_3, v0_13.getMessage());
                                gv3 v7_3 = this.a;
                                if (v7_3 != null) {
                                    gv3.b(v7_3, v3_7.a.getReportId(), this.b, new bu2(this, v2_3, v3_7, v4_7, 0), 28);
                                }
                            }
                            if (v0_25 != v5_3) {
                                v5_0 = v2_3;
                                v4_0 = v10_5;
                                v2_0 = v0_25;
                                com.yunke.lib_call.postcall.StepStatus v2_1 = ((com.yunke.lib_http.bean.ResultBean) v2_0);
                                Exception v0_6 = this.c;
                                int v6_0 = v2_1.getCode();
                                String v9_0 = v2_1.getMessage();
                                com.yunke.lib_call.postcall.ReportStep v10_0 = v5_0.getCallId();
                                int v11_0 = v5_0.getCallStatus();
                                int v12 = v5_0.getDirection();
                                int v13 = v5_0.getDialogueRounds();
                                StringBuilder v14_1 = new StringBuilder("reportCallRecord result=");
                                v14_1.append(v6_0);
                                v14_1.append(" ");
                                v14_1.append(v9_0);
                                v14_1.append(" callId=");
                                v14_1.append(v10_0);
                                v14_1.append(" status=");
                                v14_1.append(v11_0);
                                v14_1.append(" direction=");
                                v14_1.append(v12);
                                v14_1.append(" rounds=");
                                v14_1.append(v13);
                                com.yunke.lib_common.util.LogUtil.w(v0_6, v14_1.toString());
                                long v3_6 = this.b;
                                if (!g75.D(v2_1)) {
                                    v4_0.d(v3_6, com.yunke.lib_call.postcall.StepStatus.FAILED, g75.b(v2_1));
                                    com.yunke.lib_call.postcall.StepStatus v2_2 = this.f(v4_0, v5_0, g75.b(v2_1));
                                    gv3 v7_1 = this.a;
                                    if (v7_1 != null) {
                                        v3_7 = v4_0;
                                        v2_3 = v5_0;
                                        try {
                                            gv3.b(v7_1, v4_0.a.getReportId(), this.b, new bu2(this, v2_3, v3_7, v2_2, 0), 28);
                                        } catch (Exception v0_13) {
                                        }
                                    }
                                } else {
                                    v4_0.d(v3_6, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
                                }
                            } else {
                                return v5_3;
                            }
                        }
                    } else {
                        ec4.w("skip: empty callActionId reportId=", v6_7.getReportId(), this.c);
                        p18.d(this.b, com.yunke.lib_call.postcall.StepStatus.SKIPPED, "empty callId");
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    qq0.s("skip: has taskSubId=", v6_7.getTaskSubId(), " reportId=", v6_7.getReportId(), this.c);
                    p18.d(this.b, com.yunke.lib_call.postcall.StepStatus.SKIPPED, "has taskSubId");
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v6_4 == 1) {
                    v0_20 = ((String) v4_3.L$2);
                    v6_7 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v4_3.L$1);
                    v10_5 = ((jv3) v4_3.L$0);
                    kotlin.ResultKt.throwOnFailure(v2_0);
                } else {
                    if (v6_4 != 2) {
                        br2.j("call to \'resume\' before \'invoke\' with coroutine");
                        return 0;
                    } else {
                        v5_0 = ((com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload) v4_3.L$3);
                        Exception v0 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v4_3.L$1);
                        v4_0 = ((jv3) v4_3.L$0);
                        kotlin.ResultKt.throwOnFailure(v2_0);
                    }
                }
            }
        } catch (Exception v0_13) {
            v3_7 = v4_0;
            v2_3 = v5_0;
        }
        return kotlin.Unit.INSTANCE;
    }

    public final long f(jv3 p17, com.yunke.lib_call.postcall.retry.NonTaskCallRetryPayload p18, String p19)
    {
        String v8;
        String v3 = p17.a.getReportId();
        String v4 = p18.getCallId();
        String v5 = this.b.name();
        com.yunke.module_db.manage.ReportStepRetryDbManage v1_1 = com.yunke.lib_common.util.GSonUtil.toJson(p18);
        if (v1_1 != null) {
            v8 = v1_1;
        } else {
            v8 = "";
        }
        String v9;
        if (p19 != null) {
            v9 = p19;
        } else {
            v9 = "";
        }
        return com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.insert(new com.yunke.module_db.bean.ReportStepRetryRecord(0, v3, v4, v5, 0, 0, v8, v9, System.currentTimeMillis(), System.currentTimeMillis(), 1, 0));
    }
}
