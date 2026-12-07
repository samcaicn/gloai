package com.yunke.helper.script;
public final class CheckAppInfoScriptSuspend {
    public static final com.yunke.helper.script.CheckAppInfoScriptSuspend a;
    public static final int b;

    static CheckAppInfoScriptSuspend()
    {
        com.yunke.helper.script.CheckAppInfoScriptSuspend.a = new com.yunke.helper.script.CheckAppInfoScriptSuspend();
        return;
    }

    private CheckAppInfoScriptSuspend()
    {
        return;
    }

    public static synthetic Object c(com.yunke.helper.script.CheckAppInfoScriptSuspend p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.b(p1, p2, p3);
    }

    public static synthetic Object e(com.yunke.helper.script.CheckAppInfoScriptSuspend p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, android.content.Context p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.d(p1, p2, p3, p4);
    }

    public static synthetic Object g(com.yunke.helper.script.CheckAppInfoScriptSuspend p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.f(p1, p2, p3);
    }

    public static synthetic Object i(com.yunke.helper.script.CheckAppInfoScriptSuspend p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.h(p1, p2, p3);
    }

    public static synthetic Object k(com.yunke.helper.script.CheckAppInfoScriptSuspend p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.j(p1, p2, p3);
    }

    public static synthetic Object m(com.yunke.helper.script.CheckAppInfoScriptSuspend p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.l(p1, p2, p3);
    }

    public static synthetic Object o(com.yunke.helper.script.CheckAppInfoScriptSuspend p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.n(p1, p2, p3);
    }

    public static synthetic Object q(com.yunke.helper.script.CheckAppInfoScriptSuspend p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.p(p1, p2, p3);
    }

    public final Object a(com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return this.b(p2, 0, p3);
    }

