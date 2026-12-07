package com.yunke.helper.newScript.wechat;
public final class WechatGroupScriptUtil {
    public static final com.yunke.helper.newScript.wechat.WechatGroupScriptUtil a;
    public static final int b;

    static WechatGroupScriptUtil()
    {
        com.yunke.helper.newScript.wechat.WechatGroupScriptUtil.a = new com.yunke.helper.newScript.wechat.WechatGroupScriptUtil();
        return;
    }

    private WechatGroupScriptUtil()
    {
        return;
    }

    public static synthetic Object d(com.yunke.helper.newScript.wechat.WechatGroupScriptUtil p0, String p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 2;
        }
        return p0.c(p1, p2, p3);
    }

    public final Object a(com.yunke.common.net.request.TaskCompleteBody p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$a(p4, 0), p5);
    }

    public final Object b(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$b)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$b(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$b) p9);
            long v1_6 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$b) p9).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$b) p9).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$b v4 = v0_3;
        kotlin.Unit v9_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v4.c;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            kotlin.Unit v9_5 = com.yunke.rpa.api.By.a.q("TextView").n0("微信").w0(1);
            v4.c = 1;
            v9_1 = v9_5.l0(1000, v4);
            if (v9_1 != v0_1) {
                long v1_5 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v1_5 == 0) {
                    v4.c = 3;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v4) == v0_1) {
                        return v0_1;
                    }
                } else {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 3, 0) != v0_1) {
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object c(String p28, int p29, kotlin.coroutines.Continuation p30)
    {
        com.yunke.helper.newScript.wechat.WechatGroupScriptUtil v2_0;
        int v1_1;
        if (!(p30 instanceof com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$c)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$c(this, p30);
        } else {
            v1_1 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$c) p30);
            com.yunke.helper.newScript.wechat.WechatGroupScriptUtil v2_2 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$c) p30).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$c) p30).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v13_1;
        int v13_0;
        int v14_2;
        String v11_5;
        int v14_3;
        com.yunke.helper.newScript.wechat.WechatGroupScriptUtil v15_1;
        Object v0_2;
        int v1_2;
        int v14_0;
        int v4_1;
        int v14_4;
        int v4_0;
        Object v0_3;
        int v13_2;
        int v30_1;
        Object v0_7 = v1_1.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_7);
                if (1 > p29) {
                    return 0;
                } else {
                    v4_1 = p29;
                    v13_1 = v1_1;
                    v15_1 = v2_0;
                    v14_2 = 1;
                    v0_2 = 0;
                    v1_2 = p28;
                    if (v14_2 <= 1) {
                        v30_1 = 0;
                        v0_3 = v4_1;
                        v4_0 = v14_2;
                        long v5_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        StringBuilder v6_6 = new StringBuilder();
                        v6_6.append("第");
                        v6_6.append(v4_0);
                        v6_6.append("轮搜索群聊：");
                        v6_6.append(v1_2);
                        v5_6.f(v6_6.toString());
                        if (b3.h.d()) {
                            v13_1.a = v15_1;
                            v13_1.b = v1_2;
                            v13_1.c = v0_3;
                            v13_1.d = v4_0;
                            v13_1.g = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v13_1) != v3_0) {
                                v14_3 = v1_2;
                                v1_1 = v13_1;
                                v13_2 = v0_3;
                                v1_1.a = v15_1;
                                v1_1.b = v14_3;
                                v1_1.c = v13_2;
                                v1_1.d = v4_0;
                                v1_1.g = 4;
                                if (com.yunke.helper.script.WechatGetCustomerInfoScript.a.c(v14_3, v1_1) != v3_0) {
                                    v1_1.a = v15_1;
                                    v1_1.b = v14_3;
                                    v1_1.c = v13_2;
                                    v1_1.d = v4_0;
                                    v1_1.g = 5;
                                    int v23 = v1_1;
                                    int v18_0 = v14_3;
                                    v0_7 = com.yunke.helper.script.util.WechatScriptUtil.q0(com.yunke.helper.script.util.WechatScriptUtil.a, v18_0, 0, 0, 0, 1, v23, 14, 0);
                                    if (v0_7 != v3_0) {
                                        v14_4 = v18_0;
                                        v1_1 = v23;
                                        com.yunke.rpa.uni.UiObject v17_2 = ((com.yunke.rpa.uni.UiObject) v0_7);
                                        if (v17_2 != null) {
                                            v1_1.a = v15_1;
                                            v1_1.b = v14_4;
                                            v1_1.c = v13_2;
                                            v1_1.d = v4_0;
                                            v1_1.g = 6;
                                            int v20_1 = v1_1;
                                            if (com.yunke.rpa.uni.UiObject.B(v17_2, 0, 0, v20_1, 3, 0) != v3_0) {
                                                v1_1 = v20_1;
                                                v1_1.a = v15_1;
                                                v1_1.b = v14_4;
                                                v1_1.c = v13_2;
                                                v1_1.d = v4_0;
                                                v1_1.g = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                    Object v0_22 = com.yunke.rpa.api.By.a.A("信息");
                                                    v1_1.a = v15_1;
                                                    v1_1.b = v14_4;
                                                    v1_1.c = v13_2;
                                                    v1_1.d = v4_0;
                                                    v1_1.g = 8;
                                                    v0_7 = v0_22.l0(5000, v1_1);
                                                    if (v0_7 != v3_0) {
                                                        com.yunke.rpa.uni.UiObject v17_4 = ((com.yunke.rpa.uni.UiObject) v0_7);
                                                        if (v17_4 != null) {
                                                            v1_1.a = v15_1;
                                                            v1_1.b = v14_4;
                                                            v1_1.c = v13_2;
                                                            v1_1.d = v4_0;
                                                            v1_1.g = 9;
                                                            int v20_2 = v1_1;
                                                            if (com.yunke.rpa.uni.UiObject.B(v17_4, 0, 0, v20_2, 3, 0) != v3_0) {
                                                                v1_1 = v20_2;
                                                                v1_1.a = v15_1;
                                                                v1_1.b = v14_4;
                                                                v1_1.c = v13_2;
                                                                v1_1.d = v4_0;
                                                                v1_1.g = 10;
                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                                    Object v0_30 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群聊名称").w0(1);
                                                                    v1_1.a = v15_1;
                                                                    v1_1.b = v14_4;
                                                                    v1_1.c = v13_2;
                                                                    v1_1.d = v4_0;
                                                                    v1_1.g = 11;
                                                                    v0_7 = v0_30.l0(5000, v1_1);
                                                                    if (v0_7 != v3_0) {
                                                                        if (v0_7 != null) {
                                                                            return v30_1;
                                                                        } else {
                                                                            v0_2 = kotlin.TuplesKt.to(kotlin.coroutines.jvm.internal.Boxing.boxInt(3), "未进入群信息页");
                                                                            v11_5 = v1_1;
                                                                            v1_2 = v14_4;
                                                                            if (v4_0 == v13_2) {
                                                                                return v0_2;
                                                                            } else {
                                                                                v14_2 = (v4_0 + 1);
                                                                                v4_1 = v13_2;
                                                                                v13_1 = v11_5;
                                                                            }
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            v0_2 = kotlin.TuplesKt.to(kotlin.coroutines.jvm.internal.Boxing.boxInt(3), "未找到聊天信息入口");
                                                            v11_5 = v1_1;
                                                            v1_2 = v14_4;
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            Object v0_33 = kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
                                            long v5_20 = new StringBuilder();
                                            v5_20.append("群聊搜索失败:");
                                            v5_20.append(v14_4);
                                            v0_2 = kotlin.TuplesKt.to(v0_33, v5_20.toString());
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            v11_5 = v13_1;
                            v13_2 = v0_3;
                            v0_2 = kotlin.TuplesKt.to(kotlin.coroutines.jvm.internal.Boxing.boxInt(2), "打开微信搜索失败");
                        }
                    } else {
                        Object v0_4;
                        v30_1 = 0;
                        String v11_0 = com.yunke.helper.script.Script.a.n();
                        if (v0_2 == null) {
                            v0_4 = 0;
                        } else {
                            v0_4 = ((String) v0_2.getSecond());
                        }
                        long v5_1 = new StringBuilder();
                        v5_1.append("---进群信息页：第");
                        v5_1.append(v14_2);
                        v5_1.append("轮重试（回首页复位）群=");
                        v5_1.append(v1_2);
                        v5_1.append(" 上轮失败=");
                        v5_1.append(v0_4);
                        com.yunke.util.j.c(v11_0, v5_1.toString());
                        try {
                            com.yunke.helper.script.util.WechatScriptUtil.a.h0();
                        } catch (Object v0_9) {
                            long v5_3 = com.yunke.helper.script.Script.a.n();
                            Object v0_10 = v0_9.getMessage();
                            StringBuilder v6_4 = new StringBuilder();
                            v6_4.append("---enterGroupInfoPage复位异常---");
                            v6_4.append(v0_10);
                            com.yunke.util.j.c(v5_3, v6_4.toString());
                        }
                        v13_1.a = v15_1;
                        v13_1.b = v1_2;
                        v13_1.c = v4_1;
                        v13_1.d = v14_2;
                        v13_1.g = 1;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v13_1) != v3_0) {
                            v14_0 = v1_2;
                            v1_1 = v13_1;
                            v13_0 = v4_1;
                            v4_0 = v14_2;
                            v1_1.a = v15_1;
                            v1_1.b = v14_0;
                            v1_1.c = v13_0;
                            v1_1.d = v4_0;
                            v1_1.g = 2;
                            if (v15_1.b(v1_1) != v3_0) {
                                v0_3 = v13_0;
                                v13_1 = v1_1;
                                v1_2 = v14_0;
                            } else {
                            }
                        } else {
                        }
                    }
                }
            case 1:
                v4_0 = v1_1.d;
                v13_0 = v1_1.c;
                v14_0 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v30_1 = 0;
                break;
            case 2:
                v4_0 = v1_1.d;
                v13_0 = v1_1.c;
                v14_0 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v30_1 = 0;
                break;
            case 3:
                v4_0 = v1_1.d;
                v13_2 = v1_1.c;
                v14_3 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v30_1 = 0;
                break;
            case 4:
                v4_0 = v1_1.d;
                v13_2 = v1_1.c;
                v14_3 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v30_1 = 0;
                break;
            case 5:
                v4_0 = v1_1.d;
                v13_2 = v1_1.c;
                v14_4 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v30_1 = 0;
                break;
            case 6:
                v4_0 = v1_1.d;
                v13_2 = v1_1.c;
                v14_4 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v30_1 = 0;
                break;
            case 7:
                v4_0 = v1_1.d;
                v13_2 = v1_1.c;
                v14_4 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v30_1 = 0;
                break;
            case 8:
                v4_0 = v1_1.d;
                v13_2 = v1_1.c;
                v14_4 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v30_1 = 0;
                break;
            case 9:
                v4_0 = v1_1.d;
                v13_2 = v1_1.c;
                v14_4 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v30_1 = 0;
                break;
            case 10:
                v4_0 = v1_1.d;
                v13_2 = v1_1.c;
                v14_4 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v30_1 = 0;
                break;
            case 11:
                v4_0 = v1_1.d;
                v13_2 = v1_1.c;
                v14_4 = ((String) v1_1.b);
                v15_1 = ((com.yunke.helper.newScript.wechat.WechatGroupScriptUtil) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v30_1 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final void e(String p3, boolean p4)
    {
        String v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskKey");
        String v0_3 = new com.yunke.common.net.request.TaskCompleteBody();
        v0_3.setUserId(com.yunke.common.i.d().getUserId());
        v0_3.setTaskKey(p3);
        if (p4 == null) {
            v4_1 = -1;
        } else {
            v4_1 = 3;
        }
        v0_3.setDoStatus(v4_1);
        com.yunke.common.net.d.with().O0(v0_3).enqueue(new com.yunke.helper.newScript.wechat.WechatGroupScriptUtil$pushTaskResult$1(p3));
        String v3_2 = com.yunke.util.GsonUtils.a.d(v0_3);
        String v4_5 = new StringBuilder();
        v4_5.append("---任务上报---");
        v4_5.append(v3_2);
        com.yunke.util.j.a("WechatGroupScript", v4_5.toString());
        return;
    }

    public final Object f(String p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.common.net.request.TaskCompleteBody v0_1 = new com.yunke.common.net.request.TaskCompleteBody();
        v0_1.setUserId(com.yunke.login.l0.C().userId);
        v0_1.setDoStatus(3);
        v0_1.setTaskKey(p3);
        kotlin.Unit v3_1 = this.a(v0_1, p4);
        if (v3_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v3_1;
        }
    }
}
