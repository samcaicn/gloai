package com.yunke.helper.script.notification;
public final class WechatSendSmallRoutineManager {
    public static final int $stable = 0;
    public static final com.yunke.helper.script.notification.WechatSendSmallRoutineManager INSTANCE = None;
    private static final String TAG = "WechatSendSmallRoutineManager";
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState bottomState;

    static WechatSendSmallRoutineManager()
    {
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager.INSTANCE = new com.yunke.helper.script.notification.WechatSendSmallRoutineManager();
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager.bottomState = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager.$stable = 8;
        return;
    }

    private WechatSendSmallRoutineManager()
    {
        return;
    }

    public static final synthetic Object access$scrollType(com.yunke.helper.script.notification.WechatSendSmallRoutineManager p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.scrollType(p1, p2);
    }

    public static synthetic Object inputSmallRoutineToFilePage$default(com.yunke.helper.script.notification.WechatSendSmallRoutineManager p0, String p1, int p2, String p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.inputSmallRoutineToFilePage(p1, p2, p3, p4);
    }

    public static synthetic Object inputSmallRoutineToFilePageStart$default(com.yunke.helper.script.notification.WechatSendSmallRoutineManager p0, String p1, int p2, String p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.inputSmallRoutineToFilePageStart(p1, p2, p3, p4);
    }

    private final Object scrollType(com.yunke.rpa.uni.UiObject p3, kotlin.coroutines.Continuation p4)
    {
        return com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.y(p3, com.yunke.helper.script.notification.WechatSendSmallRoutineManager.bottomState, p4);
    }

    public static synthetic Object sendAllXcxSend$default(com.yunke.helper.script.notification.WechatSendSmallRoutineManager p6, java.util.List p7, int p8, String p9, com.yunke.common.net.entity.FriendVerificationTemplateModel p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        return p6.sendAllXcxSend(p7, p8, p9, p10, p11);
    }

