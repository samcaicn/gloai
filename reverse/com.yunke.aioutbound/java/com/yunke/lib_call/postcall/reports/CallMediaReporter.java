package com.yunke.lib_call.postcall.reports;
public final class CallMediaReporter {
    public final gv3 a;
    public final com.yunke.lib_call.postcall.ReportStep b;
    public final String c;

    public CallMediaReporter()
    {
        this(0, 1, 0);
        return;
    }

    public CallMediaReporter(gv3 p1)
    {
        this.a = p1;
        this.b = com.yunke.lib_call.postcall.ReportStep.MEDIA;
        this.c = "CallMediaReporter";
        return;
    }

    public synthetic CallMediaReporter(gv3 p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public final Object a(jv3 p20, kotlin.coroutines.jvm.internal.ContinuationImpl p21)
    {
        String v2_3;
        if (!(p21 instanceof com.yunke.lib_call.postcall.reports.i)) {
            v2_3 = new com.yunke.lib_call.postcall.reports.i(this, p21);
        } else {
            v2_3 = ((com.yunke.lib_call.postcall.reports.i) p21);
            String v3_18 = ((com.yunke.lib_call.postcall.reports.i) p21).label;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.i) p21).label = (v3_18 - -2147483648);
            }
        }
        String v3_2;
        String v14;
        com.yunke.lib_call.postcall.ReportStep v4_2;
        com.yunke.lib_call.postcall.ReportStep v7_1;
        String v2_11;
        it4 v5_8;
        Exception v0_31;
        Object v8_1;
        String v3_10;
        it4 v5_0;
        String v10_0;
        com.yunke.lib_call.postcall.ReportStep v6_0;
        String v9_1;
        com.yunke.lib_call.postcall.reports.i v12 = v2_3;
        Exception v0_9 = v12.result;
        String v2_9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v3_6 = v12.label;
        try {
            if (v3_6 == null) {
                kotlin.ResultKt.throwOnFailure(v0_9);
                Object v8_3 = kotlin.time.DurationKt.toDuration(1000, kotlin.time.DurationUnit.MILLISECONDS);
                v0_31 = p20;
                v12.L$0 = p20;
                v12.label = 1;
                if (kotlinx.coroutines.DelayKt.delay-VtjQ1oo(v8_3, v12) != v2_9) {
                    String v3_17 = v0_31.a;
                    v7_1 = com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.query(v0_31.b);
                    if (v7_1 != null) {
                        v7_1.setActionId(v3_17.getCallActionId());
                        v12.L$0 = v0_31;
                        v12.L$1 = v3_17;
                        v12.L$2 = v7_1;
                        v12.label = 2;
                        if (this.d(v0_31, v7_1, v12) != v2_9) {
                            v9_1 = v0_31;
                            v8_1 = v3_17;
                            v6_0 = v9_1.c;
                            String v3_23 = v8_1.getLocalRecordPath();
                            if ((v3_23 != null) && (v3_23.length() != 0)) {
                                v10_0 = new java.io.File(v3_23);
                                if ((!v10_0.exists()) || (!v10_0.isFile())) {
                                    String v2_2;
                                    com.yunke.lib_common.util.LogUtil.w(this.c, "record file missing ".concat(v3_23));
                                    Exception v0_2 = com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.query(v9_1.b);
                                    if (v0_2 == null) {
                                        v2_2 = 0;
                                    } else {
                                        v2_2 = v0_2.getPath();
                                    }
                                    if ((v2_2 == null) || ((v2_2.length() == 0) || (kotlin.text.StringsKt.Y(v0_2.getPath(), "/storage/emulated/0")))) {
                                        v9_1.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, "record file missing");
                                    } else {
                                        v6_0 = v0_2.getPath();
                                        v6_0.getClass();
                                        v9_1.c = v6_0;
                                        Exception v0_4 = v9_1.a.getCallingJson();
                                        if (v0_4 != null) {
                                            v0_4.setRecordUrl(v6_0);
                                        }
                                        v9_1.d(this.b, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
                                    }
                                } else {
                                    if (!v8_1.isWorkPhone()) {
                                        v14 = v3_23;
                                        com.yunke.lib_call.postcall.ReportStep v15 = v6_0;
                                        String v3_8 = v9_1;
                                        String v9_2 = v7_1;
                                        try {
                                            Exception v0_24;
                                            if (!kotlin.text.StringsKt.s(v14, ".wav")) {
                                                v0_24 = v14;
                                                it4 v5_4 = v10_0;
                                                String v10_1 = v0_24;
                                            } else {
                                                v0_24 = iv4.a(v14);
                                            }
                                        } catch (Exception v0_22) {
                                            ec4.w("wav convert failed: ", v0_22.getMessage(), this.c);
                                            v5_4 = v10_0;
                                            v10_1 = v14;
                                        }
                                        com.yunke.lib_call.postcall.ReportStep v6_6 = ((v8_1.getCallDurationMs() / 1000) + 1);
                                        Exception v0_25 = v8_1.getCallActionId();
                                        if (!kotlin.text.StringsKt.isBlank(v0_25)) {
                                            try {
                                                it4 v16_2 = v8_1.getStartConnectedTime();
                                                String v11_6 = v8_1.getPhone();
                                                v12.L$0 = v3_8;
                                                v12.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v8_1);
                                                v12.L$2 = v9_2;
                                                v12.L$3 = v15;
                                                v12.L$4 = v14;
                                                v12.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v5_4);
                                                v12.L$6 = v10_1;
                                                v12.L$7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_25);
                                                v12.J$0 = v6_6;
                                                v12.label = 4;
                                                it4 v16_3 = v3_8;
                                                String v3_9 = it4.a;
                                                try {
                                                    v0_9 = v3_9.q(v0_25, v16_2, v6_6, v9_2, v10_1, v11_6, v12);
                                                } catch (Exception v0_27) {
                                                    v2_11 = v10_1;
                                                    v3_10 = v14;
                                                    v5_8 = v16_3;
                                                    ec4.w("uploadFileToService failed: ", v0_27.getMessage(), this.c);
                                                    v5_8.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, v0_27.getMessage());
                                                    this.c(v5_8, v3_10, v2_11);
                                                    return kotlin.Unit.INSTANCE;
                                                }
                                                if (v0_9 != v2_9) {
                                                    v2_11 = v10_1;
                                                    v3_10 = v14;
                                                    v4_2 = v15;
                                                    v5_8 = v16_3;
                                                    v6_0 = ((String) v0_9);
                                                    if (v6_0.length() <= 0) {
                                                        com.yunke.lib_common.util.LogUtil.w(this.c, "uploadFileToService returned empty url");
                                                        v5_8.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, "empty resultUrl");
                                                        this.c(v5_8, v3_10, v2_11);
                                                        v6_0 = v4_2;
                                                    } else {
                                                        v5_8.getClass();
                                                        v5_8.c = v6_0;
                                                        Exception v0_36 = v5_8.a.getCallingJson();
                                                        if (v0_36 != null) {
                                                            v0_36.setRecordUrl(v6_0);
                                                        }
                                                        v5_8.d(this.b, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
                                                    }
                                                    v9_1 = v5_8;
                                                } else {
                                                    return v2_9;
                                                }
                                            } catch (Exception v0_27) {
                                                v16_3 = v3_9;
                                            }
                                        } else {
                                            ec4.w("uploadFile skip: empty actionId, keep local path=", v10_1, this.c);
                                            v3_8.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, "empty actionId");
                                            this.c(v3_8, v14, v10_1);
                                            v9_1 = v3_8;
                                            v6_0 = v15;
                                        }
                                    } else {
                                        try {
                                            v8_1.getPhone();
                                            v8_1.getRecordStartMs();
                                            v12.L$0 = v9_1;
                                            v12.L$1 = v8_1;
                                            v12.L$2 = v7_1;
                                            v12.L$3 = v6_0;
                                            v12.L$4 = v3_23;
                                            v12.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v10_0);
                                            v12.L$6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(this);
                                            v12.I$0 = 0;
                                            v12.label = 3;
                                            v0_9 = s50.a.f(v12);
                                        } catch (Exception v0_10) {
                                            v5_0 = v3_23;
                                            v3_2 = v10_0;
                                            Exception v0_16 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_10));
                                            v10_0 = v3_2;
                                            Exception v0_18 = kotlin.Result.exceptionOrNull-impl(v0_16);
                                            if (v0_18 != null) {
                                                ec4.w("merge uplink failed: ", v0_18.getMessage(), this.c);
                                            }
                                            v14 = v5_0;
                                        }
                                        if (v0_9 != v2_9) {
                                            v5_0 = v3_23;
                                            v3_2 = v10_0;
                                            v0_16 = kotlin.Result.constructor-impl(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(((Boolean) v0_9).booleanValue()));
                                        }
                                    }
                                }
                            } else {
                                ec4.w("localRecordPath empty phone=", v8_1.getPhone(), this.c);
                                v9_1.d(this.b, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
                            }
                        }
                    } else {
                        ec4.k(v0_31.b, "dbBean missing dbId=", this.c);
                        v0_31.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, "db missing");
                        return kotlin.Unit.INSTANCE;
                    }
                }
            } else {
                if (v3_6 == 1) {
                    String v3_16 = ((jv3) v12.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_9);
                    v0_31 = v3_16;
                } else {
                    if (v3_6 == 2) {
                        String v3_22 = ((com.yunke.module_db.bean.CallRecordDbBean) v12.L$2);
                        com.yunke.lib_call.postcall.ReportStep v6_14 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v12.L$1);
                        com.yunke.lib_call.postcall.ReportStep v7_8 = ((jv3) v12.L$0);
                        kotlin.ResultKt.throwOnFailure(v0_9);
                        v8_1 = v6_14;
                        v9_1 = v7_8;
                        v7_1 = v3_22;
                    } else {
                        if (v3_6 == 3) {
                            v3_2 = ((java.io.File) v12.L$5);
                            v5_0 = ((String) v12.L$4);
                            v6_0 = ((String) v12.L$3);
                            v7_1 = ((com.yunke.module_db.bean.CallRecordDbBean) v12.L$2);
                            v8_1 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v12.L$1);
                            v9_1 = ((jv3) v12.L$0);
                            kotlin.ResultKt.throwOnFailure(v0_9);
                        } else {
                            if (v3_6 != 4) {
                                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                                return 0;
                            } else {
                                v2_11 = ((String) v12.L$6);
                                v3_10 = ((String) v12.L$4);
                                v4_2 = ((String) v12.L$3);
                                it4 v5 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v12.L$1);
                                v5_8 = ((jv3) v12.L$0);
                                kotlin.ResultKt.throwOnFailure(v0_9);
                            }
                        }
                    }
                }
            }
        } catch (Exception v0_10) {
        } catch (Exception v0_27) {
            ec4.w("uploadFileToService failed: ", v0_27.getMessage(), this.c);
            v5_8.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, v0_27.getMessage());
            this.c(v5_8, v3_10, v2_11);
            return kotlin.Unit.INSTANCE;
        }
        v6_0.getClass();
        v9_1.c = v6_0;
        return kotlin.Unit.INSTANCE;
    }

    public final Object b(jv3 p8, kotlin.coroutines.jvm.internal.ContinuationImpl p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.lib_call.postcall.reports.j)) {
            v0_2 = new com.yunke.lib_call.postcall.reports.j(this, p9);
        } else {
            v0_2 = ((com.yunke.lib_call.postcall.reports.j) p9);
            Object v1_2 = ((com.yunke.lib_call.postcall.reports.j) p9).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.j) p9).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.lib_call.postcall.StepStatus v9_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            com.yunke.lib_call.postcall.StepStatus v9_3 = com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.query(p8.b);
            if (v9_3 != null) {
                v9_3.setActionId(p8.a.getCallActionId());
                v0_2.L$0 = p8;
                v0_2.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v9_3);
                v0_2.label = 1;
                if (this.d(p8, v9_3, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                ec4.k(p8.b, "runMeta dbBean missing dbId=", this.c);
                p8.d(this.b, com.yunke.lib_call.postcall.StepStatus.FAILED, "db missing");
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                p8 = ((jv3) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v9_1);
            }
        }
        p8.d(this.b, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
        return kotlin.Unit.INSTANCE;
    }

    public final void c(jv3 p10, String p11, String p12)
    {
        gv3 v0 = this.a;
        if (v0 != null) {
            v0.a(p10.a.getReportId(), this.b, 5, 3000, "file", new s40(p10, this, p12, p11, 0));
        }
        return;
    }

    public final Object d(jv3 p30, com.yunke.module_db.bean.CallRecordDbBean p31, kotlin.coroutines.jvm.internal.ContinuationImpl p32)
    {
        String v5_1;
        StringBuilder v2_0 = p30;
        if (!(p32 instanceof com.yunke.lib_call.postcall.reports.k)) {
            v5_1 = new com.yunke.lib_call.postcall.reports.k(this, p32);
        } else {
            v5_1 = ((com.yunke.lib_call.postcall.reports.k) p32);
            StringBuilder v6_5 = ((com.yunke.lib_call.postcall.reports.k) p32).label;
            if ((v6_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.k) p32).label = (v6_5 - -2147483648);
            }
        }
        com.yunke.module_api.bean.UploadCallRecordBean v10_2;
        Object v0_5 = v5_1.result;
        StringBuilder v6_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v7_2 = v5_1.label;
        if (v7_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_5);
            Object v0_27 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            if ((v0_27.isNormalAppMode()) && (!v0_27.isPersonal())) {
                Object v0_31;
                Object v0_30 = p30.a.getBridgeSession();
                if (v0_30 == null) {
                    v0_31 = 0;
                } else {
                    v0_31 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_30.e);
                }
                if (((v0_31 == null) || (v0_31.intValue() != 3)) && ((v0_31 == null) || (v0_31.intValue() != 4))) {
                    if (!kotlin.text.StringsKt.isBlank(p31.getActionId())) {
                        int v24;
                        if (p30.a.getCallType() != com.yunke.module_api.bean.CallTypeEnum.CALL_IN) {
                            v24 = 0;
                        } else {
                            v24 = 1;
                        }
                        java.util.List v7_7 = p30.a;
                        Object v0_40 = v7_7.getSimIccId();
                        if (v0_40.length() == 0) {
                            try {
                                Object v0_44 = kotlin.Result.constructor-impl(q40.C(com.yunke.lib_call.CallApp.INSTANCE.getContext(), 0));
                            } catch (Object v0_45) {
                                v0_44 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_45));
                            }
                            if (kotlin.Result.isFailure-impl(v0_44)) {
                                v0_44 = "";
                            }
                            v0_40 = ((String) v0_44);
                        }
                        Object v18_2 = v0_40;
                        Object v0_0 = v7_7.getSimPhone();
                        if (v0_0.length() == 0) {
                            v0_0 = q40.D(com.yunke.lib_call.CallApp.INSTANCE.getContext(), 0);
                        }
                        String v19 = v0_0;
                        long v15_0 = v7_7.getStartCallTime();
                        v10_2 = new com.yunke.module_api.bean.UploadCallRecordBean(p31.getActionId(), p31.getPhone(), (p31.getCallSeconds() / 1000), v15_0, 0, v18_2, v19, v15_0, p31.getCallStartTime(), v24, p31.getCustomerName(), 0, 2064, 0);
                        Object v0_3 = qe.a;
                        java.util.List v7_1 = kotlin.collections.CollectionsKt.listOf(v10_2);
                        v5_1.L$0 = p30;
                        v5_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p31);
                        v5_1.L$2 = v10_2;
                        v5_1.label = 1;
                        v0_3.getClass();
                        String v9_0 = com.yunke.lib_common.util.AppUtil.getDeviceBrand();
                        if (v9_0 == null) {
                            v9_0 = "unknown";
                        }
                        v0_5 = qe.t().uploadCallRecord(v9_0, v0_3.getResponseBody(v7_1), v5_1);
                        if (v0_5 != v6_4) {
                            Object v0_12 = ((com.yunke.lib_http.bean.ResultBean) v0_5);
                            if (!g75.D(v0_12)) {
                                String v4_0 = g75.b(v0_12);
                                String v5_5 = this.c;
                                Object v0_13 = v0_12.getCode();
                                StringBuilder v6_3 = new StringBuilder("uploadCallRecord business fail code=");
                                v6_3.append(v0_13);
                                v6_3.append(" msg=");
                                v6_3.append(v4_0);
                                com.yunke.lib_common.util.LogUtil.w(v5_5, v6_3.toString());
                                com.yunke.module_api.service.ApiService v11_3 = this.a;
                                if (v11_3 != null) {
                                    v11_3.a(v2_0.a.getReportId(), this.b, 3, 2000, "meta", new r40(v10_2, this, 0));
                                }
                            } else {
                                String v3_0 = this.c;
                                Object v0_20 = v0_12.getCode();
                                String v5_7 = new StringBuilder("uploadCallRecord success code=");
                                v5_7.append(v0_20);
                                com.yunke.lib_common.util.LogUtil.w(v3_0, v5_7.toString());
                            }
                        } else {
                            return v6_4;
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.w(this.c, "uploadCallRecord skip: empty actionId");
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    String v1_3 = this.c;
                    StringBuilder v2_4 = new StringBuilder("uploadCallRecord skip: bridgeType=");
                    v2_4.append(v0_31);
                    com.yunke.lib_common.util.LogUtil.i(v1_3, v2_4.toString());
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                com.yunke.lib_common.util.LogUtil.i(this.c, "uploadCallRecord skip: mode/personal");
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v7_2 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                StringBuilder v2_2 = ((com.yunke.module_api.bean.UploadCallRecordBean) v5_1.L$2);
                String v5_3 = ((jv3) v5_1.L$0);
                try {
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v10_2 = v2_2;
                    v2_0 = v5_3;
                } catch (Object v0_11) {
                    v10_2 = v2_0;
                    v2_0 = v5_3;
                    ec4.n("uploadCallRecord failed: ", v0_11.getMessage(), this.c);
                    com.yunke.module_api.service.ApiService v11_4 = this.a;
                    if (v11_4 != null) {
                        v11_4.a(v2_0.a.getReportId(), this.b, 3, 2000, "meta", new r40(v10_2, this, 0));
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
