package com.yunke.helper.script.wechat;
public final class WechatArticleMassSendFriendsScript {
    public static final com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript a;
    public static final int b;

    static WechatArticleMassSendFriendsScript()
    {
        com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript.a = new com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript();
        return;
    }

    private WechatArticleMassSendFriendsScript()
    {
        return;
    }

    public final Object a(com.yunke.common.net.entity.TaskEntity p18, com.yunke.helper.script.entity.WechatSendFileEntity p19, com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState p20, kotlin.coroutines.Continuation p21)
    {
        com.yunke.helper.script.entity.WechatSendFileEntity v1_2;
        if (!(p21 instanceof com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript$a)) {
            v1_2 = new com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript$a(this, p21);
        } else {
            v1_2 = ((com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript$a) p21);
            com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript v2_2 = ((com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript$a) p21).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript$a) p21).f = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.entity.WechatSendFileEntity v10_0;
        com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState v4_1;
        Object v11_2;
        Object v0_2;
        Object v0_21;
        Object v11_3;
        Object v0_12;
        com.yunke.helper.script.entity.WechatSendFileEntity v10_1;
        com.yunke.helper.script.entity.WechatSendFileEntity v1_1;
        com.yunke.helper.script.entity.WechatSendFileEntity v10_7;
        com.yunke.helper.script.entity.WechatSendFileEntity v10_3;
        Object v11_6;
        Object v0_3 = v1_2.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_3);
                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(p20.j());
                v0_2 = p18;
                v4_1 = p20;
                v10_0 = v1_2;
                v1_1 = p19;
                v10_0.a = v0_2;
                v10_0.b = v1_1;
                v10_0.c = v4_1;
                v10_0.f = 1;
                Object v11_1 = com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.a.i(v0_2, v10_0);
                if (v11_1 != v3_0) {
                    v11_2 = v0_2;
                    v0_3 = v11_1;
                    v10_1 = v1_1;
                    v1_2 = v10_0;
                    Object v0_4 = ((String) v0_3);
                    if (v0_4 == null) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在分享中，请勿操作");
                        Object v0_9 = com.yunke.rpa.api.By.a.q("TextView").n0("转发");
                        v1_2.a = v11_2;
                        v1_2.b = v10_1;
                        v1_2.c = v4_1;
                        v1_2.f = 2;
                        v0_3 = v0_9.l0(5000, v1_2);
                        if (v0_3 != v3_0) {
                            com.yunke.helper.script.entity.WechatSendFileEntity v13_0 = v1_2;
                            com.yunke.helper.script.entity.WechatSendFileEntity v1_3 = v10_1;
                            com.yunke.helper.script.entity.WechatSendFileEntity v10_2 = v11_2;
                            Object v0_10 = ((com.yunke.rpa.uni.UiObject) v0_3);
                            if (v0_10 == null) {
                                v11_3 = v10_2;
                                v10_3 = v1_3;
                                v0_12 = 0;
                                v1_2 = v13_0;
                                if (v0_12 != null) {
                                    v1_2.a = v11_3;
                                    v1_2.b = v10_3;
                                    v1_2.c = v4_1;
                                    v1_2.f = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v1_2) != v3_0) {
                                        Object v0_18 = com.yunke.rpa.api.By.a.q("TextView").n0("多选");
                                        v1_2.a = v11_3;
                                        v1_2.b = v10_3;
                                        v1_2.c = v4_1;
                                        v1_2.f = 5;
                                        v0_3 = v0_18.l0(3000, v1_2);
                                        if (v0_3 != v3_0) {
                                            com.yunke.helper.script.entity.WechatSendFileEntity v13_1 = v1_2;
                                            com.yunke.helper.script.entity.WechatSendFileEntity v1_4 = v10_3;
                                            com.yunke.helper.script.entity.WechatSendFileEntity v10_6 = v11_3;
                                            Object v0_19 = ((com.yunke.rpa.uni.UiObject) v0_3);
                                            if (v0_19 == null) {
                                                v11_6 = v10_6;
                                                v10_7 = v1_4;
                                                v0_21 = 0;
                                                v1_2 = v13_1;
                                                if (v0_21 != null) {
                                                    com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                    v1_2.a = v11_6;
                                                    v1_2.b = v10_7;
                                                    v1_2.c = v4_1;
                                                    v1_2.f = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_2) != v3_0) {
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----md---ffff---1111");
                                                        v1_2.a = v11_6;
                                                        v1_2.b = v10_7;
                                                        v1_2.c = v4_1;
                                                        v1_2.f = 8;
                                                        v0_3 = com.yunke.helper.script.util.WechatScriptUtil.a.p(v1_2);
                                                        if (v0_3 != v3_0) {
                                                            Object v0_29 = ((String) v0_3);
                                                            if (v0_29 == null) {
                                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                v1_2.a = v11_6;
                                                                v1_2.b = v10_7;
                                                                v1_2.c = v4_1;
                                                                v1_2.f = 9;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_2) != v3_0) {
                                                                    v1_2.a = v11_6;
                                                                    v1_2.b = v10_7;
                                                                    v1_2.c = v4_1;
                                                                    v1_2.f = 10;
                                                                    v0_3 = com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil.a.a(v4_1, v10_7, v1_2);
                                                                    if (v0_3 != v3_0) {
                                                                        Object v0_34 = ((String) v0_3);
                                                                        if (v0_34 == null) {
                                                                            com.yunke.util.LogUtils.a.c("---发送完成，一切正常，准备休息然后下一批----");
                                                                            com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil.a.g(v4_1);
                                                                            v1_2.a = v11_6;
                                                                            v1_2.b = v10_7;
                                                                            v1_2.c = v4_1;
                                                                            v1_2.f = 11;
                                                                            if (kotlinx.coroutines.DelayKt.delay(3000, v1_2) != v3_0) {
                                                                                v10_0 = v1_2;
                                                                                v1_1 = v10_7;
                                                                                v0_2 = v11_6;
                                                                                if (!v4_1.m()) {
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            return v0_34;
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                return v0_29;
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    return "多选查找失败";
                                                }
                                            } else {
                                                v13_1.a = v10_6;
                                                v13_1.b = v1_4;
                                                v13_1.c = v4_1;
                                                v13_1.f = 6;
                                                if (com.yunke.rpa.uni.UiObject.B(v0_19, 0, 0, v13_1, 3, 0) != v3_0) {
                                                    v11_6 = v10_6;
                                                    v10_7 = v1_4;
                                                    v1_2 = v13_1;
                                                    v0_21 = kotlin.Unit.INSTANCE;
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
                                v13_0.a = v10_2;
                                v13_0.b = v1_3;
                                v13_0.c = v4_1;
                                v13_0.f = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v0_10, 0, 0, v13_0, 3, 0) != v3_0) {
                                    v11_3 = v10_2;
                                    v10_3 = v1_3;
                                    v1_2 = v13_0;
                                    v0_12 = kotlin.Unit.INSTANCE;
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
                v4_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v10_1 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v11_2 = ((com.yunke.common.net.entity.TaskEntity) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 2:
                v4_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v10_1 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v11_2 = ((com.yunke.common.net.entity.TaskEntity) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 3:
                v4_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v10_3 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v11_3 = ((com.yunke.common.net.entity.TaskEntity) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 4:
                v4_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v10_3 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v11_3 = ((com.yunke.common.net.entity.TaskEntity) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 5:
                v4_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v10_3 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v11_3 = ((com.yunke.common.net.entity.TaskEntity) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 6:
                v4_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v10_7 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v11_6 = ((com.yunke.common.net.entity.TaskEntity) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 7:
                v4_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v10_7 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v11_6 = ((com.yunke.common.net.entity.TaskEntity) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 8:
                v4_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v10_7 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v11_6 = ((com.yunke.common.net.entity.TaskEntity) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 9:
                v4_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v10_7 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v11_6 = ((com.yunke.common.net.entity.TaskEntity) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 10:
                v4_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v10_7 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v11_6 = ((com.yunke.common.net.entity.TaskEntity) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 11:
                v4_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v1_2.c);
                v10_7 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v1_2.b);
                v11_6 = ((com.yunke.common.net.entity.TaskEntity) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object b(com.yunke.common.net.entity.TaskEntity p13, com.yunke.helper.script.entity.WechatSendFileEntity p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript$b)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript$b(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript$b) p15);
            com.yunke.helper.script.util.WechatScriptUtil v1_7 = ((com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript$b) p15).g;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript$b) p15).g = (v1_7 - -2147483648);
            }
        }
        int v6_4;
        com.yunke.helper.script.util.WechatScriptUtil v1_6;
        com.yunke.helper.script.util.WechatScriptUtil v1_2;
        int v5_0;
        Object v13_2;
        com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript$b v4 = v0_3;
        String v15_3 = v4.e;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WechatScriptUtil v1_5 = v4.g;
        if (v1_5 == null) {
            kotlin.ResultKt.throwOnFailure(v15_3);
            if (com.yunke.helper.util.g.P()) {
                v4.a = this;
                v4.b = p13;
                v4.c = p14;
                v4.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                    v1_6 = this;
                    String v15_8 = com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil.a.e(p14);
                    com.yunke.util.LogUtils v7_2 = com.yunke.util.LogUtils.a;
                    v7_2.c("----start---");
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备分享文件，请勿操作");
                    com.yunke.helper.task.m4.e2(p13.getImagePath(), p13.getRemark(), p13.getLinkUrl(), p13.getTitle());
                    v7_2.c("----start---111");
                    v4.a = v1_6;
                    v4.b = p13;
                    v4.c = p14;
                    v4.d = v15_8;
                    v4.g = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                        v6_4 = v1_6;
                        v1_2 = p13;
                        v13_2 = v15_8;
                        v4.a = v6_4;
                        v4.b = v1_2;
                        v4.c = p14;
                        v4.d = v13_2;
                        v4.g = 3;
                        v15_3 = com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.a.k(v4);
                        if (v15_3 != v0_1) {
                            v5_0 = v6_4;
                            String v15_1 = ((String) v15_3);
                            if (v15_1 == null) {
                                v4.a = 0;
                                v4.b = 0;
                                v4.c = 0;
                                v4.d = 0;
                                v4.g = 4;
                                v15_3 = v5_0.a(v1_2, p14, v13_2, v4);
                                if (v15_3 != v0_1) {
                                    String v15_4 = ((String) v15_3);
                                    if (v15_4 == null) {
                                        v15_4 = "";
                                    }
                                    String v14_3 = new StringBuilder();
                                    v14_3.append("---result---");
                                    v14_3.append(v15_4);
                                    com.yunke.util.LogUtils.a.c(v14_3.toString());
                                    v4.a = v15_4;
                                    v4.g = 5;
                                    if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v4, 2, 0) != v0_1) {
                                        return v15_4;
                                    }
                                }
                            } else {
                                return v15_1;
                            }
                        }
                    }
                }
            } else {
                com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                return "当前系统不适配，请联系管理员";
            }
        } else {
            if (v1_5 == 1) {
                p14 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v4.c);
                p13 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_6 = ((com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
            } else {
                if (v1_5 == 2) {
                    v13_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v4.d);
                    p14 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v4.c);
                    v1_2 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                    v6_4 = ((com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v15_3);
                } else {
                    if (v1_5 == 3) {
                        v13_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v4.d);
                        p14 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v4.c);
                        v1_2 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                        v5_0 = ((com.yunke.helper.script.wechat.WechatArticleMassSendFriendsScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v15_3);
                    } else {
                        if (v1_5 == 4) {
                            kotlin.ResultKt.throwOnFailure(v15_3);
                        } else {
                            if (v1_5 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                Object v13_8 = ((String) v4.a);
                                kotlin.ResultKt.throwOnFailure(v15_3);
                                return v13_8;
                            }
                        }
                    }
                }
            }
        }
        return v0_1;
    }
}
