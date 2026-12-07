package com.yunke.helper.script;
public final class WechatAutomaticFriendVerificationSuspendScript {
    public static final com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript a = None;
    private static java.util.List b = None;
    private static java.util.List c = None;
    private static final String d = "";
    private static volatile boolean e = False;
    private static volatile int f = 0;
    private static final int g = 20;
    private static final java.util.Map h;
    private static com.yunke.repository.model.TiktokSendActionModel i;
    private static String j;
    private static String k;
    private static int l;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState m;
    private static int n;
    public static final int o;

    static WechatAutomaticFriendVerificationSuspendScript()
    {
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript();
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.b = new java.util.ArrayList();
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c = new java.util.ArrayList();
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.d = "我通过了你的朋友验证请求，";
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.h = new java.util.LinkedHashMap();
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.j = "";
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.k = "";
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.m = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.o = 8;
        return;
    }

    private WechatAutomaticFriendVerificationSuspendScript()
    {
        return;
    }

    public static final synthetic Object A(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, String p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2, com.yunke.common.net.entity.FriendVerificationTemplateModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.t0(p1, p2, p3, p4);
    }

    public static final synthetic Object B(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.v0(p1);
    }

    public static final synthetic Object C(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.w0(p1, p2);
    }

    public static final synthetic Object D(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, String p1, long p2, long p4, kotlin.jvm.functions.Function0 p6, kotlin.coroutines.Continuation p7)
    {
        return p0.x0(p1, p2, p4, p6, p7);
    }

