package com.yunke.helper.script.rgx;
public final class RgxTestMsg {
    public static final com.yunke.helper.script.rgx.RgxTestMsg a;
    public static final int b;

    static RgxTestMsg()
    {
        com.yunke.helper.script.rgx.RgxTestMsg.a = new com.yunke.helper.script.rgx.RgxTestMsg();
        return;
    }

    private RgxTestMsg()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.rgx.RgxTestMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.c(p1);
    }

    public static final synthetic Object b(com.yunke.helper.script.rgx.RgxTestMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.f(p1, p2, p3);
    }

    private final Object c(kotlin.coroutines.Continuation p2)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().j("热更新加载成功");
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic Object e(com.yunke.helper.script.rgx.RgxTestMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.d(p1, p2, p3);
    }

    private final Object f(String p33, com.yunke.repository.db.table.AppInstanceModel p34, kotlin.coroutines.Continuation p35)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v1_1;
        if (!(p35 instanceof com.yunke.helper.script.rgx.RgxTestMsg$b)) {
            v1_1 = new com.yunke.helper.script.rgx.RgxTestMsg$b(this, p35);
        } else {
            v1_1 = ((com.yunke.helper.script.rgx.RgxTestMsg$b) p35);
            StringBuilder v2_10 = ((com.yunke.helper.script.rgx.RgxTestMsg$b) p35).c;
            if ((v2_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.rgx.RgxTestMsg$b) p35).c = (v2_10 - -2147483648);
            }
        }
        com.yunke.helper.utils.WindowConsoleLogUtils v1_2;
        int v33_1;
        Boolean v0_13;
        String v3_0;
        String v4_0;
        Boolean v0_5 = v1_1.a;
        String v3_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p33);
                v1_1.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_5) {
                    com.yunke.helper.util.g.Q(com.yunke.helper.UiApp.mContext);
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动微信中，请稍等...");
                    v1_1.c = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_5) {
                        v1_1.c = 3;
                        v0_5 = com.yunke.helper.script.util.WechatScriptUtil.a.l(v1_1);
                        if (v0_5 != v3_5) {
                            if (!((Boolean) v0_5).booleanValue()) {
                                v0_13 = v3_5;
                                v1_1.c = 5;
                                v33_1 = 1;
                                long v26_1 = v1_1;
                                v1_2 = 2000;
                                v3_0 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, "需要点击“我”按钮，然后进入到我的页面", 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, 2094938, 0);
                                v4_0 = v26_1;
                                if (v3_0 != v0_13) {
                                    String v3_1 = ((String) v3_0);
                                    if ((v3_1 != null) && (v3_1.length() != 0)) {
                                        Boolean v0_2 = com.yunke.helper.script.Script.a.n();
                                        com.yunke.helper.utils.WindowConsoleLogUtils v1_4 = new StringBuilder();
                                        v1_4.append("第一步失败：");
                                        v1_4.append(v3_1);
                                        com.yunke.util.j.a(v0_2, v1_4.toString());
                                        Boolean v0_4 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                        com.yunke.helper.utils.WindowConsoleLogUtils v1_7 = new StringBuilder();
                                        v1_7.append("❌ 第一步失败：");
                                        v1_7.append(v3_1);
                                        v0_4.f(v1_7.toString());
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    } else {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("✅ 第一步成功：已点击\'我\'按钮");
                                        v4_0.c = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(v1_2, v4_0) != v0_13) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("第二步：查找\'设置\'按钮...");
                                            v4_0.c = 7;
                                            com.yunke.helper.utils.WindowConsoleLogUtils v1_13 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "设置", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v4_0, 2096990, 0);
                                            if (v1_13 != v0_13) {
                                                v0_5 = v1_13;
                                                Boolean v0_7 = ((String) v0_5);
                                                if ((v0_7 != null) && (v0_7.length() != 0)) {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils v1_16 = com.yunke.helper.script.Script.a.n();
                                                    StringBuilder v2_6 = new StringBuilder();
                                                    v2_6.append("第二步失败：");
                                                    v2_6.append(v0_7);
                                                    com.yunke.util.j.a(v1_16, v2_6.toString());
                                                    com.yunke.helper.utils.WindowConsoleLogUtils v1_18 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                    StringBuilder v2_9 = new StringBuilder();
                                                    v2_9.append("❌ 第二步失败：");
                                                    v2_9.append(v0_7);
                                                    v1_18.f(v2_9.toString());
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                } else {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("✅ 第二步成功：已点击\'设置\'按钮");
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v33_1);
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                v1_1.c = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_5) {
                                } else {
                                    v0_13 = v3_5;
                                }
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_5);
                v3_0 = v0_5;
                v0_13 = v3_5;
                v4_0 = v1_1;
                v33_1 = 1;
                v1_2 = 2000;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_5);
                v4_0 = v1_1;
                v0_13 = v3_5;
                v33_1 = 1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_5);
                v33_1 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_13;
    }

    static synthetic Object g(com.yunke.helper.script.rgx.RgxTestMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.f(p1, p2, p3);
    }

    public final Object d(String p5, com.yunke.repository.db.table.AppInstanceModel p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.rgx.RgxTestMsg$a v0_2;
        if (!(p7 instanceof com.yunke.helper.script.rgx.RgxTestMsg$a)) {
            v0_2 = new com.yunke.helper.script.rgx.RgxTestMsg$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.rgx.RgxTestMsg$a) p7);
            Object v1_2 = ((com.yunke.helper.script.rgx.RgxTestMsg$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.rgx.RgxTestMsg$a) p7).c = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.c = 1;
            v7_1 = this.f(p5, p6, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        ((Boolean) v7_1).getClass();
        return "";
    }
}