    public final Object closedDialog(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineManager$closedDialog$1)) {
            v0_4 = new com.yunke.helper.script.notification.WechatSendSmallRoutineManager$closedDialog$1(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$closedDialog$1) p15);
            com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$closedDialog$1) p15).label;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$closedDialog$1) p15).label = (v1_7 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager$closedDialog$1 v4 = v0_4;
        Object v15_4 = v4.result;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_4);
                com.yunke.util.j.a("WechatSendSmallRoutineManager", "尝试关闭对话框");
                Object v15_17 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("允许").w0(1);
                v4.label = 1;
                v15_4 = v15_17.l0(1000, v4);
                if (v15_4 != v0_2) {
                    com.yunke.rpa.uni.UiObject v1_9 = ((com.yunke.rpa.uni.UiObject) v15_4);
                    if (v1_9 == null) {
                        Object v15_26 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("拒绝").w0(1);
                        v4.label = 4;
                        v15_4 = v15_26.l0(1000, v4);
                        if (v15_4 != v0_2) {
                            com.yunke.rpa.uni.UiObject v1_13 = ((com.yunke.rpa.uni.UiObject) v15_4);
                            if (v1_13 == null) {
                                Object v15_3 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("同意").w0(1);
                                v4.label = 7;
                                v15_4 = v15_3.l0(1000, v4);
                                if (v15_4 != v0_2) {
                                    com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                    if (v1_4 == null) {
                                    } else {
                                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "找到同意按钮，点击");
                                        v4.label = 8;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 3, 0) != v0_2) {
                                            v4.label = 9;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_2) {
                                            } else {
                                                return v0_2;
                                            }
                                        } else {
                                            return v0_2;
                                        }
                                    }
                                } else {
                                    return v0_2;
                                }
                            } else {
                                com.yunke.util.j.a("WechatSendSmallRoutineManager", "找到拒绝按钮，点击");
                                v4.label = 5;
                                if (com.yunke.rpa.uni.UiObject.B(v1_13, 0, 0, v4, 3, 0) != v0_2) {
                                    v4.label = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_2) {
                                    } else {
                                        return v0_2;
                                    }
                                } else {
                                    return v0_2;
                                }
                            }
                        } else {
                            return v0_2;
                        }
                    } else {
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "找到允许按钮，点击");
                        v4.label = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 3, 0) != v0_2) {
                            v4.label = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_2) {
                            } else {
                                return v0_2;
                            }
                        } else {
                            return v0_2;
                        }
                    }
                } else {
                    return v0_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object findFriend(String p18, kotlin.coroutines.Continuation p19)
    {
        String v3_1;
        Object v1_0 = p18;
        if (!(p19 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineManager$findFriend$1)) {
            v3_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineManager$findFriend$1(this, p19);
        } else {
            v3_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$findFriend$1) p19);
            Object v4_14 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$findFriend$1) p19).label;
            if ((v4_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$findFriend$1) p19).label = (v4_14 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager$findFriend$1 v7 = v3_1;
        Object v2_9;
        Object v1_6;
        Object v4_3;
        int v13_0;
        Object v1_5;
        Object v2_7 = v7.result;
        String v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_7);
                Object v2_27 = new StringBuilder();
                v2_27.append("开始查找好友: ");
                v2_27.append(p18);
                com.yunke.util.j.a("WechatSendSmallRoutineManager", v2_27.toString());
                Object v2_31 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                v7.L$0 = this;
                v7.L$1 = p18;
                v7.label = 1;
                v2_7 = v2_31.l0(2000, v7);
                if (v2_7 != v3_2) {
                    v4_3 = this;
                    Object v2_32 = ((com.yunke.rpa.uni.UiObject) v2_7);
                    if (v2_32 != null) {
                        int v6_14 = new StringBuilder();
                        v6_14.append("输入好友名称: ");
                        v6_14.append(v1_0);
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", v6_14.toString());
                        v7.L$0 = v4_3;
                        v7.L$1 = v1_0;
                        v7.label = 2;
                        if (v2_32.N0(v1_0, v7) != v3_2) {
                            v7.L$0 = v4_3;
                            v7.L$1 = v1_0;
                            v7.label = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2500, v7) != v3_2) {
                                Object v2_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v1_0).w0(1);
                                v7.L$0 = v4_3;
                                v7.L$1 = v1_0;
                                v7.label = 4;
                                v2_7 = v2_6.l0(2000, v7);
                                if (v2_7 != v3_2) {
                                    Object v2_8 = ((com.yunke.rpa.uni.UiObject) v2_7);
                                    if (v2_8 == null) {
                                        v13_0 = "WechatSendSmallRoutineManager";
                                        v2_9 = 0;
                                        if (v2_9 != null) {
                                            Object v1_4 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").w0(1);
                                            v7.L$0 = v4_3;
                                            v7.L$1 = 0;
                                            v7.label = 7;
                                            v2_7 = v1_4.l0(2000, v7);
                                            if (v2_7 != v3_2) {
                                                v1_5 = v4_3;
                                                Object v4_6 = ((com.yunke.rpa.uni.UiObject) v2_7);
                                                if (v4_6 == null) {
                                                    v1_6 = 0;
                                                    if (v1_6 != null) {
                                                        Object v1_12 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").v("关闭").w0(1);
                                                        v7.L$0 = 0;
                                                        v7.label = 10;
                                                        v2_7 = v1_12.l0(2000, v7);
                                                        if (v2_7 != v3_2) {
                                                            Object v4_8 = ((com.yunke.rpa.uni.UiObject) v2_7);
                                                            if (v4_8 == null) {
                                                            } else {
                                                                com.yunke.util.j.a(v13_0, "找到关闭按钮，关闭小程序");
                                                                v7.label = 11;
                                                                if (com.yunke.rpa.uni.UiObject.B(v4_8, 0, 0, v7, 3, 0) != v3_2) {
                                                                } else {
                                                                    return v3_2;
                                                                }
                                                            }
                                                        } else {
                                                            return v3_2;
                                                        }
                                                    } else {
                                                        com.yunke.util.j.a(v13_0, "没找到发送按钮");
                                                        return "没找到发送";
                                                    }
                                                } else {
                                                    com.yunke.util.j.a(v13_0, "找到发送按钮，执行发送");
                                                    v7.L$0 = v1_5;
                                                    v7.label = 8;
                                                    if (com.yunke.rpa.uni.UiObject.B(v4_6, 0, 0, v7, 3, 0) != v3_2) {
                                                        v7.L$0 = v1_5;
                                                        v7.label = 9;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v3_2) {
                                                            v1_6 = kotlin.Unit.INSTANCE;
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
                                            Object v2_24 = new StringBuilder();
                                            v2_24.append("没找到好友: ");
                                            v2_24.append(v1_0);
                                            com.yunke.util.j.a(v13_0, v2_24.toString());
                                            return "没找到好友";
                                        }
                                    } else {
                                        int v6_5 = new StringBuilder();
                                        v6_5.append("找到好友: ");
                                        v6_5.append(v1_0);
                                        v6_5.append("，点击选择");
                                        com.yunke.util.j.a("WechatSendSmallRoutineManager", v6_5.toString());
                                        v7.L$0 = v4_3;
                                        v7.L$1 = v1_0;
                                        v7.label = 5;
                                        v13_0 = "WechatSendSmallRoutineManager";
                                        if (com.yunke.rpa.uni.UiObject.B(v2_8, 0, 0, v7, 3, 0) != v3_2) {
                                            v7.L$0 = v4_3;
                                            v7.L$1 = v1_0;
                                            v7.label = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v3_2) {
                                                v2_9 = kotlin.Unit.INSTANCE;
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
                                return v3_2;
                            }
                        } else {
                            return v3_2;
                        }
                    } else {
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "没找到搜索输入框");
                        return "没找到输入框";
                    }
                } else {
                    return v3_2;
                }
            case 1:
                v1_0 = ((String) v7.L$1);
                v4_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_7);
                break;
            case 2:
                v1_0 = ((String) v7.L$1);
                v4_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_7);
                break;
            case 3:
                v1_0 = ((String) v7.L$1);
                v4_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_7);
                break;
            case 4:
                v1_0 = ((String) v7.L$1);
                v4_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_7);
                break;
            case 5:
                v1_0 = ((String) v7.L$1);
                v4_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_7);
                v13_0 = "WechatSendSmallRoutineManager";
                break;
            case 6:
                v1_0 = ((String) v7.L$1);
                v4_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_7);
                v13_0 = "WechatSendSmallRoutineManager";
                break;
            case 7:
                v1_5 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_7);
                v13_0 = "WechatSendSmallRoutineManager";
                break;
            case 8:
                v1_5 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_7);
                v13_0 = "WechatSendSmallRoutineManager";
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v2_7);
                v13_0 = "WechatSendSmallRoutineManager";
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v2_7);
                v13_0 = "WechatSendSmallRoutineManager";
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v2_7);
                v13_0 = "WechatSendSmallRoutineManager";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.a(v13_0, "小程序分享成功");
        return "";
    }

    public final Object fromFilePageToFriend(String p12, String p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager$fromFilePageToFriend$1 v0_2;
        if (!(p14 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineManager$fromFilePageToFriend$1)) {
            v0_2 = new com.yunke.helper.script.notification.WechatSendSmallRoutineManager$fromFilePageToFriend$1(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$fromFilePageToFriend$1) p14);
            Object v1_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$fromFilePageToFriend$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$fromFilePageToFriend$1) p14).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v2_4;
        int v12_1;
        String v3_1;
        com.yunke.rpa.uni.UiObject v2_1;
        int v13_1;
        int v4_1;
        int v13_6;
        int v12_11;
        int v14_17;
        int v14_19;
        int v14_10 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v2_2 = v0_2.label;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v14_10);
            int v14_15 = new StringBuilder();
            v14_15.append("开始从文件传输助手分享给好友: ");
            v14_15.append(p13);
            com.yunke.util.j.a("WechatSendSmallRoutineManager", v14_15.toString());
            v0_2.L$0 = this;
            v0_2.L$1 = p12;
            v0_2.L$2 = p13;
            v0_2.label = 1;
            v14_10 = this.getUrlView(p12, v0_2);
            if (v14_10 != v1_1) {
                v2_4 = this;
                v14_17 = ((kotlin.Pair) v14_10);
                if (v14_17 != 0) {
                    v12_11 = p13;
                    v4_1 = v2_4;
                    if (v14_17 != 0) {
                        v2_1 = ((com.yunke.rpa.uni.UiObject) v14_17.component1());
                        v14_17.component2();
                        v13_1 = (v2_1.l().left + ((v2_1.l().right - v2_1.l().left) / 2));
                        int v14_7 = ((com.blankj.utilcode.util.g1.d() / 5) * 3);
                        if (v13_1 > v14_7) {
                            v13_1 = v14_7;
                        }
                        int v14_11 = (v2_1.l().top + ((v2_1.l().bottom - v2_1.l().top) / 3));
                        v0_2.L$0 = v4_1;
                        v0_2.L$1 = v12_11;
                        v0_2.L$2 = v2_1;
                        v0_2.I$0 = v13_1;
                        v0_2.I$1 = v14_11;
                        v0_2.label = 4;
                        if (com.yunke.rpa.api.By.a.P(v13_1, v14_11, v0_2) != v1_1) {
                            v3_1 = v12_11;
                            v12_1 = v14_11;
                            int v14_13 = new StringBuilder();
                            v14_13.append("点击小程序链接，坐标: x=");
                            v14_13.append(v13_1);
                            v14_13.append(", y=");
                            v14_13.append(v12_1);
                            com.yunke.util.j.a("WechatSendSmallRoutineManager", v14_13.toString());
                            int v12_5 = ((float) v13_1);
                            v0_2.L$0 = 0;
                            v0_2.L$1 = 0;
                            v0_2.L$2 = 0;
                            v0_2.label = 5;
                            int v12_6 = v4_1.shareSmallRoutine(v3_1, v2_1, v12_5, v0_2);
                            if (v12_6 != v1_1) {
                                return v12_6;
                            }
                        }
                    } else {
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "未找到小程序URL视图");
                        return "没找到小程序url";
                    }
                } else {
                    v0_2.L$0 = v2_4;
                    v0_2.L$1 = p12;
                    v0_2.L$2 = p13;
                    v0_2.label = 2;
                    if (v2_4.inputEditView(p12, v0_2) != v1_1) {
                        v14_19 = p12;
                        v12_11 = p13;
                        v13_6 = v2_4;
                        v0_2.L$0 = v13_6;
                        v0_2.L$1 = v12_11;
                        v0_2.L$2 = 0;
                        v0_2.label = 3;
                        v14_10 = v13_6.getUrlView(v14_19, v0_2);
                        if (v14_10 != v1_1) {
                            v14_17 = ((kotlin.Pair) v14_10);
                            v4_1 = v13_6;
                        }
                    }
                }
            }
        } else {
            if (v2_2 == 1) {
                p13 = ((String) v0_2.L$2);
                p12 = ((String) v0_2.L$1);
                v2_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v14_10);
            } else {
                if (v2_2 == 2) {
                    v12_11 = ((String) v0_2.L$2);
                    int v13_5 = ((String) v0_2.L$1);
                    v2_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v14_10);
                    v14_19 = v13_5;
                } else {
                    if (v2_2 == 3) {
                        v12_11 = ((String) v0_2.L$1);
                        v13_6 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v0_2.L$0);
                        kotlin.ResultKt.throwOnFailure(v14_10);
                    } else {
                        if (v2_2 == 4) {
                            v12_1 = v0_2.I$1;
                            v13_1 = v0_2.I$0;
                            v2_1 = ((com.yunke.rpa.uni.UiObject) v0_2.L$2);
                            v3_1 = ((String) v0_2.L$1);
                            v4_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v0_2.L$0);
                            kotlin.ResultKt.throwOnFailure(v14_10);
                        } else {
                            if (v2_2 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v14_10);
                                return v14_10;
                            }
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object getNonXcxContentList(java.util.List p4, kotlin.coroutines.Continuation p5)
    {
        if ((p4 != null) && (!p4.isEmpty())) {
            java.util.ArrayList v5_2 = new java.util.ArrayList();
            java.util.Iterator v4_2 = p4.iterator();
            while (v4_2.hasNext()) {
                Object v0_0 = v4_2.next();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.ContentModel) v0_0).getType(), "11")) {
                    v5_2.add(v0_0);
                }
            }
            return v5_2;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final Object getUrlView(String p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager$getUrlView$1 v0_2;
        if (!(p15 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineManager$getUrlView$1)) {
            v0_2 = new com.yunke.helper.script.notification.WechatSendSmallRoutineManager$getUrlView$1(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$getUrlView$1) p15);
            Object v1_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$getUrlView$1) p15).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$getUrlView$1) p15).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager v2_2;
        Object v15_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.notification.WechatSendSmallRoutineManager.bottomState);
            Object v15_5 = com.yunke.rpa.api.By.a;
            v15_5.P0(1000);
            Object v15_7 = v15_5.q("androidx.recyclerview.widget.RecyclerView").w0(1);
            v0_2.L$0 = this;
            v0_2.L$1 = p14;
            v0_2.label = 1;
            v15_1 = v15_7.l0(2000, v0_2);
            if (v15_1 != v1_1) {
                v2_2 = this;
                if (((com.yunke.rpa.uni.UiObject) v15_1) != null) {
                    Object v15_12 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                    v0_2.L$0 = v2_2;
                    v0_2.L$1 = p14;
                    v0_2.label = 3;
                    v15_1 = v15_12.l0(2000, v0_2);
                    if (v15_1 != v1_1) {
                        Object v15_13 = ((com.yunke.rpa.uni.UiObject) v15_1);
                        if (v15_13 != null) {
                            int v3_2 = v15_13.p();
                            int v4 = 0;
                            while (v4 < v3_2) {
                                com.yunke.rpa.uni.UiObject v5_2 = v15_13.o(v4);
                                if (v5_2 != null) {
                                    com.yunke.rpa.uni.UiObject v5_3 = v5_2.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(p14).w0(1));
                                    if (v5_3 != null) {
                                        return new kotlin.Pair(v5_3, 0);
                                    }
                                } else {
                                    if (v4 == (v3_2 - 1)) {
                                        v0_2.L$0 = 0;
                                        v0_2.L$1 = 0;
                                        v0_2.label = 4;
                                        v15_1 = v2_2.scrollType(v15_13, v0_2);
                                        if (v15_1 != v1_1) {
                                            ((Boolean) v15_1).booleanValue();
                                            return 0;
                                        } else {
                                            return v1_1;
                                        }
                                    }
                                }
                                v4++;
                            }
                            return 0;
                        } else {
                            return 0;
                        }
                    }
                } else {
                    v0_2.L$0 = v2_2;
                    v0_2.L$1 = p14;
                    v0_2.label = 2;
                    if (v2_2.inputEditView(p14, v0_2) != v1_1) {
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p14 = ((String) v0_2.L$1);
                v2_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v15_1);
            } else {
                if (v2_0 == 2) {
                    p14 = ((String) v0_2.L$1);
                    v2_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v15_1);
                } else {
                    if (v2_0 == 3) {
                        p14 = ((String) v0_2.L$1);
                        v2_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v0_2.L$0);
                        kotlin.ResultKt.throwOnFailure(v15_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v15_1);
                        }
                    }
                }
            }
        }
        ((Boolean) v15_1).booleanValue();
        return 0;
    }

    public final Object getXcxSendList(java.util.List p5, kotlin.coroutines.Continuation p6)
    {
        if ((p5 != null) && (!p5.isEmpty())) {
            java.util.ArrayList v6_2 = new java.util.ArrayList();
            java.util.Iterator v5_2 = p5.iterator();
            while (v5_2.hasNext()) {
                Object v0_0 = v5_2.next();
                boolean v1_1 = ((com.yunke.common.net.entity.ContentModel) v0_0);
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getType(), "11")) && (!android.text.TextUtils.isEmpty(v1_1.getContent()))) {
                    v6_2.add(v0_0);
                }
            }
            return v6_2;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final Object getXcxSendListFromAuto(java.util.List p10, kotlin.coroutines.Continuation p11)
    {
        if ((p10 != 0) && (!p10.isEmpty())) {
            java.util.ArrayList v11_2 = new java.util.ArrayList();
            java.util.ArrayList v0_1 = new java.util.ArrayList();
            int v10_5 = p10.iterator();
            while (v10_5.hasNext()) {
                int v1_2 = v10_5.next();
                com.yunke.common.net.entity.ContentModel v2_3 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v1_2);
                if (v2_3.getType() == 11) {
                    com.yunke.common.net.entity.ContentModel v2_4 = v2_3.getContent();
                    if ((v2_4 != null) && (v2_4.length() != 0)) {
                        v0_1.add(v1_2);
                    }
                }
            }
            if (!v0_1.isEmpty()) {
                int v10_2 = v0_1.size();
                int v1_1 = 0;
                while (v1_1 < v10_2) {
                    com.yunke.common.net.entity.ContentModel v2_1 = new com.yunke.common.net.entity.ContentModel(0, 0, 0, 0, 15, 0);
                    v2_1.setType(String.valueOf(((com.yunke.common.net.entity.AutoReplyMsgsEntity) v0_1.get(v1_1)).getType()));
                    String v3_7 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v0_1.get(v1_1)).getContent();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "filteredList[index].content");
                    v2_1.setContent(v3_7);
                    v11_2.add(v2_1);
                    v1_1++;
                }
                return v11_2;
            } else {
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final Object inputEditView(String p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputEditView$1)) {
            v0_3 = new com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputEditView$1(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputEditView$1) p11);
            int v1_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputEditView$1) p11).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputEditView$1) p11).label = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputEditView$1 v4 = v0_3;
        Object v11_2 = v4.result;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_2);
                Object v11_5 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                v4.L$0 = p10;
                v4.label = 1;
                v11_2 = v11_5.l0(2000, v4);
                if (v11_2 != v0_1) {
                    Object v11_6 = ((com.yunke.rpa.uni.UiObject) v11_2);
                    if (v11_6 != null) {
                        int v1_5 = new StringBuilder();
                        v1_5.append("找到输入框，输入URL: ");
                        v1_5.append(p10);
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", v1_5.toString());
                        v4.L$0 = 0;
                        v4.label = 2;
                        if (v11_6.N0(p10, v4) != v0_1) {
                            v4.label = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2500, v4) != v0_1) {
                                Object v10_16 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").w0(1);
                                v4.label = 4;
                                v11_2 = v10_16.l0(2000, v4);
                                if (v11_2 != v0_1) {
                                    int v1_10 = ((com.yunke.rpa.uni.UiObject) v11_2);
                                    if (v1_10 != 0) {
                                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "找到发送按钮，准备发送");
                                        if ((!v1_10.isClickable()) || (!v1_10.isEnabled())) {
                                            v4.label = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v4, 3, 0) != v0_1) {
                                                v4.label = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                    return "";
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            v1_10.s();
                                        }
                                    } else {
                                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "没找到发送按钮");
                                        return "没找到发送";
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "没找到输入框");
                        return "没找到输入框";
                    }
                } else {
                }
            case 1:
                p10 = ((String) v4.L$0);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v11_2);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object inputSmallRoutineToFilePage(String p8, int p9, String p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePage$1 v0_2;
        if (!(p11 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePage$1)) {
            v0_2 = new com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePage$1(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePage$1) p11);
            Object v1_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePage$1) p11).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePage$1) p11).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager v2_4;
        Object v11_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_2);
            Object v11_4 = new StringBuilder();
            v11_4.append("开始分享小程序，URL: ");
            v11_4.append(p8);
            v11_4.append(", 发送给: ");
            v11_4.append(p10);
            v11_4.append(", index: ");
            v11_4.append(p9);
            com.yunke.util.j.a("WechatSendSmallRoutineManager", v11_4.toString());
            if ((!android.text.TextUtils.isEmpty(p8)) && (!android.text.TextUtils.isEmpty(p10))) {
                v0_2.L$0 = this;
                v0_2.L$1 = p8;
                v0_2.L$2 = p10;
                v0_2.I$0 = p9;
                v0_2.label = 1;
                v11_2 = this.inputSmallRoutineToFilePageStart(p8, p9, p10, v0_2);
                if (v11_2 != v1_1) {
                    v2_4 = this;
                    Object v11_9 = ((String) v11_2);
                    if (android.text.TextUtils.isEmpty(v11_9)) {
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", "分享小程序成功");
                        return v11_9;
                    } else {
                        StringBuilder v4_3 = new StringBuilder();
                        v4_3.append("第一次尝试失败，错误信息: ");
                        v4_3.append(v11_9);
                        v4_3.append("，进行重试");
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", v4_3.toString());
                        v0_2.L$0 = 0;
                        v0_2.L$1 = 0;
                        v0_2.L$2 = 0;
                        v0_2.label = 2;
                        v11_2 = v2_4.inputSmallRoutineToFilePageStart(p8, p9, p10, v0_2);
                        if (v11_2 == v1_1) {
                            return v1_1;
                        }
                    }
                }
            } else {
                StringBuilder v9_5 = new StringBuilder();
                v9_5.append("参数为空，url: ");
                v9_5.append(p8);
                v9_5.append(", sendName: ");
                v9_5.append(p10);
                com.yunke.util.j.a("WechatSendSmallRoutineManager", v9_5.toString());
                return "没有分享名称";
            }
        } else {
            if (v2_0 == 1) {
                p9 = v0_2.I$0;
                p10 = ((String) v0_2.L$2);
                p8 = ((String) v0_2.L$1);
                v2_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v11_2);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v11_2);
                }
            }
        }
        String v8_4;
        Object v11_1 = ((String) v11_2);
        if (!android.text.TextUtils.isEmpty(v11_1)) {
            v8_4 = v11_1;
        } else {
            v8_4 = "成功";
        }
        StringBuilder v9_3 = new StringBuilder();
        v9_3.append("重试结果: ");
        v9_3.append(v8_4);
        com.yunke.util.j.a("WechatSendSmallRoutineManager", v9_3.toString());
        return v11_1;
    }

    public final Object inputSmallRoutineToFilePageStart(String p26, int p27, String p28, kotlin.coroutines.Continuation p29)
    {
        Object v3_1;
        IllegalStateException v1_0 = p26;
        if (!(p29 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePageStart$1)) {
            v3_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePageStart$1(this, p29);
        } else {
            v3_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePageStart$1) p29);
            com.yunke.rpa.uni.UiObject v4_17 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePageStart$1) p29).label;
            if ((v4_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePageStart$1) p29).label = (v4_17 - -2147483648);
            }
        }
        IllegalStateException v1_1;
        int v5_5;
        Object v0_1;
        int v12_1;
        com.yunke.rpa.uni.UiObject v4_14;
        int v5_1;
        String v2_15;
        IllegalStateException v1_6;
        com.yunke.rpa.uni.UiObject v4_1;
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePageStart$1 v7_0 = v3_1;
        String v2_0 = v7_0.result;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v4_11 = v7_0.label;
        if (v4_11 == null) {
            kotlin.ResultKt.throwOnFailure(v2_0);
            String v2_13 = new StringBuilder();
            v2_13.append("开始执行分享流程，URL: ");
            v2_13.append(p26);
            com.yunke.util.j.a("WechatSendSmallRoutineManager", v2_13.toString());
            v7_0.L$0 = this;
            v7_0.L$1 = p26;
            v2_15 = p28;
            v7_0.L$2 = p28;
            v7_0.I$0 = p27;
            v7_0.label = 1;
            v4_14 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, p27, 0, v7_0, 2, 0);
            if (v4_14 != v3_2) {
                v5_5 = this;
                v12_1 = p27;
                if (((Boolean) v4_14).booleanValue()) {
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", "成功进入主界面");
                    v7_0.L$0 = v5_5;
                    v7_0.L$1 = v1_0;
                    v7_0.L$2 = v2_15;
                    v7_0.label = 2;
                    com.yunke.helper.script.notification.WechatSendSmallRoutineManager$inputSmallRoutineToFilePageStart$1 v15_1 = v7_0;
                    com.yunke.helper.script.notification.WechatSendSmallRoutineManager v22 = v5_5;
                    v0_1 = "WechatSendSmallRoutineManager";
                    com.yunke.rpa.uni.UiObject v4_0 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, "", "", "文件传输助手", "", 0, 0, 0, v12_1, 0, 0, v15_1, 880, 0);
                    v7_0 = v15_1;
                    if (v4_0 != v3_2) {
                        v4_1 = v1_0;
                        v1_1 = v2_15;
                        v2_0 = v4_0;
                        v5_1 = v22;
                        if (!((Boolean) v2_0).booleanValue()) {
                            com.yunke.util.j.a(v0_1, "搜索文件传输助手失败");
                            return "搜索失败";
                        } else {
                            com.yunke.util.j.a(v0_1, "成功搜索到文件传输助手");
                            v7_0.L$0 = 0;
                            v7_0.L$1 = 0;
                            v7_0.L$2 = 0;
                            v7_0.label = 3;
                            v2_0 = v5_1.fromFilePageToFriend(v4_1, v1_1, v7_0);
                            if (v2_0 != v3_2) {
                                v1_6 = ((String) v2_0);
                                String v2_8 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").v("关闭").w0(1);
                                v7_0.L$0 = v1_6;
                                v7_0.label = 4;
                                v2_0 = v2_8.l0(2000, v7_0);
                                if (v2_0 != v3_2) {
                                    com.yunke.rpa.uni.UiObject v4_10 = ((com.yunke.rpa.uni.UiObject) v2_0);
                                    if (v4_10 != null) {
                                        com.yunke.util.j.a(v0_1, "找到关闭按钮，执行关闭");
                                        v7_0.L$0 = v1_6;
                                        v7_0.label = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v4_10, 0, 0, v7_0, 3, 0) == v3_2) {
                                            return v3_2;
                                        }
                                    }
                                    return v1_6;
                                }
                            }
                        }
                    }
                } else {
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", "未找到主界面");
                    return "未找到主界面";
                }
            }
        } else {
            if (v4_11 == 1) {
                IllegalStateException v1_12 = v7_0.I$0;
                com.yunke.rpa.uni.UiObject v4_16 = ((String) v7_0.L$2);
                int v5_7 = ((String) v7_0.L$1);
                int v6_5 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12_1 = v1_12;
                v1_0 = v5_7;
                v5_5 = v6_5;
                v4_14 = v2_0;
                v2_15 = v4_16;
            } else {
                if (v4_11 == 2) {
                    v1_1 = ((String) v7_0.L$2);
                    v4_1 = ((String) v7_0.L$1);
                    v5_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7_0.L$0);
                    kotlin.ResultKt.throwOnFailure(v2_0);
                    v0_1 = "WechatSendSmallRoutineManager";
                } else {
                    if (v4_11 == 3) {
                        kotlin.ResultKt.throwOnFailure(v2_0);
                        v0_1 = "WechatSendSmallRoutineManager";
                    } else {
                        if (v4_11 == 4) {
                            v1_6 = ((String) v7_0.L$0);
                            kotlin.ResultKt.throwOnFailure(v2_0);
                            v0_1 = "WechatSendSmallRoutineManager";
                        } else {
                            if (v4_11 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                IllegalStateException v1_11 = ((String) v7_0.L$0);
                                kotlin.ResultKt.throwOnFailure(v2_0);
                                return v1_11;
                            }
                        }
                    }
                }
            }
        }
        return v3_2;
    }

    public final Object sendAllXcxSend(java.util.List p18, int p19, String p20, com.yunke.common.net.entity.FriendVerificationTemplateModel p21, kotlin.coroutines.Continuation p22)
    {
        kotlin.Pair v1_1;
        String v2_0;
        if (!(p22 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineManager$sendAllXcxSend$1)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineManager$sendAllXcxSend$1(this, p22);
        } else {
            v1_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$sendAllXcxSend$1) p22);
            String v2_10 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$sendAllXcxSend$1) p22).label;
            if ((v2_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$sendAllXcxSend$1) p22).label = (v2_10 - -2147483648);
                v2_0 = this;
            }
        }
        java.util.Iterator v11_2;
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager v5_0;
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager v15_1;
        int v9_0;
        int v9_1;
        int v12_2;
        int v12_3;
        String v0_2;
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager v13_2;
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager v13_3;
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager v10_2;
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager v10_3;
        int v4_0;
        com.yunke.common.net.entity.ContentModel v14_1;
        java.util.List v6_0;
        int v4_2;
        kotlin.Pair v1_2;
        String v2_7;
        int v8_0;
        com.yunke.common.net.entity.ContentModel v14_5;
        int v8_1;
        String v0_7 = v1_1.result;
        int v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v1_1.label;
        java.util.List v6_1 = 1;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_7);
            if (!android.text.TextUtils.isEmpty(p20)) {
                v4_0 = p20;
                if (!p18.isEmpty()) {
                    v9_0 = 0;
                    v13_2 = v2_0;
                    v10_2 = new java.util.ArrayList();
                    v11_2 = p18.iterator();
                    v12_2 = 0;
                    v5_0 = new java.util.ArrayList();
                    v8_0 = v1_1;
                    v0_2 = p18;
                    v1_2 = p19;
                    if (!v11_2.hasNext()) {
                        String v0_4 = new StringBuilder();
                        v0_4.append("批量发送完成，成功: ");
                        v0_4.append(v12_2);
                        v0_4.append(", 失败: ");
                        v0_4.append(v9_0);
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", v0_4.toString());
                        String v0_6 = "";
                        if ((v9_0 != 0) && (v12_2 == 0)) {
                            v0_6 = "全部发送失败";
                        }
                        return new kotlin.Pair(v0_6, v5_0);
                    } else {
                        com.yunke.common.net.entity.ContentModel v14_4 = ((com.yunke.common.net.entity.ContentModel) v11_2.next());
                        com.yunke.helper.script.notification.WechatSendSmallRoutineManager v15_3 = ((v12_2 + v9_0) + v6_1);
                        java.util.List v6_2 = v0_2.size();
                        String v2_3 = new StringBuilder();
                        java.util.List v16 = v3_0;
                        v2_3.append("发送第 ");
                        v2_3.append(v15_3);
                        v2_3.append("/");
                        v2_3.append(v6_2);
                        v2_3.append(" 个小程序");
                        com.yunke.util.j.a("WechatSendSmallRoutineManager", v2_3.toString());
                        String v2_5 = v14_4.getContent();
                        v8_0.L$0 = v13_2;
                        v8_0.L$1 = v0_2;
                        v8_0.L$2 = v4_0;
                        v8_0.L$3 = v5_0;
                        v8_0.L$4 = v10_2;
                        v8_0.L$5 = v11_2;
                        v8_0.L$6 = v14_4;
                        v8_0.I$0 = v1_2;
                        v8_0.I$1 = v12_2;
                        v8_0.I$2 = v9_0;
                        v8_0.label = 1;
                        String v2_6 = v13_2.inputSmallRoutineToFilePage(v2_5, v1_2, v4_0, v8_0);
                        v6_0 = v16;
                        if (v2_6 != v6_0) {
                            v2_7 = v0_2;
                            v0_7 = v2_6;
                            v9_1 = v1_2;
                            v1_1 = v8_0;
                            v8_1 = v12_2;
                            v12_3 = v10_2;
                            v10_3 = v14_4;
                            v14_5 = v4_0;
                            v4_2 = v9_0;
                            v15_1 = v13_2;
                            v13_3 = v5_0;
                            String v0_8 = ((String) v0_7);
                            if (!android.text.TextUtils.isEmpty(v0_8)) {
                                v4_2++;
                                v12_3.add(v10_3.getContent());
                                com.yunke.helper.script.notification.WechatSendSmallRoutineManager v5_4 = v10_3.getContent();
                                com.yunke.helper.script.notification.WechatSendSmallRoutineManager v10_5 = new StringBuilder();
                                v10_5.append("小程序发送失败: ");
                                v10_5.append(v5_4);
                                v10_5.append(", 错误: ");
                                v10_5.append(v0_8);
                                com.yunke.util.j.a("WechatSendSmallRoutineManager", v10_5.toString());
                            } else {
                                v8_1++;
                                v13_3.add(v10_3);
                                String v0_10 = v10_3.getContent();
                                com.yunke.helper.script.notification.WechatSendSmallRoutineManager v5_6 = new StringBuilder();
                                v5_6.append("小程序发送成功: ");
                                v5_6.append(v0_10);
                                com.yunke.util.j.a("WechatSendSmallRoutineManager", v5_6.toString());
                            }
                            v1_1.L$0 = v15_1;
                            v1_1.L$1 = v2_7;
                            v1_1.L$2 = v14_5;
                            v1_1.L$3 = v13_3;
                            v1_1.L$4 = v12_3;
                            v1_1.L$5 = v11_2;
                            v1_1.L$6 = 0;
                            v1_1.I$0 = v9_1;
                            v1_1.I$1 = v8_1;
                            v1_1.I$2 = v4_2;
                            v1_1.label = 2;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v6_0) {
                                v10_2 = v12_3;
                                v12_2 = v8_1;
                                v8_0 = v1_1;
                                v1_2 = v9_1;
                                v9_0 = v4_2;
                                v4_0 = v14_5;
                                v14_1 = v2_7;
                                v5_0 = v13_3;
                                v13_2 = v15_1;
                                v3_0 = v6_0;
                                v0_2 = v14_1;
                                v6_1 = 1;
                            }
                        }
                    }
                } else {
                    com.yunke.util.j.a("WechatSendSmallRoutineManager", "没有需要发送的小程序");
                    return new kotlin.Pair("没有需要发送的小程序", kotlin.collections.CollectionsKt.emptyList());
                }
            } else {
                String v0_20 = new StringBuilder();
                v0_20.append("参数为空, sendName: ");
                v0_20.append(p20);
                com.yunke.util.j.a("WechatSendSmallRoutineManager", v0_20.toString());
                return new kotlin.Pair("没有分享名称", kotlin.collections.CollectionsKt.emptyList());
            }
        } else {
            if (v4_1 == 1) {
                v4_2 = v1_1.I$2;
                v8_1 = v1_1.I$1;
                v9_1 = v1_1.I$0;
                v10_3 = ((com.yunke.common.net.entity.ContentModel) v1_1.L$6);
                v11_2 = ((java.util.Iterator) v1_1.L$5);
                v12_3 = ((java.util.List) v1_1.L$4);
                v13_3 = ((java.util.List) v1_1.L$3);
                v14_5 = ((String) v1_1.L$2);
                com.yunke.helper.script.notification.WechatSendSmallRoutineManager v15_7 = ((java.util.List) v1_1.L$1);
                com.yunke.helper.script.notification.WechatSendSmallRoutineManager v5_11 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v1_1.L$0);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v6_0 = v3_0;
                v2_7 = v15_7;
                v15_1 = v5_11;
            } else {
                if (v4_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    int v4_5 = v1_1.I$2;
                    int v8_3 = v1_1.I$1;
                    int v9_2 = v1_1.I$0;
                    com.yunke.helper.script.notification.WechatSendSmallRoutineManager v10_1 = ((java.util.Iterator) v1_1.L$5);
                    java.util.Iterator v11_1 = ((java.util.List) v1_1.L$4);
                    int v12_1 = ((java.util.List) v1_1.L$3);
                    com.yunke.helper.script.notification.WechatSendSmallRoutineManager v13_1 = ((String) v1_1.L$2);
                    v14_1 = ((java.util.List) v1_1.L$1);
                    v15_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v1_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_7);
                    v11_2 = v10_1;
                    v10_2 = v11_1;
                    v6_0 = v3_0;
                    v5_0 = v12_1;
                    v12_2 = v8_3;
                    v8_0 = v1_1;
                    v1_2 = v9_2;
                    v9_0 = v4_5;
                    v4_0 = v13_1;
                }
            }
        }
        return v6_0;
    }

    public final Object shareSmallRoutine(String p23, com.yunke.rpa.uni.UiObject p24, float p25, kotlin.coroutines.Continuation p26)
    {
        Object v3_1;
        String v1_0 = p23;
        if (!(p26 instanceof com.yunke.helper.script.notification.WechatSendSmallRoutineManager$shareSmallRoutine$1)) {
            v3_1 = new com.yunke.helper.script.notification.WechatSendSmallRoutineManager$shareSmallRoutine$1(this, p26);
        } else {
            v3_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$shareSmallRoutine$1) p26);
            String v4_49 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$shareSmallRoutine$1) p26).label;
            if ((v4_49 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager$shareSmallRoutine$1) p26).label = (v4_49 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatSendSmallRoutineManager$shareSmallRoutine$1 v7 = v3_1;
        String v4_12;
        String v2_0;
        String v1_20;
        String v1_2;
        long v13_1;
        String v2_37;
        int v9_1;
        int v5_33;
        String v10_0;
        String v4_34;
        String v2_2;
        String v4_35;
        String v1_23;
        String v1_5;
        String v10_1;
        long v13_4;
        String v4_18;
        long v13_5;
        String v10_3;
        String v4_1;
        String v10_4;
        int v5_1;
        String v10_5;
        String v1_9;
        String v4_3;
        int v5_21;
        String v4_40;
        int v5_3;
        int v5_40;
        String v2_8;
        int v11_1;
        String v2_27;
        String v1_11;
        String v1_12;
        String v4_43;
        int v5_6;
        String v4_7;
        int v12_0;
        int v5_26;
        String v1_15;
        int v5_9;
        String v4_28;
        String v4_10;
        int v20_0;
        String v2_33;
        int v5_11;
        String v2_1 = v7.result;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v6_1 = "WechatSendSmallRoutineManager";
        switch (v7.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_1);
                String v2_5 = new StringBuilder();
                v2_5.append("开始分享小程序给: ");
                v2_5.append(p23);
                com.yunke.util.j.a("WechatSendSmallRoutineManager", v2_5.toString());
                v7.L$0 = this;
                v7.L$1 = p23;
                v2_2 = p24;
                v7.L$2 = p24;
                v4_18 = p25;
                v7.F$0 = p25;
                v7.label = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                    v5_9 = this;
                    int v9_11 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("允许").w0(1);
                    v7.L$0 = v5_9;
                    v7.L$1 = v1_0;
                    v7.L$2 = v2_2;
                    v7.F$0 = v4_18;
                    v7.label = 2;
                    v10_1 = "允许";
                    int v9_12 = v9_11.l0(5000, v7);
                    if (v9_12 != v3_2) {
                        v5_6 = v1_0;
                        v1_12 = v4_18;
                        v4_12 = v2_2;
                        v2_1 = v9_12;
                        v9_1 = v5_9;
                        String v2_7 = ((com.yunke.rpa.uni.UiObject) v2_1);
                        if (v2_7 == null) {
                            v20_0 = "WechatSendSmallRoutineManager";
                            long v13 = 2000;
                            v2_8 = v5_6;
                            v5_11 = 0;
                            if (v5_11 != 0) {
                                v12_0 = v20_0;
                                v1_2 = v2_8;
                                v4_1 = v9_1;
                                v10_0 = "更多";
                                String v2_26 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").v("更多").w0(1);
                                v7.L$0 = v4_1;
                                v7.L$1 = v1_2;
                                v7.L$2 = 0;
                                v7.label = 10;
                                v2_1 = v2_26.l0(5000, v7);
                                if (v2_1 != v3_2) {
                                    long v13_12 = v4_1;
                                    String v4_33 = ((com.yunke.rpa.uni.UiObject) v2_1);
                                    if (v4_33 == null) {
                                        v2_27 = v1_2;
                                        v1_20 = v13_12;
                                        v5_26 = 0;
                                        if (v5_26 != 0) {
                                            v4_35 = v1_20;
                                            v1_15 = v2_27;
                                            String v2_43 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("转发给朋友").w0(1);
                                            v7.L$0 = v4_35;
                                            v7.L$1 = v1_15;
                                            v7.L$2 = 0;
                                            v7.label = 17;
                                            v2_1 = v2_43.l0(5000, v7);
                                            if (v2_1 != v3_2) {
                                                v10_5 = v4_35;
                                                String v4_46 = ((com.yunke.rpa.uni.UiObject) v2_1);
                                                if (v4_46 == null) {
                                                    v5_40 = 0;
                                                    if (v5_40 != 0) {
                                                        v7.L$0 = 0;
                                                        v7.L$1 = 0;
                                                        v7.label = 20;
                                                        String v1_26 = v10_5.findFriend(v1_15, v7);
                                                        if (v1_26 != v3_2) {
                                                            return v1_26;
                                                        } else {
                                                        }
                                                    } else {
                                                        com.yunke.util.j.a(v12_0, "没找到转发给朋友选项");
                                                        return "没找到转发给朋友";
                                                    }
                                                } else {
                                                    com.yunke.util.j.a(v12_0, "找到转发给朋友，点击");
                                                    v7.L$0 = v10_5;
                                                    v7.L$1 = v1_15;
                                                    v7.label = 18;
                                                    if (com.yunke.rpa.uni.UiObject.B(v4_46, 0, 0, v7, 3, 0) != v3_2) {
                                                        v4_28 = v10_5;
                                                        v7.L$0 = v4_28;
                                                        v7.L$1 = v1_15;
                                                        v7.label = 19;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                                            v5_40 = kotlin.Unit.INSTANCE;
                                                            v10_5 = v4_28;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.util.j.a(v12_0, "第一次未找到更多按钮，尝试关闭对话框后重试");
                                            v7.L$0 = v1_20;
                                            v7.L$1 = v2_27;
                                            v7.L$2 = v1_20;
                                            v7.label = 13;
                                            if (v1_20.closedDialog(v7) != v3_2) {
                                                v4_40 = v2_27;
                                                v2_33 = v1_20;
                                                int v5_31 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").v(v10_0).w0(1);
                                                v7.L$0 = v2_33;
                                                v7.L$1 = v4_40;
                                                v7.L$2 = v1_20;
                                                v7.label = 14;
                                                int v5_32 = v5_31.l0(5000, v7);
                                                if (v5_32 != v3_2) {
                                                    v11_1 = v2_33;
                                                    v2_1 = v5_32;
                                                    v10_4 = v4_40;
                                                    String v4_42 = ((com.yunke.rpa.uni.UiObject) v2_1);
                                                    if (v4_42 == null) {
                                                        v5_33 = 0;
                                                        if (v5_33 != 0) {
                                                            v1_15 = v10_4;
                                                            v4_35 = v11_1;
                                                        } else {
                                                            com.yunke.util.j.a(v12_0, "没找到更多按钮");
                                                            return "没找到更多";
                                                        }
                                                    } else {
                                                        com.yunke.util.j.a(v12_0, "第二次找到更多按钮，点击");
                                                        v7.L$0 = v11_1;
                                                        v7.L$1 = v10_4;
                                                        v7.L$2 = v1_20;
                                                        v7.label = 15;
                                                        if (com.yunke.rpa.uni.UiObject.B(v4_42, 0, 0, v7, 3, 0) != v3_2) {
                                                            v2_37 = v1_20;
                                                            v1_23 = v10_4;
                                                            v4_43 = v11_1;
                                                            v7.L$0 = v4_43;
                                                            v7.L$1 = v1_23;
                                                            v7.L$2 = v2_37;
                                                            v7.label = 16;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                                                v5_33 = kotlin.Unit.INSTANCE;
                                                                v10_4 = v1_23;
                                                                v11_1 = v4_43;
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        com.yunke.util.j.a(v12_0, "找到更多按钮，点击");
                                        v7.L$0 = v13_12;
                                        v7.L$1 = v1_2;
                                        v7.label = 11;
                                        if (com.yunke.rpa.uni.UiObject.B(v4_33, 0, 0, v7, 3, 0) != v3_2) {
                                            v4_34 = v13_12;
                                            v7.L$0 = v4_34;
                                            v7.L$1 = v1_2;
                                            v7.label = 12;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                                v5_26 = kotlin.Unit.INSTANCE;
                                                v2_27 = v1_2;
                                                v1_20 = v4_34;
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                v6_1 = v20_0;
                                com.yunke.util.j.a(v6_1, "没找到允许按钮");
                                String v4_24 = (v4_12.l().top + ((v4_12.l().bottom - v4_12.l().top) / 2));
                                int v8_8 = ((int) v1_12);
                                v7.L$0 = v9_1;
                                v7.L$1 = v2_8;
                                v7.L$2 = v9_1;
                                v7.F$0 = v1_12;
                                v7.I$0 = v4_24;
                                v7.label = 5;
                                if (com.yunke.rpa.api.By.a.P(v8_8, v4_24, v7) != v3_2) {
                                    v4_10 = v1_12;
                                    v1_11 = v4_24;
                                    v5_1 = v2_8;
                                    v13_4 = v9_1;
                                    String v2_14 = new StringBuilder();
                                    v2_14.append("找到已存在的小程序链接，直接点击");
                                    v2_14.append(v4_10);
                                    v2_14.append("---");
                                    v2_14.append(v1_11);
                                    com.yunke.util.j.a(v6_1, v2_14.toString());
                                    v7.L$0 = v9_1;
                                    v7.L$1 = v5_1;
                                    v7.L$2 = v13_4;
                                    v7.label = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                        v4_7 = v5_1;
                                        v1_9 = v13_4;
                                        v13_1 = v9_1;
                                        String v2_18 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0(v10_1).w0(1);
                                        v7.L$0 = v13_1;
                                        v7.L$1 = v4_7;
                                        v7.L$2 = v1_9;
                                        v7.label = 7;
                                        v2_1 = v2_18.l0(5000, v7);
                                        if (v2_1 != v3_2) {
                                            v10_3 = v4_7;
                                            String v4_30 = ((com.yunke.rpa.uni.UiObject) v2_1);
                                            if (v4_30 == null) {
                                                v12_0 = v6_1;
                                                v5_21 = 0;
                                                if (v5_21 != 0) {
                                                    v1_2 = v10_3;
                                                    v4_1 = v13_1;
                                                } else {
                                                    return "没找到允许";
                                                }
                                            } else {
                                                com.yunke.util.j.a(v6_1, "找到允许按钮，点击");
                                                v7.L$0 = v13_1;
                                                v7.L$1 = v10_3;
                                                v7.L$2 = v1_9;
                                                v7.label = 8;
                                                v12_0 = v6_1;
                                                if (com.yunke.rpa.uni.UiObject.B(v4_30, 0, 0, v7, 3, 0) != v3_2) {
                                                    v2_0 = v1_9;
                                                    v1_5 = v10_3;
                                                    v4_3 = v13_1;
                                                    v7.L$0 = v4_3;
                                                    v7.L$1 = v1_5;
                                                    v7.L$2 = v2_0;
                                                    v7.label = 9;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                                                        v5_21 = kotlin.Unit.INSTANCE;
                                                        v10_3 = v1_5;
                                                        v13_1 = v4_3;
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
                            com.yunke.util.j.a("WechatSendSmallRoutineManager", "找到允许按钮，点击");
                            v7.L$0 = v9_1;
                            v7.L$1 = v5_6;
                            v7.L$2 = v4_12;
                            v7.F$0 = v1_12;
                            v7.label = 3;
                            v20_0 = "WechatSendSmallRoutineManager";
                            v13_5 = 2000;
                            if (com.yunke.rpa.uni.UiObject.B(v2_7, 0, 0, v7, 3, 0) != v3_2) {
                                v5_3 = v5_6;
                                v7.L$0 = v9_1;
                                v7.L$1 = v5_3;
                                v7.L$2 = v4_12;
                                v7.F$0 = v1_12;
                                v7.label = 4;
                                if (kotlinx.coroutines.DelayKt.delay(v13_5, v7) != v3_2) {
                                    v5_11 = kotlin.Unit.INSTANCE;
                                    v2_8 = v5_3;
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                String v1_13 = v7.F$0;
                String v4_16 = ((com.yunke.rpa.uni.UiObject) v7.L$2);
                int v5_8 = ((String) v7.L$1);
                int v9_6 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_2 = v4_16;
                v4_18 = v1_13;
                v1_0 = v5_8;
                v5_9 = v9_6;
                break;
            case 2:
                v1_12 = v7.F$0;
                v4_12 = ((com.yunke.rpa.uni.UiObject) v7.L$2);
                v5_6 = ((String) v7.L$1);
                v9_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v10_1 = "允许";
                break;
            case 3:
                v1_12 = v7.F$0;
                v4_12 = ((com.yunke.rpa.uni.UiObject) v7.L$2);
                v5_3 = ((String) v7.L$1);
                v9_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v20_0 = "WechatSendSmallRoutineManager";
                v10_1 = "允许";
                v13_5 = 2000;
                break;
            case 4:
                v1_12 = v7.F$0;
                v4_12 = ((com.yunke.rpa.uni.UiObject) v7.L$2);
                v5_3 = ((String) v7.L$1);
                v9_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v20_0 = "WechatSendSmallRoutineManager";
                v10_1 = "允许";
                break;
            case 5:
                v1_11 = v7.I$0;
                v4_10 = v7.F$0;
                v13_4 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$2);
                v5_1 = ((String) v7.L$1);
                v9_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v10_1 = "允许";
                break;
            case 6:
                v1_9 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$2);
                v4_7 = ((String) v7.L$1);
                v13_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v10_1 = "允许";
                break;
            case 7:
                v1_9 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$2);
                v4_7 = ((String) v7.L$1);
                v13_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 8:
                String v1_7 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$2);
                String v4_5 = ((String) v7.L$1);
                int v12_2 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = v1_7;
                v1_5 = v4_5;
                v4_3 = v12_2;
                v12_0 = "WechatSendSmallRoutineManager";
                break;
            case 9:
                v1_5 = ((String) v7.L$1);
                v4_3 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v12_0 = "WechatSendSmallRoutineManager";
                break;
            case 10:
                v1_2 = ((String) v7.L$1);
                v4_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v10_0 = "更多";
                v12_0 = "WechatSendSmallRoutineManager";
                break;
            case 11:
                v1_2 = ((String) v7.L$1);
                v4_34 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v10_0 = "更多";
                v12_0 = "WechatSendSmallRoutineManager";
                break;
            case 12:
                v1_2 = ((String) v7.L$1);
                v4_34 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v10_0 = "更多";
                v12_0 = "WechatSendSmallRoutineManager";
                break;
            case 13:
                v1_20 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$2);
                v4_40 = ((String) v7.L$1);
                int v12_5 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v10_0 = "更多";
                v2_33 = v12_5;
                v12_0 = "WechatSendSmallRoutineManager";
                break;
            case 14:
                v1_20 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$2);
                v4_40 = ((String) v7.L$1);
                v11_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v12_0 = "WechatSendSmallRoutineManager";
                break;
            case 15:
                String v1_29 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$2);
                String v4_48 = ((String) v7.L$1);
                v11_1 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_37 = v1_29;
                v1_23 = v4_48;
                v12_0 = "WechatSendSmallRoutineManager";
                break;
            case 16:
                v1_23 = ((String) v7.L$1);
                v4_43 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v12_0 = "WechatSendSmallRoutineManager";
                break;
            case 17:
                v1_15 = ((String) v7.L$1);
                v4_35 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v12_0 = "WechatSendSmallRoutineManager";
                break;
            case 18:
                v1_15 = ((String) v7.L$1);
                v4_28 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v12_0 = "WechatSendSmallRoutineManager";
                break;
            case 19:
                v1_15 = ((String) v7.L$1);
                v4_28 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineManager) v7.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v12_0 = "WechatSendSmallRoutineManager";
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v2_1);
                return v2_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }
}
