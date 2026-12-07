package com.yunke.lib_call.postcall;
public final class DefaultDataReportService {
    public static final com.yunke.lib_call.postcall.DefaultDataReportService a;
    public static final kotlinx.coroutines.CoroutineScope b;
    public static final java.util.concurrent.ConcurrentHashMap c;
    public static final gv3 d;
    public static final m60 e;
    public static final yg f;
    public static final java.util.concurrent.ConcurrentHashMap g;
    public static volatile com.yunke.lib_call.postcall.reports.AnalyzeReporter h;
    public static final java.util.concurrent.atomic.AtomicReference i;
    public static final kotlinx.coroutines.sync.Mutex j;
    public static final java.util.concurrent.atomic.AtomicInteger k;

    static DefaultDataReportService()
    {
        com.yunke.lib_call.postcall.DefaultDataReportService.a = new com.yunke.lib_call.postcall.DefaultDataReportService();
        int v2_12 = ax3.y(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0));
        com.yunke.lib_call.postcall.DefaultDataReportService.b = v2_12;
        com.yunke.lib_call.postcall.DefaultDataReportService.c = new java.util.concurrent.ConcurrentHashMap();
        t70 v3_3 = new gv3(v2_12);
        com.yunke.lib_call.postcall.DefaultDataReportService.d = v3_3;
        com.yunke.lib_call.postcall.DefaultDataReportService.e = new m60(v3_3);
        com.yunke.lib_call.postcall.DefaultDataReportService.f = new yg(v3_3);
        com.yunke.lib_call.postcall.DefaultDataReportService.g = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_logout").observeForever(new e50(8, new t70(18)));
        com.yunke.lib_call.postcall.DefaultDataReportService.i = new java.util.concurrent.atomic.AtomicReference(0);
        com.yunke.lib_call.postcall.DefaultDataReportService.j = kotlinx.coroutines.sync.MutexKt.Mutex$default(0, 1, 0);
        com.yunke.lib_call.postcall.DefaultDataReportService.k = new java.util.concurrent.atomic.AtomicInteger(0);
        return;
    }

    private DefaultDataReportService()
    {
        return;
    }

    public static final Object a(com.yunke.lib_call.postcall.DefaultDataReportService p21, android.content.Context p22, long p23, kotlin.coroutines.jvm.internal.ContinuationImpl p25)
    {
        com.yunke.lib_call.postcall.a v1_1;
        p21.getClass();
        if (!(p25 instanceof com.yunke.lib_call.postcall.a)) {
            v1_1 = new com.yunke.lib_call.postcall.a(p21, p25);
        } else {
            v1_1 = ((com.yunke.lib_call.postcall.a) p25);
            Object v2_3 = ((com.yunke.lib_call.postcall.a) p25).label;
            if ((v2_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.a) p25).label = (v2_3 - -2147483648);
            }
        }
        long v7_1;
        Boolean v0_4;
        int v3_1;
        long v11_0;
        long v9_0;
        Boolean v0_3 = v1_1.result;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_0 = v1_1.label;
        if (v3_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_3);
            v0_4 = p22;
            v3_1 = 0;
            v9_0 = android.os.SystemClock.elapsedRealtime();
            v11_0 = v9_0;
            v7_1 = p23;
        } else {
            if (v3_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v3_1 = v1_1.I$0;
                long v7_2 = v1_1.J$2;
                long v9_1 = v1_1.J$1;
                long v11_1 = v1_1.J$0;
                long v13_1 = ((android.content.Context) v1_1.L$0);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v9_0 = v7_2;
                v7_1 = v11_1;
                v11_0 = v9_1;
                v0_4 = v13_1;
            }
        }
        while ((com.yunke.lib_call.activity.IdleActivity.E == null) || (com.yunke.lib_call.activity.IdleActivity.F != v7_1)) {
            long v15_2;
            long v13_5 = android.os.SystemClock.elapsedRealtime();
            long v15_1 = v0_4.getSystemService("power");
            if (!(v15_1 instanceof android.os.PowerManager)) {
                v15_2 = 0;
            } else {
                v15_2 = ((android.os.PowerManager) v15_1);
            }
            if ((v15_2 == 0) || (v15_2.isInteractive())) {
                Object v4_6;
                Object v4_5 = v0_4.getSystemService("keyguard");
                if (!(v4_5 instanceof android.app.KeyguardManager)) {
                    v4_6 = 0;
                } else {
                    v4_6 = ((android.app.KeyguardManager) v4_5);
                }
                if ((v4_6 != null) && (v4_6.isKeyguardLocked() == 1)) {
                    if (v3_1 == 0) {
                        ec4.k(v7_1, "息屏/锁屏，继续等挂机弹屏起来 dbId=", "DataReportService");
                        v3_1 = 1;
                    }
                    v9_0 = v13_5;
                }
            }
            if (((v13_5 - v9_0) < 3000) && ((v13_5 - v11_0) < 30000)) {
                v1_1.L$0 = v0_4;
                v1_1.J$0 = v7_1;
                v1_1.J$1 = v11_0;
                v1_1.J$2 = v9_0;
                v1_1.I$0 = v3_1;
                v1_1.J$3 = v13_5;
                v1_1.label = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, v1_1) == v2_2) {
                    return v2_2;
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final Object b(com.yunke.lib_call.postcall.DefaultDataReportService p9, String p10, kotlin.coroutines.jvm.internal.ContinuationImpl p11)
    {
        com.yunke.lib_call.postcall.b v0_1;
        p9.getClass();
        if (!(p11 instanceof com.yunke.lib_call.postcall.b)) {
            v0_1 = new com.yunke.lib_call.postcall.b(p9, p11);
        } else {
            v0_1 = ((com.yunke.lib_call.postcall.b) p11);
            String v1_4 = ((com.yunke.lib_call.postcall.b) p11).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.b) p11).label = (v1_4 - -2147483648);
            }
        }
        long v3_0;
        Object v9_1 = v0_1.result;
        Object v11_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v0_1.label;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            if (g2.L(p10)) {
                Object v9_4 = new StringBuilder("分析已回传，等挂机弹屏结论后再判断加微/续拨 reportId=");
                v9_4.append(p10);
                com.yunke.lib_common.util.LogUtil.w("DataReportService", v9_4.toString());
                v3_0 = android.os.SystemClock.elapsedRealtime();
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v1_1 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v3_0 = v0_1.J$0;
                p10 = ((String) v0_1.L$0);
                kotlin.ResultKt.throwOnFailure(v9_1);
            }
        }
        while ((g2.L(p10)) && ((android.os.SystemClock.elapsedRealtime() - v3_0) < 35000)) {
            v0_1.L$0 = p10;
            v0_1.J$0 = v3_0;
            v0_1.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(300, v0_1) == v11_1) {
                return v11_1;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final Object c(com.yunke.lib_call.postcall.DefaultDataReportService p14, jv3 p15, String p16, kotlin.coroutines.jvm.internal.ContinuationImpl p17)
    {
        String v1_1;
        p14.getClass();
        if (!(p17 instanceof com.yunke.lib_call.postcall.c)) {
            v1_1 = new com.yunke.lib_call.postcall.c(p14, p17);
        } else {
            v1_1 = ((com.yunke.lib_call.postcall.c) p17);
            int v2_9 = ((com.yunke.lib_call.postcall.c) p17).label;
            if ((v2_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.c) p17).label = (v2_9 - -2147483648);
            }
        }
        String v1_6;
        kotlin.Unit v14_8;
        int v2_5;
        long v5_3;
        kotlin.Unit v14_6 = v1_1.result;
        StringBuilder v0_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_1 = v1_1.label;
        if (v2_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v14_6);
            int v2_2 = p15.a;
            v2_2.getClass();
            long v5_0 = v2_2.getTaskSubId();
            boolean v6 = v2_2.isBaiRongSingle();
            int v2_3 = v2_2.getBaiRongRequestId();
            v5_0.getClass();
            if ((!kotlin.text.StringsKt.isBlank(v5_0)) || ((v6) && ((v2_3 != 0) && (v2_3.length() != 0)))) {
                return kotlin.Unit.INSTANCE;
            } else {
                v5_3 = (System.currentTimeMillis() + 20000);
                v14_8 = p15;
                v2_5 = v1_1;
                v1_6 = p16;
            }
        } else {
            if (v2_1 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v5_3 = v1_1.J$0;
                int v2_8 = ((String) v1_1.L$1);
                Object v7_5 = ((jv3) v1_1.L$0);
                kotlin.ResultKt.throwOnFailure(v14_6);
                v2_5 = v1_1;
                v1_6 = v2_8;
                v14_8 = v7_5;
            }
        }
        do {
            Object v7_6 = com.yunke.lib_call.postcall.ReportStep.NON_TASK_CALL_REPORT;
            v14_8.getClass();
            v7_6.getClass();
            Object v7_8 = ((com.yunke.lib_call.postcall.StepStatus) v14_8.n.get(v7_6));
            if (v7_8 == null) {
                v7_8 = com.yunke.lib_call.postcall.StepStatus.PENDING;
            }
            long v8_3 = s11.$EnumSwitchMapping$0[v7_8.ordinal()];
            if ((v8_3 == 1) || (v8_3 == 2)) {
                kotlin.Unit v14_12 = v14_8.a.getReportId();
                StringBuilder v0_6 = new StringBuilder("非任务");
                v0_6.append(v1_6);
                v0_6.append(" 等话单就绪 status=");
                v0_6.append(v7_8);
                v0_6.append(" reportId=");
                ec4.t(v0_6, v14_12, "DataReportService");
                return kotlin.Unit.INSTANCE;
            } else {
                if (v8_3 == 3) {
                    qq0.s("非任务", v1_6, " 话单已 FAILED，仍继续上报 reportId=", v14_8.a.getReportId(), "DataReportService");
                    return kotlin.Unit.INSTANCE;
                } else {
                    if ((v8_3 != 4) && (v8_3 != 5)) {
                        wq1.q();
                        return 0;
                    } else {
                        if (System.currentTimeMillis() < v5_3) {
                            v2_5.L$0 = v14_8;
                            v2_5.L$1 = v1_6;
                            v2_5.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v7_8);
                            v2_5.J$0 = v5_3;
                            v2_5.label = 1;
                        } else {
                            kotlin.Unit v14_4 = v14_8.a.getReportId();
                            StringBuilder v0_3 = new StringBuilder("非任务");
                            v0_3.append(v1_6);
                            v0_3.append(" 等话单超时(20000ms) status=");
                            v0_3.append(v7_8);
                            v0_3.append(" reportId=");
                            s12.y(v0_3, v14_4, "，仍继续上报", "DataReportService");
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        } while(kotlinx.coroutines.DelayKt.delay(1000, v2_5) != v0_4);
        return v0_4;
    }

    public static final Object d(com.yunke.lib_call.postcall.DefaultDataReportService p28, jv3 p29, kotlin.coroutines.jvm.internal.ContinuationImpl p30)
    {
        com.yunke.lib_call.postcall.g v2_1;
        kotlin.Unit v0_0 = p29;
        p28.getClass();
        if (!(p30 instanceof com.yunke.lib_call.postcall.g)) {
            v2_1 = new com.yunke.lib_call.postcall.g(p28, p30);
        } else {
            v2_1 = ((com.yunke.lib_call.postcall.g) p30);
            Object v3_3 = ((com.yunke.lib_call.postcall.g) p30).label;
            if ((v3_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.g) p30).label = (v3_3 - -2147483648);
            }
        }
        android.content.Context v1_15 = v2_1.result;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        w11 v4_10 = v2_1.label;
        if (v4_10 == null) {
            kotlin.ResultKt.throwOnFailure(v1_15);
            p29.d(com.yunke.lib_call.postcall.ReportStep.LOCAL_INSERT, com.yunke.lib_call.postcall.StepStatus.RUNNING, 0);
            w11 v4_12 = p29.a;
            v2_1.L$0 = p29;
            v2_1.label = 1;
            v1_15 = k50.a.a(v4_12, v2_1);
            if (v1_15 != v3_2) {
                long v8 = ((Number) v1_15).longValue();
                v0_0.b = v8;
                v0_0.d(com.yunke.lib_call.postcall.ReportStep.LOCAL_INSERT, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
                android.content.Context v1_26 = v0_0.a.getReportId();
                w11 v4_15 = new StringBuilder("startAnalyze reportId=");
                v4_15.append(v1_26);
                af2.f0(v4_15.toString(), 1);
                android.content.Context v1_28 = v0_0.a;
                kotlinx.coroutines.Job[] v12_5 = new com.yunke.lib_call.postcall.reports.AnalyzeReporter(v0_0.b, v1_28.getPhone(), v1_28.getCallActionId(), v1_28.getTaskId(), v1_28.getTaskSubId(), kotlin.text.StringsKt.P(v1_28.getHistoryText(), "&;", "\n"), v1_28.getBaiRongRequestId(), v1_28.getExtractFields(), new java.util.ArrayList(((java.util.Collection) v1_28.getScriptIdList())), v1_28.getExpectPopup(), v1_28.getReportId(), v1_28.getCallType(), v1_28.getSimPhone(), v1_28.getKeywordHangup());
                if ((!v1_28.getExpectPopup()) || (v1_28.getSuppressPopupUi())) {
                    v12_5.v = 0;
                }
                android.content.Context v1_1 = v1_28.getReportId();
                v1_1.getClass();
                com.yunke.lib_call.postcall.DefaultDataReportService.g.put(v1_1, v12_5);
                com.yunke.lib_call.postcall.DefaultDataReportService.h = v12_5;
                kotlinx.coroutines.CoroutineScope v13_0 = com.yunke.lib_call.postcall.DefaultDataReportService.b;
                kotlinx.coroutines.BuildersKt.launch$default(v13_0, kotlinx.coroutines.Dispatchers.getIO(), 0, new f21(v12_5, v0_0, 0), 2, 0);
                if (v0_0.a.getExpectPopup()) {
                    if (!v0_0.a.getSuppressPopupUi()) {
                        android.content.Context v1_9 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                        if (v1_9 != null) {
                            kotlinx.coroutines.BuildersKt.launch$default(v13_0, kotlinx.coroutines.Dispatchers.getMain(), 0, new w11(v1_9, v0_0, 0), 2, 0);
                        }
                    } else {
                        ec4.w("后台运行，跳过挂机弹屏 reportId=", v0_0.a.getReportId(), "DataReportService");
                    }
                }
                android.content.Context v1_14 = kotlinx.coroutines.BuildersKt.launch$default(v13_0, 0, 0, new b21(v0_0, 0), 3, 0);
                w11 v4_7 = kotlinx.coroutines.BuildersKt.launch$default(v13_0, 0, 0, new c21(v0_0, 0), 3, 0);
                String v11_3 = kotlinx.coroutines.BuildersKt.launch$default(v13_0, 0, 0, new d21(v0_0, 0), 3, 0);
                kotlinx.coroutines.Job v7_0 = kotlinx.coroutines.BuildersKt.launch$default(v13_0, 0, 0, new e21(v0_0, 0), 3, 0);
                kotlinx.coroutines.Job[] v12_3 = new kotlinx.coroutines.Job[4];
                v12_3[0] = v1_14;
                v12_3[1] = v4_7;
                v12_3[2] = v11_3;
                v12_3[3] = v7_0;
                android.content.Context v1_17 = kotlin.collections.CollectionsKt.listOf(v12_3);
                w11 v4_9 = ((java.util.Collection) v1_17);
                v2_1.L$0 = v0_0;
                v2_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v1_17);
                v2_1.J$0 = v8;
                v2_1.label = 2;
                if (kotlinx.coroutines.AwaitKt.joinAll(v4_9, v2_1) == v3_2) {
                    return v3_2;
                }
            }
        } else {
            if (v4_10 == 1) {
                v0_0 = ((jv3) v2_1.L$0);
                kotlin.ResultKt.throwOnFailure(v1_15);
            } else {
                if (v4_10 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v0_0 = ((jv3) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_15);
                }
            }
        }
        v0_0.c("pipeline");
        return kotlin.Unit.INSTANCE;
    }

    public static final Object e(com.yunke.lib_call.postcall.DefaultDataReportService p8, jv3 p9, kotlin.coroutines.jvm.internal.ContinuationImpl p10)
    {
        com.yunke.lib_call.postcall.h v0_1;
        p8.getClass();
        if (!(p10 instanceof com.yunke.lib_call.postcall.h)) {
            v0_1 = new com.yunke.lib_call.postcall.h(p8, p10);
        } else {
            v0_1 = ((com.yunke.lib_call.postcall.h) p10);
            kotlin.Unit v1_2 = ((com.yunke.lib_call.postcall.h) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.h) p10).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.lib_call.postcall.StepStatus v8_2;
        com.yunke.lib_call.postcall.ReportStep v2_2;
        com.yunke.lib_call.postcall.StepStatus v9_6;
        String v10_1 = v0_1.result;
        kotlin.Unit v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.lib_call.postcall.ReportStep v2_0 = v0_1.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            com.yunke.lib_call.postcall.ReportStep v2_1 = p9.a;
            v0_1.L$0 = p9;
            v0_1.L$1 = p9;
            v0_1.label = 1;
            v10_1 = k50.a.a(v2_1, v0_1);
            if (v10_1 != v1_1) {
                v2_2 = p9;
                p9.b = ((Number) v10_1).longValue();
                v2_2.d(com.yunke.lib_call.postcall.ReportStep.LOCAL_INSERT, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
                try {
                    com.yunke.lib_call.postcall.StepStatus v9_4 = new com.yunke.lib_call.postcall.reports.CallMediaReporter(com.yunke.lib_call.postcall.DefaultDataReportService.d);
                    v0_1.L$0 = v2_2;
                    v0_1.L$1 = 0;
                    v0_1.label = 2;
                } catch (String v10_6) {
                    v9_6 = v2_2;
                    ec4.w("bare record media failed: ", v10_6.getMessage(), "DataReportService");
                    v9_6.d(com.yunke.lib_call.postcall.ReportStep.MEDIA, com.yunke.lib_call.postcall.StepStatus.FAILED, v10_6.getMessage());
                    com.yunke.lib_call.postcall.ReportStep v2_7 = com.yunke.lib_call.postcall.StepStatus.SKIPPED;
                    v9_6.d(com.yunke.lib_call.postcall.ReportStep.DIALOGUE, v2_7, 0);
                    v9_6.d(com.yunke.lib_call.postcall.ReportStep.ANALYZE_WAIT, v2_7, 0);
                    v9_6.d(com.yunke.lib_call.postcall.ReportStep.RESULT_SUBMIT, v2_7, 0);
                    v0_1.L$0 = v9_6;
                    v0_1.L$1 = 0;
                    v0_1.label = 3;
                    if (p8.r(v9_6, v0_1) != v1_1) {
                        v8_2 = v9_6;
                        v8_2.c("bareRecord");
                        v1_1 = kotlin.Unit.INSTANCE;
                    }
                }
                if (v9_4.a(v2_2, v0_1) != v1_1) {
                    v9_6 = v2_2;
                }
            }
        } else {
            if (v2_0 == 1) {
                p9 = ((jv3) v0_1.L$1);
                v2_2 = ((jv3) v0_1.L$0);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    v9_6 = ((jv3) v0_1.L$0);
                    try {
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    } catch (String v10_6) {
                    }
                } else {
                    if (v2_0 != 3) {
                        br2.j("call to \'resume\' before \'invoke\' with coroutine");
                        return 0;
                    } else {
                        v8_2 = ((jv3) v0_1.L$0);
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    }
                }
            }
        }
        return v1_1;
    }

    public static final Object f(com.yunke.lib_call.postcall.DefaultDataReportService p11, jv3 p12, kotlin.coroutines.jvm.internal.ContinuationImpl p13)
    {
        com.yunke.lib_call.postcall.j v0_1;
        p11.getClass();
        if (!(p13 instanceof com.yunke.lib_call.postcall.j)) {
            v0_1 = new com.yunke.lib_call.postcall.j(p11, p13);
        } else {
            v0_1 = ((com.yunke.lib_call.postcall.j) p13);
            kotlin.Unit v1_2 = ((com.yunke.lib_call.postcall.j) p13).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.j) p13).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.lib_call.postcall.ReportStep v11_2;
        com.yunke.lib_call.postcall.ReportStep v2_6;
        String v13_3 = v0_1.result;
        kotlin.Unit v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.lib_call.postcall.ReportStep v2_2 = v0_1.label;
        try {
            if (v2_2 == null) {
                kotlin.ResultKt.throwOnFailure(v13_3);
                if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isNormalAppMode()) {
                    com.yunke.lib_call.postcall.ReportStep v2_3 = com.yunke.lib_call.postcall.StepStatus.SKIPPED;
                    p12.d(com.yunke.lib_call.postcall.ReportStep.LOCAL_INSERT, v2_3, "unconnected work phone");
                    p12.d(com.yunke.lib_call.postcall.ReportStep.MEDIA, v2_3, "unconnected work phone");
                    v0_1.L$0 = p12;
                    v0_1.L$1 = 0;
                    v0_1.label = 3;
                    if (com.yunke.lib_call.postcall.DefaultDataReportService.e.m(p12, v0_1) != v1_1) {
                        v0_1.L$0 = p12;
                        v0_1.L$1 = 0;
                        v0_1.label = 4;
                        if (p11.r(p12, v0_1) != v1_1) {
                            v11_2 = p12;
                            v11_2.c("unconnected");
                            v1_1 = kotlin.Unit.INSTANCE;
                        }
                    }
                } else {
                    p12.d(com.yunke.lib_call.postcall.ReportStep.LOCAL_INSERT, com.yunke.lib_call.postcall.StepStatus.RUNNING, 0);
                    com.yunke.lib_call.postcall.ReportStep v2_5 = p12.a;
                    v0_1.L$0 = p12;
                    v0_1.L$1 = p12;
                    v0_1.label = 1;
                    v13_3 = k50.a.a(v2_5, v0_1);
                    if (v13_3 != v1_1) {
                        v2_6 = p12;
                        p12.b = ((Number) v13_3).longValue();
                        v2_6.d(com.yunke.lib_call.postcall.ReportStep.LOCAL_INSERT, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
                        v2_6.d(com.yunke.lib_call.postcall.ReportStep.MEDIA, com.yunke.lib_call.postcall.StepStatus.RUNNING, 0);
                        try {
                            String v12_6 = new com.yunke.lib_call.postcall.reports.CallMediaReporter(com.yunke.lib_call.postcall.DefaultDataReportService.d);
                            v0_1.L$0 = v2_6;
                            v0_1.L$1 = 0;
                            v0_1.label = 2;
                        } catch (String v13_14) {
                            p12 = v2_6;
                            ec4.w("unconnected media failed: ", v13_14.getMessage(), "DataReportService");
                            p12.d(com.yunke.lib_call.postcall.ReportStep.MEDIA, com.yunke.lib_call.postcall.StepStatus.FAILED, v13_14.getMessage());
                        }
                        if (v12_6.b(v2_6, v0_1) != v1_1) {
                            p12 = v2_6;
                        }
                    }
                }
            } else {
                if (v2_2 == 1) {
                    p12 = ((jv3) v0_1.L$1);
                    v2_6 = ((jv3) v0_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v13_3);
                } else {
                    if (v2_2 == 2) {
                        p12 = ((jv3) v0_1.L$0);
                        try {
                            kotlin.ResultKt.throwOnFailure(v13_3);
                        } catch (String v13_14) {
                        }
                    } else {
                        if (v2_2 == 3) {
                            p12 = ((jv3) v0_1.L$0);
                            kotlin.ResultKt.throwOnFailure(v13_3);
                        } else {
                            if (v2_2 != 4) {
                                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                                return 0;
                            } else {
                                v11_2 = ((jv3) v0_1.L$0);
                                kotlin.ResultKt.throwOnFailure(v13_3);
                            }
                        }
                    }
                }
            }
        } catch (String v13_1) {
            ec4.w("unconnected result failed: ", v13_1.getMessage(), "DataReportService");
            p12.d(com.yunke.lib_call.postcall.ReportStep.RESULT_SUBMIT, com.yunke.lib_call.postcall.StepStatus.FAILED, v13_1.getMessage());
        }
        return v1_1;
    }

    public static void g(String p10, com.yunke.lib_call.postcall.AnalyzeResultAttach p11)
    {
        p10.getClass();
        p11.getClass();
        jv3 v0_2 = ((jv3) com.yunke.lib_call.postcall.DefaultDataReportService.c.get(p10));
        if (v0_2 != null) {
            v0_2.d = p11;
            v0_2.d(com.yunke.lib_call.postcall.ReportStep.ANALYZE_WAIT, com.yunke.lib_call.postcall.StepStatus.SUCCESS, 0);
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.lib_call.postcall.DefaultDataReportService.b, 0, 0, new t11(v0_2, p10, p11, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public static void i(String p3)
    {
        java.util.concurrent.atomic.AtomicReference v0 = com.yunke.lib_call.postcall.DefaultDataReportService.i;
        com.yunke.lib_call.postcall.CallEndReportSnapshot v1_1 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v0.get());
        if ((v1_1 != null) && ((p3 == null) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getReportId(), p3)))) {
            while (!v0.compareAndSet(v1_1, 0)) {
                if (v0.get() != v1_1) {
                    break;
                }
            }
        }
        return;
    }

    public static com.yunke.lib_call.postcall.reports.AnalyzeReporter l(String p1)
    {
        p1.getClass();
        return ((com.yunke.lib_call.postcall.reports.AnalyzeReporter) com.yunke.lib_call.postcall.DefaultDataReportService.g.get(p1));
    }

    public static jv3 m(String p1)
    {
        p1.getClass();
        return ((jv3) com.yunke.lib_call.postcall.DefaultDataReportService.c.get(p1));
    }

    public static jv3 n(long p5)
    {
        Object v1_0 = 0;
        if (p5 > 0) {
            java.util.Iterator v0_4 = com.yunke.lib_call.postcall.DefaultDataReportService.c.values();
            v0_4.getClass();
            java.util.Iterator v0_2 = ((Iterable) v0_4).iterator();
            while (v0_2.hasNext()) {
                Object v2_1 = v0_2.next();
                if (((jv3) v2_1).b == p5) {
                    v1_0 = v2_1;
                    break;
                }
            }
            return ((jv3) v1_0);
        } else {
            return 0;
        }
    }

    public static void o(String p66, String p67)
    {
        p66.getClass();
        p67.getClass();
        java.util.concurrent.atomic.AtomicReference v1_0 = com.yunke.lib_call.postcall.DefaultDataReportService.i;
        if ((p66.length() == 0) || (p67.length() == 0)) {
            v1_0.get();
            return;
        }
        while(true) {
            java.util.concurrent.atomic.AtomicReference v0_1 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v1_0.get());
            if (v0_1 != null) {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_1.getReportId(), p66)) || (kotlin.jvm.internal.Intrinsics.areEqual(v0_1.getCallActionId(), p67))) {
                    break;
                }
                java.util.concurrent.atomic.AtomicReference v1_1 = v0_1;
                java.util.concurrent.atomic.AtomicReference v0_4 = v1_0;
                com.yunke.lib_call.postcall.CallEndReportSnapshot v2_5 = com.yunke.lib_call.postcall.CallEndReportSnapshot.copy$default(v1_1, 0, 0, p67, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -5, 1048575, 0);
                Object v3_2 = v2_5.getCallingJson();
                if (v3_2 != null) {
                    v3_2.setCallActionId(p67);
                }
                while (!v0_4.compareAndSet(v1_1, v2_5)) {
                    if (v0_4.get() != v1_1) {
                        v1_0 = v0_4;
                    }
                }
            } else {
                return;
            }
        }
        return;
    }

    public static void p(String p6)
    {
        p6.getClass();
        jv3 v6_2 = ((jv3) com.yunke.lib_call.postcall.DefaultDataReportService.c.get(p6));
        if (v6_2 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.lib_call.postcall.DefaultDataReportService.b, 0, 0, new z11(v6_2, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public static String s(com.yunke.lib_call.postcall.CallEndReportSnapshot p15)
    {
        p15.getClass();
        java.util.Iterator v0_0 = com.yunke.lib_call.postcall.DefaultDataReportService.c;
        if (v0_0.size() >= 8) {
            java.util.Iterator v0_18 = v0_0.entrySet();
            v0_18.getClass();
            boolean v1_1 = new java.util.ArrayList();
            java.util.Iterator v0_1 = v0_18.iterator();
            while (v0_1.hasNext()) {
                int v2_0 = v0_1.next();
                String v4_1 = ((java.util.Map$Entry) v2_0);
                v4_1.getClass();
                String v4_2 = v4_1.getValue();
                v4_2.getClass();
                String v4_7 = ((Iterable) ((jv3) v4_2).b().getSteps().values());
                if ((!(v4_7 instanceof java.util.Collection)) || (!((java.util.Collection) v4_7).isEmpty())) {
                    String v4_8 = v4_7.iterator();
                    while (v4_8.hasNext()) {
                        int v5_6 = ((com.yunke.lib_call.postcall.StepStatus) v4_8.next());
                        if ((v5_6 == com.yunke.lib_call.postcall.StepStatus.SUCCESS) || (v5_6 == com.yunke.lib_call.postcall.StepStatus.SKIPPED)) {
                        }
                    }
                }
                v1_1.add(v2_0);
            }
            java.util.Iterator v0_17 = ((Iterable) kotlin.collections.CollectionsKt.take(((Iterable) kotlin.collections.CollectionsKt.sortedWith(v1_1, new wr(13))), kotlin.ranges.RangesKt.coerceAtLeast((com.yunke.lib_call.postcall.DefaultDataReportService.c.size() - 7), 0))).iterator();
            while (v0_17.hasNext()) {
                boolean v1_16 = ((java.util.Map$Entry) v0_17.next());
                com.yunke.lib_call.postcall.DefaultDataReportService.c.remove(v1_16.getKey());
                com.yunke.lib_call.postcall.DefaultDataReportService.g.remove(v1_16.getKey());
                String v4_14 = com.yunke.lib_call.postcall.DefaultDataReportService.d;
                int v5_10 = v1_16.getKey();
                v5_10.getClass();
                int v5_11 = ((String) v5_10);
                v4_14.getClass();
                String v4_15 = v4_14.b;
                int v6_3 = v4_15.keySet();
                v6_3.getClass();
                java.util.ArrayList v7_2 = new java.util.ArrayList();
                int v6_4 = v6_3.iterator();
                while (v6_4.hasNext()) {
                    kotlinx.coroutines.Job v8_7 = v6_4.next();
                    int v9_4 = ((String) v8_7);
                    v9_4.getClass();
                    if (kotlin.text.StringsKt.Y(v9_4, v5_11.concat(":"))) {
                        v7_2.add(v8_7);
                    }
                }
                int v5_12 = v7_2.size();
                int v6_5 = 0;
                while (v6_5 < v5_12) {
                    kotlinx.coroutines.Job v8_3 = v7_2.get(v6_5);
                    v6_5++;
                    kotlinx.coroutines.Job v8_6 = ((kotlinx.coroutines.Job) v4_15.remove(((String) v8_3)));
                    if (v8_6 != null) {
                        kotlinx.coroutines.Job$DefaultImpls.cancel$default(v8_6, 0, 1, 0);
                    }
                }
                String v4_17;
                String v4_16 = com.yunke.lib_call.postcall.DefaultDataReportService.h;
                if (v4_16 == null) {
                    v4_17 = 0;
                } else {
                    v4_17 = v4_16.k;
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(v4_17, v1_16.getKey())) {
                    com.yunke.lib_call.postcall.DefaultDataReportService.h = 0;
                }
            }
        }
        com.yunke.lib_call.postcall.DefaultDataReportService.i(p15.getReportId());
        java.util.Iterator v0_3 = com.yunke.lib_call.postcall.DefaultDataReportService.c;
        if (((jv3) v0_3.get(p15.getReportId())) == null) {
            boolean v1_6 = new jv3(p15);
            v0_3.put(p15.getReportId(), v1_6);
            java.util.Iterator v0_4 = p15.getReportId();
            String v4_10 = p15.getReportMode();
            int v5_7 = p15.getCallActionId();
            int v6_2 = p15.getBusinessPhone();
            java.util.ArrayList v7_0 = p15.getExpectPopup();
            kotlinx.coroutines.Job v8_1 = new StringBuilder("submit reportId=");
            v8_1.append(v0_4);
            v8_1.append(" mode=");
            v8_1.append(v4_10);
            v8_1.append(" actionId=");
            qq0.x(v8_1, v5_7, " phone=", v6_2, " expectPopup=");
            ec4.v(v8_1, v7_0, "DataReportService");
            v1_6.m = kotlinx.coroutines.BuildersKt.launch$default(com.yunke.lib_call.postcall.DefaultDataReportService.b, 0, 0, new h21(p15, v1_6, 0), 3, 0);
            return p15.getReportId();
        } else {
            java.util.Iterator v0_11 = p15.getReportId();
            boolean v1_8 = new StringBuilder("submit skip duplicate reportId=");
            v1_8.append(v0_11);
            com.yunke.lib_common.util.LogUtil.w("DataReportService", v1_8.toString());
            return p15.getReportId();
        }
    }

    public final declared_synchronized com.yunke.lib_call.postcall.CallEndReportSnapshot h(kotlin.jvm.functions.Function0 p11)
    {
        long v3_2 = com.yunke.lib_call.postcall.DefaultDataReportService.i;
        v3_2.getClass();
        Throwable v11_2 = p11.invoke();
        long v3_4 = v3_2.getAndSet(v11_2);
        Throwable v11_3 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v11_2);
        String v4_0 = h75.s;
        if (v4_0 != null) {
            h75.s = 0;
            com.yunke.lib_common.util.LogUtil.w("DialExtManage", "invalidate reason=captureOnce prevExt=".concat(v4_0.b));
        } else {
        }
        long v3_0 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v3_4);
        if (v3_0 != 0) {
            String v4_2 = v3_0.getReportId();
            com.yunke.lib_call.postcall.ReportMode v5_2 = v3_0.getCallSeq();
            long v3_1 = v11_3.getReportId();
            StringBuilder v7_0 = v11_3.getCallSeq();
            StringBuilder v9_1 = new StringBuilder("captureOnce replace pending oldReportId=");
            v9_1.append(v4_2);
            v9_1.append(" oldSeq=");
            v9_1.append(v5_2);
            v9_1.append(" newReportId=");
            v9_1.append(v3_1);
            v9_1.append(" newSeq=");
            v9_1.append(v7_0);
            com.yunke.lib_common.util.LogUtil.w("DataReportService", v9_1.toString());
        }
        String v2_5 = v11_3.getReportId();
        long v3_3 = v11_3.getCallSeq();
        com.yunke.lib_call.postcall.ReportMode v5_3 = v11_3.getReportMode();
        boolean v6 = v11_3.isConnected();
        StringBuilder v7_2 = new StringBuilder("captureOnce created reportId=");
        v7_2.append(v2_5);
        v7_2.append(" seq=");
        v7_2.append(v3_3);
        v7_2.append(" mode=");
        v7_2.append(v5_3);
        v7_2.append(" connected=");
        v7_2.append(v6);
        com.yunke.lib_common.util.LogUtil.w("DataReportService", v7_2.toString());
        return v11_3;
    }

    public final Object j(com.yunke.lib_call.postcall.CallEndReportSnapshot p24, kotlin.coroutines.jvm.internal.ContinuationImpl p25)
    {
        long v2_1;
        if (!(p25 instanceof com.yunke.lib_call.postcall.d)) {
            v2_1 = new com.yunke.lib_call.postcall.d(this, p25);
        } else {
            v2_1 = ((com.yunke.lib_call.postcall.d) p25);
            String v3_21 = ((com.yunke.lib_call.postcall.d) p25).label;
            if ((v3_21 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.d) p25).label = (v3_21 - -2147483648);
            }
        }
        String v3_1;
        int v15_3;
        StringBuilder v4_18;
        int v14_0;
        Exception v0_4;
        long v2_2;
        r11 v1_5 = v2_1.result;
        String v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v4_0 = v2_1.label;
        int v14_1 = 0;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_5);
            r11 v1_12 = p24.getPhone();
            if (v1_12.length() <= 0) {
                v15_3 = 0;
            } else {
                v15_3 = v1_12;
            }
            if (v15_3 != 0) {
                r11 v1_14 = com.yunke.lib_common.util.PhoneUtil.INSTANCE.mainNumber(v15_3);
                if (v1_14.length() != 0) {
                    v4_18 = v1_14;
                } else {
                    v4_18 = v15_3;
                }
                r11 v1_19 = p24.getBridgeSession();
                if (v1_19 != null) {
                    String v7_2 = v1_19.b;
                    if (v7_2.length() > 0) {
                        Exception v0_7 = v1_19.j;
                        if (v0_7 != null) {
                            if (v0_7.length() <= 0) {
                                v0_7 = 0;
                            }
                            if (v0_7 != null) {
                                return new r11(v0_7, "");
                            }
                        }
                        if (!p24.isWorkPhone()) {
                            Exception v0_9 = p24.getReportId();
                            r11 v1_7 = new StringBuilder("createCallActionId bridge 仍为空 reportId=");
                            v1_7.append(v0_9);
                            com.yunke.lib_common.util.LogUtil.w("DataReportService", v1_7.toString());
                            r11 v1_9 = java.util.UUID.randomUUID().toString();
                            v1_9.getClass();
                            return new r11(kotlin.text.StringsKt.P(v1_9, "-", ""), "");
                        } else {
                            if (!kotlin.text.StringsKt.isBlank(v7_2)) {
                                long v2_5 = ww4.a;
                                if (v2_5 != 0) {
                                    if (com.yunke.lib_common.util.AppUtil.INSTANCE.isAppInstalled(v2_5, "com.yunke.enterprisep")) {
                                        String v3_4 = "SESSION_ID";
                                        Exception v0_18 = new java.util.LinkedHashSet();
                                        StringBuilder v4_2 = kotlin.text.StringsKt.trim(v7_2).toString();
                                        v0_18.add(v4_2);
                                        StringBuilder v4_3 = s12.j("[\\s\\-()]+", v4_2, "");
                                        if (kotlin.text.StringsKt.Y(v4_3, "+86")) {
                                            v4_3 = v4_3.substring(3);
                                        }
                                        while ((kotlin.text.StringsKt.Y(v4_3, "0")) && (v4_3.length() > 11)) {
                                            v4_3 = v4_3.substring(1);
                                        }
                                        v0_18.add(v4_3);
                                        if (v4_3.length() > 11) {
                                            int v5_9 = 0;
                                            while (v5_9 < v4_3.length()) {
                                                if (Character.isDigit(v4_3.charAt(v5_9))) {
                                                    v5_9++;
                                                }
                                            }
                                            v0_18.add(kotlin.text.StringsKt.takeLast(v4_3, 11));
                                        }
                                        StringBuilder v4_6 = new java.util.ArrayList();
                                        Exception v0_19 = v0_18.iterator();
                                        while (v0_19.hasNext()) {
                                            int v5_12 = v0_19.next();
                                            if (((String) v5_12).length() > 0) {
                                                v4_6.add(v5_12);
                                            }
                                        }
                                        int v5_11 = v4_6.size();
                                        Exception v0_20 = 0;
                                        while (v0_20 < v5_11) {
                                            String v11_3 = (v0_20 + 1);
                                            String v10_3 = ((String) v4_6.get(v0_20));
                                            int v15_0 = " selection=";
                                            int v9_5 = kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[] {kotlin.TuplesKt.to("CUSPHONE=?", new String[] {v10_3})), kotlin.TuplesKt.to("PHONE=?", new String[] {v10_3}))})).iterator();
                                            while (v9_5.hasNext()) {
                                                Exception v0_30 = ((kotlin.Pair) v9_5.next());
                                                StringBuilder v18_2 = ((String) v0_30.component1());
                                                int v14_5 = v15_0;
                                                try {
                                                    StringBuilder v18_0;
                                                    String v16_0;
                                                    int v15_2 = v2_5.getContentResolver().query(a75.d, new String[] {"SESSION_ID", "DATA_LONG"}), v18_2, ((String[]) v0_30.component2()), "DATA_LONG DESC");
                                                    long v23_1 = v2_5;
                                                    long v2_7 = v18_2;
                                                } catch (Exception v0_33) {
                                                    v23_1 = v2_7;
                                                    v16_0 = v4_6;
                                                    v2_7 = v18_2;
                                                    v18_0 = v3_4;
                                                    v15_2 = 0;
                                                    String v3_9 = new StringBuilder();
                                                    v3_9.append("queryCallActionIdFromGZT error phone=");
                                                    v3_9.append(v10_3);
                                                    v3_9.append(v14_5);
                                                    v3_9.append(v2_7);
                                                    v3_9.append(" > ");
                                                    v3_9.append(v0_33);
                                                    com.yunke.lib_common.util.LogUtil.e("YunkeUtil", v3_9.toString());
                                                    if (v15_2 == 0) {
                                                        v2_5 = v23_1;
                                                        v15_0 = v14_5;
                                                        v4_6 = v16_0;
                                                        v3_4 = v18_0;
                                                    } else {
                                                        v15_2.close();
                                                    }
                                                    v18_0 = v3_4;
                                                    if (v15_2 == 0) {
                                                    }
                                                } catch (Exception v0_32) {
                                                    int v14_6 = 0;
                                                    if (v14_6 != 0) {
                                                        v14_6.close();
                                                    }
                                                    throw v0_32;
                                                } catch (Exception v0_32) {
                                                    v14_6 = v15_2;
                                                }
                                                if (v15_2 == 0) {
                                                    v16_0 = v4_6;
                                                } else {
                                                    try {
                                                        v16_0 = v4_6;
                                                    } catch (Exception v0_33) {
                                                        v18_0 = v3_4;
                                                        v16_0 = 1;
                                                    }
                                                    if (v15_2.moveToFirst() == 1) {
                                                        try {
                                                            Exception v0_28 = v15_2.getString(v15_2.getColumnIndex(v3_4));
                                                        } catch (Exception v0_33) {
                                                            v18_0 = v3_4;
                                                        }
                                                        if (v0_28 != null) {
                                                            if (v0_28.length() != 0) {
                                                                if (!kotlin.text.StringsKt.Y(v0_28, "scopes_")) {
                                                                    StringBuilder v4_13 = new StringBuilder();
                                                                    v18_0 = v3_4;
                                                                    try {
                                                                        v4_13.append("queryCallActionIdFromGZT: phone=");
                                                                        v4_13.append(v10_3);
                                                                        v4_13.append(" sessionId=");
                                                                        v4_13.append(v0_28);
                                                                        v4_13.append(v14_5);
                                                                        v4_13.append(v2_7);
                                                                        com.yunke.lib_common.util.LogUtil.i("YunkeUtil", v4_13.toString());
                                                                        v15_2.close();
                                                                    } catch (Exception v0_33) {
                                                                    }
                                                                    if (v0_28 == null) {
                                                                        v2_5 = v23_1;
                                                                        v0_20 = v11_3;
                                                                        v4_6 = v16_0;
                                                                        v3_4 = v18_0;
                                                                        int v14 = 0;
                                                                    } else {
                                                                        v14_1 = v0_28;
                                                                        if (v14_1 == 0) {
                                                                            v14_1 = "";
                                                                        }
                                                                        Exception v0_40 = p24.getReportId();
                                                                        r11 v1_16 = qq0.m("createCallActionId bridge GZT phone=", v7_2, " id=", v14_1, " reportId=");
                                                                        v1_16.append(v0_40);
                                                                        com.yunke.lib_common.util.LogUtil.w("DataReportService", v1_16.toString());
                                                                        return new r11(v14_1, "");
                                                                    }
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            v23_1 = v2_5;
                                            v18_0 = v3_4;
                                            v16_0 = v4_6;
                                            v0_28 = 0;
                                        }
                                        com.yunke.lib_common.util.LogUtil.w("YunkeUtil", "queryCallActionIdFromGZT: 未查到 sessionId phone=".concat(v7_2));
                                        v14_1 = 0;
                                    } else {
                                        com.yunke.lib_common.util.LogUtil.w("YunkeUtil", "queryCallActionIdFromGZT: 未安装工作台 com.yunke.enterprisep");
                                    }
                                } else {
                                    com.yunke.lib_common.util.LogUtil.w("YunkeUtil", "queryCallActionIdFromGZT: context 为空");
                                }
                            } else {
                                com.yunke.lib_common.util.LogUtil.w("YunkeUtil", "queryCallActionIdFromGZT: phone 为空");
                            }
                        }
                    }
                }
                String v7_6;
                if (p24.getReportMode() != com.yunke.lib_call.postcall.ReportMode.UNCONNECTED) {
                    v7_6 = 0;
                } else {
                    v7_6 = 1;
                }
                if ((v7_6 != null) && ((p24.getStartConnectedTime() <= 0) || (p24.getStartConnectedTime() < p24.getStartCallTime()))) {
                    int v14_8;
                    Exception v0_61 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
                    if (kotlin.text.StringsKt.isBlank(v0_61)) {
                        v14_8 = 0;
                    } else {
                        v14_8 = v0_61;
                    }
                    if (v14_8 != 0) {
                        Exception v0_62 = System.currentTimeMillis();
                        long v2_17 = new StringBuilder();
                        v2_17.append(v14_8);
                        v2_17.append(v4_18);
                        v2_17.append(v0_62);
                        Exception v0_64 = uk1.b(v2_17.toString());
                        r11 v1_31 = p24.getReportId();
                        long v2_19 = qq0.m("createCallActionId 本会话未接通，按当前时刻生成 reportPhone=", v15_3, " hashPhone=", v4_18, " id=");
                        v2_19.append(v0_64);
                        v2_19.append(" reportId=");
                        v2_19.append(v1_31);
                        com.yunke.lib_common.util.LogUtil.w("DataReportService", v2_19.toString());
                        return new r11(v0_64, "");
                    } else {
                        return new r11("", "");
                    }
                } else {
                    int v9_1 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                    if (v9_1 != 0) {
                        v14_0 = p24;
                        v2_1.L$0 = p24;
                        v2_1.L$1 = v15_3;
                        v2_1.L$2 = v4_18;
                        v2_1.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v1_19);
                        v2_1.L$4 = v9_1;
                        v2_1.I$0 = v7_6;
                        v2_1.label = 1;
                        Exception v0_3 = this.q(v9_1, v15_3, v4_18, v2_1);
                        if (v0_3 != v3_2) {
                            v2_2 = v0_3;
                            v0_4 = v7_6;
                            v3_1 = v9_1;
                        } else {
                            return v3_2;
                        }
                    } else {
                        return new r11("", "");
                    }
                }
            } else {
                return new r11("", "");
            }
        } else {
            if (v4_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v0_4 = v2_1.I$0;
                v3_1 = ((android.content.Context) v2_1.L$4);
                v4_18 = ((String) v2_1.L$2);
                v15_3 = ((String) v2_1.L$1);
                long v2_11 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v2_1.L$0);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v14_0 = v2_11;
                v2_2 = v1_5;
            }
        }
        String v3_11;
        long v2_12 = ((kotlin.Pair) v2_2);
        String v7_1 = ((com.yunke.module_api.bean.CallLogBean) v2_12.component1());
        long v2_14 = ((String) v2_12.component2());
        if (v7_1 != null) {
            int v9_6 = v7_1.getSimka();
            if (v9_6 == 0) {
                v3_11 = "";
            } else {
                int v9_7 = kotlin.text.StringsKt.toIntOrNull(v9_6);
                if (v9_7 == 0) {
                } else {
                    String v16_3;
                    int v9_8 = v9_7.intValue();
                    String v16_2 = h65.b(v9_8, v3_1);
                    if (v16_2 == null) {
                        v16_3 = 0;
                    } else {
                        v16_3 = v16_2.b();
                        if ((v16_3 == null) || (kotlin.text.StringsKt.isBlank(v16_3))) {
                        }
                    }
                    if (v16_3 == null) {
                        v16_3 = "";
                    }
                    if (v16_3.length() == 0) {
                        v16_3 = a75.j(v9_8, v3_1);
                        if (v16_3 == null) {
                        }
                    }
                    v3_11 = v16_3;
                }
            }
        }
        int v9_9;
        if (v7_1 == null) {
            v9_9 = 0;
        } else {
            v9_9 = kotlin.coroutines.jvm.internal.Boxing.boxLong(v7_1.getDatelong());
            if (v9_9.longValue() <= 0) {
            }
        }
        r11 v1_20;
        String v16_10;
        if (v9_9 == 0) {
            v16_10 = 0;
            v1_20 = 0;
        } else {
            String v16_7 = v9_9.longValue();
            com.yunke.lib_call.postcall.DefaultDataReportService.a.getClass();
            StringBuilder v18_4 = v14_0.getStartCallTime();
            String v20_1 = Long.valueOf(v18_4);
            if (v18_4 <= 0) {
                v20_1 = 0;
            }
            if (v20_1 == null) {
                StringBuilder v18_6 = v14_0.getStartConnectedTime();
                v20_1 = Long.valueOf(v18_6);
                if (v18_6 <= 0) {
                    v20_1 = 0;
                }
                if (v20_1 != null) {
                    if (v16_7 < (v20_1.longValue() - 60000)) {
                    }
                }
            }
            v1_20 = v9_9;
            v16_10 = 0;
        }
        if ((v9_9 == 0) || (v1_20 != null)) {
            r11 v24_1 = v0_4;
            String v22 = v3_11;
            String v20_2 = " hashPhone=";
            StringBuilder v18_10 = " id=";
            String[] v19_2 = "";
            long v23_2 = v14_0;
        } else {
            v18_10 = " id=";
            int v5_13 = v14_0.getStartCallTime();
            v19_2 = "";
            v23_2 = v14_0;
            String v13_1 = v23_2.getStartConnectedTime();
            v24_1 = v0_4;
            Exception v0_47 = v23_2.getReportId();
            v20_2 = " hashPhone=";
            v22 = v3_11;
            String v3_13 = qq0.m("createCallActionId 丢弃非本通 CallLog reportPhone=", v15_3, " callLogPhone=", v2_14, " callLogDate=");
            v3_13.append(v9_9);
            v3_13.append(" startCallTime=");
            v3_13.append(v5_13);
            ec4.s(v3_13, " startConnectedTime=", v13_1, " reportId=");
            ec4.t(v3_13, v0_47, "DataReportService");
        }
        Exception v0_48;
        if (v24_1 == null) {
            v0_48 = 0;
        } else {
            v0_48 = 1;
        }
        String v3_14 = v23_2.getReportId();
        int v5_16 = qq0.m("createCallActionId reportPhone=", v15_3, " mainPhone=", v4_18, " callLogPhone=");
        v5_16.append(v2_14);
        v5_16.append(" callLog=");
        v5_16.append(v7_1);
        v5_16.append(" seedFromCallLog=");
        v5_16.append(v1_20);
        v5_16.append(" simPhone=");
        String v13_2 = v22;
        v5_16.append(v13_2);
        v5_16.append(" preferSnapshotSeed=");
        v5_16.append(v0_48);
        v5_16.append(" reportId=");
        v5_16.append(v3_14);
        com.yunke.lib_common.util.LogUtil.w("DataReportService", v5_16.toString());
        Exception v0_50 = kotlin.coroutines.jvm.internal.Boxing.boxLong(v23_2.getStartConnectedTime());
        if (v0_50.longValue() <= v16_10) {
            v0_50 = 0;
        }
        if (v0_50 == null) {
            v0_50 = kotlin.coroutines.jvm.internal.Boxing.boxLong(v23_2.getStartCallTime());
            if (v0_50.longValue() <= v16_10) {
                v0_50 = 0;
            }
        }
        if (v0_50 == null) {
            v0_50 = kotlin.coroutines.jvm.internal.Boxing.boxLong(System.currentTimeMillis());
        }
        if (((v1_20 != null) && (v1_20.longValue() > v16_10)) || (v23_2.isWorkPhone())) {
            if ((v1_20 == null) || (v1_20.longValue() <= v16_10)) {
                v1_20 = v0_50;
            }
        } else {
            r11 v1_22 = new StringBuilder("createCallActionId 无 CallLog，兜底seed=");
            v1_22.append(v0_50);
            v1_22.append(" callLogPhone=");
            v1_22.append(v2_14);
            com.yunke.lib_common.util.LogUtil.w("DataReportService", v1_22.toString());
        }
        if (v2_14.length() != 0) {
            v4_18 = v2_14;
        }
        int v14_7;
        Exception v0_53 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
        if (kotlin.text.StringsKt.isBlank(v0_53)) {
            v14_7 = 0;
        } else {
            v14_7 = v0_53;
        }
        if (v14_7 != 0) {
            Exception v0_55 = new StringBuilder();
            v0_55.append(v14_7);
            v0_55.append(v4_18);
            v0_55.append(v1_20);
            Exception v0_57 = uk1.b(v0_55.toString());
            r11 v1_25 = qq0.m("createCallActionId reportPhone=", v15_3, v20_2, v4_18, v18_10);
            v1_25.append(v0_57);
            v1_25.append(" simPhone=");
            v1_25.append(v13_2);
            com.yunke.lib_common.util.LogUtil.w("DataReportService", v1_25.toString());
            return new r11(v0_57, v13_2);
        } else {
            return new r11(v19_2, v19_2);
        }
    }

    public final Object k(com.yunke.lib_call.postcall.CallEndReportSnapshot p84, kotlin.coroutines.jvm.internal.ContinuationImpl p85)
    {
        com.yunke.lib_call.postcall.ReportMode v4_1;
        if (!(p85 instanceof com.yunke.lib_call.postcall.e)) {
            v4_1 = new com.yunke.lib_call.postcall.e(this, p85);
        } else {
            v4_1 = ((com.yunke.lib_call.postcall.e) p85);
            com.yunke.lib_call.postcall.ReportMode v5_12 = ((com.yunke.lib_call.postcall.e) p85).label;
            if ((v5_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.e) p85).label = (v5_12 - -2147483648);
            }
        }
        Object v10_2;
        com.yunke.lib_call.postcall.CallEndReportSnapshot v18;
        String v17;
        long v11_0;
        int v3_0;
        int v9_0;
        kotlinx.coroutines.sync.Mutex v6_1;
        String v1_3;
        Object v0_1;
        Object v0_3 = v4_1.result;
        com.yunke.lib_call.postcall.ReportMode v5_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlinx.coroutines.sync.Mutex v6_2 = v4_1.label;
        String v8_4 = com.yunke.lib_call.postcall.DefaultDataReportService.i;
        com.yunke.lib_call.postcall.DefaultDataReportService v14 = com.yunke.lib_call.postcall.DefaultDataReportService.a;
        if (v6_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_3);
            v0_1 = p84;
            v4_1.L$0 = p84;
            v6_1 = com.yunke.lib_call.postcall.DefaultDataReportService.j;
            v4_1.L$1 = v6_1;
            v4_1.I$0 = 0;
            v4_1.label = 1;
            if (v6_1.lock(0, v4_1) != v5_2) {
                v10_2 = 0;
                com.yunke.lib_common.bean.PhoneBrandEnum v12_4 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v8_4.get());
                if (v12_4 != null) {
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v12_4.getReportId(), v0_1.getReportId())) || (v12_4.getCallActionId().length() <= 0)) {
                        v12_4 = 0;
                    } else {
                    }
                    if (v12_4 != null) {
                        v0_1 = v12_4;
                        v6_1.unlock(0);
                        return v0_1;
                    }
                }
                if (v0_1.getCallActionId().length() <= 0) {
                    long v11_10;
                    v14.getClass();
                    if (com.yunke.lib_common.util.AppUtil.getPhoneType() == com.yunke.lib_common.bean.PhoneBrandEnum.OPPO) {
                        v11_10 = 800;
                    } else {
                        if (com.yunke.lib_common.util.AppUtil.getPhoneType() != com.yunke.lib_common.bean.PhoneBrandEnum.VIVO) {
                            v11_10 = 0;
                        } else {
                        }
                    }
                    v11_0 = (v11_10 + 500);
                    int v15_4 = v0_1.getReportId();
                    int v9_3 = v0_1.getReportMode();
                    v17 = "hangup 正式快照 actionId=";
                    String v1_15 = new StringBuilder("hangup delay ");
                    v1_15.append(v11_0);
                    v1_15.append("ms before create callActionId reportId=");
                    v1_15.append(v15_4);
                    v1_15.append(" mode=");
                    v1_15.append(v9_3);
                    com.yunke.lib_common.util.LogUtil.w("DataReportService", v1_15.toString());
                    v3_0 = " mode=";
                    v9_0 = v8_4;
                    com.yunke.lib_call.postcall.CallEndReportSnapshot v7_1 = kotlin.time.DurationKt.toDuration(v11_0, kotlin.time.DurationUnit.MILLISECONDS);
                    v4_1.L$0 = v0_1;
                    v4_1.L$1 = v6_1;
                    v4_1.I$0 = v10_2;
                    v1_3 = 0;
                    v4_1.I$1 = 0;
                    v4_1.J$0 = v11_0;
                    v4_1.label = 2;
                    if (kotlinx.coroutines.DelayKt.delay-VtjQ1oo(v7_1, v4_1) != v5_2) {
                        com.yunke.lib_call.postcall.CallEndReportSnapshot v7_4 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v9_0.get());
                        if (v7_4 != null) {
                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v7_4.getReportId(), v0_1.getReportId())) || (v7_4.getCallActionId().length() <= 0)) {
                                v7_4 = 0;
                            } else {
                            }
                            if (v7_4 != null) {
                                v0_1 = v7_4;
                            }
                        }
                        v4_1.L$0 = v0_1;
                        v4_1.L$1 = v6_1;
                        v4_1.I$0 = v10_2;
                        v4_1.I$1 = v1_3;
                        v4_1.J$0 = v11_0;
                        v4_1.label = 3;
                        String v1_6 = v14.j(v0_1, v4_1);
                        if (v1_6 != v5_2) {
                            v18 = v0_1;
                            v0_3 = v1_6;
                            Object v0_5 = ((r11) v0_3);
                            String v1_8 = v0_5.a;
                            com.yunke.lib_call.postcall.ReportMode v4_4 = v0_5.b;
                            if (v1_8.length() != 0) {
                                v0_1 = com.yunke.lib_call.postcall.CallEndReportSnapshot.copy$default(v18, 0, 0, v0_5.a, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v0_5.b, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -5, 1048319, 0);
                                String v2_3 = v0_1.getCallingJson();
                                if (v2_3 != null) {
                                    v2_3.setCallActionId(v1_8);
                                }
                                com.yunke.lib_call.postcall.ReportMode v5_11;
                                String v2_4 = v18.getReportId();
                                v14.getClass();
                                com.yunke.lib_call.postcall.DefaultDataReportService.o(v2_4, v1_8);
                                String v2_5 = v18.getReportId();
                                if (v2_5.length() != 0) {
                                    if (v4_4.length() == 0) {
                                        v9_0.get();
                                        v5_11 = v4_4;
                                        String v2_7 = v18.getReportId();
                                        com.yunke.lib_call.postcall.ReportMode v4_6 = v18.getReportMode();
                                        com.yunke.lib_call.postcall.CallEndReportSnapshot v7_8 = new StringBuilder(v17);
                                        v7_8.append(v1_8);
                                        v7_8.append(" simPhone=");
                                        v7_8.append(v5_11);
                                        v7_8.append(" reportId=");
                                        v7_8.append(v2_7);
                                        v7_8.append(v3_0);
                                        v7_8.append(v4_6);
                                        com.yunke.lib_common.util.LogUtil.w("DataReportService", v7_8.toString());
                                    }
                                    do {
                                        com.yunke.lib_call.postcall.CallEndReportSnapshot v19_2 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v9_0.get());
                                        if (v19_2 != null) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(v19_2.getReportId(), v2_5)) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v19_2.getSimPhone(), v4_4)) {
                                                    com.yunke.lib_call.postcall.ReportMode v67_1 = v4_4;
                                                    com.yunke.lib_call.postcall.ReportMode v4_5 = com.yunke.lib_call.postcall.CallEndReportSnapshot.copy$default(v19_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v67_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 1048319, 0);
                                                    com.yunke.lib_call.postcall.CallEndReportSnapshot v7_6 = v19_2;
                                                    v5_11 = v67_1;
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } while(!v9_0.compareAndSet(v7_6, v4_5));
                                    String v8_6 = v17;
                                    if (v9_0.get() == v7_6) {
                                        v17 = v8_6;
                                        while (!v9_0.compareAndSet(v7_6, v4_5)) {
                                        }
                                    } else {
                                        v4_4 = v5_11;
                                        v17 = v8_6;
                                    }
                                } else {
                                }
                            } else {
                                Object v0_7 = v18.getReportId();
                                String v1_12 = v18.getPhone();
                                int v3_6 = new StringBuilder("hangup createCallActionId 仍为空 reportId=");
                                v3_6.append(v0_7);
                                v3_6.append(" phone=");
                                v3_6.append(v1_12);
                                com.yunke.lib_common.util.LogUtil.w("DataReportService", v3_6.toString());
                                v0_1 = v18;
                            }
                            v3_0.unlock(String v1_7);
                            throw Object v0_2;
                        } else {
                            return v5_2;
                        }
                        v1_7 = 0;
                    } else {
                        return v5_2;
                    }
                } else {
                    String v1_4 = v0_1.getReportId();
                    String v2_0 = v0_1.getCallActionId();
                    v14.getClass();
                    com.yunke.lib_call.postcall.DefaultDataReportService.o(v1_4, v2_0);
                }
            }
        } else {
            if (v6_2 == 1) {
                kotlinx.coroutines.sync.Mutex v6_3 = v4_1.I$0;
                Object v10_7 = ((kotlinx.coroutines.sync.Mutex) v4_1.L$1);
                com.yunke.lib_common.bean.PhoneBrandEnum v12_2 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v4_1.L$0);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v10_2 = v6_3;
                v6_1 = v10_7;
                v0_1 = v12_2;
            } else {
                if (v6_2 == 2) {
                    v11_0 = v4_1.J$0;
                    int v9_1 = v4_1.I$1;
                    int v3_1 = v4_1.I$0;
                    v6_1 = ((kotlinx.coroutines.sync.Mutex) v4_1.L$1);
                    Object v10_1 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v4_1.L$0);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_3);
                        v17 = "hangup 正式快照 actionId=";
                        v1_3 = v9_1;
                        v0_1 = v10_1;
                        v10_2 = v3_1;
                        v3_0 = " mode=";
                        v9_0 = v8_4;
                    } catch (Object v0_2) {
                        v3_0 = v6_1;
                    }
                } else {
                    if (v6_2 != 3) {
                        br2.j("call to \'resume\' before \'invoke\' with coroutine");
                        return 0;
                    } else {
                        int v3_3 = ((kotlinx.coroutines.sync.Mutex) v4_1.L$1);
                        com.yunke.lib_call.postcall.ReportMode v4_3 = ((com.yunke.lib_call.postcall.CallEndReportSnapshot) v4_1.L$0);
                        try {
                            kotlin.ResultKt.throwOnFailure(v0_3);
                            v17 = "hangup 正式快照 actionId=";
                            v6_1 = v3_3;
                            v18 = v4_3;
                            v3_0 = " mode=";
                            v9_0 = v8_4;
                        } catch (Object v0_2) {
                        }
                    }
                }
            }
        }
    }

    public final Object q(android.content.Context p21, String p22, String p23, kotlin.coroutines.jvm.internal.ContinuationImpl p24)
    {
        String v3_2;
        kotlin.Pair v0_0 = p22;
        String v1_0 = p23;
        if (!(p24 instanceof com.yunke.lib_call.postcall.f)) {
            v3_2 = new com.yunke.lib_call.postcall.f(this, p24);
        } else {
            v3_2 = ((com.yunke.lib_call.postcall.f) p24);
            String v4_4 = ((com.yunke.lib_call.postcall.f) p24).label;
            if ((v4_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.f) p24).label = (v4_4 - -2147483648);
            }
        }
        String v5_0;
        String v13_0;
        Object v2_1;
        boolean v8_0;
        int v12_0;
        java.util.List v14_0;
        String v3_0;
        boolean v8_1;
        java.util.List v11_0;
        int v12_1;
        int v10_0;
        java.util.List v11_1;
        kotlin.Pair v0_5;
        int v10_1;
        Object v2_2 = v3_2.result;
        String v4_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_2 = v3_2.label;
        nm0 v6_0 = nm0.a;
        Long v9 = 0;
        if (v5_2 == null) {
            Object v2_9;
            kotlin.ResultKt.throwOnFailure(v2_2);
            if ((kotlin.jvm.internal.Intrinsics.areEqual(p22, p23)) || (com.yunke.lib_common.util.PhoneUtil.INSTANCE.parseExtDial(p22).getExtDial().length() <= 0)) {
                v2_9 = 0;
            } else {
                v2_9 = 1;
            }
            if (v2_9 != null) {
                v5_0 = p21;
                boolean v8_4 = com.yunke.lib_common.util.PhoneUtil.INSTANCE.callLogNumberCandidates(p22, p23);
                v10_1 = v8_4.iterator();
                v12_1 = v8_4;
                v11_1 = 0;
                v8_0 = v3_2;
                v3_0 = v2_9;
                v2_1 = p23;
                if (!v10_1.hasNext()) {
                    if (v11_1 != null) {
                        v9 = kotlin.coroutines.jvm.internal.Boxing.boxLong(v11_1.getDatelong());
                    }
                    kotlin.Pair v0_1 = qq0.m("resolveCallLogForActionId full=", v0_0, " main=", v1_0, " candidates=");
                    v0_1.append(v12_1);
                    v0_1.append(" chosenPhone=");
                    v0_1.append(v2_1);
                    v0_1.append(" chosenDate=");
                    v0_1.append(v9);
                    com.yunke.lib_common.util.LogUtil.w("DataReportService", v0_1.toString());
                    return kotlin.TuplesKt.to(v11_1, v2_1);
                } else {
                    v13_0 = ((String) v10_1.next());
                    v8_0.L$0 = v5_0;
                    v8_0.L$1 = v0_0;
                    v8_0.L$2 = v1_0;
                    v8_0.L$3 = v12_1;
                    v8_0.L$4 = v11_1;
                    v8_0.L$5 = v2_1;
                    v8_0.L$6 = v10_1;
                    v8_0.L$7 = v13_0;
                    v8_0.I$0 = v3_0;
                    v8_0.label = 2;
                    java.util.List v14_1 = v6_0.e(v5_0, v13_0, v8_0);
                    if (v14_1 != v4_3) {
                        v8_1 = v2_1;
                        v2_2 = v14_1;
                        v14_0 = v12_1;
                        v12_0 = v11_1;
                        v11_0 = v10_1;
                        v10_0 = v8_0;
                        Object v2_0 = ((com.yunke.module_api.bean.CallLogBean) v2_2);
                        if ((v2_0 == null) || ((v12_0 != 0) && (v2_0.getDatelong() <= v12_0.getDatelong()))) {
                            v2_1 = v8_1;
                            v8_0 = v10_0;
                            v10_1 = v11_0;
                            v11_1 = v12_0;
                            v12_1 = v14_0;
                        } else {
                            v8_0 = v10_0;
                            v10_1 = v11_0;
                            v12_1 = v14_0;
                            v11_1 = v2_0;
                            v2_1 = v13_0;
                        }
                    }
                }
            } else {
                v3_2.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p21);
                v3_2.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p22);
                v3_2.L$2 = p23;
                v3_2.I$0 = v2_9;
                v3_2.label = 1;
                v2_2 = v6_0.e(p21, p23, v3_2);
                if (v2_2 != v4_3) {
                    v0_5 = p23;
                    return kotlin.TuplesKt.to(((com.yunke.module_api.bean.CallLogBean) v2_2), v0_5);
                }
            }
        } else {
            if (v5_2 == 1) {
                v0_5 = ((String) v3_2.L$2);
                String v1 = ((android.content.Context) v3_2.L$0);
                kotlin.ResultKt.throwOnFailure(v2_2);
                return kotlin.TuplesKt.to(((com.yunke.module_api.bean.CallLogBean) v2_2), v0_5);
            } else {
                if (v5_2 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.Pair v0_9 = v3_2.I$0;
                    String v1_7 = ((String) v3_2.L$7);
                    String v5_7 = ((java.util.Iterator) v3_2.L$6);
                    v8_1 = ((String) v3_2.L$5);
                    int v10_3 = ((com.yunke.module_api.bean.CallLogBean) v3_2.L$4);
                    java.util.List v11_3 = ((java.util.List) v3_2.L$3);
                    int v12_3 = ((String) v3_2.L$2);
                    String v13_4 = ((String) v3_2.L$1);
                    java.util.List v14_3 = ((android.content.Context) v3_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v2_2);
                    v3_0 = v0_9;
                    v0_0 = v13_4;
                    v13_0 = v1_7;
                    v1_0 = v12_3;
                    v12_0 = v10_3;
                    v10_0 = v3_2;
                    v11_0 = v5_7;
                    v5_0 = v14_3;
                    v14_0 = v11_3;
                }
            }
        }
        return v4_3;
    }

    public final Object r(jv3 p5, kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        com.yunke.lib_call.postcall.StepStatus v0_2;
        if (!(p6 instanceof com.yunke.lib_call.postcall.i)) {
            v0_2 = new com.yunke.lib_call.postcall.i(this, p6);
        } else {
            v0_2 = ((com.yunke.lib_call.postcall.i) p6);
            String v1_4 = ((com.yunke.lib_call.postcall.i) p6).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.postcall.i) p6).label = (v1_4 - -2147483648);
            }
        }
        String v4_1 = v0_2.result;
        com.yunke.lib_call.postcall.ReportStep v6_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v0_2.label;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(v4_1);
                p5.d(com.yunke.lib_call.postcall.ReportStep.NON_TASK_CALL_REPORT, com.yunke.lib_call.postcall.StepStatus.RUNNING, 0);
                String v4_3 = new com.yunke.lib_call.postcall.reports.NonTaskCallReporter;
                v4_3(com.yunke.lib_call.postcall.DefaultDataReportService.d);
                v0_2.L$0 = p5;
                v0_2.label = 1;
                if (v4_3.e(p5, v0_2) == v6_1) {
                    return v6_1;
                }
            } else {
                if (v1_1 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    p5 = ((jv3) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v4_1);
                }
            }
        } catch (String v4_6) {
            ec4.w("non-task call report failed: ", v4_6.getMessage(), "DataReportService");
            p5.d(com.yunke.lib_call.postcall.ReportStep.NON_TASK_CALL_REPORT, com.yunke.lib_call.postcall.StepStatus.FAILED, v4_6.getMessage());
        }
        return kotlin.Unit.INSTANCE;
    }
}
