package com.yunke.helper.script.wechat;
public final class WechatFileSendFriendsScript {
    public static final com.yunke.helper.script.wechat.WechatFileSendFriendsScript a;
    public static final int b;

    static WechatFileSendFriendsScript()
    {
        com.yunke.helper.script.wechat.WechatFileSendFriendsScript.a = new com.yunke.helper.script.wechat.WechatFileSendFriendsScript();
        return;
    }

    private WechatFileSendFriendsScript()
    {
        return;
    }

    public final Object a(String p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.wechat.WechatFileSendFriendsScript$a)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatFileSendFriendsScript$a(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$a) p15);
            com.yunke.rpa.api.By v1_4 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$a) p15).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$a) p15).d = (v1_4 - -2147483648);
            }
        }
        String v14_3;
        com.yunke.rpa.uni.UiObject v15_6;
        com.yunke.helper.script.wechat.WechatFileSendFriendsScript$a v6 = v0_3;
        com.yunke.rpa.uni.UiObject v15_1 = v6.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.api.By v1_2 = v6.d;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            com.yunke.rpa.uni.UiObject v15_4 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
            com.yunke.rpa.api.By v1_3 = com.yunke.helper.util.WechatUI.ID_CHAT_LIST;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "ID_CHAT_LIST");
            com.yunke.rpa.uni.UiObject v15_5 = v15_4.V(v1_3);
            v6.a = p14;
            v6.d = 1;
            v15_1 = v15_5.l0(2000, v6);
            if (v15_1 != v0_1) {
                v15_6 = ((com.yunke.rpa.uni.UiObject) v15_1);
                if ((v15_6 != null) && (v15_6.getChildCount() > 0)) {
                    if ((v15_6 != null) && (v15_6.getChildCount() > 0)) {
                        com.yunke.rpa.api.By v1_9 = com.yunke.helper.script.Script.a.n();
                        int v2_5 = v15_6.getChildCount();
                        int v3_4 = new StringBuilder();
                        v3_4.append("--rv.childCount--");
                        v3_4.append(v2_5);
                        com.yunke.util.j.c(v1_9, v3_4.toString());
                        com.yunke.rpa.uni.UiObject v15_12 = v15_6.o((v15_6.getChildCount() - 1));
                        if (v15_12 != null) {
                            com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
                            if (v15_12.N(v1_1.q("TextView").n0(p14)) == null) {
                                v14_3 = 0;
                                if (v14_3 == null) {
                                    return "暂未找到对应文件";
                                }
                            } else {
                                String v14_4 = v15_12.l();
                                int v2_2 = v14_4.centerX();
                                int v3_0 = v14_4.centerY();
                                v6.a = 0;
                                v6.d = 4;
                                if (v1_1.S(v2_2, v3_0, 3000, v6) != v0_1) {
                                    v6.d = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v0_1) {
                                        v14_3 = kotlin.Unit.INSTANCE;
                                    } else {
                                        return v0_1;
                                    }
                                }
                            }
                        }
                    } else {
                        return "当前为空或无数据";
                    }
                } else {
                    com.yunke.rpa.api.By.a.F0();
                    v6.a = p14;
                    v6.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v0_1) {
                        com.yunke.rpa.uni.UiObject v15_10 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                        com.yunke.rpa.api.By v1_6 = com.yunke.helper.util.WechatUI.ID_CHAT_LIST;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "ID_CHAT_LIST");
                        com.yunke.rpa.uni.UiObject v15_11 = v15_10.V(v1_6);
                        v6.a = p14;
                        v6.d = 3;
                        v15_1 = v15_11.l0(2000, v6);
                        if (v15_1 != v0_1) {
                            v15_6 = ((com.yunke.rpa.uni.UiObject) v15_1);
                        }
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                p14 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
            } else {
                if (v1_2 == 2) {
                    p14 = ((String) v6.a);
                    kotlin.ResultKt.throwOnFailure(v15_1);
                } else {
                    if (v1_2 == 3) {
                        p14 = ((String) v6.a);
                        kotlin.ResultKt.throwOnFailure(v15_1);
                    } else {
                        if (v1_2 == 4) {
                            kotlin.ResultKt.throwOnFailure(v15_1);
                        } else {
                            if (v1_2 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v15_1);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object b(com.yunke.helper.script.entity.WechatSendFileEntity p17, com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState p18, kotlin.coroutines.Continuation p19)
    {
        Object v1_2;
        com.yunke.helper.script.wechat.WechatFileSendFriendsScript v2_0;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatFileSendFriendsScript$b)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.wechat.WechatFileSendFriendsScript$b(this, p19);
        } else {
            v1_2 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$b) p19);
            com.yunke.helper.script.wechat.WechatFileSendFriendsScript v2_2 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$b) p19).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$b) p19).f = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.wechat.WechatFileSendFriendsScript v9_0;
        Object v0_2;
        Object v8_8;
        com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState v4_1;
        com.yunke.helper.script.wechat.WechatFileSendFriendsScript v9_1;
        com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState v4_2;
        Object v8_5;
        Object v1_1;
        Object v0_18;
        Object v8_2;
        Object v0_10;
        Object v0_3 = v1_2.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_3);
                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(p18.j());
                v0_2 = p17;
                v4_1 = v1_2;
                v9_0 = v2_0;
                v1_1 = p18;
                Object v8_0 = v0_2.getFileName();
                v4_1.a = v9_0;
                v4_1.b = v0_2;
                v4_1.c = v1_1;
                v4_1.f = 1;
                Object v8_1 = v9_0.a(v8_0, v4_1);
                if (v8_1 != v3_0) {
                    v8_2 = v0_2;
                    v0_3 = v8_1;
                    v4_2 = v1_1;
                    v1_2 = v4_1;
                    Object v0_4 = ((String) v0_3);
                    if (v0_4 == null) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在分享中，请勿操作");
                        Object v0_9 = com.yunke.rpa.api.By.a.q("TextView").n0("转发");
                        v1_2.a = v9_0;
                        v1_2.b = v8_2;
                        v1_2.c = v4_2;
                        v1_2.f = 2;
                        v0_3 = v0_9.l0(5000, v1_2);
                        if (v0_3 != v3_0) {
                            Object v11_0 = v1_2;
                            Object v1_3 = v8_2;
                            com.yunke.helper.script.wechat.WechatFileSendFriendsScript v14_0 = v9_0;
                            Object v8_4 = ((com.yunke.rpa.uni.UiObject) v0_3);
                            if (v8_4 == null) {
                                v8_5 = v1_3;
                                v0_10 = 0;
                                v1_2 = v11_0;
                                v9_1 = v14_0;
                                if (v0_10 != null) {
                                    v1_2.a = v9_1;
                                    v1_2.b = v8_5;
                                    v1_2.c = v4_2;
                                    v1_2.f = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v1_2) != v3_0) {
                                        Object v0_17 = com.yunke.rpa.api.By.a.q("TextView").n0("多选");
                                        v1_2.a = v9_1;
                                        v1_2.b = v8_5;
                                        v1_2.c = v4_2;
                                        v1_2.f = 5;
                                        v0_3 = v0_17.l0(3000, v1_2);
                                        if (v0_3 != v3_0) {
                                            Object v11_1 = v1_2;
                                            Object v1_4 = v8_5;
                                            com.yunke.helper.script.wechat.WechatFileSendFriendsScript v14_1 = v9_1;
                                            Object v8_7 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                            if (v8_7 == null) {
                                                v8_8 = v1_4;
                                                v0_18 = 0;
                                                v1_2 = v11_1;
                                                v9_0 = v14_1;
                                                if (v0_18 != null) {
                                                    com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                    v1_2.a = v9_0;
                                                    v1_2.b = v8_8;
                                                    v1_2.c = v4_2;
                                                    v1_2.f = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_2) != v3_0) {
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----md---ffff---1111");
                                                        v1_2.a = v9_0;
                                                        v1_2.b = v8_8;
                                                        v1_2.c = v4_2;
                                                        v1_2.f = 8;
                                                        v0_3 = com.yunke.helper.script.util.WechatScriptUtil.a.p(v1_2);
                                                        if (v0_3 != v3_0) {
                                                            Object v0_27 = ((String) v0_3);
                                                            if (v0_27 == null) {
                                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                v1_2.a = v9_0;
                                                                v1_2.b = v8_8;
                                                                v1_2.c = v4_2;
                                                                v1_2.f = 9;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_2) != v3_0) {
                                                                    v1_2.a = v9_0;
                                                                    v1_2.b = v8_8;
                                                                    v1_2.c = v4_2;
                                                                    v1_2.f = 10;
                                                                    v0_3 = com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil.a.a(v4_2, v8_8, v1_2);
                                                                    if (v0_3 != v3_0) {
                                                                        Object v0_32 = ((String) v0_3);
                                                                        if (v0_32 == null) {
                                                                            com.yunke.util.LogUtils.a.c("---发送完成，一切正常，准备休息然后下一批----");
                                                                            com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil.a.g(v4_2);
                                                                            long v10_17 = ((long) (v8_8.getTime() * 1000));
                                                                            v1_2.a = v9_0;
                                                                            v1_2.b = v8_8;
                                                                            v1_2.c = v4_2;
                                                                            v1_2.f = 11;
                                                                            if (kotlinx.coroutines.DelayKt.delay(v10_17, v1_2) != v3_0) {
                                                                                v4_1 = v1_2;
                                                                                v1_1 = v4_2;
                                                                                v0_2 = v8_8;
                                                                                if (!v1_1.m()) {
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            return v0_32;
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                return v0_27;
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    return "多选查找失败";
                                                }
                                            } else {
                                                v11_1.a = v14_1;
                                                v11_1.b = v1_4;
                                                v11_1.c = v4_2;
                                                v11_1.f = 6;
                                                if (com.yunke.rpa.uni.UiObject.B(v8_7, 0, 0, v11_1, 3, 0) != v3_0) {
                                                    v8_8 = v1_4;
                                                    v1_2 = v11_1;
                                                    v9_0 = v14_1;
                                                    v0_18 = kotlin.Unit.INSTANCE;
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return "转发按钮查找失败";
                                }
                            } else {
                                v11_0.a = v14_0;
                                v11_0.b = v1_3;
                                v11_0.c = v4_2;
                                v11_0.f = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v8_4, 0, 0, v11_0, 3, 0) != v3_0) {
                                    v8_5 = v1_3;
                                    v1_2 = v11_0;
                                    v9_1 = v14_0;
                                    v0_10 = kotlin.Unit.INSTANCE;
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        return v0_4;
                    }
                } else {
                }
            case 1:
                v4_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v8_2 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v9_0 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 2:
                v4_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v8_2 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v9_0 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 3:
                v4_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v8_5 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v9_1 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 4:
                v4_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v8_5 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v9_1 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 5:
                v4_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v8_5 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v9_1 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 6:
                v4_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v8_8 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v9_0 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 7:
                v4_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v8_8 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v9_0 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 8:
                v4_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v8_8 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v9_0 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 9:
                v4_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v8_8 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v9_0 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 10:
                v4_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v8_8 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v9_0 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 11:
                v4_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v8_8 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v9_0 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object c(kotlin.coroutines.Continuation p17)
    {
        String v1_1;
        if (!(p17 instanceof com.yunke.helper.script.wechat.WechatFileSendFriendsScript$c)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatFileSendFriendsScript$c(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$c) p17);
            com.yunke.helper.script.wechat.WechatFileSendFriendsScript v2_2 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$c) p17).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$c) p17).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatFileSendFriendsScript$c v6 = v1_1;
        Object v3_28;
        Object v3_12;
        String v0_6;
        Object v3_13;
        Object v3_4;
        int v7_0;
        Object v3_18;
        String v0_2 = v6.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v6.d = 1;
                v0_2 = com.yunke.helper.script.util.WechatScriptUtil.a.M(4, "android.widget.EditText", "搜索", v6);
                if (v0_2 != v1_2) {
                    if (((Boolean) v0_2).booleanValue()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在查找文件传输助手");
                        String v0_13 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                        v6.d = 2;
                        v0_2 = v0_13.l0(100, v6);
                        if (v0_2 != v1_2) {
                            v3_28 = ((com.yunke.rpa.uni.UiObject) v0_2);
                            if (v3_28 != null) {
                                v6.a = v3_28;
                                v6.d = 3;
                                v0_6 = 0;
                                if (com.yunke.rpa.uni.UiObject.B(v3_28, 0, 0, v6, 3, 0) != v1_2) {
                                    v6.a = v0_6;
                                    v6.d = 4;
                                    if (v3_28.N0("文件传输助手", v6) != v1_2) {
                                        v6.d = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                            v6.d = 6;
                                            v3_4 = com.yunke.helper.script.util.WechatScriptUtil.a.r0("文件传输助手", v6);
                                            if (v3_4 != v1_2) {
                                                Object v3_5 = ((com.yunke.rpa.uni.UiObject) v3_4);
                                                if (v3_5 == null) {
                                                    v7_0 = v0_6;
                                                    if (v7_0 != 0) {
                                                        v6.d = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                            Object v3_11 = com.yunke.rpa.api.By.a.R0("发送").m("Button");
                                                            v6.d = 9;
                                                            v3_12 = v3_11.l0(3000, v6);
                                                            if (v3_12 != v1_2) {
                                                                v3_13 = ((com.yunke.rpa.uni.UiObject) v3_12);
                                                                if (v3_13 == null) {
                                                                    return "发送按钮查找失败";
                                                                } else {
                                                                    v6.a = v3_13;
                                                                    v6.d = 10;
                                                                    if (kotlinx.coroutines.DelayKt.delay(300, v6) != v1_2) {
                                                                        v6.a = v0_6;
                                                                        v6.d = 11;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_13, 0, 0, v6, 3, 0) != v1_2) {
                                                                            Object v3_17 = com.yunke.rpa.api.By.a.R0("留在微信").m("Button");
                                                                            v6.d = 12;
                                                                            v3_18 = v3_17.l0(3000, v6);
                                                                            if (v3_18 != v1_2) {
                                                                                Object v3_19 = ((com.yunke.rpa.uni.UiObject) v3_18);
                                                                                if (v3_19 == null) {
                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("文件传输助手发送成功，准备分享");
                                                                                    v6.d = 14;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v1_2) {
                                                                                        return v0_6;
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    v6.d = 13;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_19, 0, 0, v6, 3, 0) != v1_2) {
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
                                                        return "查找文件传输助手失败";
                                                    }
                                                } else {
                                                    v6.d = 7;
                                                    if (com.yunke.rpa.uni.UiObject.B(v3_5, 0, 0, v6, 3, 0) != v1_2) {
                                                        v7_0 = kotlin.Unit.INSTANCE;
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
                                return "查找输入框失败";
                            }
                        } else {
                        }
                    } else {
                        return "查找输入框失败";
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 3:
                v3_28 = ((com.yunke.rpa.uni.UiObject) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_6 = 0;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_6 = 0;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_6 = 0;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v3_4 = v0_2;
                v0_6 = 0;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_6 = 0;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_6 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v3_12 = v0_2;
                v0_6 = 0;
                break;
            case 10:
                v3_13 = ((com.yunke.rpa.uni.UiObject) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_6 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_6 = 0;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v3_18 = v0_2;
                v0_6 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_6 = 0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_6 = 0;
                return v0_6;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    public final Object d(com.yunke.helper.script.entity.WechatSendFileEntity p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.common.net.entity.AppTaskHistoryModel v0_9;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatFileSendFriendsScript$d)) {
            v0_9 = new com.yunke.helper.script.wechat.WechatFileSendFriendsScript$d(this, p12);
        } else {
            v0_9 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$d) p12);
            com.yunke.helper.script.entity.WechatSendFileEntity v1_12 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$d) p12).f;
            if ((v1_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$d) p12).f = (v1_12 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatFileSendFriendsScript$d v4 = v0_9;
        com.yunke.helper.script.entity.WechatSendFileEntity v1_6;
        com.yunke.helper.script.entity.WechatSendFileEntity v1_17;
        com.yunke.common.net.entity.AppTaskHistoryModel v0_2;
        String v11_2;
        int v3_2;
        String v11_1;
        com.yunke.helper.script.entity.WechatSendFileEntity v1_1;
        String v12_4 = v4.d;
        com.yunke.common.net.entity.AppTaskHistoryModel v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_4);
                if (com.yunke.helper.util.g.P()) {
                    v4.a = this;
                    v4.b = p11;
                    v4.f = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                        v1_17 = this;
                        String v12_15 = com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil.a.e(p11);
                        int v3_11 = com.yunke.helper.script.Script.a.n();
                        int v5_8 = com.yunke.util.GsonUtils.a.d(v12_15.o());
                        int v6_4 = new StringBuilder();
                        v6_4.append("---屏蔽的人--");
                        v6_4.append(v5_8);
                        com.yunke.util.j.c(v3_11, v6_4.toString());
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备分享文件，请勿操作");
                        int v3_0 = kotlinx.coroutines.Dispatchers.getMain();
                        int v5_2 = new com.yunke.helper.script.wechat.WechatFileSendFriendsScript$e(p11, 0);
                        v4.a = v1_17;
                        v4.b = p11;
                        v4.c = v12_15;
                        v4.f = 2;
                        if (kotlinx.coroutines.BuildersKt.withContext(v3_0, v5_2, v4) != v0_1) {
                            v3_2 = v1_17;
                            v1_1 = p11;
                            v11_1 = v12_15;
                            v4.a = v3_2;
                            v4.b = v1_1;
                            v4.c = v11_1;
                            v4.f = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                v4.a = v3_2;
                                v4.b = v1_1;
                                v4.c = v11_1;
                                v4.f = 4;
                                v12_4 = v3_2.c(v4);
                                if (v12_4 != v0_1) {
                                    String v12_5 = ((String) v12_4);
                                    if (v12_5 == null) {
                                        v4.a = v3_2;
                                        v4.b = v1_1;
                                        v4.c = v11_1;
                                        v4.f = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(3000, v4) != v0_1) {
                                            v4.a = v1_1;
                                            v4.b = v11_1;
                                            v4.c = 0;
                                            v4.f = 6;
                                            v12_4 = v3_2.b(v1_1, v11_1, v4);
                                            if (v12_4 != v0_1) {
                                                com.yunke.helper.script.entity.WechatSendFileEntity v9_0 = v1_1;
                                                String v12_8 = ((String) v12_4);
                                                if (v12_8 == null) {
                                                    v12_8 = "";
                                                }
                                                int v2_1 = new StringBuilder();
                                                v2_1.append("---result---");
                                                v2_1.append(v12_8);
                                                com.yunke.util.LogUtils.a.c(v2_1.toString());
                                                v4.a = v9_0;
                                                v4.b = v11_1;
                                                v4.c = v12_8;
                                                v4.f = 7;
                                                if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v4, 2, 0) != v0_1) {
                                                    v0_2 = v11_1;
                                                    v11_2 = v12_8;
                                                    v1_6 = v9_0;
                                                    String v12_10 = new com.yunke.common.net.entity.AppTaskHistoryModel();
                                                    v12_10.setType("10");
                                                    v12_10.setCount(v0_2.o().size());
                                                    com.yunke.common.net.entity.AppTaskHistoryModel v0_6 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
                                                    v0_6.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getWechatPlatform());
                                                    v0_6.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
                                                    v0_6.setStatus(1);
                                                    int v2_10 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
                                                    v2_10.setType(5);
                                                    v2_10.setContent(v1_6.getFileName());
                                                    v0_6.setContents(kotlin.collections.CollectionsKt.listOf(v2_10));
                                                    v12_10.setInfo(v0_6);
                                                    com.yunke.helper.task.TaskId.putStatsCountModel(v12_10);
                                                    return v11_2;
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        return v12_5;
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
                p11 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v4.b);
                v1_17 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 2:
                v11_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v4.c);
                v1_1 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v4.b);
                v3_2 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 3:
                v11_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v4.c);
                v1_1 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v4.b);
                v3_2 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 4:
                v11_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v4.c);
                v1_1 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v4.b);
                v3_2 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 5:
                v11_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v4.c);
                v1_1 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v4.b);
                v3_2 = ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 6:
                v11_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v4.b);
                v1_1 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                break;
            case 7:
                v11_2 = ((String) v4.c);
                v0_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v4.b);
                v1_6 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_4);
                v12_10 = new com.yunke.common.net.entity.AppTaskHistoryModel();
                v12_10.setType("10");
                v12_10.setCount(v0_2.o().size());
                v0_6 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
                v0_6.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getWechatPlatform());
                v0_6.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
                v0_6.setStatus(1);
                v2_10 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
                v2_10.setType(5);
                v2_10.setContent(v1_6.getFileName());
                v0_6.setContents(kotlin.collections.CollectionsKt.listOf(v2_10));
                v12_10.setInfo(v0_6);
                com.yunke.helper.task.TaskId.putStatsCountModel(v12_10);
                return v11_2;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }
}
