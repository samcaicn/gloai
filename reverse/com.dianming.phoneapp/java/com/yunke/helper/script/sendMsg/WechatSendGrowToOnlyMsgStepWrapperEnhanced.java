package com.yunke.helper.script.sendMsg;
public final class WechatSendGrowToOnlyMsgStepWrapperEnhanced {
    public static final com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced a;
    public static final int b;

    static WechatSendGrowToOnlyMsgStepWrapperEnhanced()
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced.a = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced();
        return;
    }

    private WechatSendGrowToOnlyMsgStepWrapperEnhanced()
    {
        return;
    }

    private final Object A(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p6, kotlin.coroutines.Continuation p7)
    {
        Boolean v6_5;
        if (!(p7 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$g0)) {
            v6_5 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$g0(this, p7);
        } else {
            v6_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$g0) p7);
            StringBuilder v0_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$g0) p7).c;
            if ((v0_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$g0) p7).c = (v0_3 - -2147483648);
            }
        }
        String v7_1 = v6_5.a;
        StringBuilder v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = v6_5.c;
        int v2_0 = 1;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v6_5.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v6_5) == v0_1) {
                return v0_1;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        Boolean v6_7 = d3.c.h(com.yunke.helper.UiApp.mContext);
        if ((v6_7 == null) || (kotlin.text.StringsKt.contains$default(v6_7, "com.tencent.mm", 0, 2, 0) != 1)) {
            v2_0 = 0;
        }
        String v7_5 = com.yunke.helper.script.Script.a.n();
        StringBuilder v0_6 = new StringBuilder();
        v0_6.append("验证微信是否打开: ");
        v0_6.append(v2_0);
        v0_6.append(", 当前包名: ");
        v0_6.append(v6_7);
        com.yunke.util.j.a(v7_5, v0_6.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_0);
    }

    public static final synthetic Object a(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p1, kotlin.coroutines.Continuation p2)
    {
        return p0.n(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p1, kotlin.coroutines.Continuation p2)
    {
        return p0.o(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p1, kotlin.coroutines.Continuation p2)
    {
        return p0.r(p1, p2);
    }

    public static final synthetic Object d(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p1, kotlin.coroutines.Continuation p2)
    {
        return p0.s(p1, p2);
    }

    public static final synthetic Object e(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p1, kotlin.coroutines.Continuation p2)
    {
        return p0.t(p1, p2);
    }

    public static final synthetic Object f(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p1, kotlin.coroutines.Continuation p2)
    {
        return p0.u(p1, p2);
    }

    public static final synthetic Object g(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p1, kotlin.coroutines.Continuation p2)
    {
        return p0.v(p1, p2);
    }

    public static final synthetic Object h(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w(p1);
    }

    public static final synthetic Object i(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, kotlin.coroutines.Continuation p1)
    {
        return p0.x(p1);
    }

    public static final synthetic Object j(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, kotlin.coroutines.Continuation p1)
    {
        return p0.y(p1);
    }

    public static final synthetic Object k(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, kotlin.coroutines.Continuation p1)
    {
        return p0.z(p1);
    }

    public static final synthetic Object l(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p1, kotlin.coroutines.Continuation p2)
    {
        return p0.A(p1, p2);
    }

    private final java.util.List m()
    {
        com.yunke.helper.script.StepExecutionEngine$Step v2 = "进入主页面";
        java.util.List v0_4 = kotlin.collections.CollectionsKt.listOf(new String[] {"打开微信", "进入设置"}));
        com.yunke.helper.script.StepExecutionEngine$Step v1_1 = new com.yunke.helper.script.StepExecutionEngine$Step("打开微信", new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$h(0), new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$i(0), new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$j(0), 3, 0, 0, 96, 0);
        new com.yunke.helper.script.StepExecutionEngine$Step("检查登录状态", new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$k(0), new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$l(0), 0, 2, 0, 0, 104, 0);
        new com.yunke.helper.script.StepExecutionEngine$Step("进入主页面", new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$m(0), new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$n(0), new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$o(0), 3, 0, 0, 96, 0);
        new com.yunke.helper.script.StepExecutionEngine$Step("进入通讯录", new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$p(0), new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$a(0), 0, 2, 0, new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$b(v0_4, 0), 40, 0);
        new com.yunke.helper.script.StepExecutionEngine$Step("进入我", new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$c(0), new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$d(0), 0, 1, 0, 0, 104, 0);
        com.yunke.helper.script.StepExecutionEngine$Step v6_1 = new com.yunke.helper.script.StepExecutionEngine$Step;
        v6_1("进入设置", new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$e(0), new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$f(0), 0, 1, 0, new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$g(0), 40, 0);
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.script.StepExecutionEngine$Step[] {v1_1, v6_1}));
    }

    private final Object n(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.StepExecutionEngine$StepResult$Success v7_5;
        if (!(p8 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$q)) {
            v7_5 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$q(this, p8);
        } else {
            v7_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$q) p8);
            com.yunke.rpa.uni.UiObject v0_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$q) p8).c;
            if ((v0_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$q) p8).c = (v0_4 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$q v3 = v7_5;
        com.yunke.helper.script.StepExecutionEngine$StepResult$Success v7_1 = v3.a;
        String v8_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v0_1 = v3.c;
        if (v0_1 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(5500, v3) != v8_1) {
                com.yunke.helper.script.StepExecutionEngine$StepResult$Success v7_7 = com.yunke.rpa.api.By.a.q("TextView").n0("我");
                v3.c = 2;
                v7_1 = v7_7.l0(1000, v3);
                if (v7_1 != v8_1) {
                    com.yunke.rpa.uni.UiObject v0_6 = ((com.yunke.rpa.uni.UiObject) v7_1);
                    if (v0_6 == null) {
                        return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure("没找到\'我\'按钮");
                    } else {
                        v3.c = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v0_6, 0, 0, v3, 3, 0) == v8_1) {
                            return v8_1;
                        }
                    }
                }
            }
        } else {
            if (v0_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v0_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v0_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                    }
                }
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入我");
        return com.yunke.helper.script.StepExecutionEngine$StepResult$Success.b;
    }

    private final Object o(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.StepExecutionEngine$StepResult$Success v7_5;
        if (!(p8 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$r)) {
            v7_5 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$r(this, p8);
        } else {
            v7_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$r) p8);
            com.yunke.rpa.uni.UiObject v0_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$r) p8).c;
            if ((v0_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$r) p8).c = (v0_4 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$r v3 = v7_5;
        com.yunke.helper.script.StepExecutionEngine$StepResult$Success v7_1 = v3.a;
        String v8_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v0_1 = v3.c;
        if (v0_1 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(5500, v3) != v8_1) {
                com.yunke.helper.script.StepExecutionEngine$StepResult$Success v7_7 = com.yunke.rpa.api.By.a.q("TextView").n0("设置");
                v3.c = 2;
                v7_1 = v7_7.l0(1000, v3);
                if (v7_1 != v8_1) {
                    com.yunke.rpa.uni.UiObject v0_6 = ((com.yunke.rpa.uni.UiObject) v7_1);
                    if (v0_6 == null) {
                        return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure("没找到设置按钮");
                    } else {
                        v3.c = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v0_6, 0, 0, v3, 3, 0) == v8_1) {
                            return v8_1;
                        }
                    }
                }
            }
        } else {
            if (v0_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v0_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v0_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                    }
                }
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入设置");
        return com.yunke.helper.script.StepExecutionEngine$StepResult$Success.b;
    }

    public static synthetic Object q(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.p(p1, p2, p3);
    }

    private final Object r(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.StepExecutionEngine$StepResult$Success v6_2;
        if (!(p7 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$w)) {
            v6_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$w(this, p7);
        } else {
            v6_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$w) p7);
            Object v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$w) p7).c;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$w) p7).c = (v0_2 - -2147483648);
            }
        }
        String v7_1 = v6_2.a;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_0 = v6_2.c;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v6_2.c = 1;
            v7_1 = com.yunke.helper.script.util.WechatScriptUtil.a.a0(v6_2);
            if (v7_1 != v0_1) {
                if (((Boolean) v7_1).booleanValue()) {
                    v6_2.c = 3;
                    if (kotlinx.coroutines.DelayKt.delay(3000, v6_2) == v0_1) {
                        return v0_1;
                    }
                } else {
                    com.yunke.util.j.c("AutoTaskQueueService", "当前没有登录");
                    com.yunke.rpa.api.By.a.U();
                    v6_2.c = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v6_2) != v0_1) {
                        return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure("没有登录");
                    }
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v1_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                    return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure("没有登录");
                } else {
                    if (v1_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                    }
                }
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "微信已登录");
        return com.yunke.helper.script.StepExecutionEngine$StepResult$Success.b;
    }

    private final Object s(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p11, kotlin.coroutines.Continuation p12)
    {
        String v0_5;
        if (!(p12 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$x)) {
            v0_5 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$x(this, p12);
        } else {
            v0_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$x) p12);
            Object v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$x) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$x) p12).d = (v1_2 - -2147483648);
            }
        }
        String v12_8;
        String v12_1 = v0_5.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_5.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            String v12_3 = com.yunke.helper.script.Script.a;
            int v2_1 = v12_3.n();
            String v7_1 = p11.k().getIsCondition();
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append("开始执行群发，isCondition=");
            v8_1.append(v7_1);
            com.yunke.util.j.a(v2_1, v8_1.toString());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p11.k().getIsCondition(), "1")) {
                com.yunke.util.j.a(v12_3.n(), "执行标签群发");
                v0_5.a = p11;
                v0_5.d = 2;
                v12_1 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a.D(v0_5);
                if (v12_1 != v1_1) {
                    String v12_9 = ((String) v12_1);
                    if (android.text.TextUtils.isEmpty(v12_9)) {
                        int v2_10 = p11.i();
                        com.yunke.helper.script.StepExecutionEngine$StepResult$Failure v11_21 = p11.k();
                        v0_5.a = 0;
                        v0_5.d = 3;
                        v12_1 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a.S0(v2_10, v11_21, v0_5);
                        if (v12_1 != v1_1) {
                            v12_8 = ((String) v12_1);
                        } else {
                            return v1_1;
                        }
                    } else {
                        return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure(v12_9);
                    }
                }
            } else {
                com.yunke.util.j.a(v12_3.n(), "执行全部好友发送");
                int v2_8 = p11.i();
                com.yunke.helper.script.StepExecutionEngine$StepResult$Failure v11_19 = p11.k();
                v0_5.d = 1;
                v12_1 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a.A0(v2_8, v11_19, v0_5);
                if (v12_1 != v1_1) {
                    v12_8 = ((String) v12_1);
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 == 2) {
                    p11 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData) v0_5.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    }
                }
            }
        }
        if (v12_8.length() != 0) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_8, "重新进入")) {
                if (!kotlin.text.StringsKt.contains$default(v12_8, "登录", 0, 2, 0)) {
                    if ((!kotlin.text.StringsKt.contains$default(v12_8, "崩溃", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v12_8, "闪退", 0, 2, 0))) {
                        return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure(v12_8);
                    } else {
                        return new com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex(0, v12_8);
                    }
                } else {
                    return new com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo("检查登录状态", v12_8);
                }
            } else {
                return new com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo("进入通讯录", "需要重新进入通讯录列表");
            }
        } else {
            return com.yunke.helper.script.StepExecutionEngine$StepResult$Success.b;
        }
    }

    private final Object t(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p6, kotlin.coroutines.Continuation p7)
    {
        StringBuilder v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$y)) {
            v0_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$y(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$y) p7);
            String v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$y) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$y) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.StepExecutionEngine$StepResult$Failure v7_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$z v2_0 = v0_2.c;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                com.yunke.helper.script.StepExecutionEngine$StepResult$Failure v7_2 = kotlinx.coroutines.Dispatchers.getMain();
                com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$z v2_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$z(p6, 0);
                v0_2.c = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v7_2, v2_2, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (String v6_4) {
            String v6_5 = v6_4.getMessage();
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("打开微信失败: ");
            v0_4.append(v6_5);
            return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure(v0_4.toString());
        }
        return com.yunke.helper.script.StepExecutionEngine$StepResult$Success.b;
    }

    private final Object u(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$a0)) {
            v0_3 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$a0(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$a0) p11);
            boolean v1_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$a0) p11).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$a0) p11).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$a0 v4 = v0_3;
        boolean v10_12;
        String v11_6 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_6);
                int v2_0 = p10.i();
                v4.d = 1;
                v11_6 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v2_0, 0, v4, 2, 0);
                if (v11_6 != v0_1) {
                    if (((Boolean) v11_6).booleanValue()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入通讯录...");
                        boolean v10_20 = com.yunke.rpa.api.By.a.q("TextView").n0("通讯录");
                        v4.d = 2;
                        v11_6 = v10_20.l0(1000, v4);
                        if (v11_6 != v0_1) {
                            boolean v1_5 = ((com.yunke.rpa.uni.UiObject) v11_6);
                            if (!v1_5) {
                                return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure("没找到通讯录按钮");
                            } else {
                                v4.a = v1_5;
                                v4.d = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 3, 0) != v0_1) {
                                    v10_12 = v1_5;
                                    v4.a = v10_12;
                                    v4.d = 4;
                                    if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1000, v4) != v0_1) {
                                        boolean v1_7 = v10_12;
                                        v4.a = 0;
                                        v4.d = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 3, 0) != v0_1) {
                                            v4.d = 6;
                                            if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1000, v4) != v0_1) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "已进入通讯录");
                                                return com.yunke.helper.script.StepExecutionEngine$StepResult$Success.b;
                                            } else {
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
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                        return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure("没有找到主页面");
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v11_6);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v11_6);
                break;
            case 3:
                v10_12 = ((com.yunke.rpa.uni.UiObject) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_6);
                break;
            case 4:
                v10_12 = ((com.yunke.rpa.uni.UiObject) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_6);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v11_6);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v11_6);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "已进入通讯录");
                return com.yunke.helper.script.StepExecutionEngine$StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    private final Object v(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$b0 v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$b0)) {
            v0_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$b0(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$b0) p7);
            Object v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$b0) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$b0) p7).d = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = p6;
            v0_2.d = 1;
            if (com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a.e0(1, v0_2) != v1_1) {
                com.yunke.helper.script.StepExecutionEngine$StepResult$Failure v6_2 = p6.j();
                v0_2.a = 0;
                v0_2.d = 2;
                v7_1 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a.U0(v6_2, v0_2);
                if (v7_1 == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                p6 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        String v7_6 = ((String) v7_1);
        if (v7_6.length() != 0) {
            return new com.yunke.helper.script.StepExecutionEngine$StepResult$Failure(v7_6);
        } else {
            return com.yunke.helper.script.StepExecutionEngine$StepResult$Success.b;
        }
    }

    private final Object w(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$c0)) {
            v0_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$c0(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$c0) p8);
            String v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$c0) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$c0) p8).c = (v1_2 - -2147483648);
            }
        }
        Boolean v8_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        int v4 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_1) {
                Boolean v8_5 = com.yunke.rpa.api.By.a.q("TextView").n0("通讯录");
                v0_2.c = 2;
                v8_1 = v8_5.l0(1000, v0_2);
                if (v8_1 == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v8_1) == null) {
            v4 = 0;
        }
        Boolean v8_10 = com.yunke.helper.script.Script.a.n();
        String v0_5 = new StringBuilder();
        v0_5.append("验证是否在通讯录: ");
        v0_5.append(v4);
        com.yunke.util.j.a(v8_10, v0_5.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4);
    }

    private final Object x(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$d0)) {
            v0_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$d0(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$d0) p8);
            String v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$d0) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$d0) p8).c = (v1_2 - -2147483648);
            }
        }
        Boolean v8_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        int v4 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_1) {
                Boolean v8_5 = com.yunke.rpa.api.By.a.q("TextView").n0("微信");
                v0_2.c = 2;
                v8_1 = v8_5.l0(1000, v0_2);
                if (v8_1 == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v8_1) == null) {
            v4 = 0;
        }
        Boolean v8_10 = com.yunke.helper.script.Script.a.n();
        String v0_5 = new StringBuilder();
        v0_5.append("验证是否在主页面: ");
        v0_5.append(v4);
        com.yunke.util.j.a(v8_10, v0_5.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4);
    }

    private final Object y(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$e0)) {
            v0_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$e0(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$e0) p8);
            String v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$e0) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$e0) p8).c = (v1_2 - -2147483648);
            }
        }
        Boolean v8_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        int v4 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_1) {
                Boolean v8_5 = com.yunke.rpa.api.By.a.q("TextView").n0("我");
                v0_2.c = 2;
                v8_1 = v8_5.l0(1000, v0_2);
                if (v8_1 == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v8_1) == null) {
            v4 = 0;
        }
        Boolean v8_10 = com.yunke.helper.script.Script.a.n();
        String v0_5 = new StringBuilder();
        v0_5.append("验证是否在我: ");
        v0_5.append(v4);
        com.yunke.util.j.a(v8_10, v0_5.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4);
    }

    private final Object z(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$f0)) {
            v0_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$f0(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$f0) p8);
            String v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$f0) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$f0) p8).c = (v1_2 - -2147483648);
            }
        }
        Boolean v8_1 = v0_2.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        int v4 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_1) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备验证设置");
                Boolean v8_7 = com.yunke.rpa.api.By.a.q("TextView").n0("个人资料");
                v0_2.c = 2;
                v8_1 = v8_7.l0(1000, v0_2);
                if (v8_1 == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v8_1) == null) {
            v4 = 0;
        }
        Boolean v8_12 = com.yunke.helper.script.Script.a.n();
        String v0_5 = new StringBuilder();
        v0_5.append("验证是否在设置: ");
        v0_5.append(v4);
        com.yunke.util.j.a(v8_12, v0_5.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4);
    }

    public final Object p(String p26, com.yunke.repository.db.table.AppInstanceModel p27, kotlin.coroutines.Continuation p28)
    {
        int v3_1;
        Throwable v0_0 = p26;
        if (!(p28 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$s)) {
            v3_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$s(this, p28);
        } else {
            v3_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$s) p28);
            int v4_19 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$s) p28).g;
            if ((v4_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$s) p28).g = (v4_19 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$s v12 = v3_1;
        try {
            int v2_0;
            int v2_5;
            StringBuilder v1_9;
            int v6_0;
            StringBuilder v8_15;
            int v9_2;
            int v3_7;
            StringBuilder v17_0;
            Throwable v0_5;
            int v4_16;
            int v4_12;
            int v5_0;
            int v13_1;
            int v2_3 = v12.e;
            int v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            v5_0 = "开始执行 startTaskItem，type=";
            v6_0 = "model";
            switch (v12.g) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v2_3);
                    int v2_1 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a;
                    v2_1.S().clear();
                    v2_1.V().clear();
                    v2_1.Q().clear();
                    v2_1.O().clear();
                    v2_1.D0("");
                    v2_1.C0(com.yunke.util.TaskAutoManager.a.k());
                    if (!android.text.TextUtils.isEmpty(p26)) {
                        int v4_11 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(p26, com.yunke.common.net.entity.TaskEntity));
                        if (v4_11 != 0) {
                            StringBuilder v8_2 = v4_11.getMaterial().getMsgs();
                            if ((v8_2 != null) && (!v8_2.isEmpty())) {
                                v12.a = this;
                                v12.b = p26;
                                v12.c = p27;
                                v12.d = v4_11;
                                v12.g = 1;
                                if (v2_1.H(v4_11, v12) != v3_2) {
                                    v9_2 = this;
                                    v2_0 = v4_11;
                                    v4_12 = p27;
                                    if (!android.text.TextUtils.isEmpty(v2_0.getTaskKey())) {
                                        StringBuilder v8_7 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a;
                                        String v10_0 = v2_0.getTaskKey();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_0, "model.taskKey");
                                        String v10_1 = v8_7.U(v10_0);
                                        if (!v10_1.isEmpty()) {
                                            v8_7.V().addAll(v10_1);
                                            v8_7.S().addAll(v10_1);
                                            StringBuilder v8_10 = com.yunke.helper.script.Script.a.n();
                                            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$v v11_3 = v2_0.getTaskKey();
                                            String v10_2 = v10_1.size();
                                            int v7_1 = new StringBuilder();
                                            v7_1.append("从缓存中加载已发送人员，taskKey=");
                                            v7_1.append(v11_3);
                                            v7_1.append("，人数=");
                                            v7_1.append(v10_2);
                                            com.yunke.util.j.a(v8_10, v7_1.toString());
                                        }
                                    }
                                    StringBuilder v1_5 = com.yunke.helper.script.Script.a.n();
                                    int v7_3 = new StringBuilder();
                                    v7_3.append("任务实体，model==");
                                    v7_3.append(v0_0);
                                    com.yunke.util.j.a(v1_5, v7_3.toString());
                                    v12.a = v9_2;
                                    v12.b = v0_0;
                                    v12.c = v4_12;
                                    v12.d = v2_0;
                                    v12.g = 2;
                                    if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.cleanExpiredTasks(v12) != v3_2) {
                                        v17_0 = v0_0;
                                        StringBuilder v18_0 = v4_12;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "model");
                                        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData v16_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData(v17_0, v18_0, v2_0, 0, 0, 24, 0);
                                        StringBuilder v1_8 = v18_0;
                                        Throwable v0_1 = v9_2.m();
                                        try {
                                            v12.a = v1_8;
                                            v12.b = v2_0;
                                            v12.c = "";
                                            try {
                                                v12.d = 0;
                                                v12.g = 3;
                                                StringBuilder v18_1 = v1_8;
                                                int v19_1 = v2_0;
                                                v1_9 = "开始执行 startTaskItem，type=";
                                                v2_5 = "model";
                                                int v28_1 = "";
                                                int v6_1 = v16_1;
                                                v13_1 = 0;
                                                int v5_1 = v0_1;
                                                try {
                                                    v0_5 = com.yunke.helper.script.StepExecutionEngine.a.e(v5_1, v6_1, 10, 1, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$t.a, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$u.a, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$v.a, v12);
                                                } catch (Throwable v0_3) {
                                                    v6_0 = v28_1;
                                                    v8_15 = v18_1;
                                                    v4_16 = v19_1;
                                                    int v5_3 = com.yunke.helper.script.Script.a;
                                                    int v7_8 = v5_3.n();
                                                    Throwable v0_11 = v0_3.getMessage();
                                                    int v9_6 = new StringBuilder();
                                                    v9_6.append("任务执行异常: ");
                                                    v9_6.append(v0_11);
                                                    com.yunke.util.j.c(v7_8, v9_6.toString());
                                                    if (android.text.TextUtils.isEmpty(v6_0)) {
                                                        v6_0 = "执行失败";
                                                    }
                                                    try {
                                                        Throwable v0_23 = v5_3.n();
                                                        int v5_7 = new StringBuilder();
                                                        v5_7.append(v1_9);
                                                        v5_7.append(v6_0);
                                                        com.yunke.util.j.a(v0_23, v5_7.toString());
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_16, v2_5);
                                                        v12.a = v6_0;
                                                        v12.b = v13_1;
                                                        v12.c = v13_1;
                                                        v12.d = v13_1;
                                                        v12.g = 6;
                                                    } catch (Throwable v0_27) {
                                                        v3_7 = v6_0;
                                                        StringBuilder v1_17 = com.yunke.helper.script.Script.a.n();
                                                        Throwable v0_30 = v0_27.getMessage();
                                                        int v2_10 = new StringBuilder();
                                                        v2_10.append("任务清理过程中发生异常: ");
                                                        v2_10.append(v0_30);
                                                        com.yunke.util.j.c(v1_17, v2_10.toString());
                                                    }
                                                    if (com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a.L0(v4_16, v8_15, v6_0, v12) != v3_2) {
                                                        v3_7 = v6_0;
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "任务结束end");
                                                    } else {
                                                        return v3_2;
                                                    }
                                                } catch (Throwable v0_2) {
                                                    v6_0 = v28_1;
                                                    int v4_15 = v0_2;
                                                    v8_15 = v18_1;
                                                    Throwable v0_6 = v19_1;
                                                    try {
                                                        int v5_5 = com.yunke.helper.script.Script.a.n();
                                                        int v7_10 = new StringBuilder();
                                                        v7_10.append(v1_9);
                                                        v7_10.append(v6_0);
                                                        com.yunke.util.j.a(v5_5, v7_10.toString());
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, v2_5);
                                                        v12.a = v4_15;
                                                        v12.b = v13_1;
                                                        v12.c = v13_1;
                                                        v12.d = v13_1;
                                                        v12.g = 7;
                                                    } catch (Throwable v0_17) {
                                                        int v3_4 = v4_15;
                                                        StringBuilder v1_13 = com.yunke.helper.script.Script.a.n();
                                                        Throwable v0_20 = v0_17.getMessage();
                                                        int v2_8 = new StringBuilder();
                                                        v2_8.append("任务清理过程中发生异常: ");
                                                        v2_8.append(v0_20);
                                                        com.yunke.util.j.c(v1_13, v2_8.toString());
                                                        throw v3_4;
                                                    }
                                                    if (com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a.L0(v0_6, v8_15, v6_0, v12) != v3_2) {
                                                        v3_4 = v4_15;
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "任务结束end");
                                                    } else {
                                                        return v3_2;
                                                    }
                                                }
                                                if (v0_5 != v3_2) {
                                                    v5_0 = "";
                                                    v8_15 = v18_1;
                                                    v4_16 = v19_1;
                                                    try {
                                                        v6_0 = ((String) v0_5);
                                                        try {
                                                            v12.a = v8_15;
                                                            v12.b = v4_16;
                                                            v12.c = v6_0;
                                                            v12.g = 4;
                                                        } catch (Throwable v0_3) {
                                                        }
                                                        if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1500, v12) != v3_2) {
                                                            try {
                                                                Throwable v0_33 = com.yunke.helper.script.Script.a.n();
                                                                int v5_9 = new StringBuilder();
                                                                v5_9.append(v1_9);
                                                                v5_9.append(v6_0);
                                                                com.yunke.util.j.a(v0_33, v5_9.toString());
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_16, v2_5);
                                                                v12.a = v6_0;
                                                                v12.b = v13_1;
                                                                v12.c = v13_1;
                                                                v12.g = 5;
                                                            } catch (Throwable v0_36) {
                                                                v3_7 = v6_0;
                                                                v1_17 = com.yunke.helper.script.Script.a.n();
                                                                v0_30 = v0_36.getMessage();
                                                                v2_10 = new StringBuilder();
                                                            }
                                                            if (com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a.L0(v4_16, v8_15, v6_0, v12) != v3_2) {
                                                                v3_7 = v6_0;
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "任务结束end");
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        } else {
                                                            return v3_2;
                                                        }
                                                    } catch (Throwable v0_3) {
                                                        v6_0 = v5_0;
                                                    } catch (Throwable v0_7) {
                                                        v4_15 = v0_7;
                                                        v0_6 = v4_16;
                                                        v6_0 = v5_0;
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            } catch (Throwable v0_3) {
                                                v18_1 = "开始执行 startTaskItem，type=";
                                                v19_1 = "model";
                                                v1_9 = v5_1;
                                                v2_5 = v6_1;
                                                v28_1 = 0;
                                                v13_1 = 10;
                                            } catch (Throwable v0_2) {
                                                v18_1 = "开始执行 startTaskItem，type=";
                                                v19_1 = "model";
                                                v1_9 = v5_1;
                                                v2_5 = v6_1;
                                                v28_1 = 0;
                                                v13_1 = 10;
                                            }
                                        } catch (Throwable v0_3) {
                                            v18_1 = v1_8;
                                            v19_1 = v2_0;
                                            v1_9 = "开始执行 startTaskItem，type=";
                                            v2_5 = "model";
                                            v28_1 = "";
                                            v13_1 = 0;
                                        } catch (Throwable v0_2) {
                                            v18_1 = v1_8;
                                            v19_1 = v2_0;
                                            v1_9 = "开始执行 startTaskItem，type=";
                                            v2_5 = "model";
                                            v28_1 = "";
                                            v13_1 = 0;
                                        }
                                    } else {
                                        return v3_2;
                                    }
                                } else {
                                    return v3_2;
                                }
                            } else {
                                StringBuilder v1_22 = new StringBuilder();
                                v1_22.append("发送内容为空");
                                v1_22.append(p26);
                                return v1_22.toString();
                            }
                        } else {
                            int v2_14 = new StringBuilder();
                            v2_14.append("没有配置内容");
                            v2_14.append(p26);
                            return v2_14.toString();
                        }
                    } else {
                        return "没有配置内容";
                    }
                case 1:
                    Throwable v0_52 = ((com.yunke.common.net.entity.TaskEntity) v12.d);
                    v4_12 = ((com.yunke.repository.db.table.AppInstanceModel) v12.c);
                    StringBuilder v8_21 = ((String) v12.b);
                    v9_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced) v12.a);
                    kotlin.ResultKt.throwOnFailure(v2_3);
                    v2_0 = v0_52;
                    v0_0 = v8_21;
                    break;
                case 2:
                    Throwable v0_50 = ((com.yunke.common.net.entity.TaskEntity) v12.d);
                    v4_12 = ((com.yunke.repository.db.table.AppInstanceModel) v12.c);
                    StringBuilder v8_19 = ((String) v12.b);
                    v9_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced) v12.a);
                    kotlin.ResultKt.throwOnFailure(v2_3);
                    v2_0 = v0_50;
                    v17_0 = v8_19;
                    break;
                case 3:
                    int v13_5 = ((String) v12.c);
                    v4_16 = ((com.yunke.common.net.entity.TaskEntity) v12.b);
                    v8_15 = ((com.yunke.repository.db.table.AppInstanceModel) v12.a);
                    kotlin.ResultKt.throwOnFailure(v2_3);
                    v0_5 = v2_3;
                    v1_9 = "开始执行 startTaskItem，type=";
                    v2_5 = "model";
                    v5_0 = v13_5;
                    v13_1 = 0;
                    break;
                case 4:
                    int v13_3 = ((String) v12.c);
                    v4_16 = ((com.yunke.common.net.entity.TaskEntity) v12.b);
                    v8_15 = ((com.yunke.repository.db.table.AppInstanceModel) v12.a);
                    kotlin.ResultKt.throwOnFailure(v2_3);
                    v1_9 = "开始执行 startTaskItem，type=";
                    v2_5 = "model";
                    v6_0 = v13_3;
                    v13_1 = 0;
                    break;
                case 5:
                    v3_7 = ((String) v12.a);
                    kotlin.ResultKt.throwOnFailure(v2_3);
                    break;
                case 6:
                    v3_7 = ((String) v12.a);
                    kotlin.ResultKt.throwOnFailure(v2_3);
                    break;
                case 7:
                    v3_4 = ((Throwable) v12.a);
                    kotlin.ResultKt.throwOnFailure(v2_3);
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Throwable v0_3) {
            v1_9 = v5_0;
            v2_5 = v6_0;
            v6_0 = v13_1;
            v13_1 = 0;
        } catch (Throwable v0_48) {
            v4_15 = v0_48;
            v0_6 = v4_16;
            v1_9 = v5_0;
            v2_5 = v6_0;
            v6_0 = v13_1;
            v13_1 = 0;
        } catch (Throwable v0_36) {
        } catch (Throwable v0_27) {
        } catch (Throwable v0_17) {
        } catch (Throwable v0_14) {
            v4_15 = v0_14;
            v0_6 = v4_16;
        }
        return v3_7;
    }
}
