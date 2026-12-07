package com.yunke.lib_call.postcall.reports;
public final class AnalyzeReporter {
    public static final sc x;
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final java.util.List h;
    public final java.util.ArrayList i;
    public final boolean j;
    public final String k;
    public final com.yunke.module_api.bean.CallTypeEnum l;
    public final String m;
    public final boolean n;
    public final String o;
    public final com.yunke.lib_call.postcall.ReportStep p;
    public final androidx.lifecycle.MutableLiveData q;
    public final androidx.lifecycle.MutableLiveData r;
    public volatile com.yunke.module_api.bean.AnalyzeBean s;
    public final kotlinx.coroutines.CompletableDeferred t;
    public volatile boolean u;
    public volatile boolean v;
    public volatile String w;

    static AnalyzeReporter()
    {
        com.yunke.lib_call.postcall.reports.AnalyzeReporter.x = new sc();
        return;
    }

    public AnalyzeReporter(long p1, String p3, String p4, String p5, String p6, String p7, String p8, java.util.List p9, java.util.ArrayList p10, boolean p11, String p12, com.yunke.module_api.bean.CallTypeEnum p13, String p14, boolean p15)
    {
        p3.getClass();
        p4.getClass();
        p5.getClass();
        p6.getClass();
        p9.getClass();
        p10.getClass();
        p12.getClass();
        p13.getClass();
        p14.getClass();
        this.a = p1;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = p10;
        this.j = p11;
        this.k = p12;
        this.l = p13;
        this.m = p14;
        this.n = p15;
        this.o = "AnalyzeReporter";
        this.p = com.yunke.lib_call.postcall.ReportStep.ANALYZE_WAIT;
        this.q = new androidx.lifecycle.MutableLiveData();
        this.r = new androidx.lifecycle.MutableLiveData();
        this.t = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default(0, 1, 0);
        this.v = 1;
        return;
    }

    public synthetic AnalyzeReporter(long p19, String p21, String p22, String p23, String p24, String p25, String p26, java.util.List p27, java.util.ArrayList p28, boolean p29, String p30, com.yunke.module_api.bean.CallTypeEnum p31, String p32, boolean p33, int p34, kotlin.jvm.internal.DefaultConstructorMarker p35)
    {
        boolean v13;
        if ((p34 & 512) == 0) {
            v13 = p29;
        } else {
            v13 = 1;
        }
        String v14;
        if ((p34 & 1024) == 0) {
            v14 = p30;
        } else {
            v14 = "";
        }
        com.yunke.module_api.bean.CallTypeEnum v15;
        if ((p34 & 2048) == 0) {
            v15 = p31;
        } else {
            v15 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT;
        }
        String v16;
        if ((p34 & 4096) == 0) {
            v16 = p32;
        } else {
            v16 = "";
        }
        boolean v17;
        if ((p34 & 8192) == 0) {
            v17 = p33;
        } else {
            v17 = 0;
        }
        this(p19, p21, p22, p23, p24, p25, p26, p27, p28, v13, v14, v15, v16, v17);
        return;
    }

