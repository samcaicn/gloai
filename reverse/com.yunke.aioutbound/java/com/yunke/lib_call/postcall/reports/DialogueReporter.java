package com.yunke.lib_call.postcall.reports;
public final class DialogueReporter {
    public final gv3 a;
    public final com.yunke.lib_call.postcall.ReportStep b;
    public final String c;

    public DialogueReporter()
    {
        this(0, 1, 0);
        return;
    }

    public DialogueReporter(gv3 p1)
    {
        this.a = p1;
        this.b = com.yunke.lib_call.postcall.ReportStep.DIALOGUE;
        this.c = "DialogueReporter";
        return;
    }

    public synthetic DialogueReporter(gv3 p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public final Object a(int p25, kotlin.coroutines.jvm.internal.ContinuationImpl p26)
    {
        java.util.Iterator v2_1;
        if (!(p26 instanceof com.yunke.lib_call.postcall.reports.n)) {
            v2_1 = new com.yunke.lib_call.postcall.reports.n(this, p26);
        } else {
            v2_1 = ((com.yunke.lib_call.postcall.reports.n) p26);
            Object v3_2 = ((com.yunke.lib_call.postcall.reports.n) p26).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.n) p26).label = (v3_2 - -2147483648);
            }
        }
        java.util.Iterator v9_4;
        Exception v1_1;
        java.util.Iterator v13_0;
        String v15_1;
        qe v8_5;
        boolean v10_2;
        boolean v14;
        String v11_2;
        int v4_2;
        java.util.Iterator v2_2;
        int v7_3;
        int v4_0;
        Exception v1_2 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v2_1.label;
        try {
            if (v4_1 == 0) {
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_0 = p25;
                Exception v1_5 = com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.queryPending(p25);
                if (v1_5 != null) {
                    int v7_5 = ((Iterable) v1_5);
                    qe v8_7 = new java.util.ArrayList();
                    int v7_6 = v7_5.iterator();
                    while (v7_6.hasNext()) {
                        java.util.Iterator v9_6 = v7_6.next();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_db.bean.ReportStepRetryRecord) v9_6).getStep(), this.b.name())) {
                            v8_7.add(v9_6);
                        }
                    }
                    v15_1 = v1_5;
                    v13_0 = v2_1;
                    v1_1 = 0;
                    v14 = v8_7;
                    v2_2 = v8_7.iterator();
                    while (v2_2.hasNext()) {
                        Exception v0_6 = v2_2.next();
                        int v7_1 = ((com.yunke.module_db.bean.ReportStepRetryRecord) v0_6);
                        if (v7_1.getRetryCount() < 20) {
                            qe v8_3 = ((com.yunke.lib_call.postcall.retry.DialogueRetryPayload) com.yunke.lib_common.util.GSonUtil.fromJson(v7_1.getPayload(), com.yunke.lib_call.postcall.retry.DialogueRetryPayload));
                            if (v8_3 != null) {
                                try {
                                    boolean v10_0 = v8_3;
                                    qe v8_4 = v10_0.getActionId();
                                    java.util.Iterator v9_3 = v10_0.getRecordUrl();
                                    int v12_0 = String.valueOf(v10_0.getCallDurationMs());
                                    String v11_1 = v10_0.getHistoryTextJson();
                                    com.yunke.lib_call.postcall.retry.DialogueRetryPayload v17_1 = v10_0;
                                    boolean v10_1 = v12_0;
                                    int v12_1 = v17_1.getDirection();
                                    v13_0.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v15_1);
                                    v13_0.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v14);
                                    v13_0.L$2 = v2_2;
                                    v13_0.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_6);
                                    v13_0.L$4 = v7_1;
                                    v13_0.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v17_1);
                                    v13_0.I$0 = v4_0;
                                    v13_0.I$1 = v1_1;
                                    v13_0.I$2 = 0;
                                    v13_0.label = 1;
                                    qe v6_3 = v7_1;
                                    int v7_2 = qe.a;
                                    try {
                                        Exception v0_9 = v7_2.l0(v8_4, v9_3, v10_1, v11_1, v12_1, v13_0);
                                    } catch (Exception v0_2) {
                                        v9_4 = v2_2;
                                        v7_3 = v4_0;
                                        v8_5 = v6_3;
                                        v2_1 = v13_0;
                                        v10_2 = v14;
                                        v11_2 = v15_1;
                                        v4_2 = v1_1;
                                    }
                                    if (v0_9 != v3_1) {
                                        v9_4 = v2_2;
                                        v7_3 = v4_0;
                                        v8_5 = v6_3;
                                        v2_1 = v13_0;
                                        v10_2 = v14;
                                        v11_2 = v15_1;
                                        v4_2 = v1_1;
                                        v1_2 = v0_9;
                                        Exception v1_6 = ((com.yunke.lib_http.bean.ResultBean) v1_2);
                                        if (!g75.D(v1_6)) {
                                            com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v8_5.getId(), 0, (v8_5.getRetryCount() + 1), g75.b(v1_6), System.currentTimeMillis());
                                            v1_1 = v4_2;
                                            v2_2 = v9_4;
                                            v14 = v10_2;
                                            v15_1 = v11_2;
                                            v13_0 = v2_1;
                                            v4_0 = v7_3;
                                        } else {
                                            com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v8_5.getId(), 1, (v8_5.getRetryCount() + 1), "", System.currentTimeMillis());
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } catch (Exception v0_2) {
                                    v6_3 = v7_2;
                                }
                            }
                        } else {
                            com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v7_1.getId(), 2, v7_1.getRetryCount(), "exhausted", System.currentTimeMillis());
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
                    v4_2 = v2_1.I$1;
                    v7_3 = v2_1.I$0;
                    v8_5 = ((com.yunke.module_db.bean.ReportStepRetryRecord) v2_1.L$4);
                    v9_4 = ((java.util.Iterator) v2_1.L$2);
                    v10_2 = ((Iterable) v2_1.L$1);
                    v11_2 = ((java.util.List) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_2);
                }
            }
        } catch (Exception v0_2) {
        }
        java.util.Iterator v13_1 = v8_5.getId();
        qe v16_3 = (v8_5.getRetryCount() + 1);
        Exception v0_10 = v0_2.getMessage();
        if (v0_10 == null) {
            v0_10 = "";
        }
        com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v13_1, 0, v16_3, v0_10, System.currentTimeMillis());
    }

    public final Object b(jv3 p30, kotlin.coroutines.jvm.internal.ContinuationImpl p31)
    {
        int v4_1;
        jv3 v1_0 = p30;
        String v2_1 = "printLog business fail code=";
        if (!(p31 instanceof com.yunke.lib_call.postcall.reports.o)) {
            v4_1 = new com.yunke.lib_call.postcall.reports.o(this, p31);
        } else {
            v4_1 = ((com.yunke.lib_call.postcall.reports.o) p31);
            qe v5_20 = ((com.yunke.lib_call.postcall.reports.o) p31).label;
            if ((v5_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.o) p31).label = (v5_20 - -2147483648);
            }
        }
        com.yunke.lib_call.postcall.ReportStep v9_2;
        qe v5_13;
        com.yunke.lib_call.postcall.reports.o v11 = v4_1;
        Object v0_11 = v11.result;
        int v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        qe v5_9 = v11.label;
        try {
            if (v5_9 == null) {
                kotlin.ResultKt.throwOnFailure(v0_11);
                v5_13 = p30.a;
                v9_2 = v5_13.getCallActionId();
                Object v0_36 = v5_13.getCallingJson();
                if (v0_36 == null) {
                    if (v9_2.length() != 0) {
                        v2_1 = new java.util.ArrayList();
                        Object v0_3 = v5_13.getHistoryList();
                        StringBuilder v15_2 = v5_13.getStartConnectedTime();
                        String v10_1 = ((Iterable) v0_3);
                        int v12_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v10_1));
                        int v6_1 = v10_1.iterator();
                        String v10_2 = 0;
                        while (v6_1.hasNext()) {
                            Object v17_1 = v6_1.next();
                            int v8_1 = (v10_2 + 1);
                            if (v10_2 < null) {
                                kotlin.collections.CollectionsKt.throwIndexOverflow();
                            }
                            int v23;
                            String v10_6 = ((k70) v17_1);
                            if (v10_6.b != if0.a) {
                                v23 = 1;
                            } else {
                                v23 = 0;
                            }
                            qe v5_5;
                            qe v30_2 = v5_13;
                            int v7_3 = v6_1;
                            long v19 = (v10_6.d - v15_2);
                            if (v8_1 >= v0_3.size()) {
                                v5_5 = 0;
                            } else {
                                v5_5 = (((k70) v0_3.get(v8_1)).d - v15_2);
                            }
                            Object v25 = v0_3;
                            long v21_1 = v5_5;
                            qe v5_12 = (v19 + rq3.a(v10_6.a, "zh", Float.valueOf(1065353216)).a);
                            if ((1 > v21_1) || (v21_1 >= v5_12)) {
                                v21_1 = v5_12;
                            }
                            v12_2.add(Boolean.valueOf(v2_1.add(new com.yunke.module_api.bean.ChatTextBean(v19, v21_1, v23, v10_6.a))));
                            v5_13 = v30_2;
                            v6_1 = v7_3;
                            v10_2 = v8_1;
                            v0_3 = v25;
                            int v8 = 1;
                        }
                        qe v30_1 = v5_13;
                        if (v2_1.isEmpty()) {
                            com.yunke.lib_common.util.LogUtil.w(this.c, "saveRecording history empty");
                        }
                        Object v0_8;
                        int v7_1 = v1_0.c;
                        int v8_0 = String.valueOf(v30_1.getCallDurationMs());
                        int v6_2 = v9_2;
                        com.yunke.lib_call.postcall.ReportStep v9_0 = com.yunke.lib_common.util.GSonUtil.toJson(v2_1);
                        String v10_3 = com.yunke.module_api.bean.CallTypeEnum.CALL_IN;
                        if (v30_1.getCallType() != v10_3) {
                            v0_8 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
                        } else {
                            v0_8 = v10_3.getType();
                        }
                        String v10_4 = v0_8;
                        v11.L$0 = v1_0;
                        v11.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v30_1);
                        v11.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v6_2);
                        v11.L$3 = v2_1;
                        v11.label = 2;
                        v0_11 = qe.a.l0(v6_2, v7_1, v8_0, v9_0, v10_4, v11);
                        if (v0_11 != v4_2) {
                            Object v0_26 = ((com.yunke.lib_http.bean.ResultBean) v0_11);
                            if (!g75.D(v0_26)) {
                                int v4_4 = g75.b(v0_26);
                                qe v5_14 = this.c;
                                Object v0_27 = v0_26.getCode();
                                int v6_5 = new StringBuilder();
                                v6_5.append("saveRecording business fail code=");
                                v6_5.append(v0_27);
                                v6_5.append(" msg=");
                                v6_5.append(v4_4);
                                com.yunke.lib_common.util.LogUtil.w(v5_14, v6_5.toString());
                                v1_0.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, v4_4);
                                int v4_5 = this.c(v1_0, v2_1, v4_4);
                                int v7_6 = this.a;
                                if (v7_6 != 0) {
                                    gv3.b(v7_6, v1_0.a.getReportId(), this.b, new o51(v1_0, v2_1, this, v4_5, 0), 28);
                                }
                            } else {
                                v1_0.d(this.b, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
                            }
                        } else {
                            return v4_2;
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.w(this.c, "saveRecording skip: empty actionId");
                        v1_0.d(this.b, com.yunke.lib_call.postcall.StepStatus.SKIPPED, 0);
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    v0_36.setScriptType(v5_13.getScriptType());
                    if (v0_36.getCallActionId().length() == 0) {
                        v0_36.setCallActionId(v9_2);
                    }
                    if (p30.c.length() > 0) {
                        v0_36.setRecordUrl(p30.c);
                    }
                    qq0.r("printLog actionId=", v0_36.getCallActionId(), this.c);
                    String v10_14 = qe.a;
                    v11.L$0 = p30;
                    v11.L$1 = v5_13;
                    v11.L$2 = v9_2;
                    v11.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_36);
                    v11.I$0 = 0;
                    v11.label = 1;
                    v10_14.getClass();
                    v0_11 = qe.t().printLog(v10_14.getResponseBody(v0_36), v11);
                    if (v0_11 != v4_2) {
                        Object v0_42 = ((com.yunke.lib_http.bean.ResultBean) v0_11);
                        if (g75.D(v0_42)) {
                        } else {
                            String v10_17 = this.c;
                            int v12_0 = v0_42.getCode();
                            Object v0_0 = g75.b(v0_42);
                            StringBuilder v15_1 = new StringBuilder("printLog business fail code=");
                            v15_1.append(v12_0);
                            v15_1.append(" msg=");
                            v15_1.append(v0_0);
                            com.yunke.lib_common.util.LogUtil.w(v10_17, v15_1.toString());
                        }
                    } else {
                        return v4_2;
                    }
                }
            } else {
                if (v5_9 == 1) {
                    jv3 v1_5 = ((String) v11.L$2);
                    v5_13 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v11.L$1);
                    com.yunke.lib_call.postcall.ReportStep v9_5 = ((jv3) v11.L$0);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_11);
                        v9_2 = v1_5;
                        v1_0 = v9_5;
                    } catch (Object v0_41) {
                        jv3 v28_3 = v9_2;
                        v9_2 = v1_0;
                        v1_0 = v28_3;
                        ec4.w("printLog failed: ", v0_41.getMessage(), this.c);
                    }
                } else {
                    if (v5_9 != 2) {
                        br2.j("call to \'resume\' before \'invoke\' with coroutine");
                        return 0;
                    } else {
                        jv3 v1_2 = ((java.util.ArrayList) v11.L$3);
                        String v2 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v11.L$1);
                        String v2_7 = ((jv3) v11.L$0);
                        try {
                            kotlin.ResultKt.throwOnFailure(v0_11);
                            v2_1 = v1_2;
                            v1_0 = v2_7;
                        } catch (Object v0_25) {
                            jv3 v28_1 = v2_1;
                            v2_1 = v1_0;
                            v1_0 = v28_1;
                            ec4.w("saveRecording failed: ", v0_25.getMessage(), this.c);
                            v1_0.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, v0_25.getMessage());
                            int v4_10 = this.c(v1_0, v2_1, v0_25.getMessage());
                            int v7_7 = this.a;
                            if (v7_7 != 0) {
                                gv3.b(v7_7, v1_0.a.getReportId(), this.b, new o51(v1_0, v2_1, this, v4_10, 0), 28);
                            }
                        }
                    }
                }
            }
        } catch (Object v0_41) {
        }
        return kotlin.Unit.INSTANCE;
    }

    public final long c(jv3 p30, java.util.ArrayList p31, String p32)
    {
        String v8;
        com.yunke.lib_call.postcall.CallEndReportSnapshot v1 = p30.a;
        String v4 = v1.getCallActionId();
        String v5 = p30.c;
        long v6 = v1.getCallDurationMs();
        long v0_9 = com.yunke.lib_common.util.GSonUtil.toJson(p31);
        if (v0_9 != 0) {
            v8 = v0_9;
        } else {
            v8 = "";
        }
        long v0_3;
        int v3_0 = com.yunke.module_api.bean.CallTypeEnum.CALL_IN;
        if (v1.getCallType() != v3_0) {
            v0_3 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        } else {
            v0_3 = v3_0.getType();
        }
        String v21;
        com.yunke.lib_call.postcall.retry.DialogueRetryPayload v2_1 = new com.yunke.lib_call.postcall.retry.DialogueRetryPayload(0, v4, v5, v6, v8, v0_3, 1, 0);
        String v16 = v1.getReportId();
        String v17 = v1.getCallActionId();
        String v18 = this.b.name();
        long v0_6 = com.yunke.lib_common.util.GSonUtil.toJson(v2_1);
        if (v0_6 != 0) {
            v21 = v0_6;
        } else {
            v21 = "";
        }
        String v22;
        if (p32 != null) {
            v22 = p32;
        } else {
            v22 = "";
        }
        return com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.insert(new com.yunke.module_db.bean.ReportStepRetryRecord(0, v16, v17, v18, 0, 0, v21, v22, System.currentTimeMillis(), System.currentTimeMillis(), 1, 0));
    }
}
