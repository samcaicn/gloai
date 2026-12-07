package com.yunke.helper.script.wechatTestDeadPowder;
public final class WechatTestDeadPowderNetMsg {
    public static final com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg a;
    private static java.util.List b;
    private static int c;
    private static int d;
    private static com.yunke.common.net.entity.TaskEntity e;
    private static com.yunke.repository.model.TiktokSendActionModel f;
    private static boolean g;
    private static int h;
    private static int i;
    private static int j;
    private static int k;
    public static final int l;

    static WechatTestDeadPowderNetMsg()
    {
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.a = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg();
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.b = new java.util.ArrayList();
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.l = 8;
        return;
    }

    private WechatTestDeadPowderNetMsg()
    {
        return;
    }

    static synthetic Object A(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, java.util.List p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.z(p1, p2, p3);
    }

    public static synthetic Object C(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.B(p1, p2, p3);
    }

    private final Object D(com.yunke.repository.db.table.AppInstanceModel p14, kotlin.coroutines.Continuation p15)
    {
        Boolean v14_7;
        if (!(p15 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$i)) {
            v14_7 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$i(this, p15);
        } else {
            v14_7 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$i) p15);
            Object v0_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$i) p15).h;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$i) p15).h = (v0_2 - -2147483648);
            }
        }
        Object v8_8;
        int v1_7;
        Object v7_0;
        String v15_6;
        com.yunke.repository.model.TiktokSendActionModel v6_1;
        Object v7_1;
        int v2_1;
        String v15_7;
        com.yunke.repository.model.TiktokSendActionModel v6_2;
        Object v8_10;
        int v1_0;
        Object v9_9;
        int v1_2;
        String v15_4 = v14_7.f;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v14_7.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_4);
                v14_7.a = this;
                v14_7.h = 1;
                if (this.y(v14_7) != v0_1) {
                    v1_7 = this;
                    v14_7.a = v1_7;
                    v14_7.h = 2;
                    v15_4 = v1_7.r(v14_7);
                    if (v15_4 != v0_1) {
                        if (!((Boolean) v15_4).booleanValue()) {
                            v14_7.a = v1_7;
                            v14_7.h = 3;
                            v15_4 = com.yunke.helper.script.util.WechatScriptUtil.a.O(v14_7);
                            if (v15_4 != v0_1) {
                                v15_6 = ((Number) v15_4).intValue();
                                if (v15_6 == null) {
                                    v15_6 = 1;
                                }
                                v6_1 = v1_7;
                                v7_0 = 0;
                                v1_0 = v15_6;
                                if (v7_0 >= v1_0) {
                                    v14_7.a = 0;
                                    v14_7.h = 13;
                                    v15_4 = v6_1.r(v14_7);
                                    if (v15_4 != v0_1) {
                                        if (!((Boolean) v15_4).booleanValue()) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.g ^ 1));
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                    }
                                } else {
                                    Object v8_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                    Object v9_0 = (v7_0 + 1);
                                    java.util.List v10_1 = new StringBuilder();
                                    v10_1.append("打开第");
                                    v10_1.append(v9_0);
                                    v10_1.append("个微信");
                                    v8_1.f(v10_1.toString());
                                    Object v8_2 = kotlinx.coroutines.Dispatchers.getMain();
                                    Object v9_4 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$j(v7_0, 0);
                                    v14_7.a = v6_1;
                                    v14_7.c = v15_6;
                                    v14_7.d = v7_0;
                                    v14_7.e = v1_0;
                                    v14_7.h = 4;
                                    if (kotlinx.coroutines.BuildersKt.withContext(v8_2, v9_4, v14_7) != v0_1) {
                                        v7_1 = v15_6;
                                        v15_7 = v1_0;
                                        v1_2 = v7_0;
                                        if (com.yunke.helper.script.util.WechatScriptUtil.a.Z()) {
                                            v14_7.a = v6_1;
                                            v14_7.c = v7_1;
                                            v14_7.d = v1_2;
                                            v14_7.e = v15_7;
                                            v14_7.h = 6;
                                            Object v8_7 = v6_1.r(v14_7);
                                            if (v8_7 != v0_1) {
                                                v1_0 = v15_7;
                                                v15_4 = v8_7;
                                                v8_8 = v6_1;
                                                v6_2 = v1_2;
                                                if (!((Boolean) v15_4).booleanValue()) {
                                                    if (com.yunke.helper.script.util.WechatScriptUtil.j0(com.yunke.helper.script.util.WechatScriptUtil.a, v6_2, 0, 2, 0)) {
                                                        v14_7.a = v8_8;
                                                        v14_7.c = v7_1;
                                                        v14_7.d = v6_2;
                                                        v14_7.e = v1_0;
                                                        v14_7.h = 7;
                                                        v15_4 = v8_8.r(v14_7);
                                                        if (v15_4 != v0_1) {
                                                            if (!((Boolean) v15_4).booleanValue()) {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                                v14_7.a = v8_8;
                                                                v14_7.c = v7_1;
                                                                v14_7.d = v6_2;
                                                                v14_7.e = v1_0;
                                                                v14_7.h = 8;
                                                                v15_4 = v8_8.F(v14_7);
                                                                if (v15_4 != v0_1) {
                                                                    if (((Boolean) v15_4).booleanValue()) {
                                                                        v14_7.a = v8_8;
                                                                        v14_7.c = v7_1;
                                                                        v14_7.d = v6_2;
                                                                        v14_7.e = v1_0;
                                                                        v14_7.h = 10;
                                                                        v15_4 = v8_8.r(v14_7);
                                                                        if (v15_4 != v0_1) {
                                                                            if (!((Boolean) v15_4).booleanValue()) {
                                                                                Object v9_6 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.f;
                                                                                if (v9_6 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                    v9_6 = 0;
                                                                                }
                                                                                Object v9_8 = v9_6.getId();
                                                                                java.util.List v10_3 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.e;
                                                                                if (v10_3 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
                                                                                    v10_3 = 0;
                                                                                }
                                                                                java.util.List v10_5 = v10_3.getConditionContents();
                                                                                v14_7.a = v8_8;
                                                                                v14_7.b = v8_8;
                                                                                v14_7.c = v7_1;
                                                                                v14_7.d = v6_2;
                                                                                v14_7.e = v1_0;
                                                                                v14_7.h = 11;
                                                                                v15_4 = com.yunke.helper.script.util.WechatScriptUtil.a.P(v9_8, v10_5, v14_7);
                                                                                if (v15_4 != v0_1) {
                                                                                    v9_9 = v8_8;
                                                                                    String v15_27 = ((java.util.List) v15_4);
                                                                                    v14_7.a = v9_9;
                                                                                    v14_7.b = 0;
                                                                                    v14_7.c = v7_1;
                                                                                    v14_7.d = v6_2;
                                                                                    v14_7.e = v1_0;
                                                                                    v14_7.h = 12;
                                                                                    if (v8_8.z(v15_27, v6_2, v14_7) != v0_1) {
                                                                                        v8_10 = v9_9;
                                                                                        v15_6 = v7_1;
                                                                                        v7_0 = (v6_2 + 1);
                                                                                        v6_1 = v8_10;
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        v14_7.a = v8_8;
                                                                        v14_7.c = v7_1;
                                                                        v14_7.d = v6_2;
                                                                        v14_7.e = v1_0;
                                                                        v14_7.h = 9;
                                                                        v15_4 = v8_8.F(v14_7);
                                                                        if (v15_4 != v0_1) {
                                                                            if (((Boolean) v15_4).booleanValue()) {
                                                                            } else {
                                                                                if (v6_2 != (v7_1 - 1)) {
                                                                                    v6_1 = v8_8;
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                }
                                                                            }
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                                                        if (v6_2 != (v7_1 - 1)) {
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.rpa.api.By.a.U();
                                            v14_7.a = v6_1;
                                            v14_7.c = v7_1;
                                            v14_7.d = v1_2;
                                            v14_7.h = 5;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v14_7) != v0_1) {
                                                v2_1 = v7_1;
                                                if (v1_2 != (v2_1 - 1)) {
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                v1_7 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 2:
                v1_7 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 3:
                v1_7 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 4:
                int v1_5 = v14_7.e;
                com.yunke.repository.model.TiktokSendActionModel v6_4 = v14_7.d;
                v7_1 = v14_7.c;
                Object v8_19 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                v15_7 = v1_5;
                v1_2 = v6_4;
                v6_1 = v8_19;
                break;
            case 5:
                v1_2 = v14_7.d;
                v2_1 = v14_7.c;
                v6_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 6:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_8 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 7:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_8 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 8:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_8 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 9:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_8 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 10:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_8 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 11:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_8 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.b);
                v9_9 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 12:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_10 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    static synthetic Object E(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.D(p1, p2);
    }

    private final Object F(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$k)) {
            v0_3 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$k(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$k) p5);
            Object v1_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$k) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$k) p5).c = (v1_2 - -2147483648);
            }
        }
        Boolean v5_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_3.c = 1;
            v5_1 = com.yunke.helper.script.util.WechatScriptUtil.a.K(v0_3);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        Boolean v5_5 = ((com.yunke.repository.model.TiktokSendActionModel) v5_1);
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.f = v5_5;
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v5_5 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((android.text.TextUtils.isEmpty(v5_5.getId()) ^ 1));
    }

    private final Object G(kotlin.coroutines.Continuation p25)
    {
        String v2_1;
        if (!(p25 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$l)) {
            v2_1 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$l(this, p25);
        } else {
            v2_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$l) p25);
            com.yunke.rpa.uni.UiObject v3_49 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$l) p25).d;
            if ((v3_49 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$l) p25).d = (v3_49 - -2147483648);
            }
        }
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$l v6 = v2_1;
        long v11_1;
        int v4_0;
        int v14_0;
        int v4_3;
        int v4_31;
        int v4_1;
        com.yunke.rpa.uni.UiObject v3_55;
        com.yunke.rpa.uni.UiObject v3_11;
        int v19;
        int v5_0;
        com.yunke.rpa.uni.UiObject v3_14;
        long v18_0;
        int v4_41;
        long v9_0;
        Integer v1_1;
        int v4_64;
        com.yunke.rpa.uni.UiObject v3_9;
        int v4_9;
        int v4_45;
        com.yunke.rpa.uni.UiObject v3_6;
        com.yunke.rpa.uni.UiObject v12_1;
        int v4_81;
        int v4_21;
        int v4_6;
        com.yunke.rpa.uni.UiObject v3_1;
        int v15_0;
        int v4_4;
        int v4_7;
        int v4_2;
        int v4_83;
        int v17_0;
        Integer v1_4 = v6.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在转账检测中");
                Integer v1_17 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").w("更多功能按钮").w0(1);
                v6.a = this;
                v6.d = 1;
                v1_4 = v1_17.l0(1500, v6);
                if (v1_4 != v2_2) {
                    v4_7 = this;
                    Integer v1_18 = ((com.yunke.rpa.uni.UiObject) v1_4);
                    if (v1_18 == null) {
                        v17_0 = 2;
                        v14_0 = "我知道了";
                        v19 = "选择付款方式";
                        v1_1 = "android.widget.TextView";
                        v18_0 = "返回";
                        v9_0 = 1000;
                        v3_14 = v4_7;
                        v4_9 = 0;
                        if (v4_9 != 0) {
                            v6.a = v3_14;
                            v6.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(v9_0, v6) != v2_2) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "更多功能按钮");
                                v15_0 = 1;
                                int v4_19 = com.yunke.rpa.api.By.a.q(v1_1).n0("转账").w0(1);
                                v6.a = v3_14;
                                v6.d = 4;
                                v4_6 = v4_19.l0(v9_0, v6);
                                if (v4_6 != v2_2) {
                                    int v4_20 = ((com.yunke.rpa.uni.UiObject) v4_6);
                                    if (v4_20 == 0) {
                                        v4_21 = 0;
                                        if (v4_21 != 0) {
                                            v6.a = v3_14;
                                            v6.d = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(v9_0, v6) != v2_2) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "转账");
                                                int v4_29 = com.yunke.rpa.api.By.a.z("¥编辑框").w0(v15_0);
                                                v6.a = v3_14;
                                                v6.d = 7;
                                                v4_4 = v4_29.l0(v9_0, v6);
                                                if (v4_4 != v2_2) {
                                                    int v4_30 = ((com.yunke.rpa.uni.UiObject) v4_4);
                                                    if (v4_30 == 0) {
                                                        v4_31 = 0;
                                                        if (v4_31 != 0) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "¥编辑框");
                                                            int v4_40 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("转账").w0(v15_0);
                                                            v6.a = v3_14;
                                                            v6.d = 10;
                                                            v4_3 = v4_40.l0(v9_0, v6);
                                                            if (v4_3 != v2_2) {
                                                                v12_1 = v3_14;
                                                                com.yunke.rpa.uni.UiObject v3_34 = ((com.yunke.rpa.uni.UiObject) v4_3);
                                                                if (v3_34 == null) {
                                                                    v4_41 = 0;
                                                                    if (v4_41 != 0) {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "转账");
                                                                        v6.a = v12_1;
                                                                        v6.d = 14;
                                                                        if (kotlinx.coroutines.DelayKt.delay(5000, v6) != v2_2) {
                                                                            v3_1 = v12_1;
                                                                            v6.a = v3_1;
                                                                            v6.d = 15;
                                                                            v4_2 = v3_1.r(v6);
                                                                            if (v4_2 != v2_2) {
                                                                                if (!((Boolean) v4_2).booleanValue()) {
                                                                                    int v4_53 = com.yunke.rpa.api.By.a.V0("根据国家相关法律法规，你需要进一步完善个人基本信息，以正常使用微信支付相关功能").w0(v15_0);
                                                                                    v6.a = v3_1;
                                                                                    v6.d = 16;
                                                                                    v4_1 = v4_53.l0(2000, v6);
                                                                                    if (v4_1 != v2_2) {
                                                                                        if (((com.yunke.rpa.uni.UiObject) v4_1) == null) {
                                                                                            v5_0 = v19;
                                                                                            int v4_58 = com.yunke.rpa.api.By.a.q(v1_1).n0(v5_0).w0(v15_0);
                                                                                            v6.a = v3_1;
                                                                                            v6.d = 19;
                                                                                            v4_0 = v4_58.l0(3000, v6);
                                                                                            if (v4_0 != v2_2) {
                                                                                                if (((com.yunke.rpa.uni.UiObject) v4_0) == null) {
                                                                                                    int v4_63 = com.yunke.rpa.api.By.a.q(v1_1).o0("的好友关系是否正常").w0(v15_0);
                                                                                                    v6.a = v3_1;
                                                                                                    v6.d = 20;
                                                                                                    v4_64 = v4_63.l0(v9_0, v6);
                                                                                                    if (v4_64 != v2_2) {
                                                                                                        if (((com.yunke.rpa.uni.UiObject) v4_64) == null) {
                                                                                                            Integer v1_22 = com.yunke.rpa.api.By.a.q(v1_1).o0("对方添加你为好友后才能发起转账").w0(v15_0);
                                                                                                            v6.a = v3_1;
                                                                                                            v6.d = 23;
                                                                                                            v1_4 = v1_22.l0(v9_0, v6);
                                                                                                            if (v1_4 != v2_2) {
                                                                                                                if (((com.yunke.rpa.uni.UiObject) v1_4) == null) {
                                                                                                                    v6.a = v3_1;
                                                                                                                    v6.d = 26;
                                                                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                                                                        Integer v1_29 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0(v14_0).w0(v15_0);
                                                                                                                        v6.a = v3_1;
                                                                                                                        v6.d = 27;
                                                                                                                        v1_4 = v1_29.l0(v9_0, v6);
                                                                                                                        if (v1_4 != v2_2) {
                                                                                                                            Integer v1_30 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                                                                                            if (v1_30 == null) {
                                                                                                                                Integer v1_33 = com.yunke.rpa.api.By.a.z("添加银行卡").w0(v15_0);
                                                                                                                                v6.a = v3_1;
                                                                                                                                v6.d = 29;
                                                                                                                                v1_4 = v1_33.l0(4000, v6);
                                                                                                                                if (v1_4 != v2_2) {
                                                                                                                                    if (((com.yunke.rpa.uni.UiObject) v1_4) == null) {
                                                                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "其它");
                                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                                                                                                    } else {
                                                                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未添加银行卡");
                                                                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未添加银行卡");
                                                                                                                                        v11_1 = v18_0;
                                                                                                                                        Integer v1_45 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0(v11_1).w0(v15_0);
                                                                                                                                        v6.a = v3_1;
                                                                                                                                        v6.d = 30;
                                                                                                                                        v1_4 = v1_45.l0(v9_0, v6);
                                                                                                                                        if (v1_4 != v2_2) {
                                                                                                                                            Integer v1_46 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                                                                                                            if (v1_46 == null) {
                                                                                                                                                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.g = v15_0;
                                                                                                                                                com.yunke.helper.script.Script.a.P(3);
                                                                                                                                                com.yunke.helper.task.data.z0.k("银行卡未绑定");
                                                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(-2);
                                                                                                                                            } else {
                                                                                                                                                v6.a = v3_1;
                                                                                                                                                v6.d = 31;
                                                                                                                                                if (com.yunke.rpa.uni.UiObject.B(v1_46, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v11_1);
                                                                                                                                                    com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.g = v15_0;
                                                                                                                                                    com.yunke.helper.script.Script.a.P(3);
                                                                                                                                                    com.yunke.helper.task.data.z0.k("银行卡未绑定");
                                                                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(-2);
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
                                                                                                                                v6.a = v3_1;
                                                                                                                                v6.d = 28;
                                                                                                                                if (com.yunke.rpa.uni.UiObject.B(v1_30, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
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
                                                                                                                    com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.c = (com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.c + v15_0);
                                                                                                                    Integer v1_61 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0(v14_0).w0(v15_0);
                                                                                                                    v3_55 = 0;
                                                                                                                    v6.a = 0;
                                                                                                                    v6.d = 24;
                                                                                                                    v1_4 = v1_61.l0(v9_0, v6);
                                                                                                                    if (v1_4 != v2_2) {
                                                                                                                        Integer v1_62 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                                                                                        if (v1_62 == null) {
                                                                                                                            v4_81 = v3_55;
                                                                                                                            if (v4_81 != 0) {
                                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v17_0);
                                                                                                                            } else {
                                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            v6.d = 25;
                                                                                                                            if (com.yunke.rpa.uni.UiObject.B(v1_62, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                                v4_81 = kotlin.Unit.INSTANCE;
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
                                                                                                            com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.d = (com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.d + v15_0);
                                                                                                            Integer v1_71 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0(v14_0).w0(v15_0);
                                                                                                            v6.a = 0;
                                                                                                            v6.d = 21;
                                                                                                            v1_4 = v1_71.l0(v9_0, v6);
                                                                                                            if (v1_4 != v2_2) {
                                                                                                                com.yunke.rpa.uni.UiObject v3_62 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                                                                                if (v3_62 == null) {
                                                                                                                    v4_83 = 0;
                                                                                                                    if (v4_83 != 0) {
                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v15_0);
                                                                                                                    } else {
                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    v6.d = 22;
                                                                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_62, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                        v4_83 = kotlin.Unit.INSTANCE;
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
                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v5_0);
                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                                                                                                }
                                                                                            } else {
                                                                                                return v2_2;
                                                                                            }
                                                                                        } else {
                                                                                            Integer v1_81 = com.yunke.rpa.api.By.a.V0("取消").w0(v15_0);
                                                                                            v6.a = 0;
                                                                                            v6.d = 17;
                                                                                            v1_4 = v1_81.l0(v9_0, v6);
                                                                                            if (v1_4 != v2_2) {
                                                                                                com.yunke.rpa.uni.UiObject v3_67 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                                                                if (v3_67 == null) {
                                                                                                } else {
                                                                                                    v6.d = 18;
                                                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_67, 0, 0, v6, 3, 0) != v2_2) {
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
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                                                                                }
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        com.yunke.rpa.uni.UiObject v3_40 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("转账").w0(v15_0);
                                                                        v6.a = v12_1;
                                                                        v6.d = 12;
                                                                        v3_9 = v3_40.l0(v9_0, v6);
                                                                        if (v3_9 != v2_2) {
                                                                            com.yunke.rpa.uni.UiObject v3_41 = ((com.yunke.rpa.uni.UiObject) v3_9);
                                                                            if (v3_41 == null) {
                                                                                v4_45 = 0;
                                                                                if (v4_45 != 0) {
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                                                }
                                                                            } else {
                                                                                v6.a = v12_1;
                                                                                v6.d = 13;
                                                                                if (com.yunke.rpa.uni.UiObject.B(v3_41, 0, 0, v6, 3, 0) != v2_2) {
                                                                                    v3_6 = v12_1;
                                                                                    v4_45 = kotlin.Unit.INSTANCE;
                                                                                    v12_1 = v3_6;
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    v6.a = v12_1;
                                                                    v6.d = 11;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_34, 0, 0, v6, 3, 0) != v2_2) {
                                                                        v3_11 = v12_1;
                                                                        v4_41 = kotlin.Unit.INSTANCE;
                                                                        v12_1 = v3_11;
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                        }
                                                    } else {
                                                        v6.a = v3_14;
                                                        v6.d = 8;
                                                        if (v4_30.N0("0.01", v6) != v2_2) {
                                                            v6.a = v3_14;
                                                            v6.d = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                v4_31 = kotlin.Unit.INSTANCE;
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
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                        }
                                    } else {
                                        v6.a = v3_14;
                                        v6.d = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v4_20, 0, 0, v6, 3, 0) != v2_2) {
                                            v4_21 = kotlin.Unit.INSTANCE;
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
                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                        }
                    } else {
                        v6.a = v4_7;
                        v6.d = 2;
                        v17_0 = 2;
                        v14_0 = "我知道了";
                        v19 = "选择付款方式";
                        v1_1 = "android.widget.TextView";
                        v18_0 = "返回";
                        v9_0 = 1000;
                        if (com.yunke.rpa.uni.UiObject.B(v1_18, 0, 0, v6, 3, 0) != v2_2) {
                            v3_14 = v4_7;
                            v4_9 = kotlin.Unit.INSTANCE;
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                com.yunke.rpa.uni.UiObject v3_24 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v4_7 = v3_24;
                break;
            case 2:
                v3_14 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v19 = "选择付款方式";
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 3:
                v3_14 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v19 = "选择付款方式";
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 4:
                v3_14 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v19 = "选择付款方式";
                v4_6 = v1_4;
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 5:
                v3_14 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v19 = "选择付款方式";
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 6:
                v3_14 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v19 = "选择付款方式";
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 7:
                v3_14 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v19 = "选择付款方式";
                v4_4 = v1_4;
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 8:
                v3_14 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v19 = "选择付款方式";
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 9:
                v3_14 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v19 = "选择付款方式";
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 10:
                v3_14 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v19 = "选择付款方式";
                v4_3 = v1_4;
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 11:
                v3_11 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v19 = "选择付款方式";
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 12:
                com.yunke.rpa.uni.UiObject v3_8 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v12_1 = v3_8;
                v15_0 = 1;
                v19 = "选择付款方式";
                v3_9 = v1_4;
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 13:
                v3_6 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v19 = "选择付款方式";
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 14:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v19 = "选择付款方式";
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 15:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v19 = "选择付款方式";
                v4_2 = v1_4;
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 16:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v19 = "选择付款方式";
                v4_1 = v1_4;
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 19:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v5_0 = "选择付款方式";
                v4_0 = v1_4;
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 20:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v4_64 = v1_4;
                v1_1 = "android.widget.TextView";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 21:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15_0 = 1;
                break;
            case 22:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15_0 = 1;
                break;
            case 23:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v14_0 = "我知道了";
                v15_0 = 1;
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 24:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                v3_55 = 0;
                break;
            case 25:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v17_0 = 2;
                break;
            case 26:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15_0 = 1;
                v18_0 = "返回";
                v14_0 = "我知道了";
                v9_0 = 1000;
                break;
            case 27:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15_0 = 1;
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 28:
                kotlin.ResultKt.throwOnFailure(v1_4);
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
            case 29:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15_0 = 1;
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 30:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15_0 = 1;
                v11_1 = "返回";
                break;
            case 31:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v15_0 = 1;
                v11_1 = "返回";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
    }

    private final Object H(String p21, int p22, com.yunke.common.net.entity.WhatsAppFriendInfoEntity p23, kotlin.coroutines.Continuation p24)
    {
        String v2_1;
        if (!(p24 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$m)) {
            v2_1 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$m(this, p24);
        } else {
            v2_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$m) p24);
            Object v3_8 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$m) p24).g;
            if ((v3_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$m) p24).g = (v3_8 - -2147483648);
            }
        }
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$m v6 = v2_1;
        Boolean v5_0;
        Boolean v7_2;
        Object v3_0;
        Boolean v5_4;
        Object v1_3;
        int v24_1;
        int v4_1;
        Boolean v5_2;
        Object v1_2;
        Object v1_6 = v6.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                Object v1_63 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("更多信息").w0(1);
                v6.a = this;
                v6.b = p21;
                v4_1 = p23;
                v6.c = p23;
                v6.d = p22;
                v6.g = 1;
                Object v1_1 = v1_63.l0(2000, v6);
                if (v1_1 != v2_2) {
                    v5_0 = v1_1;
                    v1_2 = p21;
                    v3_0 = p22;
                    v7_2 = this;
                    Boolean v5_1 = ((com.yunke.rpa.uni.UiObject) v5_0);
                    if (v5_1 == null) {
                        int v18 = v4_1;
                        v5_2 = v1_2;
                        v1_3 = 0;
                        if (v1_3 != null) {
                            v6.a = v7_2;
                            v6.b = v5_2;
                            v6.c = v4_1;
                            v6.d = v3_0;
                            v6.g = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                if (v4_1.getIsDelNonFriend() != 1) {
                                    v6.a = v7_2;
                                    v6.b = v5_2;
                                    v6.c = v4_1;
                                    v6.d = v3_0;
                                    v6.g = 5;
                                    v1_6 = v7_2.r(v6);
                                    if (v1_6 != v2_2) {
                                        if (!((Boolean) v1_6).booleanValue()) {
                                            if (v4_1.getIsRemark() != 1) {
                                                v24_1 = 0;
                                                if (v4_1.getIsTag() != 1) {
                                                    v6.a = 0;
                                                    v6.b = 0;
                                                    v6.c = 0;
                                                    v6.g = 12;
                                                    v1_6 = com.yunke.helper.script.util.WechatScriptUtil.a.n0(v6);
                                                    if (v1_6 != v2_2) {
                                                        if (android.text.TextUtils.isEmpty(((String) v1_6))) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        } else {
                                                            com.yunke.rpa.api.By.a.f();
                                                            v6.g = 13;
                                                            if (kotlinx.coroutines.DelayKt.delay(500, v6) != v2_2) {
                                                                com.yunke.rpa.api.By.a.f();
                                                                v6.g = 14;
                                                                if (kotlinx.coroutines.DelayKt.delay(500, v6) != v2_2) {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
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
                                                } else {
                                                    Object v1_22;
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("去添加标签");
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备去添加标签");
                                                    if (v3_0 != 1) {
                                                        v1_22 = "被删除";
                                                    } else {
                                                        v1_22 = "被拉黑";
                                                    }
                                                    v4_1.setAddLabels(v1_22);
                                                    v6.a = 0;
                                                    v6.b = 0;
                                                    v6.c = 0;
                                                    v6.g = 10;
                                                    if (v7_2.p(v4_1, v6) != v2_2) {
                                                        v6.g = 11;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                }
                                            } else {
                                                Object v1_14;
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在修改备注");
                                                if (v3_0 != 1) {
                                                    v1_14 = "A00被删除";
                                                } else {
                                                    v1_14 = "A00被拉黑";
                                                }
                                                v6.a = v7_2;
                                                v6.b = v4_1;
                                                v6.c = 0;
                                                v6.d = v3_0;
                                                v24_1 = 0;
                                                v6.g = 6;
                                                v1_6 = com.yunke.helper.script.util.WechatScriptUtil.a.f(v1_14, v5_2, v6);
                                                if (v1_6 != v2_2) {
                                                    v5_4 = v7_2;
                                                    Object v1_15 = ((String) v1_6);
                                                    if ((v1_15 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual("没有进入到设置备注和标签页", v1_15))) {
                                                        if ((v1_15 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual("没有找到输入框", v1_15))) {
                                                            v7_2 = v5_4;
                                                        } else {
                                                            com.yunke.rpa.api.By.a.f();
                                                            v6.a = 0;
                                                            v6.b = 0;
                                                            v6.g = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                com.yunke.rpa.api.By.a.f();
                                                                v6.g = 9;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.rpa.api.By.a.f();
                                                        v6.a = 0;
                                                        v6.b = 0;
                                                        v6.g = 7;
                                                        if (kotlinx.coroutines.DelayKt.delay(500, v6) != v2_2) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在删除");
                                    v6.a = 0;
                                    v6.b = 0;
                                    v6.c = 0;
                                    v6.g = 4;
                                    v1_6 = com.yunke.helper.script.util.WechatScriptUtil.a.u(v6);
                                    if (v1_6 != v2_2) {
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        v6.a = v7_2;
                        v6.b = v1_2;
                        v6.c = v4_1;
                        v6.d = v3_0;
                        v6.g = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v5_1, 0, 0, v6, 3, 0) != v2_2) {
                            v5_2 = v1_2;
                            v1_3 = kotlin.Unit.INSTANCE;
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_0 = v6.d;
                v4_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.c);
                Boolean v5_12 = ((String) v6.b);
                v7_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v5_0 = v1_6;
                v1_2 = v5_12;
                break;
            case 2:
                v3_0 = v6.d;
                v4_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.c);
                v5_2 = ((String) v6.b);
                v7_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 3:
                v3_0 = v6.d;
                v4_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.c);
                v5_2 = ((String) v6.b);
                v7_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 5:
                v3_0 = v6.d;
                v4_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.c);
                v5_2 = ((String) v6.b);
                v7_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 6:
                v3_0 = v6.d;
                v4_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.b);
                v5_4 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v24_1 = 0;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v24_1 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v24_1 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v24_1 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v24_1 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v24_1 = 0;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v24_1 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v24_1 = 0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v24_1 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (!android.text.TextUtils.isEmpty(((String) v1_6))) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public static final synthetic Object a(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, com.yunke.common.net.entity.WhatsAppFriendInfoEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.p(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.q(p1);
    }

    public static final synthetic Object c(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.r(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s(p1);
    }

    public static final synthetic Object e(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t(p1);
    }

    public static final synthetic Object f(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u(p1);
    }

    public static final synthetic Object g(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.v(p1);
    }

    public static final synthetic Object h(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, int p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.w(p1, p2, p3);
    }

    public static final synthetic Object i(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, com.yunke.common.net.entity.WhatsAppFriendInfoEntity p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.x(p1, p2, p3);
    }

    public static final synthetic Object j(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.y(p1);
    }

    public static final synthetic Object k(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, java.util.List p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.z(p1, p2, p3);
    }

    public static final synthetic Object l(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.D(p1, p2);
    }

    public static final synthetic Object m(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.F(p1);
    }

    public static final synthetic Object n(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.G(p1);
    }

    public static final synthetic Object o(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p0, String p1, int p2, com.yunke.common.net.entity.WhatsAppFriendInfoEntity p3, kotlin.coroutines.Continuation p4)
    {
        return p0.H(p1, p2, p3, p4);
    }

    private final Object p(com.yunke.common.net.entity.WhatsAppFriendInfoEntity p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$a v0_2;
        if (!(p13 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$a)) {
            v0_2 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$a(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$a) p13);
            Object v1_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$a) p13).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$a) p13).d = (v1_2 - -2147483648);
            }
        }
        Object v13_2 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_2);
                v0_2.a = p12;
                v0_2.d = 1;
                v13_2 = com.yunke.helper.script.util.WechatScriptUtil.a.C0(v0_2);
                if (v13_2 != v1_1) {
                    if (android.text.TextUtils.isEmpty(((String) v13_2))) {
                        v0_2.a = p12;
                        v0_2.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                            Object v13_16 = com.yunke.helper.script.Script.a.n();
                            int v2_6 = p12.getAddLabels();
                            String v5_2 = new StringBuilder();
                            v5_2.append("添加标签");
                            v5_2.append(v2_6);
                            com.yunke.util.j.a(v13_16, v5_2.toString());
                            Object v13_17 = p12.getAddLabels();
                            if ((v13_17 != null) && (v13_17.length() != 0)) {
                                String v5_3 = p12.getAddLabels();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "infoEntity.addLabels");
                                java.util.List v12_23 = kotlin.text.StringsKt.split$default(v5_3, new String[] {","}), 0, 0, 6, 0);
                                v0_2.a = 0;
                                v0_2.d = 4;
                                v13_2 = com.yunke.helper.script.util.WechatScriptUtil.a.d(v12_23, v0_2);
                                if (v13_2 != v1_1) {
                                    Object v13_20 = ((String) v13_2);
                                    if (v13_20 == null) {
                                        v0_2.d = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_1) {
                                            v0_2.d = 8;
                                            if (com.yunke.helper.script.util.WechatScriptUtil.a.A0(v0_2) != v1_1) {
                                                v0_2.a = 0;
                                                v0_2.d = 9;
                                                if (com.yunke.helper.script.util.WechatScriptUtil.a.b0(v0_2) != v1_1) {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                } else {
                                                    return v1_1;
                                                }
                                            } else {
                                                return v1_1;
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    } else {
                                        java.util.List v12_7 = com.yunke.helper.script.Script.a.n();
                                        int v2_1 = new StringBuilder();
                                        v2_1.append("addLabels-----");
                                        v2_1.append(v13_20);
                                        com.yunke.util.j.a(v12_7, v2_1.toString());
                                        v0_2.d = 5;
                                        if (com.yunke.helper.script.util.WechatScriptUtil.a.z(v0_2) != v1_1) {
                                            v0_2.d = 6;
                                            if (com.yunke.helper.script.util.WechatScriptUtil.a.b0(v0_2) != v1_1) {
                                            } else {
                                                return v1_1;
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    }
                                } else {
                                    return v1_1;
                                }
                            } else {
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        v0_2.a = p12;
                        v0_2.d = 2;
                        if (com.yunke.helper.script.util.WechatScriptUtil.a.C0(v0_2) != v1_1) {
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return v1_1;
                }
            case 1:
                p12 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
                break;
            case 2:
                p12 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
                break;
            case 3:
                p12 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v13_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_2);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_2);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_2);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v13_2);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v13_2);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    private final Object q(kotlin.coroutines.Continuation p2)
    {
        kotlin.Unit v2_1 = this.u(p2);
        if (v2_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v2_1;
        }
    }

    private final Object r(kotlin.coroutines.Continuation p4)
    {
        if (!com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.g) {
            String v4_4 = com.yunke.helper.script.Script.a;
            boolean v1 = v4_4.h();
            if (v1) {
                int v2_0 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.k;
                if (v2_0 == 0) {
                    com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.k = (v2_0 + 1);
                    com.yunke.util.j.a(v4_4.n(), "任务主动中断");
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object s(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$b)) {
            v0_3 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$b(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$b) p12);
            Object v1_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$b) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$b) p12).d = (v1_2 - -2147483648);
            }
        }
        long v2_2;
        Boolean v12_8 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_3.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_8);
                v0_3.a = this;
                v0_3.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) != v1_1) {
                    v2_2 = this;
                    Boolean v12_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").v("该账号已无法使用").w0(1);
                    v0_3.a = v2_2;
                    v0_3.d = 2;
                    v12_8 = v12_13.l0(1000, v0_3);
                    if (v12_8 != v1_1) {
                        if (((com.yunke.rpa.uni.UiObject) v12_8) == null) {
                            Boolean v12_18 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("音视频通话").w0(1);
                            v0_3.a = v2_2;
                            v0_3.d = 4;
                            v12_8 = v12_18.l0(1000, v0_3);
                            if (v12_8 != v1_1) {
                                if (((com.yunke.rpa.uni.UiObject) v12_8) != null) {
                                    v0_3.a = 0;
                                    v0_3.d = 6;
                                    v12_8 = v2_2.r(v0_3);
                                    if (v12_8 != v1_1) {
                                        if (!((Boolean) v12_8).booleanValue()) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                } else {
                                    com.yunke.rpa.api.By.a.f();
                                    v0_3.a = 0;
                                    v0_3.d = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(500, v0_3) != v1_1) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    } else {
                                        return v1_1;
                                    }
                                }
                            } else {
                                return v1_1;
                            }
                        } else {
                            com.yunke.rpa.api.By.a.f();
                            v0_3.a = 0;
                            v0_3.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_1) {
                            } else {
                                return v1_1;
                            }
                        }
                    } else {
                        return v1_1;
                    }
                } else {
                    return v1_1;
                }
            case 1:
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 2:
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 4:
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v12_8);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    private final Object t(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$c)) {
            v0_2 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$c(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$c) p8);
            Object v1_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$c) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$c) p8).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            kotlin.Unit v8_5 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("更多信息").w0(1);
            v0_2.c = 1;
            v8_1 = v8_5.l0(2000, v0_2);
            if (v8_1 != v1_1) {
                kotlin.Unit v8_6 = ((com.yunke.rpa.uni.UiObject) v8_1);
                if (v8_6 == null) {
                    kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.api.By.a.f());
                    v0_2.c = 3;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    int v5_4 = (v8_6.l().top + ((v8_6.l().bottom - v8_6.l().top) / 2));
                    v0_2.c = 2;
                    if (com.yunke.rpa.api.By.a.P(10, v5_4, v0_2) != v1_1) {
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v8_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object u(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$d)) {
            v0_3 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$d(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$d) p8);
            com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$d) p8).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$d) p8).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$d v4 = v0_3;
        kotlin.Unit v8_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.j = 0;
            kotlin.Unit v8_6 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("我知道了").w0(1);
            v4.c = 1;
            v8_1 = v8_6.l0(1000, v4);
            if (v8_1 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.rpa.uni.UiObject) v8_1);
                if (v1_6 != null) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_6, 0, 0, v4, 3, 0) == v0_1) {
                        return v0_1;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object v(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$e)) {
            v0_3 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$e(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$e) p9);
            Object v1_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$e) p9).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$e) p9).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg v2_1;
        Boolean v9_1 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg v2_0 = v0_3.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.i = 0;
            v2_1 = this;
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
                if (com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.i >= 5) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        }
        Boolean v9_5 = com.yunke.rpa.api.By.a;
        if (v9_5.z("更多信息").m("ImageView").P(1000) == null) {
            v9_5.f();
            com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.i = (com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.i + 1);
            v0_3.a = v2_1;
            v0_3.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) != v1_1) {
            } else {
                return v1_1;
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object w(int p9, boolean p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.util.WechatScriptUtil v0_1 = com.yunke.helper.script.Script.a.n();
        com.yunke.common.net.request.TaskCompleteBody v1_6 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.e;
        int v2_0 = 0;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
            v1_6 = 0;
        }
        com.yunke.common.net.request.TaskCompleteBody v1_2;
        int v5 = 3;
        int v6 = 2;
        if (v1_6.getConditionContents().size() != com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.h) {
            v1_2 = 2;
        } else {
            v1_2 = 3;
        }
        com.yunke.common.net.entity.TaskEntity v4_2 = new StringBuilder();
        v4_2.append("doStatus---");
        v4_2.append(v1_2);
        com.yunke.util.j.a(v0_1, v4_2.toString());
        com.yunke.common.net.request.TaskCompleteBody v1_5 = new com.yunke.common.net.request.TaskCompleteBody();
        com.yunke.common.net.entity.TaskEntity v4_3 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.e;
        if (v4_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
            v4_3 = 0;
        }
        v1_5.setTaskKey(v4_3.getTaskKey());
        com.yunke.common.net.entity.TaskEntity v4_5 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.e;
        if (v4_5 != null) {
            v2_0 = v4_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
        }
        if (v2_0.getConditionContents().size() != com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.h) {
            v5 = 2;
        }
        v1_5.setDoStatus(v5);
        v1_5.setId(p9);
        if (p10 != null) {
            v6 = 1;
        }
        kotlin.Unit v9_2;
        v1_5.status = v6;
        if (!com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.g) {
            v9_2 = "";
        } else {
            v9_2 = "没有帮银行卡";
        }
        v1_5.reason = v9_2;
        kotlin.Unit v9_3 = com.yunke.helper.script.util.WechatScriptUtil.a.m0(v1_5, p11);
        if (v9_3 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v9_3;
        }
    }

    private final Object x(com.yunke.common.net.entity.WhatsAppFriendInfoEntity p12, int p13, kotlin.coroutines.Continuation p14)
    {
        String v13_4;
        if (!(p14 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$f)) {
            v13_4 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$f(this, p14);
        } else {
            v13_4 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$f) p14);
            Object v0_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$f) p14).f;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$f) p14).f = (v0_2 - -2147483648);
            }
        }
        int v1_0;
        int v1_10;
        boolean v12_10;
        boolean v12_1;
        boolean v12_2;
        boolean v7_0;
        int v14_2 = v13_4.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v13_4.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_2);
                v13_4.a = this;
                v13_4.b = p12;
                v13_4.f = 1;
                v14_2 = this.r(v13_4);
                if (v14_2 != v0_1) {
                    v1_10 = this;
                    if (!((Boolean) v14_2).booleanValue()) {
                        v13_4.a = v1_10;
                        v13_4.b = p12;
                        v13_4.f = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v13_4) != v0_1) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入");
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备开始检测");
                            v13_4.a = v1_10;
                            v13_4.b = p12;
                            v13_4.f = 3;
                            v14_2 = v1_10.G(v13_4);
                            if (v14_2 != v0_1) {
                                v7_0 = v1_10;
                                v1_0 = p12;
                                v12_1 = ((Number) v14_2).intValue();
                                int v14_5 = com.yunke.helper.script.Script.a.n();
                                String v8_1 = new StringBuilder();
                                v8_1.append("type----=");
                                v8_1.append(v12_1);
                                com.yunke.util.j.a(v14_5, v8_1.toString());
                                if (v12_1) {
                                    v13_4.a = v7_0;
                                    v13_4.b = p12;
                                    v13_4.c = v12_1;
                                    v13_4.f = 9;
                                    if (v7_0.v(v13_4) != v0_1) {
                                        v13_4.a = v7_0;
                                        v13_4.b = v1_0;
                                        v13_4.c = v12_1;
                                        v13_4.f = 10;
                                        v14_2 = com.yunke.helper.script.util.WechatScriptUtil.a.Q(v13_4);
                                        if (v14_2 != v0_1) {
                                            int v14_9 = v12_1;
                                            v12_2 = v7_0;
                                            if (!((Boolean) v14_2).booleanValue()) {
                                                int v14_10 = v1_0.getId();
                                                v13_4.a = v12_2;
                                                v13_4.b = 0;
                                                v13_4.f = 13;
                                                if (v12_2.w(v14_10, 0, v13_4) != v0_1) {
                                                    v13_4.a = v12_2;
                                                    v13_4.f = 14;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v13_4) != v0_1) {
                                                        v13_4.a = 0;
                                                        v13_4.f = 15;
                                                        if (v12_2.q(v13_4) != v0_1) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测中");
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                v13_4.a = v12_2;
                                                v13_4.b = v1_0;
                                                v13_4.f = 11;
                                                v14_2 = v12_2.H("", v14_9, v1_0, v13_4);
                                                if (v14_2 != v0_1) {
                                                    int v14_13 = ((Boolean) v14_2).booleanValue();
                                                    int v1_3 = v1_0.getId();
                                                    v13_4.a = v12_2;
                                                    v13_4.b = 0;
                                                    v13_4.f = 12;
                                                    if (v12_2.w(v1_3, v14_13, v13_4) != v0_1) {
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    if (v12_1 == -2) {
                                        boolean v12_3 = p12.getId();
                                        v13_4.a = 0;
                                        v13_4.b = 0;
                                        v13_4.f = 4;
                                        if (v7_0.w(v12_3, 1, v13_4) != v0_1) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        } else {
                                        }
                                    } else {
                                        if (v12_1 == -1) {
                                            boolean v12_6 = p12.getId();
                                            v13_4.a = v7_0;
                                            v13_4.b = 0;
                                            v13_4.f = 6;
                                            if (v7_0.w(v12_6, 1, v13_4) == v0_1) {
                                            }
                                        } else {
                                            if (!v12_1) {
                                                boolean v12_8 = p12.getId();
                                                v13_4.a = v7_0;
                                                v13_4.b = 0;
                                                v13_4.f = 5;
                                                if (v7_0.w(v12_8, 1, v13_4) == v0_1) {
                                                }
                                            } else {
                                                v13_4.a = v7_0;
                                                v13_4.b = 0;
                                                v13_4.f = 7;
                                                if (v7_0.t(v13_4) != v0_1) {
                                                    v12_2 = v7_0;
                                                    v13_4.a = v12_2;
                                                    v13_4.f = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(500, v13_4) != v0_1) {
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        }
                                        v12_10 = v7_0;
                                        v7_0 = v12_10;
                                    }
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                }
            case 1:
                p12 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v13_4.b);
                v1_10 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v13_4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 2:
                p12 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v13_4.b);
                v1_10 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v13_4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 3:
                p12 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v13_4.b);
                v1_10 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v13_4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v14_2);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 5:
            case 6:
                v12_10 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v13_4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 7:
                v12_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v13_4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 8:
            case 12:
            case 13:
                v12_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v13_4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 9:
                v12_1 = v13_4.c;
                v1_0 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v13_4.b);
                v7_0 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v13_4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 10:
                v12_1 = v13_4.c;
                v1_0 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v13_4.b);
                v7_0 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v13_4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 11:
                boolean v12_22 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v13_4.b);
                int v1_5 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v13_4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                v1_0 = v12_22;
                v12_2 = v1_5;
                break;
            case 14:
                v12_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v13_4.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v14_2);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测中");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    private final Object y(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final Object z(java.util.List p25, int p26, kotlin.coroutines.Continuation p27)
    {
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg v2_0;
        String v1_1;
        if (!(p27 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$g)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$g(this, p27);
        } else {
            v1_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$g) p27);
            com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$g) p27).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$g) p27).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.util.WechatChattingManager v10_4;
        String v9_2;
        Object v8_4;
        String v4_2;
        com.yunke.helper.script.util.WechatChattingManager v10_6;
        String v9_3;
        Object v8_2;
        Object v0_3 = v1_1.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_3);
                Object v0_30 = com.yunke.helper.script.Script.a.n();
                v8_4 = p25;
                String v4_5 = com.yunke.util.GsonUtils.a.d(p25);
                String v9_11 = new StringBuilder();
                v10_6 = p26;
                v9_11.append(p26);
                v9_11.append("------");
                v9_11.append(v4_5);
                com.yunke.util.j.a(v0_30, v9_11.toString());
                v9_3 = v2_0;
                if ((v8_4 != null) && (!v8_4.isEmpty())) {
                    v1_1.a = v9_3;
                    v1_1.b = v8_4;
                    v1_1.d = v10_6;
                    v1_1.g = 1;
                    v0_3 = v9_3.r(v1_1);
                    if (v0_3 != v3_0) {
                        v4_2 = v10_6;
                        if (!((Boolean) v0_3).booleanValue()) {
                            if (!com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.g) {
                                Object v0_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v8_4.remove(0));
                                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.h = (com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.h + 1);
                                String v11_0 = v0_2.getFriendThirdId();
                                String v12_0 = "";
                                if (v11_0 == null) {
                                    v11_0 = "";
                                }
                                String v13_0 = v0_2.getFriendRemark();
                                if (v13_0 == null) {
                                    v13_0 = "";
                                }
                                int v14_0 = v0_2.getFriendNickName();
                                if (v14_0 != 0) {
                                    v12_0 = v14_0;
                                }
                                com.yunke.helper.script.util.WechatChattingManager v10_3 = v13_0;
                                String v13_1 = v0_2.getFriendPhone();
                                v1_1.a = v9_3;
                                v1_1.b = v8_4;
                                v1_1.c = v0_2;
                                v1_1.d = v4_2;
                                v1_1.g = 2;
                                String v22 = v8_4;
                                String v19_1 = v1_1;
                                String v1_2 = v9_3;
                                Object v8_1 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v11_0, v10_3, v12_0, "", v13_1, 0, 0, 0, 0, 0, v19_1, 992, 0);
                                if (v8_1 != v3_0) {
                                    v8_2 = v0_2;
                                    v0_3 = v8_1;
                                    v10_4 = v1_2;
                                    v1_1 = v19_1;
                                    v9_2 = v22;
                                    if (!((Boolean) v0_3).booleanValue()) {
                                        Object v0_6 = v8_2.getId();
                                        v1_1.a = v10_4;
                                        v1_1.b = v9_2;
                                        v1_1.c = 0;
                                        v1_1.d = v4_2;
                                        v1_1.g = 5;
                                        if (v10_4.w(v0_6, 0, v1_1) != v3_0) {
                                            v8_4 = v9_2;
                                            v9_3 = v10_4;
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----客户搜索失败");
                                            int v14_3 = v1_1;
                                            String v12_3 = v4_2;
                                            v14_3.a = v9_3;
                                            v14_3.b = v8_4;
                                            v14_3.d = v12_3;
                                            v14_3.g = 6;
                                            if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v12_3, 0, v14_3, 2, 0) != v3_0) {
                                                v10_6 = v12_3;
                                                v1_1 = v14_3;
                                                if ((!v8_4.isEmpty()) && (com.yunke.helper.script.Script.a.v())) {
                                                } else {
                                                    return kotlin.Unit.INSTANCE;
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        Object v0_10 = v8_2.getFriendThirdId();
                                        String v11_2 = v8_2.getFriendRemark();
                                        String v12_2 = v8_2.getFriendNickName();
                                        String v13_3 = new StringBuilder();
                                        v13_3.append(v0_10);
                                        v13_3.append(v11_2);
                                        v13_3.append(v12_2);
                                        Object v0_11 = v13_3.toString();
                                        if (!com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.b.contains(v0_11)) {
                                            com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.b.add(v0_11);
                                        }
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----搜索成功---准备去检查");
                                        v1_1.a = v10_4;
                                        v1_1.b = v9_2;
                                        v1_1.c = v8_2;
                                        v1_1.d = v4_2;
                                        v1_1.g = 3;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                            v1_1.a = v10_4;
                                            v1_1.b = v9_2;
                                            v1_1.c = 0;
                                            v1_1.d = v4_2;
                                            v1_1.g = 4;
                                            if (v10_4.x(v8_2, v4_2, v1_1) != v3_0) {
                                                v8_4 = v9_2;
                                                v9_3 = v10_4;
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            case 1:
                v4_2 = v1_1.d;
                v8_4 = ((java.util.List) v1_1.b);
                v9_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 2:
                v4_2 = v1_1.d;
                v8_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v1_1.c);
                v9_2 = ((java.util.List) v1_1.b);
                v10_4 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 3:
                v4_2 = v1_1.d;
                v8_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v1_1.c);
                v9_2 = ((java.util.List) v1_1.b);
                v10_4 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 4:
                v4_2 = v1_1.d;
                v8_4 = ((java.util.List) v1_1.b);
                v9_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 5:
                v4_2 = v1_1.d;
                v8_4 = ((java.util.List) v1_1.b);
                v9_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 6:
                String v4_1 = v1_1.d;
                v8_4 = ((java.util.List) v1_1.b);
                v9_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v10_6 = v4_1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object B(com.yunke.common.net.entity.TaskEntity p8, com.yunke.repository.db.table.AppInstanceModel p9, kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$h)) {
            v0_2 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$h(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$h) p10);
            int v1_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$h) p10).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg$h) p10).c = (v1_3 - -2147483648);
            }
        }
        Object v10_1 = v0_2.a;
        int v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Object v10_3 = com.yunke.helper.script.Script.a.n();
            StringBuilder v2_2 = com.yunke.util.GsonUtils.a.d(p8);
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("model==");
            v5_1.append(v2_2);
            com.yunke.util.j.a(v10_3, v5_1.toString());
            if (com.yunke.helper.util.g.P()) {
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.g = 0;
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.c = 0;
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.d = 0;
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.h = 0;
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.b.clear();
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.e = p8;
                if (p8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
                    p8 = 0;
                }
                android.app.Application v8_3 = p8.getConditionContents();
                if ((v8_3 != null) && (!v8_3.isEmpty())) {
                    com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WECHAT_TEST_DEAD_POWDER_MSG");
                    v0_2.c = 1;
                    v10_1 = this.D(p9, v0_2);
                    if (v10_1 == v1_2) {
                        return v1_2;
                    }
                } else {
                    return "没有好友数据";
                }
            } else {
                com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                return "当前系统不适配，请联系管理员";
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v10_1);
            }
        }
        android.app.Application v8_10 = ((Boolean) v10_1).booleanValue();
        if (v8_10 != null) {
            Object v10_8 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.h;
            if (v10_8 > null) {
                StringBuilder v2_6 = new StringBuilder();
                v2_6.append("已检测");
                v2_6.append(v10_8);
                v2_6.append("人\n被拉黑:");
                v2_6.append(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.d);
                v2_6.append("人\n被删除:");
                v2_6.append(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.c);
                v2_6.append("人");
                com.yunke.helper.task.data.z0.j(com.yunke.helper.script.Script.a.n(), v2_6.toString(), 0, "", -1);
            }
        }
        if (v8_10 == null) {
            return "失败";
        } else {
            return "";
        }
    }
}
