package com.yunke.lib_call.postcall.reports;
public final class BillingReporter {
    public final gv3 a;
    public final com.yunke.lib_call.postcall.ReportStep b;
    public final String c;

    public BillingReporter()
    {
        this(0, 1, 0);
        return;
    }

    public BillingReporter(gv3 p1)
    {
        this.a = p1;
        this.b = com.yunke.lib_call.postcall.ReportStep.BILLING;
        this.c = "BillingReporter";
        return;
    }

    public synthetic BillingReporter(gv3 p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public final Object a(int p30, kotlin.coroutines.jvm.internal.ContinuationImpl p31)
    {
        int v2_1;
        if (!(p31 instanceof com.yunke.lib_call.postcall.reports.g)) {
            v2_1 = new com.yunke.lib_call.postcall.reports.g(this, p31);
        } else {
            v2_1 = ((com.yunke.lib_call.postcall.reports.g) p31);
            Object v3_2 = ((com.yunke.lib_call.postcall.reports.g) p31).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.g) p31).label = (v3_2 - -2147483648);
            }
        }
        String v26;
        String v8_2;
        int v9_5;
        int v25;
        int v7_0;
        int v4_2;
        String v11_1;
        Exception v1_1;
        int v7_2;
        int v4_0;
        int v10_4;
        Exception v1_2 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v2_1.label;
        try {
            if (v4_1 == 0) {
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_0 = p30;
                Exception v1_5 = com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.queryPending(p30);
                if (v1_5 != null) {
                    int v7_4 = ((Iterable) v1_5);
                    String v8_4 = new java.util.ArrayList();
                    int v7_5 = v7_4.iterator();
                    while (v7_5.hasNext()) {
                        int v9_7 = v7_5.next();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_db.bean.ReportStepRetryRecord) v9_7).getStep(), this.b.name())) {
                            v8_4.add(v9_7);
                        }
                    }
                    v7_0 = v8_4.iterator();
                    v26 = v1_5;
                    v1_1 = 0;
                    v25 = v8_4;
                    while (v7_0.hasNext()) {
                        Exception v0_6 = v7_0.next();
                        String v8_1 = ((com.yunke.module_db.bean.ReportStepRetryRecord) v0_6);
                        if (v8_1.getRetryCount() < 20) {
                            int v9_3 = ((com.yunke.lib_call.postcall.retry.BillingRetryPayload) com.yunke.lib_common.util.GSonUtil.fromJson(v8_1.getPayload(), com.yunke.lib_call.postcall.retry.BillingRetryPayload));
                            if (v9_3 != 0) {
                                try {
                                    String v11_0 = v9_3.getActionId();
                                    long v12_0 = v9_3;
                                    int v9_4 = v12_0.getBusinessPhone();
                                    long v14_0 = v11_0;
                                    int v10_3 = v12_0.getStartCallTime();
                                    com.yunke.lib_call.postcall.retry.BillingRetryPayload v15_1 = v12_0;
                                    long v12_1 = v15_1.getStartConnectedTime();
                                    int v18_1 = v14_0;
                                    com.yunke.lib_call.postcall.retry.BillingRetryPayload v17_1 = v15_1;
                                    long v14_1 = v17_1.getCallDurationMs();
                                    int v19_0 = v17_1;
                                    long v16_2 = v19_0.getCallDisconnectedTime();
                                    String v21 = v18_1;
                                    int v18_2 = v19_0.getLargeModel();
                                    boolean v22_0 = v19_0;
                                    int v19_1 = v22_0.getCallTypeApi();
                                    int v24_0 = v21;
                                    long v20_1 = v22_0.getManualDuration();
                                    com.yunke.lib_call.postcall.retry.BillingRetryPayload v27 = v22_0;
                                    boolean v22_1 = v27.getUseSipMode();
                                    String v23_1 = v27.getBleDeviceNo();
                                    v2_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v26);
                                    v2_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v25);
                                    v2_1.L$2 = v7_0;
                                    v2_1.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_6);
                                    v2_1.L$4 = v8_1;
                                    v2_1.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v27);
                                    v2_1.I$0 = v4_0;
                                    v2_1.I$1 = v1_1;
                                    v2_1.I$2 = 0;
                                    v2_1.label = 1;
                                    String v6_4 = v8_1;
                                    v8_2 = v24_0;
                                    int v24_1 = v2_1;
                                    int v2_2 = v7_0;
                                    int v7_1 = qe.a;
                                    try {
                                        Exception v0_9 = v7_1.q(v8_2, v9_4, v10_3, v12_1, v14_1, v16_2, v18_2, v19_1, v20_1, v22_1, v23_1, v24_1);
                                    } catch (Exception v0_2) {
                                        v9_5 = v2_2;
                                        v7_2 = v4_0;
                                        v8_2 = v6_4;
                                        v2_1 = v24_1;
                                        v10_4 = v25;
                                        v11_1 = v26;
                                        v4_2 = v1_1;
                                    }
                                    if (v0_9 != v3_1) {
                                        v9_5 = v2_2;
                                        v7_2 = v4_0;
                                        v8_2 = v6_4;
                                        v2_1 = v24_1;
                                        v10_4 = v25;
                                        v11_1 = v26;
                                        v4_2 = v1_1;
                                        v1_2 = v0_9;
                                        Exception v1_6 = ((com.yunke.lib_http.bean.ResultBean) v1_2);
                                        if (!g75.D(v1_6)) {
                                            com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v8_2.getId(), 0, (v8_2.getRetryCount() + 1), g75.b(v1_6), System.currentTimeMillis());
                                            v1_1 = v4_2;
                                            v7_0 = v9_5;
                                            v25 = v10_4;
                                            v26 = v11_1;
                                            v4_0 = v7_2;
                                        } else {
                                            com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v8_2.getId(), 1, (v8_2.getRetryCount() + 1), "", System.currentTimeMillis());
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } catch (Exception v0_2) {
                                    v24_1 = v2_2;
                                    v9_5 = v7_1;
                                    v7_2 = v4_0;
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
                if (v4_1 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v4_2 = v2_1.I$1;
                    v7_2 = v2_1.I$0;
                    v8_2 = ((com.yunke.module_db.bean.ReportStepRetryRecord) v2_1.L$4);
                    v9_5 = ((java.util.Iterator) v2_1.L$2);
                    v10_4 = ((Iterable) v2_1.L$1);
                    v11_1 = ((java.util.List) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_2);
                }
            }
        } catch (Exception v0_2) {
        }
        qe v13_1 = v8_2.getId();
        long v16_3 = (v8_2.getRetryCount() + 1);
        Exception v0_10 = v0_2.getMessage();
        if (v0_10 == null) {
            v0_10 = "";
        }
        com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.updateStatus(v13_1, 0, v16_3, v0_10, System.currentTimeMillis());
    }

    public final Object b(jv3 p29, kotlin.coroutines.jvm.internal.ContinuationImpl p30)
    {
        StringBuilder v4_1;
        jv3 v2_0 = p29;
        if (!(p30 instanceof com.yunke.lib_call.postcall.reports.h)) {
            v4_1 = new com.yunke.lib_call.postcall.reports.h(this, p30);
        } else {
            v4_1 = ((com.yunke.lib_call.postcall.reports.h) p30);
            Object v5_9 = ((com.yunke.lib_call.postcall.reports.h) p30).label;
            if ((v5_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.h) p30).label = (v5_9 - -2147483648);
            }
        }
        StringBuilder v4_2;
        Object v0_3 = v4_1.result;
        Object v5_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v6_0 = v4_1.label;
        try {
            if (v6_0 == null) {
                kotlin.ResultKt.throwOnFailure(v0_3);
                if (p29.g.compareAndSet(0, 1)) {
                    Object v0_29 = p29.a;
                    if ((v2.c()) && (v0_29.getScriptType() != q51.b.a())) {
                        if (!v0_29.getCustomerConnected()) {
                            long v10_6;
                            long v10_5 = v0_29.getBridgeSession();
                            if (v10_5 == 0) {
                                v10_6 = 0;
                            } else {
                                v10_6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v10_5.e);
                            }
                            if (kotlin.collections.CollectionsKt.contains(((Iterable) kotlin.collections.CollectionsKt.listOf(new Integer[] {kotlin.coroutines.jvm.internal.Boxing.boxInt(3), kotlin.coroutines.jvm.internal.Boxing.boxInt(4)}))), v10_6)) {
                                com.yunke.lib_common.util.LogUtil.w(this.c, "skip billing: bridge callee not connected");
                                p29.d(this.b, com.yunke.lib_call.postcall.StepStatus.SKIPPED, 0);
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                        if ((!v0_29.isBaiRongTask()) && (v0_29.getScriptType() != q51.g.a())) {
                            String v6_15 = v0_29.getCallActionId();
                            if (!kotlin.text.StringsKt.isBlank(v6_15)) {
                                long v10_11 = v5_2;
                                int v17_1;
                                String v7_4 = v0_29.getBusinessPhone();
                                long v12_1 = v0_29.getStartCallTime();
                                long v15 = 0;
                                if (!v0_29.getCustomerConnected()) {
                                    v17_1 = 0;
                                } else {
                                    v17_1 = v0_29.getStartConnectedTime();
                                }
                                if (v0_29.getCustomerConnected()) {
                                    v15 = v0_29.getCallDurationMs();
                                }
                                long v19 = v0_29.getCallDisconnectedTime();
                                long v14_3 = v12_1;
                                long v12_0 = v15;
                                int v16 = v0_29.getLargeModel();
                                long v18_0 = v10_11;
                                long v10_0 = v17_1;
                                int v17_0 = v0_29.getCallTypeApi();
                                long v22_0 = v14_3;
                                long v14_0 = v19;
                                boolean v20_0 = v18_0;
                                long v18_1 = v0_29.getManualDuration();
                                com.yunke.lib_call.postcall.StepStatus v24 = v20_0;
                                boolean v20_1 = v0_29.getUseSipMode();
                                String v21_1 = v0_29.getBleDeviceNo();
                                v4_1.L$0 = p29;
                                v4_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_29);
                                v4_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v6_15);
                                v4_1.label = 1;
                                Object v0_2 = v24;
                                v4_2 = 0;
                                Object v5_0 = qe.a.q(v6_15, v7_4, v22_0, v10_0, v12_0, v14_0, v16, v17_0, v18_1, v20_1, v21_1, v4_1);
                                if (v5_0 != v0_2) {
                                    v0_3 = v5_0;
                                    Object v0_18 = ((com.yunke.lib_http.bean.ResultBean) v0_3);
                                    if (!g75.D(v0_18)) {
                                        StringBuilder v4_5 = g75.b(v0_18);
                                        Object v5_4 = this.c;
                                        String v6_1 = v0_18.getCode();
                                        String v7_2 = new StringBuilder("deductionRecord business fail code=");
                                        v7_2.append(v6_1);
                                        v7_2.append(" msg=");
                                        v7_2.append(v4_5);
                                        com.yunke.lib_common.util.LogUtil.w(v5_4, v7_2.toString());
                                        v2_0.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, v4_5);
                                        if (!gj0.c(v0_18.getCode(), v4_5)) {
                                            String v3_2 = 0;
                                            try {
                                                v2_0.g.set(0);
                                                this.d(v2_0, this.c(v2_0, v4_5));
                                            } catch (Object v0_17) {
                                                ec4.w("deductionRecord network/error: ", v0_17.getMessage(), this.c);
                                                v2_0.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, v0_17.getMessage());
                                                v2_0.g.set(v3_2);
                                                this.d(v2_0, this.c(v2_0, v0_17.getMessage()));
                                            }
                                        } else {
                                            this.e(v4_5);
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                        v2_0.d(this.b, com.yunke.lib_call.postcall.StepStatus.SUCCESS, v4_2);
                                    }
                                } else {
                                    return v0_2;
                                }
                            } else {
                                com.yunke.lib_common.util.LogUtil.w(this.c, "skip billing: empty actionId");
                                p29.d(this.b, com.yunke.lib_call.postcall.StepStatus.SKIPPED, 0);
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            p29.d(this.b, com.yunke.lib_call.postcall.StepStatus.SKIPPED, 0);
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        p29.d(this.b, com.yunke.lib_call.postcall.StepStatus.SKIPPED, 0);
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    p29.d(this.b, com.yunke.lib_call.postcall.StepStatus.SKIPPED, 0);
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v6_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    jv3 v2 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v4_1.L$1);
                    v2_0 = ((jv3) v4_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                    v4_2 = 0;
                }
            }
        } catch (Object v0_17) {
            v3_2 = 0;
        }
        return kotlin.Unit.INSTANCE;
    }

    public final long c(jv3 p24, String p25)
    {
        int v9_0;
        long v0_1 = p24.a;
        long v3_0 = v0_1.getCallActionId();
        String v4 = v0_1.getBusinessPhone();
        String v5_1 = v0_1.getStartCallTime();
        String v7_0 = 0;
        if (!v0_1.getCustomerConnected()) {
            v9_0 = 0;
        } else {
            v9_0 = v0_1.getStartConnectedTime();
        }
        if (v0_1.getCustomerConnected()) {
            v7_0 = v0_1.getCallDurationMs();
        }
        String v10;
        String v1_1 = new com.yunke.lib_call.postcall.retry.BillingRetryPayload(0, v3_0, v4, v5_1, v9_0, v7_0, v0_1.getCallDisconnectedTime(), v0_1.getLargeModel(), v0_1.getCallTypeApi(), v0_1.getManualDuration(), v0_1.getUseSipMode(), v0_1.getBleDeviceNo(), 1, 0);
        String v5_0 = v0_1.getReportId();
        String v6 = v0_1.getCallActionId();
        String v7_2 = this.b.name();
        long v0_4 = com.yunke.lib_common.util.GSonUtil.toJson(v1_1);
        if (v0_4 != 0) {
            v10 = v0_4;
        } else {
            v10 = "";
        }
        String v11_1;
        if (p25 != null) {
            v11_1 = p25;
        } else {
            v11_1 = "";
        }
        return com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.insert(new com.yunke.module_db.bean.ReportStepRetryRecord(0, v5_0, v6, v7_2, 0, 0, v10, v11_1, System.currentTimeMillis(), System.currentTimeMillis(), 1, 0));
    }

    public final void d(jv3 p25, long p26)
    {
        long v4_1;
        rp v0_0 = p25.a;
        int v1_0 = new com.yunke.lib_call.postcall.retry.BillingRetryPayload;
        int v6_1 = v0_0.getCallActionId();
        gv3 v7_1 = v0_0.getBusinessPhone();
        String v8_1 = v0_0.getStartCallTime();
        long v10_0 = 0;
        if (!v0_0.getCustomerConnected()) {
            v4_1 = 0;
        } else {
            v4_1 = v0_0.getStartConnectedTime();
        }
        if (v0_0.getCustomerConnected()) {
            v10_0 = v0_0.getCallDurationMs();
        }
        v1_0(0, v6_1, v7_1, v8_1, v4_1, v10_0, v0_0.getCallDisconnectedTime(), v0_0.getLargeModel(), v0_0.getCallTypeApi(), v0_0.getManualDuration(), v0_0.getUseSipMode(), v0_0.getBleDeviceNo(), 1, 0);
        gv3 v7_0 = this.a;
        if (v7_0 != null) {
            gv3.b(v7_0, p25.a.getReportId(), this.b, new rp(v1_0, p25, this, p26, 0), 28);
        }
        return;
    }

    public final void e(String p2)
    {
        com.yunke.lib_common.util.LogUtil.w(this.c, "billing insufficient → stop dial queue: ".concat(p2));
        g2.o0("billing_balance_block", 0);
        g2.B("billing_balance_block");
        return;
    }
}
