package com.yunke.helper.script.IntelligentCleaning;
public final class WechatIntelligentCleaningNetMsg {
    public static final com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg a;
    private static java.util.List b;
    private static int c;
    private static int d;
    private static int e;
    private static com.yunke.common.net.entity.TaskEntity f;
    private static com.yunke.repository.model.TiktokSendActionModel g;
    private static int h;
    private static int i;
    private static int j;
    private static int k;
    public static final int l;

    static WechatIntelligentCleaningNetMsg()
    {
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.a = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg();
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.b = new java.util.ArrayList();
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.l = 8;
        return;
    }

    private WechatIntelligentCleaningNetMsg()
    {
        return;
    }

    public static synthetic Object B(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.A(p1, p2, p3);
    }

    private final Object C(com.yunke.repository.db.table.AppInstanceModel p14, kotlin.coroutines.Continuation p15)
    {
        Boolean v14_7;
        if (!(p15 instanceof com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$i)) {
            v14_7 = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$i(this, p15);
        } else {
            v14_7 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$i) p15);
            Object v0_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$i) p15).h;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$i) p15).h = (v0_2 - -2147483648);
            }
        }
        int v1_0;
        Object v8_8;
        int v1_2;
        String v15_6;
        Object v8_10;
        Object v7_0;
        com.yunke.repository.model.TiktokSendActionModel v6_1;
        int v1_7;
        Object v7_1;
        int v2_1;
        Object v9_9;
        String v15_7;
        com.yunke.repository.model.TiktokSendActionModel v6_2;
        String v15_4 = v14_7.f;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v14_7.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_4);
                v14_7.a = this;
                v14_7.h = 1;
                if (this.x(v14_7) != v0_1) {
                    v1_7 = this;
                    v14_7.a = v1_7;
                    v14_7.h = 2;
                    v15_4 = v1_7.q(v14_7);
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
                                    v15_4 = v6_1.q(v14_7);
                                    if (v15_4 != v0_1) {
                                        if (!((Boolean) v15_4).booleanValue()) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                                    Object v9_4 = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$j(v7_0, 0);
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
                                            Object v8_7 = v6_1.q(v14_7);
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
                                                        v15_4 = v8_8.q(v14_7);
                                                        if (v15_4 != v0_1) {
                                                            if (!((Boolean) v15_4).booleanValue()) {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                                v14_7.a = v8_8;
                                                                v14_7.c = v7_1;
                                                                v14_7.d = v6_2;
                                                                v14_7.e = v1_0;
                                                                v14_7.h = 8;
                                                                v15_4 = v8_8.E(v14_7);
                                                                if (v15_4 != v0_1) {
                                                                    if (((Boolean) v15_4).booleanValue()) {
                                                                        v14_7.a = v8_8;
                                                                        v14_7.c = v7_1;
                                                                        v14_7.d = v6_2;
                                                                        v14_7.e = v1_0;
                                                                        v14_7.h = 10;
                                                                        v15_4 = v8_8.q(v14_7);
                                                                        if (v15_4 != v0_1) {
                                                                            if (!((Boolean) v15_4).booleanValue()) {
                                                                                Object v9_6 = com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.g;
                                                                                if (v9_6 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                    v9_6 = 0;
                                                                                }
                                                                                Object v9_8 = v9_6.getId();
                                                                                java.util.List v10_3 = com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.f;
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
                                                                                    if (v8_8.y(v15_27, v6_2, v14_7) != v0_1) {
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
                                                                        v15_4 = v8_8.E(v14_7);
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
                v1_7 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 2:
                v1_7 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 3:
                v1_7 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 4:
                int v1_5 = v14_7.e;
                com.yunke.repository.model.TiktokSendActionModel v6_4 = v14_7.d;
                v7_1 = v14_7.c;
                Object v8_19 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                v15_7 = v1_5;
                v1_2 = v6_4;
                v6_1 = v8_19;
                break;
            case 5:
                v1_2 = v14_7.d;
                v2_1 = v14_7.c;
                v6_1 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 6:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_8 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 7:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_8 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 8:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_8 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 9:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_8 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 10:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_8 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 11:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_8 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.b);
                v9_9 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 12:
                v1_0 = v14_7.e;
                v6_2 = v14_7.d;
                v7_1 = v14_7.c;
                v8_10 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v14_7.a);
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

    static synthetic Object D(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.C(p1, p2);
    }

    private final Object E(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$k)) {
            v0_3 = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$k(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$k) p5);
            Object v1_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$k) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$k) p5).c = (v1_2 - -2147483648);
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
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.g = v5_5;
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v5_5 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((android.text.TextUtils.isEmpty(v5_5.getId()) ^ 1));
    }

    private final Object F(String p18, int p19, com.yunke.common.net.entity.WhatsAppFriendInfoEntity p20, kotlin.coroutines.Continuation p21)
    {
        String v2_1;
        if (!(p21 instanceof com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$l)) {
            v2_1 = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$l(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$l) p21);
            int v3_16 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$l) p21).g;
            if ((v3_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$l) p21).g = (v3_16 - -2147483648);
            }
        }
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$l v6 = v2_1;
        int v7_9;
        int v14;
        int v3_9;
        com.yunke.helper.script.util.WechatScriptUtil v8_1;
        Object v1_1;
        com.yunke.helper.script.util.WechatScriptUtil v8_2;
        int v3_3;
        String v4_6;
        int v3_6;
        int v3_1;
        int v7_7;
        long v5_1;
        int v21_1;
        int v7_8;
        int v9_1;
        long v5_2;
        int v3_8;
        Object v1_2 = v6.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6.a = this;
                v1_1 = p18;
                v6.b = p18;
                v6.c = p20;
                v6.d = p19;
                v6.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                    v5_1 = p20;
                    v3_1 = p19;
                    v8_1 = this;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备修改updateName---");
                    String v4_3 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("更多信息");
                    v6.a = v8_1;
                    v6.b = v1_1;
                    v6.c = v5_1;
                    v6.d = v3_1;
                    v6.g = 2;
                    String v4_4 = v4_3.l0(2000, v6);
                    if (v4_4 != v2_2) {
                        v9_1 = v3_1;
                        v3_3 = v1_1;
                        v1_2 = v4_4;
                        long v10 = v5_1;
                        String v4_5 = v8_1;
                        Object v1_3 = ((com.yunke.rpa.uni.UiObject) v1_2);
                        if (v1_3 == null) {
                            v21_1 = 0;
                            v14 = 0;
                            v5_2 = v10;
                            v4_6 = 0;
                            v8_2 = v4_5;
                            if (v4_6 != null) {
                                v6.a = v8_2;
                                v6.b = v3_3;
                                v6.c = v5_2;
                                v6.d = v9_1;
                                v6.g = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                    v7_8 = v3_3;
                                    v3_8 = v9_1;
                                    if (v5_2.getIsDelNonFriend() != 1) {
                                        v6.a = v8_2;
                                        v6.b = v7_8;
                                        v6.c = v5_2;
                                        v6.d = v3_8;
                                        v6.g = 7;
                                        v1_2 = v8_2.q(v6);
                                        if (v1_2 != v2_2) {
                                            String v4_8 = v7_8;
                                            v7_9 = v8_2;
                                            if (!((Boolean) v1_2).booleanValue()) {
                                                if (v5_2.getIsRemark() != 1) {
                                                    if (v5_2.getIsTag() != 1) {
                                                        v6.a = v14;
                                                        v6.b = v14;
                                                        v6.c = v14;
                                                        v6.g = 14;
                                                        v1_2 = com.yunke.helper.script.util.WechatScriptUtil.a.n0(v6);
                                                        if (v1_2 != v2_2) {
                                                            if (android.text.TextUtils.isEmpty(((String) v1_2))) {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                            } else {
                                                                com.yunke.rpa.api.By.a.f();
                                                                v6.g = 15;
                                                                v3_9 = 500;
                                                                if (kotlinx.coroutines.DelayKt.delay(500, v6) != v2_2) {
                                                                    com.yunke.rpa.api.By.a.f();
                                                                    v6.g = 16;
                                                                    if (kotlinx.coroutines.DelayKt.delay(v3_9, v6) != v2_2) {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v21_1);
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
                                                        if (v3_8 == 1) {
                                                            v1_22 = "被删除";
                                                        } else {
                                                            if (v3_8 == 2) {
                                                                v1_22 = "被拉黑";
                                                            } else {
                                                                v1_22 = "被屏蔽";
                                                            }
                                                        }
                                                        v5_2.setAddLabels(v1_22);
                                                        v6.a = v14;
                                                        v6.b = v14;
                                                        v6.c = v14;
                                                        v6.g = 12;
                                                        if (v7_9.o(v5_2, v6) != v2_2) {
                                                            v6.g = 13;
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
                                                    if (v3_8 == 1) {
                                                        v1_14 = "A00被删除";
                                                    } else {
                                                        if (v3_8 == 2) {
                                                            v1_14 = "A00被拉黑";
                                                        } else {
                                                            v1_14 = "A00被屏蔽";
                                                        }
                                                    }
                                                    v6.a = v7_9;
                                                    v6.b = v5_2;
                                                    v6.c = v14;
                                                    v6.d = v3_8;
                                                    v6.g = 8;
                                                    v1_2 = com.yunke.helper.script.util.WechatScriptUtil.a.f(v1_14, v4_8, v6);
                                                    if (v1_2 != v2_2) {
                                                        Object v1_15 = ((String) v1_2);
                                                        if ((v1_15 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual("没有进入到设置备注和标签页", v1_15))) {
                                                            if ((v1_15 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual("没有找到输入框", v1_15))) {
                                                            } else {
                                                                com.yunke.rpa.api.By.a.f();
                                                                v6.a = v14;
                                                                v6.b = v14;
                                                                v6.g = 10;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                    com.yunke.rpa.api.By.a.f();
                                                                    v6.g = 11;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v21_1);
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        } else {
                                                            com.yunke.rpa.api.By.a.f();
                                                            v6.a = v14;
                                                            v6.b = v14;
                                                            v6.g = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(500, v6) != v2_2) {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v21_1);
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v21_1);
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在删除");
                                        v6.a = v14;
                                        v6.b = v14;
                                        v6.c = v14;
                                        v6.g = 6;
                                        v1_2 = com.yunke.helper.script.util.WechatScriptUtil.a.u(v6);
                                        if (v1_2 != v2_2) {
                                            if (!android.text.TextUtils.isEmpty(((String) v1_2))) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入标签页面---");
                                v6.a = v14;
                                v6.b = v14;
                                v6.c = v14;
                                v6.g = 4;
                                if (kotlinx.coroutines.DelayKt.delay(10000, v6) != v2_2) {
                                } else {
                                    return v2_2;
                                }
                            }
                        } else {
                            v6.a = v4_5;
                            v6.b = v3_3;
                            v6.c = v10;
                            v6.d = v9_1;
                            v6.g = 3;
                            v21_1 = 0;
                            v14 = 0;
                            if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v6, 3, 0) != v2_2) {
                                v7_7 = v3_3;
                                v3_6 = v9_1;
                                v5_2 = v10;
                                v8_2 = v4_5;
                                v4_6 = kotlin.Unit.INSTANCE;
                                v9_1 = v3_6;
                                v3_3 = v7_7;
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
            case 1:
                v3_1 = v6.d;
                v5_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.c);
                int v7_17 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = v7_17;
                break;
            case 2:
                int v3_17 = v6.d;
                v5_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.c);
                int v7_15 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_1 = v3_17;
                v3_3 = v7_15;
                break;
            case 3:
                v3_6 = v6.d;
                v5_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.c);
                v7_7 = ((String) v6.b);
                v8_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                v14 = 0;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                break;
            case 5:
                v3_8 = v6.d;
                v5_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.c);
                v7_8 = ((String) v6.b);
                v8_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                v14 = 0;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 7:
                v3_8 = v6.d;
                v5_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.c);
                v7_8 = ((String) v6.b);
                v8_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                v14 = 0;
                break;
            case 8:
                v3_8 = v6.d;
                v5_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.b);
                v7_9 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                v14 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v21_1);
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v21_1);
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                v14 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                v14 = 0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                v3_9 = 500;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v21_1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v21_1);
    }

    public static final synthetic Object a(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, com.yunke.common.net.entity.WhatsAppFriendInfoEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.o(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.p(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.q(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.r(p1);
    }

    public static final synthetic Object e(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s(p1);
    }

    public static final synthetic Object f(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t(p1);
    }

    public static final synthetic Object g(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u(p1);
    }

    public static final synthetic Object h(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, int p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.v(p1, p2, p3);
    }

    public static final synthetic Object i(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, com.yunke.common.net.entity.WhatsAppFriendInfoEntity p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.w(p1, p2, p3);
    }

    public static final synthetic Object j(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.x(p1);
    }

    public static final synthetic Object k(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, java.util.List p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.y(p1, p2, p3);
    }

    public static final synthetic Object l(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.C(p1, p2);
    }

    public static final synthetic Object m(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.E(p1);
    }

    public static final synthetic Object n(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, String p1, int p2, com.yunke.common.net.entity.WhatsAppFriendInfoEntity p3, kotlin.coroutines.Continuation p4)
    {
        return p0.F(p1, p2, p3, p4);
    }

    private final Object o(com.yunke.common.net.entity.WhatsAppFriendInfoEntity p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$a v0_2;
        if (!(p13 instanceof com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$a)) {
            v0_2 = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$a(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$a) p13);
            Object v1_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$a) p13).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$a) p13).d = (v1_2 - -2147483648);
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

    private final Object p(int p2, kotlin.coroutines.Continuation p3)
    {
        if (p2 == 1) {
            com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.c = (com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.c + 1);
        } else {
            if (p2 == 2) {
                com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.d = (com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.d + 1);
            } else {
                com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.e = (com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.e + 1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object q(kotlin.coroutines.Continuation p3)
    {
        String v3_0 = com.yunke.helper.script.Script.a;
        boolean v0 = v3_0.h();
        if (v0) {
            String v1_1 = com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.k;
            if (v1_1 == null) {
                com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.k = (v1_1 + 1);
                com.yunke.util.j.a(v3_0.n(), "任务主动中断");
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    private final Object r(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$b)) {
            v0_3 = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$b(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$b) p12);
            Object v1_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$b) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$b) p12).d = (v1_2 - -2147483648);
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
                                    v12_8 = v2_2.q(v0_3);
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
                v2_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 2:
                v2_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v12_8);
                break;
            case 4:
                v2_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v0_3.a);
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

    private final Object s(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$c)) {
            v0_2 = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$c(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$c) p8);
            Object v1_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$c) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$c) p8).c = (v1_2 - -2147483648);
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

    private final Object t(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$d)) {
            v0_3 = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$d(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$d) p8);
            com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$d) p8).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$d) p8).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$d v4 = v0_3;
        kotlin.Unit v8_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.j = 0;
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

    private final Object u(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$e)) {
            v0_3 = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$e(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$e) p10);
            Object v1_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$e) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$e) p10).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg v2_1;
        Boolean v10_1 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg v2_0 = v0_3.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.i = 0;
            v2_1 = this;
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_1 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
                if (com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.i >= 5) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        }
        Boolean v10_5 = com.yunke.rpa.api.By.a;
        long v5_4 = v10_5.z("更多信息").w0(1).P(1000);
        com.yunke.rpa.uni.UiObject vtmp7 = v10_5.R0("发消息").w0(1).P(1000);
        if ((v5_4 == 0) || (vtmp7 == null)) {
            v10_5.f();
            com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.i = (com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.i + 1);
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

    private final Object v(int p9, boolean p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.util.WechatScriptUtil v0_1 = com.yunke.helper.script.Script.a.n();
        com.yunke.common.net.request.TaskCompleteBody v1_6 = com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.f;
        int v2_0 = 0;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
            v1_6 = 0;
        }
        com.yunke.common.net.request.TaskCompleteBody v1_2;
        int v5 = 3;
        int v6 = 2;
        if (v1_6.getConditionContents().size() != com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.h) {
            v1_2 = 2;
        } else {
            v1_2 = 3;
        }
        com.yunke.common.net.entity.TaskEntity v4_2 = new StringBuilder();
        v4_2.append("doStatus---");
        v4_2.append(v1_2);
        com.yunke.util.j.a(v0_1, v4_2.toString());
        com.yunke.common.net.request.TaskCompleteBody v1_5 = new com.yunke.common.net.request.TaskCompleteBody();
        com.yunke.common.net.entity.TaskEntity v4_3 = com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.f;
        if (v4_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
            v4_3 = 0;
        }
        v1_5.setTaskKey(v4_3.getTaskKey());
        com.yunke.common.net.entity.TaskEntity v4_5 = com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.f;
        if (v4_5 != null) {
            v2_0 = v4_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
        }
        if (v2_0.getConditionContents().size() != com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.h) {
            v5 = 2;
        }
        v1_5.setDoStatus(v5);
        v1_5.setId(p9);
        if (p10 != null) {
            v6 = 1;
        }
        v1_5.status = v6;
        v1_5.reason = "";
        kotlin.Unit v9_2 = com.yunke.helper.script.util.WechatScriptUtil.a.m0(v1_5, p11);
        if (v9_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v9_2;
        }
    }

    private final Object w(com.yunke.common.net.entity.WhatsAppFriendInfoEntity p18, int p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$f)) {
            v2_1 = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$f(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$f) p20);
            int v3_18 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$f) p20).f;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$f) p20).f = (v3_18 - -2147483648);
            }
        }
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$f v6 = v2_1;
        int v3_1;
        int v4_14;
        int v3_24;
        Object v1_55;
        int v3_3;
        int v3_8;
        int v3_4;
        int v4_25;
        Object v1_16;
        Object v1_6 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v6.a = this;
                v1_55 = p18;
                v6.b = p18;
                v6.f = 1;
                v3_24 = this.q(v6);
                if (v3_24 != v2_2) {
                    v4_25 = this;
                    if (!((Boolean) v3_24).booleanValue()) {
                        v6.a = v4_25;
                        v6.b = v1_55;
                        v6.f = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                            v3_1 = v1_55;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入");
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备开始检测");
                            v6.a = v4_25;
                            v6.b = v3_1;
                            v6.f = 3;
                            v1_6 = com.yunke.helper.script.util.WechatScriptUtil.a.D0(v6);
                            if (v1_6 != v2_2) {
                                int v4_0 = v3_1;
                                v3_3 = v4_25;
                                Object v1_8 = ((Number) v1_6).intValue();
                                int v5_4 = com.yunke.helper.script.Script.a.n();
                                int v7_1 = new StringBuilder();
                                v7_1.append("type----=");
                                v7_1.append(v1_8);
                                com.yunke.util.j.a(v5_4, v7_1.toString());
                                if (v1_8 > null) {
                                    v6.a = v4_0;
                                    v6.b = 0;
                                    v6.f = 8;
                                    if (v3_3.u(v6) != v2_2) {
                                        v3_4 = v4_0;
                                        Object v1_14 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发消息").w0(1);
                                        v6.a = v3_4;
                                        v6.f = 9;
                                        v1_6 = v1_14.l0(2000, v6);
                                        if (v1_6 != v2_2) {
                                            Object v1_15 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                            if (v1_15 == null) {
                                                v1_16 = 0;
                                                if (v1_16 != null) {
                                                    v6.a = 0;
                                                    v6.f = 21;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测中");
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                    } else {
                                                    }
                                                } else {
                                                    int v3_10 = v3_4.getId();
                                                    v6.a = 0;
                                                    v6.f = 20;
                                                    if (com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.a.v(v3_10, 0, v6) != v2_2) {
                                                    } else {
                                                    }
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击发消息按钮");
                                                v6.a = v3_4;
                                                v6.f = 10;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_15, 0, 0, v6, 3, 0) != v2_2) {
                                                    v6.a = v3_4;
                                                    v6.f = 11;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                        int v4_9 = com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.f;
                                                        if (v4_9 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
                                                            v4_9 = 0;
                                                        }
                                                        v6.a = v3_4;
                                                        v6.f = 12;
                                                        v1_6 = com.yunke.helper.script.util.WechatScriptUtil.a.T(v4_9, v6);
                                                        if (v1_6 != v2_2) {
                                                            Object v1_22 = ((Number) v1_6).intValue();
                                                            if (v1_22 <= null) {
                                                                int v4_11 = v3_4.getId();
                                                                v6.a = v3_4;
                                                                v6.f = 19;
                                                                if (com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.a.v(v4_11, 0, v6) != v2_2) {
                                                                    v1_16 = kotlin.Unit.INSTANCE;
                                                                } else {
                                                                }
                                                            } else {
                                                                v6.a = v3_4;
                                                                v6.c = v1_22;
                                                                v6.f = 13;
                                                                if (com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.a.p(v1_22, v6) != v2_2) {
                                                                    v4_14 = v3_4;
                                                                    v3_8 = v1_22;
                                                                    v6.a = v4_14;
                                                                    v6.c = v3_8;
                                                                    v6.f = 14;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                                        v6.a = v4_14;
                                                                        v6.c = v3_8;
                                                                        v6.f = 15;
                                                                        v1_6 = com.yunke.helper.script.util.WechatScriptUtil.a.Q(v6);
                                                                        if (v1_6 != v2_2) {
                                                                            int v4_15 = v3_8;
                                                                            v3_4 = v4_14;
                                                                            if (!((Boolean) v1_6).booleanValue()) {
                                                                                int v4_16 = v3_4.getId();
                                                                                v6.a = v3_4;
                                                                                v6.f = 18;
                                                                                if (com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.a.v(v4_16, 0, v6) != v2_2) {
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                                v6.a = v3_4;
                                                                                v6.f = 16;
                                                                                v1_6 = com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.a.F("", v4_15, v3_4, v6);
                                                                                if (v1_6 != v2_2) {
                                                                                    Object v1_34 = ((Boolean) v1_6).booleanValue();
                                                                                    int v5_14 = v3_4.getId();
                                                                                    v6.a = v3_4;
                                                                                    v6.f = 17;
                                                                                    if (com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.a.v(v5_14, v1_34, v6) != v2_2) {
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
                                                                }
                                                            }
                                                        } else {
                                                        }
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
                                    if (v1_8 == -1) {
                                        Object v1_38 = v4_0.getId();
                                        v6.a = 0;
                                        v6.b = 0;
                                        v6.f = 4;
                                        if (v3_3.v(v1_38, 1, v6) != v2_2) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        } else {
                                        }
                                    } else {
                                        if (v1_8 == null) {
                                            Object v1_41 = v4_0.getId();
                                            v6.a = v3_3;
                                            v6.b = 0;
                                            v6.f = 5;
                                            if (v3_3.v(v1_41, 1, v6) != v2_2) {
                                                v6.a = 0;
                                                v6.b = 0;
                                                v6.f = 6;
                                                if (v3_3.s(v6) != v2_2) {
                                                    v6.f = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(500, v6) != v2_2) {
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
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
                int v3_23 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.b);
                v4_25 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v3_24 = v1_6;
                v1_55 = v3_23;
                break;
            case 2:
                v3_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.b);
                v4_25 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 3:
                v3_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.b);
                v4_25 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_6);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 5:
                v3_3 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 7:
            case 20:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 8:
                v3_4 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 9:
                v3_4 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 10:
                v3_4 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 11:
                v3_4 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 12:
                v3_4 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 13:
                v3_8 = v6.c;
                v4_14 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 14:
                v3_8 = v6.c;
                v4_14 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 15:
                v3_8 = v6.c;
                v4_14 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 16:
                v3_4 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 17:
            case 18:
            case 19:
                v3_4 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 21:
                kotlin.ResultKt.throwOnFailure(v1_6);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测中");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    private final Object x(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final Object y(java.util.List p25, int p26, kotlin.coroutines.Continuation p27)
    {
        String v1_1;
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg v2_0;
        if (!(p27 instanceof com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$g)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$g(this, p27);
        } else {
            v1_1 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$g) p27);
            com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg v2_2 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$g) p27).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$g) p27).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.util.WechatChattingManager v10_3;
        Object v8_2;
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg v9_2;
        com.yunke.helper.script.util.WechatChattingManager v10_1;
        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg v9_3;
        Object v8_4;
        long v4_2;
        Object v0_1 = v1_1.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                Object v0_27 = com.yunke.helper.script.Script.a.n();
                v8_4 = p25;
                long v4_4 = com.yunke.util.GsonUtils.a.d(p25);
                com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg v9_10 = new StringBuilder();
                v10_3 = p26;
                v9_10.append(p26);
                v9_10.append("------");
                v9_10.append(v4_4);
                com.yunke.util.j.a(v0_27, v9_10.toString());
                v9_3 = v2_0;
                if ((v8_4 != null) && (!v8_4.isEmpty())) {
                    v1_1.a = v9_3;
                    v1_1.b = v8_4;
                    v1_1.d = v10_3;
                    v1_1.g = 1;
                    v0_1 = v9_3.q(v1_1);
                    if (v0_1 != v3_0) {
                        v4_2 = v10_3;
                        if (!((Boolean) v0_1).booleanValue()) {
                            Object v0_32 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v8_4.remove(0));
                            com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.h = (com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.h + 1);
                            String v11_0 = v0_32.getFriendThirdId();
                            String v12_0 = "";
                            if (v11_0 == null) {
                                v11_0 = "";
                            }
                            int v13_0 = v0_32.getFriendRemark();
                            if (v13_0 == 0) {
                                v13_0 = "";
                            }
                            int v14_0 = v0_32.getFriendNickName();
                            if (v14_0 != 0) {
                                v12_0 = v14_0;
                            }
                            v1_1.a = v9_3;
                            v1_1.b = v8_4;
                            v1_1.c = v0_32;
                            v1_1.d = v4_2;
                            v1_1.g = 2;
                            com.yunke.helper.script.util.WechatChattingManager v22 = v9_3;
                            String v19_1 = v1_1;
                            String v1_2 = v8_4;
                            Object v8_1 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v11_0, v13_0, v12_0, "", 0, 0, 0, 0, 0, 0, v19_1, 1008, 0);
                            if (v8_1 != v3_0) {
                                v8_2 = v0_32;
                                v0_1 = v8_1;
                                v9_2 = v1_2;
                                v1_1 = v19_1;
                                v10_1 = v22;
                                if (!((Boolean) v0_1).booleanValue()) {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----客户搜索失败");
                                    Object v0_6 = v8_2.getId();
                                    v1_1.a = v10_1;
                                    v1_1.b = v9_2;
                                    v1_1.c = 0;
                                    v1_1.d = v4_2;
                                    v1_1.g = 5;
                                    if (v10_1.v(v0_6, 0, v1_1) != v3_0) {
                                        v8_4 = v9_2;
                                        v9_3 = v10_1;
                                        int v13_4 = v1_1;
                                        String v11_9 = v4_2;
                                        v13_4.a = v9_3;
                                        v13_4.b = v8_4;
                                        v13_4.d = v11_9;
                                        v13_4.g = 6;
                                        if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v11_9, 0, v13_4, 2, 0) != v3_0) {
                                            v10_3 = v11_9;
                                            v1_1 = v13_4;
                                            if ((!v8_4.isEmpty()) && (com.yunke.helper.script.Script.a.v())) {
                                            } else {
                                                return kotlin.Unit.INSTANCE;
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    Object v0_8 = v8_2.getFriendThirdId();
                                    String v11_3 = v8_2.getFriendRemark();
                                    String v12_2 = v8_2.getFriendNickName();
                                    int v13_3 = new StringBuilder();
                                    v13_3.append(v0_8);
                                    v13_3.append(v11_3);
                                    v13_3.append(v12_2);
                                    Object v0_9 = v13_3.toString();
                                    if (!com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.b.contains(v0_9)) {
                                        com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.b.add(v0_9);
                                    }
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----搜索成功---准备去检查");
                                    v1_1.a = v10_1;
                                    v1_1.b = v9_2;
                                    v1_1.c = v8_2;
                                    v1_1.d = v4_2;
                                    v1_1.g = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                        v1_1.a = v10_1;
                                        v1_1.b = v9_2;
                                        v1_1.c = 0;
                                        v1_1.d = v4_2;
                                        v1_1.g = 4;
                                        if (v10_1.w(v8_2, v4_2, v1_1) != v3_0) {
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
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            case 1:
                v4_2 = v1_1.d;
                v8_4 = ((java.util.List) v1_1.b);
                v9_3 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v4_2 = v1_1.d;
                v8_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v1_1.c);
                v9_2 = ((java.util.List) v1_1.b);
                v10_1 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v4_2 = v1_1.d;
                v8_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v1_1.c);
                v9_2 = ((java.util.List) v1_1.b);
                v10_1 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
            case 5:
                v4_2 = v1_1.d;
                v8_4 = ((java.util.List) v1_1.b);
                v9_3 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                long v4_1 = v1_1.d;
                v8_4 = ((java.util.List) v1_1.b);
                v9_3 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v10_3 = v4_1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    static synthetic Object z(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg p0, java.util.List p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.y(p1, p2, p3);
    }

    public final Object A(com.yunke.common.net.entity.TaskEntity p8, com.yunke.repository.db.table.AppInstanceModel p9, kotlin.coroutines.Continuation p10)
    {
        String v0_4;
        if (!(p10 instanceof com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$h)) {
            v0_4 = new com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$h(this, p10);
        } else {
            v0_4 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$h) p10);
            int v1_3 = ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$h) p10).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg$h) p10).c = (v1_3 - -2147483648);
            }
        }
        String v10_2 = v0_4.a;
        int v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = v0_4.c;
        if (v2_1 == null) {
            kotlin.ResultKt.throwOnFailure(v10_2);
            String v10_4 = com.yunke.helper.script.Script.a.n();
            String v2_3 = com.yunke.util.GsonUtils.a.d(p8);
            StringBuilder v5_3 = new StringBuilder();
            v5_3.append("model==");
            v5_3.append(v2_3);
            com.yunke.util.j.a(v10_4, v5_3.toString());
            com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.c = 0;
            com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.d = 0;
            com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.e = 0;
            com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.h = 0;
            com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.b.clear();
            com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.f = p8;
            if (p8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
                p8 = 0;
            }
            String v8_3 = p8.getConditionContents();
            if ((v8_3 != null) && (!v8_3.isEmpty())) {
                v0_4.c = 1;
                v10_2 = this.C(p9, v0_4);
                if (v10_2 == v1_2) {
                    return v1_2;
                }
            } else {
                return "没有好友数据";
            }
        } else {
            if (v2_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v10_2);
            }
        }
        String v8_8 = ((Boolean) v10_2).booleanValue();
        if ((v8_8 != null) && (com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.h > 0)) {
            String v10_9;
            String v10_8 = com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.d;
            if (v10_8 <= null) {
                v10_9 = "";
            } else {
                int v1_5 = new StringBuilder();
                v1_5.append("\n被拉黑:");
                v1_5.append(v10_8);
                v1_5.append("人");
                v10_9 = v1_5.toString();
            }
            int v1_7;
            int v1_6 = com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.c;
            if (v1_6 <= 0) {
                v1_7 = "";
            } else {
                String v2_8 = new StringBuilder();
                v2_8.append("\n被删除:");
                v2_8.append(v1_6);
                v2_8.append("人");
                v1_7 = v2_8.toString();
            }
            String v2_0;
            String v2_9 = com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.e;
            if (v2_9 <= null) {
                v2_0 = "";
            } else {
                int v3_5 = new StringBuilder();
                v3_5.append("\n被屏蔽:");
                v3_5.append(v2_9);
                v3_5.append("人");
                v2_0 = v3_5.toString();
            }
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("已检测");
            v5_1.append(com.yunke.helper.script.IntelligentCleaning.WechatIntelligentCleaningNetMsg.h);
            v5_1.append("人");
            v5_1.append(v10_9);
            v5_1.append(v1_7);
            v5_1.append(v2_0);
            com.yunke.helper.task.data.z0.j(com.yunke.helper.script.Script.a.n(), v5_1.toString(), 0, "", -1);
        }
        if (v8_8 == null) {
            return "失败";
        } else {
            return "";
        }
    }
}
