package com.yunke.helper.script.wechat;
public final class WechatGetFriendInfoScript {
    public static final com.yunke.helper.script.wechat.WechatGetFriendInfoScript a;
    public static final int b;

    static WechatGetFriendInfoScript()
    {
        com.yunke.helper.script.wechat.WechatGetFriendInfoScript.a = new com.yunke.helper.script.wechat.WechatGetFriendInfoScript();
        return;
    }

    private WechatGetFriendInfoScript()
    {
        return;
    }

    public final Object a(String p32, String p33, kotlin.coroutines.Continuation p34)
    {
        String v2_1;
        if (!(p34 instanceof com.yunke.helper.script.wechat.WechatGetFriendInfoScript$a)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatGetFriendInfoScript$a(this, p34);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript$a) p34);
            String v3_19 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript$a) p34).l;
            if ((v3_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript$a) p34).l = (v3_19 - -2147483648);
            }
        }
        int v14_1 = v2_1;
        String v4_7;
        String v7_9;
        String v12_3;
        String v5_8;
        String v13_9;
        String v3_15;
        String v5_9;
        String v6_16;
        String v3_17;
        String v10_3;
        String v4_11;
        String v6_1;
        String v9_10;
        String v12_7;
        String v8_9;
        String v4_12;
        int v14_0;
        String v12_8;
        String v3_1;
        String v6_3;
        String v8_12;
        String v15_1;
        Object v0_11;
        String v7_18;
        String v15_2;
        String v7_1;
        Object v0_14;
        String v13_1;
        String v3_7;
        String v6_8;
        String v5_1;
        Object v0_15;
        String v6_9;
        String v4_1;
        String v5_20;
        String v7_3;
        Object v0_16;
        String v13_3;
        com.yunke.common.net.entity.WindowWebVariables v1_14;
        String v5_3;
        String v4_3;
        String v8_1;
        String v6_12;
        String v13_5;
        String v12_1;
        String v5_5;
        String v15_9;
        String v4_5;
        Object v0_1;
        String v5_24;
        String v20_1;
        String v8_3;
        com.yunke.common.net.entity.WindowWebVariables v1_1 = v14_1.j;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v14_1.l) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                if (com.yunke.helper.util.g.P()) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取当前好友信息");
                    v6_9 = kotlin.collections.CollectionsKt.toMutableList(kotlin.text.StringsKt.split$default(p33, new String[] {","}), 0, 0, 6, 0));
                    if ((!v6_9.contains("4")) && ((!v6_9.contains("5")) && ((!v6_9.contains("6")) && (!v6_9.contains("7"))))) {
                        v15_1 = p32;
                        v13_1 = p33;
                        v5_9 = this;
                        v0_1 = "";
                        v1_14 = "";
                        v3_1 = "";
                        v4_5 = "";
                        v12_8 = "";
                        if ((!v6_9.contains("1")) && ((!v6_9.contains("2")) && (!v6_9.contains("3")))) {
                            v7_9 = v4_5;
                            v10_3 = v5_9;
                            v20_1 = "";
                            v6_12 = v12_8;
                            v8_9 = v13_1;
                            v9_10 = v15_1;
                            v4_7 = v0_1;
                            v5_20 = v1_14;
                            v0_14 = 0;
                            v14_1.a = v10_3;
                            v14_1.b = v9_10;
                            v14_1.c = v8_9;
                            v14_1.d = v7_9;
                            v14_1.e = v6_12;
                            v14_1.f = v5_20;
                            v14_1.g = v4_7;
                            v14_1.h = v3_1;
                            v14_1.i = v0_14;
                            v14_1.l = 8;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v14_1) != v2_2) {
                                String v22_1;
                                String v11_3 = com.yunke.login.l0.C().userId;
                                if (v11_3 != null) {
                                    v22_1 = v11_3;
                                } else {
                                    v22_1 = v20_1;
                                }
                                String v23_1;
                                String v11_4 = com.yunke.login.l0.C().phone;
                                if (v11_4 != null) {
                                    v23_1 = v11_4;
                                } else {
                                    v23_1 = v20_1;
                                }
                                com.yunke.common.net.entity.WindowWebVariables v1_32 = new com.yunke.common.net.entity.WindowWebVariables(v22_1, v23_1, v3_1, v7_9, v5_20, v4_7, v6_12, "wechat");
                                v14_1.a = v0_14;
                                v14_1.b = v0_14;
                                v14_1.c = v0_14;
                                v14_1.d = v0_14;
                                v14_1.e = v0_14;
                                v14_1.f = v0_14;
                                v14_1.g = v0_14;
                                v14_1.h = v0_14;
                                v14_1.l = 9;
                                if (v10_3.d(v9_10, v8_9, v1_32, v14_1) != v2_2) {
                                    return v20_1;
                                } else {
                                }
                            } else {
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取当前登录信息");
                            v14_1.a = v5_9;
                            v14_1.b = v15_1;
                            v14_1.c = v13_1;
                            v14_1.d = v4_5;
                            v14_1.e = v12_8;
                            v14_1.f = v1_14;
                            v14_1.g = v0_1;
                            v14_1.h = 0;
                            v14_1.i = 0;
                            v14_1.l = 5;
                            String v16_1 = v4_5;
                            int v17_1 = v5_9;
                            v14_0 = 0;
                            v6_16 = v14_1;
                            String v3_14 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v6_16, 2, 0);
                            if (v3_14 != v2_2) {
                                v4_11 = v1_14;
                                v1_1 = v3_14;
                                v5_24 = v12_8;
                                v7_18 = v13_1;
                                v8_12 = v15_1;
                                v13_5 = v17_1;
                                v3_15 = v0_1;
                                v0_15 = v16_1;
                                if (((Boolean) v1_1).booleanValue()) {
                                    v6_16.a = v13_5;
                                    v6_16.b = v8_12;
                                    v6_16.c = v7_18;
                                    v6_16.d = v0_15;
                                    v6_16.e = v5_24;
                                    v6_16.f = v4_11;
                                    v6_16.g = v3_15;
                                    v6_16.l = 6;
                                    v1_1 = com.yunke.helper.script.util.WechatScriptUtil.a.N(v6_16);
                                    if (v1_1 != v2_2) {
                                        v4_12 = v0_15;
                                        v0_16 = v3_15;
                                        v3_17 = v4_11;
                                        String v12_11 = v13_5;
                                        com.yunke.common.net.entity.WindowWebVariables v1_26 = ((String) v1_1);
                                        String v13_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                                        String v15_6 = v13_6.a();
                                        String v9_12 = new StringBuilder();
                                        v9_12.append("当前登录微信号：");
                                        v9_12.append(v1_26);
                                        v15_6.f(v9_12.toString());
                                        v13_6.a().f("准备搜索进入好友聊天内");
                                        v6_16.a = v12_11;
                                        v6_16.b = v8_12;
                                        v6_16.c = v7_18;
                                        v6_16.d = v4_12;
                                        v6_16.e = v5_24;
                                        v6_16.f = v3_17;
                                        v6_16.g = v0_16;
                                        v6_16.h = v1_26;
                                        v6_16.l = 7;
                                        v14_1 = v6_16;
                                        v20_1 = "";
                                        v0_14 = v14_0;
                                        if (com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v4_12, v5_24, "", "", 0, 0, 0, 0, 0, 0, v14_1, 1008, 0) != v2_2) {
                                            v3_1 = v1_26;
                                            v7_9 = v4_12;
                                            v6_12 = v5_24;
                                            v4_7 = v0_16;
                                            v5_20 = v3_17;
                                            v15_9 = v12_11;
                                            v8_9 = v7_18;
                                            v13_9 = v8_12;
                                            v9_10 = v13_9;
                                            v10_3 = v15_9;
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return "返回微信首页失败";
                                }
                            } else {
                            }
                        }
                    } else {
                        v14_1.a = this;
                        v3_7 = p32;
                        v14_1.b = p32;
                        v15_2 = p33;
                        v14_1.c = p33;
                        v14_1.d = v6_9;
                        v14_1.e = "";
                        v14_1.f = "";
                        v14_1.l = 1;
                        v1_1 = com.yunke.helper.script.FriendInfoScript.a.a(v14_1);
                        if (v1_1 != v2_2) {
                            v12_7 = this;
                            v7_3 = v6_9;
                            v5_8 = "";
                            v6_8 = "";
                            if (((Boolean) v1_1).booleanValue()) {
                                v14_1.a = v12_7;
                                v14_1.b = v3_7;
                                v14_1.c = v15_2;
                                v14_1.d = v7_3;
                                v14_1.e = v6_8;
                                v14_1.f = v5_8;
                                v14_1.l = 2;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v14_1) != v2_2) {
                                    v13_3 = v12_7;
                                    v8_3 = v15_2;
                                    v12_3 = v3_7;
                                    v3_1 = v5_8;
                                    v5_5 = v6_8;
                                    com.yunke.common.net.entity.WindowWebVariables v1_20 = b3.e.e();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_20, "getFriendName()");
                                    v6_3 = b3.e.h();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "getFriendWxid()");
                                    String v15_5 = b3.e.g();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_5, "getFriendPhone()");
                                    String v9_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                                    String v10_0 = v9_2.a();
                                    Object v0_3 = new StringBuilder();
                                    String v32_1 = v5_5;
                                    v0_3.append("当前好友备注：");
                                    v0_3.append(v1_20);
                                    v10_0.f(v0_3.toString());
                                    Object v0_5 = v9_2.a();
                                    String v5_13 = new StringBuilder();
                                    v5_13.append("当前好友微信号：");
                                    v5_13.append(v6_3);
                                    v0_5.f(v5_13.toString());
                                    Object v0_6 = v9_2.a();
                                    String v5_17 = new StringBuilder();
                                    v5_17.append("当前好友手机号：");
                                    v5_17.append(v15_5);
                                    v0_6.f(v5_17.toString());
                                    String v5_21 = new StringBuilder();
                                    v5_21.append("-----friendNickName---");
                                    v5_21.append(v1_20);
                                    v5_21.append("---friendWxid--");
                                    v5_21.append(v6_3);
                                    v5_21.append("---friendPhone--");
                                    v5_21.append(v15_5);
                                    com.yunke.util.LogUtils.a.c(v5_21.toString());
                                    if ((v1_20.length() != 0) || (v6_3.length() != 0)) {
                                        if (!v7_3.contains("4")) {
                                            v4_1 = v32_1;
                                            v0_11 = v7_3;
                                            v5_1 = v15_5;
                                            v7_1 = v6_3;
                                            v6_1 = v1_20;
                                            com.yunke.common.net.entity.WindowWebVariables v1_22 = v12_3;
                                            v12_1 = v13_3;
                                            v14_1.a = v12_1;
                                            v14_1.b = v1_22;
                                            v14_1.c = v8_3;
                                            v14_1.d = v0_11;
                                            v14_1.e = v7_1;
                                            v14_1.f = v6_1;
                                            v14_1.g = v5_1;
                                            v14_1.h = v4_1;
                                            v14_1.i = v3_1;
                                            v14_1.l = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v14_1) != v2_2) {
                                                v15_1 = v1_22;
                                                v13_1 = v8_3;
                                                v8_1 = v0_11;
                                                v0_1 = v4_1;
                                                v1_14 = v5_1;
                                                v4_5 = v7_1;
                                                v5_9 = v12_1;
                                                v12_8 = v6_1;
                                                v6_9 = v8_1;
                                            } else {
                                            }
                                        } else {
                                            v14_1.a = v13_3;
                                            v14_1.b = v12_3;
                                            v14_1.c = v8_3;
                                            v14_1.d = v7_3;
                                            v14_1.e = v6_3;
                                            v14_1.f = v1_20;
                                            v14_1.g = v15_5;
                                            v14_1.h = v3_1;
                                            v14_1.l = 3;
                                            Object v0_13 = com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.a.h(0, v1_20, v14_1);
                                            if (v0_13 != v2_2) {
                                                v5_3 = v1_20;
                                                v4_3 = v15_5;
                                                v1_1 = v0_13;
                                                v0_11 = v7_3;
                                                v7_1 = v6_3;
                                                v6_1 = v5_3;
                                                v5_1 = v4_3;
                                                v4_1 = ((String) v1_1);
                                            } else {
                                            }
                                        }
                                    } else {
                                        return "好友信息获取失败";
                                    }
                                } else {
                                }
                            } else {
                                return "到达好友信息界面失败";
                            }
                        } else {
                        }
                    }
                } else {
                    com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                    return "当前系统不适配，请联系管理员";
                }
            case 1:
                String v3_6 = ((String) v14_1.f);
                String v5_7 = ((String) v14_1.e);
                String v6_7 = ((java.util.List) v14_1.d);
                String v7_7 = ((String) v14_1.c);
                String v8_7 = ((String) v14_1.b);
                v12_7 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript) v14_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15_2 = v7_7;
                v7_3 = v6_7;
                v6_8 = v5_7;
                v5_8 = v3_6;
                v3_7 = v8_7;
                break;
            case 2:
                v3_1 = ((String) v14_1.f);
                v5_5 = ((String) v14_1.e);
                String v6_5 = ((java.util.List) v14_1.d);
                String v7_5 = ((String) v14_1.c);
                String v8_5 = ((String) v14_1.b);
                String v12_5 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript) v14_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_3 = v12_5;
                v12_3 = v8_5;
                v8_3 = v7_5;
                v7_3 = v6_5;
                break;
            case 3:
                v3_1 = ((String) v14_1.h);
                v4_3 = ((String) v14_1.g);
                v5_3 = ((String) v14_1.f);
                v6_3 = ((String) v14_1.e);
                v7_3 = ((java.util.List) v14_1.d);
                v8_3 = ((String) v14_1.c);
                v12_3 = ((String) v14_1.b);
                v13_3 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript) v14_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_1 = ((String) v14_1.i);
                v4_1 = ((String) v14_1.h);
                v5_1 = ((String) v14_1.g);
                v6_1 = ((String) v14_1.f);
                v7_1 = ((String) v14_1.e);
                v8_1 = ((java.util.List) v14_1.d);
                v13_1 = ((String) v14_1.c);
                v15_1 = ((String) v14_1.b);
                v12_1 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript) v14_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v3_15 = ((String) v14_1.g);
                v4_11 = ((String) v14_1.f);
                v5_24 = ((String) v14_1.e);
                String v6_22 = ((String) v14_1.d);
                v7_18 = ((String) v14_1.c);
                v8_12 = ((String) v14_1.b);
                v13_5 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript) v14_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v0_15 = v6_22;
                v6_16 = v14_1;
                v14_0 = 0;
                break;
            case 6:
                String v3_21 = ((String) v14_1.g);
                String v4_15 = ((String) v14_1.f);
                v5_24 = ((String) v14_1.e);
                String v6_20 = ((String) v14_1.d);
                v7_18 = ((String) v14_1.c);
                v8_12 = ((String) v14_1.b);
                v13_5 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript) v14_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v0_16 = v3_21;
                v3_17 = v4_15;
                v4_12 = v6_20;
                v6_16 = v14_1;
                v14_0 = 0;
                break;
            case 7:
                v3_1 = ((String) v14_1.h);
                v4_7 = ((String) v14_1.g);
                v5_20 = ((String) v14_1.f);
                v6_12 = ((String) v14_1.e);
                v7_9 = ((String) v14_1.d);
                v8_9 = ((String) v14_1.c);
                v13_9 = ((String) v14_1.b);
                v15_9 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript) v14_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v20_1 = "";
                v0_14 = 0;
                break;
            case 8:
                v3_1 = ((String) v14_1.h);
                v4_7 = ((String) v14_1.g);
                v5_20 = ((String) v14_1.f);
                v6_12 = ((String) v14_1.e);
                v7_9 = ((String) v14_1.d);
                v8_9 = ((String) v14_1.c);
                v9_10 = ((String) v14_1.b);
                v10_3 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript) v14_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v20_1 = "";
                v0_14 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v20_1 = "";
                return v20_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object b(String p13, kotlin.coroutines.Continuation p14)
    {
        Object v0_3;
        if (!(p14 instanceof com.yunke.helper.script.wechat.WechatGetFriendInfoScript$b)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatGetFriendInfoScript$b(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript$b) p14);
            boolean v1_9 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript$b) p14).e;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript$b) p14).e = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatGetFriendInfoScript$b v4 = v0_3;
        boolean v1_3;
        kotlinx.coroutines.MainCoroutineDispatcher v13_8;
        Object v14_21;
        boolean v1_14;
        boolean v1_10;
        Object v14_9 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_9);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取当前好友信息");
                v14_21 = new kotlin.jvm.internal.Ref$ObjectRef();
                v14_21.element = "";
                v4.a = p13;
                v4.b = v14_21;
                v4.e = 1;
                v1_14 = com.yunke.helper.script.FriendInfoScript.a.a(v4);
                if (v1_14 != v0_1) {
                    if (((Boolean) v1_14).booleanValue()) {
                        v4.a = p13;
                        v4.b = v14_21;
                        v4.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                            v1_10 = p13;
                            v13_8 = v14_21;
                            Object v14_25 = b3.e.e();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_25, "getFriendName()");
                            int v3_7 = b3.e.h();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "getFriendWxid()");
                            v13_8.element = v3_7;
                            int v3_8 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                            int v5_5 = v3_8.a();
                            int v6_3 = new StringBuilder();
                            v6_3.append("当前好友备注：");
                            v6_3.append(v14_25);
                            v5_5.f(v6_3.toString());
                            Object v14_2 = v3_8.a();
                            int v3_0 = v13_8.element;
                            int v5_1 = new StringBuilder();
                            v5_1.append("当前好友微信号：");
                            v5_1.append(v3_0);
                            v14_2.f(v5_1.toString());
                            if (((CharSequence) v13_8.element).length() != 0) {
                                Object v14_8 = com.yunke.rpa.api.By.a.R0("发消息").w0(1);
                                v4.a = v1_10;
                                v4.b = v13_8;
                                v4.e = 3;
                                v14_9 = v14_8.l0(2000, v4);
                                if (v14_9 != v0_1) {
                                    boolean v10_1 = v1_10;
                                    boolean v1_2 = ((com.yunke.rpa.uni.UiObject) v14_9);
                                    if (!v1_2) {
                                        v4.a = v10_1;
                                        v4.b = v13_8;
                                        v4.e = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_1) {
                                            v1_3 = v10_1;
                                            com.yunke.rpa.api.By.a.f();
                                            v4.a = v1_3;
                                            v4.b = v13_8;
                                            v4.e = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_1) {
                                                if (!com.yunke.common.net.PrivateDomainAddress.a.f()) {
                                                } else {
                                                    Object v14_19 = kotlinx.coroutines.Dispatchers.getMain();
                                                    int v2_4 = new com.yunke.helper.script.wechat.WechatGetFriendInfoScript$c(v1_3, v13_8, 0);
                                                    v4.a = 0;
                                                    v4.b = 0;
                                                    v4.e = 7;
                                                    if (kotlinx.coroutines.BuildersKt.withContext(v14_19, v2_4, v4) != v0_1) {
                                                    } else {
                                                        return v0_1;
                                                    }
                                                }
                                            } else {
                                                return v0_1;
                                            }
                                        } else {
                                            return v0_1;
                                        }
                                    } else {
                                        v4.a = v10_1;
                                        v4.b = v13_8;
                                        v4.e = 4;
                                        if (com.yunke.rpa.uni.UiObject.w(v1_2, 0, 0, v4, 3, 0) != v0_1) {
                                            v1_3 = v10_1;
                                        } else {
                                            return v0_1;
                                        }
                                    }
                                } else {
                                    return v0_1;
                                }
                            } else {
                                return "好友信息获取失败";
                            }
                        } else {
                            return v0_1;
                        }
                    } else {
                        return "到达好友信息界面失败";
                    }
                } else {
                    return v0_1;
                }
            case 1:
                kotlinx.coroutines.MainCoroutineDispatcher v13_14 = ((kotlin.jvm.internal.Ref$ObjectRef) v4.b);
                boolean v1_13 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_9);
                v14_21 = v13_14;
                p13 = v1_13;
                v1_14 = v14_9;
                break;
            case 2:
                v13_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v4.b);
                v1_10 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_9);
                break;
            case 3:
                v13_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v4.b);
                v1_10 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_9);
                break;
            case 4:
                v13_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v4.b);
                v1_3 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_9);
                break;
            case 5:
                v13_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v4.b);
                v1_3 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_9);
                break;
            case 6:
                v13_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v4.b);
                v1_3 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_9);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v14_9);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "";
    }

    public final Object c(String p25, String p26, kotlin.coroutines.Continuation p27)
    {
        String v2_1;
        if (!(p27 instanceof com.yunke.helper.script.wechat.WechatGetFriendInfoScript$d)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatGetFriendInfoScript$d(this, p27);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript$d) p27);
            String v3_8 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript$d) p27).f;
            if ((v3_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript$d) p27).f = (v3_8 - -2147483648);
            }
        }
        boolean v4_1;
        String v7_9;
        String v3_1;
        com.yunke.helper.script.wechat.WechatGetFriendInfoScript v5_5;
        String v3_6;
        com.yunke.helper.script.wechat.WechatGetFriendInfoScript v5_1;
        Object v1_12;
        com.yunke.helper.script.wechat.WechatGetFriendInfoScript$d v6 = v2_1;
        Object v1_4 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v3_4 = v6.f;
        if (v3_4 == null) {
            kotlin.ResultKt.throwOnFailure(v1_4);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取当前登录信息");
            v6.a = this;
            v1_12 = p25;
            v6.b = p25;
            v3_6 = p26;
            v6.c = p26;
            v6.f = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                v7_9 = this;
                if (com.yunke.helper.action.WechatCurrentActivity.w()) {
                    com.yunke.common.net.entity.WindowWebVariables v13_5 = v3_6;
                    String v14_1 = v7_9;
                    v6.a = v14_1;
                    v6.b = v1_12;
                    v6.c = v13_5;
                    v6.f = 3;
                    String v3_11 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v6, 2, 0);
                    if (v3_11 != v2_2) {
                        v4_1 = v1_12;
                        v1_4 = v3_11;
                        v3_1 = v13_5;
                        v5_1 = v14_1;
                        if (((Boolean) v1_4).booleanValue()) {
                            v6.a = v5_1;
                            v6.b = v4_1;
                            v6.c = v3_1;
                            v6.f = 4;
                            v1_4 = com.yunke.helper.script.util.WechatScriptUtil.a.N(v6);
                            if (v1_4 != v2_2) {
                                String v14_0;
                                Object v1_6 = ((String) v1_4);
                                String v7_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                String v8_1 = new StringBuilder();
                                v8_1.append("当前登录微信号：");
                                v8_1.append(v1_6);
                                v7_1.f(v8_1.toString());
                                String v7_3 = com.yunke.login.l0.C().userId;
                                if (v7_3 != null) {
                                    v14_0 = v7_3;
                                } else {
                                    v14_0 = "";
                                }
                                String v15;
                                String v7_5 = com.yunke.login.l0.C().phone;
                                if (v7_5 != null) {
                                    v15 = v7_5;
                                } else {
                                    v15 = "";
                                }
                                com.yunke.common.net.entity.WindowWebVariables v13_1 = new com.yunke.common.net.entity.WindowWebVariables(v14_0, v15, v1_6, 0, 0, 0, 0, "wechat", 120, 0);
                                v6.a = 0;
                                v6.b = 0;
                                v6.c = 0;
                                v6.f = 5;
                                if (v5_1.d(v4_1, v3_1, v13_1, v6) == v2_2) {
                                    return v2_2;
                                }
                            }
                        } else {
                            return "返回微信首页失败";
                        }
                    }
                } else {
                    com.yunke.util.LogUtils.a.c("---当前不是微信界面，打开微信去获取信息---");
                    String v8_7 = kotlinx.coroutines.Dispatchers.getMain();
                    com.yunke.common.net.entity.WindowWebVariables v13_4 = new com.yunke.helper.script.wechat.WechatGetFriendInfoScript$e(0);
                    v6.a = v7_9;
                    v6.b = v1_12;
                    v6.c = v3_6;
                    v6.f = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v8_7, v13_4, v6) != v2_2) {
                        v5_5 = v1_12;
                        v1_12 = v5_5;
                    }
                }
            }
        } else {
            if (v3_4 == 1) {
                v3_6 = ((String) v6.c);
                String v7_11 = ((String) v6.b);
                String v8_4 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_12 = v7_11;
                v7_9 = v8_4;
            } else {
                if (v3_4 == 2) {
                    v3_6 = ((String) v6.c);
                    v5_5 = ((String) v6.b);
                    v7_9 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript) v6.a);
                    kotlin.ResultKt.throwOnFailure(v1_4);
                } else {
                    if (v3_4 == 3) {
                        v3_1 = ((String) v6.c);
                        v4_1 = ((String) v6.b);
                        v5_1 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript) v6.a);
                        kotlin.ResultKt.throwOnFailure(v1_4);
                    } else {
                        if (v3_4 == 4) {
                            v3_1 = ((String) v6.c);
                            v4_1 = ((String) v6.b);
                            v5_1 = ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript) v6.a);
                            kotlin.ResultKt.throwOnFailure(v1_4);
                        } else {
                            if (v3_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v1_4);
                            }
                        }
                    }
                }
            }
        }
        return "";
    }

    public final Object d(String p4, String p5, com.yunke.common.net.entity.WindowWebVariables p6, kotlin.coroutines.Continuation p7)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.yunke.helper.script.wechat.WechatGetFriendInfoScript$f(p4, p5, p6, 0), p7);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }
}