    public final Object b(com.yunke.repository.db.table.AppInstanceModel p5, boolean p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.CheckAppInfoScriptSuspend$a v0_2;
        if (!(p7 instanceof com.yunke.helper.script.CheckAppInfoScriptSuspend$a)) {
            v0_2 = new com.yunke.helper.script.CheckAppInfoScriptSuspend$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$a) p7);
            Object v1_2 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.CheckAppInfoScriptSuspend$a) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v7_1);
                Object v7_2 = p5.getCategoryName();
                switch (v7_2.hashCode()) {
                    case -1789876998:
                        if (v7_2.equals("TikTok")) {
                            v0_2.c = 6;
                            v7_1 = this.j(p5, p6, v0_2);
                            if (v7_1 != v1_1) {
                                return ((String) v7_1);
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case 779763:
                        if (v7_2.equals("微信")) {
                            v0_2.c = 1;
                            v7_1 = this.n(p5, p6, v0_2);
                            if (v7_1 != v1_1) {
                                return ((String) v7_1);
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case 786368:
                        if (v7_2.equals("快手")) {
                            v0_2.c = 4;
                            v7_1 = this.f(p5, p6, v0_2);
                            if (v7_1 != v1_1) {
                                return ((String) v7_1);
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case 821277:
                        if (v7_2.equals("抖音")) {
                            v0_2.c = 2;
                            v7_1 = this.h(p5, p6, v0_2);
                            if (v7_1 != v1_1) {
                                return ((String) v7_1);
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case 23672915:
                        if (v7_2.equals("小红书")) {
                            v0_2.c = 3;
                            v7_1 = this.p(p5, p6, v0_2);
                            if (v7_1 != v1_1) {
                                return ((String) v7_1);
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case 622516972:
                        if (v7_2.equals("企业微信")) {
                            v0_2.c = 5;
                            v7_1 = this.l(p5, p6, v0_2);
                            if (v7_1 != v1_1) {
                                return ((String) v7_1);
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    default:
                }
                return "";
            case 1:
                kotlin.ResultKt.throwOnFailure(v7_1);
                return ((String) v7_1);
            case 2:
                kotlin.ResultKt.throwOnFailure(v7_1);
                return ((String) v7_1);
            case 3:
                kotlin.ResultKt.throwOnFailure(v7_1);
                return ((String) v7_1);
            case 4:
                kotlin.ResultKt.throwOnFailure(v7_1);
                return ((String) v7_1);
            case 5:
                kotlin.ResultKt.throwOnFailure(v7_1);
                return ((String) v7_1);
            case 6:
                kotlin.ResultKt.throwOnFailure(v7_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return ((String) v7_1);
    }

    public final Object d(com.yunke.repository.db.table.AppInstanceModel p9, boolean p10, android.content.Context p11, kotlin.coroutines.Continuation p12)
    {
        kotlinx.coroutines.CancellableContinuationImpl v11_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p12), 1);
        v11_1.initCancellability();
        com.yunke.helper.script.CoroutineScriptExecutor.a.h(new com.yunke.helper.script.CheckAppInfoScriptSuspend$b(p9, p10, 0), "检测账号信息", new com.yunke.helper.script.CheckAppInfoScriptSuspend$c(v11_1), new com.yunke.helper.script.CheckAppInfoScriptSuspend$d(v11_1), 0);
        Object v9_1 = v11_1.getResult();
        if (v9_1 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p12);
        }
        return v9_1;
    }

    public final Object f(com.yunke.repository.db.table.AppInstanceModel p18, boolean p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.CheckAppInfoScriptSuspend$e)) {
            v2_1 = new com.yunke.helper.script.CheckAppInfoScriptSuspend$e(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$e) p20);
            long v3_38 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$e) p20).f;
            if ((v3_38 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.CheckAppInfoScriptSuspend$e) p20).f = (v3_38 - -2147483648);
            }
        }
        String v6_0 = v2_1;
        com.yunke.helper.script.CheckAppInfoScriptSuspend v12_1;
        long v3_1;
        com.yunke.helper.script.CheckAppInfoScriptSuspend v5_5;
        long v9_7;
        int v7_1;
        String v1_19;
        long v3_13;
        int v11_1;
        long v3_10;
        String v4_10;
        com.yunke.helper.script.CheckAppInfoScriptSuspend v5_0;
        long v3_3;
        com.yunke.helper.script.CheckAppInfoScriptSuspend v5_2;
        long v3_17;
        com.yunke.helper.script.CheckAppInfoScriptSuspend v5_7;
        com.yunke.helper.script.CheckAppInfoScriptSuspend v10_1;
        long v9_10;
        long v3_25;
        com.yunke.helper.script.CheckAppInfoScriptSuspend v10_2;
        String v1_1;
        String v2_5;
        String v4_3;
        int v11_6;
        String v1_2 = v6_0.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6_0.a = this;
                v1_1 = p18;
                v6_0.b = p18;
                v3_3 = p19;
                v6_0.c = p19;
                v6_0.f = 1;
                if (this.s(2000, v6_0) != v2_2) {
                    v12_1 = this;
                    v6_0.a = v12_1;
                    v6_0.b = v1_1;
                    v6_0.c = v3_3;
                    v6_0.f = 2;
                    long v9_2 = com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.e("com.smile.gifmaker", "快手", v3_3, v6_0);
                    if (v9_2 != v2_2) {
                        v11_1 = v1_1;
                        v1_2 = v9_2;
                        String v1_4 = ((Number) v1_2).intValue();
                        if ((v3_3 == 0) || (v1_4 > 1)) {
                            v6_0.a = v12_1;
                            v6_0.b = v11_1;
                            v6_0.f = 3;
                            v1_2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.O0(v1_4, v11_1, v6_0);
                            if (v1_2 != v2_2) {
                                v3_1 = v11_1;
                                v7_1 = v12_1;
                                if (!((Boolean) v1_2).booleanValue()) {
                                    v6_0.a = v7_1;
                                    v6_0.b = v3_1;
                                    v6_0.f = 4;
                                    if (v7_1.s(2000, v6_0) != v2_2) {
                                        long v9_4 = v3_1.getIndex();
                                        v6_0.a = v7_1;
                                        v6_0.b = v3_1;
                                        v6_0.f = 5;
                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("快手", v9_4, v6_0) != v2_2) {
                                            v5_0 = v7_1;
                                            v6_0.a = v5_0;
                                            v6_0.b = v3_1;
                                            v6_0.f = 6;
                                            if (v5_0.s(2000, v6_0) != v2_2) {
                                                v6_0.a = v5_0;
                                                v6_0.b = v3_1;
                                                v6_0.f = 7;
                                                v1_2 = com.yunke.helper.script.util.KSScriptUtil.a.h(v6_0);
                                                if (v1_2 != v2_2) {
                                                    if (((Boolean) v1_2).booleanValue()) {
                                                        com.yunke.util.j.c("AutoTaskQueueService", "---快手号--00000");
                                                        String v1_18 = com.yunke.rpa.api.By.a.q("android.widget.CheckedTextView").n0("我");
                                                        v6_0.a = v5_0;
                                                        v6_0.b = v3_1;
                                                        v6_0.f = 8;
                                                        v1_2 = v1_18.l0(10, v6_0);
                                                        if (v1_2 != v2_2) {
                                                            v9_7 = v3_1;
                                                            v10_1 = v5_0;
                                                            long v3_8 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                            if (v3_8 == 0) {
                                                                v1_19 = 4;
                                                                v11_6 = "AutoTaskQueueService";
                                                                v6_0.a = v10_1;
                                                                v6_0.b = v9_7;
                                                                v6_0.f = 10;
                                                                if (v10_1.s(1000, v6_0) != v2_2) {
                                                                    v3_13 = v9_7;
                                                                    v5_5 = v10_1;
                                                                    v6_0.a = v5_5;
                                                                    v6_0.b = v3_13;
                                                                    v6_0.f = 11;
                                                                    v4_3 = com.yunke.helper.script.util.KSScriptUtil.a.d(v6_0);
                                                                    if (v4_3 != v2_2) {
                                                                        if (((Boolean) v4_3).booleanValue()) {
                                                                            com.yunke.util.j.c(v11_6, "---快手号--11111");
                                                                            String v4_9 = com.yunke.rpa.api.By.a.q("android.widget.CheckedTextView").n0("我");
                                                                            v6_0.a = v5_5;
                                                                            v6_0.b = v3_13;
                                                                            v6_0.f = 12;
                                                                            v4_10 = v4_9.l0(10, v6_0);
                                                                            if (v4_10 != v2_2) {
                                                                                v9_10 = v3_13;
                                                                                v10_2 = v5_5;
                                                                                long v3_15 = ((com.yunke.rpa.uni.UiObject) v4_10);
                                                                                if (v3_15 == 0) {
                                                                                    v6_0.a = v9_10;
                                                                                    v6_0.b = 0;
                                                                                    v6_0.f = 14;
                                                                                    if (v10_2.s(1000, v6_0) != v2_2) {
                                                                                        long v3_24 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("快手号");
                                                                                        v6_0.a = v9_10;
                                                                                        v6_0.f = 15;
                                                                                        v3_25 = com.yunke.rpa.uni.BySelector.m0(v3_24, 0, v6_0, 1, 0);
                                                                                        if (v3_25 != v2_2) {
                                                                                            v2_5 = v9_10;
                                                                                            long v3_26 = ((com.yunke.rpa.uni.UiObject) v3_25);
                                                                                            if ((v3_26 == 0) || (android.text.TextUtils.isEmpty(v3_26.getText()))) {
                                                                                                com.yunke.util.j.c(v11_6, "---快手号--222222");
                                                                                                return "";
                                                                                            } else {
                                                                                                String v4_19 = v3_26.getText();
                                                                                                com.yunke.helper.script.CheckAppInfoScriptSuspend v5_9 = new StringBuilder();
                                                                                                v5_9.append("---快手号--");
                                                                                                v5_9.append(v4_19);
                                                                                                com.yunke.util.j.c(v11_6, v5_9.toString());
                                                                                                String v1_22 = String.valueOf(v3_26.getText()).substring(v1_19);
                                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_22, "this as java.lang.String).substring(startIndex)");
                                                                                                long v3_32 = new StringBuilder();
                                                                                                v3_32.append("---截取后的--");
                                                                                                v3_32.append(v1_22);
                                                                                                com.yunke.util.j.c(v11_6, v3_32.toString());
                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_5.getAccount(), v1_22)) {
                                                                                                    return "2";
                                                                                                } else {
                                                                                                    return "1";
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    v6_0.a = v10_2;
                                                                                    v6_0.b = v9_10;
                                                                                    v6_0.f = 13;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_15, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                                        v3_17 = v9_10;
                                                                                        v5_7 = v10_2;
                                                                                        v9_10 = v3_17;
                                                                                        v10_2 = v5_7;
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            com.yunke.util.j.c(v11_6, "----当前没有登录----");
                                                                            return "未登录";
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                v6_0.a = v10_1;
                                                                v6_0.b = v9_7;
                                                                v6_0.f = 9;
                                                                v1_19 = 4;
                                                                v11_6 = "AutoTaskQueueService";
                                                                if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                    v3_10 = v9_7;
                                                                    v5_2 = v10_1;
                                                                    v9_7 = v3_10;
                                                                    v10_1 = v5_2;
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        return "";
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return "重新获取";
                                }
                            } else {
                            }
                        } else {
                            return "1";
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                v3_3 = v6_0.c;
                int v11_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v12_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = v11_3;
                break;
            case 2:
                v3_3 = v6_0.c;
                v11_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v12_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v7_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 4:
                v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v7_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 5:
                v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v5_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 6:
                v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v5_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 7:
                v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v5_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 8:
                v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v5_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 9:
                v3_10 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v5_2 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_19 = 4;
                v11_6 = "AutoTaskQueueService";
                break;
            case 10:
                v3_13 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v5_5 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_19 = 4;
                v11_6 = "AutoTaskQueueService";
                break;
            case 11:
                v3_13 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v5_5 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_3 = v1_2;
                v1_19 = 4;
                v11_6 = "AutoTaskQueueService";
                break;
            case 12:
                v3_13 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v5_5 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_10 = v1_2;
                v1_19 = 4;
                v11_6 = "AutoTaskQueueService";
                break;
            case 13:
                v3_17 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v5_7 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_19 = 4;
                v11_6 = "AutoTaskQueueService";
                break;
            case 14:
                long v3_34 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_10 = v3_34;
                v1_19 = 4;
                v11_6 = "AutoTaskQueueService";
                break;
            case 15:
                v2_5 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v3_25 = v1_2;
                v1_19 = 4;
                v11_6 = "AutoTaskQueueService";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object h(com.yunke.repository.db.table.AppInstanceModel p19, boolean p20, kotlin.coroutines.Continuation p21)
    {
        String v2_1;
        if (!(p21 instanceof com.yunke.helper.script.CheckAppInfoScriptSuspend$f)) {
            v2_1 = new com.yunke.helper.script.CheckAppInfoScriptSuspend$f(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$f) p21);
            Object v3_34 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$f) p21).f;
            if ((v3_34 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.CheckAppInfoScriptSuspend$f) p21).f = (v3_34 - -2147483648);
            }
        }
        String v6_0 = v2_1;
        String v11_1;
        Object v4_11;
        Object v4_12;
        String v11_4;
        String v1_23;
        Object v3_17;
        long v14_0;
        Object v3_18;
        Object v3_1;
        StringBuilder v5_14;
        Object v4_16;
        Object v3_21;
        Object v4_1;
        Object v3_6;
        StringBuilder v5_1;
        Object v4_4;
        int v8_1;
        String v1_1;
        Object v3_12;
        String v2_5;
        String v1_3 = v6_0.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                com.yunke.util.j.c("AutoTaskQueueService", "----checkTikTok----");
                v6_0.a = this;
                v1_1 = p19;
                v6_0.b = p19;
                v3_6 = p20;
                v6_0.c = p20;
                v6_0.f = 1;
                if (this.s(2000, v6_0) != v2_2) {
                    v11_1 = this;
                    v6_0.a = v11_1;
                    v6_0.b = v1_1;
                    v6_0.c = v3_6;
                    v6_0.f = 2;
                    int v8_6 = com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.e("com.ss.android.ugc.aweme", "抖音", v3_6, v6_0);
                    if (v8_6 != v2_2) {
                        v8_1 = v1_1;
                        v1_3 = v8_6;
                        String v1_5 = ((Number) v1_3).intValue();
                        if ((v3_6 == null) || (v1_5 > 1)) {
                            v6_0.a = v11_1;
                            v6_0.b = v8_1;
                            v6_0.f = 3;
                            v1_3 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.O0(v1_5, v8_1, v6_0);
                            if (v1_3 != v2_2) {
                                v3_1 = v8_1;
                                v5_1 = v11_1;
                                if (!((Boolean) v1_3).booleanValue()) {
                                    v6_0.a = v5_1;
                                    v6_0.b = v3_1;
                                    v6_0.f = 4;
                                    if (v5_1.s(1000, v6_0) != v2_2) {
                                        int v8_7 = v3_1.getIndex();
                                        v6_0.a = v5_1;
                                        v6_0.b = v3_1;
                                        v6_0.f = 5;
                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("抖音", v8_7, v6_0) != v2_2) {
                                            v4_1 = v5_1;
                                            StringBuilder v5_4 = com.yunke.helper.UiApp.mContext;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "mContext");
                                            String v1_13 = com.yunke.helper.utils.AppUtils.a.i(v5_4);
                                            StringBuilder v5_6 = new StringBuilder();
                                            v5_6.append("appVersion:");
                                            v5_6.append(v1_13);
                                            com.yunke.util.j.c("AutoTaskQueueService", v5_6.toString());
                                            v6_0.a = v4_1;
                                            v6_0.b = v3_1;
                                            v6_0.f = 6;
                                            if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v6_0) != v2_2) {
                                                v6_0.a = v4_1;
                                                v6_0.b = v3_1;
                                                v6_0.f = 7;
                                                v14_0 = 1000;
                                                if (v4_1.s(1000, v6_0) != v2_2) {
                                                    String v1_21 = com.yunke.rpa.api.By.a.R0("我").v("我，按钮");
                                                    v6_0.a = v4_1;
                                                    v6_0.b = v3_1;
                                                    v6_0.f = 8;
                                                    v1_3 = v1_21.l0(v14_0, v6_0);
                                                    if (v1_3 != v2_2) {
                                                        v11_4 = v3_1;
                                                        Object v3_9 = v4_1;
                                                        String v1_22 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                        if (v1_22 == null) {
                                                            v1_23 = "AutoTaskQueueService";
                                                            v4_4 = v3_9;
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("检测弹窗中，请稍后");
                                                            v6_0.a = v4_4;
                                                            v6_0.b = v11_4;
                                                            v6_0.f = 10;
                                                            if (com.yunke.helper.script.util.TiktokScriptUtil.a.e(v6_0) != v2_2) {
                                                                v3_17 = v11_4;
                                                                v6_0.a = v4_4;
                                                                v6_0.b = v3_17;
                                                                v6_0.f = 11;
                                                                v5_14 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a.k(v6_0);
                                                                if (v5_14 != v2_2) {
                                                                    if (((Boolean) v5_14).booleanValue()) {
                                                                        com.yunke.util.j.c(v1_23, "----当前已经登录判断----");
                                                                        v6_0.a = v4_4;
                                                                        v6_0.b = v3_17;
                                                                        v6_0.f = 12;
                                                                        if (com.yunke.helper.script.util.TiktokScriptUtil.a.s(v6_0) != v2_2) {
                                                                            v6_0.a = v3_17;
                                                                            v6_0.b = 0;
                                                                            v6_0.f = 13;
                                                                            if (v4_4.s(2000, v6_0) != v2_2) {
                                                                                Object v4_10 = com.yunke.rpa.api.By.a.q("TextView").v("我，按钮");
                                                                                v6_0.a = v3_17;
                                                                                v6_0.f = 14;
                                                                                v4_11 = v4_10.l0(v14_0, v6_0);
                                                                                if (v4_11 != v2_2) {
                                                                                    v4_12 = ((com.yunke.rpa.uni.UiObject) v4_11);
                                                                                    if (v4_12 != null) {
                                                                                        Object v10_1 = v3_17;
                                                                                        Object v3_20 = v4_12;
                                                                                        if (v3_20 == null) {
                                                                                        } else {
                                                                                            v6_0.a = v10_1;
                                                                                            v6_0.f = 16;
                                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_20, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                                                v3_21 = v10_1;
                                                                                                com.yunke.util.j.c(v1_23, "---11---22--33");
                                                                                                v6_0.a = v3_21;
                                                                                                v6_0.f = 17;
                                                                                                if (com.yunke.helper.script.CheckAppInfoScriptSuspend.a.s(2000, v6_0) != v2_2) {
                                                                                                    v6_0.a = v3_21;
                                                                                                    v6_0.f = 18;
                                                                                                    if (com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a.p(v6_0) != v2_2) {
                                                                                                        Object v10_2 = v3_21;
                                                                                                        Object v3_26 = com.yunke.rpa.api.By.a.q("TextView").r0("抖音号");
                                                                                                        v6_0.a = v10_2;
                                                                                                        v6_0.f = 19;
                                                                                                        v3_18 = com.yunke.rpa.uni.BySelector.m0(v3_26, 0, v6_0, 1, 0);
                                                                                                        if (v3_18 != v2_2) {
                                                                                                            v2_5 = v10_2;
                                                                                                            Object v3_27 = ((com.yunke.rpa.uni.UiObject) v3_18);
                                                                                                            if ((v3_27 == null) || (android.text.TextUtils.isEmpty(v3_27.getText()))) {
                                                                                                            } else {
                                                                                                                Object v4_29 = v3_27.getText();
                                                                                                                StringBuilder v5_28 = new StringBuilder();
                                                                                                                v5_28.append("----获取到的抖音号----：");
                                                                                                                v5_28.append(v4_29);
                                                                                                                com.yunke.util.j.c(v1_23, v5_28.toString());
                                                                                                                String v1_27 = String.valueOf(v3_27.getText()).substring(4);
                                                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_27, "this as java.lang.String).substring(startIndex)");
                                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_5.getAccount(), v1_27)) {
                                                                                                                    return "2";
                                                                                                                } else {
                                                                                                                    return "1";
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            return v2_2;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return v2_2;
                                                                                                    }
                                                                                                } else {
                                                                                                    return v2_2;
                                                                                                }
                                                                                            } else {
                                                                                                return v2_2;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        Object v4_15 = com.yunke.rpa.api.By.a.R0("我").v("我，按钮");
                                                                                        v6_0.a = v3_17;
                                                                                        v6_0.f = 15;
                                                                                        v4_16 = v4_15.l0(v14_0, v6_0);
                                                                                        if (v4_16 != v2_2) {
                                                                                            v4_12 = ((com.yunke.rpa.uni.UiObject) v4_16);
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        com.yunke.util.j.c(v1_23, "----当前没有登录----");
                                                                        return "未登录";
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            v6_0.a = v3_9;
                                                            v6_0.b = v11_4;
                                                            v6_0.f = 9;
                                                            v1_23 = "AutoTaskQueueService";
                                                            if (com.yunke.rpa.uni.UiObject.B(v1_22, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                v3_12 = v11_4;
                                                                v4_4 = v3_9;
                                                                v11_4 = v3_12;
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return "重新获取";
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return "1";
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_6 = v6_0.c;
                int v8_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v11_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = v8_3;
                break;
            case 2:
                v3_6 = v6_0.c;
                v8_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v11_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v5_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 4:
                v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v5_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 5:
                v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 6:
                v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 7:
                v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v14_0 = 1000;
                break;
            case 8:
                v3_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v14_0 = 1000;
                break;
            case 9:
                v3_12 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_4 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_23 = "AutoTaskQueueService";
                v14_0 = 1000;
                break;
            case 10:
                v3_17 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_4 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_23 = "AutoTaskQueueService";
                v14_0 = 1000;
                break;
            case 11:
                v3_17 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_4 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_14 = v1_3;
                v1_23 = "AutoTaskQueueService";
                v14_0 = 1000;
                break;
            case 12:
                v3_17 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_4 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_23 = "AutoTaskQueueService";
                v14_0 = 1000;
                break;
            case 13:
                v3_17 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_23 = "AutoTaskQueueService";
                v14_0 = 1000;
                break;
            case 14:
                v3_17 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v4_11 = v1_3;
                v1_23 = "AutoTaskQueueService";
                v14_0 = 1000;
                break;
            case 15:
                v3_17 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v4_16 = v1_3;
                v1_23 = "AutoTaskQueueService";
                break;
            case 16:
                v3_21 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_23 = "AutoTaskQueueService";
                break;
            case 17:
                v3_21 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_23 = "AutoTaskQueueService";
                break;
            case 18:
                v3_21 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_23 = "AutoTaskQueueService";
                break;
            case 19:
                v2_5 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v3_18 = v1_3;
                v1_23 = "AutoTaskQueueService";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.c(v1_23, "----nullnullnull----");
        return "";
    }

    public final Object j(com.yunke.repository.db.table.AppInstanceModel p24, boolean p25, kotlin.coroutines.Continuation p26)
    {
        Object v2_1;
        if (!(p26 instanceof com.yunke.helper.script.CheckAppInfoScriptSuspend$g)) {
            v2_1 = new com.yunke.helper.script.CheckAppInfoScriptSuspend$g(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$g) p26);
            Object v3_18 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$g) p26).f;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.CheckAppInfoScriptSuspend$g) p26).f = (v3_18 - -2147483648);
            }
        }
        com.yunke.helper.script.CheckAppInfoScriptSuspend$g v6 = v2_1;
        Object v3_5;
        int v7_5;
        int v5_3;
        Object v2_5;
        Object v3_6;
        String v1_1;
        int v7_6;
        Object v3_3;
        int v5_0;
        int v8_1;
        Object v3_0;
        String v1_2 = v6.d;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v15 = "";
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6.a = this;
                v1_1 = p24;
                v6.b = p24;
                v3_0 = p25;
                v6.c = p25;
                v6.f = 1;
                if (this.s(2000, v6) != v2_2) {
                    v8_1 = this;
                    v6.a = v8_1;
                    v6.b = v1_1;
                    v6.c = v3_0;
                    v6.f = 2;
                    int v7_4 = com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.e("com.zhiliaoapp.musically", "TikTok", v3_0, v6);
                    if (v7_4 != v2_2) {
                        v7_5 = v1_1;
                        v1_2 = v7_4;
                        String v1_4 = ((Number) v1_2).intValue();
                        if ((v3_0 == null) || (v1_4 > 1)) {
                            v6.a = v8_1;
                            v6.b = v7_5;
                            v6.f = 3;
                            v1_2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.O0(v1_4, v7_5, v6);
                            if (v1_2 != v2_2) {
                                v3_3 = v7_5;
                                v7_6 = v8_1;
                                if (!((Boolean) v1_2).booleanValue()) {
                                    com.yunke.util.j.c("AutoTaskQueueService", "----checkTikTok----");
                                    int v8_2 = v3_3.getIndex();
                                    v6.a = v7_6;
                                    v6.b = v3_3;
                                    v6.f = 4;
                                    if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("TikTok", v8_2, v6) != v2_2) {
                                        v5_0 = v7_6;
                                        int v7_7 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_7, "mContext");
                                        String v1_11 = com.yunke.helper.utils.AppUtils.a.e(v7_7);
                                        int v7_9 = new StringBuilder();
                                        v7_9.append("appVersion:");
                                        v7_9.append(v1_11);
                                        com.yunke.util.j.c("AutoTaskQueueService", v7_9.toString());
                                        v6.a = v5_0;
                                        v6.b = v3_3;
                                        v6.f = 5;
                                        if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v6) != v2_2) {
                                            v6.a = v5_0;
                                            v6.b = v3_3;
                                            v6.f = 6;
                                            if (v5_0.s(1000, v6) != v2_2) {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("检测弹窗中，请稍后");
                                                v6.a = v5_0;
                                                v6.b = v3_3;
                                                v6.f = 7;
                                                if (com.yunke.helper.script.util.TiktokScriptUtil.a.e(v6) != v2_2) {
                                                    v6.a = v5_0;
                                                    v6.b = v3_3;
                                                    v6.f = 8;
                                                    v1_2 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a.k(v6);
                                                    if (v1_2 != v2_2) {
                                                        if (((Boolean) v1_2).booleanValue()) {
                                                            com.yunke.util.j.c("AutoTaskQueueService", "----当前已经登录判断----");
                                                            v6.a = v5_0;
                                                            v6.b = v3_3;
                                                            v6.f = 9;
                                                            if (com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.A(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.a, 0, v6, 1, 0) != v2_2) {
                                                                v6.a = v5_0;
                                                                v6.b = v3_3;
                                                                v6.f = 10;
                                                                if (v5_0.s(2000, v6) != v2_2) {
                                                                    int v7_20 = kotlin.collections.CollectionsKt.listOf(new String[] {"Profile", "主页"}));
                                                                    v6.a = v5_0;
                                                                    v6.b = v3_3;
                                                                    v6.f = 11;
                                                                    v1_2 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.a.g(v7_20, "android.widget.FrameLayout", v6);
                                                                    if (v1_2 != v2_2) {
                                                                        String v1_30 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                        v6.a = v3_3;
                                                                        v6.b = v1_30;
                                                                        v6.f = 12;
                                                                        if (v5_0.s(1000, v6) != v2_2) {
                                                                            v5_3 = v3_3;
                                                                            v3_5 = v1_30;
                                                                            v6.a = v5_3;
                                                                            v6.b = v3_5;
                                                                            v6.f = 13;
                                                                            v1_2 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a.j(v6);
                                                                            if (v1_2 != v2_2) {
                                                                                Object v12_1 = v5_3;
                                                                                if (((Boolean) v1_2).booleanValue()) {
                                                                                    if (v3_5 == null) {
                                                                                    } else {
                                                                                        v6.a = v12_1;
                                                                                        v6.b = 0;
                                                                                        v6.f = 14;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_5, 0, 0, v6, 2, 0) != v2_2) {
                                                                                            v3_6 = v12_1;
                                                                                            com.yunke.util.j.c("AutoTaskQueueService", "---11---22--33");
                                                                                            v6.a = v3_6;
                                                                                            v6.f = 15;
                                                                                            if (com.yunke.helper.script.CheckAppInfoScriptSuspend.a.s(2000, v6) != v2_2) {
                                                                                                v6.a = v3_6;
                                                                                                v6.f = 16;
                                                                                                if (com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a.p(v6) != v2_2) {
                                                                                                    String v1_43 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("@");
                                                                                                    v6.a = v3_6;
                                                                                                    v6.f = 17;
                                                                                                    v1_2 = v1_43.l0(200, v6);
                                                                                                    if (v1_2 != v2_2) {
                                                                                                        v2_5 = v3_6;
                                                                                                        Object v3_11;
                                                                                                        String v1_44 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                                        if (v1_44 == null) {
                                                                                                            v3_11 = "";
                                                                                                        } else {
                                                                                                            Object v3_8 = v1_44.getText();
                                                                                                            if (v3_8 == null) {
                                                                                                            } else {
                                                                                                                Object v3_9 = v3_8.toString();
                                                                                                                if (v3_9 == null) {
                                                                                                                } else {
                                                                                                                    v3_11 = kotlin.text.StringsKt.trim(v3_9).toString();
                                                                                                                    if (v3_11 == null) {
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        if ((v1_44 == null) || (android.text.TextUtils.isEmpty(v3_11))) {
                                                                                                        } else {
                                                                                                            String v1_48 = new StringBuilder();
                                                                                                            v1_48.append("----获取到的抖音号----：");
                                                                                                            v1_48.append(v3_11);
                                                                                                            com.yunke.util.j.c("AutoTaskQueueService", v1_48.toString());
                                                                                                            String v1_52 = ((String) kotlin.collections.CollectionsKt.lastOrNull(kotlin.text.StringsKt.split$default(v3_11, new String[] {"@"}), 0, 0, 6, 0)));
                                                                                                            if (v1_52 != null) {
                                                                                                                String v1_53 = v1_52.toString();
                                                                                                                if (v1_53 != null) {
                                                                                                                    v15 = v1_53;
                                                                                                                }
                                                                                                            }
                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_5.getAccount(), v15)) {
                                                                                                                return "2";
                                                                                                            } else {
                                                                                                                return "1";
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        return v2_2;
                                                                                                    }
                                                                                                } else {
                                                                                                    return v2_2;
                                                                                                }
                                                                                            } else {
                                                                                                return v2_2;
                                                                                            }
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                                                                                    return "";
                                                                                }
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                                                            return "未登录";
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return "重新获取";
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return "1";
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_0 = v6.c;
                int v7_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v8_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = v7_1;
                break;
            case 2:
                v3_0 = v6.c;
                v7_5 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v8_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v7_6 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 4:
                v3_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v5_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 5:
                v3_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v5_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 6:
                v3_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v5_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 7:
                v3_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v5_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 8:
                v3_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v5_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 9:
                v3_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v5_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 10:
                v3_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v5_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 11:
                v3_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v5_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 12:
                v3_5 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v5_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 13:
                v3_5 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v5_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 14:
                v3_6 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 15:
                v3_6 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 16:
                v3_6 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 17:
                v2_5 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.c("AutoTaskQueueService", "----nullnullnull----");
        return "";
    }

    public final Object l(com.yunke.repository.db.table.AppInstanceModel p22, boolean p23, kotlin.coroutines.Continuation p24)
    {
        long v2_1;
        if (!(p24 instanceof com.yunke.helper.script.CheckAppInfoScriptSuspend$h)) {
            v2_1 = new com.yunke.helper.script.CheckAppInfoScriptSuspend$h(this, p24);
        } else {
            v2_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$h) p24);
            int v3_66 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$h) p24).i;
            if ((v3_66 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.CheckAppInfoScriptSuspend$h) p24).i = (v3_66 - -2147483648);
            }
        }
        StringBuilder v6_0 = v2_1;
        boolean v1_28;
        int v3_49;
        long v11_0;
        int v4_26;
        int v3_14;
        int v15_0;
        long v11_1;
        boolean v22_1;
        int v3_16;
        int v3_34;
        android.graphics.Rect v24_1;
        int v3_1;
        int v12_1;
        int v4_14;
        long v7_0;
        int v3_38;
        boolean v1_37;
        int v3_0;
        boolean v1_1;
        int v3_22;
        int v9_1;
        String v14_0;
        long v7_2;
        int v3_11;
        boolean v1_3;
        int v3_6;
        long v2_5;
        String v14_2;
        int v8_1;
        boolean v1_4;
        int v4_1;
        Object v5_1;
        int v3_26;
        boolean v1_5;
        int v4_2;
        int v9_5;
        int v3_44;
        long v2_8;
        String v14_5;
        int v4_23;
        Object v5_23;
        int v4_6;
        boolean v1_2 = v6_0.g;
        long v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6_0.a = this;
                v1_5 = p22;
                v6_0.b = p22;
                v3_22 = p23;
                v6_0.d = p23;
                v6_0.i = 1;
                if (this.s(2000, v6_0) != v2_2) {
                    v5_1 = this;
                    v6_0.a = v5_1;
                    v6_0.b = v1_5;
                    v6_0.d = v3_22;
                    v6_0.i = 2;
                    String v14_9 = com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.e("com.tencent.wework", "企业微信", v3_22, v6_0);
                    if (v14_9 != v2_2) {
                        v14_5 = v1_5;
                        v1_2 = v14_9;
                        boolean v1_7 = ((Number) v1_2).intValue();
                        if ((v3_22 == 0) || (v1_7 > 1)) {
                            v6_0.a = v5_1;
                            v6_0.b = v14_5;
                            v6_0.i = 3;
                            v1_2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.O0(v1_7, v14_5, v6_0);
                            if (v1_2 != v2_2) {
                                v3_16 = v14_5;
                                v14_2 = v5_1;
                                if (!((Boolean) v1_2).booleanValue()) {
                                    v6_0.a = v14_2;
                                    v6_0.b = v3_16;
                                    v6_0.i = 4;
                                    if (v14_2.s(2000, v6_0) != v2_2) {
                                        Object v5_5 = v3_16.getIndex();
                                        v6_0.a = v14_2;
                                        v6_0.b = v3_16;
                                        v6_0.i = 5;
                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("企业微信", v5_5, v6_0) != v2_2) {
                                            v4_14 = v14_2;
                                            v6_0.a = v4_14;
                                            v6_0.b = v3_16;
                                            v6_0.i = 6;
                                            if (v4_14.s(2000, v6_0) != v2_2) {
                                                v6_0.a = v4_14;
                                                v6_0.b = v3_16;
                                                v6_0.i = 7;
                                                v1_2 = com.yunke.helper.script.util.WeworkScriptUtil.a.Q(v6_0);
                                                if (v1_2 != v2_2) {
                                                    v14_0 = v3_16;
                                                    v15_0 = v4_14;
                                                    if (((Boolean) v1_2).booleanValue()) {
                                                        v6_0.a = v15_0;
                                                        v6_0.b = v14_0;
                                                        v6_0.i = 8;
                                                        v24_1 = "";
                                                        v11_0 = 2000;
                                                        v1_4 = 0;
                                                        v3_14 = com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v6_0, 3, 0);
                                                        if (v3_14 != v2_2) {
                                                            if (((Boolean) v3_14).booleanValue()) {
                                                                v6_0.a = v15_0;
                                                                v6_0.b = v14_0;
                                                                v6_0.i = 9;
                                                                long v7_5 = v6_0;
                                                                v22_1 = v1_4;
                                                                v1_3 = "TextView";
                                                                v3_11 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "我", 0, v7_5, 2, 0);
                                                                v6_0 = v7_5;
                                                                if (v3_11 != v2_2) {
                                                                    int v3_31 = ((com.yunke.rpa.uni.UiObject) v3_11);
                                                                    if (v3_31 != 0) {
                                                                        v6_0.a = v15_0;
                                                                        v6_0.b = v14_0;
                                                                        v6_0.i = 20;
                                                                        long v7_6 = v6_0;
                                                                        v6_0 = v7_6;
                                                                        if (com.yunke.rpa.uni.UiObject.C(v3_31, 0, 1, 0, v7_6, 4, 0) != v2_2) {
                                                                            v3_34 = v14_0;
                                                                            v4_23 = v15_0;
                                                                            v6_0.a = v3_34;
                                                                            v6_0.b = 0;
                                                                            v6_0.i = 21;
                                                                            if (v4_23.s(v11_0, v6_0) != v2_2) {
                                                                                v9_5 = v3_34;
                                                                                int v3_37 = com.yunke.rpa.api.By.a.q(v1_3).n0("对外名片");
                                                                                v6_0.a = v9_5;
                                                                                v6_0.i = 22;
                                                                                v3_38 = com.yunke.rpa.uni.BySelector.m0(v3_37, 0, v6_0, 1, 0);
                                                                                if (v3_38 != v2_2) {
                                                                                    int v3_39 = ((com.yunke.rpa.uni.UiObject) v3_38);
                                                                                    if (v3_39 == 0) {
                                                                                    } else {
                                                                                        v11_1 = v3_39.l();
                                                                                        int v3_43 = com.yunke.rpa.api.By.a.q("ImageView").h((com.blankj.utilcode.util.g1.i() / 2), v22_1, com.blankj.utilcode.util.g1.i(), v11_1.top).w0(1);
                                                                                        v6_0.a = v9_5;
                                                                                        v6_0.b = v11_1;
                                                                                        v6_0.i = 23;
                                                                                        v3_44 = com.yunke.rpa.uni.BySelector.m0(v3_43, 0, v6_0, 1, 0);
                                                                                        if (v3_44 != v2_2) {
                                                                                            int v3_45 = ((com.yunke.rpa.uni.UiObject) v3_44);
                                                                                            if (v3_45 == 0) {
                                                                                            } else {
                                                                                                v12_1 = v3_45.l();
                                                                                                int v3_48 = com.yunke.rpa.api.By.a.q(v1_3).h(0, (v12_1.top - 100), v12_1.left, v12_1.centerX());
                                                                                                v6_0.a = v9_5;
                                                                                                v6_0.b = v11_1;
                                                                                                v6_0.c = v12_1;
                                                                                                v6_0.i = 24;
                                                                                                v3_49 = com.yunke.rpa.uni.BySelector.m0(v3_48, 0, v6_0, 1, 0);
                                                                                                if (v3_49 != v2_2) {
                                                                                                    v4_26 = v11_1;
                                                                                                    long v11_2;
                                                                                                    int v3_50 = ((com.yunke.rpa.uni.UiObject) v3_49);
                                                                                                    if (v3_50 == 0) {
                                                                                                        v11_2 = v24_1;
                                                                                                    } else {
                                                                                                        long v7_14 = v3_50.getText();
                                                                                                        int v8_11 = new StringBuilder();
                                                                                                        v8_11.append("--uiRemark--");
                                                                                                        v8_11.append(v7_14);
                                                                                                        com.yunke.util.LogUtils.a.c(v8_11.toString());
                                                                                                        v11_2 = String.valueOf(v3_50.getText());
                                                                                                    }
                                                                                                    int v3_56 = com.yunke.rpa.api.By.a.q(v1_3).h(0, v12_1.bottom, v12_1.left, v4_26.top);
                                                                                                    v6_0.a = v9_5;
                                                                                                    v6_0.b = v11_2;
                                                                                                    v6_0.c = 0;
                                                                                                    v6_0.i = 25;
                                                                                                    v1_2 = com.yunke.rpa.uni.BySelector.m0(v3_56, 0, v6_0, 1, 0);
                                                                                                    if (v1_2 != v2_2) {
                                                                                                        v3_26 = v9_5;
                                                                                                        v2_5 = v11_2;
                                                                                                        int v12_2;
                                                                                                        boolean v1_23 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                                        if (!v1_23) {
                                                                                                            v12_2 = v24_1;
                                                                                                        } else {
                                                                                                            Object v5_17 = v1_23.getText();
                                                                                                            StringBuilder v6_3 = new StringBuilder();
                                                                                                            v6_3.append("--uiname--");
                                                                                                            v6_3.append(v5_17);
                                                                                                            com.yunke.util.LogUtils.a.c(v6_3.toString());
                                                                                                            v12_2 = String.valueOf(v1_23.getText());
                                                                                                        }
                                                                                                        boolean v1_25 = v3_26.getAccount();
                                                                                                        int v3_59 = new StringBuilder();
                                                                                                        v3_59.append(v2_5);
                                                                                                        v3_59.append(v12_2);
                                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_25, v3_59.toString())) {
                                                                                                            return "2";
                                                                                                        } else {
                                                                                                            return "1";
                                                                                                        }
                                                                                                    } else {
                                                                                                        return v2_2;
                                                                                                    }
                                                                                                } else {
                                                                                                    return v2_2;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        v6_0.a = v15_0;
                                                                        v6_0.b = v14_0;
                                                                        v6_0.i = 10;
                                                                        long v7_18 = v6_0;
                                                                        v1_2 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "消息", 0, v7_18, 2, 0);
                                                                        v6_0 = v7_18;
                                                                        if (v1_2 != v2_2) {
                                                                            int v3_62 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                            if (v3_62 == 0) {
                                                                                v1_28 = 0;
                                                                                if (v1_28) {
                                                                                    v6_0.a = v15_0;
                                                                                    v6_0.b = v14_0;
                                                                                    v6_0.i = 12;
                                                                                    if (v15_0.s(1500, v6_0) != v2_2) {
                                                                                        v3_0 = v14_0;
                                                                                        v4_1 = v15_0;
                                                                                        boolean v1_35 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                                                                                        v6_0.a = v4_1;
                                                                                        v6_0.b = v3_0;
                                                                                        v6_0.i = 13;
                                                                                        v1_2 = v1_35.l0(v11_0, v6_0);
                                                                                        if (v1_2 != v2_2) {
                                                                                            boolean v1_36 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                            if (!v1_36) {
                                                                                                v1_37 = 0;
                                                                                                if (v1_37) {
                                                                                                    v6_0.a = v4_1;
                                                                                                    v6_0.b = v3_0;
                                                                                                    v1_1 = 0;
                                                                                                    v6_0.c = 0;
                                                                                                    v6_0.i = 15;
                                                                                                    v7_0 = 3000;
                                                                                                    if (v4_1.s(3000, v6_0) != v2_2) {
                                                                                                        v6_0.a = v3_0;
                                                                                                        v6_0.b = v1_1;
                                                                                                        v6_0.i = 16;
                                                                                                        if (v4_1.s(v7_0, v6_0) != v2_2) {
                                                                                                            boolean v1_42 = com.yunke.rpa.api.By.a.R0("高级功能").w0(1);
                                                                                                            v6_0.a = v3_0;
                                                                                                            v6_0.i = 17;
                                                                                                            v1_2 = v1_42.l0(5000, v6_0);
                                                                                                            if (v1_2 != v2_2) {
                                                                                                                if (((com.yunke.rpa.uni.UiObject) v1_2) != null) {
                                                                                                                    v6_0.a = v3_0;
                                                                                                                    v6_0.i = 19;
                                                                                                                    v1_2 = com.yunke.helper.script.util.WeworkScriptUtil.a.D(v6_0);
                                                                                                                    if (v1_2 != v2_2) {
                                                                                                                        v2_8 = v3_0;
                                                                                                                        boolean v1_49 = ((kotlin.Pair) v1_2);
                                                                                                                        if (!v1_49) {
                                                                                                                        } else {
                                                                                                                            int v12_3;
                                                                                                                            int v3_68 = ((com.yunke.rpa.uni.UiObject) v1_49.component1());
                                                                                                                            boolean v1_51 = ((com.yunke.rpa.uni.UiObject) v1_49.component2());
                                                                                                                            com.yunke.rpa.api.By.a.f();
                                                                                                                            long v2_9 = v2_8.getAccount();
                                                                                                                            if (!v1_51) {
                                                                                                                                v12_3 = v24_1;
                                                                                                                            } else {
                                                                                                                                boolean v1_52 = v1_51.Q0();
                                                                                                                                if (v1_52) {
                                                                                                                                    v12_3 = v1_52;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            boolean v1_53 = v3_68.Q0();
                                                                                                                            int v3_71 = new StringBuilder();
                                                                                                                            v3_71.append(v12_3);
                                                                                                                            v3_71.append(v1_53);
                                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_9, v3_71.toString())) {
                                                                                                                                return "2";
                                                                                                                            } else {
                                                                                                                                return "1";
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return v2_2;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    boolean v1_46 = com.yunke.rpa.api.By.a.R0("设置").w0(1);
                                                                                                                    v6_0.a = v3_0;
                                                                                                                    v6_0.i = 18;
                                                                                                                    v1_2 = v1_46.l0(5000, v6_0);
                                                                                                                    if (v1_2 != v2_2) {
                                                                                                                        if (((com.yunke.rpa.uni.UiObject) v1_2) != null) {
                                                                                                                        } else {
                                                                                                                            return v24_1;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return v2_2;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                return v2_2;
                                                                                                            }
                                                                                                        } else {
                                                                                                            return v2_2;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return v2_2;
                                                                                                    }
                                                                                                } else {
                                                                                                    return v24_1;
                                                                                                }
                                                                                            } else {
                                                                                                v5_23 = v22_1;
                                                                                                v7_2 = v1_36;
                                                                                                v8_1 = v3_0;
                                                                                                v9_1 = v4_1;
                                                                                                v4_2 = 1;
                                                                                                if (v5_23 >= v4_2) {
                                                                                                    v1_37 = kotlin.Unit.INSTANCE;
                                                                                                    v3_0 = v8_1;
                                                                                                    v4_1 = v9_1;
                                                                                                } else {
                                                                                                    com.yunke.helper.accessibility.n.v1(v7_2, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v22_1));
                                                                                                    v6_0.a = v9_1;
                                                                                                    v6_0.b = v8_1;
                                                                                                    v6_0.c = v7_2;
                                                                                                    v6_0.e = v4_2;
                                                                                                    v6_0.f = v5_23;
                                                                                                    v6_0.i = 14;
                                                                                                    if (com.yunke.helper.script.CheckAppInfoScriptSuspend.a.s(800, v6_0) != v2_2) {
                                                                                                        v3_1 = v5_23;
                                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "横向滚动");
                                                                                                        v5_23 = (v3_1 + 1);
                                                                                                    } else {
                                                                                                        return v2_2;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    } else {
                                                                                        return v2_2;
                                                                                    }
                                                                                } else {
                                                                                    return v24_1;
                                                                                }
                                                                            } else {
                                                                                v6_0.a = v15_0;
                                                                                v6_0.b = v14_0;
                                                                                v6_0.i = 11;
                                                                                long v7_19 = v6_0;
                                                                                v6_0 = v7_19;
                                                                                if (com.yunke.rpa.uni.UiObject.C(v3_62, 0, 1, 0, v7_19, 4, 0) != v2_2) {
                                                                                    v3_6 = v14_0;
                                                                                    v4_6 = v15_0;
                                                                                    v1_28 = kotlin.Unit.INSTANCE;
                                                                                    v14_0 = v3_6;
                                                                                    v15_0 = v4_6;
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                return v24_1;
                                                            }
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                                                        return "未登录";
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return "重新获取";
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return "1";
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_22 = v6_0.d;
                Object v5_3 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                String v14_7 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_5 = v5_3;
                v5_1 = v14_7;
                break;
            case 2:
                v3_22 = v6_0.d;
                v14_5 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v5_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_16 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v14_2 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 4:
                v3_16 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v14_2 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 5:
                v3_16 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_14 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 6:
                v3_16 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_14 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 7:
                v3_16 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_14 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 8:
                int v3_13 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                int v4_12 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = v3_13;
                v24_1 = "";
                v3_14 = v1_2;
                v15_0 = v4_12;
                v11_0 = 2000;
                v1_4 = 0;
                break;
            case 9:
                int v3_10 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                int v4_10 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = v3_10;
                v24_1 = "";
                v22_1 = 0;
                v3_11 = v1_2;
                v15_0 = v4_10;
                v11_0 = 2000;
                v1_3 = "TextView";
                break;
            case 10:
                int v3_8 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                int v4_8 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_0 = v3_8;
                v15_0 = v4_8;
                v24_1 = "";
                v22_1 = 0;
                v11_0 = 2000;
                break;
            case 11:
                v3_6 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_6 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = "";
                v22_1 = 0;
                v11_0 = 2000;
                break;
            case 12:
                v3_0 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = "";
                v22_1 = 0;
                v11_0 = 2000;
                break;
            case 13:
                v3_0 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = "";
                v22_1 = 0;
                break;
            case 14:
                v3_1 = v6_0.f;
                v4_2 = v6_0.e;
                v7_2 = ((com.yunke.rpa.uni.UiObject) v6_0.c);
                v8_1 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v9_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = "";
                v22_1 = 0;
                break;
            case 15:
                v3_0 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = "";
                v1_1 = 0;
                v7_0 = 3000;
                break;
            case 16:
                v3_0 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = "";
                break;
            case 17:
                v3_0 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = "";
                break;
            case 18:
                v3_0 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = "";
                break;
            case 19:
                v2_8 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = "";
                break;
            case 20:
                v3_34 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.b);
                v4_23 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_3 = "TextView";
                v24_1 = "";
                v22_1 = 0;
                v11_0 = 2000;
                break;
            case 21:
                v3_34 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_3 = "TextView";
                v24_1 = "";
                v22_1 = 0;
                break;
            case 22:
                int v3_65 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v3_38 = v1_2;
                v1_3 = "TextView";
                v9_5 = v3_65;
                v24_1 = "";
                v22_1 = 0;
                break;
            case 23:
                int v3_57 = ((android.graphics.Rect) v6_0.b);
                int v4_42 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_1 = v3_57;
                v24_1 = "";
                v3_44 = v1_2;
                v1_3 = "TextView";
                v9_5 = v4_42;
                break;
            case 24:
                int v3_32 = ((android.graphics.Rect) v6_0.c);
                v4_26 = ((android.graphics.Rect) v6_0.b);
                long v7_9 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = "";
                v12_1 = v3_32;
                v3_49 = v1_2;
                v1_3 = "TextView";
                v9_5 = v7_9;
                break;
            case 25:
                v2_5 = ((String) v6_0.b);
                v3_26 = ((com.yunke.repository.db.table.AppInstanceModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = "";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v24_1;
    }

    public final Object n(com.yunke.repository.db.table.AppInstanceModel p18, boolean p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.CheckAppInfoScriptSuspend$i)) {
            v2_1 = new com.yunke.helper.script.CheckAppInfoScriptSuspend$i(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$i) p20);
            com.yunke.repository.db.table.AppInstanceModel v3_27 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$i) p20).f;
            if ((v3_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.CheckAppInfoScriptSuspend$i) p20).f = (v3_27 - -2147483648);
            }
        }
        com.yunke.helper.script.CheckAppInfoScriptSuspend$i v6 = v2_1;
        com.yunke.repository.db.table.AppInstanceModel v3_8;
        StringBuilder v4_0;
        String v2_4;
        com.yunke.repository.db.table.AppInstanceModel v12_0;
        com.yunke.repository.db.table.AppInstanceModel v3_28;
        com.yunke.helper.script.CheckAppInfoScriptSuspend v13_0;
        com.yunke.repository.db.table.AppInstanceModel v3_11;
        com.yunke.repository.db.table.AppInstanceModel v3_2;
        com.yunke.repository.db.table.AppInstanceModel v12_2;
        String v1_1 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                String v1_38 = p18.getAccount();
                com.yunke.repository.db.table.AppInstanceModel v3_30 = new StringBuilder();
                v3_30.append("----model-----");
                v3_30.append(v1_38);
                com.yunke.util.j.c("AutoTaskQueueService", v3_30.toString());
                v6.a = this;
                v6.b = p18;
                v3_28 = p19;
                v6.c = p19;
                v6.f = 1;
                if (this.s(2000, v6) != v2_2) {
                    v13_0 = this;
                    v12_2 = p18;
                    v6.a = v13_0;
                    v6.b = v12_2;
                    v6.c = v3_28;
                    v6.f = 2;
                    v1_1 = com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.e("com.tencent.mm", "微信", v3_28, v6);
                    if (v1_1 != v2_2) {
                        String v1_3 = ((Number) v1_1).intValue();
                        if ((v3_28 == null) || (v1_3 > 1)) {
                            v6.a = v13_0;
                            v6.b = v12_2;
                            v6.f = 3;
                            v1_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.O0(v1_3, v12_2, v6);
                            if (v1_1 != v2_2) {
                                v3_2 = v12_2;
                                if (!((Boolean) v1_1).booleanValue()) {
                                    String v5_1 = v3_2.getIndex();
                                    v6.a = v13_0;
                                    v6.b = v3_2;
                                    v6.f = 4;
                                    if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("微信", v5_1, v6) != v2_2) {
                                        v4_0 = v13_0;
                                        v6.a = v4_0;
                                        v6.b = v3_2;
                                        v6.f = 5;
                                        if (v4_0.s(2000, v6) != v2_2) {
                                            v6.a = v4_0;
                                            v6.b = v3_2;
                                            v6.f = 6;
                                            v1_1 = com.yunke.helper.script.util.WechatScriptUtil.a.a0(v6);
                                            if (v1_1 != v2_2) {
                                                if (((Boolean) v1_1).booleanValue()) {
                                                    v6.a = v3_2;
                                                    v6.b = 0;
                                                    v6.f = 7;
                                                    if (v4_0.s(1000, v6) != v2_2) {
                                                        String v1_16 = v3_2;
                                                        com.yunke.rpa.api.By.a.F0();
                                                        com.yunke.util.j.c("AutoTaskQueueService", "----准备返回首页---");
                                                        StringBuilder v4_1 = v1_16.getIndex();
                                                        v6.a = v1_16;
                                                        v6.f = 8;
                                                        com.yunke.repository.db.table.AppInstanceModel v3_7 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v4_1, 0, v6, 2, 0);
                                                        if (v3_7 != v2_2) {
                                                            v3_8 = v1_16;
                                                            v1_1 = v3_7;
                                                            if (((Boolean) v1_1).booleanValue()) {
                                                                com.yunke.util.j.c("AutoTaskQueueService", "----当前已经到达首页-----");
                                                                String v1_20 = com.blankj.utilcode.util.g1.i();
                                                                StringBuilder v4_2 = com.blankj.utilcode.util.g1.g();
                                                                String v1_21 = com.yunke.rpa.api.By.a.R0("我").m("TextView").h((v1_20 - (v1_20 / 4)), (v4_2 + -300), v1_20, v4_2);
                                                                v6.a = v3_8;
                                                                v6.f = 9;
                                                                v1_1 = v1_21.l0(1000, v6);
                                                                if (v1_1 != v2_2) {
                                                                    v12_0 = v3_8;
                                                                    com.yunke.repository.db.table.AppInstanceModel v3_10 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                    if (v3_10 == null) {
                                                                        String v1_24 = com.yunke.rpa.api.By.a;
                                                                        v1_24.F0();
                                                                        String v1_26 = v1_24.q("TextView").r0("微信号");
                                                                        v6.a = v12_0;
                                                                        v6.f = 11;
                                                                        v1_1 = v1_26.l0(1000, v6);
                                                                        if (v1_1 != v2_2) {
                                                                            v2_4 = v12_0;
                                                                            String v1_27 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                            if ((v1_27 == null) || (android.text.TextUtils.isEmpty(v1_27.getText()))) {
                                                                                com.yunke.util.j.c("AutoTaskQueueService", "----最终返回空字符串");
                                                                                return "";
                                                                            } else {
                                                                                com.yunke.repository.db.table.AppInstanceModel v3_16 = v1_27.Q0();
                                                                                StringBuilder v4_7 = new StringBuilder();
                                                                                v4_7.append("----微信号：");
                                                                                v4_7.append(v3_16);
                                                                                com.yunke.util.j.c("AutoTaskQueueService", v4_7.toString());
                                                                                String v1_31 = String.valueOf(v1_27.getText()).substring(4);
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_31, "this as java.lang.String).substring(startIndex)");
                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_4.getAccount(), v1_31)) {
                                                                                    return "2";
                                                                                } else {
                                                                                    return "1";
                                                                                }
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        v6.a = v12_0;
                                                                        v6.f = 10;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_10, 0, 0, v6, 3, 0) != v2_2) {
                                                                            v3_11 = v12_0;
                                                                            v12_0 = v3_11;
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                return "";
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    return "未登录";
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return "重新获取";
                                }
                            } else {
                            }
                        } else {
                            return "1";
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                v3_28 = v6.c;
                v12_2 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v13_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                v3_28 = v6.c;
                v12_2 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v13_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v3_2 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                String v5_12 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_0 = v5_12;
                break;
            case 4:
                v3_2 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v4_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v3_2 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v4_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v3_2 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v4_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                v3_2 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v3_8 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                v3_8 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                v3_11 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v2_4 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object p(com.yunke.repository.db.table.AppInstanceModel p18, boolean p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.CheckAppInfoScriptSuspend$j)) {
            v2_1 = new com.yunke.helper.script.CheckAppInfoScriptSuspend$j(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$j) p20);
            String v3_7 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$j) p20).f;
            if ((v3_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.CheckAppInfoScriptSuspend$j) p20).f = (v3_7 - -2147483648);
            }
        }
        int v6_2;
        String v1_44;
        String v2_3;
        StringBuilder v4_1;
        long v9_1;
        int v8_0;
        int v13_0;
        StringBuilder v4_17;
        String v1_1 = v2_1.d;
        String v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v2_1.a = this;
                v1_44 = p18;
                v2_1.b = p18;
                v4_17 = p19;
                v2_1.c = p19;
                v2_1.f = 1;
                if (this.s(2000, v2_1) != v3_1) {
                    v13_0 = this;
                    v2_1.a = v13_0;
                    v2_1.b = v1_44;
                    v2_1.c = v4_17;
                    v2_1.f = 2;
                    int v6_1 = com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.e("com.xingin.xhs", "小红书", v4_17, v2_1);
                    if (v6_1 != v3_1) {
                        v6_2 = v1_44;
                        v1_1 = v6_1;
                        String v1_3 = ((Number) v1_1).intValue();
                        if ((v4_17 == null) || (v1_3 > 1)) {
                            v2_1.a = v13_0;
                            v2_1.b = v6_2;
                            v2_1.f = 3;
                            v1_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.O0(v1_3, v6_2, v2_1);
                            if (v1_1 != v3_1) {
                                v4_1 = v6_2;
                                v9_1 = v13_0;
                                if (!((Boolean) v1_1).booleanValue()) {
                                    v2_1.a = v9_1;
                                    v2_1.b = v4_1;
                                    v2_1.f = 4;
                                    if (v9_1.s(1000, v2_1) != v3_1) {
                                        int v6_3 = v4_1.getIndex();
                                        v2_1.a = v9_1;
                                        v2_1.b = v4_1;
                                        v2_1.f = 5;
                                        if (com.yunke.helper.script.util.MultipleAccountSelectionSuspendUtil.a.c("小红书", v6_3, v2_1) != v3_1) {
                                            v8_0 = v9_1;
                                            v2_1.a = v8_0;
                                            v2_1.b = v4_1;
                                            v2_1.f = 6;
                                            if (v8_0.s(2000, v2_1) != v3_1) {
                                                v2_1.a = v8_0;
                                                v2_1.b = v4_1;
                                                v2_1.f = 7;
                                                if (com.yunke.helper.script.util.XhsScriptUtil.a.b(v2_1) != v3_1) {
                                                    v2_1.a = v8_0;
                                                    v2_1.b = v4_1;
                                                    v2_1.f = 8;
                                                    v1_1 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a.l(v2_1);
                                                    if (v1_1 != v3_1) {
                                                        if (((Boolean) v1_1).booleanValue()) {
                                                            v2_1.a = v8_0;
                                                            v2_1.b = v4_1;
                                                            v2_1.f = 9;
                                                            v1_1 = com.yunke.helper.script.util.XhsScriptUtil.a.h(v2_1);
                                                            if (v1_1 != v3_1) {
                                                                if (((Boolean) v1_1).booleanValue()) {
                                                                    v2_1.a = v8_0;
                                                                    v2_1.b = v4_1;
                                                                    v2_1.f = 10;
                                                                    v1_1 = com.yunke.helper.script.util.XhsScriptUtil.a.n(v2_1);
                                                                    if (v1_1 != v3_1) {
                                                                        if (((Boolean) v1_1).booleanValue()) {
                                                                            v2_1.a = v4_1;
                                                                            v2_1.b = 0;
                                                                            v2_1.f = 11;
                                                                            if (v8_0.s(1000, v2_1) != v3_1) {
                                                                                v2_1.a = v4_1;
                                                                                v2_1.f = 12;
                                                                                v1_1 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a.l(v2_1);
                                                                                if (v1_1 != v3_1) {
                                                                                    if (((Boolean) v1_1).booleanValue()) {
                                                                                        v2_1.a = v4_1;
                                                                                        v2_1.f = 13;
                                                                                        if (com.yunke.helper.script.XHSGetMineWorksDetailsScript.a.w(v2_1) != v3_1) {
                                                                                            String v1_33 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号");
                                                                                            v2_1.a = v4_1;
                                                                                            v2_1.f = 14;
                                                                                            v1_1 = v1_33.l0(1000, v2_1);
                                                                                            if (v1_1 != v3_1) {
                                                                                                v2_3 = v4_1;
                                                                                                String v1_34 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                                                if ((v1_34 == null) || (android.text.TextUtils.isEmpty(v1_34.getText()))) {
                                                                                                    return "";
                                                                                                } else {
                                                                                                    String v3_4 = v1_34.Q0();
                                                                                                    StringBuilder v4_4 = new StringBuilder();
                                                                                                    v4_4.append("----微信号：");
                                                                                                    v4_4.append(v3_4);
                                                                                                    com.yunke.util.j.c("AutoTaskQueueService", v4_4.toString());
                                                                                                    String v1_37 = String.valueOf(v1_34.getText()).substring(5);
                                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_37, "this as java.lang.String).substring(startIndex)");
                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getAccount(), v1_37)) {
                                                                                                        return "2";
                                                                                                    } else {
                                                                                                        return "1";
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                                                                                        return "";
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            return "";
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    return "";
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                                                            return "未登录";
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return "重新获取";
                                }
                            } else {
                            }
                        } else {
                            return "1";
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                v4_17 = v2_1.c;
                int v6_11 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v13_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_44 = v6_11;
                break;
            case 2:
                v4_17 = v2_1.c;
                v6_2 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v13_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v4_1 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v9_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v4_1 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v9_1 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v4_1 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v8_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v4_1 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v8_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                v4_1 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v8_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v4_1 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v8_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                v4_1 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v8_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                v4_1 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.b);
                v8_0 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v4_1 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 12:
                v4_1 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 13:
                v4_1 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 14:
                v2_3 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    public final Object r(com.yunke.repository.db.table.AppInstanceModel p2, android.content.Context p3, kotlin.coroutines.Continuation p4)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2.getCategoryName(), "小红书")) {
            com.yunke.helper.script.util.MultipleAccountSelectionUtil v3_6 = p2.getCategoryName();
            String v0_0 = "com.tencent.mm";
            switch (v3_6.hashCode()) {
                case -1789876998:
                    if (v3_6.equals("TikTok")) {
                        v0_0 = "com.zhiliaoapp.musically";
                    } else {
                    }
                    break;
                case 779763:
                    v3_6.equals("微信");
                    break;
                case 786368:
                    if (v3_6.equals("快手")) {
                        v0_0 = "com.smile.gifmaker";
                    } else {
                    }
                    break;
                case 821277:
                    if (v3_6.equals("抖音")) {
                        v0_0 = "com.ss.android.ugc.aweme";
                    } else {
                    }
                    break;
                case 622516972:
                    if (v3_6.equals("企业微信")) {
                        v0_0 = "com.tencent.wework";
                    } else {
                    }
                    break;
                default:
            }
            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.i(v0_0, p2.getCategoryName(), p2.getIndex());
            return kotlin.Unit.INSTANCE;
        } else {
            com.yunke.helper.script.util.XhsScriptUtil.a.j(p3);
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object s(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.CheckAppInfoScriptSuspend$k v0_2;
        if (!(p7 instanceof com.yunke.helper.script.CheckAppInfoScriptSuspend$k)) {
            v0_2 = new com.yunke.helper.script.CheckAppInfoScriptSuspend$k(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$k) p7);
            Object v1_2 = ((com.yunke.helper.script.CheckAppInfoScriptSuspend$k) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.CheckAppInfoScriptSuspend$k) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(p5, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }
}
