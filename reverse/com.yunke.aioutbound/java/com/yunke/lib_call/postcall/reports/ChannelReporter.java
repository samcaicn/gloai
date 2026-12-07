package com.yunke.lib_call.postcall.reports;
public final class ChannelReporter {
    public final gv3 a;
    public final com.yunke.lib_call.postcall.ReportStep b;
    public final String c;

    public ChannelReporter()
    {
        this(0, 1, 0);
        return;
    }

    public ChannelReporter(gv3 p1)
    {
        this.a = p1;
        this.b = com.yunke.lib_call.postcall.ReportStep.CHANNEL;
        this.c = "ChannelReporter";
        return;
    }

    public synthetic ChannelReporter(gv3 p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public final Object a(int p22, kotlin.coroutines.jvm.internal.ContinuationImpl p23)
    {
        com.yunke.lib_call.postcall.reports.l v2_1;
        if (!(p23 instanceof com.yunke.lib_call.postcall.reports.l)) {
            v2_1 = new com.yunke.lib_call.postcall.reports.l(this, p23);
        } else {
            v2_1 = ((com.yunke.lib_call.postcall.reports.l) p23);
            Object v3_2 = ((com.yunke.lib_call.postcall.reports.l) p23).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.l) p23).label = (v3_2 - -2147483648);
            }
        }
        com.yunke.lib_http.bean.ResultBean v11_0;
        com.yunke.module_db.bean.ReportStepRetryRecord v8_1;
        Exception v1_1;
        int v4_0;
        int v7_4;
        java.util.ArrayList v10_0;
        int v4_1;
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
                        Exception v0_5 = v9_1.next();
                        v8_1 = ((com.yunke.module_db.bean.ReportStepRetryRecord) v0_5);
                        if (v8_1.getRetryCount() < 20) {
                            int v7_3 = ((com.yunke.lib_call.postcall.retry.ChannelRetryPayload) com.yunke.lib_common.util.GSonUtil.fromJson(v8_1.getPayload(), com.yunke.lib_call.postcall.retry.ChannelRetryPayload));
                            if (v7_3 != 0) {
                                try {
                                    String v13_0 = v7_3.getActionId();
                                    Integer v14_0 = v7_3.getStatusCategory();
                                    String v15_1 = v7_3.getStatusName();
                                    v2_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v11_0);
                                    v2_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v10_0);
                                    v2_1.L$2 = v9_1;
                                    v2_1.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_5);
                                    v2_1.L$4 = v8_1;
                                    v2_1.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v7_3);
                                    v2_1.I$0 = v4_0;
                                    v2_1.I$1 = v1_1;
                                    v2_1.I$2 = 0;
                                    v2_1.label = 1;
                                    Exception v0_8 = qe.a.v0(v13_0, v14_0, v15_1, v2_1);
                                } catch (Exception v0_2) {
                                    v7_4 = v4_0;
                                    v4_1 = v1_1;
                                }
                                if (v0_8 != v3_1) {
                                    v7_4 = v4_0;
                                    v4_1 = v1_1;
                                    v1_2 = v0_8;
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
        } catch (Exception v0_2) {
        }
        String v13_1 = v8_1.getId();
        int v16_1 = (v8_1.getRetryCount() + 1);
        Exception v0_9 = v0_2.getMessage();
        if (v0_9 == null) {
            v0_9 = "";
        }
        com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v13_1, 0, v16_1, v0_9, System.currentTimeMillis());
    }

    public final Object b(jv3 p10, kotlin.coroutines.jvm.internal.ContinuationImpl p11)
    {
        com.yunke.lib_call.postcall.StepStatus v1_1;
        if (!(p11 instanceof com.yunke.lib_call.postcall.reports.m)) {
            v1_1 = new com.yunke.lib_call.postcall.reports.m(this, p11);
        } else {
            v1_1 = ((com.yunke.lib_call.postcall.reports.m) p11);
            String v2_4 = ((com.yunke.lib_call.postcall.reports.m) p11).label;
            if ((v2_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.m) p11).label = (v2_4 - -2147483648);
            }
        }
        String v11_4 = v1_1.result;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v3_0 = v1_1.label;
        try {
            if (v3_0 == null) {
                kotlin.ResultKt.throwOnFailure(v11_4);
                String v7_0 = kotlin.time.DurationKt.toDuration(2000, kotlin.time.DurationUnit.MILLISECONDS);
                v1_1.L$0 = p10;
                v1_1.label = 1;
                if (kotlinx.coroutines.DelayKt.delay-VtjQ1oo(v7_0, v1_1) != v2_3) {
                    String v11_8 = p10.a.getCallActionId();
                    if (!kotlin.text.StringsKt.isBlank(v11_8)) {
                        Integer v6_2 = p10.a.getStatusCategory();
                        String v7_2 = p10.a.getStatusName();
                        v1_1.L$0 = p10;
                        v1_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v11_8);
                        v1_1.label = 2;
                        v11_4 = qe.a.v0(v11_8, v6_2, v7_2, v1_1);
                        if (v11_4 != v2_3) {
                            String v11_11 = ((com.yunke.lib_http.bean.ResultBean) v11_4);
                            com.yunke.lib_call.postcall.StepStatus v1_5 = this.c;
                            String v2_5 = v11_11.getCode();
                            String v3_5 = v11_11.getMessage();
                            StringBuilder v5_2 = new StringBuilder("updateRecordFrom result=");
                            v5_2.append(v2_5);
                            v5_2.append(" ");
                            v5_2.append(v3_5);
                            com.yunke.lib_common.util.LogUtil.w(v1_5, v5_2.toString());
                            com.yunke.lib_call.postcall.StepStatus v1_7 = this.b;
                            if (!g75.D(v11_11)) {
                                p10.d(v1_7, com.yunke.lib_call.postcall.StepStatus.FAILED, g75.b(v11_11));
                                this.d(p10, this.c(p10, g75.b(v11_11)));
                            } else {
                                p10.d(v1_7, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
                            }
                        } else {
                            return v2_3;
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.w(this.c, "updateRecordFrom skip: empty actionId");
                        p10.d(this.b, com.yunke.lib_call.postcall.StepStatus.SKIPPED, 0);
                        return kotlin.Unit.INSTANCE;
                    }
                }
            } else {
                if (v3_0 == 1) {
                    p10 = ((jv3) v1_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v11_4);
                } else {
                    if (v3_0 != 2) {
                        br2.j("call to \'resume\' before \'invoke\' with coroutine");
                        return 0;
                    } else {
                        p10 = ((jv3) v1_1.L$0);
                        kotlin.ResultKt.throwOnFailure(v11_4);
                    }
                }
            }
        } catch (String v11_2) {
            ec4.w("updateRecordFrom network/error: ", v11_2.getMessage(), this.c);
            p10.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, v11_2.getMessage());
            this.d(p10, this.c(p10, v11_2.getMessage()));
        }
        return kotlin.Unit.INSTANCE;
    }

    public final long c(jv3 p19, String p20)
    {
        String v10;
        long v0_1 = p19.a;
        String v1_0 = new com.yunke.lib_call.postcall.retry.ChannelRetryPayload(0, v0_1.getCallActionId(), v0_1.getStatusCategory(), v0_1.getStatusName(), 1, 0);
        String v5_0 = v0_1.getReportId();
        String v6_0 = v0_1.getCallActionId();
        String v7_1 = this.b.name();
        long v0_4 = com.yunke.lib_common.util.GSonUtil.toJson(v1_0);
        if (v0_4 != 0) {
            v10 = v0_4;
        } else {
            v10 = "";
        }
        String v11;
        if (p20 != null) {
            v11 = p20;
        } else {
            v11 = "";
        }
        return com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.insert(new com.yunke.module_db.bean.ReportStepRetryRecord(0, v5_0, v6_0, v7_1, 0, 0, v10, v11, System.currentTimeMillis(), System.currentTimeMillis(), 1, 0));
    }

    public final void d(jv3 p11, long p12)
    {
        ye0 v0_1 = new com.yunke.lib_call.postcall.retry.ChannelRetryPayload(0, p11.a.getCallActionId(), p11.a.getStatusCategory(), p11.a.getStatusName(), 1, 0);
        gv3 v7 = this.a;
        if (v7 != null) {
            gv3.b(v7, p11.a.getReportId(), this.b, new ye0(v0_1, p11, this, p12, 0), 28);
        }
        return;
    }
}