    public final Object a(android.content.Context p18, jv3 p19, String p20, kotlin.coroutines.jvm.internal.ContinuationImpl p21)
    {
        String v2_1;
        if (!(p21 instanceof com.yunke.lib_call.postcall.reports.a)) {
            v2_1 = new com.yunke.lib_call.postcall.reports.a(this, p21);
        } else {
            v2_1 = ((com.yunke.lib_call.postcall.reports.a) p21);
            Object v3_2 = ((com.yunke.lib_call.postcall.reports.a) p21).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.a) p21).label = (v3_2 - -2147483648);
            }
        }
        android.content.Context v4_1;
        jv3 v8_0;
        String v10;
        Object v1_3 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.content.Context v4_0 = v2_1.label;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_3);
            Object v1_4 = qe.a;
            v4_1 = p18;
            v2_1.L$0 = p18;
            v8_0 = p19;
            v2_1.L$1 = p19;
            v2_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p20);
            v2_1.label = 1;
            v10 = p20;
            v1_3 = qe.t().getCallSummary(v1_4.getResponseBody(ee.u(v1_4, "bairongRequestId", p20)), v2_1);
            if (v1_3 != v3_1) {
                Object v1_6 = ((com.yunke.lib_http.bean.ResultBean) v1_3);
                com.yunke.lib_call.postcall.ReportStep v11_3 = this.o;
                if (!v1_6.getSuccess()) {
                    Object v0_11 = new StringBuilder("百融分析失败：result=");
                    v0_11.append(v1_6);
                    com.yunke.lib_common.util.LogUtil.w(v11_3, v0_11.toString());
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    int v9_10;
                    int v9_6 = v1_6.getData();
                    StringBuilder v13_1 = new StringBuilder("百融分析：");
                    v13_1.append(v9_6);
                    com.yunke.lib_common.util.LogUtil.w(v11_3, v13_1.toString());
                    int v9_9 = ((com.yunke.module_api.bean.BaiRongCallSummary) v1_6.getData());
                    if (v9_9 == 0) {
                        v9_10 = 0;
                    } else {
                        v9_10 = v9_9.toAnalyzeBean();
                    }
                    com.yunke.lib_call.postcall.ReportStep v11_5 = ((com.yunke.module_api.bean.BaiRongCallSummary) v1_6.getData());
                    if (((v11_5 == null) || (v11_5.getAnalysisCompleted())) && (v9_10 != 0)) {
                        this.s = v9_10;
                        if (((com.yunke.module_api.bean.BaiRongCallSummary) v1_6.getData()) != null) {
                            com.yunke.lib_call.postcall.StepStatus v12_0 = this.a;
                            String v14_0 = v9_10.getTipSuperNameOne();
                            String v15 = "";
                            if (v14_0 == null) {
                                v14_0 = "";
                            }
                            String v16 = v9_10.getSummary();
                            if (v16 != null) {
                                v15 = v16;
                            }
                            com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.updateIntention(v12_0, v14_0, v15);
                        }
                        this.c();
                        this.q.postValue(v9_10);
                        v8_0.d(this.p, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
                        v2_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v4_1);
                        v2_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v8_0);
                        v2_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v10);
                        v2_1.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v1_6);
                        v2_1.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v9_10);
                        v2_1.label = 2;
                        if (this.d(v4_1, v2_1) == v3_1) {
                            return v3_1;
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                android.content.Context v4_3 = ((String) v2_1.L$2);
                v8_0 = ((jv3) v2_1.L$1);
                int v9_4 = ((android.content.Context) v2_1.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v10 = v4_3;
                v4_1 = v9_4;
            } else {
                if (v4_0 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    Object v0 = ((com.yunke.lib_http.bean.ResultBean) v2_1.L$3);
                    v0 = ((jv3) v2_1.L$1);
                    kotlin.ResultKt.throwOnFailure(v1_3);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final void b(String p7)
    {
        kotlinx.coroutines.CoroutineScope v0_0 = this.a;
        String v6_1 = new StringBuilder;
        v6_1();
        v6_1.append(p7);
        v6_1.append(" dbId=");
        v6_1.append(v0_0);
        String v6_2 = v6_1.toString();
        int v7_1 = g2.w;
        if ((v7_1 != 0) && (v7_1.isActive() == 1)) {
            g2.n("分析失败 ".concat(v6_2));
            kotlinx.coroutines.BuildersKt.launch$default(g2.U, kotlinx.coroutines.Dispatchers.getMain(), 0, new o1(v6_2, 0), 2, 0);
        }
        return;
    }

    public final void c()
    {
        if (!this.u) {
            this.u = 1;
            this.t.complete(kotlin.Unit.INSTANCE);
            com.yunke.lib_common.util.LogUtil.w(this.o, ax3.m(this.a, "分析流程完成 dbId=", " phone=", this.b));
        }
        return;
    }

    public final Object d(android.content.Context p7, kotlin.coroutines.jvm.internal.ContinuationImpl p8)
    {
        long v0_3;
        if (!(p8 instanceof com.yunke.lib_call.postcall.reports.b)) {
            v0_3 = new com.yunke.lib_call.postcall.reports.b(this, p8);
        } else {
            v0_3 = ((com.yunke.lib_call.postcall.reports.b) p8);
            com.yunke.module_api.bean.AnalyzeBean v1_2 = ((com.yunke.lib_call.postcall.reports.b) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.b) p8).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v6_2;
        com.yunke.lib_call.postcall.DefaultDataReportService v7_2;
        Object v8_1 = v0_3.result;
        com.yunke.module_api.bean.AnalyzeBean v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.lib_call.postcall.DefaultDataReportService v2_0 = v0_3.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            Object v8_2 = this.s;
            if (v8_2 != null) {
                if (this.k.length() <= 0) {
                    ec4.k(this.a, "onAnalyzeFinished reportId 为空，跳过 DataReportService 回传 dbId=", this.o);
                } else {
                    com.yunke.lib_call.postcall.DefaultDataReportService v2_3 = com.yunke.lib_call.postcall.DefaultDataReportService.a;
                    v6_2 = this.k;
                    v0_3.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p7);
                    v0_3.L$1 = v8_2;
                    v0_3.L$2 = v2_3;
                    v0_3.L$3 = v6_2;
                    v0_3.label = 1;
                    v8_1 = com.yunke.lib_call.postcall.reports.AnalyzeReporter.x.a(p7, v8_2, v0_3);
                    if (v8_1 != v1_1) {
                        v7_2 = v2_3;
                        Object v8_3 = ((com.yunke.lib_call.postcall.AnalyzeResultAttach) v8_1);
                        v7_2.getClass();
                        com.yunke.lib_call.postcall.DefaultDataReportService.g(v6_2, v8_3);
                    } else {
                        return v1_1;
                    }
                }
            } else {
                ec4.k(this.a, "onAnalyzeFinished bean=null（分析失败/超时/取消），无法 attach dbId=", this.o);
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v6_2 = ((String) v0_3.L$3);
                v7_2 = ((com.yunke.lib_call.postcall.DefaultDataReportService) v0_3.L$2);
                long v0 = ((android.content.Context) v0_3.L$0);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object e(android.content.Context p12, jv3 p13, kotlin.coroutines.jvm.internal.ContinuationImpl p14)
    {
        Object v0_3;
        if (!(p14 instanceof com.yunke.lib_call.postcall.reports.c)) {
            v0_3 = new com.yunke.lib_call.postcall.reports.c(this, p14);
        } else {
            v0_3 = ((com.yunke.lib_call.postcall.reports.c) p14);
            Object v1_2 = ((com.yunke.lib_call.postcall.reports.c) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.c) p14).label = (v1_2 - -2147483648);
            }
        }
        boolean v14_2;
        boolean v13_1;
        int v12_1;
        Object v0_1;
        boolean v13_3;
        android.content.Context v2_3;
        jv3 v10;
        boolean v14_1 = v0_3.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        android.content.Context v2_1 = v0_3.label;
        if (v2_1 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            v14_2 = p13;
            v13_1 = p12;
            v12_1 = 0;
            if ((!kotlinx.coroutines.JobKt.isActive(v0_3.getContext())) || (v12_1 > 3)) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                if (v12_1 <= 0) {
                    v0_3.L$0 = v13_1;
                    v0_3.L$1 = v14_2;
                    v0_3.I$0 = v12_1;
                    v0_3.label = 2;
                    android.content.Context v2_0 = this.i(v13_1, v14_2, v0_3);
                    if (v2_0 != v1_1) {
                        v10 = v0_3;
                        v0_1 = v14_2;
                        v14_1 = v2_0;
                        if (!((Boolean) v14_1).booleanValue()) {
                            v12_1++;
                            v14_2 = v0_1;
                            v0_3 = v10;
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    }
                } else {
                    long v6_2 = kotlin.ranges.RangesKt.coerceAtMost((((long) (1 << (v12_1 - 1))) * 2000), 30000);
                    android.content.Context v2_14 = new StringBuilder("analyze2 第 ");
                    v2_14.append(v12_1);
                    v2_14.append("/3 次重试，延迟 ");
                    v2_14.append(v6_2);
                    v2_14.append("ms dbId=");
                    v2_14.append(this.a);
                    com.yunke.lib_common.util.LogUtil.w(this.o, v2_14.toString());
                    v0_3.L$0 = v13_1;
                    v0_3.L$1 = v14_2;
                    v0_3.I$0 = v12_1;
                    v0_3.J$0 = v6_2;
                    v0_3.label = 1;
                    if (kotlinx.coroutines.DelayKt.delay(v6_2, v0_3) != v1_1) {
                        v2_3 = v13_1;
                        v13_3 = v14_2;
                        v14_2 = v13_3;
                        v13_1 = v2_3;
                    }
                }
            }
        } else {
            if (v2_1 == 1) {
                v12_1 = v0_3.I$0;
                v13_3 = ((jv3) v0_3.L$1);
                v2_3 = ((android.content.Context) v0_3.L$0);
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v2_1 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v12_1 = v0_3.I$0;
                    boolean v13_5 = ((jv3) v0_3.L$1);
                    android.content.Context v2_5 = ((android.content.Context) v0_3.L$0);
                    kotlin.ResultKt.throwOnFailure(v14_1);
                    v10 = v0_3;
                    v0_1 = v13_5;
                    v13_1 = v2_5;
                }
            }
        }
        return v1_1;
    }

    public final Object f(android.content.Context p19, jv3 p20, kotlin.coroutines.jvm.internal.ContinuationImpl p21)
    {
        long v2_1;
        if (!(p21 instanceof com.yunke.lib_call.postcall.reports.d)) {
            v2_1 = new com.yunke.lib_call.postcall.reports.d(this, p21);
        } else {
            v2_1 = ((com.yunke.lib_call.postcall.reports.d) p21);
            Object v3_2 = ((com.yunke.lib_call.postcall.reports.d) p21).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.d) p21).label = (v3_2 - -2147483648);
            }
        }
        String v12_0;
        String v4_1;
        String v11;
        String v12_2;
        jv3 v10_2;
        jv3 v10_1;
        String v4_3;
        long v2_3;
        Boolean v13_1;
        Exception v0_7 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v2_1.label;
        try {
            if (v4_0 == null) {
                kotlin.ResultKt.throwOnFailure(v0_7);
                Exception v0_8 = this.g;
                if (v0_8 != null) {
                    v4_1 = p20;
                    v12_0 = 60000;
                    v11 = v0_8;
                    v10_1 = v2_1;
                    v2_3 = p19;
                    if ((!kotlinx.coroutines.JobKt.isActive(v10_1.getContext())) || (v12_0 <= 0)) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        try {
                            v10_1.L$0 = v2_3;
                            v10_1.L$1 = v4_1;
                            v10_1.L$2 = v11;
                            v10_1.J$0 = v12_0;
                            v10_1.label = 1;
                            v0_7 = this.a(v2_3, v4_1, v11, v10_1);
                        } catch (Exception v0_2) {
                            v13_1 = v2_3;
                            v12_2 = v4_1;
                            v2_1 = v10_1;
                            v4_3 = v11;
                            v10_2 = v12_0;
                            ec4.w("百融重试异常: ", v0_2.getMessage(), this.o);
                            v2_1.L$0 = v13_1;
                            v2_1.L$1 = v12_2;
                            v2_1.L$2 = v4_3;
                            v2_1.J$0 = v10_2;
                            v2_1.label = 2;
                            if (kotlinx.coroutines.DelayKt.delay(10000, v2_1) == v3_1) {
                            }
                        }
                        if (v0_7 != v3_1) {
                            v13_1 = v2_3;
                            v12_2 = v4_1;
                            v2_1 = v10_1;
                            v4_3 = v11;
                            v10_2 = v12_0;
                            if (!((Boolean) v0_7).booleanValue()) {
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                if (v4_0 == 1) {
                    v10_2 = v2_1.J$0;
                    v4_3 = ((String) v2_1.L$2);
                    v12_2 = ((jv3) v2_1.L$1);
                    v13_1 = ((android.content.Context) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_7);
                } else {
                    if (v4_0 != 2) {
                        br2.j("call to \'resume\' before \'invoke\' with coroutine");
                        return 0;
                    } else {
                        v10_2 = v2_1.J$0;
                        v4_3 = ((String) v2_1.L$2);
                        v12_2 = ((jv3) v2_1.L$1);
                        v13_1 = ((android.content.Context) v2_1.L$0);
                        kotlin.ResultKt.throwOnFailure(v0_7);
                        v4_1 = v12_2;
                        v2_3 = v13_1;
                        v11 = v4_3;
                        v12_0 = (v10_2 - 10000);
                        v10_1 = v2_1;
                    }
                }
            }
        } catch (Exception v0_4) {
            throw v0_4;
        } catch (Exception v0_2) {
        }
        return v3_1;
    }

    public final Object g(jv3 p33, kotlin.coroutines.jvm.internal.ContinuationImpl p34)
    {
        String v6_1;
        Object v2_0 = p33;
        if (!(p34 instanceof com.yunke.lib_call.postcall.reports.e)) {
            v6_1 = new com.yunke.lib_call.postcall.reports.e(this, p34);
        } else {
            v6_1 = ((com.yunke.lib_call.postcall.reports.e) p34);
            StringBuilder v7_0 = ((com.yunke.lib_call.postcall.reports.e) p34).label;
            if ((v7_0 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.e) p34).label = (v7_0 - -2147483648);
            }
        }
        com.yunke.module_api.bean.AnalyzeBean v19_2;
        Object v0_13;
        String v16;
        String v8_1;
        Object v0_10 = v6_1.result;
        StringBuilder v7_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v8_2 = v6_1.label;
        if (v8_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_10);
            v8_1 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
            if (v8_1 != null) {
                if (this.k.length() != 0) {
                    int v12_3;
                    p33.d(this.p, com.yunke.lib_call.postcall.StepStatus.RUNNING, 0);
                    Object v0_37 = this.o;
                    v16 = " msg=";
                    String v15_1 = this.k;
                    int v12_1 = this.g;
                    if ((v12_1 != 0) && (!kotlin.text.StringsKt.isBlank(v12_1))) {
                        v12_3 = 0;
                    } else {
                        v12_3 = 1;
                    }
                    int v12_4 = (v12_3 ^ 1);
                    v19_2 = "分析失败（已重试耗尽） dbId=";
                    com.yunke.lib_call.postcall.ReportStep v3_25 = s12.n(this.a, "分析启动 dbId=", " phone=", this.b);
                    v3_25.append(" reportId=");
                    v3_25.append(v15_1);
                    v3_25.append(" baiRong=");
                    v3_25.append(v12_4);
                    com.yunke.lib_common.util.LogUtil.w(v0_37, v3_25.toString());
                    if (!this.n) {
                        int v12_5;
                        com.yunke.lib_call.postcall.ReportStep v3_27 = this.g;
                        if (v3_27 == null) {
                            v12_5 = 1;
                        } else {
                            if (!kotlin.text.StringsKt.isBlank(v3_27)) {
                                v12_5 = 0;
                            } else {
                            }
                        }
                        if (v12_5 != 0) {
                            v6_1.L$0 = p33;
                            v6_1.L$1 = v8_1;
                            v6_1.label = 3;
                            v0_10 = this.e(v8_1, p33, v6_1);
                            if (v0_10 != v7_2) {
                                v0_13 = ((Boolean) v0_10).booleanValue();
                                if (v0_13 == null) {
                                    Object v0_19 = this.w;
                                    if (v0_19 == null) {
                                        v0_19 = v8_1.getString(com.yunke.lib_common.R$string.ai_analyze_data_error_manual_submit);
                                        v0_19.getClass();
                                    }
                                    v2_0.d(this.p, com.yunke.lib_call.postcall.StepStatus.FAILED, v0_19);
                                    this.h(v0_19);
                                    this.c();
                                    this.r.postValue(v0_19);
                                    long v5_3 = this.a;
                                    com.yunke.lib_call.postcall.ReportStep v3_11 = new StringBuilder("AnalyzeReporter 分析失败 dbId=");
                                    v3_11.append(v5_3);
                                    af2.f0(v3_11.toString(), 0);
                                    this.b("分析失败");
                                    com.yunke.lib_call.postcall.ReportStep v3_14 = this.o;
                                    com.yunke.lib_call.postcall.StepStatus v4_3 = this.a;
                                    String v6_5 = this.b;
                                    StringBuilder v7_4 = new StringBuilder(v19_2);
                                    v7_4.append(v4_3);
                                    v7_4.append(" phone=");
                                    v7_4.append(v6_5);
                                    v7_4.append(" error=");
                                    v7_4.append(v0_19);
                                    com.yunke.lib_common.util.LogUtil.w(v3_14, v7_4.toString());
                                } else {
                                    Object v0_22 = this.o;
                                    com.yunke.lib_call.postcall.ReportStep v3_15 = this.a;
                                    String v6_6 = this.b;
                                    StringBuilder v7_5 = this.k;
                                    com.yunke.module_api.bean.AnalyzeBean v9_5 = new StringBuilder("分析成功 dbId=");
                                    v9_5.append(v3_15);
                                    v9_5.append(" phone=");
                                    v9_5.append(v6_6);
                                    v9_5.append(" reportId=");
                                    v9_5.append(v7_5);
                                    com.yunke.lib_common.util.LogUtil.w(v0_22, v9_5.toString());
                                }
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            v6_1.L$0 = p33;
                            v6_1.L$1 = v8_1;
                            v6_1.label = 2;
                            v0_10 = this.f(v8_1, p33, v6_1);
                            if (v0_10 != v7_2) {
                                v0_13 = ((Boolean) v0_10).booleanValue();
                            } else {
                            }
                        }
                    } else {
                        Object v0_42 = this.o;
                        com.yunke.module_api.bean.AnalyzeBean v9_10 = this.k;
                        com.yunke.lib_call.postcall.ReportStep v3_0 = s12.n(this.a, "关键字挂断，跳过分析 API 直接判无意向 dbId=", " phone=", this.b);
                        v3_0.append(" reportId=");
                        v3_0.append(v9_10);
                        com.yunke.lib_common.util.LogUtil.w(v0_42, v3_0.toString());
                        Object v0_1 = new com.yunke.module_api.bean.AnalyzeBean("无意向", 0, "", 0, 0, "该通话为语音助手代接", this.c, kotlin.coroutines.jvm.internal.Boxing.boxInt(2), 0, 0, 512, 0);
                        this.s = v0_1;
                        com.yunke.lib_call.postcall.StepStatus v4_0 = this.a;
                        com.yunke.module_api.bean.AnalyzeBean v9_1 = v0_1.getTipSuperNameOne();
                        String v10_0 = "";
                        if (v9_1 == null) {
                            v9_1 = "";
                        }
                        int v11_0 = v0_1.getSummary();
                        if (v11_0 != 0) {
                            v10_0 = v11_0;
                        }
                        com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.updateIntention(v4_0, v9_1, v10_0);
                        this.c();
                        this.q.postValue(v0_1);
                        p33.d(this.p, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
                        v6_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p33);
                        v2_0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v8_1);
                        v6_1.L$1 = v2_0;
                        v6_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_1);
                        v6_1.label = 1;
                        if (this.d(v8_1, v6_1) != v7_2) {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                    return v7_2;
                } else {
                    ec4.k(this.a, "分析启动失败：reportId 为空，无法加入 DataReportService 模块 dbId=", this.o);
                    p33.d(this.p, com.yunke.lib_call.postcall.StepStatus.FAILED, "reportId empty");
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                ec4.k(this.a, "分析启动失败：应用上下文为空 dbId=", this.o);
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v8_2 == 1) {
                com.yunke.lib_call.postcall.StepStatus v1 = ((android.content.Context) v6_1.L$1);
                kotlin.ResultKt.throwOnFailure(v0_10);
                return kotlin.Unit.INSTANCE;
            } else {
                try {
                    String v6_3;
                    if (v8_2 == 2) {
                        Object v2_3 = ((android.content.Context) v6_1.L$1);
                        v6_3 = ((jv3) v6_1.L$0);
                        kotlin.ResultKt.throwOnFailure(v0_10);
                        v8_1 = v2_3;
                        v19_2 = "分析失败（已重试耗尽） dbId=";
                        v2_0 = v6_3;
                        v16 = " msg=";
                    } else {
                        if (v8_2 != 3) {
                            br2.j("call to \'resume\' before \'invoke\' with coroutine");
                            return 0;
                        } else {
                            Object v2_5 = ((android.content.Context) v6_1.L$1);
                            v6_3 = ((jv3) v6_1.L$0);
                            kotlin.ResultKt.throwOnFailure(v0_10);
                            v8_1 = v2_5;
                            v19_2 = "分析失败（已重试耗尽） dbId=";
                            v2_0 = v6_3;
                            v16 = " msg=";
                        }
                    }
                } catch (Object v0_17) {
                    v2_0 = v6_3;
                    long v5_1 = " msg=";
                    com.yunke.lib_call.postcall.ReportStep v3_21 = this.o;
                    String v6_8 = this.a;
                    com.yunke.lib_call.postcall.StepStatus v4_13 = this.b;
                    String v8_3 = v0_17.getMessage();
                    com.yunke.lib_call.postcall.StepStatus v4_14 = s12.n(v6_8, "分析协程取消 dbId=", " phone=", v4_13);
                    v4_14.append(v5_1);
                    v4_14.append(v8_3);
                    com.yunke.lib_common.util.LogUtil.w(v3_21, v4_14.toString());
                    this.c();
                    this.r.postValue("分析协程取消");
                    v2_0.d(this.p, com.yunke.lib_call.postcall.StepStatus.FAILED, v0_17.getMessage());
                    Object v2_7 = this.a;
                    Object v0_31 = new StringBuilder("AnalyzeReporter 协程取消 dbId=");
                    v0_31.append(v2_7);
                    af2.f0(v0_31.toString(), 0);
                    this.b("分析协程取消");
                } catch (Object v0_16) {
                    v8_1 = v2_0;
                    v2_0 = v6_3;
                    v16 = " msg=";
                    com.yunke.lib_call.postcall.ReportStep v3_17 = this.o;
                    com.yunke.lib_call.postcall.StepStatus v4_5 = this.a;
                    String v6_7 = this.b;
                    StringBuilder v7_6 = v0_16.getMessage();
                    com.yunke.lib_call.postcall.StepStatus v4_6 = s12.n(v4_5, "分析协程异常 dbId=", " phone=", v6_7);
                    v4_6.append(v16);
                    v4_6.append(v7_6);
                    com.yunke.lib_common.util.LogUtil.w(v3_17, v4_6.toString());
                    this.c();
                    this.r.postValue(v8_1.getString(com.yunke.lib_common.R$string.ai_analyze_data_error_manual_submit));
                    v2_0.d(this.p, com.yunke.lib_call.postcall.StepStatus.FAILED, v0_16.getMessage());
                    Object v2_6 = this.a;
                    Object v0_25 = new StringBuilder("AnalyzeReporter 协程异常 dbId=");
                    v0_25.append(v2_6);
                    af2.f0(v0_25.toString(), 0);
                    this.b("分析协程异常");
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void h(String p22)
    {
        String v11_1;
        String v3_4 = this.f;
        if (v3_4 != null) {
            v11_1 = v3_4;
        } else {
            v11_1 = "";
        }
        String v11_0;
        StringBuilder v2_1 = new com.yunke.lib_call.postcall.retry.AnalyzeRetryPayload(0, this.k, this.a, this.b, this.c, this.d, this.e, v11_1, this.g, this.h, new java.util.ArrayList(this.i), this.j, this.l.getType(), this.m, 1, 0);
        String v8_1 = this.p.name();
        StringBuilder v2_2 = com.yunke.lib_common.util.GSonUtil.toJson(v2_1);
        if (v2_2 != null) {
            v11_0 = v2_2;
        } else {
            v11_0 = "";
        }
        String v12_1;
        if (p22 != null) {
            v12_1 = p22;
        } else {
            v12_1 = "";
        }
        StringBuilder v2_5 = s12.n(com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE.insert(new com.yunke.module_db.bean.ReportStepRetryRecord(0, this.k, this.c, v8_1, 0, 0, v11_0, v12_1, System.currentTimeMillis(), System.currentTimeMillis(), 1, 0)), "saveRetryRecord id=", " reportId=", this.k);
        ec4.s(v2_5, " dbId=", this.a, " error=");
        ec4.t(v2_5, p22, this.o);
        return;
    }

    public final Object i(android.content.Context p20, jv3 p21, kotlin.coroutines.jvm.internal.ContinuationImpl p22)
    {
        Object v5_1;
        Boolean v0_0 = p20;
        if (!(p22 instanceof com.yunke.lib_call.postcall.reports.f)) {
            v5_1 = new com.yunke.lib_call.postcall.reports.f(this, p22);
        } else {
            v5_1 = ((com.yunke.lib_call.postcall.reports.f) p22);
            Object v6_7 = ((com.yunke.lib_call.postcall.reports.f) p22).label;
            if ((v6_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.reports.f) p22).label = (v6_7 - -2147483648);
            }
        }
        String v2_9;
        Object v6_3;
        jv3 v15;
        int v17;
        int v18;
        com.yunke.lib_call.postcall.reports.f v14 = v5_1;
        String v2_5 = v14.result;
        Object v5_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v6_1 = v14.label;
        try {
            if (v6_1 == null) {
                kotlin.ResultKt.throwOnFailure(v2_5);
                String v2_8 = this.f;
                if (v2_8 == null) {
                    v2_8 = "";
                }
                String v10_0 = this.m;
                if (v10_0.length() == 0) {
                    v10_0 = q40.D(p20, 0);
                }
                StringBuilder v8_4 = v10_0;
                String v10_1 = this.c;
                Object v13_0 = this.b;
                String v11_2 = this.d;
                int v12_2 = this.h;
                com.yunke.lib_call.postcall.StepStatus v7_5 = this.l.getType();
                v14.L$0 = p20;
                v15 = p21;
                v18 = 0;
                v14.L$1 = p21;
                v14.label = 1;
                v17 = 1;
                v2_9 = 0;
                v6_3 = qe.a.e(v2_8, v8_4, v13_0, v10_1, v11_2, v12_2, v7_5, v14);
                if (v6_3 != v5_2) {
                    Object v6_6 = ((com.yunke.lib_http.bean.ResultBean) v6_3);
                    if (!v6_6.getSuccess()) {
                        com.yunke.lib_call.postcall.StepStatus v7_8;
                        com.yunke.lib_call.postcall.StepStatus v4_5 = v6_6.getMessage();
                        if (v4_5 == null) {
                            v7_8 = v2_9;
                        } else {
                            if (v4_5.length() != 0) {
                                v7_8 = v4_5;
                            } else {
                                Boolean v0_15 = v0_0.getString(com.yunke.lib_common.R$string.ai_analyze_data_error_manual_submit);
                                v0_15.getClass();
                                v7_8 = v0_15;
                            }
                        }
                        this.w = v7_8;
                        Boolean v0_16 = this.o;
                        String v2_13 = new StringBuilder("analyze2 失败：result=");
                        v2_13.append(v6_6);
                        com.yunke.lib_common.util.LogUtil.w(v0_16, v2_13.toString());
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18);
                    } else {
                        String v3_0 = this.o;
                        com.yunke.lib_call.postcall.StepStatus v7_1 = v6_6.getData();
                        StringBuilder v8_1 = new StringBuilder("analyze2 成功：");
                        v8_1.append(v7_1);
                        com.yunke.lib_common.util.LogUtil.w(v3_0, v8_1.toString());
                        this.s = ((com.yunke.module_api.bean.AnalyzeBean) v6_6.getData());
                        String v3_4 = ((com.yunke.module_api.bean.AnalyzeBean) v6_6.getData());
                        if (v3_4 != null) {
                            com.yunke.lib_call.postcall.StepStatus v7_2 = this.a;
                            String v9_0 = v3_4.getTipSuperNameOne();
                            if (v9_0 == null) {
                                v9_0 = "";
                            }
                            String v3_5 = v3_4.getSummary();
                            if (v3_5 == null) {
                                v3_5 = "";
                            }
                            com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.updateIntention(v7_2, v9_0, v3_5);
                        }
                        this.c();
                        this.q.postValue(v6_6.getData());
                        v15.d(this.p, com.yunke.lib_call.postcall.StepStatus.SUCCESS, v2_9);
                        v14.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_0);
                        v14.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v15);
                        v14.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v6_6);
                        v14.label = 2;
                        if (this.d(v0_0, v14) != v5_2) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17);
                        } else {
                            return v5_2;
                        }
                    }
                } else {
                    return v5_2;
                }
            } else {
                if (v6_1 == 1) {
                    Boolean v0_14 = ((jv3) v14.L$1);
                    Object v6_5 = ((android.content.Context) v14.L$0);
                    kotlin.ResultKt.throwOnFailure(v2_5);
                    v15 = v0_14;
                    v0_0 = v6_5;
                    v17 = 1;
                    v18 = 0;
                    v6_3 = v2_5;
                    v2_9 = 0;
                } else {
                    if (v6_1 != 2) {
                        br2.j("call to \'resume\' before \'invoke\' with coroutine");
                        return 0;
                    } else {
                        Boolean v0 = ((jv3) v14.L$1);
                        kotlin.ResultKt.throwOnFailure(v2_5);
                        v17 = 1;
                        v18 = 0;
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17);
                    }
                }
            }
        } catch (Boolean v0_12) {
            throw v0_12;
        } catch (Boolean v0_7) {
            v18 = 0;
        }
        this.w = v0_7.getMessage();
        String v1_1 = this.o;
        Boolean v0_9 = v0_7.getMessage();
        String v2_6 = new StringBuilder("analyze2 异常：");
        v2_6.append(v0_9);
        com.yunke.lib_common.util.LogUtil.w(v1_1, v2_6.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18);
    }
}