    private final Object F(String p21, kotlin.coroutines.Continuation p22)
    {
        int v2_1;
        if (!(p22 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$b)) {
            v2_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$b(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$b) p22);
            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_32 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$b) p22).f;
            if ((v3_32 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$b) p22).f = (v3_32 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$b v6 = v2_1;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_0;
        int v13_1;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_14;
        int v4_23;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v8_0;
        int v1_1;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_25;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_16;
        int v4_15;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v9_2;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_21;
        int v1_7;
        int v4_6;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v8_2;
        int v4_16;
        int v2_2;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v8_3;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_9;
        int v1_6 = v6.d;
        int v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v6.a = this;
                v1_1 = p21;
                v6.b = p21;
                v6.f = 1;
                v3_0 = this.G(v6);
                if (v3_0 != v2_3) {
                    v8_0 = this;
                    if (!((Boolean) v3_0).booleanValue()) {
                        if (v1_1.length() <= 0) {
                            v2_2 = 1;
                            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_6 = com.yunke.helper.script.Script.a.n();
                            int v4_1 = new StringBuilder();
                            v4_1.append("输入框内容为空");
                            v4_1.append(v1_1);
                            v4_1.append("----可能为图片或者视频");
                            com.yunke.util.j.c(v3_6, v4_1.toString());
                        } else {
                            v6.a = v8_0;
                            v6.b = v1_1;
                            v6.f = 2;
                            if (v8_0.d0(2000, v6) != v2_3) {
                                v3_9 = v1_1;
                                int v1_5 = com.yunke.rpa.api.By.a.q("EditText");
                                v6.a = v8_0;
                                v6.b = v3_9;
                                v6.f = 3;
                                v1_6 = v1_5.l0(100, v6);
                                if (v1_6 != v2_3) {
                                    if (v1_6 != 0) {
                                        v1_7 = 1;
                                        int v4_5 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(v1_7);
                                        v6.a = v8_0;
                                        v6.b = v3_9;
                                        v6.f = 6;
                                        v4_6 = v4_5.l0(2000, v6);
                                        if (v4_6 != v2_3) {
                                            int v4_7 = ((com.yunke.rpa.uni.UiObject) v4_6);
                                            if (v4_7 != 0) {
                                                v4_7.s();
                                                v6.a = v8_0;
                                                v6.b = v3_9;
                                                v6.c = v4_7;
                                                v6.f = 7;
                                                v9_2 = 500;
                                                if (v8_0.d0(500, v6) != v2_3) {
                                                    v13_1 = v8_0;
                                                    v8_2 = v3_9;
                                                    v3_14 = v4_7;
                                                    v6.a = v13_1;
                                                    v6.b = v8_2;
                                                    v6.c = 0;
                                                    v6.f = 8;
                                                    if (v3_14.N0(v8_2, v6) != v2_3) {
                                                        v3_16 = v8_2;
                                                        v8_3 = v13_1;
                                                        int v4_11 = com.yunke.helper.script.Script.a.n();
                                                        int v5_7 = new StringBuilder();
                                                        v5_7.append("输入框内容");
                                                        v5_7.append(v3_16);
                                                        com.yunke.util.j.c(v4_11, v5_7.toString());
                                                        v6.a = v8_3;
                                                        v6.b = 0;
                                                        v6.f = 9;
                                                        if (v8_3.d0(1000, v6) != v2_3) {
                                                            v3_21 = v8_3;
                                                            int v4_14 = com.yunke.rpa.api.By.a.q("Button").r0("发送");
                                                            v6.a = v3_21;
                                                            v6.f = 10;
                                                            v4_15 = v4_14.l0(1500, v6);
                                                            if (v4_15 != v2_3) {
                                                                v4_16 = ((com.yunke.rpa.uni.UiObject) v4_15);
                                                                if (v4_16 != 0) {
                                                                    com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v9_3 = v3_21;
                                                                    com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_22 = v4_16;
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "发送按钮点击成功");
                                                                    v6.a = v9_3;
                                                                    v6.f = 13;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_22, 0, 0, v6, 3, 0) != v2_3) {
                                                                        v3_25 = v9_3;
                                                                        v6.a = 0;
                                                                        v6.f = 14;
                                                                        if (v3_25.d0(1500, v6) != v2_3) {
                                                                            v2_2 = v1_7;
                                                                        } else {
                                                                            return v2_3;
                                                                        }
                                                                    } else {
                                                                        return v2_3;
                                                                    }
                                                                } else {
                                                                    com.yunke.rpa.api.By.a.F0();
                                                                    v6.a = v3_21;
                                                                    v6.f = 11;
                                                                    if (v3_21.d0(v9_2, v6) != v2_3) {
                                                                        int v4_22 = com.yunke.rpa.api.By.a.q("Button").n0("发送");
                                                                        v6.a = v3_21;
                                                                        v6.f = 12;
                                                                        v4_23 = v4_22.l0(50, v6);
                                                                        if (v4_23 != v2_3) {
                                                                            v4_16 = ((com.yunke.rpa.uni.UiObject) v4_23);
                                                                            if (v4_16 != 0) {
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                            }
                                                                        } else {
                                                                            return v2_3;
                                                                        }
                                                                    } else {
                                                                        return v2_3;
                                                                    }
                                                                }
                                                            } else {
                                                                return v2_3;
                                                            }
                                                        } else {
                                                            return v2_3;
                                                        }
                                                    } else {
                                                        return v2_3;
                                                    }
                                                } else {
                                                    return v2_3;
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                            return v2_3;
                                        }
                                    } else {
                                        int v1_9 = com.yunke.rpa.api.By.a.z("切换到键盘");
                                        v6.a = v8_0;
                                        v6.b = v3_9;
                                        v6.f = 4;
                                        v1_6 = v1_9.l0(500, v6);
                                        if (v1_6 != v2_3) {
                                            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v9_1 = v3_9;
                                            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v10 = v8_0;
                                            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_11 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                            if (v3_11 == null) {
                                                v1_7 = 1;
                                            } else {
                                                v6.a = v10;
                                                v6.b = v9_1;
                                                v6.f = 5;
                                                v1_7 = 1;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_11, 0, 0, v6, 3, 0) == v2_3) {
                                                    return v2_3;
                                                }
                                            }
                                            v3_9 = v9_1;
                                            v8_0 = v10;
                                        } else {
                                            return v2_3;
                                        }
                                    }
                                } else {
                                    return v2_3;
                                }
                            } else {
                                return v2_3;
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    return v2_3;
                }
            case 1:
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_40 = ((String) v6.b);
                v8_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v3_0 = v1_6;
                v1_1 = v3_40;
                break;
            case 2:
                v3_9 = ((String) v6.b);
                v8_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 3:
                v3_9 = ((String) v6.b);
                v8_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 4:
                v3_9 = ((String) v6.b);
                v8_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 5:
                v3_9 = ((String) v6.b);
                v8_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_7 = 1;
                break;
            case 6:
                v3_9 = ((String) v6.b);
                v8_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v4_6 = v1_6;
                v1_7 = 1;
                break;
            case 7:
                v3_14 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v8_2 = ((String) v6.b);
                v13_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v9_2 = 500;
                v1_7 = 1;
                break;
            case 8:
                v3_16 = ((String) v6.b);
                v8_3 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v9_2 = 500;
                v1_7 = 1;
                break;
            case 9:
                v3_21 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v9_2 = 500;
                v1_7 = 1;
                break;
            case 10:
                v3_21 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v9_2 = 500;
                v4_15 = v1_6;
                v1_7 = 1;
                break;
            case 11:
                v3_21 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_7 = 1;
                break;
            case 12:
                v3_21 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v4_23 = v1_6;
                v1_7 = 1;
                break;
            case 13:
                v3_25 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_7 = 1;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_7 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_2);
    }

    private final Object G(kotlin.coroutines.Continuation p3)
    {
        String v3_0 = com.yunke.helper.script.Script.a;
        boolean v0 = v3_0.h();
        if (v0) {
            String v1_1 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.n;
            if (v1_1 == null) {
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.n = (v1_1 + 1);
                com.yunke.util.j.c(v3_0.n(), "任务主动中断");
                com.yunke.helper.task.m4.O1();
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    private final Object H(java.util.List p27, com.yunke.common.net.AutoMaticFriendVerificationModel p28, String p29, kotlin.coroutines.Continuation p30)
    {
        String v3_0;
        String v2_1;
        if (!(p30 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$c)) {
            v3_0 = this;
            v2_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$c(this, p30);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$c) p30);
            String v3_24 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$c) p30).j;
            if ((v3_24 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$c) p30).j = (v3_24 - -2147483648);
                v3_0 = this;
            }
        }
        java.util.Map v15_0;
        String v0_26;
        boolean v5_1;
        String v11_9;
        java.util.Map v12_0;
        String v13_7;
        java.util.Map v12_1;
        boolean v5_3;
        String v6_21;
        String v14_6;
        String v10_9;
        String v10_0;
        String v13_9;
        String v0_8 = v2_1.h;
        String v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v5_0 = v2_1.j;
        int v9_5 = 0;
        if (!v5_0) {
            kotlin.ResultKt.throwOnFailure(v0_8);
            if (!p27.isEmpty()) {
                String v0_19 = new java.util.ArrayList();
                v5_1 = p27.iterator();
                v12_0 = p29;
                v10_0 = v0_19;
                v15_0 = v3_0;
                v0_26 = p28;
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "消息列表为空，直接返回");
                return p27;
            }
        } else {
            if (v5_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v5_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.g);
                v10_9 = ((com.yunke.common.net.entity.ContentModel) v2_1.f);
                String v11_12 = ((java.util.Iterator) v2_1.e);
                v12_1 = ((java.util.List) v2_1.d);
                v13_9 = ((String) v2_1.c);
                v14_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v2_1.b);
                v15_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                v6_21 = v11_12;
                String v20_6 = ((String) v0_8);
                int v7_15 = v20_6;
                v5_3.element = kotlin.text.StringsKt.replace$default(((String) v5_3.element), "{当前时间}", v20_6, 0, 4, 0);
                String v0_36 = com.yunke.helper.script.Script.a.n();
                StringBuilder v8_15 = new StringBuilder();
                v8_15.append("替换{当前时间} -> ");
                v8_15.append(v7_15);
                com.yunke.util.j.a(v0_36, v8_15.toString());
                v11_9 = v10_9;
                v10_0 = v12_1;
                v12_0 = v13_9;
                v13_7 = v5_3;
                v5_1 = v6_21;
                int v7_3;
                String v0_37 = com.yunke.helper.script.Script.a;
                String v6_23 = v0_37.n();
                int v7_0 = com.yunke.util.GsonUtils.a.d(v14_6.getVariables());
                StringBuilder v8_1 = new StringBuilder();
                v8_1.append("data.variables 内容: ");
                v8_1.append(v7_0);
                com.yunke.util.j.a(v6_23, v8_1.toString());
                String v6_0 = v0_37.n();
                int v7_2 = v14_6.getVariables();
                if (v7_2 == 0) {
                    v7_3 = 0;
                } else {
                    v7_3 = v7_2.size();
                }
                StringBuilder v8_3 = new StringBuilder();
                v8_3.append("data.variables 大小: ");
                v8_3.append(v7_3);
                com.yunke.util.j.a(v6_0, v8_3.toString());
                int v27_1;
                int v24_0;
                String v0_1;
                String v6_1 = v14_6.getVariables();
                if (v6_1 == null) {
                    v27_1 = v2_1;
                    v24_0 = v4_1;
                    v0_1 = 0;
                } else {
                    if (v6_1.isEmpty()) {
                        v27_1 = v2_1;
                        v24_0 = v4_1;
                        com.yunke.util.j.a(v0_37.n(), "data.variables 不为空但内容为空");
                    } else {
                        String v0_4 = v6_1.entrySet().iterator();
                        while (v0_4.hasNext()) {
                            String v6_4 = ((java.util.Map$Entry) v0_4.next());
                            int v7_7 = ((String) v6_4.getKey());
                            String v20_1 = ((String) v6_4.getValue());
                            String v6_6 = com.yunke.helper.script.Script.a;
                            StringBuilder v8_4 = v6_6.n();
                            v27_1 = v2_1;
                            v24_0 = v4_1;
                            int v9_4 = kotlin.text.StringsKt.contains$default(((CharSequence) v13_7.element), v7_7, 0, 2, 0);
                            String v2_8 = new StringBuilder();
                            v2_8.append("检查变量 ");
                            v2_8.append(v7_7);
                            v2_8.append(" 是否在内容中: ");
                            v2_8.append(v9_4);
                            com.yunke.util.j.a(v8_4, v2_8.toString());
                            if (kotlin.text.StringsKt.contains$default(((CharSequence) v13_7.element), v7_7, 0, 2, 0)) {
                                String v3_8 = v20_1;
                                v13_7.element = kotlin.text.StringsKt.replace$default(((String) v13_7.element), v7_7, v20_1, 0, 4, 0);
                                String v2_16 = v6_6.n();
                                String v4_5 = new StringBuilder();
                                v4_5.append("替换变量 ");
                                v4_5.append(v7_7);
                                v4_5.append(" -> ");
                                v4_5.append(v3_8);
                                com.yunke.util.j.a(v2_16, v4_5.toString());
                            }
                            v2_1 = v27_1;
                            v4_1 = v24_0;
                        }
                        v27_1 = v2_1;
                        v24_0 = v4_1;
                        String v0_7 = com.yunke.helper.script.Script.a.n();
                        String v2_3 = v13_7.element;
                        String v3_3 = new StringBuilder();
                        v3_3.append("变量处理后的内容: ");
                        v3_3.append(v2_3);
                        com.yunke.util.j.a(v0_7, v3_3.toString());
                    }
                    v0_1 = kotlin.Unit.INSTANCE;
                }
                if (v0_1 != null) {
                    String v0_15 = com.yunke.helper.script.LanTuSettingsManager.a.d();
                    String v2_19 = com.yunke.helper.script.Script.a;
                    String v3_12 = v2_19.n();
                    String v4_8 = com.yunke.util.GsonUtils.a.d(v0_15);
                    String v6_10 = new StringBuilder();
                    v6_10.append("岚图变量内容: ");
                    v6_10.append(v4_8);
                    com.yunke.util.j.a(v3_12, v6_10.toString());
                    if (v0_15.isEmpty()) {
                        v9_5 = 0;
                        com.yunke.util.j.a(v2_19.n(), "岚图变量为空，跳过岚图变量替换");
                    } else {
                        String v0_20 = v0_15.entrySet().iterator();
                        while (v0_20.hasNext()) {
                            String v2_34 = ((java.util.Map$Entry) v0_20.next());
                            String v3_22 = ((String) v2_34.getKey());
                            String v20_4 = ((String) v2_34.getValue());
                            if (kotlin.text.StringsKt.contains$default(((CharSequence) v13_7.element), v3_22, 0, 2, 0)) {
                                String v6_22 = v20_4;
                                v13_7.element = kotlin.text.StringsKt.replace$default(((String) v13_7.element), v3_22, v20_4, 0, 4, 0);
                                String v2_42 = com.yunke.helper.script.Script.a.n();
                                StringBuilder v8_13 = new StringBuilder();
                                v8_13.append("替换岚图变量 ");
                                v8_13.append(v3_22);
                                v8_13.append(" -> ");
                                v8_13.append(v6_22);
                                com.yunke.util.j.a(v2_42, v8_13.toString());
                            }
                        }
                        v9_5 = 0;
                        String v0_22 = com.yunke.helper.script.Script.a.n();
                        String v2_22 = v13_7.element;
                        String v3_15 = new StringBuilder();
                        v3_15.append("岚图变量处理后的内容: ");
                        v3_15.append(v2_22);
                        com.yunke.util.j.a(v0_22, v3_15.toString());
                    }
                    String v0_23 = new com.yunke.common.net.entity.ContentModel(0, 0, 0, 0, 15, 0);
                    v0_23.setType(v11_9.getType());
                    v0_23.setContent(((String) v13_7.element));
                    v0_23.setDesc(v11_9.getDesc());
                    v10_0.add(v0_23);
                    String v0_25 = com.yunke.helper.script.Script.a.n();
                    String v2_28 = v13_7.element;
                    String v3_17 = new StringBuilder();
                    v3_17.append("文本消息变量替换完成，处理后内容: ");
                    v3_17.append(v2_28);
                    com.yunke.util.j.a(v0_25, v3_17.toString());
                    v2_1 = v27_1;
                    v0_26 = v14_6;
                    v4_1 = v24_0;
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "data.variables 为 null，跳过变量替换");
                }
            }
        }
        while (v5_1.hasNext()) {
            String v11_2 = ((com.yunke.common.net.entity.ContentModel) v5_1.next());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_2.getType(), "1")) {
                int v24_1 = v4_1;
                String v6_12 = v10_0;
                StringBuilder v8_6 = v11_2;
                int v7 = 0;
                v6_12.add(v8_6);
                String v3_20 = com.yunke.helper.script.Script.a.n();
                String v4_12 = v8_6.getType();
                StringBuilder v8_8 = new StringBuilder();
                v8_8.append("非文本消息，类型: ");
                v8_8.append(v4_12);
                v8_8.append("，直接添加");
                com.yunke.util.j.a(v3_20, v8_8.toString());
                v4_1 = v24_1;
                v10_0 = v6_12;
            } else {
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v19_2;
                int v7_12;
                String v6_18;
                StringBuilder v8_11;
                String v13_3 = new kotlin.jvm.internal.Ref$ObjectRef();
                v13_3.element = v11_2.getContent();
                com.yunke.helper.script.Script v16 = com.yunke.helper.script.Script.a;
                String v14_2 = v16.n();
                String v6_13 = v13_3.element;
                int v7_10 = new StringBuilder();
                v7_10.append("处理文本消息变量替换，原始内容: ");
                v7_10.append(v6_13);
                com.yunke.util.j.a(v14_2, v7_10.toString());
                if (!kotlin.text.StringsKt.contains$default(((CharSequence) v13_3.element), "{客户昵称}", v9_5, 2, 0)) {
                    v6_18 = v10_0;
                    v8_11 = v11_2;
                    v7_12 = v13_3;
                    v19_2 = v15_0;
                } else {
                    v8_11 = v11_2;
                    v6_18 = v10_0;
                    v19_2 = v15_0;
                    v7_12 = v13_3;
                    v7_12.element = kotlin.text.StringsKt.replace$default(((String) v13_3.element), "{客户昵称}", v12_0, 0, 4, 0);
                    String v10_3 = v16.n();
                    String v11_6 = new StringBuilder();
                    v11_6.append("替换{客户昵称} -> ");
                    v11_6.append(v12_0);
                    com.yunke.util.j.a(v10_3, v11_6.toString());
                }
                if (!kotlin.text.StringsKt.contains$default(((CharSequence) v7_12.element), "{当前时间}", v9_5, 2, 0)) {
                    v14_6 = v0_26;
                    v13_7 = v7_12;
                    v11_9 = v8_11;
                    v15_0 = v19_2;
                    v10_0 = v6_18;
                } else {
                    String v10_8 = v19_2;
                    v2_1.a = v10_8;
                    v2_1.b = v0_26;
                    v2_1.c = v12_0;
                    v2_1.d = v6_18;
                    v2_1.e = v5_1;
                    v2_1.f = v8_11;
                    v2_1.g = v7_12;
                    v2_1.j = 1;
                    String v13_8 = v10_8.O(v2_1);
                    if (v13_8 != v4_1) {
                        v14_6 = v0_26;
                        v15_0 = v10_8;
                        v0_8 = v13_8;
                        v10_9 = v8_11;
                        v13_9 = v12_0;
                        v12_1 = v6_18;
                        v6_21 = v5_1;
                        v5_3 = v7_12;
                    } else {
                        return v4_1;
                    }
                }
            }
        }
        String v6_11 = v10_0;
        String v0_28 = com.yunke.helper.script.Script.a.n();
        String v1_1 = v6_11.size();
        String v2_31 = new StringBuilder();
        v2_31.append("消息变量替换处理完成，总数: ");
        v2_31.append(v1_1);
        com.yunke.util.j.a(v0_28, v2_31.toString());
        return v6_11;
    }

    private final Object I(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$d)) {
            v2_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$d(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$d) p18);
            com.yunke.rpa.uni.UiObject v3_27 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$d) p18).e;
            if ((v3_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$d) p18).e = (v3_27 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$d v6 = v2_1;
        com.yunke.rpa.uni.UiObject v3_14;
        Object v1_16;
        Object v1_25;
        com.yunke.rpa.uni.UiObject v3_6;
        com.yunke.rpa.uni.UiObject v3_2;
        long v4_1;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v15;
        com.yunke.rpa.uni.UiObject v10_0;
        com.yunke.rpa.uni.UiObject v3_12;
        com.yunke.rpa.uni.UiObject v3_3;
        com.yunke.rpa.uni.UiObject v3_26;
        Object v1_14 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_14);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入通讯录页面");
                Object v1_46 = com.yunke.rpa.api.By.a.q("TextView").n0("通讯录");
                v6.a = this;
                v6.e = 1;
                v1_14 = v1_46.l0(1000, v6);
                if (v1_14 != v2_2) {
                    v15 = this;
                    v3_26 = ((com.yunke.rpa.uni.UiObject) v1_14);
                    if (v3_26 == null) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        v6.a = v15;
                        v6.b = v3_26;
                        v6.e = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v3_26, 0, 0, v6, 3, 0) != v2_2) {
                            v4_1 = v15;
                            v6.a = v4_1;
                            v6.b = v3_26;
                            v6.e = 3;
                            if (v4_1.d0(1000, v6) != v2_2) {
                                Object v1_4 = v4_1;
                                v6.a = v1_4;
                                v6.b = 0;
                                v6.e = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v3_26, 0, 0, v6, 3, 0) != v2_2) {
                                    v3_2 = v1_4;
                                    v6.a = v3_2;
                                    v6.e = 5;
                                    if (v3_2.d0(1000, v6) != v2_2) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入新朋友列表");
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "进入新朋友列表");
                                        Object v1_13 = com.yunke.rpa.api.By.a.q("TextView").n0("新的朋友");
                                        v6.a = v3_2;
                                        v6.e = 6;
                                        v1_14 = v1_13.l0(1000, v6);
                                        if (v1_14 != v2_2) {
                                            Object v1_15 = ((com.yunke.rpa.uni.UiObject) v1_14);
                                            v6.a = v3_2;
                                            v6.b = v1_15;
                                            v6.e = 7;
                                            if (v3_2.d0(1000, v6) != v2_2) {
                                                v3_3 = v1_15;
                                                v1_16 = v3_2;
                                                if (v3_3 == null) {
                                                    v6.a = v1_16;
                                                    v6.b = 0;
                                                    v6.e = 10;
                                                    com.yunke.rpa.uni.UiObject v3_5 = v1_16.X(v6);
                                                    if (v3_5 != v2_2) {
                                                        v3_6 = v1_16;
                                                        v1_14 = v3_5;
                                                        if (!((Boolean) v1_14).booleanValue()) {
                                                            v6.a = v3_6;
                                                            v6.e = 11;
                                                            v1_14 = v3_6.Y(v6);
                                                            if (v1_14 != v2_2) {
                                                                v10_0 = v3_6;
                                                                if (!((Boolean) v1_14).booleanValue()) {
                                                                    com.yunke.rpa.uni.UiObject v3_9 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/g_9").w0(1);
                                                                    v6.a = v10_0;
                                                                    v6.e = 12;
                                                                    v1_14 = com.yunke.rpa.uni.BySelector.m0(v3_9, 0, v6, 1, 0);
                                                                    if (v1_14 != v2_2) {
                                                                        com.yunke.rpa.uni.UiObject v3_11 = ((com.yunke.rpa.uni.UiObject) v1_14);
                                                                        if (v3_11 == null) {
                                                                            v1_25 = 0;
                                                                            if (v1_25 != null) {
                                                                                v6.a = 0;
                                                                                v6.e = 14;
                                                                                if (v10_0.d0(1000, v6) != v2_2) {
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            } else {
                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到id--g_9");
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                            }
                                                                        } else {
                                                                            v6.a = v10_0;
                                                                            v6.e = 13;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_11, 0, 0, v6, 3, 0) != v2_2) {
                                                                                v3_12 = v10_0;
                                                                                v1_25 = kotlin.Unit.INSTANCE;
                                                                                v10_0 = v3_12;
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    v6.a = v1_16;
                                                    v6.b = 0;
                                                    v6.e = 8;
                                                    if (com.yunke.rpa.uni.UiObject.B(v3_3, 0, 0, v6, 3, 0) != v2_2) {
                                                        v3_14 = v1_16;
                                                        v6.a = 0;
                                                        v6.e = 9;
                                                        if (v3_14.d0(1000, v6) != v2_2) {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击新朋友按钮");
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
                    return v2_2;
                }
            case 1:
                com.yunke.rpa.uni.UiObject v3_30 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                v15 = v3_30;
                break;
            case 2:
                v3_26 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v4_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 3:
                v3_26 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v4_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 4:
                v3_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 5:
                v3_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 6:
                v3_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 7:
                v3_3 = ((com.yunke.rpa.uni.UiObject) v6.b);
                long v4_14 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                v1_16 = v4_14;
                break;
            case 8:
                v3_14 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 10:
                v3_6 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 11:
                v3_6 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 12:
                com.yunke.rpa.uni.UiObject v3_17 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                v10_0 = v3_17;
                break;
            case 13:
                v3_12 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_14);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object J(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$e)) {
            v2_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$e(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$e) p18);
            Boolean v3_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$e) p18).e;
            if ((v3_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$e) p18).e = (v3_10 - -2147483648);
            }
        }
        Boolean v3_1;
        Boolean v3_8;
        Boolean v3_11;
        int v4_5;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$e v6 = v2_1;
        Boolean v1_7 = v6.c;
        String v2_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Boolean v3_4 = v6.e;
        if (v3_4 == null) {
            kotlin.ResultKt.throwOnFailure(v1_7);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "开始查找\'我\'按钮");
            Boolean v1_12 = com.yunke.rpa.api.By.a.q("TextView").n0("我");
            v6.a = this;
            v6.e = 1;
            v1_7 = v1_12.l0(1000, v6);
            if (v1_7 != v2_4) {
                v3_8 = this;
                Boolean v1_13 = ((com.yunke.rpa.uni.UiObject) v1_7);
                if (v1_13 == null) {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "未找到\'我\'按钮");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到\'我\'按钮，执行点击");
                    v6.a = v3_8;
                    v6.b = v1_13;
                    v6.e = 2;
                    v3_11 = v1_13;
                    if (com.yunke.rpa.uni.UiObject.B(v3_11, 0, 0, v6, 3, 0) != v2_4) {
                        v4_5 = v3_8;
                        v6.a = v4_5;
                        v6.b = v3_11;
                        v6.e = 3;
                        if (v4_5.d0(1000, v6) != v2_4) {
                            Boolean v1_20 = v4_5;
                            v6.a = v1_20;
                            v6.b = 0;
                            v6.e = 4;
                            if (com.yunke.rpa.uni.UiObject.B(v3_11, 0, 0, v6, 3, 0) != v2_4) {
                                v3_1 = v1_20;
                                v6.a = 0;
                                v6.e = 5;
                                if (v3_1.d0(1000, v6) == v2_4) {
                                    return v2_4;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v3_4 == 1) {
                v3_8 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
            } else {
                if (v3_4 == 2) {
                    v3_11 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    v4_5 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                    kotlin.ResultKt.throwOnFailure(v1_7);
                } else {
                    if (v3_4 == 3) {
                        v3_11 = ((com.yunke.rpa.uni.UiObject) v6.b);
                        v4_5 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                        kotlin.ResultKt.throwOnFailure(v1_7);
                    } else {
                        if (v3_4 == 4) {
                            v3_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                            kotlin.ResultKt.throwOnFailure(v1_7);
                        } else {
                            if (v3_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v1_7);
                            }
                        }
                    }
                }
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "成功点击\'我\'按钮");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object K(String p18, com.yunke.helper.script.wechat.WechatShareScript$ShareType p19, kotlin.coroutines.Continuation p20)
    {
        StringBuilder v3_1;
        if (!(p20 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$f)) {
            v3_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$f(this, p20);
        } else {
            v3_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$f) p20);
            Object v4_29 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$f) p20).f;
            if ((v4_29 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$f) p20).f = (v4_29 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$f v7 = v3_1;
        try {
            Object v4_20;
            Object v0_2;
            Object v0_4;
            Object v0_5;
            kotlin.jvm.internal.Ref$BooleanRef v11_1;
            Object v4_14;
            Object v4_10;
            int v20_1;
            Object v2_4 = v7.d;
            StringBuilder v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (v7.f) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    Object v2_30 = com.yunke.helper.script.Script.a;
                    Object v4_30 = v2_30.n();
                    int v8_7 = p19.b();
                    int v9_7 = new StringBuilder();
                    v20_1 = 0;
                    v9_7.append("快速发送图片/视频: ");
                    v9_7.append(p18);
                    v9_7.append(", 类型: ");
                    v9_7.append(v8_7);
                    com.yunke.util.j.a(v4_30, v9_7.toString());
                    int v8_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "mContext");
                    v0_2 = com.yunke.helper.script.wechat.WechatShareScript.a.g(v8_1, new java.io.File(p18), p19.b());
                    if (v0_2 != null) {
                        Object v2_0 = v2_30.n();
                        Object v4_2 = new StringBuilder();
                        v4_2.append("uri==");
                        v4_2.append(v0_2);
                        com.yunke.util.j.c(v2_0, v4_2.toString());
                        v7.a = v0_2;
                        v7.f = 1;
                        if (this.d0(500, v7) != v3_2) {
                            Object v2_3 = com.yunke.rpa.api.By.a.q("EditText");
                            v7.a = v0_2;
                            v7.f = 2;
                            v2_4 = v2_3.l0(100, v7);
                            if (v2_4 != v3_2) {
                                if (v2_4 != null) {
                                    v4_10 = v0_2;
                                    v0_4 = new kotlin.jvm.internal.Ref$BooleanRef();
                                    Object v2_10 = com.yunke.rpa.api.By.a.q("EditText");
                                    v7.a = v4_10;
                                    v7.b = v0_4;
                                    v7.f = 5;
                                    v2_4 = v2_10.l0(1000, v7);
                                    if (v2_4 != v3_2) {
                                        Object v2_11 = ((com.yunke.rpa.uni.UiObject) v2_4);
                                        if (v2_11 == null) {
                                            boolean v14_1 = v0_4.element;
                                        } else {
                                            Object v4_11 = v4_10.toString();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_11, "uri.toString()");
                                            v7.a = v0_4;
                                            v7.b = v2_11;
                                            v7.f = 6;
                                            if (v2_11.N0(v4_11, v7) != v3_2) {
                                                v4_14 = v0_4;
                                                v0_5 = v2_11;
                                                v7.a = v4_14;
                                                v7.b = v0_5;
                                                v7.f = 7;
                                                if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1000, v7) != v3_2) {
                                                    Object v2_18 = com.yunke.rpa.api.By.a.q("Button").n0("发送").w0(1);
                                                    v7.a = v4_14;
                                                    v7.b = v0_5;
                                                    v7.f = 8;
                                                    v2_4 = v2_18.l0(3000, v7);
                                                    if (v2_4 != v3_2) {
                                                        v11_1 = v0_5;
                                                        v0_4 = v4_14;
                                                        Object v2_19 = ((com.yunke.rpa.uni.UiObject) v2_4);
                                                        if (v2_19 == null) {
                                                        } else {
                                                            Object v4_18 = com.yunke.rpa.api.By.a.q("Button").n0("取消").w0(1);
                                                            v7.a = v0_4;
                                                            v7.b = v11_1;
                                                            v7.c = v2_19;
                                                            v7.f = 9;
                                                            Object v4_19 = com.yunke.rpa.uni.BySelector.m0(v4_18, 0, v7, 1, 0);
                                                            if (v4_19 != v3_2) {
                                                                v4_20 = v2_19;
                                                                v2_4 = v4_19;
                                                                if (((com.yunke.rpa.uni.UiObject) v2_4) == null) {
                                                                    v7.a = v0_4;
                                                                    v7.b = 0;
                                                                    v7.c = 0;
                                                                    v7.f = 11;
                                                                    v2_4 = v11_1.N0("", v7);
                                                                    if (v2_4 != v3_2) {
                                                                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(((Boolean) v2_4).booleanValue());
                                                                    } else {
                                                                        return v3_2;
                                                                    }
                                                                } else {
                                                                    v7.a = v0_4;
                                                                    v7.b = v11_1;
                                                                    v7.c = 0;
                                                                    v7.f = 10;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v4_20, 0, 0, v7, 3, 0) != v3_2) {
                                                                        v0_4.element = 1;
                                                                    } else {
                                                                        return v3_2;
                                                                    }
                                                                }
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v3_2;
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            } else {
                                                return v3_2;
                                            }
                                        }
                                    } else {
                                        return v3_2;
                                    }
                                } else {
                                    Object v2_6 = com.yunke.rpa.api.By.a.z("切换到键盘");
                                    v7.a = v0_2;
                                    v7.f = 3;
                                    v2_4 = v2_6.l0(500, v7);
                                    if (v2_4 != v3_2) {
                                        Object v4_9 = ((com.yunke.rpa.uni.UiObject) v2_4);
                                        if (v4_9 == null) {
                                        } else {
                                            v7.a = v0_2;
                                            v7.f = 4;
                                            if (com.yunke.rpa.uni.UiObject.B(v4_9, 0, 0, v7, 3, 0) != v3_2) {
                                            } else {
                                                return v3_2;
                                            }
                                        }
                                    } else {
                                        return v3_2;
                                    }
                                }
                            } else {
                                return v3_2;
                            }
                        } else {
                            return v3_2;
                        }
                    } else {
                        com.yunke.util.j.c(v2_30.n(), "插入 MediaStore 失败，无法获取 Uri");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                case 1:
                    v0_2 = ((android.net.Uri) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v20_1 = 0;
                    break;
                case 2:
                    v0_2 = ((android.net.Uri) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v20_1 = 0;
                    break;
                case 3:
                    v0_2 = ((android.net.Uri) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v20_1 = 0;
                    break;
                case 4:
                    v0_2 = ((android.net.Uri) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v20_1 = 0;
                    break;
                case 5:
                    v0_4 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.b);
                    v4_10 = ((android.net.Uri) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v20_1 = 0;
                    break;
                case 6:
                    v0_5 = ((com.yunke.rpa.uni.UiObject) v7.b);
                    v4_14 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v20_1 = 0;
                    break;
                case 7:
                    v0_5 = ((com.yunke.rpa.uni.UiObject) v7.b);
                    v4_14 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v20_1 = 0;
                    break;
                case 8:
                    v0_5 = ((com.yunke.rpa.uni.UiObject) v7.b);
                    v4_14 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v20_1 = 0;
                    break;
                case 9:
                    Object v0_18 = ((com.yunke.rpa.uni.UiObject) v7.c);
                    Object v4_24 = ((com.yunke.rpa.uni.UiObject) v7.b);
                    long v5_15 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v11_1 = v4_24;
                    v20_1 = 0;
                    v4_20 = v0_18;
                    v0_4 = v5_15;
                    break;
                case 10:
                    v0_4 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v20_1 = 0;
                    break;
                case 11:
                    v0_4 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v20_1 = 0;
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object v0_9) {
            v20_1 = 0;
            Object v2_28 = com.yunke.helper.script.Script.a.n();
            Object v0_10 = v0_9.getMessage();
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append("快速发送图片/视频异常: ");
            v3_4.append(v0_10);
            com.yunke.util.j.c(v2_28, v3_4.toString());
            v14_1 = v20_1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_1);
    }

    static synthetic Object L(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, String p1, com.yunke.helper.script.wechat.WechatShareScript$ShareType p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.c;
        }
        return p0.K(p1, p2, p3);
    }

    private final Object M(com.yunke.common.net.AutoMaticFriendVerificationModel p50, kotlin.coroutines.Continuation p51)
    {
        String v1_2;
        StringBuilder v2_0;
        if (!(p51 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$g)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$g(this, p51);
        } else {
            v1_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$g) p51);
            StringBuilder v2_64 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$g) p51).o;
            if ((v2_64 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$g) p51).o = (v2_64 - -2147483648);
                v2_0 = this;
            }
        }
        long v14_4;
        String v8_8;
        long v14_5;
        int v0_93;
        int v4_19;
        String v1_1;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6_31;
        long v14_8;
        int v0_95;
        int v0_22;
        int v4_21;
        long v14_9;
        int v0_97;
        StringBuilder v2_2;
        int v5_0;
        int v0_25;
        String v8_16;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6_36;
        int v4_25;
        int v0_100;
        int v20_1;
        int v0_27;
        String v8_18;
        StringBuilder v2_6;
        int v12_0;
        String v1_10;
        int v12_1;
        StringBuilder v2_8;
        String v8_20;
        int v12_2;
        int v20_6;
        int v12_3;
        int v0_32;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_3;
        String v1_13;
        int v0_106;
        StringBuilder v2_12;
        int v12_5;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_6;
        int v12_7;
        int v12_9;
        int v0_38;
        int v0_112;
        int v12_10;
        int v0_184;
        int v12_11;
        int v0_114;
        int v0_186;
        String v1_21;
        int v0_189;
        int v28_0;
        int v0_191;
        int v0_120;
        int v0_192;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6_0;
        int v21_0;
        String v29_1;
        int v10_4;
        int v21_3;
        String v8_42;
        int v0_198;
        int v21_5;
        StringBuilder v2_32;
        StringBuilder v30_1;
        int v0_130;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_30;
        StringBuilder v2_39;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_33;
        int v12_33;
        String v19_0;
        java.util.List v22_1;
        java.util.List v9_0;
        java.util.List v9_1;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6_4;
        java.util.List v9_2;
        java.util.List v9_3;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6_7;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6_9;
        java.util.List v9_7;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6_12;
        int v0_74;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_46;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6_14;
        int v4_2;
        int v0_4;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_47;
        java.util.List v9_12;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_48;
        int v23_2;
        java.util.List v9_13;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6_16;
        int v0_6;
        java.util.List v9_14;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6_17;
        int v4_5;
        int v0_80;
        int v4_6;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6_19;
        int v0_82;
        int v0_11;
        int v4_9;
        String v8_0;
        String v8_1;
        String v8_2;
        int v4_11;
        String v8_3;
        String v8_4;
        long v14_0;
        long v14_1;
        int v0_88;
        int v4_14;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6_27;
        long v14_2;
        int v0_17;
        StringBuilder v2_67;
        int v4_16;
        int v0_73 = v1_2.m;
        String v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_7 = "发消息";
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_44 = "未找到";
        int v10_18 = "查询新朋友";
        String v11_18 = "android.widget.TextView";
        int v13_2 = "重新进入";
        StringBuilder v15_4 = "";
        switch (v1_2.o) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_73);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("查询新朋友");
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "findFriend 开始查找好友验证列表");
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.j = "";
                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.m);
                v0_198 = p50;
                v4_25 = v1_2;
                v6_36 = v2_0;
                v1_21 = 0;
                v4_25.a = v6_36;
                v4_25.b = v0_198;
                v4_25.c = 0;
                v4_25.d = 0;
                v4_25.e = 0;
                v4_25.h = v1_21;
                v4_25.o = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v4_25) != v3_0) {
                    v4_21 = v0_198;
                    v0_192 = v1_21;
                    v1_2 = v4_25;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查找ListView...");
                    String v8_53 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1);
                    v1_2.a = v6_36;
                    v1_2.b = v4_21;
                    v1_2.h = v0_192;
                    v1_2.o = 2;
                    v14_1 = v6_36;
                    v12_11 = v7_44;
                    String v8_54 = v8_53.l0(2000, v1_2);
                    if (v8_54 != v3_0) {
                        v1_21 = v0_192;
                        v0_191 = v8_54;
                        v8_20 = v4_21;
                        v4_19 = v1_2;
                        int v0_199 = ((com.yunke.rpa.uni.UiObject) v0_191);
                        if (v0_199 != 0) {
                            java.util.List v9_47 = com.yunke.helper.script.Script.a.n();
                            com.yunke.common.net.entity.FriendVerificationTemplateModel v6_38 = v0_199.p();
                            com.yunke.common.net.entity.FriendVerificationTemplateModel v7_50 = new StringBuilder();
                            com.yunke.helper.script.Script v50_7 = v0_199;
                            v7_50.append("找到ListView，子元素数量: ");
                            v7_50.append(v6_38);
                            com.yunke.util.j.a(v9_47, v7_50.toString());
                            v7_46 = v50_7;
                            v6_27 = v4_19;
                            v4_2 = v50_7.p();
                            v0_130 = 0;
                            if (v0_130 >= v4_2) {
                                int v17 = 2;
                                StringBuilder v2 = this;
                                v4_25 = v6_27;
                                v0_198 = v8_20;
                                v7_44 = v12_11;
                                v6_36 = v14_1;
                            } else {
                                v6_27.a = v14_1;
                                v6_27.b = v8_20;
                                v6_27.c = v7_46;
                                v6_27.d = 0;
                                v6_27.e = 0;
                                v6_27.h = v1_21;
                                v6_27.i = v4_2;
                                v6_27.j = v0_130;
                                v6_27.o = 3;
                                java.util.List v9_50 = v14_1.G(v6_27);
                                if (v9_50 != v3_0) {
                                    v1_13 = v0_130;
                                    v0_189 = v9_50;
                                    v9_14 = v8_20;
                                    v8_18 = v7_46;
                                    v7_48 = v1_21;
                                    if (!((Boolean) v0_189).booleanValue()) {
                                        int v0_205 = v8_18.o(v1_13);
                                        if (v0_205 != 0) {
                                            int v0_206;
                                            StringBuilder v2_69 = com.yunke.rpa.api.By.a;
                                            com.yunke.helper.script.Script v50_8 = v7_48;
                                            v19_0 = v12_11;
                                            v20_6 = v10_18;
                                            int v10_21 = v0_205.N(v2_69.q("android.widget.Button").n0("查看"));
                                            if (v10_21 != 0) {
                                                v0_206 = v10_21;
                                            } else {
                                                v0_206 = v0_205.N(v2_69.q("android.widget.Button").n0("接受"));
                                            }
                                            int v10_22;
                                            StringBuilder v2_72 = com.yunke.helper.script.Script.a;
                                            com.yunke.common.net.entity.FriendVerificationTemplateModel v7_53 = v2_72.n();
                                            if (v0_206 != 0) {
                                                v10_22 = 0;
                                            } else {
                                                v10_22 = 1;
                                            }
                                            com.yunke.util.j.a(v7_53, String.valueOf(v10_22));
                                            if (v0_206 != 0) {
                                                v6_27.a = v14_1;
                                                v6_27.b = v9_14;
                                                v6_27.c = v8_18;
                                                v6_27.d = v0_206;
                                                v6_27.h = 0;
                                                v6_27.i = v4_2;
                                                v6_27.j = v1_13;
                                                v6_27.o = 4;
                                                StringBuilder v2_75 = v14_1.v0(v6_27);
                                                if (v2_75 != v3_0) {
                                                    v7_47 = v8_18;
                                                    v8_42 = v4_2;
                                                    v4_16 = v0_206;
                                                    v0_186 = v2_75;
                                                    v2_67 = v1_13;
                                                    v1_2 = v6_27;
                                                    v6_31 = 0;
                                                    if (((Boolean) v0_186).booleanValue()) {
                                                        int v4_31;
                                                        v12_33 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                        int v0_210 = new com.yunke.common.net.entity.FriendVerificationTemplateModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
                                                        v12_33.element = v0_210;
                                                        int v10_25 = com.yunke.helper.task.TaskId.get().autoTerraceId;
                                                        com.yunke.helper.script.Script v50_9 = v4_16;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_25, "get().autoTerraceId");
                                                        v0_210.setThirdUserId(v10_25);
                                                        int v0_212 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v12_33.element);
                                                        int v4_28 = com.yunke.helper.task.TaskId.get().autoTerraceName;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_28, "get().autoTerraceName");
                                                        v0_212.setThirdUserName(v4_28);
                                                        if (!com.yunke.util.TaskAutoManager.a.k()) {
                                                            v4_31 = 2;
                                                        } else {
                                                            v4_31 = 1;
                                                        }
                                                        ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v12_33.element).setExecuteType(v4_31);
                                                        ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v12_33.element).setAppLocalityId(String.valueOf(System.currentTimeMillis()));
                                                        if ((android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.FriendVerificationTemplateModel) v12_33.element).getThirdUserId())) || (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.FriendVerificationTemplateModel) v12_33.element).getThirdUserName()))) {
                                                            int v0_227 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v12_33.element);
                                                            int v4_33 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.i;
                                                            if (v4_33 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                v4_33 = 0;
                                                            }
                                                            v0_227.setThirdUserId(v4_33.getId());
                                                            int v0_230 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v12_33.element);
                                                            int v4_35 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.i;
                                                            if (v4_35 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                v4_35 = 0;
                                                            }
                                                            v0_230.setThirdUserName(v4_35.getName());
                                                        }
                                                        v4_14 = (v50_9.l().left - ((v50_9.l().right - v50_9.l().left) * 2));
                                                        v0_184 = (v50_9.l().top + ((v50_9.l().bottom - v50_9.l().top) / 2));
                                                        v1_2.a = v14_1;
                                                        v1_2.b = v9_14;
                                                        v1_2.c = v7_47;
                                                        v1_2.d = v12_33;
                                                        v1_2.h = v6_31;
                                                        v1_2.i = v8_42;
                                                        v1_2.j = v2_67;
                                                        v1_2.k = v4_14;
                                                        v1_2.l = v0_184;
                                                        int v21_13 = v2_67;
                                                        v1_2.o = 5;
                                                        if (com.yunke.rpa.api.By.a.P(v4_14, v0_184, v1_2) != v3_0) {
                                                            v2_2 = v6_31;
                                                            v6_0 = v21_13;
                                                            int v10_1 = com.yunke.helper.script.Script.a.n();
                                                            v21_0 = v13_2;
                                                            int v13_1 = new StringBuilder();
                                                            v13_1.append(v4_14);
                                                            v13_1.append("--");
                                                            v13_1.append(v0_184);
                                                            com.yunke.util.j.a(v10_1, v13_1.toString());
                                                            v1_2.a = v14_1;
                                                            v1_2.b = v9_14;
                                                            v1_2.c = v7_47;
                                                            v1_2.d = v12_33;
                                                            v1_2.h = v2_2;
                                                            v1_2.i = v8_42;
                                                            v1_2.j = v6_0;
                                                            v1_2.o = 6;
                                                            v0_4 = v6_0;
                                                            if (v14_1.d0(2500, v1_2) != v3_0) {
                                                                v9_0 = v7_47;
                                                                v4_2 = v8_42;
                                                                v8_0 = v12_33;
                                                                v12_0 = v9_14;
                                                                v6_4 = v2_2;
                                                                com.yunke.common.net.entity.FriendVerificationTemplateModel v7_0 = com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_NAME;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "ID_CONTACT_INFO_NAME");
                                                                StringBuilder v2_4 = com.yunke.rpa.api.By.a.X(v7_0);
                                                                v1_2.a = v14_1;
                                                                v1_2.b = v12_0;
                                                                v1_2.c = v9_0;
                                                                v1_2.d = v8_0;
                                                                v1_2.h = v6_4;
                                                                v1_2.i = v4_2;
                                                                v1_2.j = v0_4;
                                                                v1_2.o = 7;
                                                                int v10_3 = v6_4;
                                                                StringBuilder v2_5 = v2_4.l0(1000, v1_2);
                                                                if (v2_5 != v3_0) {
                                                                    v1_1 = v0_4;
                                                                    v0_6 = v2_5;
                                                                    v2_6 = v1_2;
                                                                    v6_7 = v10_3;
                                                                    int v0_8;
                                                                    int v0_7 = ((com.yunke.rpa.uni.UiObject) v0_6);
                                                                    if (v0_7 == 0) {
                                                                        v0_8 = 0;
                                                                    } else {
                                                                        v0_8 = v0_7.Q0();
                                                                    }
                                                                    v2_6.a = v14_1;
                                                                    v2_6.b = v12_0;
                                                                    v2_6.c = v9_0;
                                                                    v2_6.d = v8_0;
                                                                    v2_6.e = v0_8;
                                                                    v2_6.h = v6_7;
                                                                    v2_6.i = v4_2;
                                                                    v2_6.j = v1_1;
                                                                    v2_6.o = 8;
                                                                    com.yunke.rpa.api.By v45 = v2_6;
                                                                    StringBuilder v2_7 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "前往验证", 0, 0, 0, 1500, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v45, 2096110, 0);
                                                                    if (v2_7 != v3_0) {
                                                                        v7_3 = v12_0;
                                                                        v12_1 = v9_0;
                                                                        v9_1 = v8_0;
                                                                        v8_1 = v0_8;
                                                                        v0_11 = v2_7;
                                                                        v2_8 = v45;
                                                                        int v0_12 = ((CharSequence) v0_11);
                                                                        if ((v0_12 != 0) && (v0_12.length() != 0)) {
                                                                            v10_4 = v1_1;
                                                                            v1_2 = v2_8;
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入了验证页");
                                                                            int v0_21 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_1.element);
                                                                            v1_2.a = v14_1;
                                                                            v1_2.b = v7_3;
                                                                            v1_2.c = v12_1;
                                                                            v1_2.d = v9_1;
                                                                            v1_2.e = 0;
                                                                            v1_2.h = v6_7;
                                                                            v1_2.i = v4_2;
                                                                            v1_2.j = v10_4;
                                                                            v1_2.o = 10;
                                                                            v0_22 = v14_1.r0(v7_3, v0_21, v8_1, v1_2);
                                                                            if (v0_22 != v3_0) {
                                                                                v8_2 = v9_1;
                                                                                v9_2 = v12_1;
                                                                                v12_2 = v7_3;
                                                                                if (((Boolean) v0_22).booleanValue()) {
                                                                                    v1_2.a = v14_1;
                                                                                    v1_2.b = v12_2;
                                                                                    v1_2.c = v9_2;
                                                                                    v1_2.d = v8_2;
                                                                                    v1_2.h = v6_7;
                                                                                    v1_2.i = v4_2;
                                                                                    v1_2.j = v10_4;
                                                                                    v1_2.o = 11;
                                                                                    v0_27 = v14_1.S(v1_2);
                                                                                    if (v0_27 != v3_0) {
                                                                                        if (!((Boolean) v0_27).booleanValue()) {
                                                                                            int v0_31 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                                                            v0_31.element = v15_4;
                                                                                            if ((!v12_2.isAutoSend()) || ((v12_2.getContents() == null) || (v12_2.getContents().isEmpty()))) {
                                                                                                StringBuilder v2_17 = v1_2;
                                                                                                v13_2 = v21_0;
                                                                                                String v1_6 = com.yunke.rpa.api.By.a.q(v11_18).n0(v5_7).w0(1);
                                                                                                v2_17.a = v14_1;
                                                                                                v2_17.b = v12_2;
                                                                                                v2_17.c = v9_2;
                                                                                                v2_17.d = v8_2;
                                                                                                v2_17.e = v0_31;
                                                                                                v2_17.h = v6_7;
                                                                                                v2_17.i = v4_2;
                                                                                                v2_17.j = v10_4;
                                                                                                v2_17.o = 25;
                                                                                                int v21_4 = v4_2;
                                                                                                v7_6 = v5_7;
                                                                                                String v1_7 = v1_6.l0(4000, v2_17);
                                                                                                if (v1_7 != v3_0) {
                                                                                                    v8_3 = v0_31;
                                                                                                    v0_32 = v1_7;
                                                                                                    v1_2 = v2_17;
                                                                                                    v2_12 = v12_2;
                                                                                                    v12_3 = v9_2;
                                                                                                    v9_3 = v8_2;
                                                                                                    v4_5 = v21_4;
                                                                                                    if (((com.yunke.rpa.uni.UiObject) v0_32) == null) {
                                                                                                        v21_5 = v4_5;
                                                                                                        v4_6 = v14_1;
                                                                                                        v14_1 = v8_3;
                                                                                                        v8_4 = v6_7;
                                                                                                        v6_7 = v21_5;
                                                                                                        int v0_39 = com.yunke.helper.script.Script.a;
                                                                                                        com.yunke.helper.script.Script v50_1 = v0_39;
                                                                                                        com.yunke.util.j.c(v0_39.n(), "sendMsg----没有需要发送的消息");
                                                                                                        int v5_3 = v20_6;
                                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(v5_3);
                                                                                                        int v0_43 = com.yunke.helper.script.util.BusinessCardRotationManager.a;
                                                                                                        int v20_2 = v0_43.d();
                                                                                                        v28_0 = v5_3;
                                                                                                        int v5_5 = ((String) v20_2.component1());
                                                                                                        v21_3 = v7_6;
                                                                                                        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_8 = ((String) v20_2.component2());
                                                                                                        int v20_4 = v0_43;
                                                                                                        int v0_44 = v50_1.n();
                                                                                                        v29_1 = v11_18;
                                                                                                        String v11_1 = new StringBuilder();
                                                                                                        v30_1 = v15_4;
                                                                                                        v11_1.append("获取到企微名片信息: searchName=");
                                                                                                        v11_1.append(v5_5);
                                                                                                        v11_1.append(", workName=");
                                                                                                        v11_1.append(v7_8);
                                                                                                        com.yunke.util.j.a(v0_44, v11_1.toString());
                                                                                                        int v0_45 = v50_1.n();
                                                                                                        String v11_3 = v20_4.g();
                                                                                                        StringBuilder v15_3 = new StringBuilder();
                                                                                                        v20_1 = v13_2;
                                                                                                        v15_3.append("当前名片状态: ");
                                                                                                        v15_3.append(v11_3);
                                                                                                        com.yunke.util.j.a(v0_45, v15_3.toString());
                                                                                                        if ((android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_3.element).getThirdFriendName())) || ((android.text.TextUtils.isEmpty(v5_5)) || (android.text.TextUtils.isEmpty(v7_8)))) {
                                                                                                            v13_2 = v20_1;
                                                                                                            String v1_8 = v14_1;
                                                                                                            v14_1 = v4_6;
                                                                                                            v4_2 = v6_7;
                                                                                                            v6_7 = v8_4;
                                                                                                            v8_4 = v1_8;
                                                                                                            int v0_109 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_3.element);
                                                                                                            v1_2.a = v14_1;
                                                                                                            v1_2.b = v2_12;
                                                                                                            v1_2.c = v12_3;
                                                                                                            v1_2.d = v9_3;
                                                                                                            v1_2.e = v8_4;
                                                                                                            v1_2.f = 0;
                                                                                                            v1_2.g = 0;
                                                                                                            v1_2.h = v6_7;
                                                                                                            v1_2.i = v4_2;
                                                                                                            v1_2.j = v10_4;
                                                                                                            v1_2.o = 28;
                                                                                                            if (v14_1.a0(v0_109, v1_2) != v3_0) {
                                                                                                                v8_16 = v6_7;
                                                                                                                v6_19 = v9_3;
                                                                                                                v9_13 = v8_4;
                                                                                                                v0_112 = v14_1;
                                                                                                                v14_9 = v2_12;
                                                                                                                v2_39 = v12_3;
                                                                                                                v12_7 = v4_2;
                                                                                                                v4_11 = v10_4;
                                                                                                                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.b.add(v6_19.element);
                                                                                                                int v10_11 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_19.element);
                                                                                                                v1_2.a = v0_112;
                                                                                                                v1_2.b = v14_9;
                                                                                                                v1_2.c = v2_39;
                                                                                                                v1_2.d = v6_19;
                                                                                                                v1_2.e = v9_13;
                                                                                                                v1_2.h = v8_16;
                                                                                                                v1_2.i = v12_7;
                                                                                                                v1_2.j = v4_11;
                                                                                                                v1_2.o = 29;
                                                                                                                if (v0_112.Z(v10_11, v1_2) != v3_0) {
                                                                                                                    if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.e) {
                                                                                                                        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.f = (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.f + 1);
                                                                                                                        com.yunke.helper.autoTask.NotifyFriendRequestSession.a.n(((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_19.element).getThirdFriendName());
                                                                                                                    }
                                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_13.element, v13_2)) {
                                                                                                                        if (v4_11 == (v12_7 - 1)) {
                                                                                                                            if (!v0_112.T(v2_39)) {
                                                                                                                                v2_39.C0();
                                                                                                                            } else {
                                                                                                                                return v30_1;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        v6_7 = v8_16;
                                                                                                                        v9_14 = v14_9;
                                                                                                                        v14_1 = v0_112;
                                                                                                                        v0_114 = v1_2;
                                                                                                                        v8_18 = v2_39;
                                                                                                                        v1_13 = v4_11;
                                                                                                                        v4_2 = v12_7;
                                                                                                                    } else {
                                                                                                                        return v13_2;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return v3_0;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            com.yunke.util.j.a(v50_1.n(), "需要发送企微名片，准备执行 toSendWorkWechat");
                                                                                                            try {
                                                                                                                String v25_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_3.element).getThirdFriendName();
                                                                                                                v1_2.a = v4_6;
                                                                                                                v1_2.b = v2_12;
                                                                                                                v1_2.c = v12_3;
                                                                                                                v1_2.d = v9_3;
                                                                                                                v1_2.e = v14_1;
                                                                                                                v1_2.f = v5_5;
                                                                                                                v1_2.g = v7_8;
                                                                                                                v1_2.h = v8_4;
                                                                                                                v1_2.i = v6_7;
                                                                                                                v1_2.j = v10_4;
                                                                                                                v1_2.o = 27;
                                                                                                                Object v27_2 = v1_2;
                                                                                                                int v24_1 = v5_5;
                                                                                                                java.util.List v26_1 = v7_8;
                                                                                                                try {
                                                                                                                    v0_25 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.toSendWorkWechat(0, v24_1, v25_1, v26_1, v27_2);
                                                                                                                } catch (int v0_33) {
                                                                                                                    v13_2 = v20_1;
                                                                                                                    v22_1 = v2_12;
                                                                                                                    v23_2 = v4_6;
                                                                                                                    v2_12 = v9_3;
                                                                                                                    v4_2 = v10_4;
                                                                                                                    v5_0 = v12_3;
                                                                                                                    v12_3 = v24_1;
                                                                                                                    v9_3 = v26_1;
                                                                                                                    v1_2 = v27_2;
                                                                                                                    com.yunke.common.net.entity.FriendVerificationTemplateModel v7_17 = com.yunke.helper.script.Script.a.n();
                                                                                                                    int v0_67 = v0_33.getMessage();
                                                                                                                    int v10_8 = new StringBuilder();
                                                                                                                    v10_8.append("企微名片发送异常: ");
                                                                                                                    v10_8.append(v0_67);
                                                                                                                    com.yunke.util.j.c(v7_17, v10_8.toString());
                                                                                                                    ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v2_12.element).setWecoms(kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.WecomModel(v12_3, v9_3, 0)));
                                                                                                                    v14_1.element = v13_2;
                                                                                                                    v9_3 = v2_12;
                                                                                                                    v10_4 = v4_2;
                                                                                                                    v12_3 = v5_0;
                                                                                                                    v4_2 = v6_7;
                                                                                                                    v6_7 = v8_4;
                                                                                                                    v8_4 = v14_1;
                                                                                                                    v2_12 = v22_1;
                                                                                                                    v14_1 = v23_2;
                                                                                                                }
                                                                                                                if (v0_25 != v3_0) {
                                                                                                                    v22_1 = v2_12;
                                                                                                                    v23_2 = v4_6;
                                                                                                                    v2_12 = v9_3;
                                                                                                                    v4_2 = v10_4;
                                                                                                                    v5_0 = v12_3;
                                                                                                                    v12_3 = v24_1;
                                                                                                                    v9_3 = v26_1;
                                                                                                                    v1_2 = v27_2;
                                                                                                                    int v0_57 = ((String) v0_25);
                                                                                                                    com.yunke.common.net.entity.FriendVerificationTemplateModel v7_9 = com.yunke.helper.script.Script.a;
                                                                                                                    com.yunke.util.j.a(v7_9.n(), "企微名片发送完成，返回\'重新进入\'标记");
                                                                                                                    if (!android.text.TextUtils.isEmpty(v0_57)) {
                                                                                                                        ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v2_12.element).setWecoms(kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.WecomModel(v12_3, v9_3, 0)));
                                                                                                                        int v0_62 = v7_9.n();
                                                                                                                        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_11 = new StringBuilder();
                                                                                                                        v7_11.append("企微名片发送失败(无消息场景)，记录失败信息: nickname=");
                                                                                                                        v7_11.append(v12_3);
                                                                                                                        v7_11.append(", companyName=");
                                                                                                                        v7_11.append(v9_3);
                                                                                                                        com.yunke.util.j.a(v0_62, v7_11.toString());
                                                                                                                    } else {
                                                                                                                        ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v2_12.element).setWecoms(kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.WecomModel(v12_3, v9_3, 1)));
                                                                                                                        int v0_66 = v7_9.n();
                                                                                                                        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_14 = new StringBuilder();
                                                                                                                        v7_14.append("保存企微名片信息(无消息场景): nickname=");
                                                                                                                        v7_14.append(v12_3);
                                                                                                                        v7_14.append(", companyName=");
                                                                                                                        v7_14.append(v9_3);
                                                                                                                        com.yunke.util.j.a(v0_66, v7_14.toString());
                                                                                                                    }
                                                                                                                    v13_2 = v20_1;
                                                                                                                    try {
                                                                                                                        v14_1.element = v13_2;
                                                                                                                        v9_3 = v2_12;
                                                                                                                        v10_4 = v4_2;
                                                                                                                        v12_3 = v5_0;
                                                                                                                        v4_2 = v6_7;
                                                                                                                        v6_7 = v8_4;
                                                                                                                        v8_4 = v14_1;
                                                                                                                        v2_12 = v22_1;
                                                                                                                        v14_1 = v23_2;
                                                                                                                    } catch (int v0_33) {
                                                                                                                    }
                                                                                                                }
                                                                                                            } catch (int v0_33) {
                                                                                                                v13_2 = v20_1;
                                                                                                                v22_1 = v2_12;
                                                                                                                v23_2 = v4_6;
                                                                                                                v2_12 = v9_3;
                                                                                                                v4_2 = v10_4;
                                                                                                                v5_0 = v12_3;
                                                                                                                v12_3 = v5_5;
                                                                                                                v9_3 = v7_8;
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        com.yunke.rpa.api.By.a.f();
                                                                                                        v1_2.a = v14_1;
                                                                                                        v1_2.b = v2_12;
                                                                                                        v1_2.c = v12_3;
                                                                                                        v1_2.d = v9_3;
                                                                                                        v1_2.e = v8_3;
                                                                                                        v1_2.h = v6_7;
                                                                                                        v1_2.i = v4_5;
                                                                                                        v1_2.j = v10_4;
                                                                                                        v1_2.o = 26;
                                                                                                        v21_5 = v4_5;
                                                                                                        if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1000, v1_2) != v3_0) {
                                                                                                            v0_38 = v14_1;
                                                                                                            v14_2 = v2_12;
                                                                                                            v4_6 = v0_38;
                                                                                                            v2_12 = v14_2;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v8_2.element).setContents(v12_2.getContents());
                                                                                                v1_2.a = v14_1;
                                                                                                v1_2.b = v12_2;
                                                                                                v1_2.c = v9_2;
                                                                                                v1_2.d = v8_2;
                                                                                                v1_2.e = v0_31;
                                                                                                v1_2.h = v6_7;
                                                                                                v1_2.i = v4_2;
                                                                                                v1_2.j = v10_4;
                                                                                                v1_2.o = 14;
                                                                                                int v28_1 = v1_2;
                                                                                                String v1_9 = v14_1.k0(10000, 1000, com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$h.a, v28_1);
                                                                                                if (v1_9 != v3_0) {
                                                                                                    v8_4 = v0_31;
                                                                                                    v0_74 = v1_9;
                                                                                                    v1_2 = v28_1;
                                                                                                    v2_12 = v12_2;
                                                                                                    v12_3 = v9_2;
                                                                                                    v9_3 = v8_2;
                                                                                                    java.util.List v22_6 = ((com.yunke.rpa.uni.UiObject) v0_74);
                                                                                                    if (v22_6 == null) {
                                                                                                        v13_2 = v21_0;
                                                                                                        int v16 = 20;
                                                                                                        v21_3 = v5_7;
                                                                                                        v29_1 = v11_18;
                                                                                                        v30_1 = v15_4;
                                                                                                        v28_0 = v20_6;
                                                                                                    } else {
                                                                                                        com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送消息");
                                                                                                        v1_2.a = v14_1;
                                                                                                        v1_2.b = v2_12;
                                                                                                        v1_2.c = v12_3;
                                                                                                        v1_2.d = v9_3;
                                                                                                        v1_2.e = v8_4;
                                                                                                        v1_2.h = v6_7;
                                                                                                        v1_2.i = v4_2;
                                                                                                        v1_2.j = v10_4;
                                                                                                        v1_2.o = 15;
                                                                                                        String v25_3 = v1_2;
                                                                                                        if (com.yunke.rpa.uni.UiObject.B(v22_6, 0, 0, v25_3, 3, 0) != v3_0) {
                                                                                                            v0_80 = v14_1;
                                                                                                            v1_2 = v25_3;
                                                                                                            v14_4 = v2_12;
                                                                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "sendMsg----点击发消息");
                                                                                                            v1_2.a = v0_80;
                                                                                                            v1_2.b = v14_4;
                                                                                                            v1_2.c = v12_3;
                                                                                                            v1_2.d = v9_3;
                                                                                                            v1_2.e = v8_4;
                                                                                                            v1_2.h = v6_7;
                                                                                                            v1_2.i = v4_2;
                                                                                                            v1_2.j = v10_4;
                                                                                                            v1_2.o = 16;
                                                                                                            if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1000, v1_2) != v3_0) {
                                                                                                                v6_9 = v6_7;
                                                                                                                StringBuilder v2_30 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                                                                                v1_2.a = v0_80;
                                                                                                                v1_2.b = v14_4;
                                                                                                                v1_2.c = v12_3;
                                                                                                                v1_2.d = v9_3;
                                                                                                                v1_2.e = v8_4;
                                                                                                                v1_2.h = v6_9;
                                                                                                                v1_2.i = v4_2;
                                                                                                                v1_2.j = v10_4;
                                                                                                                v1_2.o = 17;
                                                                                                                int v13_6 = v6_9;
                                                                                                                StringBuilder v2_31 = v2_30.l0(1000, v1_2);
                                                                                                                if (v2_31 != v3_0) {
                                                                                                                    v1_10 = v0_80;
                                                                                                                    v0_82 = v2_31;
                                                                                                                    v2_32 = v1_2;
                                                                                                                    v6_12 = v13_6;
                                                                                                                    if (((com.yunke.rpa.uni.UiObject) v0_82) != null) {
                                                                                                                        v16 = 20;
                                                                                                                        v0_95 = v14_4;
                                                                                                                        v14_5 = v12_3;
                                                                                                                        v12_5 = v9_3;
                                                                                                                        java.util.List v9_10 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v12_5.element);
                                                                                                                        v2_32.a = v1_10;
                                                                                                                        v2_32.b = v0_95;
                                                                                                                        v2_32.c = v14_5;
                                                                                                                        v2_32.d = v12_5;
                                                                                                                        v2_32.e = v8_4;
                                                                                                                        v2_32.f = v8_4;
                                                                                                                        v2_32.h = v6_12;
                                                                                                                        v2_32.i = v4_2;
                                                                                                                        v2_32.j = v10_4;
                                                                                                                        v2_32.o = 22;
                                                                                                                        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_32 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.g0(v0_95, v9_10, v2_32);
                                                                                                                        if (v7_32 != v3_0) {
                                                                                                                            v2_12 = v0_95;
                                                                                                                            v0_100 = v7_32;
                                                                                                                            v7_33 = v6_12;
                                                                                                                            v6_16 = v4_2;
                                                                                                                            v4_9 = v2_32;
                                                                                                                            v9_12 = v8_4;
                                                                                                                            v8_4.element = v0_100;
                                                                                                                            v13_2 = v21_0;
                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(v9_12.element, v13_2)) {
                                                                                                                                v14_1 = v1_10;
                                                                                                                                v8_4 = v9_12;
                                                                                                                                v9_3 = v12_5;
                                                                                                                                v12_3 = v14_5;
                                                                                                                                v1_2 = v4_9;
                                                                                                                                v4_2 = v6_16;
                                                                                                                                v6_7 = v7_33;
                                                                                                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                                                            } else {
                                                                                                                                com.yunke.rpa.api.By.a.f();
                                                                                                                                v4_9.a = v1_10;
                                                                                                                                v4_9.b = v2_12;
                                                                                                                                v4_9.c = v14_5;
                                                                                                                                v4_9.d = v12_5;
                                                                                                                                v4_9.e = v9_12;
                                                                                                                                v4_9.f = 0;
                                                                                                                                v4_9.h = v7_33;
                                                                                                                                v4_9.i = v6_16;
                                                                                                                                v4_9.j = v10_4;
                                                                                                                                v4_9.o = 23;
                                                                                                                                if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1000, v4_9) != v3_0) {
                                                                                                                                    v1_2 = v4_9;
                                                                                                                                    v4_2 = v6_16;
                                                                                                                                    v6_17 = v7_33;
                                                                                                                                    v0_106 = v1_10;
                                                                                                                                    v8_4 = v9_12;
                                                                                                                                    v9_3 = v12_5;
                                                                                                                                    v12_3 = v14_5;
                                                                                                                                    v14_8 = v2_12;
                                                                                                                                    com.yunke.rpa.api.By.a.f();
                                                                                                                                    v1_2.a = v0_106;
                                                                                                                                    v1_2.b = v14_8;
                                                                                                                                    v1_2.c = v12_3;
                                                                                                                                    v1_2.d = v9_3;
                                                                                                                                    v1_2.e = v8_4;
                                                                                                                                    v1_2.h = v6_17;
                                                                                                                                    v1_2.i = v4_2;
                                                                                                                                    v1_2.j = v10_4;
                                                                                                                                    v1_2.o = 24;
                                                                                                                                    if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(800, v1_2) != v3_0) {
                                                                                                                                        v6_7 = v6_17;
                                                                                                                                        v2_12 = v14_8;
                                                                                                                                        v14_1 = v0_106;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        int v0_87 = com.yunke.rpa.api.By.a.q(v11_18).n0(v5_7).w0(1);
                                                                                                                        v2_32.a = v1_10;
                                                                                                                        v2_32.b = v14_4;
                                                                                                                        v2_32.c = v12_3;
                                                                                                                        v2_32.d = v9_3;
                                                                                                                        v2_32.e = v8_4;
                                                                                                                        v2_32.h = v6_12;
                                                                                                                        v2_32.i = v4_2;
                                                                                                                        v2_32.j = v10_4;
                                                                                                                        v2_32.o = 18;
                                                                                                                        int v13_7 = v6_12;
                                                                                                                        v0_88 = v0_87.l0(1000, v2_32);
                                                                                                                        if (v0_88 != v3_0) {
                                                                                                                            v6_14 = v13_7;
                                                                                                                            com.yunke.common.net.entity.FriendVerificationTemplateModel v7_29 = v12_3;
                                                                                                                            v12_5 = v9_3;
                                                                                                                            v9_7 = v8_4;
                                                                                                                            v8_8 = ((com.yunke.rpa.uni.UiObject) v0_88);
                                                                                                                            int v0_92 = com.yunke.rpa.api.By.a.q(v11_18).n0("音视频通话").w0(1);
                                                                                                                            v2_32.a = v1_10;
                                                                                                                            v2_32.b = v14_4;
                                                                                                                            v2_32.c = v7_29;
                                                                                                                            v2_32.d = v12_5;
                                                                                                                            v2_32.e = v9_7;
                                                                                                                            v2_32.f = v8_8;
                                                                                                                            v2_32.h = v6_14;
                                                                                                                            v2_32.i = v4_2;
                                                                                                                            v2_32.j = v10_4;
                                                                                                                            v2_32.o = 19;
                                                                                                                            int v13_11 = v6_14;
                                                                                                                            java.util.List v22_7 = v7_29;
                                                                                                                            v0_93 = v0_92.l0(1000, v2_32);
                                                                                                                            if (v0_93 != v3_0) {
                                                                                                                                v6_12 = v13_11;
                                                                                                                                v7_30 = v22_7;
                                                                                                                                java.util.List v22_8 = v8_8;
                                                                                                                                if ((v22_8 == null) || (((com.yunke.rpa.uni.UiObject) v0_93) == null)) {
                                                                                                                                    v8_4 = v9_7;
                                                                                                                                    v0_95 = v14_4;
                                                                                                                                    v14_5 = v7_30;
                                                                                                                                } else {
                                                                                                                                    v2_32.a = v1_10;
                                                                                                                                    v2_32.b = v14_4;
                                                                                                                                    v2_32.c = v7_30;
                                                                                                                                    v2_32.d = v12_5;
                                                                                                                                    v2_32.e = v9_7;
                                                                                                                                    v2_32.f = 0;
                                                                                                                                    v2_32.h = v6_12;
                                                                                                                                    v2_32.i = v4_2;
                                                                                                                                    v2_32.j = v10_4;
                                                                                                                                    v2_32.o = 20;
                                                                                                                                    String v25_5 = v2_32;
                                                                                                                                    if (com.yunke.rpa.uni.UiObject.B(v22_8, 0, 0, v25_5, 3, 0) != v3_0) {
                                                                                                                                        v0_97 = v1_10;
                                                                                                                                        v1_2 = v25_5;
                                                                                                                                        v1_2.a = v0_97;
                                                                                                                                        v1_2.b = v14_4;
                                                                                                                                        v1_2.c = v7_30;
                                                                                                                                        v1_2.d = v12_5;
                                                                                                                                        v1_2.e = v9_7;
                                                                                                                                        v1_2.h = v6_12;
                                                                                                                                        v1_2.i = v4_2;
                                                                                                                                        v1_2.j = v10_4;
                                                                                                                                        v1_2.o = 21;
                                                                                                                                        if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1000, v1_2) != v3_0) {
                                                                                                                                            v9_3 = v12_5;
                                                                                                                                            v8_4 = v9_7;
                                                                                                                                            v12_3 = v7_30;
                                                                                                                                            v2_32 = v1_2;
                                                                                                                                            v1_10 = v0_97;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            int v0_115 = com.yunke.helper.script.Script.a;
                                                                                            com.yunke.util.j.a(v0_115.n(), String.valueOf(v8_2.element));
                                                                                            if ((android.text.TextUtils.isEmpty(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.j)) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.j, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v8_2.element).getThirdFriendName()))) {
                                                                                                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.j = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v8_2.element).getThirdFriendName();
                                                                                                int v0_116 = v0_115.n();
                                                                                                com.yunke.common.net.entity.FriendVerificationTemplateModel v7_42 = new StringBuilder();
                                                                                                v7_42.append("lastDialogName===");
                                                                                                v7_42.append(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.j);
                                                                                                com.yunke.util.j.a(v0_116, v7_42.toString());
                                                                                                com.yunke.rpa.api.By.a.f();
                                                                                                v1_2.a = v14_1;
                                                                                                v1_2.b = v12_2;
                                                                                                v1_2.c = v9_2;
                                                                                                v1_2.d = 0;
                                                                                                v1_2.h = v6_7;
                                                                                                v1_2.i = v4_2;
                                                                                                v1_2.j = v10_4;
                                                                                                v1_2.o = 12;
                                                                                                if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.e0(v14_1, 0, v1_2, 1, 0) != v3_0) {
                                                                                                    v8_18 = v9_2;
                                                                                                    v0_120 = v10_4;
                                                                                                    v9_14 = v12_2;
                                                                                                    v12_9 = v14_1;
                                                                                                    com.yunke.rpa.api.By.a.f();
                                                                                                    v1_2.a = v12_9;
                                                                                                    v1_2.b = v9_14;
                                                                                                    v1_2.c = v8_18;
                                                                                                    v1_2.h = v6_7;
                                                                                                    v1_2.i = v4_2;
                                                                                                    v1_2.j = v0_120;
                                                                                                    v1_2.o = 13;
                                                                                                    String v25_7 = v1_2;
                                                                                                    java.util.List v22_10 = v12_9;
                                                                                                    if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.e0(v22_10, 0, v25_7, 1, 0) != v3_0) {
                                                                                                        v12_10 = v22_10;
                                                                                                        v1_2 = v25_7;
                                                                                                        v1_13 = v0_120;
                                                                                                        v0_114 = v1_2;
                                                                                                        v29_1 = v11_18;
                                                                                                        v14_1 = v12_10;
                                                                                                        v30_1 = v15_4;
                                                                                                        v28_0 = v20_6;
                                                                                                        v13_2 = v21_0;
                                                                                                        v16 = 20;
                                                                                                        v21_3 = v5_7;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                return v15_4;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    return v19_0;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            v2_8.a = v14_1;
                                                                            v2_8.b = v7_3;
                                                                            v2_8.c = v12_1;
                                                                            v2_8.d = v9_1;
                                                                            v2_8.e = v8_1;
                                                                            v2_8.h = v6_7;
                                                                            v2_8.i = v4_2;
                                                                            v2_8.j = v1_1;
                                                                            v2_8.o = 9;
                                                                            v10_4 = v1_1;
                                                                            if (v14_1.d0(1500, v2_8) != v3_0) {
                                                                                v1_2 = v2_8;
                                                                                v0_17 = v14_1;
                                                                                v14_0 = v7_3;
                                                                                v7_3 = v14_0;
                                                                                v14_1 = v0_17;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        int v0_122 = com.yunke.helper.script.Script.a;
                                                        com.yunke.util.j.a(v0_122.n(), "到上限了");
                                                        com.yunke.helper.task.data.z0.i(v0_122.n(), "您已达到 被动添加好友 每天最多限制", 0, v15_4);
                                                        return v15_4;
                                                    }
                                                }
                                            } else {
                                                com.yunke.common.net.entity.FriendVerificationTemplateModel v7_45;
                                                if (!com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.e) {
                                                    v7_45 = v50_8;
                                                } else {
                                                    v7_45 = (v50_8 + 1);
                                                    if (v7_45 >= 20) {
                                                        int v0_127 = v2_72.n();
                                                        StringBuilder v2_56 = new StringBuilder();
                                                        v2_56.append("通知启动轮：连续");
                                                        v2_56.append(v7_45);
                                                        v2_56.append("个无待添加按钮，早停结束本轮扫描（本轮已处理");
                                                        v2_56.append(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.f);
                                                        v2_56.append("）");
                                                        com.yunke.util.j.a(v0_127, v2_56.toString());
                                                        return v15_4;
                                                    }
                                                }
                                                if (v1_13 == (v4_2 - 1)) {
                                                    if (!v14_1.T(v8_18)) {
                                                        v8_18.C0();
                                                    } else {
                                                        return v15_4;
                                                    }
                                                }
                                                v21_3 = v5_7;
                                                v0_114 = v6_27;
                                                v6_7 = v7_45;
                                                v29_1 = v11_18;
                                                v30_1 = v15_4;
                                                v28_0 = v20_6;
                                            }
                                        } else {
                                            if (v1_13 == (v4_2 - 1)) {
                                                if (!v14_1.T(v8_18)) {
                                                    v8_18.C0();
                                                } else {
                                                    return v15_4;
                                                }
                                            }
                                            v21_3 = v5_7;
                                            v0_114 = v6_27;
                                            v6_7 = v7_48;
                                            v28_0 = v10_18;
                                            v29_1 = v11_18;
                                            v19_0 = v12_11;
                                            v30_1 = v15_4;
                                        }
                                        com.yunke.common.net.entity.FriendVerificationTemplateModel v7 = 0;
                                        v17 = 2;
                                    } else {
                                        return "中断";
                                    }
                                } else {
                                    return v3_0;
                                }
                            }
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "未找到好友验证ListView，可能不在新的朋友页面");
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到好友验证列表");
                            return v12_11;
                        }
                    } else {
                        return v3_0;
                    }
                } else {
                    return v3_0;
                }
            case 1:
                v0_192 = v1_2.h;
                v4_21 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                v6_36 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                break;
            case 2:
                String v19_27 = v0_73;
                int v0_190 = v1_2.h;
                int v4_18 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                com.yunke.common.net.entity.FriendVerificationTemplateModel v6_34 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_27);
                v8_20 = v4_18;
                v14_1 = v6_34;
                v12_11 = "未找到";
                v4_19 = v1_2;
                v1_21 = v0_190;
                v0_191 = v19_27;
                break;
            case 3:
                String v19_26 = v0_73;
                int v0_188 = v1_2.j;
                v4_2 = v1_2.i;
                com.yunke.common.net.entity.FriendVerificationTemplateModel v6_32 = v1_2.h;
                v8_18 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v9_14 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v12_38 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_26);
                v14_1 = v12_38;
                v12_11 = "未找到";
                v7_48 = v6_32;
                v6_27 = v1_2;
                v1_13 = v0_188;
                v0_189 = v19_26;
                break;
            case 4:
                String v19_25 = v0_73;
                int v0_185 = v1_2.j;
                int v4_15 = v1_2.i;
                v6_31 = v1_2.h;
                String v8_44 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                java.util.List v9_40 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                int v12_36 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                v14_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_25);
                v8_42 = v4_15;
                v4_16 = v8_44;
                v2_67 = v0_185;
                v20_6 = "查询新朋友";
                v0_186 = v19_25;
                v19_0 = "未找到";
                v7_47 = v9_40;
                v9_14 = v12_36;
                break;
            case 5:
                v4_14 = v1_2.k;
                v6_0 = v1_2.j;
                v8_42 = v1_2.i;
                java.util.List v9_38 = v1_2.h;
                v12_33 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                long v14_33 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                int v20_21 = v1_2.l;
                com.yunke.helper.script.Script v50_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v0_183 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v19_0 = "未找到";
                v2_2 = v9_38;
                v7_47 = v14_33;
                v9_14 = v50_5;
                v14_1 = v0_183;
                v0_184 = v20_21;
                v20_6 = "查询新朋友";
                break;
            case 6:
                v0_4 = v1_2.j;
                v4_2 = v1_2.i;
                v6_4 = v1_2.h;
                v8_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v9_0 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v12_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                v14_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v19_0 = "未找到";
                v20_6 = "查询新朋友";
                v21_0 = "重新进入";
                break;
            case 7:
                String v19_22 = v0_73;
                int v0_178 = v1_2.j;
                v4_2 = v1_2.i;
                v6_7 = v1_2.h;
                v8_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v9_0 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v12_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                v14_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_22);
                v2_6 = v1_2;
                v20_6 = "查询新朋友";
                v21_0 = "重新进入";
                v1_1 = v0_178;
                v0_6 = v19_22;
                v19_0 = "未找到";
                break;
            case 8:
                String v19_21 = v0_73;
                v4_2 = v1_2.i;
                v6_7 = v1_2.h;
                v8_1 = ((String) v1_2.e);
                v9_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v12_1 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                long v14_29 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_20 = v1_2.j;
                int v0_177 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_21);
                v14_1 = v0_177;
                v0_11 = v19_21;
                v19_0 = "未找到";
                v7_3 = v14_29;
                v2_8 = v1_2;
                v21_0 = "重新进入";
                v1_1 = v20_20;
                v20_6 = "查询新朋友";
                break;
            case 9:
                v4_2 = v1_2.i;
                v6_7 = v1_2.h;
                v8_1 = ((String) v1_2.e);
                v9_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v12_1 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_19 = v1_2.j;
                v0_17 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v20_6 = "查询新朋友";
                v10_4 = v20_19;
                v19_0 = "未找到";
                v21_0 = "重新进入";
                break;
            case 10:
                String v19_18 = v0_73;
                int v0_171 = v1_2.j;
                v4_2 = v1_2.i;
                v6_7 = v1_2.h;
                v8_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v9_2 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v12_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                v14_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_18);
                v20_6 = "查询新朋友";
                v21_0 = "重新进入";
                v10_4 = v0_171;
                v0_22 = v19_18;
                v19_0 = "未找到";
                break;
            case 11:
                String v19_17 = v0_73;
                int v0_170 = v1_2.j;
                v4_2 = v1_2.i;
                v6_7 = v1_2.h;
                v8_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v9_2 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v12_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                v14_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_17);
                v20_6 = "查询新朋友";
                v21_0 = "重新进入";
                v10_4 = v0_170;
                v0_27 = v19_17;
                v19_0 = "未找到";
                break;
            case 12:
                v0_120 = v1_2.j;
                v4_2 = v1_2.i;
                v6_7 = v1_2.h;
                v8_18 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v9_14 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                v12_9 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v19_0 = "未找到";
                v20_6 = "查询新朋友";
                v21_0 = "重新进入";
                break;
            case 13:
                v0_120 = v1_2.j;
                v4_2 = v1_2.i;
                v6_7 = v1_2.h;
                v8_18 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v9_14 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                v12_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v19_0 = "未找到";
                v20_6 = "查询新朋友";
                v21_0 = "重新进入";
                break;
            case 14:
                String v19_14 = v0_73;
                v4_2 = v1_2.i;
                v6_7 = v1_2.h;
                v8_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                long v14_24 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_18 = v1_2.j;
                int v0_169 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_14);
                v20_6 = "查询新朋友";
                v10_4 = v20_18;
                v21_0 = "重新进入";
                v2_12 = v14_24;
                v14_1 = v0_169;
                v0_74 = v19_14;
                v19_0 = "未找到";
                break;
            case 15:
                v4_2 = v1_2.i;
                v6_7 = v1_2.h;
                v8_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_4 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_17 = v1_2.j;
                v0_80 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v20_6 = "查询新朋友";
                v10_4 = v20_17;
                v19_0 = "未找到";
                v21_0 = "重新进入";
                break;
            case 16:
                v4_2 = v1_2.i;
                v6_9 = v1_2.h;
                v8_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_4 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_16 = v1_2.j;
                v0_80 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v20_6 = "查询新朋友";
                v10_4 = v20_16;
                v19_0 = "未找到";
                v21_0 = "重新进入";
                break;
            case 17:
                String v19_11 = v0_73;
                v4_2 = v1_2.i;
                v6_12 = v1_2.h;
                v8_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_4 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_15 = v1_2.j;
                int v0_161 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_11);
                v20_6 = "查询新朋友";
                v10_4 = v20_15;
                v2_32 = v1_2;
                v21_0 = "重新进入";
                v1_10 = v0_161;
                v0_82 = v19_11;
                v19_0 = "未找到";
                break;
            case 18:
                String v19_9 = v0_73;
                v4_2 = v1_2.i;
                v6_14 = v1_2.h;
                v8_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_4 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_14 = v1_2.j;
                int v0_156 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_9);
                v20_6 = "查询新朋友";
                v10_4 = v20_14;
                v2_32 = v1_2;
                v21_0 = "重新进入";
                v1_10 = v0_156;
                v0_88 = v19_9;
                v19_0 = "未找到";
                break;
            case 19:
                String v19_8 = v0_73;
                v4_2 = v1_2.i;
                v6_12 = v1_2.h;
                v8_8 = ((com.yunke.rpa.uni.UiObject) v1_2.f);
                v9_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v12_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                long v14_16 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                int v20_13 = v1_2.j;
                com.yunke.helper.script.Script v50_3 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v0_153 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_8);
                v20_6 = "查询新朋友";
                v10_4 = v20_13;
                v2_32 = v1_2;
                v21_0 = "重新进入";
                v1_10 = v0_153;
                v0_93 = v19_8;
                v19_0 = "未找到";
                v7_30 = v14_16;
                v14_4 = v50_3;
                break;
            case 20:
                v4_2 = v1_2.i;
                v6_12 = v1_2.h;
                String v8_25 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                java.util.List v9_21 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                int v12_16 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_4 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_12 = v1_2.j;
                v0_97 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v20_6 = "查询新朋友";
                v10_4 = v20_12;
                v19_0 = "未找到";
                v7_30 = v12_16;
                v21_0 = "重新进入";
                v12_5 = v9_21;
                v9_7 = v8_25;
                break;
            case 21:
                v4_2 = v1_2.i;
                v6_12 = v1_2.h;
                v8_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_4 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_11 = v1_2.j;
                v0_97 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v20_6 = "查询新朋友";
                v10_4 = v20_11;
                v19_0 = "未找到";
                v21_0 = "重新进入";
                break;
            case 22:
                String v19_5 = v0_73;
                int v4_12 = v1_2.i;
                com.yunke.common.net.entity.FriendVerificationTemplateModel v6_28 = v1_2.h;
                v8_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.f);
                v9_12 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v12_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v14_5 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                int v20_10 = v1_2.j;
                com.yunke.helper.script.Script v50_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v0_144 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_5);
                v1_10 = v0_144;
                v0_100 = v19_5;
                v19_0 = "未找到";
                v7_33 = v6_28;
                v6_16 = v4_12;
                v4_9 = v1_2;
                v20_6 = "查询新朋友";
                v10_4 = v20_10;
                v2_12 = v50_2;
                v21_0 = "重新进入";
                v17 = 2;
                break;
            case 23:
                v4_2 = v1_2.i;
                v6_17 = v1_2.h;
                v8_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_8 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_9 = v1_2.j;
                v0_106 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v20_6 = "查询新朋友";
                v10_4 = v20_9;
                v19_0 = "未找到";
                v17 = 2;
                break;
            case 24:
                v4_2 = v1_2.i;
                v6_7 = v1_2.h;
                v8_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_8 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_8 = v1_2.j;
                v0_106 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v20_6 = "查询新朋友";
                v10_4 = v20_8;
                v19_0 = "未找到";
                v17 = 2;
                break;
            case 25:
                String v19_2 = v0_73;
                v4_5 = v1_2.i;
                v6_7 = v1_2.h;
                v8_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                long v14_7 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_7 = v1_2.j;
                int v0_99 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v19_2);
                v20_6 = "查询新朋友";
                v10_4 = v20_7;
                v2_12 = v14_7;
                v17 = 2;
                v14_1 = v0_99;
                v0_32 = v19_2;
                v19_0 = "未找到";
                v7_6 = "发消息";
                break;
            case 26:
                int v4_8 = v1_2.i;
                v6_7 = v1_2.h;
                v8_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v9_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                int v20_5 = v1_2.j;
                v0_38 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v20_6 = "查询新朋友";
                v10_4 = v20_5;
                v21_5 = v4_8;
                v19_0 = "未找到";
                v17 = 2;
                v7_6 = "发消息";
                break;
            case 27:
                String v19_30 = v0_73;
                v4_2 = v1_2.j;
                v6_7 = v1_2.i;
                v8_4 = v1_2.h;
                v9_3 = ((String) v1_2.g);
                v12_3 = ((String) v1_2.f);
                v14_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                int v20_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                int v21_2 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v22_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                v23_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                try {
                    kotlin.ResultKt.throwOnFailure(v19_30);
                    v21_3 = "发消息";
                    v5_0 = v21_2;
                    v28_0 = "查询新朋友";
                    v29_1 = "android.widget.TextView";
                    v30_1 = "";
                    v0_25 = v19_30;
                    v2_12 = v20_0;
                    v17 = 2;
                    v19_0 = "未找到";
                    v20_1 = "重新进入";
                } catch (int v0_33) {
                    v21_3 = v5_0;
                    v5_0 = "发消息";
                    v19_0 = "未找到";
                    v28_0 = "查询新朋友";
                    v29_1 = "android.widget.TextView";
                    v30_1 = "";
                    v2_12 = "重新进入";
                    v17 = 2;
                }
                break;
            case 28:
                int v4_13 = v1_2.i;
                com.yunke.common.net.entity.FriendVerificationTemplateModel v6_30 = v1_2.h;
                String v8_40 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                java.util.List v9_36 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                int v12_34 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_9 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                com.yunke.helper.script.Script v50_6 = v1_2.j;
                v0_112 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v8_16 = v6_30;
                v6_19 = v9_36;
                v9_13 = v8_40;
                v21_3 = "发消息";
                v19_0 = "未找到";
                v28_0 = "查询新朋友";
                v29_1 = "android.widget.TextView";
                v2_39 = v12_34;
                v30_1 = "";
                v7 = 0;
                v17 = 2;
                v12_7 = v4_13;
                v4_11 = v50_6;
                break;
            case 29:
                v4_11 = v1_2.j;
                v12_7 = v1_2.i;
                v8_16 = v1_2.h;
                v9_13 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.e);
                v6_19 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.d);
                long v14_18 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                com.yunke.helper.script.Script v50_4 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_2.b);
                v0_112 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_73);
                v21_3 = "发消息";
                v19_0 = "未找到";
                v28_0 = "查询新朋友";
                v29_1 = "android.widget.TextView";
                v2_39 = v14_18;
                v30_1 = "";
                v7 = 0;
                v17 = 2;
                v14_9 = v50_4;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v6_27 = v0_114;
        v0_130 = (v1_13 + 1);
        v1_21 = v6_7;
        v7_46 = v8_18;
        v8_20 = v9_14;
        v12_11 = v19_0;
        v5_7 = v21_3;
        v10_18 = v28_0;
        v11_18 = v29_1;
        v15_4 = v30_1;
    }

    private final Object N(String p21, com.yunke.common.net.entity.FriendVerificationTemplateModel p22, String p23, com.yunke.common.net.AutoMaticFriendVerificationModel p24, kotlin.coroutines.Continuation p25)
    {
        Object v3_1;
        Object v0_0 = p21;
        int v1_0 = p23;
        if (!(p25 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$i)) {
            v3_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$i(this, p25);
        } else {
            v3_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$i) p25);
            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v4_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$i) p25).f;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$i) p25).f = (v4_2 - -2147483648);
            }
        }
        int v15_0;
        Object v0_5;
        Object v0_1;
        int v8_3;
        int v2_0;
        int v11_1 = v3_1;
        int v2_1 = v11_1.d;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v5_4 = v11_1.f;
        if (v5_4 == null) {
            kotlin.ResultKt.throwOnFailure(v2_1);
            int v2_6 = com.yunke.helper.script.Script.a.n();
            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v5_6 = new StringBuilder();
            v5_6.append("customerName==");
            v5_6.append(p21);
            v5_6.append("---");
            com.yunke.util.j.a(v2_6, v5_6.toString());
            if (android.text.TextUtils.isEmpty(p21)) {
                return v1_0;
            } else {
                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v5_8 = p24.getContents();
                v11_1.a = p21;
                v11_1.b = p22;
                v11_1.c = p23;
                v11_1.f = 1;
                v2_1 = com.yunke.helper.script.notification.WechatSendSmallRoutineManager.INSTANCE.getXcxSendList(v5_8, v11_1);
                if (v2_1 != v3_2) {
                    v8_3 = p22;
                    int v2_9 = ((java.util.List) v2_1);
                    int v12_3 = com.yunke.helper.script.Script.a.n();
                    int v14_5 = v2_9.size();
                    int v15_2 = new StringBuilder();
                    v15_2.append("xcxList==");
                    v15_2.append(v14_5);
                    v15_2.append("---");
                    com.yunke.util.j.a(v12_3, v15_2.toString());
                    if (v2_9.isEmpty()) {
                        return v1_0;
                    } else {
                        v11_1.a = v1_0;
                        v11_1.b = 0;
                        v11_1.c = 0;
                        v11_1.f = 2;
                        v15_0 = v11_1;
                        v0_1 = 3;
                        v2_0 = 4;
                        if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.saveXcxSendTask$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE, v0_0, v2_9, v8_3, 0, 0, 0, 0, -100, "SOURCE_CODE_AUTO_ADD_FRIEND", v15_0, 120, 0) != v3_2) {
                            v15_0.a = v1_0;
                            v15_0.f = v0_1;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v15_0) != v3_2) {
                                v0_5 = v1_0;
                                v15_0.a = v0_5;
                                v15_0.f = v2_0;
                                v2_1 = com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.getTodayPendingXcxTasks$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE, 0, "SOURCE_CODE_AUTO_ADD_FRIEND", v15_0, 1, 0);
                                if (v2_1 != v3_2) {
                                    int v2_2 = ((java.util.List) v2_1);
                                    if ((!v2_2.isEmpty()) && (v2_2.size() >= 9)) {
                                        v15_0.a = 0;
                                        v15_0.f = 5;
                                        if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.checkAndExecuteXcxTasks(0, 9, 9, 0, "SOURCE_CODE_AUTO_ADD_FRIEND", v15_0) != v3_2) {
                                            v0_5 = "重新进入";
                                        } else {
                                            return v3_2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v5_4 == 1) {
                Object v0_13 = ((String) v11_1.c);
                int v1_5 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v11_1.b);
                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v5_10 = ((String) v11_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v1_0 = v0_13;
                v0_0 = v5_10;
                v8_3 = v1_5;
            } else {
                if (v5_4 == 2) {
                    Object v0_3 = ((String) v11_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v1_0 = v0_3;
                    v2_0 = 4;
                    v0_1 = 3;
                    v15_0 = v11_1;
                } else {
                    if (v5_4 == 3) {
                        v0_5 = ((String) v11_1.a);
                        kotlin.ResultKt.throwOnFailure(v2_1);
                        v2_0 = 4;
                        v15_0 = v11_1;
                    } else {
                        if (v5_4 == 4) {
                            v0_5 = ((String) v11_1.a);
                            kotlin.ResultKt.throwOnFailure(v2_1);
                            v15_0 = v11_1;
                        } else {
                            if (v5_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v2_1);
                            }
                        }
                    }
                }
            }
        }
        return v0_5;
    }

    private final Object O(kotlin.coroutines.Continuation p5)
    {
        try {
            StringBuilder v1_3 = java.util.Calendar.getInstance();
            String v2_6 = v1_3.get(11);
            StringBuilder v1_7 = v1_3.get(12);
            String v2_3 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {kotlin.coroutines.jvm.internal.Boxing.boxInt(v2_6)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "format(format, *args)");
            String v0_1 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_7)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "format(format, *args)");
            String v5_2 = new StringBuilder();
            v5_2.append(v2_3);
            v5_2.append(":");
            v5_2.append(v0_1);
            return v5_2.toString();
        } catch (String v5_4) {
            String v0_3 = com.yunke.helper.script.Script.a.n();
            String v5_5 = v5_4.getMessage();
            StringBuilder v1_6 = new StringBuilder();
            v1_6.append("获取当前时间格式化失败: ");
            v1_6.append(v5_5);
            com.yunke.util.j.c(v0_3, v1_6.toString());
            return "时间获取失败";
        }
    }

    private final Object P(kotlin.coroutines.Continuation p4)
    {
        String v4_4 = com.yunke.common.utils.b0.h("key_wx_auto_send_msg_person_history", "");
        if (android.text.TextUtils.isEmpty(v4_4)) {
            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c.clear();
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "SP中无历史记录，初始化空列表");
            return kotlin.Unit.INSTANCE;
        } else {
            String v4_3 = ((java.util.List) new com.google.gson.Gson().fromJson(v4_4, new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$getMainSendMsgPersonList$list$1().getType()));
            if ((v4_3 == null) || (v4_3.isEmpty())) {
                return kotlin.Unit.INSTANCE;
            } else {
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c.clear();
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c.addAll(v4_3);
                String v4_6 = com.yunke.helper.script.Script.a.n();
                String v0_8 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c.size();
                StringBuilder v1_4 = new StringBuilder();
                v1_4.append("从SP加载已发送消息人员名单，数量: ");
                v1_4.append(v0_8);
                com.yunke.util.j.a(v4_6, v1_4.toString());
                return kotlin.Unit.INSTANCE;
            }
        }
    }

    private final Object Q(com.yunke.common.net.AutoMaticFriendVerificationModel p4, kotlin.coroutines.Continuation p5)
    {
        java.util.ArrayList v4_1 = p4.getContents();
        if (v4_1 == null) {
            return kotlin.collections.CollectionsKt.emptyList();
        } else {
            java.util.Iterator v5_2 = new java.util.ArrayList();
            java.util.ArrayList v4_5 = v4_1.iterator();
            while (v4_5.hasNext()) {
                String v0_7 = v4_5.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.ContentModel) v0_7).getType(), "1")) {
                    v5_2.add(v0_7);
                }
            }
            java.util.ArrayList v4_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_2, 10));
            java.util.Iterator v5_0 = v5_2.iterator();
            while (v5_0.hasNext()) {
                v4_3.add(((com.yunke.common.net.entity.ContentModel) v5_0.next()).getContent());
            }
            return v4_3;
        }
    }

    private final boolean R()
    {
        int v0_0 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.b;
        if ((v0_0 != 0) && (v0_0.size() > 30)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final Object S(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$j)) {
            v0_2 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$j(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$j) p8);
            Object v1_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$j) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$j) p8).c = (v1_2 - -2147483648);
            }
        }
        Boolean v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            Boolean v8_3 = com.yunke.rpa.api.By.a.S0("微信个人账号使用规范");
            v0_2.c = 1;
            v8_1 = v8_3.l0(1000, v0_2);
            if (v8_1 != v1_1) {
                if (((com.yunke.rpa.uni.UiObject) v8_1) == null) {
                    Boolean v8_6 = com.yunke.rpa.api.By.a.S0("无法添加朋友");
                    v0_2.c = 2;
                    v8_1 = v8_6.l0(1000, v0_2);
                    if (v8_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final boolean T(com.yunke.rpa.uni.UiObject p3)
    {
        return com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.m(p3, com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.m);
    }

    private final boolean U(android.view.accessibility.AccessibilityNodeInfo p10)
    {
        int v10_3 = p10.getChild((p10.getChildCount() - 1));
        if (v10_3 != 0) {
            int v2_0 = com.yunke.helper.accessibility.n.N(v10_3, com.yunke.helper.util.WechatUI.ID_CONVERSATION_TITLE);
            int v3_1 = com.yunke.helper.accessibility.n.N(v10_3, com.yunke.helper.util.WechatUI.ID_CONVERSATION_MSG);
            v10_3.getBoundsInScreen(new android.graphics.Rect());
            StringBuilder v4_3 = new StringBuilder();
            String v5_0 = v10_3.getText();
            String v6_0 = "";
            if (v5_0 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "lastChild.text ?: \"\"");
            } else {
                v5_0 = "";
            }
            v4_3.append(v5_0);
            v4_3.append(124);
            String v7_1 = v10_3.getContentDescription();
            if (v7_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "lastChild.contentDescription ?: \"\"");
            } else {
                v7_1 = "";
            }
            v4_3.append(v7_1);
            v4_3.append(124);
            int v10_1 = v10_3.getViewIdResourceName();
            if (v10_1 != 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "lastChild.viewIdResourceName ?: \"\"");
                v6_0 = v10_1;
            }
            int v2_1;
            v4_3.append(v6_0);
            v4_3.append(124);
            int v10_2 = 0;
            if (v2_0 == 0) {
                v2_1 = 0;
            } else {
                v2_1 = v2_0.toString();
            }
            v4_3.append(Boolean.valueOf(android.text.TextUtils.isEmpty(v2_1)));
            v4_3.append(124);
            if (v3_1 != 0) {
                v10_2 = v3_1.toString();
            }
            v4_3.append(Boolean.valueOf(android.text.TextUtils.isEmpty(v10_2)));
            int v10_6 = v4_3.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_6, "StringBuilder().apply(builderAction).toString()");
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_6, com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.k)) {
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.k = v10_6;
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.l = 1;
            } else {
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.l = (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.l + 1);
            }
            int v2_10 = com.yunke.helper.script.Script.a.n();
            StringBuilder v4_5 = new StringBuilder();
            v4_5.append("主列表底部标识=");
            v4_5.append(v10_6);
            v4_5.append(", repeatedBottomItemCount=");
            v4_5.append(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.l);
            com.yunke.util.j.a(v2_10, v4_5.toString());
            if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.l < 3) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final Object V(String p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$k v0_2;
        if (!(p12 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$k)) {
            v0_2 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$k(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$k) p12);
            Object v1_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$k) p12).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$k) p12).e = (v1_2 - -2147483648);
            }
        }
        String v11_1;
        String v2_2;
        Object v12_2;
        Object v12_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v12_2 = 0;
            v0_2.a = p11;
            v0_2.b = v12_2;
            v0_2.e = 1;
            String v2_7 = com.yunke.helper.script.util.WechatScriptUtil.a.e0(v0_2);
            if (v2_7 != v1_1) {
                v2_2 = p11;
                v11_1 = v12_2;
                v12_1 = v2_7;
                if (!((Boolean) v12_1).booleanValue()) {
                    Object v12_8 = com.yunke.rpa.api.By.a.S0(v2_2).w0(1);
                    v0_2.a = v2_2;
                    v0_2.b = v11_1;
                    v0_2.e = 2;
                    v12_1 = v12_8.l0(1000, v0_2);
                    if (v12_1 != v1_1) {
                        if (((com.yunke.rpa.uni.UiObject) v12_1) != null) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        } else {
                            com.yunke.rpa.api.By.a.f();
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回一次");
                            v0_2.a = v2_2;
                            v0_2.b = v11_1;
                            v0_2.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) == v1_1) {
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v2_0 == 1) {
                v11_1 = v0_2.b;
                v2_2 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 == 2) {
                    v11_1 = v0_2.b;
                    v2_2 = ((String) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v11_1 = v0_2.b;
                        v2_2 = ((String) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                        v12_2 = (v11_1 + 1);
                        if (v12_2 < 10) {
                            p11 = v2_2;
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    private final Object W(com.yunke.common.net.AutoMaticFriendVerificationModel p48, kotlin.coroutines.Continuation p49)
    {
        boolean v2_0;
        String v1_1;
        if (!(p49 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$l)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$l(this, p49);
        } else {
            v1_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$l) p49);
            boolean v2_17 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$l) p49).l;
            if ((v2_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$l) p49).l = (v2_17 - -2147483648);
                v2_0 = this;
            }
        }
        int v5_0;
        int v17_0;
        int v7_2;
        int v0_67;
        String v1_5;
        Exception v13_19;
        int v0_86;
        int v28_0;
        int v7_3;
        int v9_26;
        String v15_5;
        int v8_30;
        int v4_3;
        int v0_33;
        int v9_28;
        int v0_34;
        int v9_29;
        int v21_2;
        int v4_6;
        int v0_29;
        String v15_10;
        int v7_7;
        int v0_54;
        Exception v13_17;
        int v9_24;
        Exception v13_6;
        String v15_11;
        int v10_0;
        int v0_37;
        int v8_0;
        int v9_14;
        int v6_10;
        int v8_1;
        int v16_0;
        int v8_20;
        boolean v2_11;
        int v0_39;
        int v10_2;
        int v0_3;
        boolean v2_12;
        int v5_1;
        int v8_3;
        String v25_0;
        Exception v13_10;
        int v0_40;
        boolean v2_13;
        int v8_22;
        int v8_4;
        Exception v13_29;
        int v5_2;
        int v0_41;
        int v9_0;
        Exception v13_30;
        int v7_14;
        int v12_0;
        int v9_1;
        int v0_43;
        int v8_6;
        int v14_0;
        int v0_44;
        int v9_3;
        Exception v13_15;
        int v7_17;
        int v26;
        int v12_3;
        int v9_4;
        String v15_2;
        int v20_2;
        int v0_9;
        boolean v2_1;
        int v4_0;
        com.yunke.repository.model.TiktokSendActionModel v27;
        int v7_1;
        int v9_6;
        int v4_1;
        int v0_32 = v1_1.j;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v6_2 = "消息列表，名称，存在";
        int v10_1 = "重新进入";
        com.yunke.repository.model.TiktokSendActionModel v11_0 = "导航到微信主界面失败";
        int v12_2 = "listView";
        int v14_1 = "";
        switch (v1_1.l) {
            case 0:
                v17_0 = 0;
                kotlin.ResultKt.throwOnFailure(v0_32);
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.k = "";
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.l = 0;
                v0_9 = p48;
                v5_1 = v2_0;
                v4_0 = 0;
                v1_1.a = v5_1;
                v1_1.b = v0_9;
                v1_1.c = 0;
                v1_1.d = 0;
                v1_1.e = 0;
                v1_1.g = v4_0;
                v1_1.l = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                    v4_6 = v0_9;
                    v0_44 = v4_0;
                    v7_3 = com.yunke.helper.util.h.q();
                    if (v7_3 != 0) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("查找通过的好友");
                        v8_4 = v7_3.getChildCount();
                        int v9_22 = com.yunke.helper.script.Script.a.n();
                        Exception v13_21 = new StringBuilder();
                        v13_21.append("消息列表childCount==");
                        v13_21.append(v8_4);
                        com.yunke.util.j.c(v9_22, v13_21.toString());
                        v4_0 = v0_44;
                        v0_9 = v4_6;
                        v9_4 = v17_0;
                        if (v9_4 >= v8_4) {
                            String v25_1 = v14_1;
                            int v18 = 1;
                            if (v4_0 < 6) {
                                v14_1 = v25_1;
                            } else {
                                return v25_1;
                            }
                        } else {
                            Exception v13_23 = v7_3.getChild(v9_4);
                            if (v13_23 != null) {
                                v15_5 = com.yunke.helper.accessibility.n.N(v13_23, com.yunke.helper.util.WechatUI.ID_CONVERSATION_TITLE);
                                boolean v2_16 = com.yunke.helper.accessibility.n.N(v13_23, com.yunke.helper.util.WechatUI.ID_CONVERSATION_MSG);
                                if (v2_16) {
                                    Exception v13_24 = v2_16.getText();
                                    v25_0 = v14_1;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_24, "msgView.text");
                                    v28_0 = v6_2;
                                    v26 = v10_1;
                                    v27 = v11_0;
                                    if (kotlin.text.StringsKt.contains$default(v13_24, com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.d, v17_0, 2, 0)) {
                                        int v6_4;
                                        if (v15_5 == null) {
                                            v6_4 = 0;
                                        } else {
                                            v6_4 = v15_5.getText();
                                        }
                                        int v20_3 = String.valueOf(v6_4);
                                        v1_1.a = v5_1;
                                        v1_1.b = v0_9;
                                        v1_1.c = v7_3;
                                        v1_1.d = v15_5;
                                        v1_1.e = v2_16;
                                        v1_1.g = v4_0;
                                        v1_1.h = v8_4;
                                        v1_1.i = v9_4;
                                        v10_2 = 2;
                                        v1_1.l = 2;
                                        String v22_2 = v1_1;
                                        boolean v19_14 = v5_1;
                                        String v1_8 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c0(v19_14, v20_3, 0, v22_2, 2, 0);
                                        if (v1_8 != v3_0) {
                                            v13_19 = v0_9;
                                            v0_43 = v1_8;
                                            v5_0 = v4_0;
                                            v4_3 = v8_4;
                                            v1_1 = v22_2;
                                            v8_1 = v7_3;
                                            v7_17 = v2_16;
                                            v2_13 = v19_14;
                                            if (!((Boolean) v0_43).booleanValue()) {
                                                v6_2 = v28_0;
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "消息列表，点击进入");
                                                boolean v19_15 = com.yunke.rpa.api.By.a.y(v7_17);
                                                if (!v19_15) {
                                                    v7_14 = v15_5;
                                                    v1_1.a = v2_13;
                                                    v1_1.b = v13_19;
                                                    v1_1.c = v8_1;
                                                    v1_1.d = v7_14;
                                                    v1_1.e = 0;
                                                    v1_1.g = v5_0;
                                                    v1_1.h = v4_3;
                                                    v1_1.i = v9_4;
                                                    v1_1.l = 4;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                        v0_40 = v9_4;
                                                        v9_6 = v13_19;
                                                        v13_10 = v2_13;
                                                        com.yunke.repository.model.TiktokSendActionModel v11_11;
                                                        boolean v2_18 = new com.yunke.common.net.entity.FriendVerificationTemplateModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
                                                        com.yunke.repository.model.TiktokSendActionModel v11_6 = com.yunke.helper.task.TaskId.get().autoTerraceId;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_6, "get().autoTerraceId");
                                                        v2_18.setThirdUserId(v11_6);
                                                        com.yunke.repository.model.TiktokSendActionModel v11_8 = com.yunke.helper.task.TaskId.get().autoTerraceName;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_8, "get().autoTerraceName");
                                                        v2_18.setThirdUserName(v11_8);
                                                        if (!com.yunke.util.TaskAutoManager.a.k()) {
                                                            v11_11 = v10_2;
                                                        } else {
                                                            v11_11 = 1;
                                                        }
                                                        v2_18.setExecuteType(v11_11);
                                                        v2_18.setAppLocalityId(String.valueOf(System.currentTimeMillis()));
                                                        v2_18.setFriendType(1);
                                                        if ((android.text.TextUtils.isEmpty(v2_18.getThirdUserId())) || (android.text.TextUtils.isEmpty(v2_18.getThirdUserName()))) {
                                                            com.yunke.repository.model.TiktokSendActionModel v11_18 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.i;
                                                            if (v11_18 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                v11_18 = 0;
                                                            }
                                                            v2_18.setThirdUserId(v11_18.getId());
                                                            com.yunke.repository.model.TiktokSendActionModel v11_20 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.i;
                                                            if (v11_20 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                v11_20 = 0;
                                                            }
                                                            v2_18.setThirdUserName(v11_20.getName());
                                                        }
                                                        if (v7_14 != 0) {
                                                            v2_18.setThirdFriendName(v7_14.getText().toString());
                                                        }
                                                        v1_1.a = v13_10;
                                                        v1_1.b = v9_6;
                                                        v1_1.c = v8_1;
                                                        v1_1.d = v2_18;
                                                        v1_1.g = v5_0;
                                                        v1_1.h = v4_3;
                                                        v1_1.i = v0_40;
                                                        v1_1.l = 5;
                                                        int v7_26 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.getName(v1_1);
                                                        if (v7_26 != v3_0) {
                                                            v1_5 = v0_40;
                                                            v0_39 = v7_26;
                                                            v7_7 = v2_18;
                                                            v2_12 = v1_1;
                                                            int v0_55 = ((String) v0_39);
                                                            if (v0_55.length() > 0) {
                                                                com.yunke.repository.model.TiktokSendActionModel v11_25 = com.yunke.helper.script.Script.a.n();
                                                                int v14_11 = new StringBuilder();
                                                                v14_11.append("成功获取客户昵称: ");
                                                                v14_11.append(v0_55);
                                                                com.yunke.util.j.a(v11_25, v14_11.toString());
                                                                v7_7.setThirdFriendName(v0_55);
                                                            }
                                                            v2_12.a = v13_10;
                                                            v2_12.b = v9_6;
                                                            v2_12.c = v8_1;
                                                            v2_12.d = v7_7;
                                                            v2_12.g = v5_0;
                                                            v2_12.h = v4_3;
                                                            v2_12.i = v1_5;
                                                            v2_12.l = 6;
                                                            v0_37 = v13_10.b0(v0_55, 1, v2_12);
                                                            if (v0_37 != v3_0) {
                                                                if (!((Boolean) v0_37).booleanValue()) {
                                                                    v11_0 = v27;
                                                                    v2_12.a = v13_10;
                                                                    v2_12.b = v9_6;
                                                                    v2_12.c = v8_1;
                                                                    v2_12.d = v7_7;
                                                                    v2_12.g = v5_0;
                                                                    v2_12.h = v4_3;
                                                                    v2_12.i = v1_5;
                                                                    v2_12.l = 8;
                                                                    if (v13_10.s0(v9_6, v7_7, v2_12) != v3_0) {
                                                                        v0_34 = v1_5;
                                                                        v1_1 = v2_12;
                                                                        v1_1.a = v13_10;
                                                                        v1_1.b = v9_6;
                                                                        v1_1.c = v8_1;
                                                                        v1_1.d = v7_7;
                                                                        v1_1.g = v5_0;
                                                                        v1_1.h = v4_3;
                                                                        v1_1.i = v0_34;
                                                                        v1_1.l = 9;
                                                                        if (v13_10.V(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.d, v1_1) != v3_0) {
                                                                            v15_2 = v8_1;
                                                                            v2_11 = v13_10;
                                                                            v13_6 = v7_7;
                                                                            v7_2 = v5_0;
                                                                            v5_2 = v4_3;
                                                                            v4_1 = v0_34;
                                                                            int v0_60 = com.yunke.helper.script.Script.a;
                                                                            com.yunke.util.j.a(v0_60.n(), "从toVerificationPageMain返回");
                                                                            if ((!v9_6.isAutoSend()) || ((v9_6.getContents() == null) || (v9_6.getContents().isEmpty()))) {
                                                                                int v8_29 = com.yunke.helper.script.util.BusinessCardRotationManager.a;
                                                                                int v14_15 = v8_29.d();
                                                                                int v10_6 = ((String) v14_15.component1());
                                                                                int v14_17 = ((String) v14_15.component2());
                                                                                String v48_1 = v0_60;
                                                                                int v0_61 = v48_1.n();
                                                                                v28_0 = v6_2;
                                                                                int v6_6 = new StringBuilder();
                                                                                int v16_2 = v8_29;
                                                                                v6_6.append("获取到企微名片信息: searchName=");
                                                                                v6_6.append(v10_6);
                                                                                v6_6.append(", workName=");
                                                                                v6_6.append(v14_17);
                                                                                com.yunke.util.j.a(v0_61, v6_6.toString());
                                                                                int v0_62 = v48_1.n();
                                                                                int v6_8 = v16_2.g();
                                                                                int v8_34 = new StringBuilder();
                                                                                v16_0 = v12_2;
                                                                                v8_34.append("当前名片状态: ");
                                                                                v8_34.append(v6_8);
                                                                                com.yunke.util.j.a(v0_62, v8_34.toString());
                                                                                if ((android.text.TextUtils.isEmpty(v13_6.getThirdFriendName())) || ((android.text.TextUtils.isEmpty(v10_6)) || (android.text.TextUtils.isEmpty(v14_17)))) {
                                                                                    v10_0 = 0;
                                                                                    v6_10 = v9_6;
                                                                                    v9_29 = v13_6;
                                                                                    v0_67 = v25_0;
                                                                                    v1_1.a = v2_11;
                                                                                    v1_1.b = v6_10;
                                                                                    v1_1.c = v15_2;
                                                                                    v1_1.d = v9_29;
                                                                                    v1_1.e = v0_67;
                                                                                    v1_1.f = 0;
                                                                                    v1_1.g = v7_2;
                                                                                    v1_1.h = v5_2;
                                                                                    v1_1.i = v4_1;
                                                                                    v1_1.l = 12;
                                                                                    if (v2_11.a0(v9_29, v1_1) != v3_0) {
                                                                                        v8_30 = v0_67;
                                                                                        v0_86 = v2_11;
                                                                                        v13_30 = v15_2;
                                                                                        v15_11 = v6_10;
                                                                                        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.b.add(v9_29);
                                                                                        v1_1.a = v0_86;
                                                                                        v1_1.b = v15_11;
                                                                                        v1_1.c = v13_30;
                                                                                        v1_1.d = v8_30;
                                                                                        v1_1.e = 0;
                                                                                        v1_1.g = v7_2;
                                                                                        v1_1.h = v5_2;
                                                                                        v1_1.i = v4_1;
                                                                                        v1_1.l = 13;
                                                                                        if (v0_86.Z(v9_29, v1_1) != v3_0) {
                                                                                            v9_28 = v13_30;
                                                                                            v13_29 = v15_11;
                                                                                            v2_1 = v26;
                                                                                            v15_10 = v0_86;
                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_30, v2_1)) {
                                                                                                v1_1.a = v15_10;
                                                                                                v1_1.b = v13_29;
                                                                                                v1_1.c = v9_28;
                                                                                                v1_1.d = 0;
                                                                                                v1_1.g = v7_2;
                                                                                                v1_1.h = v5_2;
                                                                                                v1_1.i = v4_1;
                                                                                                v1_1.l = 14;
                                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                                                    v8_22 = v9_28;
                                                                                                    v9_26 = v13_29;
                                                                                                    v13_15 = v7_2;
                                                                                                    v0_54 = v5_2;
                                                                                                    v5_1 = v15_10;
                                                                                                    v1_1.a = v5_1;
                                                                                                    v1_1.b = v9_26;
                                                                                                    v1_1.c = v8_22;
                                                                                                    v1_1.g = v13_15;
                                                                                                    v1_1.h = v0_54;
                                                                                                    v1_1.i = v4_1;
                                                                                                    v1_1.l = 15;
                                                                                                    String v22_5 = v1_1;
                                                                                                    String v1_10 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v22_5, 2, 0);
                                                                                                    if (v1_10 != v3_0) {
                                                                                                        v12_3 = v9_26;
                                                                                                        v9_24 = v8_22;
                                                                                                        v8_20 = v0_54;
                                                                                                        v0_32 = v1_10;
                                                                                                        v1_1 = v22_5;
                                                                                                        if (((Boolean) v0_32).booleanValue()) {
                                                                                                            if (v4_1 != (v8_20 - 1)) {
                                                                                                                v14_0 = v16_0;
                                                                                                            } else {
                                                                                                                v13_15++;
                                                                                                                v14_0 = v16_0;
                                                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_24, v14_0);
                                                                                                                if (!v5_1.U(v9_24)) {
                                                                                                                    com.yunke.helper.accessibility.n.l1(v9_24);
                                                                                                                } else {
                                                                                                                    return v25_0;
                                                                                                                }
                                                                                                            }
                                                                                                            v9_1 = v8_20;
                                                                                                            v8_1 = v9_24;
                                                                                                            v0_9 = v12_3;
                                                                                                            v12_0 = v4_1;
                                                                                                            v4_0 = v13_15;
                                                                                                        } else {
                                                                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), v11_0);
                                                                                                            return v11_0;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return v3_0;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                return v2_1;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.util.j.a(v48_1.n(), "需要发送企微名片，准备执行 toSendWorkWechat");
                                                                                    try {
                                                                                        String v22_4 = v13_6.getThirdFriendName();
                                                                                        v1_1.a = v2_11;
                                                                                        v1_1.b = v9_6;
                                                                                        v1_1.c = v15_2;
                                                                                        v1_1.d = v13_6;
                                                                                        v1_1.e = v10_6;
                                                                                        v1_1.f = v14_17;
                                                                                        v1_1.g = v7_2;
                                                                                        v1_1.h = v5_2;
                                                                                        v1_1.i = v4_1;
                                                                                        v1_1.l = 11;
                                                                                        int v24_4 = v1_1;
                                                                                        int v21_5 = v10_6;
                                                                                        int v23_3 = v14_17;
                                                                                        try {
                                                                                            v0_29 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.toSendWorkWechat(0, v21_5, v22_4, v23_3, v24_4);
                                                                                        } catch (int v0_30) {
                                                                                            v20_2 = v9_6;
                                                                                            v9_3 = v21_5;
                                                                                            v8_3 = v23_3;
                                                                                            v1_1 = v24_4;
                                                                                            v21_2 = v2_11;
                                                                                            boolean v2_29 = com.yunke.helper.script.Script.a.n();
                                                                                            int v0_80 = v0_30.getMessage();
                                                                                            int v6_15 = new StringBuilder();
                                                                                            v6_15.append("企微名片发送异常: ");
                                                                                            v6_15.append(v0_80);
                                                                                            com.yunke.util.j.c(v2_29, v6_15.toString());
                                                                                            v10_0 = 0;
                                                                                            v13_6.setWecoms(kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.WecomModel(v9_3, v8_3, 0)));
                                                                                            v9_29 = v13_6;
                                                                                            v6_10 = v20_2;
                                                                                            v2_11 = v21_2;
                                                                                            v0_67 = v26;
                                                                                        }
                                                                                        if (v0_29 != v3_0) {
                                                                                            v20_2 = v9_6;
                                                                                            v9_3 = v21_5;
                                                                                            v8_3 = v23_3;
                                                                                            v1_1 = v24_4;
                                                                                            v21_2 = v2_11;
                                                                                            int v0_70 = ((String) v0_29);
                                                                                            boolean v2_21 = com.yunke.helper.script.Script.a;
                                                                                            com.yunke.util.j.a(v2_21.n(), "企微名片发送完成，返回\'重新进入\'标记");
                                                                                            if (!android.text.TextUtils.isEmpty(v0_70)) {
                                                                                                v13_6.setWecoms(kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.WecomModel(v9_3, v8_3, 0)));
                                                                                                int v0_75 = v2_21.n();
                                                                                                boolean v2_23 = new StringBuilder();
                                                                                                v2_23.append("企微名片发送失败(无消息场景)，记录失败信息: nickname=");
                                                                                                v2_23.append(v9_3);
                                                                                                v2_23.append(", companyName=");
                                                                                                v2_23.append(v8_3);
                                                                                                com.yunke.util.j.a(v0_75, v2_23.toString());
                                                                                            } else {
                                                                                                v13_6.setWecoms(kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.WecomModel(v9_3, v8_3, 1)));
                                                                                                int v0_79 = v2_21.n();
                                                                                                boolean v2_26 = new StringBuilder();
                                                                                                v2_26.append("保存企微名片信息(无消息场景): nickname=");
                                                                                                v2_26.append(v9_3);
                                                                                                v2_26.append(", companyName=");
                                                                                                v2_26.append(v8_3);
                                                                                                com.yunke.util.j.a(v0_79, v2_26.toString());
                                                                                            }
                                                                                            v9_29 = v13_6;
                                                                                            v6_10 = v20_2;
                                                                                            v2_11 = v21_2;
                                                                                            v0_67 = v26;
                                                                                            v10_0 = 0;
                                                                                        }
                                                                                    } catch (int v0_30) {
                                                                                        v20_2 = v9_6;
                                                                                        v9_3 = v10_6;
                                                                                        v8_3 = v14_17;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                v1_1.a = v2_11;
                                                                                v1_1.b = v9_6;
                                                                                v1_1.c = v15_2;
                                                                                v1_1.d = v13_6;
                                                                                v1_1.g = v7_2;
                                                                                v1_1.h = v5_2;
                                                                                v1_1.i = v4_1;
                                                                                v1_1.l = 10;
                                                                                v0_33 = v2_11.g0(v9_6, v13_6, v1_1);
                                                                                if (v0_33 != v3_0) {
                                                                                    v8_6 = v15_2;
                                                                                    v0_67 = ((String) v0_33);
                                                                                    v28_0 = v6_2;
                                                                                    v15_2 = v8_6;
                                                                                    v6_10 = v9_6;
                                                                                    v16_0 = v12_2;
                                                                                    v9_29 = v13_6;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), v6_2);
                                                                    v2_12.a = v13_10;
                                                                    v2_12.b = v9_6;
                                                                    v2_12.c = v8_1;
                                                                    v2_12.d = 0;
                                                                    v2_12.g = v5_0;
                                                                    v2_12.h = v4_3;
                                                                    v2_12.i = v1_5;
                                                                    v2_12.l = 7;
                                                                    v0_3 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v2_12, 2, 0);
                                                                    if (v0_3 != v3_0) {
                                                                        v7_1 = v8_1;
                                                                        v8_0 = v9_6;
                                                                        v9_0 = v13_10;
                                                                        if (((Boolean) v0_3).booleanValue()) {
                                                                            v11_0 = v27;
                                                                            if (v1_5 == (v4_3 - 1)) {
                                                                                v5_0++;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, v12_2);
                                                                                if (!v9_0.U(v7_1)) {
                                                                                    com.yunke.helper.accessibility.n.l1(v7_1);
                                                                                } else {
                                                                                    return v25_0;
                                                                                }
                                                                            }
                                                                            v9_1 = v4_3;
                                                                            v4_0 = v5_0;
                                                                            v5_1 = v9_0;
                                                                            v28_0 = v6_2;
                                                                            v0_9 = v8_0;
                                                                            v14_0 = v12_2;
                                                                            v10_0 = 0;
                                                                            v12_0 = v1_5;
                                                                            v1_1 = v2_12;
                                                                            v8_1 = v7_1;
                                                                            v2_1 = v26;
                                                                        } else {
                                                                            com.yunke.repository.model.TiktokSendActionModel v11_1 = v27;
                                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), v11_1);
                                                                            return v11_1;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    v1_1.a = v2_13;
                                                    v1_1.b = v13_19;
                                                    v1_1.c = v8_1;
                                                    v1_1.d = v15_5;
                                                    v1_1.e = 0;
                                                    v1_1.g = v5_0;
                                                    v1_1.h = v4_3;
                                                    v1_1.i = v9_4;
                                                    v1_1.l = 3;
                                                    String v22_3 = v1_1;
                                                    if (com.yunke.rpa.uni.UiObject.B(v19_15, 0, 0, v22_3, 3, 0) != v3_0) {
                                                        v0_41 = v9_4;
                                                        v9_14 = v13_19;
                                                        v7_14 = v15_5;
                                                        v1_1 = v22_3;
                                                        v13_17 = v2_13;
                                                        v2_13 = v13_17;
                                                        v13_19 = v9_14;
                                                        v9_4 = v0_41;
                                                    }
                                                }
                                            } else {
                                                int v6_0 = v28_0;
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), v6_0);
                                                if (v9_4 == (v4_3 - 1)) {
                                                    v5_0++;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, v12_2);
                                                    if (!v2_13.U(v8_1)) {
                                                        com.yunke.helper.accessibility.n.l1(v8_1);
                                                    } else {
                                                        return v25_0;
                                                    }
                                                }
                                                v28_0 = v6_0;
                                                v14_0 = v12_2;
                                                v0_9 = v13_19;
                                                v11_0 = v27;
                                                v10_0 = 0;
                                                v12_0 = v9_4;
                                                v9_1 = v4_3;
                                                v4_0 = v5_0;
                                                v5_1 = v2_13;
                                                v2_1 = v26;
                                            }
                                        }
                                    } else {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "消息列表，内容，不包含通过内容");
                                        if (v9_4 == (v8_4 - 1)) {
                                            v4_0++;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, v12_2);
                                            if (!v5_1.U(v7_3)) {
                                                com.yunke.helper.accessibility.n.l1(v7_3);
                                            } else {
                                                return v25_0;
                                            }
                                        }
                                        v14_0 = v12_2;
                                        v2_1 = v26;
                                        v11_0 = v27;
                                        v10_0 = 0;
                                    }
                                } else {
                                    boolean v2_7 = com.yunke.helper.script.Script.a.n();
                                    Exception v13_1 = new StringBuilder();
                                    v13_1.append("消息列表，没有找到index==");
                                    v13_1.append(v9_4);
                                    com.yunke.util.j.c(v2_7, v13_1.toString());
                                    if (v9_4 != (v8_4 - 1)) {
                                        v28_0 = v6_2;
                                        v2_1 = v10_1;
                                        v25_0 = v14_1;
                                        v10_0 = v17_0;
                                        v14_0 = v12_2;
                                    } else {
                                        v4_0++;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, v12_2);
                                        if (!v5_1.U(v7_3)) {
                                            com.yunke.helper.accessibility.n.l1(v7_3);
                                        } else {
                                            return v14_1;
                                        }
                                    }
                                }
                            } else {
                                if (v9_4 != (v8_4 - 1)) {
                                } else {
                                    v4_0++;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, v12_2);
                                    if (!v5_1.U(v7_3)) {
                                        com.yunke.helper.accessibility.n.l1(v7_3);
                                    } else {
                                        return v14_1;
                                    }
                                }
                            }
                            v12_0 = v9_4;
                            v9_1 = v8_4;
                            v8_1 = v7_3;
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "未找到ListView");
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到列表");
                        return "未找到";
                    }
                } else {
                    return v3_0;
                }
            case 1:
                v17_0 = 0;
                v0_44 = v1_1.g;
                v4_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                v5_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                break;
            case 2:
                boolean v19_10 = v0_32;
                int v0_42 = v1_1.i;
                v4_3 = v1_1.h;
                v5_0 = v1_1.g;
                v7_17 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.e);
                int v8_17 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.d);
                int v9_16 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v13_19 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                String v15_4 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v19_10);
                v28_0 = "消息列表，名称，存在";
                v26 = "重新进入";
                v27 = "导航到微信主界面失败";
                v25_0 = "";
                v2_13 = v15_4;
                v10_2 = 2;
                v15_5 = v8_17;
                v8_1 = v9_16;
                v9_4 = v0_42;
                v0_43 = v19_10;
                break;
            case 3:
                v0_41 = v1_1.i;
                v4_3 = v1_1.h;
                v5_0 = v1_1.g;
                v7_14 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.d);
                v8_1 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v9_14 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                v13_17 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v26 = "重新进入";
                v27 = "导航到微信主界面失败";
                v25_0 = "";
                v10_2 = 2;
                break;
            case 4:
                v0_40 = v1_1.i;
                v4_3 = v1_1.h;
                v5_0 = v1_1.g;
                v7_14 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.d);
                v8_1 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v9_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                v13_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v26 = "重新进入";
                v27 = "导航到微信主界面失败";
                v25_0 = "";
                v10_2 = 2;
                break;
            case 5:
                boolean v19_7 = v0_32;
                int v0_38 = v1_1.i;
                v4_3 = v1_1.h;
                v5_0 = v1_1.g;
                v7_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.d);
                v8_1 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v9_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                v13_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v19_7);
                v2_12 = v1_1;
                v26 = "重新进入";
                v27 = "导航到微信主界面失败";
                v25_0 = "";
                v1_5 = v0_38;
                v0_39 = v19_7;
                break;
            case 6:
                boolean v19_6 = v0_32;
                int v0_36 = v1_1.i;
                v4_3 = v1_1.h;
                v5_0 = v1_1.g;
                v7_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.d);
                v8_1 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v9_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                v13_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v19_6);
                v2_12 = v1_1;
                v26 = "重新进入";
                v27 = "导航到微信主界面失败";
                v25_0 = "";
                v1_5 = v0_36;
                v0_37 = v19_6;
                break;
            case 7:
                boolean v19_5 = v0_32;
                int v0_35 = v1_1.i;
                v4_3 = v1_1.h;
                v5_0 = v1_1.g;
                v7_1 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v8_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                v9_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v19_5);
                v2_12 = v1_1;
                v26 = "重新进入";
                v27 = "导航到微信主界面失败";
                v25_0 = "";
                v1_5 = v0_35;
                v0_3 = v19_5;
                break;
            case 8:
                v0_34 = v1_1.i;
                v4_3 = v1_1.h;
                v5_0 = v1_1.g;
                v7_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.d);
                v8_1 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v9_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                v13_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v26 = "重新进入";
                v25_0 = "";
                break;
            case 9:
                v0_34 = v1_1.i;
                v4_3 = v1_1.h;
                v5_0 = v1_1.g;
                v7_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.d);
                v8_1 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v9_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                v13_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v26 = "重新进入";
                v25_0 = "";
                break;
            case 10:
                boolean v19_2 = v0_32;
                int v0_31 = v1_1.i;
                int v4_2 = v1_1.h;
                int v5_3 = v1_1.g;
                int v7_5 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.d);
                v8_6 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v9_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                Exception v13_8 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v19_2);
                v26 = "重新进入";
                v2_11 = v13_8;
                v25_0 = "";
                v13_6 = v7_5;
                v7_2 = v5_3;
                v5_2 = v4_2;
                v4_1 = v0_31;
                v0_33 = v19_2;
                break;
            case 11:
                boolean v19_1 = v0_32;
                v4_1 = v1_1.i;
                v5_2 = v1_1.h;
                v7_2 = v1_1.g;
                v8_3 = ((String) v1_1.f);
                v9_3 = ((String) v1_1.e);
                v13_6 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.d);
                v15_2 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v20_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                v21_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                try {
                    kotlin.ResultKt.throwOnFailure(v19_1);
                    v28_0 = "消息列表，名称，存在";
                    v26 = "重新进入";
                    v16_0 = "listView";
                    v25_0 = "";
                    v0_29 = v19_1;
                } catch (int v0_30) {
                    v28_0 = "消息列表，名称，存在";
                    v26 = "重新进入";
                    v16_0 = "listView";
                    v25_0 = "";
                }
                break;
            case 12:
                v4_1 = v1_1.i;
                v5_2 = v1_1.h;
                v7_2 = v1_1.g;
                v8_30 = ((String) v1_1.e);
                v9_29 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v1_1.d);
                v13_30 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v15_11 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                v0_86 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v28_0 = "消息列表，名称，存在";
                v26 = "重新进入";
                v16_0 = "listView";
                v25_0 = "";
                v10_0 = 0;
                break;
            case 13:
                v4_1 = v1_1.i;
                v5_2 = v1_1.h;
                v7_2 = v1_1.g;
                v8_30 = ((String) v1_1.d);
                v9_28 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v13_29 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                v15_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v28_0 = "消息列表，名称，存在";
                v2_1 = "重新进入";
                v16_0 = "listView";
                v25_0 = "";
                v10_0 = 0;
                break;
            case 14:
                v4_1 = v1_1.i;
                int v5_6 = v1_1.h;
                int v7_22 = v1_1.g;
                v8_22 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                v9_26 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                Exception v13_27 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v0_54 = v5_6;
                v28_0 = "消息列表，名称，存在";
                v2_1 = "重新进入";
                v16_0 = "listView";
                v5_1 = v13_27;
                v25_0 = "";
                v10_0 = 0;
                v13_15 = v7_22;
                break;
            case 15:
                v4_1 = v1_1.i;
                int v7_12 = v1_1.h;
                v13_15 = v1_1.g;
                int v8_16 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.c);
                int v9_18 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_1.b);
                v5_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v28_0 = "消息列表，名称，存在";
                v2_1 = "重新进入";
                v16_0 = "listView";
                v25_0 = "";
                v10_0 = 0;
                v12_3 = v9_18;
                v9_24 = v8_16;
                v8_20 = v7_12;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v7_3 = v8_1;
        v8_4 = v9_1;
        v17_0 = v10_0;
        v9_4 = (v12_0 + 1);
        v12_2 = v14_0;
        v14_1 = v25_0;
        v6_2 = v28_0;
        v10_1 = v2_1;
    }

    private final Object X(kotlin.coroutines.Continuation p17)
    {
        String v2_1;
        if (!(p17 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$m)) {
            v2_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$m(this, p17);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$m) p17);
            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_15 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$m) p17).d;
            if ((v3_15 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$m) p17).d = (v3_15 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v15;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_2;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$m v6 = v2_1;
        Object v1_11 = v6.b;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_9 = v6.d;
        if (v3_9 == null) {
            kotlin.ResultKt.throwOnFailure(v1_11);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "进入noHasNewFriend");
            Object v1_26 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
            v6.a = this;
            v6.d = 1;
            v1_11 = v1_26.l0(2000, v6);
            if (v1_11 != v2_3) {
                v15 = this;
                Object v1_27 = ((com.yunke.rpa.uni.UiObject) v1_11);
                if (v1_27 != null) {
                    com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_14 = com.yunke.helper.script.Script.a;
                    com.yunke.util.j.c(v3_14.n(), "进入noHasNewFriend--rv");
                    if (v1_27.p() != 0) {
                        int v5_4 = v3_14.n();
                        int v7_4 = new StringBuilder();
                        v7_4.append("进入noHasNewFriend--");
                        v7_4.append(v1_27);
                        com.yunke.util.j.c(v5_4, v7_4.toString());
                        Object v1_28 = v1_27.o(0);
                        if (v1_28 != null) {
                            int v5_5 = v3_14.n();
                            int v7_6 = v1_28.p();
                            StringBuilder v9_2 = new StringBuilder();
                            v9_2.append("进入noHasNewFriend--");
                            v9_2.append(v7_6);
                            com.yunke.util.j.c(v5_5, v9_2.toString());
                            Object v1_29 = v1_28.I(com.yunke.rpa.api.By.a.q("android.widget.RelativeLayout").w0(1));
                            if ((v1_29 != null) && (!v1_29.isEmpty())) {
                                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_16 = v3_14.n();
                                int v5_11 = v1_29.size();
                                int v7_0 = new StringBuilder();
                                v7_0.append("进入noHasNewFriend--");
                                v7_0.append(v5_11);
                                com.yunke.util.j.c(v3_16, v7_0.toString());
                                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_1 = ((com.yunke.rpa.uni.UiObject) v1_29.get(0));
                                v6.a = v15;
                                v6.d = 2;
                                if (com.yunke.rpa.uni.UiObject.B(v3_1, 0, 0, v6, 3, 0) != v2_3) {
                                    v3_2 = v15;
                                    v6.a = 0;
                                    v6.d = 3;
                                    if (v3_2.d0(1000, v6) != v2_3) {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "进入noHasNewFriend--end");
                                        Object v1_16 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("新的朋友");
                                        v6.d = 4;
                                        v1_11 = v1_16.l0(2000, v6);
                                        if (v1_11 == v2_3) {
                                            return v2_3;
                                        }
                                    }
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到列表");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v3_9 == 1) {
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v3_13 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_11);
                v15 = v3_13;
            } else {
                if (v3_9 == 2) {
                    v3_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                    kotlin.ResultKt.throwOnFailure(v1_11);
                } else {
                    if (v3_9 == 3) {
                        kotlin.ResultKt.throwOnFailure(v1_11);
                    } else {
                        if (v3_9 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v1_11);
                        }
                    }
                }
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v1_11) != null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final Object Y(kotlin.coroutines.Continuation p32)
    {
        int v2_1;
        if (!(p32 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$n)) {
            v2_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$n(this, p32);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$n) p32);
            Object v3_3 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$n) p32).d;
            if ((v3_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$n) p32).d = (v3_3 - -2147483648);
            }
        }
        int v2_2;
        String v4_2;
        Boolean v1_20;
        Boolean v1_1 = v2_1.b;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v2_1.d;
        int v29 = 0;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            Boolean v1_9 = com.yunke.rpa.api.By.a.R0("朋友推荐").w0(1);
            v2_1.a = this;
            v2_1.d = 1;
            v1_1 = v1_9.l0(2000, v2_1);
            if (v1_1 != v3_2) {
                v4_2 = this;
                Boolean v1_10 = ((com.yunke.rpa.uni.UiObject) v1_1);
                if (v1_10 != null) {
                    int v11_3 = (v1_10.l().bottom + (v1_10.l().bottom - v1_10.l().top));
                    Boolean v1_13 = (v1_10.l().right - 120);
                    v2_1.a = v4_2;
                    v2_1.d = 2;
                    if (com.yunke.rpa.api.By.a.P(v1_13, v11_3, v2_1) != v3_2) {
                        v2_1.a = 0;
                        v2_1.d = 3;
                        if (v4_2.d0(2000, v2_1) != v3_2) {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "进入noHasNewFriend--end");
                            v1_20 = v3_2;
                            v2_1.d = 4;
                            v2_2 = 1;
                            Object v3_1 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "新的朋友", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v2_1, 2096126, 0);
                            if (v3_1 != v1_20) {
                                v1_1 = v3_1;
                            } else {
                                return v1_20;
                            }
                        } else {
                            v1_20 = v3_2;
                            return v1_20;
                        }
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到朋友推荐");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
            } else {
                if (v4_0 == 2) {
                    v4_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                } else {
                    if (v4_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v1_1);
                    } else {
                        if (v4_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v1_1);
                            v2_2 = 1;
                        }
                    }
                }
            }
        }
        Boolean v1_4 = ((CharSequence) v1_1);
        if ((v1_4 == null) || (v1_4.length() == 0)) {
            v29 = v2_2;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29);
    }

    private final Object Z(com.yunke.common.net.entity.FriendVerificationTemplateModel p5, kotlin.coroutines.Continuation p6)
    {
        android.content.Intent v1_1 = new android.content.Intent();
        v1_1.putExtra("type", 82);
        v1_1.putExtra("body", com.yunke.util.GsonUtils.a.d(p5));
        v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v1_1);
        kotlin.Unit v5_2 = this.d0(500, p6);
        if (v5_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v5_2;
        }
    }

    public static final synthetic Object a(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.F(p1, p2);
    }

    private final Object a0(com.yunke.common.net.entity.FriendVerificationTemplateModel p1, kotlin.coroutines.Continuation p2)
    {
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object b(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.G(p1);
    }

    private final Object b0(String p12, boolean p13, kotlin.coroutines.Continuation p14)
    {
        if ((!android.text.TextUtils.isEmpty(p12)) && (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "null"))) {
            if (!kotlin.collections.CollectionsKt.contains(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c, p12)) {
                if (p13 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p12);
                    com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c.add(p12);
                    String v13_5 = com.yunke.helper.script.Script.a;
                    StringBuilder v14_6 = v13_5.n();
                    String v0_3 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c.size();
                    String v2_1 = new StringBuilder();
                    v2_1.append("添加人员[");
                    v2_1.append(p12);
                    v2_1.append("]到已发送列表，当前数量: ");
                    v2_1.append(v0_3);
                    com.yunke.util.j.a(v14_6, v2_1.toString());
                    if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c.size() > 100) {
                        String v2_2 = kotlin.collections.CollectionsKt.toList(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c.subList(0, 50));
                        Boolean v12_16 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c;
                        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c = kotlin.collections.CollectionsKt.toMutableList(v12_16.subList(50, v12_16.size()));
                        Boolean v12_19 = v13_5.n();
                        StringBuilder v14_11 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c.size();
                        String v0_6 = new StringBuilder();
                        v0_6.append("列表超过100个，移除最早的50个人员，当前剩余: ");
                        v0_6.append(v14_11);
                        v0_6.append("个");
                        com.yunke.util.j.a(v12_19, v0_6.toString());
                        Boolean v12_20 = v13_5.n();
                        StringBuilder v14_15 = kotlin.collections.CollectionsKt.joinToString$default(v2_2, ", ", 0, 0, 0, 0, 0, 62, 0);
                        String v0_8 = new StringBuilder();
                        v0_8.append("已移除的人员: ");
                        v0_8.append(v14_15);
                        com.yunke.util.j.a(v12_20, v0_8.toString());
                    }
                    try {
                        com.yunke.common.utils.b0.s("key_wx_auto_send_msg_person_history", com.yunke.util.GsonUtils.a.d(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c));
                        com.yunke.util.j.a(v13_5.n(), "已发送消息人员名单已保存到SP");
                    } catch (String v0_9) {
                        Boolean v12_24 = v0_9;
                        String v13_1 = com.yunke.helper.script.Script.a.n();
                        Boolean v12_1 = v12_24.getMessage();
                        StringBuilder v14_3 = new StringBuilder();
                        v14_3.append("保存已发送消息人员名单到SP异常: ");
                        v14_3.append(v12_1);
                        com.yunke.util.j.c(v13_1, v14_3.toString());
                    }
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                String v13_3 = com.yunke.helper.script.Script.a.n();
                StringBuilder v14_5 = new StringBuilder();
                v14_5.append("人员[");
                v14_5.append(p12);
                v14_5.append("]已存在于已发送列表中");
                com.yunke.util.j.a(v13_3, v14_5.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public static final synthetic Object c(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, java.util.List p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.H(p1, p2, p3, p4);
    }

    static synthetic Object c0(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, String p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.b0(p1, p2, p3);
    }

    public static final synthetic Object d(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.I(p1);
    }

    public static final synthetic Object e(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.J(p1);
    }

    public static synthetic Object e0(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, long p1, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 500;
        }
        return p0.d0(p1, p3);
    }

    public static final synthetic Object f(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, String p1, com.yunke.helper.script.wechat.WechatShareScript$ShareType p2, kotlin.coroutines.Continuation p3)
    {
        return p0.K(p1, p2, p3);
    }

    private final Object f0(String p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$o)) {
            v2_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$o(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$o) p20);
            com.yunke.rpa.uni.UiObject v3_15 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$o) p20).f;
            if ((v3_15 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$o) p20).f = (v3_15 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$o v6 = v2_1;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v4_2;
        com.yunke.rpa.uni.UiObject v3_4;
        Boolean v1_24;
        com.yunke.rpa.uni.UiObject v3_1;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v4_4;
        com.yunke.rpa.uni.UiObject v3_11;
        com.yunke.rpa.uni.UiObject v3_16;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v4_1;
        int v5_0;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v4_11;
        Boolean v1_12 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_12);
                Boolean v1_28 = com.yunke.rpa.api.By.a.q("android.widget.EditText").n0("搜索").w0(1);
                v6.a = this;
                v6.b = p19;
                v6.f = 1;
                Boolean v1_29 = v1_28.l0(2000, v6);
                if (v1_29 != v2_2) {
                    v3_16 = v1_29;
                    v1_24 = p19;
                    v4_11 = this;
                    v3_11 = ((com.yunke.rpa.uni.UiObject) v3_16);
                    if (v3_11 != null) {
                        v6.a = v4_11;
                        v6.b = v1_24;
                        v6.c = v3_11;
                        v6.f = 2;
                        if (com.yunke.rpa.uni.UiObject.w(v3_11, 0, 0, v6, 3, 0) != v2_2) {
                            v4_1 = v1_24;
                            v5_0 = v4_11;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签输入点击");
                            v6.a = v5_0;
                            v6.b = v4_1;
                            v6.c = v3_11;
                            v6.f = 3;
                            if (v5_0.d0(1500, v6) != v2_2) {
                                v3_11.H0(v4_1);
                                v6.a = v5_0;
                                v6.b = v4_1;
                                v6.c = 0;
                                v6.f = 4;
                                if (v5_0.d0(2000, v6) != v2_2) {
                                    v3_1 = v4_1;
                                    v4_2 = v5_0;
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签输入完成");
                                    Boolean v1_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v3_1);
                                    v6.a = v4_2;
                                    v6.b = v3_1;
                                    v6.f = 5;
                                    v1_12 = v1_11.l0(1000, v6);
                                    if (v1_12 != v2_2) {
                                        com.yunke.rpa.uni.UiObject v12_0 = v3_1;
                                        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v13 = v4_2;
                                        com.yunke.rpa.uni.UiObject v3_3 = ((com.yunke.rpa.uni.UiObject) v1_12);
                                        if (v3_3 == null) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        } else {
                                            v6.a = v13;
                                            v6.b = v12_0;
                                            v6.f = 6;
                                            if (com.yunke.rpa.uni.UiObject.w(v3_3, 0, 0, v6, 3, 0) != v2_2) {
                                                v3_4 = v12_0;
                                                v4_4 = v13;
                                                Boolean v1_17 = com.yunke.helper.script.Script.a.n();
                                                int v5_6 = new StringBuilder();
                                                v5_6.append("点击标签");
                                                v5_6.append(v3_4);
                                                com.yunke.util.j.a(v1_17, v5_6.toString());
                                                v6.a = 0;
                                                v6.b = 0;
                                                v6.f = 7;
                                                if (v4_4.d0(1000, v6) != v2_2) {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                }
            case 1:
                com.yunke.rpa.uni.UiObject v3_14 = ((String) v6.b);
                v4_11 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                v3_16 = v1_12;
                v1_24 = v3_14;
                break;
            case 2:
                v3_11 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v4_1 = ((String) v6.b);
                v5_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 3:
                v3_11 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v4_1 = ((String) v6.b);
                v5_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 4:
                v3_1 = ((String) v6.b);
                v4_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 5:
                v3_1 = ((String) v6.b);
                v4_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 6:
                v3_4 = ((String) v6.b);
                v4_4 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_12);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_12);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public static final synthetic Object g(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.M(p1, p2);
    }

    private final Object g0(com.yunke.common.net.AutoMaticFriendVerificationModel p31, com.yunke.common.net.entity.FriendVerificationTemplateModel p32, kotlin.coroutines.Continuation p33)
    {
        int v2_6;
        if (!(p33 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$p)) {
            v2_6 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$p(this, p33);
        } else {
            v2_6 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$p) p33);
            String v3_38 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$p) p33).q;
            if ((v3_38 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$p) p33).q = (v3_38 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$p v6_0 = v2_6;
        try {
            int v1_72;
            String v5_6;
            int v1_73;
            int v0_38;
            java.util.Map v19_25;
            String v13_11;
            int v8_0;
            int v8_1;
            String v13_12;
            String v13_13;
            int v0_41;
            String v3_1;
            int v8_2;
            String v21_3;
            int v0_42;
            int v8_4;
            String v3_3;
            String v3_0;
            int v1_79;
            int v8_5;
            long v32_3;
            int v1_80;
            String v5_14;
            String v13_17;
            int v1_81;
            String v5_15;
            int v8_8;
            String v3_7;
            int v8_9;
            String v3_8;
            int v0_48;
            int v8_10;
            String v5_18;
            int v0_50;
            int v8_12;
            Object v11_34;
            int v0_52;
            Object v11_35;
            int v1_88;
            int v0_54;
            int v8_16;
            int v1_17;
            String v3_15;
            int v0_55;
            String v5_25;
            String v3_17;
            kotlin.Unit v12_0;
            int v1_20;
            String v5_27;
            int v15_8;
            int v0_59;
            int v2_40;
            kotlin.Unit v12_2;
            int v9_0;
            String v4_4;
            String v3_20;
            kotlin.Unit v12_3;
            String v13_32;
            String v4_5;
            kotlin.Unit v12_4;
            int v0_61;
            int v2_37;
            int v0_62;
            kotlin.Unit v12_5;
            int v15_10;
            String v3_23;
            kotlin.Unit v12_7;
            String v3_24;
            int v0_138;
            kotlin.Unit v12_8;
            int v0_65;
            kotlin.Unit v12_9;
            String v3_26;
            String v14_0;
            long v10_0;
            int v0_140;
            String v4_12;
            kotlin.Unit v12_11;
            String v14_2;
            java.util.Map v19_0;
            String v14_3;
            String v14_4;
            kotlin.Unit v12_14;
            kotlin.Unit v12_15;
            String v14_6;
            String v14_7;
            String v14_8;
            long v10_9;
            int v1_38;
            int v7_1;
            String v14_10;
            int v7_2;
            String v4_22;
            int v7_3;
            long v10_12;
            String v14_13;
            int v0_80;
            String v3_42;
            int v15_7;
            int v7_9;
            long v10_18;
            int v0_85;
            String v4_30;
            int v0_86;
            long v10_19;
            String v3_46;
            int v7_13;
            Object v11_0;
            int v0_18;
            Object v11_2;
            int v0_91;
            Object v11_3;
            int v7_17;
            int v0_92;
            kotlin.Unit v12_35;
            Object v11_4;
            int v7_18;
            Object v11_5;
            int v1_58;
            String v3_56;
            Object v11_8;
            kotlin.Unit v12_40;
            int v0_98;
            int v2_48;
            kotlin.Unit v12_41;
            int v1_61;
            Object v11_11;
            int v1_62;
            int v22_2;
            int v2_8;
            Object v11_12;
            String v31_1;
            int v7_26;
            String v13_1;
            Object v11_14;
            int v7_28;
            String v5_1;
            int v15_1;
            String v13_3;
            String v5_2;
            int v0_33;
            String v5_3;
            Object v11_17;
            String v13_5;
            String v13_6;
            Object v11_19;
            int v15_5;
            String v5_5;
            String v13_8;
            int v0_2 = v6_0.o;
            int v2_39 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int v9_8 = "相册";
            long v10_8 = "---index-----";
            switch (v6_0.q) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    int v0_146 = com.yunke.rpa.api.By.a.q("ImageButton").w("更多功能按钮");
                    v6_0.a = this;
                    v3_46 = p31;
                    v6_0.b = p31;
                    v6_0.c = p32;
                    v6_0.q = 1;
                    int v0_147 = v0_146.l0(2000, v6_0);
                    if (v0_147 != v2_39) {
                        v19_25 = v0_147;
                        v12_35 = this;
                        v11_35 = p32;
                        int v0_148 = v3_46;
                        String v3_50 = ((com.yunke.rpa.uni.UiObject) v19_25);
                        if (v3_50 != null) {
                            v6_0.a = v12_35;
                            v6_0.b = v0_148;
                            v6_0.c = v11_35;
                            v6_0.q = 2;
                            v31_1 = "重新进入";
                            v13_32 = 1000;
                            if (com.yunke.rpa.uni.UiObject.B(v3_50, 0, 0, v6_0, 3, 0) != v2_39) {
                                v3_42 = v0_148;
                                v0_140 = v11_35;
                                v5_27 = v12_35;
                                v6_0.a = v5_27;
                                v6_0.b = v3_42;
                                v6_0.c = v0_140;
                                v6_0.q = 3;
                                if (v5_27.d0(v13_32, v6_0) != v2_39) {
                                    v7_26 = v0_140;
                                    v8_16 = v3_42;
                                    v11_34 = v5_27;
                                    int v0_151;
                                    if (!android.text.TextUtils.isEmpty(v7_26.getThirdFriendName())) {
                                        v0_151 = v7_26.getThirdFriendName();
                                    } else {
                                        v0_151 = v7_26.getThirdFriendNameOrigin();
                                    }
                                    if (!android.text.TextUtils.isEmpty(v0_151)) {
                                        v5_25 = v0_151;
                                    } else {
                                        v5_25 = "";
                                    }
                                    int v0_152 = v8_16.getContents();
                                    v6_0.a = v11_34;
                                    v6_0.b = v8_16;
                                    v6_0.c = v7_26;
                                    v6_0.d = v5_25;
                                    v6_0.h = 0;
                                    v6_0.i = 0;
                                    v6_0.q = 4;
                                    v0_138 = v11_34.H(v0_152, v8_16, v5_25, v6_0);
                                    if (v0_138 != v2_39) {
                                        v3_24 = 0;
                                        v4_5 = 0;
                                        v0_33 = ((java.util.List) v0_138);
                                        kotlin.Unit v12_37 = com.yunke.helper.script.Script.a.n();
                                        int v15_28 = v0_33.size();
                                        String v13_35 = new StringBuilder();
                                        v13_35.append("消息变量替换完成，处理消息数量: ");
                                        v13_35.append(v15_28);
                                        com.yunke.util.j.a(v12_37, v13_35.toString());
                                        v14_4 = v0_33.size();
                                        v13_13 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.canUseFastSend(v0_33);
                                        v12_4 = v11_34;
                                        v11_4 = v8_16;
                                        v8_2 = v7_26;
                                        v7_18 = v5_25;
                                        v5_15 = 0;
                                        if (v5_15 >= v14_4) {
                                            v9_0 = v2_39;
                                            int v1_89 = v3_24;
                                            v6_0.a = v12_4;
                                            v6_0.b = v11_4;
                                            v6_0.c = v8_2;
                                            v6_0.d = v7_18;
                                            v6_0.e = 0;
                                            v6_0.f = 0;
                                            v6_0.h = v1_89;
                                            v6_0.q = 25;
                                            v0_2 = com.yunke.helper.script.notification.WechatSendSmallRoutineManager.INSTANCE.getNonXcxContentList(v0_33, v6_0);
                                            if (v0_2 != v9_0) {
                                                v3_56 = v1_89;
                                                v14_0 = v11_4;
                                                v10_18 = v12_4;
                                                v11_0 = v7_18;
                                                v12_41 = v8_2;
                                                int v15_30 = v6_0;
                                                v7_28 = kotlin.collections.CollectionsKt.toMutableList(((java.util.Collection) v0_2));
                                                if (v3_56 == null) {
                                                    v5_18 = v31_1;
                                                    v15_30.a = v10_18;
                                                    v15_30.b = 0;
                                                    v15_30.c = 0;
                                                    v15_30.d = 0;
                                                    v15_30.q = 30;
                                                    v0_2 = v10_18.N(v11_0, v12_41, "", v14_0, v15_30);
                                                    if (v0_2 != v9_0) {
                                                        v3_26 = v10_18;
                                                        v6_0 = v15_30;
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(((String) v0_2), v5_18)) {
                                                            v6_0.a = v3_26;
                                                            v6_0.q = 31;
                                                            if (v3_26.d0(1000, v6_0) != v9_0) {
                                                                int v0_162 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("音视频通话").w0(1);
                                                                v6_0.a = v3_26;
                                                                v6_0.q = 32;
                                                                v13_17 = 1000;
                                                                v0_2 = v0_162.l0(1000, v6_0);
                                                                if (v0_2 != v9_0) {
                                                                    if (((com.yunke.rpa.uni.UiObject) v0_2) == null) {
                                                                        return "";
                                                                    } else {
                                                                        com.yunke.rpa.api.By.a.f();
                                                                        v6_0.a = 0;
                                                                        v6_0.q = 33;
                                                                        if (v3_26.d0(v13_17, v6_0) != v9_0) {
                                                                            return "";
                                                                        } else {
                                                                            return v9_0;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v9_0;
                                                                }
                                                            } else {
                                                                return v9_0;
                                                            }
                                                        } else {
                                                            return v5_18;
                                                        }
                                                    } else {
                                                        return v9_0;
                                                    }
                                                } else {
                                                    com.yunke.rpa.api.By.a.f();
                                                    v15_30.a = v10_18;
                                                    v15_30.b = v14_0;
                                                    v15_30.c = v12_41;
                                                    v15_30.d = v11_0;
                                                    v15_30.e = v7_28;
                                                    v15_30.f = "";
                                                    v15_30.q = 26;
                                                    if (v10_18.d0(1000, v15_30) != v9_0) {
                                                        v12_40 = v10_18;
                                                        v10_19 = v12_41;
                                                        v8_12 = "";
                                                        v6_0 = v15_30;
                                                        v10_19.setTemplateId(v14_0.getId());
                                                        v10_19.setContents(v7_28);
                                                        int v0_172 = com.yunke.helper.script.util.BusinessCardRotationManager.a;
                                                        int v1_95 = v0_172.d();
                                                        String v3_58 = ((String) v1_95.component1());
                                                        String v5_37 = ((String) v1_95.component2());
                                                        int v1_97 = com.yunke.helper.script.Script.a;
                                                        int v2_55 = v1_97.n();
                                                        String v4_41 = new StringBuilder();
                                                        v4_41.append("获取到企微名片信息: searchName=");
                                                        v4_41.append(v3_58);
                                                        v4_41.append(", workName=");
                                                        v4_41.append(v5_37);
                                                        com.yunke.util.j.a(v2_55, v4_41.toString());
                                                        int v2_56 = v1_97.n();
                                                        int v0_173 = v0_172.g();
                                                        String v4_44 = new StringBuilder();
                                                        v4_44.append("当前名片状态: ");
                                                        v4_44.append(v0_173);
                                                        com.yunke.util.j.a(v2_56, v4_44.toString());
                                                        if ((android.text.TextUtils.isEmpty(v10_19.getThirdFriendName())) || ((android.text.TextUtils.isEmpty(v3_58)) || (android.text.TextUtils.isEmpty(v5_37)))) {
                                                            v6_0.a = 0;
                                                            v6_0.b = 0;
                                                            v6_0.c = 0;
                                                            v6_0.d = 0;
                                                            v6_0.e = 0;
                                                            v6_0.f = 0;
                                                            v6_0.q = 29;
                                                            v0_2 = v12_40.N(v11_0, v10_19, v8_12, v14_0, v6_0);
                                                            if (v0_2 != v9_0) {
                                                                String v5_39 = v31_1;
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(((String) v0_2), v5_39)) {
                                                                    return "";
                                                                } else {
                                                                    return v5_39;
                                                                }
                                                            } else {
                                                                return v9_0;
                                                            }
                                                        } else {
                                                            com.yunke.util.j.a(v1_97.n(), "需要发送企微名片，准备执行 toSendWorkWechat");
                                                            String v4_46 = v10_19.getThirdFriendName();
                                                            v6_0.a = v12_40;
                                                            v6_0.b = v14_0;
                                                            v6_0.c = v10_19;
                                                            v6_0.d = v11_0;
                                                            v6_0.e = v8_12;
                                                            v6_0.f = v3_58;
                                                            v6_0.g = v5_37;
                                                            v6_0.q = 27;
                                                            v0_2 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.toSendWorkWechat(0, v3_58, v4_46, v5_37, v6_0);
                                                            if (v0_2 != v9_0) {
                                                                v12_0 = v10_19;
                                                                v10_0 = v12_40;
                                                                v7_1 = v3_58;
                                                                v3_0 = v5_37;
                                                                int v15_0 = v6_0;
                                                                String v13_0 = v8_12;
                                                                int v0_3 = ((String) v0_2);
                                                                int v1_1 = com.yunke.helper.script.Script.a;
                                                                com.yunke.util.j.a(v1_1.n(), "企微名片发送完成，返回\'重新进入\'标记");
                                                                if (!android.text.TextUtils.isEmpty(v0_3)) {
                                                                    v12_0.setWecoms(kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.WecomModel(v7_1, v3_0, 0)));
                                                                    int v0_8 = v1_1.n();
                                                                    int v1_3 = new StringBuilder();
                                                                    v1_3.append("企微名片发送失败，记录失败信息: nickname=");
                                                                    v1_3.append(v7_1);
                                                                    v1_3.append(", companyName=");
                                                                    v1_3.append(v3_0);
                                                                    com.yunke.util.j.a(v0_8, v1_3.toString());
                                                                } else {
                                                                    v12_0.setWecoms(kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.WecomModel(v7_1, v3_0, 1)));
                                                                    int v0_12 = v1_1.n();
                                                                    int v1_6 = new StringBuilder();
                                                                    v1_6.append("保存企微名片信息: nickname=");
                                                                    v1_6.append(v7_1);
                                                                    v1_6.append(", companyName=");
                                                                    v1_6.append(v3_0);
                                                                    com.yunke.util.j.a(v0_12, v1_6.toString());
                                                                }
                                                                v15_0.a = 0;
                                                                v15_0.b = 0;
                                                                v15_0.c = 0;
                                                                v15_0.d = 0;
                                                                v15_0.e = 0;
                                                                v15_0.f = 0;
                                                                v15_0.g = 0;
                                                                v15_0.q = 28;
                                                                if (v10_0.N(v11_0, v12_0, v13_0, v14_0, v15_0) != v9_0) {
                                                                    return v31_1;
                                                                } else {
                                                                    return v9_0;
                                                                }
                                                            } else {
                                                                return v9_0;
                                                            }
                                                        }
                                                    } else {
                                                        return v9_0;
                                                    }
                                                }
                                            } else {
                                                return v9_0;
                                            }
                                        } else {
                                            v6_0.a = v12_4;
                                            v6_0.b = v11_4;
                                            v6_0.c = v8_2;
                                            v6_0.d = v7_18;
                                            v6_0.e = v0_33;
                                            v6_0.f = 0;
                                            v6_0.h = v4_5;
                                            v6_0.i = v3_24;
                                            v6_0.m = v13_13;
                                            v6_0.j = v5_15;
                                            v6_0.k = v14_4;
                                            v6_0.q = 5;
                                            int v15_4 = v12_4.G(v6_0);
                                            if (v15_4 != v2_39) {
                                                v11_3 = v0_33;
                                                v0_18 = v15_4;
                                                v15_5 = v11_4;
                                                v7_3 = v3_24;
                                                v3_3 = v5_15;
                                                v5_2 = v13_13;
                                                v13_1 = v7_18;
                                                v8_1 = v4_5;
                                                v4_4 = v8_2;
                                                if (!((Boolean) v0_18).booleanValue()) {
                                                    int v0_22 = ((com.yunke.common.net.entity.ContentModel) v11_3.get(v3_3));
                                                    v19_0 = v9_8;
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_22.getType(), "1")) {
                                                        long v32_1 = v0_22;
                                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v32_1.getType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v32_1.getType(), "3"))) {
                                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v32_1.getType(), "4")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v32_1.getType(), "5"))) {
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v32_1.getType(), "6")) {
                                                                    v9_0 = v2_39;
                                                                    v8_2 = v4_4;
                                                                    v4_5 = v8_1;
                                                                    v1_17 = v5_2;
                                                                    v32_3 = v10_8;
                                                                    v0_33 = v11_3;
                                                                    v11_4 = v15_5;
                                                                    v5_3 = v3_3;
                                                                } else {
                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送语音");
                                                                    v6_0.a = v12_4;
                                                                    v6_0.b = v15_5;
                                                                    v6_0.c = v4_4;
                                                                    v6_0.d = v13_1;
                                                                    v6_0.e = v11_3;
                                                                    int v0_37 = v32_1;
                                                                    v6_0.f = v0_37;
                                                                    v6_0.h = v8_1;
                                                                    v6_0.i = v7_3;
                                                                    v6_0.m = v5_2;
                                                                    v6_0.j = v3_3;
                                                                    v6_0.k = v14_4;
                                                                    v6_0.q = 23;
                                                                    v1_20 = v10_8;
                                                                    if (v12_4.d0(3000, v6_0) != v2_39) {
                                                                        v11_5 = v0_37;
                                                                        v0_38 = v12_4;
                                                                        v12_3 = v11_3;
                                                                        v5_1 = v3_3;
                                                                        v3_1 = v14_4;
                                                                        v14_3 = v4_4;
                                                                        v4_5 = v8_1;
                                                                        v8_0 = v7_3;
                                                                        v7_2 = v5_2;
                                                                        int v9_6 = com.yunke.helper.script.wechat.WechatSendMoneyScript.a;
                                                                        long v10_1 = v11_5.getContent();
                                                                        if (v10_1 == 0) {
                                                                            v10_1 = "";
                                                                        }
                                                                        v32_3 = v1_20;
                                                                        long v10_2 = com.yunke.helper.script.wechat.WechatSendMoneyScript.h(v9_6, v10_1, 0, 2, 0);
                                                                        if (v10_2 == 0) {
                                                                            v9_0 = v2_39;
                                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音内容获取失败");
                                                                            v12_4 = v0_38;
                                                                            v0_33 = v12_3;
                                                                            v14_4 = v3_1;
                                                                            v1_17 = v7_2;
                                                                            v7_3 = v8_0;
                                                                            v8_2 = v14_3;
                                                                            v5_3 = v5_1;
                                                                            v11_4 = v15_5;
                                                                            int v17 = 2;
                                                                        } else {
                                                                            int v1_22 = v12_3;
                                                                            Object v11_7 = com.yunke.common.utils.m.s(v10_2);
                                                                            String v21_0 = v1_22;
                                                                            int v1_23 = com.yunke.helper.script.Script.a.n();
                                                                            int v22_0 = v2_39;
                                                                            int v2_9 = new StringBuilder();
                                                                            com.yunke.helper.script.util.WechatChattingManager v20_1 = v9_6;
                                                                            v2_9.append("---当前语音时长--");
                                                                            v2_9.append(v11_7);
                                                                            com.yunke.util.j.c(v1_23, v2_9.toString());
                                                                            if (v11_7 <= 0) {
                                                                                int v1_26 = v21_0;
                                                                                v9_0 = v22_0;
                                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音时长太短");
                                                                                v2_8 = kotlin.Unit.INSTANCE;
                                                                                v12_3 = v1_26;
                                                                                if (v2_8 != 0) {
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                                v6_0.a = v0_38;
                                                                                v6_0.b = v15_5;
                                                                                v6_0.c = v14_3;
                                                                                v6_0.d = v13_1;
                                                                                int v1_27 = v21_0;
                                                                                v6_0.e = v1_27;
                                                                                v6_0.f = 0;
                                                                                v6_0.h = v4_5;
                                                                                v6_0.i = v8_0;
                                                                                v6_0.m = v7_2;
                                                                                v6_0.j = v5_1;
                                                                                v6_0.k = v3_1;
                                                                                v6_0.q = 24;
                                                                                v2_8 = v20_1.q(v10_2, v11_7, v6_0);
                                                                                v9_0 = v22_0;
                                                                                if (v2_8 != v9_0) {
                                                                                    v11_2 = v1_27;
                                                                                    v12_2 = v13_1;
                                                                                    v13_3 = v14_3;
                                                                                    v14_2 = v15_5;
                                                                                    v15_1 = v4_5;
                                                                                    v4_5 = v15_1;
                                                                                    v15_5 = v14_2;
                                                                                    v14_3 = v13_3;
                                                                                    v13_1 = v12_2;
                                                                                    v12_3 = v11_2;
                                                                                } else {
                                                                                    return v9_0;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        v9_0 = v2_39;
                                                                        return v9_0;
                                                                    }
                                                                }
                                                            } else {
                                                                int v0_40 = v32_1;
                                                                v9_0 = v2_39;
                                                                v32_3 = v10_8;
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件");
                                                                v6_0.a = v12_4;
                                                                v6_0.b = v15_5;
                                                                v6_0.c = v4_4;
                                                                v6_0.d = v13_1;
                                                                v6_0.e = v11_3;
                                                                v6_0.f = v0_40;
                                                                v6_0.h = v8_1;
                                                                v6_0.i = v7_3;
                                                                v6_0.m = v5_2;
                                                                v6_0.j = v3_3;
                                                                v6_0.k = v14_4;
                                                                v6_0.q = 18;
                                                                if (v12_4.d0(3000, v6_0) != v9_0) {
                                                                    v11_8 = v0_40;
                                                                    v0_41 = v12_4;
                                                                    v12_5 = v11_3;
                                                                    v6_0.a = v0_41;
                                                                    v6_0.b = v15_5;
                                                                    v6_0.c = v4_4;
                                                                    v6_0.d = v13_1;
                                                                    v6_0.e = v12_5;
                                                                    v6_0.f = v11_8;
                                                                    v6_0.h = v8_1;
                                                                    v6_0.i = v7_3;
                                                                    v6_0.m = v5_2;
                                                                    v6_0.j = v3_3;
                                                                    v6_0.k = v14_4;
                                                                    v6_0.q = 19;
                                                                    int v1_37 = com.yunke.helper.script.util.WechatChattingManager.a.u("文件", v6_0);
                                                                    if (v1_37 != v9_0) {
                                                                        v1_38 = v0_41;
                                                                        v0_42 = v1_37;
                                                                        if (!((Boolean) v0_42).booleanValue()) {
                                                                            v5_3 = v3_3;
                                                                            v0_33 = v12_5;
                                                                            v12_4 = v1_38;
                                                                            v1_17 = v5_2;
                                                                            v8_2 = v4_4;
                                                                            v4_5 = v8_1;
                                                                            v11_4 = v15_5;
                                                                        } else {
                                                                            v6_0.a = v1_38;
                                                                            v6_0.b = v15_5;
                                                                            v6_0.c = v4_4;
                                                                            v6_0.d = v13_1;
                                                                            v6_0.e = v12_5;
                                                                            v6_0.f = v11_8;
                                                                            v6_0.h = v8_1;
                                                                            v6_0.i = v7_3;
                                                                            v6_0.m = v5_2;
                                                                            v6_0.j = v3_3;
                                                                            v6_0.k = v14_4;
                                                                            v6_0.q = 20;
                                                                            if (v1_38.d0(1500, v6_0) != v9_0) {
                                                                                v0_48 = v1_38;
                                                                                int v2_28;
                                                                                int v1_39 = v11_8.getContent();
                                                                                String v23_0 = com.yunke.helper.script.aggregateChat.AggregateChatScript.a.e(v1_39);
                                                                                if (!android.text.TextUtils.isEmpty(v11_8.getDesc())) {
                                                                                    v2_28 = v11_8.getDesc();
                                                                                } else {
                                                                                    v2_28 = v23_0;
                                                                                }
                                                                                long v10_5 = com.yunke.helper.script.Script.a;
                                                                                Object v11_10 = v10_5.n();
                                                                                com.yunke.helper.script.util.WechatChattingManager v20_2 = v7_3;
                                                                                int v7_6 = new StringBuilder();
                                                                                String v21_1 = v10_5;
                                                                                v7_6.append("准备发送文件: ");
                                                                                v7_6.append(v2_28);
                                                                                v7_6.append(", URL: ");
                                                                                v7_6.append(v1_39);
                                                                                com.yunke.util.j.a(v11_10, v7_6.toString());
                                                                                if (v2_28 == 0) {
                                                                                    com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$p v26_0 = v6_0;
                                                                                    int v2_29 = v21_1.n();
                                                                                    com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$p v6_2 = new StringBuilder();
                                                                                    v6_2.append("无法从URL提取文件名: ");
                                                                                    v6_2.append(v1_39);
                                                                                    com.yunke.util.j.c(v2_29, v6_2.toString());
                                                                                    v12_4 = v0_48;
                                                                                    v0_33 = v12_5;
                                                                                    v8_2 = v4_4;
                                                                                    v4_5 = v8_1;
                                                                                    v1_17 = v5_2;
                                                                                    v11_4 = v15_5;
                                                                                    v7_3 = v20_2;
                                                                                    v6_0 = v26_0;
                                                                                } else {
                                                                                    v6_0.a = v0_48;
                                                                                    v6_0.b = v15_5;
                                                                                    v6_0.c = v4_4;
                                                                                    v6_0.d = v13_1;
                                                                                    v6_0.e = v12_5;
                                                                                    v6_0.f = 0;
                                                                                    v6_0.h = v8_1;
                                                                                    v6_0.m = v5_2;
                                                                                    v6_0.i = v3_3;
                                                                                    v6_0.j = v14_4;
                                                                                    v6_0.q = 21;
                                                                                    com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$p v26_1 = v6_0;
                                                                                    int v1_45 = com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v2_28, 0, v23_0, 0, 0, v26_1, 26, 0);
                                                                                    if (v1_45 != v9_0) {
                                                                                        v7_9 = v5_2;
                                                                                        v11_11 = v12_5;
                                                                                        v12_7 = v13_1;
                                                                                        v6_0 = v26_1;
                                                                                        v5_3 = v3_3;
                                                                                        v13_5 = v4_4;
                                                                                        v3_7 = v14_4;
                                                                                        v14_6 = v15_5;
                                                                                        v15_7 = v0_48;
                                                                                        v0_50 = v1_45;
                                                                                        v0_52 = ((Boolean) v0_50).booleanValue();
                                                                                        int v1_48 = com.yunke.helper.script.Script.a.n();
                                                                                        int v2_31 = new StringBuilder();
                                                                                        v2_31.append("文件发送结果: ");
                                                                                        v2_31.append(v0_52);
                                                                                        com.yunke.util.j.a(v1_48, v2_31.toString());
                                                                                        v6_0.a = v15_7;
                                                                                        v6_0.b = v14_6;
                                                                                        v6_0.c = v13_5;
                                                                                        v6_0.d = v12_7;
                                                                                        v6_0.e = v11_11;
                                                                                        v6_0.h = v8_1;
                                                                                        v6_0.m = v7_9;
                                                                                        v6_0.i = v5_3;
                                                                                        v6_0.j = v3_7;
                                                                                        v6_0.n = v0_52;
                                                                                        v6_0.q = 22;
                                                                                        if (v15_7.d0(1500, v6_0) != v9_0) {
                                                                                            v1_17 = v7_9;
                                                                                            v4_5 = v8_1;
                                                                                            v8_2 = v13_5;
                                                                                            v7_3 = v0_52;
                                                                                            v0_33 = v11_11;
                                                                                            v13_1 = v12_7;
                                                                                            v11_4 = v14_6;
                                                                                            v12_4 = v15_7;
                                                                                            v14_4 = v3_7;
                                                                                        } else {
                                                                                            return v9_0;
                                                                                        }
                                                                                    } else {
                                                                                        return v9_0;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v9_0;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v9_0;
                                                                    }
                                                                } else {
                                                                    return v9_0;
                                                                }
                                                            }
                                                        } else {
                                                            int v0_53 = v32_1;
                                                            v9_0 = v2_39;
                                                            long v32_4 = v10_8;
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片、视频");
                                                            int v1_54 = com.yunke.helper.script.Script.a.n();
                                                            int v2_35 = new StringBuilder();
                                                            v2_35.append("count---------------");
                                                            v2_35.append(1);
                                                            v10_8 = v32_4;
                                                            v2_35.append(v10_8);
                                                            v2_35.append(v3_3);
                                                            com.yunke.util.j.c(v1_54, v2_35.toString());
                                                            v6_0.a = v12_4;
                                                            v6_0.b = v15_5;
                                                            v6_0.c = v4_4;
                                                            v6_0.d = v13_1;
                                                            v6_0.e = v11_3;
                                                            v6_0.f = v0_53;
                                                            v6_0.h = v8_1;
                                                            v6_0.m = v5_2;
                                                            v6_0.i = v3_3;
                                                            v6_0.j = v14_4;
                                                            v6_0.k = 1;
                                                            v6_0.q = 7;
                                                            if (v12_4.d0(2500, v6_0) != v9_0) {
                                                                v1_58 = v0_53;
                                                                v7_13 = v3_3;
                                                                v0_54 = v12_4;
                                                                v2_37 = 1;
                                                                v12_8 = v11_3;
                                                                v11_12 = v8_1;
                                                                v8_4 = v5_2;
                                                                v5_5 = v14_4;
                                                                v14_7 = v4_4;
                                                                if (v8_4 == 0) {
                                                                    v32_3 = v10_8;
                                                                    v3_8 = v19_0;
                                                                    v6_0.a = v0_54;
                                                                    v6_0.b = v15_5;
                                                                    v6_0.c = v14_7;
                                                                    v6_0.d = v13_1;
                                                                    v6_0.e = v12_8;
                                                                    v6_0.f = 0;
                                                                    v6_0.h = v11_12;
                                                                    v6_0.m = v8_4;
                                                                    v6_0.i = v7_13;
                                                                    v6_0.j = v5_5;
                                                                    v6_0.k = v2_37;
                                                                    v6_0.l = 0;
                                                                    v6_0.q = 15;
                                                                    int v1_60 = com.yunke.helper.script.util.WechatChattingManager.a.u(v3_8, v6_0);
                                                                    if (v1_60 != v9_0) {
                                                                        v1_61 = v0_54;
                                                                        v0_55 = v1_60;
                                                                        v4_12 = 0;
                                                                        v10_9 = v8_4;
                                                                        v8_5 = v11_12;
                                                                        if (!((Boolean) v0_55).booleanValue()) {
                                                                            v19_0 = v3_8;
                                                                            v21_3 = v2_37;
                                                                            v0_59 = v1_61;
                                                                            v1_62 = v4_12;
                                                                            v11_12 = v8_5;
                                                                            v8_4 = v10_9;
                                                                            v12_4 = v0_59;
                                                                            v0_33 = v12_8;
                                                                            v7_3 = v1_62;
                                                                            v1_17 = v8_4;
                                                                            v8_2 = v14_7;
                                                                            v14_4 = v5_5;
                                                                            v5_3 = v7_13;
                                                                            v4_5 = (v11_12 + v21_3);
                                                                            v11_4 = v15_5;
                                                                        } else {
                                                                            v6_0.a = v1_61;
                                                                            v6_0.b = v15_5;
                                                                            v6_0.c = v14_7;
                                                                            v6_0.d = v13_1;
                                                                            v6_0.e = v12_8;
                                                                            v6_0.h = v8_5;
                                                                            v6_0.m = v10_9;
                                                                            v6_0.i = v7_13;
                                                                            v6_0.j = v5_5;
                                                                            v6_0.k = v2_37;
                                                                            v6_0.q = 16;
                                                                            v0_61 = v2_37;
                                                                            v19_0 = v3_8;
                                                                            if (v1_61.d0(1500, v6_0) != v9_0) {
                                                                                v11_14 = v12_8;
                                                                                v12_9 = v13_1;
                                                                                v13_6 = v14_7;
                                                                                v14_8 = v15_5;
                                                                                v15_8 = v1_61;
                                                                                v6_0.a = v15_8;
                                                                                v6_0.b = v14_8;
                                                                                v6_0.c = v13_6;
                                                                                v6_0.d = v12_9;
                                                                                v6_0.e = v11_14;
                                                                                v6_0.h = v8_5;
                                                                                v6_0.m = v10_9;
                                                                                v6_0.i = v7_13;
                                                                                v6_0.j = v5_5;
                                                                                v6_0.k = v0_61;
                                                                                v6_0.q = 17;
                                                                                v22_2 = v0_61;
                                                                                int v25_1 = v6_0;
                                                                                String v21_4 = v8_5;
                                                                                v0_62 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v21_4, v22_2, 0, 0, v25_1, 12, 0);
                                                                                if (v0_62 != v9_0) {
                                                                                    v8_5 = v21_4;
                                                                                    v6_0 = v25_1;
                                                                                    int v0_64;
                                                                                    if (((String) v0_62) != null) {
                                                                                        v0_64 = 0;
                                                                                    } else {
                                                                                        v0_64 = 1;
                                                                                    }
                                                                                    v1_62 = v0_64;
                                                                                    v0_59 = v15_8;
                                                                                    v21_3 = v22_2;
                                                                                    v15_5 = v14_8;
                                                                                    v14_7 = v13_6;
                                                                                    v13_1 = v12_9;
                                                                                    v12_8 = v11_14;
                                                                                } else {
                                                                                    return v9_0;
                                                                                }
                                                                            } else {
                                                                                return v9_0;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v9_0;
                                                                    }
                                                                } else {
                                                                    int v1_64 = v1_58.getContent();
                                                                    if (v1_64 == 0) {
                                                                        v1_64 = "";
                                                                    }
                                                                    int v1_66 = ((String) com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.h.get(v1_64));
                                                                    if (v1_66 == 0) {
                                                                        v1_66 = "";
                                                                    }
                                                                    if (android.text.TextUtils.isEmpty(v1_66)) {
                                                                        v32_3 = v10_8;
                                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "文件路径为空，将使用常规方式发送");
                                                                    } else {
                                                                        if (!new java.io.File(v1_66).exists()) {
                                                                            String v3_13 = com.yunke.helper.script.Script.a.n();
                                                                            String v4_19 = new StringBuilder();
                                                                            v32_3 = v10_8;
                                                                            v4_19.append("本地文件不存在，将使用常规方式发送: ");
                                                                            v4_19.append(v1_66);
                                                                            com.yunke.util.j.c(v3_13, v4_19.toString());
                                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("文件不存在，降级为常规发送");
                                                                        } else {
                                                                            v6_0.a = v0_54;
                                                                            v6_0.b = v15_5;
                                                                            v6_0.c = v14_7;
                                                                            v6_0.d = v13_1;
                                                                            v6_0.e = v12_8;
                                                                            v6_0.f = v1_66;
                                                                            v6_0.h = v11_12;
                                                                            v6_0.m = v8_4;
                                                                            v6_0.i = v7_13;
                                                                            v6_0.j = v5_5;
                                                                            v6_0.k = v2_37;
                                                                            v6_0.l = 0;
                                                                            v6_0.q = 8;
                                                                            String v3_16 = v0_54.K(v1_66, com.yunke.helper.script.wechat.WechatShareScript$ShareType.c, v6_0);
                                                                            if (v3_16 != v9_0) {
                                                                                v4_22 = v14_7;
                                                                                v14_10 = v13_1;
                                                                                v13_8 = v12_8;
                                                                                v12_11 = v1_66;
                                                                                v1_73 = v0_54;
                                                                                v0_65 = v3_16;
                                                                                v3_17 = v2_37;
                                                                                v2_40 = 0;
                                                                                long v32_5;
                                                                                int v0_67 = ((Boolean) v0_65).booleanValue();
                                                                                if (v0_67 == 0) {
                                                                                    v32_5 = v0_67;
                                                                                    com.yunke.helper.script.util.WechatChattingManager v20_5 = v1_73;
                                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "快速发送失败，将使用常规方式发送");
                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("快速发送失败，降级为常规发送");
                                                                                    v1_72 = v2_40;
                                                                                    v2_37 = v3_17;
                                                                                    v3_15 = v5_5;
                                                                                    v12_8 = v13_8;
                                                                                    v13_1 = v14_10;
                                                                                    v0_54 = v20_5;
                                                                                } else {
                                                                                    int v2_42 = com.yunke.helper.script.Script.a.n();
                                                                                    v32_5 = v0_67;
                                                                                    int v0_73 = new StringBuilder();
                                                                                    com.yunke.helper.script.util.WechatChattingManager v20_6 = v1_73;
                                                                                    v0_73.append("快速发送图片/视频成功: ");
                                                                                    v0_73.append(v12_11);
                                                                                    com.yunke.util.j.a(v2_42, v0_73.toString());
                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("快速发送图片/视频成功");
                                                                                    v2_37 = v3_17;
                                                                                    v3_15 = v5_5;
                                                                                    v12_8 = v13_8;
                                                                                    v13_1 = v14_10;
                                                                                    v0_54 = v20_6;
                                                                                    v1_72 = 1;
                                                                                }
                                                                                v5_6 = v32_5;
                                                                                v14_7 = v4_22;
                                                                                v32_3 = v10_8;
                                                                                if (v5_6 != null) {
                                                                                    v5_5 = v3_15;
                                                                                    v0_59 = v0_54;
                                                                                    v21_3 = v2_37;
                                                                                    v1_62 = v1_72;
                                                                                } else {
                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "快速发送失败，清空输入框后降级常规发送");
                                                                                    String v4_27 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                                                    v6_0.a = v0_54;
                                                                                    v6_0.b = v15_5;
                                                                                    v6_0.c = v14_7;
                                                                                    v6_0.d = v13_1;
                                                                                    v6_0.e = v12_8;
                                                                                    v6_0.f = 0;
                                                                                    v6_0.h = v11_12;
                                                                                    v6_0.m = v8_4;
                                                                                    v6_0.i = v7_13;
                                                                                    v6_0.j = v3_15;
                                                                                    v6_0.k = v2_37;
                                                                                    v6_0.l = v1_72;
                                                                                    v6_0.q = 9;
                                                                                    v5_14 = v0_54;
                                                                                    v10_12 = v1_72;
                                                                                    String v4_28 = v4_27.l0(1000, v6_0);
                                                                                    if (v4_28 != v9_0) {
                                                                                        v1_79 = v3_15;
                                                                                        v0_80 = v4_28;
                                                                                        v3_20 = v2_37;
                                                                                        int v0_81 = ((com.yunke.rpa.uni.UiObject) v0_80);
                                                                                        if (v0_81 == 0) {
                                                                                            v6_0.a = v5_14;
                                                                                            v6_0.b = v15_5;
                                                                                            v6_0.c = v14_7;
                                                                                            v6_0.d = v13_1;
                                                                                            v6_0.e = v12_8;
                                                                                            v6_0.h = v11_12;
                                                                                            v6_0.m = v8_4;
                                                                                            v6_0.i = v7_13;
                                                                                            v6_0.j = v1_79;
                                                                                            v6_0.k = v3_20;
                                                                                            v6_0.l = v10_12;
                                                                                            v6_0.q = 11;
                                                                                            if (v5_14.d0(2000, v6_0) != v9_0) {
                                                                                                v1_80 = v3_20;
                                                                                                v0_85 = v5_14;
                                                                                                v5_5 = v1_79;
                                                                                                v6_0.a = v0_85;
                                                                                                v6_0.b = v15_5;
                                                                                                v6_0.c = v14_7;
                                                                                                v6_0.d = v13_1;
                                                                                                v6_0.e = v12_8;
                                                                                                v6_0.h = v11_12;
                                                                                                v6_0.m = v8_4;
                                                                                                v6_0.i = v7_13;
                                                                                                v6_0.j = v5_5;
                                                                                                v6_0.k = v1_80;
                                                                                                v6_0.l = v10_12;
                                                                                                v6_0.q = 12;
                                                                                                v3_23 = v19_0;
                                                                                                int v2_47 = com.yunke.helper.script.util.WechatChattingManager.a.u(v3_23, v6_0);
                                                                                                if (v2_47 != v9_0) {
                                                                                                    v1_81 = v0_85;
                                                                                                    v0_86 = v2_47;
                                                                                                    v2_48 = v1_80;
                                                                                                    v4_30 = v8_4;
                                                                                                    v8_8 = v11_12;
                                                                                                    if (!((Boolean) v0_86).booleanValue()) {
                                                                                                        v0_59 = v1_81;
                                                                                                        v21_3 = v2_48;
                                                                                                        v19_0 = v3_23;
                                                                                                        v11_12 = v8_8;
                                                                                                        v1_62 = v10_12;
                                                                                                        v8_4 = v4_30;
                                                                                                    } else {
                                                                                                        v6_0.a = v1_81;
                                                                                                        v6_0.b = v15_5;
                                                                                                        v6_0.c = v14_7;
                                                                                                        v6_0.d = v13_1;
                                                                                                        v6_0.e = v12_8;
                                                                                                        v6_0.h = v8_8;
                                                                                                        v6_0.m = v4_30;
                                                                                                        v6_0.i = v7_13;
                                                                                                        v6_0.j = v5_5;
                                                                                                        v6_0.k = v2_48;
                                                                                                        v6_0.q = 13;
                                                                                                        if (v1_81.d0(1500, v6_0) != v9_0) {
                                                                                                            v0_91 = v2_48;
                                                                                                            v11_17 = v12_8;
                                                                                                            v12_14 = v13_1;
                                                                                                            v13_11 = v14_7;
                                                                                                            v14_13 = v15_5;
                                                                                                            v15_10 = v1_81;
                                                                                                            v6_0.a = v15_10;
                                                                                                            v6_0.b = v14_13;
                                                                                                            v6_0.c = v13_11;
                                                                                                            v6_0.d = v12_14;
                                                                                                            v6_0.e = v11_17;
                                                                                                            v6_0.h = v8_8;
                                                                                                            v6_0.m = v4_30;
                                                                                                            v6_0.i = v7_13;
                                                                                                            v6_0.j = v5_5;
                                                                                                            v6_0.k = v0_91;
                                                                                                            v6_0.q = 14;
                                                                                                            v21_3 = v0_91;
                                                                                                            int v24_2 = v6_0;
                                                                                                            com.yunke.helper.script.util.WechatChattingManager v20_7 = v8_8;
                                                                                                            v0_92 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v20_7, v21_3, 0, 0, v24_2, 12, 0);
                                                                                                            if (v0_92 != v9_0) {
                                                                                                                v8_9 = v20_7;
                                                                                                                v6_0 = v24_2;
                                                                                                                int v0_94;
                                                                                                                if (((String) v0_92) != null) {
                                                                                                                    v0_94 = 0;
                                                                                                                } else {
                                                                                                                    v0_94 = 1;
                                                                                                                }
                                                                                                                v1_62 = v0_94;
                                                                                                                v19_0 = v3_23;
                                                                                                                v0_59 = v15_10;
                                                                                                                v15_5 = v14_13;
                                                                                                                v14_7 = v13_11;
                                                                                                                v13_1 = v12_14;
                                                                                                                v12_8 = v11_17;
                                                                                                                v11_12 = v8_9;
                                                                                                            } else {
                                                                                                                return v9_0;
                                                                                                            }
                                                                                                        } else {
                                                                                                            return v9_0;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    return v9_0;
                                                                                                }
                                                                                            } else {
                                                                                                return v9_0;
                                                                                            }
                                                                                        } else {
                                                                                            v6_0.a = v5_14;
                                                                                            v6_0.b = v15_5;
                                                                                            v6_0.c = v14_7;
                                                                                            v6_0.d = v13_1;
                                                                                            v6_0.e = v12_8;
                                                                                            v6_0.h = v11_12;
                                                                                            v6_0.m = v8_4;
                                                                                            v6_0.i = v7_13;
                                                                                            v6_0.j = v1_79;
                                                                                            v6_0.k = v3_20;
                                                                                            v6_0.l = v10_12;
                                                                                            v6_0.q = 10;
                                                                                            if (v0_81.N0("  ", v6_0) != v9_0) {
                                                                                            } else {
                                                                                                return v9_0;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        return v9_0;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    v3_15 = v5_5;
                                                                    v1_72 = 0;
                                                                    v5_6 = 0;
                                                                }
                                                            } else {
                                                                return v9_0;
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本");
                                                        int v1_86 = com.yunke.helper.script.Script.a.n();
                                                        int v7_16 = v0_22.getContent();
                                                        int v9_10 = new StringBuilder();
                                                        long v32_6 = v0_22;
                                                        v9_10.append("发送文本内容: ");
                                                        v9_10.append(v7_16);
                                                        com.yunke.util.j.a(v1_86, v9_10.toString());
                                                        int v0_97 = v32_6.getContent();
                                                        v6_0.a = v12_4;
                                                        v6_0.b = v15_5;
                                                        v6_0.c = v4_4;
                                                        v6_0.d = v13_1;
                                                        v6_0.e = v11_3;
                                                        v6_0.h = v8_1;
                                                        v6_0.m = v5_2;
                                                        v6_0.i = v3_3;
                                                        v6_0.j = v14_4;
                                                        v6_0.q = 6;
                                                        v0_98 = v12_4.F(v0_97, v6_0);
                                                        if (v0_98 != v2_39) {
                                                            v7_17 = v8_1;
                                                            v8_10 = v11_3;
                                                            v1_88 = v12_4;
                                                            v11_19 = v13_1;
                                                            v13_12 = v15_5;
                                                            v12_15 = v4_4;
                                                            int v0_100 = ((Boolean) v0_98).booleanValue();
                                                            String v4_34 = com.yunke.helper.script.Script.a.n();
                                                            int v9_12 = new StringBuilder();
                                                            v9_12.append(v10_8);
                                                            v9_12.append(v3_3);
                                                            com.yunke.util.j.c(v4_34, v9_12.toString());
                                                            v13_1 = v11_19;
                                                            v11_4 = v13_12;
                                                            v9_0 = v2_39;
                                                            v4_5 = v7_17;
                                                            v32_3 = v10_8;
                                                            int v18 = 1;
                                                            v7_3 = v0_100;
                                                            v0_33 = v8_10;
                                                            v8_2 = v12_15;
                                                            v12_4 = v1_88;
                                                            v1_17 = v5_2;
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                    return "中断";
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
                        } else {
                            return "没找到更多功能按钮";
                        }
                    } else {
                    }
                case 1:
                    v19_25 = v0_2;
                    int v0_143 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v3_46 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v5_30 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_25);
                    v11_35 = v0_143;
                    v12_35 = v5_30;
                    break;
                case 2:
                    v0_140 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v3_42 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    v5_27 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v31_1 = "重新进入";
                    v13_32 = 1000;
                    break;
                case 3:
                    v0_140 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v3_42 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    v5_27 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v31_1 = "重新进入";
                    break;
                case 4:
                    java.util.Map v19_22 = v0_2;
                    int v0_137 = v6_0.i;
                    String v3_39 = v6_0.h;
                    v5_25 = ((String) v6_0.d);
                    v7_26 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v8_16 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    v11_34 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_22);
                    v31_1 = "重新进入";
                    v4_5 = v3_39;
                    v3_24 = v0_137;
                    v0_138 = v19_22;
                    break;
                case 5:
                    java.util.Map v19_21 = v0_2;
                    int v0_136 = v6_0.k;
                    v3_3 = v6_0.j;
                    v5_2 = v6_0.m;
                    v7_3 = v6_0.i;
                    v8_1 = v6_0.h;
                    v11_3 = ((java.util.List) v6_0.e);
                    kotlin.Unit v12_34 = ((String) v6_0.d);
                    String v13_31 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    String v14_34 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    int v15_27 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_21);
                    v31_1 = "重新进入";
                    v4_4 = v13_31;
                    v13_1 = v12_34;
                    v12_4 = v15_27;
                    v15_5 = v14_34;
                    v14_4 = v0_136;
                    v0_18 = v19_21;
                    break;
                case 6:
                    java.util.Map v19_20 = v0_2;
                    int v0_135 = v6_0.j;
                    v3_3 = v6_0.i;
                    v5_2 = v6_0.m;
                    v7_17 = v6_0.h;
                    v8_10 = ((java.util.List) v6_0.e);
                    v11_19 = ((String) v6_0.d);
                    v12_15 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v13_12 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v14_32 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_20);
                    v31_1 = "重新进入";
                    v1_88 = v14_32;
                    v14_4 = v0_135;
                    v0_98 = v19_20;
                    v19_0 = "相册";
                    break;
                case 7:
                    String v3_37 = v6_0.j;
                    String v5_23 = v6_0.i;
                    int v7_24 = v6_0.m;
                    int v8_13 = v6_0.h;
                    Object v11_30 = ((com.yunke.common.net.entity.ContentModel) v6_0.f);
                    v12_8 = ((java.util.List) v6_0.e);
                    v13_1 = ((String) v6_0.d);
                    v14_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v15_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v31_14 = v6_0.k;
                    v0_54 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v19_0 = "相册";
                    v1_58 = v11_30;
                    v9_0 = v2_39;
                    v11_12 = v8_13;
                    v2_37 = v31_14;
                    v31_1 = "重新进入";
                    v8_4 = v7_24;
                    v7_13 = v5_23;
                    v5_5 = v3_37;
                    break;
                case 8:
                    java.util.Map v19_18 = v0_2;
                    v3_17 = v6_0.k;
                    v5_5 = v6_0.j;
                    v7_13 = v6_0.i;
                    v8_4 = v6_0.m;
                    v11_12 = v6_0.h;
                    v12_11 = ((String) v6_0.f);
                    v13_8 = ((java.util.List) v6_0.e);
                    v14_10 = ((String) v6_0.d);
                    int v15_24 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    String v31_12 = v6_0.l;
                    long v32_14 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    int v0_132 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_18);
                    v1_73 = v0_132;
                    v0_65 = v19_18;
                    v19_0 = "相册";
                    v9_0 = v2_39;
                    v2_40 = v31_12;
                    v31_1 = "重新进入";
                    v4_22 = v15_24;
                    v15_5 = v32_14;
                    break;
                case 9:
                    java.util.Map v19_17 = v0_2;
                    v3_20 = v6_0.k;
                    String v5_22 = v6_0.j;
                    v7_13 = v6_0.i;
                    v8_4 = v6_0.m;
                    v11_12 = v6_0.h;
                    v12_8 = ((java.util.List) v6_0.e);
                    v13_1 = ((String) v6_0.d);
                    v14_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v15_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v31_11 = v6_0.l;
                    int v0_127 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_17);
                    v1_79 = v5_22;
                    v32_3 = "---index-----";
                    v10_12 = v31_11;
                    v5_14 = v0_127;
                    v31_1 = "重新进入";
                    v0_80 = v19_17;
                    v19_0 = "相册";
                    v9_0 = v2_39;
                    break;
                case 10:
                    v3_20 = v6_0.k;
                    String v5_21 = v6_0.j;
                    v7_13 = v6_0.i;
                    v8_4 = v6_0.m;
                    v11_12 = v6_0.h;
                    v12_8 = ((java.util.List) v6_0.e);
                    v13_1 = ((String) v6_0.d);
                    v14_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v15_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v31_10 = v6_0.l;
                    int v0_124 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v1_79 = v5_21;
                    v32_3 = "---index-----";
                    v10_12 = v31_10;
                    v5_14 = v0_124;
                    v31_1 = "重新进入";
                    v19_0 = "相册";
                    v9_0 = v2_39;
                    break;
                case 11:
                    String v3_36 = v6_0.k;
                    v5_5 = v6_0.j;
                    v7_13 = v6_0.i;
                    v8_4 = v6_0.m;
                    v11_12 = v6_0.h;
                    v12_8 = ((java.util.List) v6_0.e);
                    v13_1 = ((String) v6_0.d);
                    v14_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v15_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v31_9 = v6_0.l;
                    v0_85 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v1_80 = v3_36;
                    v19_0 = "相册";
                    v32_3 = "---index-----";
                    v10_12 = v31_9;
                    v9_0 = v2_39;
                    v31_1 = "重新进入";
                    break;
                case 12:
                    java.util.Map v19_14 = v0_2;
                    String v3_35 = v6_0.k;
                    v5_5 = v6_0.j;
                    v7_13 = v6_0.i;
                    v8_4 = v6_0.m;
                    v11_12 = v6_0.h;
                    v12_8 = ((java.util.List) v6_0.e);
                    v13_1 = ((String) v6_0.d);
                    v14_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v15_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v31_8 = v6_0.l;
                    int v0_119 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_14);
                    v9_0 = v2_39;
                    v2_48 = v3_35;
                    v3_23 = "相册";
                    v1_81 = v0_119;
                    v32_3 = "---index-----";
                    v0_86 = v19_14;
                    v10_12 = v31_8;
                    v31_1 = "重新进入";
                    break;
                case 13:
                    v0_91 = v6_0.k;
                    String v3_33 = v6_0.j;
                    String v5_20 = v6_0.i;
                    int v7_22 = v6_0.m;
                    v8_8 = v6_0.h;
                    v11_17 = ((java.util.List) v6_0.e);
                    v12_14 = ((String) v6_0.d);
                    v13_11 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v14_13 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    v15_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v31_1 = "重新进入";
                    v4_30 = v7_22;
                    v32_3 = "---index-----";
                    v7_13 = v5_20;
                    v5_5 = v3_33;
                    v3_23 = "相册";
                    v9_0 = v2_39;
                    break;
                case 14:
                    java.util.Map v19_12 = v0_2;
                    int v0_116 = v6_0.k;
                    String v3_32 = v6_0.j;
                    String v5_19 = v6_0.i;
                    int v7_21 = v6_0.m;
                    v8_9 = v6_0.h;
                    v11_17 = ((java.util.List) v6_0.e);
                    v12_14 = ((String) v6_0.d);
                    v13_11 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v14_13 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    v15_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_12);
                    v21_3 = v0_116;
                    v31_1 = "重新进入";
                    v4_30 = v7_21;
                    v32_3 = "---index-----";
                    v0_92 = v19_12;
                    v7_13 = v5_19;
                    v5_5 = v3_32;
                    v3_23 = "相册";
                    v9_0 = v2_39;
                    break;
                case 15:
                    java.util.Map v19_11 = v0_2;
                    String v3_31 = v6_0.k;
                    v5_5 = v6_0.j;
                    v7_13 = v6_0.i;
                    v8_4 = v6_0.m;
                    v11_12 = v6_0.h;
                    v12_8 = ((java.util.List) v6_0.e);
                    v13_1 = ((String) v6_0.d);
                    v14_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v15_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v31_7 = v6_0.l;
                    int v0_115 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_11);
                    v4_12 = v31_7;
                    v31_1 = "重新进入";
                    v9_0 = v2_39;
                    v2_37 = v3_31;
                    v3_8 = "相册";
                    v1_61 = v0_115;
                    v32_3 = "---index-----";
                    v0_55 = v19_11;
                    break;
                case 16:
                    v0_61 = v6_0.k;
                    String v3_29 = v6_0.j;
                    String v5_17 = v6_0.i;
                    int v7_20 = v6_0.m;
                    v8_5 = v6_0.h;
                    v11_14 = ((java.util.List) v6_0.e);
                    v12_9 = ((String) v6_0.d);
                    v13_6 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v14_8 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    v15_8 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v31_1 = "重新进入";
                    v19_0 = "相册";
                    v32_3 = "---index-----";
                    v9_0 = v2_39;
                    v10_9 = v7_20;
                    v7_13 = v5_17;
                    v5_5 = v3_29;
                    break;
                case 17:
                    java.util.Map v19_9 = v0_2;
                    int v0_112 = v6_0.k;
                    String v3_27 = v6_0.j;
                    String v5_16 = v6_0.i;
                    int v7_19 = v6_0.m;
                    v8_5 = v6_0.h;
                    v11_14 = ((java.util.List) v6_0.e);
                    v12_9 = ((String) v6_0.d);
                    v13_6 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v14_8 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    v15_8 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_9);
                    v22_2 = v0_112;
                    v31_1 = "重新进入";
                    v32_3 = "---index-----";
                    v0_62 = v19_9;
                    v10_9 = v7_19;
                    v19_0 = "相册";
                    v9_0 = v2_39;
                    v7_13 = v5_16;
                    v5_5 = v3_27;
                    break;
                case 18:
                    v3_3 = v6_0.j;
                    v5_2 = v6_0.m;
                    v7_3 = v6_0.i;
                    v8_1 = v6_0.h;
                    v11_8 = ((com.yunke.common.net.entity.ContentModel) v6_0.f);
                    v12_5 = ((java.util.List) v6_0.e);
                    v13_1 = ((String) v6_0.d);
                    String v14_19 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v15_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v31_6 = v6_0.k;
                    v0_41 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v14_4 = v31_6;
                    v31_1 = "重新进入";
                    v4_4 = v14_19;
                    v19_0 = "相册";
                    v32_3 = "---index-----";
                    v9_0 = v2_39;
                    break;
                case 19:
                    java.util.Map v19_7 = v0_2;
                    v3_3 = v6_0.j;
                    v5_2 = v6_0.m;
                    v7_3 = v6_0.i;
                    v8_1 = v6_0.h;
                    v11_8 = ((com.yunke.common.net.entity.ContentModel) v6_0.f);
                    v12_5 = ((java.util.List) v6_0.e);
                    v13_1 = ((String) v6_0.d);
                    String v14_17 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v15_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v31_5 = v6_0.k;
                    int v0_109 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_7);
                    v14_4 = v31_5;
                    v31_1 = "重新进入";
                    v4_4 = v14_17;
                    v1_38 = v0_109;
                    v32_3 = "---index-----";
                    v0_42 = v19_7;
                    v19_0 = "相册";
                    v9_0 = v2_39;
                    break;
                case 20:
                    v3_3 = v6_0.j;
                    v5_2 = v6_0.m;
                    v7_3 = v6_0.i;
                    v8_1 = v6_0.h;
                    v11_8 = ((com.yunke.common.net.entity.ContentModel) v6_0.f);
                    v12_5 = ((java.util.List) v6_0.e);
                    v13_1 = ((String) v6_0.d);
                    String v14_15 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v15_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v31_4 = v6_0.k;
                    v0_48 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v14_4 = v31_4;
                    v31_1 = "重新进入";
                    v4_4 = v14_15;
                    v19_0 = "相册";
                    v32_3 = "---index-----";
                    v9_0 = v2_39;
                    break;
                case 21:
                    java.util.Map v19_4 = v0_2;
                    int v0_78 = v6_0.j;
                    String v3_19 = v6_0.i;
                    String v5_11 = v6_0.m;
                    int v7_14 = v6_0.h;
                    int v8_7 = ((java.util.List) v6_0.e);
                    Object v11_16 = ((String) v6_0.d);
                    kotlin.Unit v12_13 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    String v13_10 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v14_12 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_4);
                    v31_1 = "重新进入";
                    v32_3 = "---index-----";
                    v15_7 = v14_12;
                    v14_6 = v13_10;
                    v13_5 = v12_13;
                    v12_7 = v11_16;
                    v11_11 = v8_7;
                    v8_1 = v7_14;
                    v7_9 = v5_11;
                    v5_3 = v3_19;
                    v3_7 = v0_78;
                    v0_50 = v19_4;
                    v19_0 = "相册";
                    v9_0 = v2_39;
                    break;
                case 22:
                    v0_52 = v6_0.n;
                    v3_7 = v6_0.j;
                    v5_3 = v6_0.i;
                    v7_9 = v6_0.m;
                    v8_1 = v6_0.h;
                    v11_11 = ((java.util.List) v6_0.e);
                    v12_7 = ((String) v6_0.d);
                    v13_5 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v14_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    v15_7 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v31_1 = "重新进入";
                    v19_0 = "相册";
                    v32_3 = "---index-----";
                    v9_0 = v2_39;
                    break;
                case 23:
                    String v3_6 = v6_0.j;
                    String v5_4 = v6_0.m;
                    int v7_4 = v6_0.i;
                    int v8_3 = v6_0.h;
                    v11_5 = ((com.yunke.common.net.entity.ContentModel) v6_0.f);
                    v12_3 = ((java.util.List) v6_0.e);
                    v13_1 = ((String) v6_0.d);
                    v14_3 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v15_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    String v31_3 = v6_0.k;
                    v0_38 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v3_1 = v31_3;
                    v31_1 = "重新进入";
                    v4_5 = v8_3;
                    v8_0 = v7_4;
                    v7_2 = v5_4;
                    v5_1 = v3_6;
                    v19_0 = "相册";
                    v1_20 = "---index-----";
                    break;
                case 24:
                    v3_1 = v6_0.k;
                    v5_1 = v6_0.j;
                    v7_2 = v6_0.m;
                    v8_0 = v6_0.i;
                    v15_1 = v6_0.h;
                    v11_2 = ((java.util.List) v6_0.e);
                    v12_2 = ((String) v6_0.d);
                    v13_3 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    v14_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    java.util.Map v19_1 = v0_2;
                    v0_38 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v19_1);
                    v9_0 = v2_39;
                    v2_8 = v19_1;
                    v19_0 = "相册";
                    v31_1 = "重新进入";
                    v32_3 = "---index-----";
                    break;
                case 25:
                    v3_56 = v6_0.h;
                    int v9_19 = ((String) v6_0.d);
                    long v10_21 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    Object v11_39 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    kotlin.Unit v12_43 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v12_41 = v10_21;
                    v10_18 = v12_43;
                    v31_1 = "重新进入";
                    v14_0 = v11_39;
                    v11_0 = v9_19;
                    v9_0 = v2_39;
                    break;
                case 26:
                    String v3_44 = ((String) v6_0.f);
                    v7_28 = ((java.util.List) v6_0.e);
                    int v8_18 = ((String) v6_0.d);
                    int v9_17 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    long v10_17 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    Object v11_37 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v31_1 = "重新进入";
                    v14_0 = v10_17;
                    v12_40 = v11_37;
                    v11_0 = v8_18;
                    v10_19 = v9_17;
                    v9_0 = v2_39;
                    v8_12 = v3_44;
                    break;
                case 27:
                    v3_0 = ((String) v6_0.g);
                    v7_1 = ((String) v6_0.f);
                    v8_12 = ((String) v6_0.e);
                    int v9_15 = ((String) v6_0.d);
                    long v10_15 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                    Object v11_28 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                    kotlin.Unit v12_30 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v12_0 = v10_15;
                    v10_0 = v12_30;
                    v31_1 = "重新进入";
                    v14_0 = v11_28;
                    v11_0 = v9_15;
                    v9_0 = v2_39;
                    break;
                case 28:
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v31_1 = "重新进入";
                    return v31_1;
                case 29:
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v31_1 = "重新进入";
                    break;
                case 30:
                    v3_26 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v9_0 = v2_39;
                    v5_18 = "重新进入";
                    break;
                case 31:
                    v3_26 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v9_0 = v2_39;
                    break;
                case 32:
                    v3_26 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v9_0 = v2_39;
                    v13_17 = 1000;
                    break;
                case 33:
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    return "";
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (int v0_15) {
            v31_1 = "重新进入";
            int v1_10 = com.yunke.helper.script.Script.a.n();
            int v0_16 = v0_15.getMessage();
            int v2_5 = new StringBuilder();
            v2_5.append("企微名片发送异常: ");
            v2_5.append(v0_16);
            com.yunke.util.j.c(v1_10, v2_5.toString());
            return v31_1;
        }
        v5_15 = (v5_3 + 1);
        v10_8 = v32_3;
        v3_24 = v7_3;
        v2_39 = v9_0;
        v7_18 = v13_1;
        v9_8 = v19_0;
        v13_13 = v1_17;
    }

    public static final synthetic Object h(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, String p1, com.yunke.common.net.entity.FriendVerificationTemplateModel p2, String p3, com.yunke.common.net.AutoMaticFriendVerificationModel p4, kotlin.coroutines.Continuation p5)
    {
        return p0.N(p1, p2, p3, p4, p5);
    }

    private final Object h0(com.yunke.common.net.AutoMaticFriendVerificationModel p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$q)) {
            v2_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$q(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$q) p20);
            int v3_18 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$q) p20).e;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$q) p20).e = (v3_18 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$q v6 = v2_1;
        boolean v4_8;
        int v3_2;
        int v3_10;
        boolean v4_0;
        int v3_16;
        Object v1_6 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                Object v1_39 = p19.getLabel();
                v6.a = this;
                v3_16 = p19;
                v6.b = p19;
                v6.e = 1;
                v1_6 = this.E(v1_39, v6);
                if (v1_6 != v2_2) {
                    v4_8 = this;
                    if (((Boolean) v1_6).booleanValue()) {
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "适配--走原逻辑");
                        Object v1_46 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v3_16.getLabel());
                        v6.a = v4_8;
                        v6.b = v3_16;
                        v6.e = 2;
                        v1_6 = v1_46.l0(2000, v6);
                        if (v1_6 != v2_2) {
                            Object v1_47 = ((com.yunke.rpa.uni.UiObject) v1_6);
                            if (v1_47 != null) {
                                long v17_1 = v4_8;
                                boolean v4_11 = v3_16;
                                v6.a = v17_1;
                                v6.b = v4_11;
                                v6.e = 5;
                                if (com.yunke.rpa.uni.UiObject.w(v1_47, 0, 0, v6, 3, 0) != v2_2) {
                                    v3_2 = v4_11;
                                    v4_0 = v17_1;
                                    Object v1_10 = com.yunke.helper.script.Script.a.n();
                                    int v3_6 = v3_2.getLabel();
                                    String v5_5 = new StringBuilder();
                                    v5_5.append("settingLabel---label---");
                                    v5_5.append(v3_6);
                                    com.yunke.util.j.c(v1_10, v5_5.toString());
                                    Object v1_15 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("保存").w0(1).r(1);
                                    v6.a = v4_0;
                                    v6.b = 0;
                                    v6.e = 6;
                                    v1_6 = v1_15.l0(3000, v6);
                                    if (v1_6 != v2_2) {
                                        v3_10 = v4_0;
                                        Object v1_16 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                        if (v1_16 != null) {
                                            if ((!v1_16.isEnabled()) || (!v1_16.isClickable())) {
                                                v6.a = 0;
                                                v6.e = 8;
                                                if (v3_10.d0(1000, v6) != v2_2) {
                                                    Object v1_23 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("保存").w0(1).r(1);
                                                    v6.e = 9;
                                                    v1_6 = v1_23.l0(1000, v6);
                                                    if (v1_6 != v2_2) {
                                                        Object v1_24 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                                        if (v1_24 == null) {
                                                        } else {
                                                            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_24.s());
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                v1_16.s();
                                                v6.a = 0;
                                                v6.e = 7;
                                                if (v3_10.d0(1000, v6) != v2_2) {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "settingLabel---save");
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            com.yunke.rpa.api.By.a.f();
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "保存失败");
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                Object v1_4 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                v6.a = v4_8;
                                v6.b = v3_16;
                                v6.e = 3;
                                long v16_2 = v4_8;
                                Object v1_5 = v3_16;
                                int v3_5 = com.yunke.rpa.uni.BySelector.m0(v1_4, 0, v6, 1, 0);
                                if (v3_5 != v2_2) {
                                    v3_2 = v1_5;
                                    v1_6 = v3_5;
                                    v4_0 = v16_2;
                                    Object v1_7 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                    if (v1_7 != null) {
                                        String v5_3 = v3_2.getLabel();
                                        v6.a = v4_0;
                                        v6.b = v3_2;
                                        v6.e = 4;
                                        if (v1_7.N0(v5_3, v6) != v2_2) {
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
            case 1:
                v3_16 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6.b);
                v4_8 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 2:
                v3_16 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6.b);
                v4_8 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 3:
                v3_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6.b);
                v4_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 4:
            case 5:
                v3_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6.b);
                v4_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 6:
                v3_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_6);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "settingLabel---save");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object i(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.O(p1);
    }

    public static final synthetic Object j(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.P(p1);
    }

    public static synthetic Object j0(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p7, com.yunke.common.net.AutoMaticFriendVerificationModel p8, boolean p9, boolean p10, java.util.ArrayList p11, boolean p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if ((p14 & 2) != 0) {
            p9 = 1;
        }
        boolean v3;
        if ((p14 & 4) == 0) {
            v3 = p10;
        } else {
            v3 = 0;
        }
        if ((p14 & 8) != 0) {
            p11 = new java.util.ArrayList();
        }
        boolean v5;
        if ((p14 & 16) == 0) {
            v5 = p12;
        } else {
            v5 = 0;
        }
        return p7.i0(p8, p9, v3, p11, v5, p13);
    }

    public static final synthetic Object k(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Q(p1, p2);
    }

    private final Object k0(long p10, long p12, kotlin.jvm.functions.Function0 p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$s v0_2;
        if (!(p15 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$s)) {
            v0_2 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$s(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$s) p15);
            Object v1_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$s) p15).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$s) p15).g = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v2_1;
        IllegalStateException v10_1;
        long v15_1 = v0_2.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v2_0 = v0_2.g;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            v2_1 = this;
            v10_1 = (System.currentTimeMillis() + p10);
            v0_2.a = v2_1;
            v0_2.b = p14;
            v0_2.c = p12;
            v0_2.d = v10_1;
            v0_2.g = 1;
            v15_1 = v2_1.G(v0_2);
            if (v15_1 != v1_1) {
                if (!((Boolean) v15_1).booleanValue()) {
                    v0_2.a = v2_1;
                    v0_2.b = p14;
                    v0_2.c = p12;
                    v0_2.d = v10_1;
                    v0_2.g = 2;
                    if (v2_1.d0(p12, v0_2) != v1_1) {
                        long v15_8 = ((com.yunke.rpa.uni.BySelector) p14.invoke());
                        v0_2.a = v2_1;
                        v0_2.b = p14;
                        v0_2.c = p12;
                        v0_2.d = v10_1;
                        v0_2.g = 3;
                        v15_1 = v15_8.l0(0, v0_2);
                        if (v15_1 == v1_1) {
                        }
                    }
                } else {
                    return 0;
                }
            }
        } else {
            if (v2_0 == 1) {
                v10_1 = v0_2.d;
                p12 = v0_2.c;
                p14 = ((kotlin.jvm.functions.Function0) v0_2.b);
                v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
            } else {
                if (v2_0 == 2) {
                    v10_1 = v0_2.d;
                    p12 = v0_2.c;
                    p14 = ((kotlin.jvm.functions.Function0) v0_2.b);
                    v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v15_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v10_1 = v0_2.d;
                        p12 = v0_2.c;
                        p14 = ((kotlin.jvm.functions.Function0) v0_2.b);
                        v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v15_1);
                        long v15_2 = ((com.yunke.rpa.uni.UiObject) v15_1);
                        if (v15_2 == 0) {
                            if (System.currentTimeMillis() < v10_1) {
                            } else {
                                return 0;
                            }
                        } else {
                            return v15_2;
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    public static final synthetic Object l(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.S(p1);
    }

    static synthetic Object l0(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p7, long p8, long p10, kotlin.jvm.functions.Function0 p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if ((p14 & 1) != 0) {
            p8 = 10000;
        }
        if ((p14 & 2) != 0) {
            p10 = 1000;
        }
        return p7.k0(p8, p10, p12, p13);
    }

    public static final synthetic Object m(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.V(p1, p2);
    }

    private final Object m0(boolean p20, boolean p21, boolean p22, kotlin.coroutines.Continuation p23)
    {
        String v4_1;
        String v2_0 = p21;
        if (!(p23 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$t)) {
            v4_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$t(this, p23);
        } else {
            v4_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$t) p23);
            String v5_15 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$t) p23).f;
            if ((v5_15 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$t) p23).f = (v5_15 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$t v8 = v4_1;
        Boolean v1_10;
        Boolean v1_1;
        String v2_1;
        String v5_3;
        Boolean v1_6;
        String v3_0;
        long v13_0;
        long v23_1;
        String v5_9;
        String v3_4 = v8.d;
        String v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v8.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_4);
                String v3_38 = com.yunke.helper.script.Script.a;
                String v5_0 = v3_38.n();
                int v9_1 = new StringBuilder();
                v9_1.append("taskFirst 开始，showApp=");
                v9_1.append(p20);
                v9_1.append(", fromList=");
                v9_1.append(p21);
                com.yunke.util.j.a(v5_0, v9_1.toString());
                if (!p20) {
                    v3_0 = this;
                    v1_1 = p22;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "开始导航到微信主界面");
                    v8.a = v3_0;
                    v8.b = v2_0;
                    v8.c = v1_1;
                    v8.f = 3;
                    v23_1 = 1;
                    v13_0 = 500;
                    String v5_8 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v8, 2, 0);
                    if (v5_8 != v4_2) {
                        v5_9 = v3_0;
                        v3_4 = v5_8;
                        if (((Boolean) v3_4).booleanValue()) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "成功导航到微信主界面");
                            v8.a = v5_9;
                            v8.b = v2_0;
                            v8.c = v1_1;
                            v8.f = 4;
                            v3_4 = v5_9.G(v8);
                            if (v3_4 != v4_2) {
                                if (!((Boolean) v3_4).booleanValue()) {
                                    if (v1_1 != null) {
                                        v1_6 = v5_9;
                                        if (v2_0 == null) {
                                            String v2_2 = com.yunke.helper.script.Script.a;
                                            com.yunke.util.j.a(v2_2.n(), "获取登录微信ID");
                                            if (com.yunke.helper.util.h.x()) {
                                                com.yunke.util.j.a(v2_2.n(), "成功获取登录微信ID");
                                            } else {
                                                com.yunke.helper.task.data.z0.i(v2_2.n(), "获取登录微信失败", 0, "");
                                                com.yunke.util.j.c(v2_2.n(), "获取登录微信失败");
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        }
                                        v8.a = v1_6;
                                        v8.f = 8;
                                        if (v1_6.d0(v13_0, v8) != v4_2) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击通讯录");
                                            v8.a = v1_6;
                                            v8.f = 9;
                                            v3_4 = v1_6.I(v8);
                                            if (v3_4 != v4_2) {
                                                if (((Boolean) v3_4).booleanValue()) {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "成功进入通讯录");
                                                    v8.a = v1_6;
                                                    v8.f = 11;
                                                    if (v1_6.d0(v13_0, v8) != v4_2) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查找并点击\'新的朋友\'");
                                                        String v2_22 = com.yunke.rpa.api.By.a.q("TextView").n0("新的朋友");
                                                        v8.a = v1_6;
                                                        v8.f = 12;
                                                        v3_4 = v2_22.l0(1000, v8);
                                                        if (v3_4 != v4_2) {
                                                            String v3_34 = ((com.yunke.rpa.uni.UiObject) v3_4);
                                                            if (v3_34 == null) {
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "未找到\'新的朋友\'按钮");
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            } else {
                                                                String v5_13 = com.yunke.rpa.api.By.a.y(v3_34.unwrap());
                                                                if (v5_13 == null) {
                                                                    v8.a = 0;
                                                                    v8.f = 14;
                                                                    if (v1_6.d0(1000, v8) != v4_2) {
                                                                        Boolean v1_17 = com.yunke.helper.script.Script.a;
                                                                        com.yunke.util.j.c(v1_17.n(), "点击新朋友按钮成功");
                                                                        com.yunke.util.j.a(v1_17.n(), "taskFirst 执行完成，返回成功");
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v23_1);
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    v8.a = v1_6;
                                                                    v8.f = 13;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v5_13, 0, 0, v8, 3, 0) != v4_2) {
                                                                    } else {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "第一次点击通讯录失败，重试");
                                                    v8.a = v1_6;
                                                    v8.f = 10;
                                                    v3_4 = v1_6.I(v8);
                                                    if (v3_4 != v4_2) {
                                                        if (((Boolean) v3_4).booleanValue()) {
                                                        } else {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "两次点击通讯录都失败");
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击\'我\'标签页");
                                        v8.a = v5_9;
                                        v8.b = v2_0;
                                        v8.f = 5;
                                        v3_4 = v5_9.J(v8);
                                        if (v3_4 != v4_2) {
                                            v1_10 = v2_0;
                                            v2_1 = v5_9;
                                            if (((Boolean) v3_4).booleanValue()) {
                                                v8.a = v2_1;
                                                v8.b = v1_10;
                                                v8.f = 6;
                                                if (v2_1.d0(v13_0, v8) != v4_2) {
                                                    v8.a = v2_1;
                                                    v8.b = v1_10;
                                                    v8.f = 7;
                                                    v3_4 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.getMineContent(v8);
                                                    if (v3_4 != v4_2) {
                                                        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.i = ((com.yunke.repository.model.TiktokSendActionModel) v3_4);
                                                        v2_0 = v1_10;
                                                        v1_6 = v2_1;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击\'我\'标签页失败");
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "导航后被中断");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                            }
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "导航到微信主界面失败");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                    }
                } else {
                    if (com.blankj.utilcode.util.h.R("com.tencent.mm")) {
                        Boolean v1_4 = kotlinx.coroutines.Dispatchers.getMain();
                        String v3_2 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$u(0);
                        v8.a = this;
                        v8.b = p21;
                        v8.c = p22;
                        v8.f = 1;
                        if (kotlinx.coroutines.BuildersKt.withContext(v1_4, v3_2, v8) != v4_2) {
                            v1_1 = p22;
                            v5_3 = this;
                            v8.a = v5_3;
                            v8.b = v2_0;
                            v8.c = v1_1;
                            v8.f = 2;
                            v3_4 = v5_3.G(v8);
                            if (v3_4 != v4_2) {
                                if (!((Boolean) v3_4).booleanValue()) {
                                    v3_0 = v5_3;
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "启动微信后被中断");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装微信");
                        com.yunke.util.j.c(v3_38.n(), "未安装微信，返回失败");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            case 1:
                v1_1 = v8.c;
                v2_0 = v8.b;
                v5_3 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                break;
            case 2:
                v1_1 = v8.c;
                v2_0 = v8.b;
                v5_3 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                break;
            case 3:
                v1_1 = v8.c;
                v2_0 = v8.b;
                v5_9 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                v23_1 = 1;
                v13_0 = 500;
                break;
            case 4:
                v1_1 = v8.c;
                v2_0 = v8.b;
                v5_9 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                v23_1 = 1;
                v13_0 = 500;
                break;
            case 5:
                v1_10 = v8.b;
                v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                v23_1 = 1;
                v13_0 = 500;
                break;
            case 6:
                v1_10 = v8.b;
                v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                v23_1 = 1;
                v13_0 = 500;
                break;
            case 7:
                v1_10 = v8.b;
                v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                v23_1 = 1;
                v13_0 = 500;
                break;
            case 8:
                v1_6 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                v23_1 = 1;
                v13_0 = 500;
                break;
            case 9:
                v1_6 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                v23_1 = 1;
                v13_0 = 500;
                break;
            case 10:
                v1_6 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                v23_1 = 1;
                v13_0 = 500;
                break;
            case 11:
                v1_6 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                v23_1 = 1;
                break;
            case 12:
                v1_6 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                v23_1 = 1;
                break;
            case 13:
                v1_6 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_4);
                v23_1 = 1;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v3_4);
                v23_1 = 1;
                v1_17 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.c(v1_17.n(), "点击新朋友按钮成功");
                com.yunke.util.j.a(v1_17.n(), "taskFirst 执行完成，返回成功");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v23_1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v4_2;
    }

    public static final synthetic Object n(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.W(p1, p2);
    }

    static synthetic Object n0(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p1, boolean p2, boolean p3, boolean p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.m0(p2, p3, p4, p5);
    }

    public static final synthetic Object o(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.X(p1);
    }

    private final Object o0(com.yunke.common.net.AutoMaticFriendVerificationModel p21, kotlin.coroutines.Continuation p22)
    {
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$v v3_1;
        Boolean v1_0 = p21;
        if (!(p22 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$v)) {
            v3_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$v(this, p22);
        } else {
            v3_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$v) p22);
            StringBuilder v4_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$v) p22).f;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$v) p22).f = (v4_2 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v12_1;
        com.yunke.common.net.AutoMaticFriendVerificationModel v5_3;
        com.yunke.common.net.AutoMaticFriendVerificationModel v5_0;
        String v2_15;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v12_2;
        Boolean v1_2;
        String v2_3 = v3_1.d;
        StringBuilder v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.AutoMaticFriendVerificationModel v5_1 = v3_1.f;
        if (v5_1 == null) {
            kotlin.ResultKt.throwOnFailure(v2_3);
            com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WECHAT_AUTO_ADD_FRIEND_MSG");
            v3_1.a = this;
            v3_1.b = p21;
            v3_1.f = 1;
            v2_3 = this.M(p21, v3_1);
            if (v2_3 != v4_1) {
                v5_3 = this;
                v2_15 = ((String) v2_3);
                v12_2 = 0;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_15, "重新进入")) {
                    Boolean v1_12 = android.text.TextUtils.isEmpty(v2_15);
                    com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$v v3_5 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v4_4 = new StringBuilder();
                    v4_4.append("toFindFriend 执行完成，最终结果: ");
                    v4_4.append(v1_12);
                    v4_4.append(", 消息: ");
                    v4_4.append(v2_15);
                    com.yunke.util.j.a(v3_5, v4_4.toString());
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_12);
                } else {
                    com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v12_0 = (v12_2 + 1);
                    String v2_2 = com.yunke.helper.script.Script.a.n();
                    String v13_1 = new StringBuilder();
                    v13_1.append("=== 需要重新进入好友列表，第");
                    v13_1.append(v12_0);
                    v13_1.append("次重试 ===");
                    com.yunke.util.j.a(v2_2, v13_1.toString());
                    v3_1.a = v5_3;
                    v3_1.b = v1_0;
                    v3_1.c = v12_0;
                    v3_1.f = 2;
                    v2_3 = v5_3.G(v3_1);
                    if (v2_3 != v4_1) {
                        v5_0 = v1_0;
                        v1_2 = v12_0;
                        v12_1 = v5_3;
                        if (!((Boolean) v2_3).booleanValue()) {
                            v3_1.a = v12_1;
                            v3_1.b = v5_0;
                            v3_1.c = v1_2;
                            v3_1.f = 3;
                            if (v12_1.d0(1500, v3_1) != v4_1) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "开始重新导航到好友验证列表页面");
                                v3_1.a = v12_1;
                                v3_1.b = v5_0;
                                v3_1.c = v1_2;
                                v3_1.f = 4;
                                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$v v16 = v3_1;
                                v2_3 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.n0(v12_1, 0, 1, 0, v16, 4, 0);
                                if (v2_3 != v4_1) {
                                    v3_1 = v16;
                                    if (((Boolean) v2_3).booleanValue()) {
                                        v3_1.a = v12_1;
                                        v3_1.b = v5_0;
                                        v3_1.c = v1_2;
                                        v3_1.f = 5;
                                        v2_3 = v12_1.M(v5_0, v3_1);
                                        if (v2_3 == v4_1) {
                                        }
                                    } else {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "重新进入好友列表失败");
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                }
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "任务被中断，停止重试");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                }
            }
        } else {
            if (v5_1 == 1) {
                v1_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v3_1.b);
                v5_3 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
            } else {
                if (v5_1 == 2) {
                    v1_2 = v3_1.c;
                    v5_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v3_1.b);
                    v12_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_3);
                } else {
                    if (v5_1 == 3) {
                        v1_2 = v3_1.c;
                        v5_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v3_1.b);
                        v12_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v3_1.a);
                        kotlin.ResultKt.throwOnFailure(v2_3);
                    } else {
                        if (v5_1 == 4) {
                            v1_2 = v3_1.c;
                            v5_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v3_1.b);
                            v12_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v3_1.a);
                            kotlin.ResultKt.throwOnFailure(v2_3);
                        } else {
                            if (v5_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v1_2 = v3_1.c;
                                v5_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v3_1.b);
                                v12_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v3_1.a);
                                kotlin.ResultKt.throwOnFailure(v2_3);
                                v12_2 = v1_2;
                                v1_0 = v5_0;
                                v5_3 = v12_1;
                                v2_15 = ((String) v2_3);
                            }
                        }
                    }
                }
            }
        }
        return v4_1;
    }

    public static final synthetic Object p(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Y(p1);
    }

    public static final synthetic Object q(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, com.yunke.common.net.entity.FriendVerificationTemplateModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Z(p1, p2);
    }

    public static final synthetic Object r(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, com.yunke.common.net.entity.FriendVerificationTemplateModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.a0(p1, p2);
    }

    private final Object r0(com.yunke.common.net.AutoMaticFriendVerificationModel p31, com.yunke.common.net.entity.FriendVerificationTemplateModel p32, String p33, kotlin.coroutines.Continuation p34)
    {
        Object v3_1;
        int v1_0 = p31;
        if (!(p34 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$y)) {
            v3_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$y(this, p34);
        } else {
            v3_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$y) p34);
            Object v4_45 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$y) p34).l;
            if ((v4_45 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$y) p34).l = (v4_45 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$y v7 = v3_1;
        Object v9_16;
        int v6_10;
        int v10_16;
        int v11_10;
        int v28_0;
        Object v0_53;
        Object v4_13;
        Object v0_54;
        Object v33_1;
        int v10_1;
        Object v9_20;
        int v1_10;
        String v2_34;
        Object v9_3;
        int v10_21;
        com.yunke.rpa.uni.UiObject v8_11;
        int v10_40;
        Object v4_18;
        Object v0_40;
        int v12_1;
        String v2_19;
        int v11_16;
        String v2_1;
        int v10_41;
        int v11_17;
        int v12_21;
        Object v5_22;
        Object v5_5;
        Object v9_7;
        Object v4_3;
        Object v5_6;
        String v2_22;
        int v1_34;
        int v11_1;
        int v12_5;
        Object v5_7;
        Boolean v31_2;
        Object v4_41;
        String v2_23;
        Object v13_0;
        int v6_3;
        String v2_24;
        int v1_36;
        com.yunke.rpa.uni.UiObject v8_18;
        int v12_7;
        int v1_1;
        int v10_11;
        int v11_6;
        Object v13_4;
        com.yunke.rpa.uni.UiObject v8_3;
        int v1_40;
        int v6_8;
        int v1_4;
        int v10_14;
        int v12_11;
        int v1_5;
        String v2_3 = v7.j;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.l) {
            case 0:
                int v11_28;
                kotlin.ResultKt.throwOnFailure(v2_3);
                String v2_25 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v2_25.n(), com.yunke.util.GsonUtils.a.d(p31));
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("添加好友页");
                com.yunke.util.j.a(v2_25.n(), "进入设置页");
                Object v4_34 = new kotlin.jvm.internal.Ref$BooleanRef();
                int v6_21 = com.yunke.rpa.api.By.a;
                if ((v6_21.q("android.widget.Button").w("添加我的企业微信与我联系吧").w0(1).P(1000) == null) || (v6_21.q("android.widget.TextView").n0("企业微信联系人不会看见你的朋友圈").w0(1).P(1000) == null)) {
                    v11_28 = 1;
                } else {
                    com.yunke.util.j.a(v2_25.n(), "是企微好友，忽略备注跟标签");
                    v11_28 = 1;
                    v4_34.element = 1;
                }
                String v2_29 = v6_21.q("android.widget.TextView").n0("设置备注").w0(v11_28);
                v7.a = this;
                v7.b = p31;
                v6_3 = p32;
                v7.c = p32;
                v7.d = p33;
                v7.e = v4_34;
                v7.l = v11_28;
                String v2_30 = v2_29.l0(2000, v7);
                if (v2_30 != v3_2) {
                    v10_21 = v2_30;
                    v2_24 = v4_34;
                    v4_3 = p33;
                    v11_10 = this;
                    if (((com.yunke.rpa.uni.UiObject) v10_21) != null) {
                        if ((v2_24.element) || (android.text.TextUtils.isEmpty(v1_0.getLabel()))) {
                            v10_1 = v1_0;
                            v1_4 = "android.widget.TextView";
                            v0_53 = "android.widget.EditText";
                            v33_1 = "设置备注";
                            v13_0 = "添加备注";
                            v7.a = v11_10;
                            v7.b = v10_1;
                            v7.c = v6_3;
                            v7.d = v4_3;
                            v7.e = 0;
                            v7.l = 12;
                            if (v11_10.d0(1000, v7) != v3_2) {
                                v9_7 = v11_10;
                                if (android.text.TextUtils.isEmpty(v10_1.getRemarks())) {
                                    Object v0_84 = com.yunke.rpa.api.By.a.q(v0_53).w0(1);
                                    v7.a = v9_7;
                                    v7.b = v6_3;
                                    v7.c = v4_3;
                                    v7.d = 0;
                                    v7.l = 18;
                                    v2_3 = v0_84.l0(2000, v7);
                                    if (v2_3 != v3_2) {
                                        String v2_72 = ((com.yunke.rpa.uni.UiObject) v2_3);
                                        if (v2_72 != null) {
                                            Object v0_85 = v2_72.Q0();
                                            if ((android.text.TextUtils.isEmpty(v0_85)) || ((v4_3 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_85, v13_0)))) {
                                                v4_3 = v0_85;
                                            }
                                            v6_3.setThirdFriendName(v4_3);
                                            v6_3.setThirdFriendNameOrigin(v4_3);
                                        }
                                        v12_1 = v9_7;
                                        Object v0_97 = com.yunke.helper.accessibility.n.T("你的联系人较多，添加新的朋友时需选择权限");
                                        String v2_83 = com.yunke.helper.accessibility.n.T("允许对方看到你的朋友圈、状态、微信运动等。");
                                        android.view.accessibility.AccessibilityNodeInfo vtmp73 = com.yunke.helper.accessibility.n.M(v1_4, "你的联系人较多");
                                        if ((v0_97 == null) && ((v2_83 == null) && (vtmp73 == null))) {
                                            if (!com.yunke.common.net.PrivateDomainAddress.a.s()) {
                                                Object v0_34 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("完成").w0(1);
                                                v7.a = v12_1;
                                                v7.b = 0;
                                                v7.c = 0;
                                                v7.d = 0;
                                                v7.e = 0;
                                                v7.f = 0;
                                                v7.l = 23;
                                                v2_3 = v0_34.l0(1000, v7);
                                                if (v2_3 != v3_2) {
                                                    v1_10 = v12_1;
                                                    Object v4_6 = ((com.yunke.rpa.uni.UiObject) v2_3);
                                                    if (v4_6 != null) {
                                                        if ((!v4_6.isEnabled()) || (!v4_6.isClickable())) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        } else {
                                                            v7.a = v1_10;
                                                            v7.l = 24;
                                                            if (com.yunke.rpa.uni.UiObject.w(v4_6, 0, 0, v7, 3, 0) != v3_2) {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("添加完成");
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "toVerificationPage---点击完成");
                                                                v7.a = 0;
                                                                v7.l = 25;
                                                                if (v1_10.d0(3000, v7) != v3_2) {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    }
                                                } else {
                                                }
                                            } else {
                                                Object v0_11 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("完成").w0(1);
                                                v7.a = v12_1;
                                                v7.b = 0;
                                                v7.c = 0;
                                                v7.d = 0;
                                                v7.e = 0;
                                                v7.f = 0;
                                                v7.l = 21;
                                                Object v0_12 = v0_11.l0(1000, v7);
                                                if (v0_12 != v3_2) {
                                                    v2_3 = v0_12;
                                                    v1_5 = v12_1;
                                                    if (((com.yunke.rpa.uni.UiObject) v2_3) == null) {
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "未找到完成按钮，上滑后重试");
                                                        int v20 = (com.blankj.utilcode.util.g1.i() / 2);
                                                        com.yunke.rpa.api.By v19_0 = com.yunke.rpa.api.By.a;
                                                        int v22 = v20;
                                                        int v21 = ((int) (((float) com.blankj.utilcode.util.g1.g()) * 1053609165));
                                                        int v23 = ((int) (((float) com.blankj.utilcode.util.g1.g()) * 1041865114));
                                                        com.yunke.rpa.api.By.p0(v19_0, v20, v21, v22, v23, 0, 16, 0);
                                                        Object v0_20 = v19_0;
                                                        v0_20.P0(1500);
                                                        com.yunke.rpa.api.By.p0(v19_0, v20, v21, v22, v23, 0, 16, 0);
                                                        v0_20.P0(3000);
                                                    }
                                                    Object v0_24 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("完成").w0(1);
                                                    v7.a = v1_5;
                                                    v7.l = 22;
                                                    v2_3 = v0_24.l0(1000, v7);
                                                    if (v2_3 != v3_2) {
                                                        Object v0_25;
                                                        if (((com.yunke.rpa.uni.UiObject) v2_3) == null) {
                                                            v0_25 = 0;
                                                        } else {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "显示了");
                                                            v0_25 = kotlin.Unit.INSTANCE;
                                                        }
                                                        if (v0_25 == null) {
                                                            Object v0_28 = com.yunke.rpa.api.By.a;
                                                            v0_28.f();
                                                            v0_28.P0(1500);
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "没找到完成按钮1");
                                                        }
                                                        v12_1 = v1_5;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "toVerificationPage---获取到了联系人较多的view");
                                            if (v2_83 == null) {
                                                Object v4_51 = com.yunke.rpa.api.By.a.y(com.yunke.helper.accessibility.n.T("朋友圈"));
                                                if (v4_51 == null) {
                                                } else {
                                                    v7.a = v12_1;
                                                    v7.b = 0;
                                                    v7.c = 0;
                                                    v7.d = 0;
                                                    v7.e = 0;
                                                    v7.f = 0;
                                                    v7.l = 20;
                                                    if (com.yunke.rpa.uni.UiObject.w(v4_51, 0, 0, v7, 3, 0) != v3_2) {
                                                        v1_1 = v12_1;
                                                        v12_1 = v1_1;
                                                    } else {
                                                    }
                                                }
                                            } else {
                                                Object v4_0 = com.yunke.rpa.api.By.a.y(v2_83);
                                                if (v4_0 == null) {
                                                } else {
                                                    v7.a = v12_1;
                                                    v7.b = 0;
                                                    v7.c = 0;
                                                    v7.d = 0;
                                                    v7.e = 0;
                                                    v7.f = 0;
                                                    v7.l = 19;
                                                    if (com.yunke.rpa.uni.UiObject.w(v4_0, 0, 0, v7, 3, 0) != v3_2) {
                                                        v1_1 = v12_1;
                                                    } else {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    com.yunke.rpa.uni.UiObject v8_20;
                                    v6_3.setRemark(v10_1.getRemarks());
                                    if (!v10_1.isRemarksStart()) {
                                        String v2_77 = v10_1.getRemarks();
                                        v8_20 = new StringBuilder();
                                        v8_20.append("_");
                                        v8_20.append(v2_77);
                                    } else {
                                        String v2_78 = v10_1.getRemarks();
                                        v8_20 = new StringBuilder();
                                        v8_20.append(v2_78);
                                        v8_20.append("_");
                                    }
                                    v2_19 = v8_20.toString();
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(v33_1);
                                    Object v5_21 = com.yunke.rpa.api.By.a.q(v0_53).n0(v13_0).w0(1);
                                    v7.a = v9_7;
                                    v7.b = v10_1;
                                    v7.c = v6_3;
                                    v7.d = v4_3;
                                    v7.e = v2_19;
                                    v7.l = 13;
                                    v5_5 = v5_21.l0(2000, v7);
                                    if (v5_5 != v3_2) {
                                        v11_6 = v9_7;
                                        v9_3 = v6_3;
                                        v5_22 = ((com.yunke.rpa.uni.UiObject) v5_5);
                                        if (v5_22 != null) {
                                            Object v0_88 = v4_3;
                                            Object v4_48 = v5_22;
                                            v12_1 = v11_6;
                                            v11_1 = v10_1;
                                            v10_41 = v9_3;
                                            if (v4_48 == null) {
                                            } else {
                                                Object v13_6;
                                                Object v5_27 = v4_48.Q0();
                                                if ((android.text.TextUtils.isEmpty(v5_27)) || ((v0_88 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v5_27, v13_0)))) {
                                                    v13_6 = v5_27;
                                                } else {
                                                    v13_6 = v0_88;
                                                }
                                                if (!v11_1.isRemarksStart()) {
                                                    Object v5_30 = new StringBuilder();
                                                    v5_30.append(v13_6);
                                                    v5_30.append(v2_19);
                                                    v2_1 = v5_30.toString();
                                                } else {
                                                    Object v5_32 = new StringBuilder();
                                                    v5_32.append(v2_19);
                                                    v5_32.append(v13_6);
                                                    v2_1 = v5_32.toString();
                                                }
                                                v7.a = v12_1;
                                                v7.b = v11_1;
                                                v7.c = v10_41;
                                                v7.d = v0_88;
                                                v7.e = v4_48;
                                                v7.f = v13_6;
                                                v7.g = v2_1;
                                                v7.l = 15;
                                                if (com.yunke.rpa.uni.UiObject.w(v4_48, 0, 0, v7, 3, 0) != v3_2) {
                                                    v9_20 = v0_88;
                                                    v8_18 = v4_48;
                                                    v4_41 = v13_6;
                                                    v7.a = v12_1;
                                                    v7.b = v11_1;
                                                    v7.c = v10_41;
                                                    v7.d = v9_20;
                                                    v7.e = v8_18;
                                                    v7.f = v4_41;
                                                    v7.g = v2_1;
                                                    v7.l = 16;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v3_2) {
                                                        v12_21 = v10_41;
                                                        v10_40 = v12_1;
                                                        v13_4 = v11_1;
                                                        v8_18.H0(v2_1);
                                                        v7.a = v10_40;
                                                        v7.b = v13_4;
                                                        v7.c = v12_21;
                                                        v7.d = v9_20;
                                                        v7.e = v4_41;
                                                        v7.f = v2_1;
                                                        v7.g = 0;
                                                        v7.l = 17;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                                            v8_11 = v9_20;
                                                            v9_16 = v12_21;
                                                            v12_1 = v10_40;
                                                            v9_16.setThirdFriendName(v2_1);
                                                            v9_16.setThirdFriendNameOrigin(v4_41);
                                                            Object v0_95 = com.yunke.helper.script.Script.a.n();
                                                            String v2_79 = v13_4.getRemarks();
                                                            Object v5_39 = new StringBuilder();
                                                            v5_39.append("toVerificationPage---remarks---");
                                                            v5_39.append(v2_79);
                                                            v5_39.append("---");
                                                            v5_39.append(v4_41);
                                                            v5_39.append("---");
                                                            v5_39.append(v8_11);
                                                            com.yunke.util.j.c(v0_95, v5_39.toString());
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                            Object v0_87 = com.yunke.rpa.api.By.a.q(v0_53).w0(1);
                                            v7.a = v11_6;
                                            v7.b = v10_1;
                                            v7.c = v9_3;
                                            v7.d = v4_3;
                                            v7.e = v2_19;
                                            v7.l = 14;
                                            v0_40 = v0_87.l0(2000, v7);
                                            if (v0_40 != v3_2) {
                                                v5_22 = ((com.yunke.rpa.uni.UiObject) v0_40);
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            v6_3.setLabel(v1_0.getLabel());
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("设置标签");
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "设置标签");
                            Object v0_79 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("添加标签").w0(1);
                            v7.a = v11_10;
                            v7.b = v1_0;
                            v7.c = v6_3;
                            v7.d = v4_3;
                            v7.e = 0;
                            v7.l = 5;
                            v2_23 = "设置备注";
                            v0_54 = v0_79.l0(2000, v7);
                            if (v0_54 != v3_2) {
                                v10_14 = v6_3;
                                v12_7 = v11_10;
                                v11_17 = v1_0;
                                v1_34 = v4_3;
                                Object v4_38 = ((com.yunke.rpa.uni.UiObject) v0_54);
                                Object v0_81 = new kotlin.jvm.internal.Ref$BooleanRef();
                                if (v4_38 == null) {
                                    v33_1 = v2_23;
                                    v1_4 = "android.widget.TextView";
                                    v13_0 = "添加备注";
                                    v0_53 = "android.widget.EditText";
                                    v2_22 = 1;
                                    v5_7 = v1_34;
                                    v4_18 = v0_81;
                                    if (v4_18.element) {
                                        v12_5 = v5_7;
                                        v5_6 = v10_14;
                                        v10_1 = v11_17;
                                        v11_10 = v12_7;
                                        if (!v4_18.element) {
                                            String v2_53 = com.yunke.rpa.api.By.a.q(v1_4).n0(v10_1.getLabel());
                                            v7.a = v11_10;
                                            v7.b = v10_1;
                                            v7.c = v5_6;
                                            v7.d = v12_5;
                                            v7.e = 0;
                                            v7.l = 11;
                                            v2_3 = v2_53.l0(2000, v7);
                                            if (v2_3 != v3_2) {
                                                v4_13 = v5_6;
                                                if (((com.yunke.rpa.uni.UiObject) v2_3) != null) {
                                                    v6_3 = v4_13;
                                                    v4_3 = v12_5;
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击设置标签");
                                            v7.a = v11_10;
                                            v7.b = v10_1;
                                            v7.c = v5_6;
                                            v7.d = v12_5;
                                            v7.e = 0;
                                            v7.l = 9;
                                            if (v11_10.d0(2000, v7) != v3_2) {
                                                v4_13 = v5_6;
                                                v7.a = v11_10;
                                                v7.b = v10_1;
                                                v7.c = v4_13;
                                                v7.d = v12_5;
                                                v7.l = 10;
                                                if (v11_10.h0(v10_1, v7) != v3_2) {
                                                    String v2_63 = com.yunke.helper.script.Script.a.n();
                                                    Object v5_12 = v10_1.getLabel();
                                                    int v6_35 = new StringBuilder();
                                                    v6_35.append("toVerificationPage---label---");
                                                    v6_35.append(v5_12);
                                                    com.yunke.util.j.c(v2_63, v6_35.toString());
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        int v6_29 = com.yunke.rpa.api.By.a.q(v1_4).v("标签").w0(v2_22);
                                        v7.a = v12_7;
                                        v7.b = v11_17;
                                        v7.c = v10_14;
                                        v7.d = v5_7;
                                        v7.e = v4_18;
                                        v7.l = 7;
                                        v6_8 = v6_29.l0(1000, v7);
                                        if (v6_8 != v3_2) {
                                            v12_5 = v5_7;
                                            v5_6 = v10_14;
                                            v10_1 = v11_17;
                                            v11_10 = v12_7;
                                            int v6_30 = ((com.yunke.rpa.uni.UiObject) v6_8);
                                            if (v6_30 == 0) {
                                            } else {
                                                v8_3 = v6_30.l().right;
                                                Object v17 = v3_2;
                                                String v2_44 = (((double) v6_30.l().bottom) + (((double) (v6_30.l().bottom - v6_30.l().top)) * 4608083138725491507));
                                                Object v9_14 = ((int) v2_44);
                                                v7.a = v11_10;
                                                v7.b = v10_1;
                                                v7.c = v5_6;
                                                v7.d = v12_5;
                                                v7.e = v4_18;
                                                v7.h = v8_3;
                                                v7.i = v2_44;
                                                Boolean v31_7 = v2_44;
                                                v7.l = 8;
                                                v3_2 = v17;
                                                if (com.yunke.rpa.api.By.a.P(v8_3, v9_14, v7) != v3_2) {
                                                    v28_0 = v31_7;
                                                    v31_2 = v5_6;
                                                    Object v5_10 = v28_0;
                                                    String v2_48 = com.yunke.helper.script.Script.a.n();
                                                    Object v9_18 = new StringBuilder();
                                                    Object v32_4 = v10_1;
                                                    v9_18.append("没有添加标签----x=");
                                                    v9_18.append(v8_3);
                                                    v9_18.append("---y=");
                                                    v9_18.append(v5_10);
                                                    com.yunke.util.j.a(v2_48, v9_18.toString());
                                                    v4_18.element = 1;
                                                    v5_6 = v31_2;
                                                    v10_1 = v32_4;
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                    v7.a = v12_7;
                                    v7.b = v11_17;
                                    v7.c = v10_14;
                                    v7.d = v1_34;
                                    v7.e = v0_81;
                                    v7.l = 6;
                                    v33_1 = v2_23;
                                    v1_4 = "android.widget.TextView";
                                    v13_0 = "添加备注";
                                    v0_53 = "android.widget.EditText";
                                    v2_22 = 1;
                                    if (com.yunke.rpa.uni.UiObject.B(v4_38, 0, 0, v7, 3, 0) != v3_2) {
                                        v5_7 = v1_34;
                                        v4_18 = v0_81;
                                        v6_10 = v10_14;
                                        v10_11 = v11_17;
                                        v11_16 = v12_7;
                                        v4_18.element = v2_22;
                                        v12_7 = v11_16;
                                        v11_17 = v10_11;
                                        v10_14 = v6_10;
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                    } else {
                        int v10_36 = com.yunke.rpa.api.By.a.q("android.widget.TextView").v("备注").w0(1);
                        v7.a = v11_10;
                        v7.b = v1_0;
                        v7.c = v6_3;
                        v7.d = v4_3;
                        v7.e = v2_24;
                        v7.l = 2;
                        Boolean v31_3 = v1_0;
                        int v10_37 = v10_36.l0(1000, v7);
                        if (v10_37 != v3_2) {
                            v1_40 = v2_24;
                            v2_3 = v10_37;
                            v10_16 = v31_3;
                            if (((com.yunke.rpa.uni.UiObject) v2_3) != null) {
                                v12_11 = v1_40;
                                v1_0 = v10_16;
                                v2_24 = v12_11;
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "验证页未找到\'设置备注\'与desc\'备注\'，改用验证页特征元素探测");
                                Object v0_61 = com.yunke.rpa.api.By.a.q("android.widget.EditText").n0("添加备注").w0(1);
                                v7.a = v11_10;
                                v7.b = v10_16;
                                v7.c = v6_3;
                                v7.d = v4_3;
                                v7.e = v1_40;
                                v7.l = 3;
                                int v12_13 = v1_40;
                                Object v0_62 = v0_61.l0(1000, v7);
                                if (v0_62 != v3_2) {
                                    v2_3 = v0_62;
                                    v1_36 = v12_13;
                                    v2_34 = ((com.yunke.rpa.uni.UiObject) v2_3);
                                    if (v2_34 != null) {
                                        v12_11 = v1_36;
                                        v1_0 = v10_16;
                                        if (v2_34 != null) {
                                        } else {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "验证页特征元素(添加备注/朋友权限描述)不存在，判定未进入验证页");
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        Object v0_66 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("聊天、朋友圈、微信运动等").w0(1);
                                        v7.a = v11_10;
                                        v7.b = v10_16;
                                        v7.c = v6_3;
                                        v7.d = v4_3;
                                        v7.e = v1_36;
                                        v7.l = 4;
                                        int v12_15 = v1_36;
                                        Object v0_67 = v0_66.l0(1000, v7);
                                        if (v0_67 != v3_2) {
                                            v2_3 = v0_67;
                                            v1_36 = v12_15;
                                            v2_34 = ((com.yunke.rpa.uni.UiObject) v2_3);
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                int v1_42 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.e);
                v4_3 = ((String) v7.d);
                v6_3 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                int v10_20 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v11_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_24 = v1_42;
                v1_0 = v10_20;
                v10_21 = v2_3;
                break;
            case 2:
                v1_40 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.e);
                v4_3 = ((String) v7.d);
                v6_3 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v10_16 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v11_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 3:
                v1_36 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.e);
                v4_3 = ((String) v7.d);
                v6_3 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v10_16 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v11_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 4:
                v1_36 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.e);
                v4_3 = ((String) v7.d);
                v6_3 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v10_16 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v11_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 5:
                v1_34 = ((String) v7.d);
                Object v4_24 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                int v6_12 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                int v10_13 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v0_54 = v2_3;
                v11_17 = v6_12;
                v12_7 = v10_13;
                v2_23 = "设置备注";
                v10_14 = v4_24;
                break;
            case 6:
                int v1_32 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.e);
                Object v4_22 = ((String) v7.d);
                v6_10 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v10_11 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v11_16 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v4_18 = v1_32;
                v1_4 = "android.widget.TextView";
                v5_7 = v4_22;
                v0_53 = "android.widget.EditText";
                v33_1 = "设置备注";
                v2_22 = 1;
                v13_0 = "添加备注";
                break;
            case 7:
                int v1_30 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.e);
                Object v4_20 = ((String) v7.d);
                int v6_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v10_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v11_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v12_5 = v4_20;
                v0_53 = "android.widget.EditText";
                v33_1 = "设置备注";
                v4_18 = v1_30;
                v1_4 = "android.widget.TextView";
                v5_6 = v6_7;
                v13_0 = "添加备注";
                v6_8 = v2_3;
                break;
            case 8:
                int v10_8 = v7.i;
                v4_18 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.e);
                v12_5 = ((String) v7.d);
                int v6_5 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                Boolean v31_1 = v7.h;
                Object v32_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                int v1_28 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v0_53 = "android.widget.EditText";
                v33_1 = "设置备注";
                v13_0 = "添加备注";
                v8_3 = v31_1;
                v31_2 = v6_5;
                v28_0 = v10_8;
                v10_1 = v32_1;
                v11_10 = v1_28;
                v1_4 = "android.widget.TextView";
                break;
            case 9:
                int v1_23 = ((String) v7.d);
                v4_13 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v10_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v11_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v12_5 = v1_23;
                v1_4 = "android.widget.TextView";
                v0_53 = "android.widget.EditText";
                v33_1 = "设置备注";
                v13_0 = "添加备注";
                break;
            case 10:
                int v1_21 = ((String) v7.d);
                v4_13 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v10_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v11_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v12_5 = v1_21;
                v1_4 = "android.widget.TextView";
                v0_53 = "android.widget.EditText";
                v33_1 = "设置备注";
                v13_0 = "添加备注";
                break;
            case 11:
                int v1_19 = ((String) v7.d);
                v4_13 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v10_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v11_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v12_5 = v1_19;
                v1_4 = "android.widget.TextView";
                v0_53 = "android.widget.EditText";
                v33_1 = "设置备注";
                v13_0 = "添加备注";
                break;
            case 12:
                int v1_17 = ((String) v7.d);
                Object v4_11 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v10_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v11_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v6_3 = v4_11;
                v0_53 = "android.widget.EditText";
                v33_1 = "设置备注";
                v4_3 = v1_17;
                v1_4 = "android.widget.TextView";
                v13_0 = "添加备注";
                break;
            case 13:
                int v1_15 = ((String) v7.e);
                v4_3 = ((String) v7.d);
                int v10_3 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                int v11_8 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                int v12_4 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_19 = v1_15;
                v1_4 = "android.widget.TextView";
                v5_5 = v2_3;
                v13_0 = "添加备注";
                v0_53 = "android.widget.EditText";
                v9_3 = v10_3;
                v10_1 = v11_8;
                v11_6 = v12_4;
                break;
            case 14:
                int v1_7 = ((String) v7.e);
                v4_3 = ((String) v7.d);
                v9_3 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v10_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v11_6 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v0_40 = v2_3;
                v13_0 = "添加备注";
                v2_19 = v1_7;
                v1_4 = "android.widget.TextView";
                break;
            case 15:
                int v1_57 = ((String) v7.g);
                v4_41 = ((String) v7.f);
                v8_18 = ((com.yunke.rpa.uni.UiObject) v7.e);
                v9_20 = ((String) v7.d);
                v10_41 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v11_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v12_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_1 = v1_57;
                v1_4 = "android.widget.TextView";
                break;
            case 16:
                int v1_55 = ((String) v7.g);
                v4_41 = ((String) v7.f);
                v8_18 = ((com.yunke.rpa.uni.UiObject) v7.e);
                v9_20 = ((String) v7.d);
                v12_21 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v13_4 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v10_40 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_1 = v1_55;
                v1_4 = "android.widget.TextView";
                break;
            case 17:
                int v1_53 = ((String) v7.f);
                v4_41 = ((String) v7.e);
                v8_11 = ((String) v7.d);
                v9_16 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.c);
                v13_4 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v7.b);
                v12_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_1 = v1_53;
                v1_4 = "android.widget.TextView";
                break;
            case 18:
                int v1_51 = ((String) v7.c);
                Object v4_36 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v7.b);
                v9_7 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v6_3 = v4_36;
                v13_0 = "添加备注";
                v4_3 = v1_51;
                v1_4 = "android.widget.TextView";
                break;
            case 19:
                v1_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 20:
                v1_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 21:
                v1_5 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 22:
                v1_5 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 23:
                v1_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 24:
                v1_10 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 25:
                kotlin.ResultKt.throwOnFailure(v2_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    public static final synthetic Object s(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, String p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.b0(p1, p2, p3);
    }

    public static final synthetic Object t(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f0(p1, p2);
    }

    private final Object t0(String p20, com.yunke.common.net.AutoMaticFriendVerificationModel p21, com.yunke.common.net.entity.FriendVerificationTemplateModel p22, kotlin.coroutines.Continuation p23)
    {
        String v2_1;
        if (!(p23 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a0)) {
            v2_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a0(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a0) p23);
            int v3_28 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a0) p23).g;
            if ((v3_28 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a0) p23).g = (v3_28 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a0 v6_0 = v2_1;
        int v8_1;
        int v5_1;
        String v7_22;
        int v3_19;
        int v5_20;
        int v3_1;
        String v7_4;
        int v3_20;
        String v4_6;
        int v5_4;
        int v8_5;
        Object v1_3;
        String v7_26;
        int v5_24;
        int v5_7;
        Object v1_5;
        String v4_10;
        int v3_7;
        int v15;
        int v8_10;
        String v7_30;
        int v5_10;
        Object v1_27;
        int v3_12;
        int v5_13;
        int v3_13;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a0 v11_1;
        String v4_0;
        String v7_1;
        int v3_16;
        int v23_1;
        Object v1_1 = v6_0.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_0.a = this;
                v1_3 = p20;
                v6_0.b = p20;
                v3_7 = p21;
                v6_0.c = p21;
                v5_10 = p22;
                v6_0.d = p22;
                v6_0.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_2) {
                    v8_5 = this;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备修改updateName---");
                    String v4_4 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("更多信息");
                    v6_0.a = v8_5;
                    v6_0.b = v1_3;
                    v6_0.c = v3_7;
                    v6_0.d = v5_10;
                    v6_0.g = 2;
                    String v4_5 = v4_4.l0(2000, v6_0);
                    if (v4_5 != v2_2) {
                        v5_7 = v1_3;
                        v1_1 = v4_5;
                        v4_0 = v3_7;
                        v3_1 = v5_10;
                        String v7_17 = v8_5;
                        Object v1_4 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        if (v1_4 == null) {
                            v23_1 = 0;
                            v15 = 0;
                            v4_6 = 0;
                            v8_1 = v7_17;
                            v1_5 = v4_0;
                            if (v4_6 != null) {
                                v6_0.a = v8_1;
                                v6_0.b = v5_7;
                                v6_0.c = v1_5;
                                v6_0.d = v3_1;
                                v6_0.g = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                    v7_1 = v5_7;
                                    v5_1 = v1_5;
                                    v6_0.a = v8_1;
                                    v6_0.b = v7_1;
                                    v6_0.c = v5_1;
                                    v6_0.d = v3_1;
                                    v6_0.g = 6;
                                    v1_1 = v8_1.G(v6_0);
                                    if (v1_1 != v2_2) {
                                        v4_10 = v8_1;
                                        v8_10 = v3_1;
                                        v3_12 = v5_1;
                                        int v5_12 = v7_1;
                                        if (!((Boolean) v1_1).booleanValue()) {
                                            if (android.text.TextUtils.isEmpty(v3_12.getRemarks())) {
                                                String v16 = v4_10;
                                                v11_1 = 1;
                                                Object v1_19 = com.yunke.helper.script.Script.a;
                                                int v5_14 = v1_19.n();
                                                String v7_23 = v3_12.getLabel();
                                                StringBuilder v9_8 = new StringBuilder();
                                                v9_8.append("model.label===");
                                                v9_8.append(v7_23);
                                                com.yunke.util.j.a(v5_14, v9_8.toString());
                                                if (android.text.TextUtils.isEmpty(v3_12.getLabel())) {
                                                    v3_13 = v4_10;
                                                    v6_0.a = v3_13;
                                                    v6_0.b = v15;
                                                    v6_0.c = v15;
                                                    v6_0.d = v15;
                                                    v6_0.g = 17;
                                                    if (com.yunke.helper.script.util.WechatScriptUtil.a.n0(v6_0) != v2_2) {
                                                        v6_0.a = v15;
                                                        v6_0.g = 18;
                                                        if (v3_13.V(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.d, v6_0) != v2_2) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_1);
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("去添加标签");
                                                    com.yunke.util.j.a(v1_19.n(), "准备去添加标签");
                                                    if (!android.text.TextUtils.isEmpty(v3_12.getRemarks())) {
                                                        v5_20 = v3_12;
                                                        v3_19 = v8_10;
                                                        String v7_31 = v5_20.getLabel();
                                                        v6_0.a = v4_10;
                                                        v6_0.b = v5_20;
                                                        v6_0.c = v3_19;
                                                        v6_0.d = v15;
                                                        v6_0.g = 15;
                                                        v1_1 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.addLab(v7_31, v6_0);
                                                        if (v1_1 != v2_2) {
                                                            if (((Boolean) v1_1).booleanValue()) {
                                                                v3_19.setLabel(v5_20.getLabel());
                                                            }
                                                            v6_0.a = v4_10;
                                                            v6_0.b = v15;
                                                            v6_0.c = v15;
                                                            v6_0.g = 16;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        Object v1_26 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("设置朋友资料").w0(v11_1);
                                                        v6_0.a = v4_10;
                                                        v6_0.b = v3_12;
                                                        v6_0.c = v8_10;
                                                        v6_0.d = v15;
                                                        v6_0.g = 11;
                                                        v1_1 = v1_26.l0(2000, v6_0);
                                                        if (v1_1 != v2_2) {
                                                            v5_24 = v3_12;
                                                            v7_26 = v4_10;
                                                            v3_20 = v8_10;
                                                            v1_27 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                            if (v1_27 != null) {
                                                                int v3_21 = v1_27;
                                                                Object v1_32 = v3_20;
                                                                StringBuilder v9_10 = v5_24;
                                                                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v10_1 = v7_26;
                                                                if (v3_21 != 0) {
                                                                    v6_0.a = v10_1;
                                                                    v6_0.b = v9_10;
                                                                    v6_0.c = v1_32;
                                                                    v6_0.g = 13;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_21, 0, 0, v6_0, 3, 0) == v2_2) {
                                                                        return v2_2;
                                                                    }
                                                                }
                                                                v3_19 = v1_32;
                                                                v5_20 = v9_10;
                                                                v7_30 = v10_1;
                                                                v6_0.a = v7_30;
                                                                v6_0.b = v5_20;
                                                                v6_0.c = v3_19;
                                                                v6_0.g = 14;
                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                                                                    v4_10 = v7_30;
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                Object v1_31 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("设置备注和标签").w0(v11_1);
                                                                v6_0.a = v7_26;
                                                                v6_0.b = v5_24;
                                                                v6_0.c = v3_20;
                                                                v6_0.g = 12;
                                                                v1_1 = v1_31.l0(200, v6_0);
                                                                if (v1_1 != v2_2) {
                                                                    v1_27 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                }
                                            } else {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在修改备注");
                                                String v7_20 = v3_12.getRemarks();
                                                String v16_1 = v3_12.isRemarksStart();
                                                v6_0.a = v4_10;
                                                v6_0.b = v3_12;
                                                v6_0.c = v8_10;
                                                v6_0.d = v15;
                                                v6_0.g = 7;
                                                Object v1_15 = v3_12;
                                                StringBuilder v9_3 = v6_0;
                                                String v16_2 = v4_10;
                                                v11_1 = 1;
                                                int v3_15 = com.yunke.helper.script.util.WechatScriptUtil.a.g(v7_20, v5_12, v16_1, 1, v8_10, v9_3);
                                                v6_0 = v9_3;
                                                if (v3_15 != v2_2) {
                                                    v5_13 = v1_15;
                                                    v1_1 = v3_15;
                                                    v3_16 = v8_10;
                                                    v7_22 = v16_2;
                                                    Object v1_16 = ((String) v1_1);
                                                    String v4_12 = com.yunke.helper.script.Script.a;
                                                    int v8_11 = v4_12.n();
                                                    StringBuilder v9_5 = new StringBuilder();
                                                    v9_5.append("addRemarksType==");
                                                    v9_5.append(v1_16);
                                                    com.yunke.util.j.a(v8_11, v9_5.toString());
                                                    if ((v1_16 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual("没有进入到设置备注和标签页", v1_16))) {
                                                        if ((v1_16 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual("没有找到输入框", v1_16))) {
                                                            com.yunke.util.j.a(v4_12.n(), "备注修改完成");
                                                            v8_10 = v3_16;
                                                            v3_12 = v5_13;
                                                            v4_10 = v7_22;
                                                        } else {
                                                            com.yunke.rpa.api.By.a.f();
                                                            v6_0.a = v15;
                                                            v6_0.b = v15;
                                                            v6_0.c = v15;
                                                            v6_0.g = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                com.yunke.rpa.api.By.a.f();
                                                                v6_0.g = 10;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v23_1);
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.rpa.api.By.a.f();
                                                        v6_0.a = v15;
                                                        v6_0.b = v15;
                                                        v6_0.c = v15;
                                                        v6_0.g = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(500, v6_0) != v2_2) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v23_1);
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v23_1);
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入标签页面---");
                                v6_0.a = v15;
                                v6_0.b = v15;
                                v6_0.c = v15;
                                v6_0.d = v15;
                                v6_0.g = 4;
                                if (kotlinx.coroutines.DelayKt.delay(10000, v6_0) != v2_2) {
                                } else {
                                    return v2_2;
                                }
                            }
                        } else {
                            v6_0.a = v7_17;
                            v6_0.b = v5_7;
                            v6_0.c = v4_0;
                            v6_0.d = v3_1;
                            v6_0.g = 3;
                            v23_1 = 0;
                            v15 = 0;
                            if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v6_0, 3, 0) != v2_2) {
                                v7_4 = v5_7;
                                v8_1 = v7_17;
                                v5_4 = v4_0;
                                v4_6 = kotlin.Unit.INSTANCE;
                                v1_5 = v5_4;
                                v5_7 = v7_4;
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
                int v3_6 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.d);
                int v5_9 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.c);
                String v7_8 = ((String) v6_0.b);
                v8_5 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v5_10 = v3_6;
                v3_7 = v5_9;
                v1_3 = v7_8;
                break;
            case 2:
                v3_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.d);
                int v5_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.c);
                String v7_6 = ((String) v6_0.b);
                v8_5 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_0 = v5_6;
                v5_7 = v7_6;
                break;
            case 3:
                v3_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.d);
                v5_4 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.c);
                v7_4 = ((String) v6_0.b);
                v8_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v23_1 = 0;
                v15 = 0;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v23_1 = 0;
                break;
            case 5:
                v3_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.d);
                v5_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.c);
                v7_1 = ((String) v6_0.b);
                v8_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v23_1 = 0;
                v15 = 0;
                break;
            case 6:
                v3_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.d);
                v5_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.c);
                v7_1 = ((String) v6_0.b);
                v8_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v23_1 = 0;
                v15 = 0;
                break;
            case 7:
                v3_16 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                v5_13 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                v7_22 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_1 = 1;
                v23_1 = 0;
                v15 = 0;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v23_1 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v23_1);
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v23_1 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v23_1 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v23_1);
            case 11:
                v3_20 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                v5_24 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                v7_26 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_1 = 1;
                v15 = 0;
                break;
            case 12:
                v3_20 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                v5_24 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                v7_26 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_1 = 1;
                v15 = 0;
                break;
            case 13:
                v3_19 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                v5_20 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                v7_30 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_1 = 1;
                v15 = 0;
                break;
            case 14:
                v3_19 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                v5_20 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                v7_30 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_1 = 1;
                v15 = 0;
                break;
            case 15:
                v3_19 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.c);
                v5_20 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.b);
                String v7_28 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_10 = v7_28;
                v11_1 = 1;
                v15 = 0;
                break;
            case 16:
                v3_13 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_1 = 1;
                v15 = 0;
                break;
            case 17:
                v3_13 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_1 = 1;
                v15 = 0;
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_1 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v23_1);
    }

    public static final synthetic Object u(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, com.yunke.common.net.entity.FriendVerificationTemplateModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.g0(p1, p2, p3);
    }

    static synthetic Object u0(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, String p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2, com.yunke.common.net.entity.FriendVerificationTemplateModel p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = "";
        }
        return p0.t0(p1, p2, p3, p4);
    }

    public static final synthetic Object v(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.h0(p1, p2);
    }

    private final Object v0(kotlin.coroutines.Continuation p2)
    {
        if (!com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.e) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.helper.o0.j(0, com.yunke.common.utils.b0.d()));
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "通知启动轮：verifyFriendApply 放行不计数");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public static final synthetic Object w(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, long p1, long p3, kotlin.jvm.functions.Function0 p5, kotlin.coroutines.Continuation p6)
    {
        return p0.k0(p1, p3, p5, p6);
    }

    private final Object w0(com.yunke.common.net.AutoMaticFriendVerificationModel p20, kotlin.coroutines.Continuation p21)
    {
        String v1_3;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v2_0;
        if (!(p21 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$b0)) {
            v2_0 = this;
            v1_3 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$b0(this, p21);
        } else {
            v1_3 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$b0) p21);
            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v2_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$b0) p21).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$b0) p21).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        kotlin.Unit v0_2;
        int v11;
        String v4_2;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v13_0;
        com.yunke.common.net.AutoMaticFriendVerificationModel v12_1;
        kotlin.Unit v0_3 = v1_3.e;
        StringBuilder v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_3 = v1_3.g;
        int v6_0 = 0;
        int v8_0 = 3;
        int v9_0 = 2;
        int v10_0 = 1;
        if (v4_3 == null) {
            kotlin.ResultKt.throwOnFailure(v0_3);
            v11 = 10;
            v13_0 = v2_0;
            v4_2 = 1;
            v0_2 = p20;
            v1_3.a = v13_0;
            v1_3.b = v0_2;
            v1_3.c = v11;
            v1_3.d = v4_2;
            v1_3.g = v10_0;
            com.yunke.common.net.AutoMaticFriendVerificationModel v12_0 = v13_0.G(v1_3);
            if (v12_0 != v3_2) {
                v12_1 = v0_2;
                v0_3 = v12_0;
                if (!((Boolean) v0_3).booleanValue()) {
                    kotlin.Unit v0_7 = com.yunke.helper.script.Script.a.n();
                    com.yunke.helper.script.Script v14_1 = new StringBuilder();
                    v14_1.append("verifyLoop 第");
                    v14_1.append(v4_2);
                    v14_1.append("/");
                    v14_1.append(v11);
                    v14_1.append("轮：从微信首页重新进入新的朋友（跳过我页）");
                    com.yunke.util.j.a(v0_7, v14_1.toString());
                    v1_3.a = v13_0;
                    v1_3.b = v12_1;
                    v1_3.c = v11;
                    v1_3.d = v4_2;
                    v1_3.g = v9_0;
                    v0_3 = v13_0.m0(v6_0, v10_0, v10_0, v1_3);
                    if (v0_3 != v3_2) {
                        if (((Boolean) v0_3).booleanValue()) {
                            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.f = v6_0;
                            v1_3.a = v13_0;
                            v1_3.b = v12_1;
                            v1_3.c = v11;
                            v1_3.d = v4_2;
                            v1_3.g = v8_0;
                            v0_3 = v13_0.M(v12_1, v1_3);
                            if (v0_3 == v3_2) {
                            }
                        } else {
                            kotlin.Unit v0_11 = com.yunke.helper.script.Script.a.n();
                            String v1_7 = com.yunke.helper.autoTask.NotifyFriendRequestSession.a.g().size();
                            StringBuilder v3_4 = new StringBuilder();
                            v3_4.append("verifyLoop 重新进入失败，终止验证（人名Store剩余=");
                            v3_4.append(v1_7);
                            v3_4.append("）");
                            com.yunke.util.j.c(v0_11, v3_4.toString());
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "verifyLoop：任务被中断，退出验证循环");
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v4_3 == 1) {
                v4_2 = v1_3.d;
                v11 = v1_3.c;
                v12_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_3.b);
                v13_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
            } else {
                if (v4_3 == 2) {
                    v4_2 = v1_3.d;
                    v11 = v1_3.c;
                    v12_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_3.b);
                    v13_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_3.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                } else {
                    if (v4_3 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v4_2 = v1_3.d;
                        v11 = v1_3.c;
                        v12_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v1_3.b);
                        v13_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_3.a);
                        kotlin.ResultKt.throwOnFailure(v0_3);
                        kotlin.Unit v0_24 = ((String) v0_3);
                        com.yunke.helper.script.Script v14_3 = com.yunke.helper.script.Script.a;
                        String v15_2 = v14_3.n();
                        com.yunke.helper.autoTask.NotifyFriendRequestSession v16 = com.yunke.helper.autoTask.NotifyFriendRequestSession.a;
                        int v8_1 = v16.g().size();
                        int v9_2 = new StringBuilder();
                        v9_2.append("verifyLoop 第");
                        v9_2.append(v4_2);
                        v9_2.append("轮扫描结束：msg=");
                        v9_2.append(v0_24);
                        v9_2.append(", 本轮处理=");
                        v9_2.append(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.f);
                        v9_2.append(", 人名Store剩余=");
                        v9_2.append(v8_1);
                        com.yunke.util.j.a(v15_2, v9_2.toString());
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_24, "中断")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_24, "未找到")) {
                                if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.f != 0) {
                                    if (v4_2 == v11) {
                                        kotlin.Unit v0_27 = v14_3.n();
                                        String v1_2 = v16.g().size();
                                        StringBuilder v3_1 = new StringBuilder();
                                        v3_1.append("verifyLoop：达");
                                        v3_1.append(v11);
                                        v3_1.append("轮上限仍有待处理项，记日志退出（人名Store剩余=");
                                        v3_1.append(v1_2);
                                        v3_1.append("）");
                                        com.yunke.util.j.c(v0_27, v3_1.toString());
                                        return kotlin.Unit.INSTANCE;
                                    } else {
                                        v4_2++;
                                        v0_2 = v12_1;
                                        v6_0 = 0;
                                        v8_0 = 3;
                                        v9_0 = 2;
                                        v10_0 = 1;
                                    }
                                } else {
                                    com.yunke.util.j.a(v14_3.n(), "verifyLoop：本轮无待处理项，验证全部完成");
                                    v16.d();
                                    return kotlin.Unit.INSTANCE;
                                }
                            } else {
                                com.yunke.util.j.c(v14_3.n(), "verifyLoop：页面异常（未找到列表），终止验证");
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        }
        return v3_2;
    }

    public static final synthetic Object x(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, boolean p1, boolean p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        return p0.m0(p1, p2, p3, p4);
    }

    private final Object x0(String p18, long p19, long p21, kotlin.jvm.functions.Function0 p23, kotlin.coroutines.Continuation p24)
    {
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v2_0;
        String v1_2;
        if (!(p24 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$c0)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$c0(this, p24);
        } else {
            v1_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$c0) p24);
            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v2_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$c0) p24).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$c0) p24).h = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        String v11_0;
        String v12_1;
        String v4_5;
        long v7_2;
        String v1_5;
        String v11_2;
        long v7_3;
        Object v0_6;
        String v4_3;
        long v9_0;
        long v9_1;
        Object v0_1 = v1_2.f;
        StringBuilder v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_2 = v1_2.h;
        if (v4_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            v0_6 = p18;
            v4_3 = v1_2;
            v11_0 = v2_0;
            v9_0 = (System.currentTimeMillis() + p19);
            v7_2 = p21;
            v1_5 = p23;
            v4_3.a = v11_0;
            v4_3.b = v0_6;
            v4_3.c = v1_5;
            v4_3.d = v7_2;
            v4_3.e = v9_0;
            v4_3.h = 1;
            if (v11_0.d0(v7_2, v4_3) != v3_2) {
                v4_5 = v1_5;
                v1_2 = v4_3;
                v9_1 = v7_2;
                v7_3 = v9_0;
                v12_1 = v11_0;
                v11_2 = v0_6;
                Object v0_12 = ((com.yunke.rpa.uni.BySelector) v4_5.invoke());
                v1_2.a = v12_1;
                v1_2.b = v11_2;
                v1_2.c = v4_5;
                v1_2.d = v9_1;
                v1_2.e = v7_3;
                v1_2.h = 2;
                v0_1 = v0_12.l0(0, v1_2);
                if (v0_1 == v3_2) {
                }
            }
        } else {
            if (v4_2 == 1) {
                v7_3 = v1_2.e;
                v9_1 = v1_2.d;
                v4_5 = ((kotlin.jvm.functions.Function0) v1_2.c);
                v11_2 = ((String) v1_2.b);
                v12_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                if (v4_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v7_3 = v1_2.e;
                    v9_1 = v1_2.d;
                    v4_5 = ((kotlin.jvm.functions.Function0) v1_2.c);
                    v11_2 = ((String) v1_2.b);
                    v12_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v1_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    Object v0_10;
                    v4_3 = v1_2;
                    v1_5 = v4_5;
                    v9_0 = v7_3;
                    v7_2 = v9_1;
                    Object v0_9 = ((com.yunke.rpa.uni.UiObject) v0_1);
                    if (v0_9 == null) {
                        v0_10 = 0;
                    } else {
                        v0_10 = v0_9.Q0();
                    }
                    if ((v0_10 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_10, v11_2))) {
                        if (System.currentTimeMillis() < v9_0) {
                            v0_6 = v11_2;
                            v11_0 = v12_1;
                        } else {
                            String v1_3 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v3_1 = new StringBuilder();
                            v3_1.append("输入内容等待超时: expect=");
                            v3_1.append(v11_2);
                            v3_1.append(", actual=");
                            v3_1.append(v0_10);
                            com.yunke.util.j.c(v1_3, v3_1.toString());
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
            }
        }
        return v3_2;
    }

    public static final synthetic Object y(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.o0(p1, p2);
    }

    static synthetic Object y0(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p8, String p9, long p10, long p12, kotlin.jvm.functions.Function0 p14, kotlin.coroutines.Continuation p15, int p16, Object p17)
    {
        if ((p16 & 2) != 0) {
            p10 = 2500;
        }
        if ((p16 & 4) != 0) {
            p12 = 300;
        }
        return p8.x0(p9, p10, p12, p14, p15);
    }

    public static final synthetic Object z(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, com.yunke.common.net.entity.FriendVerificationTemplateModel p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.r0(p1, p2, p3, p4);
    }

    public final Object E(String p19, kotlin.coroutines.Continuation p20)
    {
        Object v3_1;
        Boolean v1_0 = p19;
        if (!(p20 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a)) {
            v3_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a(this, p20);
        } else {
            v3_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a) p20);
            long v4_20 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a) p20).f;
            if ((v4_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a) p20).f = (v4_20 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$a v7 = v3_1;
        int v14_0;
        int v5_5;
        long v4_12;
        Boolean v1_4;
        int v20_1;
        long v4_8;
        Boolean v1_5;
        int v8_2;
        long v4_0;
        long v4_5;
        long v2_13;
        int v13_5;
        long v2_9;
        long v4_6;
        long v2_0 = v7.d;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8_1 = 0;
        switch (v7.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_0);
                v7.a = this;
                v7.b = p19;
                v7.f = 1;
                v2_0 = this.f0(p19, v7);
                if (v2_0 != v3_2) {
                    v4_0 = this;
                    if (!((Boolean) v2_0).booleanValue()) {
                        v7.a = v4_0;
                        v7.b = v1_0;
                        v7.f = 3;
                        if (v4_0.d0(1000, v7) != v3_2) {
                            long v2_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("新建标签").w0(1);
                            v7.a = v4_0;
                            v7.b = v1_0;
                            v20_1 = 0;
                            v7.f = 4;
                            v2_0 = v2_8.l0(1000, v7);
                            if (v2_0 != v3_2) {
                                v2_9 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                if (v2_9 != 0) {
                                    v4_5 = v1_0;
                                    v1_4 = v2_9;
                                    v2_13 = v4_0;
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "新建标签");
                                    if (v1_4 != null) {
                                        v4_6 = v1_4;
                                        v1_5 = v4_5;
                                        if (v4_6 == 0) {
                                            v13_5 = 0;
                                            v14_0 = 1;
                                            v4_8 = v2_13;
                                            if (v8_1 != 0) {
                                                long v2_22 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("确定").w0(v14_0);
                                                v7.a = v4_8;
                                                v7.b = v1_5;
                                                v7.c = v13_5;
                                                v7.f = 9;
                                                v2_0 = v2_22.l0(2000, v7);
                                                if (v2_0 != v3_2) {
                                                    com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v15 = v4_8;
                                                    long v4_11 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                    if (v4_11 == 0) {
                                                        v8_2 = v13_5;
                                                        v4_12 = v15;
                                                        if (v8_2 != 0) {
                                                            long v2_33 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("完成").w0(v14_0).r(v14_0);
                                                            v7.a = v4_12;
                                                            v7.b = v1_5;
                                                            v7.f = 12;
                                                            v2_0 = v2_33.l0(1000, v7);
                                                            if (v2_0 != v3_2) {
                                                                long v2_34 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                                if (v2_34 == 0) {
                                                                    v7.a = v13_5;
                                                                    v7.b = v13_5;
                                                                    v7.f = 15;
                                                                    v2_0 = v4_12.f0(v1_5, v7);
                                                                    if (v2_0 != v3_2) {
                                                                        if (((Boolean) v2_0).booleanValue()) {
                                                                            Boolean v1_11 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("完成").w0(v14_0).r(v14_0);
                                                                            v7.f = 16;
                                                                            v2_0 = v1_11.l0(1000, v7);
                                                                            if (v2_0 != v3_2) {
                                                                                long v4_14 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                                                                if (v4_14 == 0) {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1);
                                                                                } else {
                                                                                    v7.f = 17;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v4_14, 0, 0, v7, 3, 0) != v3_2) {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_0);
                                                                                    } else {
                                                                                        return v3_2;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v3_2;
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1);
                                                                        }
                                                                    } else {
                                                                        return v3_2;
                                                                    }
                                                                } else {
                                                                    v7.a = v13_5;
                                                                    v7.b = v13_5;
                                                                    v7.f = 13;
                                                                    if (com.yunke.rpa.uni.UiObject.w(v2_34, 0, 0, v7, 3, 0) != v3_2) {
                                                                        v7.f = 14;
                                                                        if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1000, v7) != v3_2) {
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签选择完成，点击了完成");
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_0);
                                                                        } else {
                                                                            return v3_2;
                                                                        }
                                                                    } else {
                                                                        return v3_2;
                                                                    }
                                                                }
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1);
                                                        }
                                                    } else {
                                                        long v2_24 = com.yunke.helper.script.Script.a.n();
                                                        int v5_17 = new StringBuilder();
                                                        v5_17.append("点击了确定按钮");
                                                        v5_17.append(v4_11);
                                                        com.yunke.util.j.a(v2_24, v5_17.toString());
                                                        v7.a = v15;
                                                        v7.b = v1_5;
                                                        v7.f = 10;
                                                        if (com.yunke.rpa.uni.UiObject.w(v4_11, 0, 0, v7, 3, 0) != v3_2) {
                                                            v4_12 = v15;
                                                            v7.a = v4_12;
                                                            v7.b = v1_5;
                                                            v7.f = 11;
                                                            if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1500, v7) != v3_2) {
                                                                v8_2 = kotlin.Unit.INSTANCE;
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        } else {
                                                            return v3_2;
                                                        }
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1);
                                            }
                                        } else {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了新建标签");
                                            v7.a = v2_13;
                                            v7.b = v1_5;
                                            v7.c = 0;
                                            v7.f = 7;
                                            v13_5 = 0;
                                            v14_0 = 1;
                                            if (com.yunke.rpa.uni.UiObject.w(v4_6, 0, 0, v7, 3, 0) != v3_2) {
                                                v4_8 = v2_13;
                                                v7.a = v4_8;
                                                v7.b = v1_5;
                                                v7.f = 8;
                                                if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(2500, v7) != v3_2) {
                                                    v8_1 = kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v3_2;
                                                }
                                            } else {
                                                return v3_2;
                                            }
                                        }
                                    } else {
                                        int v5_3 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("没有找到").w0(1);
                                        v7.a = v2_13;
                                        v7.b = v4_5;
                                        v7.c = v1_4;
                                        v7.f = 6;
                                        int v5_4 = v5_3.l0(1000, v7);
                                        if (v5_4 != v3_2) {
                                            v5_5 = v2_13;
                                            v2_0 = v5_4;
                                            if (((com.yunke.rpa.uni.UiObject) v2_0) != null) {
                                                v4_6 = v1_4;
                                                v1_5 = v4_5;
                                                v2_13 = v5_5;
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1);
                                            }
                                        } else {
                                            return v3_2;
                                        }
                                    }
                                } else {
                                    long v2_12 = com.yunke.rpa.api.By.a.X("com.tencent.mm:id/k6y").w0(1);
                                    v7.a = v4_0;
                                    v7.b = v1_0;
                                    v7.f = 5;
                                    v2_0 = v2_12.l0(1000, v7);
                                    if (v2_0 != v3_2) {
                                        v2_9 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                    } else {
                                        return v3_2;
                                    }
                                }
                            } else {
                                return v3_2;
                            }
                        } else {
                            return v3_2;
                        }
                    } else {
                        Boolean v1_31 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("完成").w0(1).r(1);
                        v7.a = 0;
                        v7.b = 0;
                        v7.f = 2;
                        v2_0 = v1_31.l0(1000, v7);
                        if (v2_0 != v3_2) {
                        } else {
                            return v3_2;
                        }
                    }
                } else {
                    return v3_2;
                }
            case 1:
                v1_0 = ((String) v7.b);
                v4_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 3:
                v1_0 = ((String) v7.b);
                v4_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                break;
            case 4:
                v1_0 = ((String) v7.b);
                v4_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v20_1 = 0;
                break;
            case 5:
                v1_0 = ((String) v7.b);
                v4_0 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v20_1 = 0;
                break;
            case 6:
                v1_4 = ((com.yunke.rpa.uni.UiObject) v7.c);
                v4_5 = ((String) v7.b);
                v5_5 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v20_1 = 0;
                break;
            case 7:
                v1_5 = ((String) v7.b);
                v4_8 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v13_5 = 0;
                v14_0 = 1;
                v20_1 = 0;
                break;
            case 8:
                v1_5 = ((String) v7.b);
                v4_8 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v13_5 = 0;
                v14_0 = 1;
                v20_1 = 0;
                break;
            case 9:
                v1_5 = ((String) v7.b);
                v4_8 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v13_5 = 0;
                v14_0 = 1;
                v20_1 = 0;
                break;
            case 10:
                v1_5 = ((String) v7.b);
                v4_12 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v13_5 = 0;
                v14_0 = 1;
                v20_1 = 0;
                break;
            case 11:
                v1_5 = ((String) v7.b);
                v4_12 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v13_5 = 0;
                v14_0 = 1;
                v20_1 = 0;
                break;
            case 12:
                v1_5 = ((String) v7.b);
                v4_12 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v13_5 = 0;
                v14_0 = 1;
                v20_1 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v2_0);
                v14_0 = 1;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v2_0);
                v14_0 = 1;
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签选择完成，点击了完成");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_0);
            case 15:
                kotlin.ResultKt.throwOnFailure(v2_0);
                v14_0 = 1;
                v20_1 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v2_0);
                v14_0 = 1;
                v20_1 = 0;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v2_0);
                v14_0 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_0);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        long v2_40 = ((com.yunke.rpa.uni.UiObject) v2_0);
        if (v2_40 == 0) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            v2_40.s();
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签选择完成，点击了完成");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object d0(long p2, kotlin.coroutines.Continuation p4)
    {
        if (com.yunke.helper.script.Script.a.o()) {
            kotlin.Unit v2_2 = kotlinx.coroutines.DelayKt.delay(p2, p4);
            if (v2_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v2_2;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object i0(com.yunke.common.net.AutoMaticFriendVerificationModel p19, boolean p20, boolean p21, java.util.ArrayList p22, boolean p23, kotlin.coroutines.Continuation p24)
    {
        Object v3_1;
        int v1_0 = p23;
        if (!(p24 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$r)) {
            v3_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$r(this, p24);
        } else {
            v3_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$r) p24);
            com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v4_14 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$r) p24).j;
            if ((v4_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$r) p24).j = (v4_14 - -2147483648);
            }
        }
        com.yunke.common.net.entity.AppTaskHistoryModel v10_0 = v3_1;
        int v7_9;
        int v0_6;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v4_0;
        com.yunke.common.net.entity.AppTaskHistoryModel v10_3;
        int v5_4;
        com.yunke.helper.script.Script v12_0;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v4_3;
        com.yunke.helper.script.Script v12_1;
        StringBuilder v6_0;
        int v17_1;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v4_6;
        String v9_3;
        int v5_10;
        com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v4_8;
        String v2_21;
        int v1_3;
        int v7_2;
        StringBuilder v6_5;
        int v7_3;
        StringBuilder v6_7;
        int v5_14;
        int v8_1;
        int v8_2;
        int v8_3;
        String v2_6 = v10_0.h;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v10_0.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_6);
                com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.e = p23;
                if (com.yunke.helper.util.g.P()) {
                    com.yunke.util.j.c("AutoTaskQueueService", "WechatAutomaticFriendVerificationSuspendScript----startAutoFriendVerification---");
                    com.yunke.helper.script.LanTuSettingsManager.a.c();
                    v10_0.a = this;
                    v4_0 = p19;
                    v10_0.b = p19;
                    v6_0 = p22;
                    v10_0.c = p22;
                    v7_2 = p20;
                    v10_0.f = p20;
                    v10_0.g = p23;
                    v10_0.j = 1;
                    if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.cleanExpiredTasks(v10_0) != v3_2) {
                        v8_1 = this;
                        v10_0.a = v8_1;
                        v10_0.b = v4_0;
                        v10_0.c = v6_0;
                        v10_0.f = v7_2;
                        v10_0.g = v1_0;
                        v10_0.j = 2;
                        v2_6 = com.yunke.helper.script.LanTuSettingsManager.a.e(v10_0);
                        if (v2_6 != v3_2) {
                            v17_1 = v8_1;
                            v8_2 = v4_0;
                            v4_3 = v7_2;
                            v7_3 = v17_1;
                            if (!((Boolean) v2_6).booleanValue()) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "岚图设置获取失败，将继续执行但不进行岚图变量替换");
                            }
                            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.h.clear();
                            com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.c.clear();
                            if (!v6_0.isEmpty()) {
                                String v2_14 = v6_0.iterator();
                                while (v2_14.hasNext()) {
                                    StringBuilder v6_11 = ((com.yunke.common.net.entity.DownloadModel) v2_14.next());
                                    String v9_7 = v6_11.getUrl();
                                    int v14_2 = v6_11.getCopyFilePath();
                                    if ((!android.text.TextUtils.isEmpty(v9_7)) && (!android.text.TextUtils.isEmpty(v14_2))) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "url");
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_2, "localPath");
                                        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.h.put(v9_7, v14_2);
                                        com.yunke.helper.script.Script v12_4 = com.yunke.helper.script.Script.a;
                                        String v15_8 = v12_4.n();
                                        int v5_20 = new StringBuilder();
                                        v5_20.append("保存映射: URL=");
                                        v5_20.append(v9_7);
                                        v5_20.append(" -> 本地路径=");
                                        v5_20.append(v14_2);
                                        v5_20.append("-");
                                        com.yunke.util.j.a(v15_8, v5_20.toString());
                                        int v0_19 = v12_4.n();
                                        int v5_22 = com.yunke.util.GsonUtils.a.d(v6_11);
                                        StringBuilder v6_13 = new StringBuilder();
                                        v6_13.append("保存映射: downloadModel==");
                                        v6_13.append(v5_22);
                                        com.yunke.util.j.a(v0_19, v6_13.toString());
                                    }
                                    int v14 = 2;
                                }
                                int v0_2 = com.yunke.helper.script.Script.a.n();
                                String v2_16 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.h.size();
                                int v5_1 = new StringBuilder();
                                v5_1.append("urlToLocalPathMap 已更新，映射数量: ");
                                v5_1.append(v2_16);
                                com.yunke.util.j.a(v0_2, v5_1.toString());
                            }
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), new com.google.gson.Gson().toJson(v8_2));
                            com.yunke.common.utils.b0.s("key_current_login_wxid", "");
                            v10_0.a = v7_3;
                            v10_0.b = v8_2;
                            v0_6 = 0;
                            v10_0.c = 0;
                            v10_0.f = v4_3;
                            v10_0.g = v1_0;
                            v2_21 = 3;
                            v10_0.j = 3;
                            if (v7_3.P(v10_0) != v3_2) {
                                v12_0 = v8_2;
                                int v5_3 = v4_3;
                                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v4_5 = v7_3;
                                v10_0.a = v4_5;
                                v10_0.b = v12_0;
                                v10_0.f = v1_0;
                                v10_0.j = 4;
                                v8_3 = v10_0;
                                v5_4 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.n0(v4_5, v5_3, 0, 0, v8_3, 6, 0);
                                if (v5_4 != v3_2) {
                                    v6_5 = v4_5;
                                    v4_6 = v12_0;
                                    if (((Boolean) v5_4).booleanValue()) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "初始化成功，开始查找待验证好友");
                                        v8_3.a = v6_5;
                                        v8_3.b = v4_6;
                                        v8_3.f = v1_0;
                                        v8_3.j = 5;
                                        v5_10 = v6_5.o0(v4_6, v8_3);
                                        if (v5_10 != v3_2) {
                                            int v5_12 = ((Boolean) v5_10).booleanValue();
                                            if (v1_0 == 0) {
                                                v8_3.a = v4_6;
                                                v8_3.b = v0_6;
                                                v8_3.f = v5_12;
                                                v8_3.j = 7;
                                                if (v6_5.q0(v4_6, v8_3) == v3_2) {
                                                }
                                            } else {
                                                v8_3.a = v4_6;
                                                v8_3.b = v0_6;
                                                v8_3.f = v5_12;
                                                v8_3.j = 6;
                                                if (v6_5.w0(v4_6, v8_3) == v3_2) {
                                                }
                                            }
                                            v1_3 = v5_12;
                                            String v9_2 = v4_6;
                                            v4_8 = new com.yunke.common.net.entity.AppTaskHistoryModel();
                                            v4_8.setType("174");
                                            v5_14 = 1;
                                            v4_8.setCount(1);
                                            v6_7 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
                                            v6_7.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getWechatPlatform());
                                            v6_7.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
                                            v8_3.a = v9_2;
                                            v8_3.b = v4_8;
                                            v8_3.c = v6_7;
                                            v8_3.d = v6_7;
                                            v8_3.e = v4_8;
                                            v8_3.f = v1_3;
                                            v8_3.j = 8;
                                            v7_9 = com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.G(v8_3);
                                            if (v7_9 != v3_2) {
                                                v10_3 = v4_8;
                                                v12_1 = v9_2;
                                                v9_3 = v6_7;
                                                if (!((Boolean) v7_9).booleanValue()) {
                                                    if (v1_3 != 0) {
                                                        v2_21 = v5_14;
                                                    }
                                                    v6_7.setStatus(v2_21);
                                                } else {
                                                    v6_7.setStatus(2);
                                                }
                                                String v2_24 = new java.util.ArrayList();
                                                if (!v12_1.getContents().isEmpty()) {
                                                    int v7_16 = v12_1.getContents().size();
                                                    int v14_1 = 0;
                                                    while (v14_1 < v7_16) {
                                                        String v15_3 = ((com.yunke.common.net.entity.ContentModel) v12_1.getContents().get(v14_1));
                                                        String v16_0 = v15_3.getContent();
                                                        int v5_16 = "1";
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v15_3.getType(), "1")) {
                                                            v5_16 = "2";
                                                            v16_0 = "图片、视频";
                                                        }
                                                        int v5_18;
                                                        String v15_6 = v16_0;
                                                        int v0_11 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
                                                        int v5_17 = kotlin.text.StringsKt.toIntOrNull(v5_16);
                                                        if (v5_17 == 0) {
                                                            v5_18 = 1;
                                                        } else {
                                                            v5_18 = v5_17.intValue();
                                                        }
                                                        v0_11.setType(v5_18);
                                                        v0_11.setContent(v15_6);
                                                        v2_24.add(v0_11);
                                                        v14_1++;
                                                        int v5 = 1;
                                                    }
                                                }
                                                v6_7.setContents(v2_24);
                                                v4_8.setInfo(v9_3);
                                                com.yunke.helper.task.TaskId.putStatsCountModel(v10_3);
                                                v8_3.a = 0;
                                                v8_3.b = 0;
                                                v8_3.c = 0;
                                                v8_3.d = 0;
                                                v8_3.e = 0;
                                                v8_3.f = v1_3;
                                                v8_3.j = 9;
                                                if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.checkAndExecuteXcxTasks(1, 9, 9, 0, "SOURCE_CODE_AUTO_ADD_FRIEND", v8_3) != v3_2) {
                                                    if (v1_3 == 0) {
                                                        return "失败";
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
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "初始化失败，无法进入好友验证页面");
                                        return "失败";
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
                    com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                    return "当前系统不适配，请联系管理员";
                }
            case 1:
                v1_0 = v10_0.g;
                com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v4_15 = v10_0.f;
                v6_0 = ((java.util.ArrayList) v10_0.c);
                int v7_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v10_0.b);
                v8_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v7_2 = v4_15;
                v4_0 = v7_1;
                break;
            case 2:
                v1_0 = v10_0.g;
                v4_3 = v10_0.f;
                v6_0 = ((java.util.ArrayList) v10_0.c);
                int v7_22 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v10_0.b);
                int v8_8 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v17_1 = v8_8;
                v8_2 = v7_22;
                break;
            case 3:
                v1_0 = v10_0.g;
                v4_3 = v10_0.f;
                StringBuilder v6_17 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v10_0.b);
                v7_3 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v12_0 = v6_17;
                v0_6 = 0;
                v2_21 = 3;
                break;
            case 4:
                v1_0 = v10_0.f;
                v4_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v10_0.b);
                v6_5 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v5_4 = v2_6;
                v8_3 = v10_0;
                v0_6 = 0;
                v2_21 = 3;
                break;
            case 5:
                v1_0 = v10_0.f;
                v4_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v10_0.b);
                v6_5 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v5_10 = v2_6;
                v8_3 = v10_0;
                v0_6 = 0;
                v2_21 = 3;
                break;
            case 6:
            case 7:
                v1_3 = v10_0.f;
                v4_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v8_3 = v10_0;
                v2_21 = 3;
                break;
            case 8:
                v1_3 = v10_0.f;
                v4_8 = ((com.yunke.common.net.entity.AppTaskHistoryModel) v10_0.e);
                v6_7 = ((com.yunke.common.net.entity.AppTaskHistoryInfoModel) v10_0.d);
                int v7_19 = ((com.yunke.common.net.entity.AppTaskHistoryInfoModel) v10_0.c);
                int v8_6 = ((com.yunke.common.net.entity.AppTaskHistoryModel) v10_0.b);
                String v9_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v10_0.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
                v10_3 = v8_6;
                v8_3 = v10_0;
                v12_1 = v9_6;
                v5_14 = 1;
                v9_3 = v7_19;
                v7_9 = v2_6;
                v2_21 = 3;
                break;
            case 9:
                v1_3 = v10_0.f;
                kotlin.ResultKt.throwOnFailure(v2_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    public final Object p0(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$w)) {
            v2_1 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$w(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$w) p18);
            Object v3_20 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$w) p18).d;
            if ((v3_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$w) p18).d = (v3_20 - -2147483648);
            }
        }
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$w v6 = v2_1;
        int v4_9;
        Object v3_15;
        Object v1_19;
        Object v3_8;
        Object v3_18;
        Object v3_14;
        Object v1_4 = v6.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v6.a = this;
                v6.d = 1;
                v1_19 = 0;
                v3_18 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v6, 2, 0);
                if (v3_18 != v2_2) {
                    v4_9 = this;
                    if (((Boolean) v3_18).booleanValue()) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "成功导航到微信主界面");
                        v6.a = 0;
                        v6.d = 2;
                        v3_15 = v4_9.G(v6);
                        if (v3_15 != v2_2) {
                            if (!((Boolean) v3_15).booleanValue()) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击\'微信\'标签页");
                                Object v3_32 = com.yunke.rpa.api.By.a.q("TextView").n0("微信");
                                v6.d = 3;
                                v3_14 = v3_32.l0(1000, v6);
                                if (v3_14 != v2_2) {
                                    Object v3_33 = ((com.yunke.rpa.uni.UiObject) v3_14);
                                    if (v3_33 != null) {
                                        v6.d = 4;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_33, 0, 0, v6, 3, 0) != v2_2) {
                                            v6.d = 5;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                Object v3_3 = com.blankj.utilcode.util.g1.g();
                                                int v5_2 = new StringBuilder();
                                                v5_2.append("----height--");
                                                v5_2.append(v3_3);
                                                com.yunke.util.LogUtils.a.c(v5_2.toString());
                                                Object v3_6 = com.yunke.rpa.api.By.a.n(v1_19, v1_19, com.blankj.utilcode.util.g1.d(), (v3_3 / 4)).m("TextView").r0("微信");
                                                v6.d = 6;
                                                v1_4 = com.yunke.rpa.uni.BySelector.m0(v3_6, 0, v6, 1, 0);
                                                if (v1_4 != v2_2) {
                                                    v3_8 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                    if (v3_8 == null) {
                                                    } else {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击\'微信\'顶部");
                                                        v6.a = v3_8;
                                                        v6.d = 7;
                                                        if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6, 3, 0) != v2_2) {
                                                            v6.a = v3_8;
                                                            v6.d = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(200, v6) != v2_2) {
                                                                v6.a = 0;
                                                                v6.d = 9;
                                                                if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6, 3, 0) != v2_2) {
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
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_19);
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "导航后被中断");
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_19);
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "导航到微信主界面失败");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_19);
                    }
                } else {
                    return v2_2;
                }
            case 1:
                Object v3_17 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v3_18 = v1_4;
                v1_19 = 0;
                v4_9 = v3_17;
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v3_15 = v1_4;
                v1_19 = 0;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v3_14 = v1_4;
                v1_19 = 0;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_19 = 0;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_19 = 0;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 7:
                v3_8 = ((com.yunke.rpa.uni.UiObject) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 8:
                v3_8 = ((com.yunke.rpa.uni.UiObject) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object q0(com.yunke.common.net.AutoMaticFriendVerificationModel p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$x v0_2;
        if (!(p9 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$x)) {
            v0_2 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$x(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$x) p9);
            Object v1_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$x) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$x) p9).e = (v1_2 - -2147483648);
            }
        }
        Object v9_3;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v2_1;
        Object v9_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            v0_2.a = this;
            v0_2.b = p8;
            v0_2.e = 1;
            if (this.p0(v0_2) != v1_1) {
                v2_1 = this;
                v0_2.a = v2_1;
                v0_2.b = p8;
                v0_2.e = 2;
                v9_1 = v2_1.W(p8, v0_2);
                if (v9_1 != v1_1) {
                    v9_3 = ((String) v9_1);
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_3, "重新进入")) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "=== 需要重新进入首页消息列表 ===");
                        v0_2.a = v2_1;
                        v0_2.b = p8;
                        v0_2.e = 3;
                        if (v2_1.p0(v0_2) != v1_1) {
                            v0_2.a = v2_1;
                            v0_2.b = p8;
                            v0_2.e = 4;
                            v9_1 = v2_1.W(p8, v0_2);
                            if (v9_1 == v1_1) {
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p8 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    p8 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v0_2.b);
                    v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 == 3) {
                        p8 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v0_2.b);
                        v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            p8 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v0_2.b);
                            v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v9_1);
                            v9_3 = ((String) v9_1);
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object s0(com.yunke.common.net.AutoMaticFriendVerificationModel p10, com.yunke.common.net.entity.FriendVerificationTemplateModel p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$z v0_2;
        if (!(p12 instanceof com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$z)) {
            v0_2 = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$z(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$z) p12);
            Object v1_2 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$z) p12).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$z) p12).f = (v1_2 - -2147483648);
            }
        }
        String v11_3;
        kotlin.Unit v10_6;
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v2_1;
        Object v12_2 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_2);
            v0_2.a = this;
            v0_2.b = p10;
            v0_2.c = p11;
            v0_2.f = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                v2_1 = this;
                v0_2.a = v2_1;
                v0_2.b = p10;
                v0_2.c = p11;
                v0_2.f = 2;
                if (v2_1.V(com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.d, v0_2) != v1_1) {
                    v11_3 = p10;
                    v10_6 = p11;
                    if ((!android.text.TextUtils.isEmpty(v11_3.getRemarks())) || (!android.text.TextUtils.isEmpty(v11_3.getLabel()))) {
                        v0_2.a = v2_1;
                        v0_2.b = v11_3;
                        v0_2.c = v10_6;
                        v0_2.f = 3;
                        v12_2 = com.yunke.helper.script.util.WechatScriptUtil.a.Q(v0_2);
                        if (v12_2 != v1_1) {
                            if (((Boolean) v12_2).booleanValue()) {
                                Object v12_13 = v10_6.getThirdFriendName();
                                v0_2.a = 0;
                                v0_2.b = 0;
                                v0_2.c = 0;
                                v0_2.f = 4;
                                v12_2 = v2_1.t0(v12_13, v11_3, v10_6, v0_2);
                                if (v12_2 != v1_1) {
                                    ((Boolean) v12_2).getClass();
                                } else {
                                    return v1_1;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p11 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v0_2.c);
                p10 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
            } else {
                if (v2_0 == 2) {
                    v10_6 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v0_2.c);
                    v11_3 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v0_2.b);
                    v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_2);
                } else {
                    if (v2_0 == 3) {
                        v10_6 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v0_2.c);
                        v11_3 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v0_2.b);
                        v2_1 = ((com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v12_2);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_2);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
