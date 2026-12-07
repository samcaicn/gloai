package com.yunke.helper.script.util;
public final class KSScriptUtil {
    public static final com.yunke.helper.script.util.KSScriptUtil a = None;
    public static final String b = "com.smile.gifmaker";
    public static final int c;

    static KSScriptUtil()
    {
        com.yunke.helper.script.util.KSScriptUtil.a = new com.yunke.helper.script.util.KSScriptUtil();
        return;
    }

    private KSScriptUtil()
    {
        return;
    }

    public final void a()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        if (v0_0.S0("想要打开").m("TextView").P(100) != null) {
            String v1_11 = v0_0.R0("允许").m("Button").P(50);
            if (v1_11 != null) {
                com.yunke.util.j.d("-----允许");
                com.yunke.rpa.uni.UiObject.u(v1_11, 0, 0, 2, 0);
                v0_0.P0(2000);
            }
            String v1_15 = v0_0.R0("始终打开").P(50);
            if (v1_15 != null) {
                com.yunke.util.j.d("-----始终打开");
                com.yunke.rpa.uni.UiObject.u(v1_15, 0, 0, 2, 0);
                v0_0.P0(2000);
            }
            com.yunke.rpa.uni.UiObject v13_1 = v0_0.R0("打开").P(50);
            if (v13_1 != null) {
                com.yunke.util.j.d("-----打开");
                com.yunke.rpa.uni.UiObject.u(v13_1, 0, 0, 2, 0);
                v0_0.P0(2000);
            }
            com.yunke.rpa.uni.UiObject v13_3 = v0_0.R0("以后再说").P(50);
            if (v13_3 != null) {
                com.yunke.util.j.d("-----以后再说");
                com.yunke.rpa.uni.UiObject.u(v13_3, 0, 0, 2, 0);
                v0_0.P0(2000);
            }
            String v1_20 = v0_0.S0("打开").m("Button").P(50);
            if (v1_20 != null) {
                com.yunke.util.j.d("-----始终打开");
                com.yunke.rpa.uni.UiObject.s0(v1_20, 0, 0, 2, 0);
                v0_0.P0(2000);
            }
        }
        String v1_22 = v0_0.R0("以后再说").P(50);
        if (v1_22 != null) {
            com.yunke.util.j.d("-----以后再说");
            com.yunke.rpa.uni.UiObject.u(v1_22, 0, 0, 2, 0);
            v0_0.P0(2000);
        }
        String v1_25 = v0_0.R0("始终允许").P(50);
        if (v1_25 != null) {
            com.yunke.util.j.d("-----始终允许");
            com.yunke.rpa.uni.UiObject.u(v1_25, 0, 0, 2, 0);
            v0_0.P0(2000);
        }
        String v1_29 = v0_0.R0("关闭").P(50);
        if (v1_29 != null) {
            com.yunke.util.j.d("-----关闭");
            com.yunke.rpa.uni.UiObject.u(v1_29, 0, 0, 2, 0);
            v0_0.P0(2000);
        }
        if (v0_0.R0("朋友推荐").P(50) != null) {
            com.yunke.util.j.d("-----朋友推荐");
            com.yunke.rpa.api.By.h(v0_0, 0, 0, 2, 0);
        }
        String v1_5 = v0_0.R0("取消").P(250);
        if (v1_5 != null) {
            com.yunke.util.j.d("-----取消");
            com.yunke.rpa.uni.UiObject.u(v1_5, 0, 0, 2, 0);
        }
        com.yunke.rpa.uni.UiObject v0_2 = v0_0.R0("忽略").P(250);
        if (v0_2 != null) {
            com.yunke.util.j.d("-----忽略");
            com.yunke.rpa.uni.UiObject.u(v0_2, 0, 0, 2, 0);
        }
        return;
    }

    public final Object b(kotlin.coroutines.Continuation p17)
    {
        String v1_1;
        if (!(p17 instanceof com.yunke.helper.script.util.KSScriptUtil$a)) {
            v1_1 = new com.yunke.helper.script.util.KSScriptUtil$a(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.util.KSScriptUtil$a) p17);
            com.yunke.helper.script.util.KSScriptUtil v2_2 = ((com.yunke.helper.script.util.KSScriptUtil$a) p17).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.KSScriptUtil$a) p17).c = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.KSScriptUtil$a v6 = v1_1;
        Object v3_34;
        Object v3_21;
        Object v3_44;
        kotlin.Unit v0_23;
        int v13_4;
        Object v3_40;
        Object v3_27;
        Object v3_15;
        kotlin.Unit v0_1 = v6.a;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                kotlin.Unit v0_30 = com.yunke.rpa.api.By.a.S0("想要打开").m("TextView");
                v6.c = 1;
                v0_1 = v0_30.l0(100, v6);
                if (v0_1 != v1_2) {
                    if (((com.yunke.rpa.uni.UiObject) v0_1) == null) {
                        v0_23 = 0;
                        v13_4 = 0;
                        Object v3_14 = com.yunke.rpa.api.By.a.R0("以后再说");
                        v6.c = 13;
                        v3_15 = v3_14.l0(50, v6);
                        if (v3_15 != v1_2) {
                            Object v3_16 = ((com.yunke.rpa.uni.UiObject) v3_15);
                            if (v3_16 == null) {
                                Object v3_20 = com.yunke.rpa.api.By.a.R0("始终允许");
                                v6.c = 15;
                                v3_21 = v3_20.l0(50, v6);
                                if (v3_21 != v1_2) {
                                    Object v3_22 = ((com.yunke.rpa.uni.UiObject) v3_21);
                                    if (v3_22 == null) {
                                        Object v3_26 = com.yunke.rpa.api.By.a.R0("关闭");
                                        v6.c = 17;
                                        v3_27 = v3_26.l0(50, v6);
                                        if (v3_27 != v1_2) {
                                            Object v3_28 = ((com.yunke.rpa.uni.UiObject) v3_27);
                                            if (v3_28 == null) {
                                                Object v3_33 = com.yunke.rpa.api.By.a.R0("朋友推荐");
                                                v6.c = 19;
                                                v3_34 = v3_33.l0(50, v6);
                                                if (v3_34 != v1_2) {
                                                    if (((com.yunke.rpa.uni.UiObject) v3_34) != null) {
                                                        com.yunke.util.j.d("-----朋友推荐");
                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v0_23, v0_23, 2, v13_4);
                                                    }
                                                    Object v3_39 = com.yunke.rpa.api.By.a.R0("取消");
                                                    v6.c = 20;
                                                    v3_40 = v3_39.l0(250, v6);
                                                    if (v3_40 != v1_2) {
                                                        Object v3_41 = ((com.yunke.rpa.uni.UiObject) v3_40);
                                                        if (v3_41 != null) {
                                                            com.yunke.util.j.d("-----取消");
                                                            com.yunke.rpa.uni.UiObject.u(v3_41, v0_23, v0_23, 2, v13_4);
                                                        }
                                                        Object v3_43 = com.yunke.rpa.api.By.a.R0("忽略");
                                                        v6.c = 21;
                                                        v3_44 = v3_43.l0(250, v6);
                                                        if (v3_44 != v1_2) {
                                                            Object v3_45 = ((com.yunke.rpa.uni.UiObject) v3_44);
                                                            if (v3_45 != null) {
                                                                com.yunke.util.j.d("-----忽略");
                                                                com.yunke.rpa.uni.UiObject.u(v3_45, v0_23, v0_23, 2, v13_4);
                                                            }
                                                            return kotlin.Unit.INSTANCE;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.util.j.d("-----关闭");
                                                com.yunke.rpa.uni.UiObject.u(v3_28, v0_23, v0_23, 2, v13_4);
                                                v6.c = 18;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.d("-----始终允许");
                                        com.yunke.rpa.uni.UiObject.u(v3_22, v0_23, v0_23, 2, v13_4);
                                        v6.c = 16;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.util.j.d("-----以后再说");
                                com.yunke.rpa.uni.UiObject.u(v3_16, v0_23, v0_23, 2, v13_4);
                                v6.c = 14;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        kotlin.Unit v0_34 = com.yunke.rpa.api.By.a.R0("允许").m("Button");
                        v6.c = 2;
                        v0_1 = v0_34.l0(50, v6);
                        if (v0_1 != v1_2) {
                            kotlin.Unit v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                            if (v0_2 == null) {
                                kotlin.Unit v0_6 = com.yunke.rpa.api.By.a.R0("始终打开");
                                v6.c = 4;
                                v0_1 = v0_6.l0(50, v6);
                                if (v0_1 != v1_2) {
                                    kotlin.Unit v0_7 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                    if (v0_7 == null) {
                                        kotlin.Unit v0_11 = com.yunke.rpa.api.By.a.R0("打开");
                                        v6.c = 6;
                                        v0_1 = v0_11.l0(50, v6);
                                        if (v0_1 != v1_2) {
                                            kotlin.Unit v0_12 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                            if (v0_12 == null) {
                                                kotlin.Unit v0_16 = com.yunke.rpa.api.By.a.R0("以后再说");
                                                v6.c = 8;
                                                v0_1 = v0_16.l0(50, v6);
                                                if (v0_1 != v1_2) {
                                                    kotlin.Unit v0_17 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                    if (v0_17 == null) {
                                                        kotlin.Unit v0_22 = com.yunke.rpa.api.By.a.S0("打开").m("Button");
                                                        v6.c = 10;
                                                        v0_1 = v0_22.l0(50, v6);
                                                        if (v0_1 != v1_2) {
                                                            Object v3_8 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                            if (v3_8 == null) {
                                                            } else {
                                                                com.yunke.util.j.d("-----始终打开");
                                                                v6.c = 11;
                                                                v0_23 = 0;
                                                                v13_4 = 0;
                                                                if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6, 2, 0) != v1_2) {
                                                                    v6.c = 12;
                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        com.yunke.util.j.d("-----以后再说");
                                                        com.yunke.rpa.uni.UiObject.u(v0_17, 0, 0, 2, 0);
                                                        v6.c = 9;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.util.j.d("-----打开");
                                                com.yunke.rpa.uni.UiObject.u(v0_12, 0, 0, 2, 0);
                                                v6.c = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.d("-----始终打开");
                                        com.yunke.rpa.uni.UiObject.u(v0_7, 0, 0, 2, 0);
                                        v6.c = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.util.j.d("-----允许");
                                com.yunke.rpa.uni.UiObject.u(v0_2, 0, 0, 2, 0);
                                v6.c = 3;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_23 = 0;
                v13_4 = 0;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_15 = v0_1;
                v0_23 = 0;
                v13_4 = 0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_23 = 0;
                v13_4 = 0;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_21 = v0_1;
                v0_23 = 0;
                v13_4 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_23 = 0;
                v13_4 = 0;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_27 = v0_1;
                v0_23 = 0;
                v13_4 = 0;
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_23 = 0;
                v13_4 = 0;
                break;
            case 19:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_34 = v0_1;
                v0_23 = 0;
                v13_4 = 0;
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_40 = v0_1;
                v0_23 = 0;
                v13_4 = 0;
                break;
            case 21:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_44 = v0_1;
                v0_23 = 0;
                v13_4 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    public final boolean c()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        if (com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").r0("快手号"), 0, 1, 0) == null) {
            com.yunke.rpa.uni.UiObject v2_3 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("手机号登录"), 0, 1, 0);
            com.yunke.rpa.uni.UiObject v7_3 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("微信登录"), 0, 1, 0);
            int v0_3 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("其他登录方式"), 0, 1, 0);
            if ((v2_3 != null) || ((v7_3 != null) || (v0_3 != 0))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public final Object d(kotlin.coroutines.Continuation p13)
    {
        com.yunke.rpa.uni.UiObject v0_6;
        if (!(p13 instanceof com.yunke.helper.script.util.KSScriptUtil$b)) {
            v0_6 = new com.yunke.helper.script.util.KSScriptUtil$b(this, p13);
        } else {
            v0_6 = ((com.yunke.helper.script.util.KSScriptUtil$b) p13);
            com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.helper.script.util.KSScriptUtil$b) p13).e;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.KSScriptUtil$b) p13).e = (v1_6 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v1_2;
        com.yunke.rpa.uni.UiObject v0_3;
        com.yunke.rpa.uni.UiObject v8_1;
        com.yunke.helper.script.util.KSScriptUtil$b v4 = v0_6;
        Boolean v13_5 = v4.c;
        com.yunke.rpa.uni.UiObject v0_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_3 = v4.e;
        int v11 = 1;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(v13_5);
            com.yunke.rpa.uni.UiObject v1_5 = com.yunke.rpa.api.By.a.q("TextView").r0("快手号");
            v4.e = 1;
            v13_5 = com.yunke.rpa.uni.BySelector.m0(v1_5, 0, v4, 1, 0);
            if (v13_5 != v0_4) {
                if (((com.yunke.rpa.uni.UiObject) v13_5) == null) {
                    com.yunke.rpa.uni.UiObject v1_8 = com.yunke.rpa.api.By.a.q("TextView").n0("手机号登录");
                    v4.e = 2;
                    v13_5 = com.yunke.rpa.uni.BySelector.m0(v1_8, 0, v4, 1, 0);
                    if (v13_5 != v0_4) {
                        Boolean v13_12 = ((com.yunke.rpa.uni.UiObject) v13_5);
                        com.yunke.rpa.uni.UiObject v1_11 = com.yunke.rpa.api.By.a.q("TextView").n0("微信登录");
                        v4.a = v13_12;
                        v4.e = 3;
                        com.yunke.rpa.uni.UiObject v1_12 = com.yunke.rpa.uni.BySelector.m0(v1_11, 0, v4, 1, 0);
                        if (v1_12 != v0_4) {
                            v8_1 = v13_12;
                            v13_5 = v1_12;
                            Boolean v13_13 = ((com.yunke.rpa.uni.UiObject) v13_5);
                            com.yunke.rpa.uni.UiObject v1_17 = com.yunke.rpa.api.By.a.q("TextView").n0("其他登录方式");
                            v4.a = v8_1;
                            v4.b = v13_13;
                            v4.e = 4;
                            com.yunke.rpa.uni.UiObject v1_18 = com.yunke.rpa.uni.BySelector.m0(v1_17, 0, v4, 1, 0);
                            if (v1_18 != v0_4) {
                                v0_3 = v13_13;
                                v13_5 = v1_18;
                                v1_2 = v8_1;
                            } else {
                                return v0_4;
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v1_3 == 1) {
                kotlin.ResultKt.throwOnFailure(v13_5);
            } else {
                if (v1_3 == 2) {
                    kotlin.ResultKt.throwOnFailure(v13_5);
                } else {
                    if (v1_3 == 3) {
                        com.yunke.rpa.uni.UiObject v1_14 = ((com.yunke.rpa.uni.UiObject) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_5);
                        v8_1 = v1_14;
                    } else {
                        if (v1_3 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_3 = ((com.yunke.rpa.uni.UiObject) v4.b);
                            v1_2 = ((com.yunke.rpa.uni.UiObject) v4.a);
                            kotlin.ResultKt.throwOnFailure(v13_5);
                        }
                    }
                }
            }
        }
        if ((v1_2 != null) || ((v0_3 != null) || (((com.yunke.rpa.uni.UiObject) v13_5) != null))) {
            v11 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11);
    }

    public final boolean e()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = v0_0.q("android.widget.CheckedTextView").n0("首页").w0(1).P(10);
        String v6_2 = v0_0.q("android.widget.CheckedTextView").n0("精选").P(10);
        if ((v2_0 == null) && (v6_2 == null)) {
            return 0;
        } else {
            com.yunke.rpa.uni.UiObject v2_4 = v0_0.q("android.widget.CheckedTextView").n0("消息").P(10);
            com.yunke.rpa.uni.UiObject v0_3 = v0_0.q("android.widget.CheckedTextView").n0("我").P(10);
            if ((v2_4 == null) || (v0_3 == null)) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public final Object f(kotlin.coroutines.Continuation p14)
    {
        com.yunke.rpa.uni.UiObject v0_2;
        if (!(p14 instanceof com.yunke.helper.script.util.KSScriptUtil$c)) {
            v0_2 = new com.yunke.helper.script.util.KSScriptUtil$c(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.util.KSScriptUtil$c) p14);
            Object v1_2 = ((com.yunke.helper.script.util.KSScriptUtil$c) p14).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.KSScriptUtil$c) p14).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.BySelector v2_3;
        com.yunke.rpa.uni.UiObject v0_5;
        Boolean v14_3 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.d;
        int v3_0 = 0;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_3);
            Boolean v14_7 = com.yunke.rpa.api.By.a.q("android.widget.CheckedTextView").n0("首页").w0(1);
            v0_2.d = 1;
            v14_3 = v14_7.l0(10, v0_2);
            if (v14_3 != v1_1) {
                v2_3 = ((com.yunke.rpa.uni.UiObject) v14_3);
                Boolean v14_10 = com.yunke.rpa.api.By.a.q("android.widget.CheckedTextView").n0("精选");
                v0_2.a = v2_3;
                v0_2.d = 2;
                v14_3 = v14_10.l0(10, v0_2);
                if (v14_3 != v1_1) {
                    if ((v2_3 == null) && (((com.yunke.rpa.uni.UiObject) v14_3) == null)) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        Boolean v14_15 = com.yunke.rpa.api.By.a.q("android.widget.CheckedTextView").n0("消息");
                        v0_2.a = 0;
                        v0_2.d = 3;
                        v14_3 = v14_15.l0(10, v0_2);
                        if (v14_3 != v1_1) {
                            Boolean v14_16 = ((com.yunke.rpa.uni.UiObject) v14_3);
                            com.yunke.rpa.uni.BySelector v2_10 = com.yunke.rpa.api.By.a.q("android.widget.CheckedTextView").n0("我");
                            v0_2.a = v14_16;
                            v0_2.d = 4;
                            com.yunke.rpa.uni.UiObject v0_4 = v2_10.l0(10, v0_2);
                            if (v0_4 != v1_1) {
                                v0_5 = v14_16;
                                v14_3 = v0_4;
                            } else {
                                return v1_1;
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_3);
            } else {
                if (v2_0 == 2) {
                    v2_3 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v14_3);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v14_3);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_5 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v14_3);
                        }
                    }
                }
            }
        }
        if ((v0_5 != null) && (((com.yunke.rpa.uni.UiObject) v14_3) != null)) {
            v3_0 = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public final boolean g()
    {
        if (!this.e()) {
            int v3 = 0;
            while (v3 <= 15) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    if (!this.e()) {
                        com.yunke.util.LogUtils.a.c("---开始返回首页---");
                        com.yunke.helper.script.XhsExtensionGuestScript.a.k();
                        com.yunke.rpa.api.By.a.P0(2000);
                        v3++;
                    } else {
                        com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
            return 0;
        } else {
            com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
            return 1;
        }
    }

    public final Object h(kotlin.coroutines.Continuation p13)
    {
        String v0_2;
        if (!(p13 instanceof com.yunke.helper.script.util.KSScriptUtil$d)) {
            v0_2 = new com.yunke.helper.script.util.KSScriptUtil$d(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.util.KSScriptUtil$d) p13);
            Object v1_2 = ((com.yunke.helper.script.util.KSScriptUtil$d) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.util.KSScriptUtil$d) p13).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.KSScriptUtil v8_1;
        Boolean v2_1;
        Boolean v2_3;
        Object v13_5;
        Object v13_2 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Boolean v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_2);
            v0_2.a = this;
            v0_2.e = 1;
            v13_2 = this.f(v0_2);
            if (v13_2 != v1_1) {
                v2_1 = this;
                if (!((Boolean) v13_2).booleanValue()) {
                    v13_5 = 0;
                    if (v13_5 > 15) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        if (!com.yunke.helper.script.Script.a.h()) {
                            v0_2.a = v2_1;
                            v0_2.b = v13_5;
                            v0_2.e = 2;
                            com.yunke.helper.script.util.KSScriptUtil v8_6 = v2_1.f(v0_2);
                            if (v8_6 != v1_1) {
                                v2_3 = v13_5;
                                v13_2 = v8_6;
                                v8_1 = v2_1;
                                if (!((Boolean) v13_2).booleanValue()) {
                                    com.yunke.util.LogUtils.a.c("---开始返回首页---");
                                    com.yunke.helper.script.XhsExtensionGuestScript.a.k();
                                    v0_2.a = v8_1;
                                    v0_2.b = v2_3;
                                    v0_2.e = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                                    }
                                } else {
                                    com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    }
                } else {
                    com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.util.KSScriptUtil) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
            } else {
                if (v2_0 == 2) {
                    v2_3 = v0_2.b;
                    v8_1 = ((com.yunke.helper.script.util.KSScriptUtil) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_2);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_3 = v0_2.b;
                        v8_1 = ((com.yunke.helper.script.util.KSScriptUtil) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v13_2);
                        v13_5 = (v2_3 + 1);
                        v2_1 = v8_1;
                    }
                }
            }
        }
        return v1_1;
    }
}
