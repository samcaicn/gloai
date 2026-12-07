package com.yunke.helper.script.wechat;
public final class WechatSendMoneyScript {
    public static final com.yunke.helper.script.wechat.WechatSendMoneyScript a;
    private static String b;
    private static String c;
    public static final int d;

    static WechatSendMoneyScript()
    {
        com.yunke.helper.script.wechat.WechatSendMoneyScript.a = new com.yunke.helper.script.wechat.WechatSendMoneyScript();
        com.yunke.helper.script.wechat.WechatSendMoneyScript.b = "";
        com.yunke.helper.script.wechat.WechatSendMoneyScript.c = "";
        com.yunke.helper.script.wechat.WechatSendMoneyScript.d = 8;
        return;
    }

    private WechatSendMoneyScript()
    {
        return;
    }

    public static synthetic String h(com.yunke.helper.script.wechat.WechatSendMoneyScript p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "money_material";
        }
        return p0.g(p1, p2);
    }

    public final Object a(com.yunke.rpa.uni.UiObject p11, String p12, kotlin.coroutines.Continuation p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$a)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$a(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$a) p13);
            com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$a) p13).e;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$a) p13).e = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatSendMoneyScript$a v4 = v0_3;
        com.yunke.rpa.uni.UiObject v13_5;
        Object v11_12;
        com.yunke.rpa.uni.UiObject v13_1 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                v4.a = p11;
                v4.b = p12;
                v4.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_1) {
                    v4.a = p12;
                    v4.b = 0;
                    v4.e = 2;
                    if (p11.N0(p12, v4) != v0_1) {
                        v11_12 = p12;
                        v4.a = v11_12;
                        v4.e = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                            int v12_9 = com.yunke.rpa.api.By.a.q("android.widget.ListView");
                            v4.a = v11_12;
                            v4.e = 4;
                            v13_1 = v12_9.l0(1000, v4);
                            if (v13_1 != v0_1) {
                                v13_5 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                if ((v13_5 != null) && (v13_5.p() > 0)) {
                                    if (v13_5 != null) {
                                        Object v11_2 = v13_5.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v11_12));
                                        if (!v11_2.isEmpty()) {
                                            if (v11_2.size() <= 1) {
                                                com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v11_2));
                                                v4.a = 0;
                                                v4.e = 7;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_2, 0, 0, v4, 3, 0) != v0_1) {
                                                    return 0;
                                                } else {
                                                }
                                            } else {
                                                return "好友重复";
                                            }
                                        } else {
                                            return "未找到好友";
                                        }
                                    } else {
                                        return "未找到好友列表";
                                    }
                                } else {
                                    v4.a = v11_12;
                                    v4.e = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                        int v12_15 = com.yunke.rpa.api.By.a.q("android.widget.ListView");
                                        v4.a = v11_12;
                                        v4.e = 6;
                                        v13_1 = v12_15.l0(1000, v4);
                                        if (v13_1 != v0_1) {
                                            v13_5 = ((com.yunke.rpa.uni.UiObject) v13_1);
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
            case 1:
                p12 = ((String) v4.b);
                p11 = ((com.yunke.rpa.uni.UiObject) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 2:
                v11_12 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                v11_12 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                v11_12 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 5:
                v11_12 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 6:
                v11_12 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_1);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object b(String p9, kotlin.coroutines.Continuation p10)
    {
        Object v0_3;
        if (!(p10 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$b)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$b(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$b) p10);
            com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$b) p10).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$b) p10).d = (v1_6 - -2147483648);
            }
        }
        kotlin.Unit v9_4;
        kotlin.Unit v9_2;
        com.yunke.helper.script.wechat.WechatSendMoneyScript$b v4 = v0_3;
        String v10_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            String v10_3 = com.yunke.helper.script.Script.a.n();
            com.yunke.rpa.uni.UiObject v1_3 = new StringBuilder();
            v1_3.append("---cccc---");
            v1_3.append(p9);
            com.yunke.util.j.c(v10_3, v1_3.toString());
            kotlin.Unit v9_1 = com.yunke.helper.accessibility.n.C("android.widget.TextView", p9);
            if (v9_1 == null) {
                v9_2 = 0;
            } else {
                com.yunke.rpa.uni.UiObject v1_5 = com.yunke.rpa.api.By.a.y(v9_1);
                if (v1_5 != null) {
                    v4.a = this;
                    v4.d = 1;
                    if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 3, 0) == v0_1) {
                        return v0_1;
                    }
                }
                v9_4 = this;
                v4.a = v9_4;
                v4.d = 2;
                if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                    v9_2 = kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v1_1 == 1) {
                v9_4 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        if (v9_2 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---暂未找到---");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object c(com.yunke.repository.model.BtyxSendMoneyPendingQueueModel p12, kotlin.coroutines.Continuation p13)
    {
        String v0_5;
        if (!(p13 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$c)) {
            v0_5 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$c(this, p13);
        } else {
            v0_5 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$c) p13);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$c) p13).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$c) p13).f = (v1_2 - -2147483648);
            }
        }
        int v2_6;
        Object v13_2;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v3_0;
        int v2_0;
        String v12_1;
        Object v13_1 = v0_5.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_5.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---findAllFriendData--111");
                Object v13_33 = com.yunke.rpa.api.By.a.q("android.widget.EditText").n0("搜索").w0(1);
                v0_5.a = this;
                v0_5.b = p12;
                v0_5.f = 1;
                v13_1 = v13_33.l0(2000, v0_5);
                if (v13_1 != v1_1) {
                    v2_6 = this;
                    v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    if (v13_2 != null) {
                        v3_0 = v2_6;
                        v2_0 = p12;
                        v12_1 = v13_2;
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---findAllFriendData--333");
                        if (android.text.TextUtils.isEmpty(p12.getInviterWxId())) {
                            if (android.text.TextUtils.isEmpty(v2_0.getInviterWxAlias())) {
                                if (android.text.TextUtils.isEmpty(v2_0.getInviterWxNickName())) {
                                    return "查找群内好友失败";
                                } else {
                                    Object v13_24 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                    String v4_10 = v2_0.getInviterWxNickName();
                                    StringBuilder v5_8 = new StringBuilder();
                                    v5_8.append("准备查找群内好友微信名称--");
                                    v5_8.append(v4_10);
                                    v13_24.f(v5_8.toString());
                                    Object v13_25 = v2_0.getInviterWxNickName();
                                    v0_5.a = v3_0;
                                    v0_5.b = 0;
                                    v0_5.c = 0;
                                    v0_5.f = 6;
                                    v13_1 = v3_0.a(v12_1, v13_25, v0_5);
                                    if (v13_1 != v1_1) {
                                        Object v13_26 = ((String) v13_1);
                                        if (v13_26 == null) {
                                            return 0;
                                        } else {
                                            String v12_5 = com.yunke.helper.script.Script.a.n();
                                            String v0_3 = new StringBuilder();
                                            v0_3.append("---findAllFriendData--查找失败--");
                                            v0_3.append(v13_26);
                                            com.yunke.util.j.c(v12_5, v0_3.toString());
                                            return v13_26;
                                        }
                                    } else {
                                    }
                                }
                            } else {
                                Object v13_16 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                String v4_5 = v2_0.getInviterWxAlias();
                                StringBuilder v5_3 = new StringBuilder();
                                v5_3.append("准备查找群内好友微信号--");
                                v5_3.append(v4_5);
                                v13_16.f(v5_3.toString());
                                Object v13_17 = v2_0.getInviterWxAlias();
                                v0_5.a = v3_0;
                                v0_5.b = v2_0;
                                v0_5.c = v12_1;
                                v0_5.f = 5;
                                v13_1 = v3_0.a(v12_1, v13_17, v0_5);
                                if (v13_1 != v1_1) {
                                    Object v13_19;
                                    Object v13_18 = ((String) v13_1);
                                    if (v13_18 == null) {
                                        v13_19 = 0;
                                    } else {
                                        String v4_9 = com.yunke.helper.script.Script.a.n();
                                        StringBuilder v5_6 = new StringBuilder();
                                        v5_6.append("---findAllFriendData--查找失败--");
                                        v5_6.append(v13_18);
                                        com.yunke.util.j.c(v4_9, v5_6.toString());
                                        v13_19 = kotlin.Unit.INSTANCE;
                                    }
                                    if (v13_19 != null) {
                                    } else {
                                        return 0;
                                    }
                                } else {
                                }
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备查找群内好友微信ID");
                            Object v13_9 = p12.getInviterWxId();
                            v0_5.a = v3_0;
                            v0_5.b = p12;
                            v0_5.c = v12_1;
                            v0_5.f = 4;
                            v13_1 = v3_0.a(v12_1, v13_9, v0_5);
                            if (v13_1 != v1_1) {
                                Object v13_11;
                                Object v13_10 = ((String) v13_1);
                                if (v13_10 == null) {
                                    v13_11 = 0;
                                } else {
                                    String v4_4 = com.yunke.helper.script.Script.a.n();
                                    StringBuilder v5_1 = new StringBuilder();
                                    v5_1.append("---findAllFriendData--查找失败--");
                                    v5_1.append(v13_10);
                                    com.yunke.util.j.c(v4_4, v5_1.toString());
                                    v13_11 = kotlin.Unit.INSTANCE;
                                }
                                if (v13_11 != null) {
                                } else {
                                    return 0;
                                }
                            } else {
                            }
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---findAllFriendData--222");
                        v0_5.a = v2_6;
                        v0_5.b = p12;
                        v0_5.f = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_5) != v1_1) {
                            Object v13_40 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                            v0_5.a = v2_6;
                            v0_5.b = p12;
                            v0_5.f = 3;
                            v13_1 = v13_40.l0(2000, v0_5);
                            if (v13_1 != v1_1) {
                                v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                if (v13_2 != null) {
                                } else {
                                    return "未找到输入框";
                                }
                            } else {
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                p12 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v0_5.b);
                v2_6 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 2:
                p12 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v0_5.b);
                v2_6 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                p12 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v0_5.b);
                v2_6 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                v12_1 = ((com.yunke.rpa.uni.UiObject) v0_5.c);
                v2_0 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v0_5.b);
                v3_0 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 5:
                v12_1 = ((com.yunke.rpa.uni.UiObject) v0_5.c);
                v2_0 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v0_5.b);
                v3_0 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public final Object d(com.yunke.repository.model.BtyxSendMoneyPendingQueueModel p18, kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$d)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$d(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$d) p19);
            com.yunke.helper.script.wechat.WechatSendMoneyScript v3_26 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$d) p19).e;
            if ((v3_26 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$d) p19).e = (v3_26 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatSendMoneyScript$d v6 = v2_1;
        Object v4_0;
        Object v1_19;
        Object v4_3;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v15_1;
        Object v4_10;
        Object v1_15;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v3_5;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v3_1;
        long v7_5;
        Object v1_3;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v3_2;
        Object v9_1;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v3_7;
        Object v1_30;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v3_17;
        Object v4_4;
        Object v1_1 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6.a = this;
                v1_30 = p18;
                v6.b = p18;
                v6.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, v6) != v2_2) {
                    v7_5 = this;
                    com.yunke.helper.script.wechat.WechatSendMoneyScript v3_35 = com.yunke.rpa.api.By.a.z("拼手气红包");
                    v6.a = v7_5;
                    v6.b = v1_30;
                    v6.e = 2;
                    com.yunke.helper.script.wechat.WechatSendMoneyScript v3_0 = v3_35.l0(2000, v6);
                    if (v3_0 != v2_2) {
                        v3_1 = v1_30;
                        v1_1 = v3_0;
                        Object v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        if (v1_2 != null) {
                            v3_2 = v1_2;
                            v1_3 = v3_1;
                            v15_1 = v7_5;
                            if (v3_2 == null) {
                                com.yunke.helper.script.wechat.WechatSendMoneyScript v3_13 = com.yunke.rpa.api.By.a.q("TextView").n0("发给谁");
                                v6.a = v15_1;
                                v6.b = v1_3;
                                v6.e = 9;
                                com.yunke.helper.script.wechat.WechatSendMoneyScript v3_14 = v3_13.l0(2000, v6);
                                if (v3_14 != v2_2) {
                                    v9_1 = v1_3;
                                    v1_1 = v3_14;
                                    com.yunke.helper.script.wechat.WechatSendMoneyScript v3_16 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                    if (v3_16 == null) {
                                        v3_17 = v9_1;
                                        v1_19 = 0;
                                        v4_10 = v15_1;
                                        if (v1_19 != null) {
                                            v6.a = v4_10;
                                            v6.b = v3_17;
                                            v6.e = 11;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                v6.a = 0;
                                                v6.b = 0;
                                                v6.e = 12;
                                                Object v1_25 = v4_10.c(v3_17, v6);
                                                if (v1_25 != v2_2) {
                                                    return v1_25;
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return "未找到发给谁";
                                        }
                                    } else {
                                        v6.a = v15_1;
                                        v6.b = v9_1;
                                        v6.e = 10;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_16, 0, 0, v6, 3, 0) != v2_2) {
                                            v3_17 = v9_1;
                                            v4_10 = v15_1;
                                            v1_19 = kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                v6.a = v15_1;
                                v6.b = v1_3;
                                v6.e = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v3_2, 0, 0, v6, 3, 0) != v2_2) {
                                    v3_5 = v1_3;
                                    v4_3 = v15_1;
                                    v6.a = v4_3;
                                    v6.b = v3_5;
                                    v6.e = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                        Object v1_12 = com.yunke.rpa.api.By.a.q("TextView").n0("专属红包");
                                        v6.a = v4_3;
                                        v6.b = v3_5;
                                        v6.e = 6;
                                        v1_1 = v1_12.l0(2000, v6);
                                        if (v1_1 != v2_2) {
                                            com.yunke.helper.script.wechat.WechatSendMoneyScript v15_3 = v3_5;
                                            com.yunke.helper.script.wechat.WechatSendMoneyScript v3_6 = v4_3;
                                            Object v1_13 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                            if (v1_13 == null) {
                                                v4_4 = v3_6;
                                                v1_15 = 0;
                                                v3_7 = v15_3;
                                                if (v1_15 != null) {
                                                    v6.a = v4_4;
                                                    v6.b = v3_7;
                                                    v6.e = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                        v1_3 = v3_7;
                                                        v15_1 = v4_4;
                                                    } else {
                                                    }
                                                } else {
                                                    return "未找到专属红包";
                                                }
                                            } else {
                                                v6.a = v3_6;
                                                v6.b = v15_3;
                                                v6.e = 7;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_13, 0, 0, v6, 3, 0) != v2_2) {
                                                    v4_4 = v3_6;
                                                    v3_7 = v15_3;
                                                    v1_15 = kotlin.Unit.INSTANCE;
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
                            Object v1_6 = com.yunke.rpa.api.By.a.z("TextView").n0("普通红包");
                            v6.a = v7_5;
                            v6.b = v3_1;
                            v6.e = 3;
                            v1_1 = v1_6.l0(500, v6);
                            if (v1_1 != v2_2) {
                                v4_0 = v7_5;
                                v3_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                v1_3 = v3_1;
                                v15_1 = v4_0;
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                com.yunke.helper.script.wechat.WechatSendMoneyScript v3_31 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.b);
                v7_5 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_30 = v3_31;
                break;
            case 2:
                v3_1 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.b);
                v7_5 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v3_1 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.b);
                v4_0 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_5 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.b);
                v4_3 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v3_5 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.b);
                v4_3 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v3_5 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.b);
                v4_3 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                v3_7 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.b);
                v4_4 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v3_7 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.b);
                v4_4 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                com.yunke.helper.script.wechat.WechatSendMoneyScript v3_21 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.b);
                Object v4_15 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_1 = v3_21;
                v15_1 = v4_15;
                break;
            case 10:
                v3_17 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.b);
                v4_10 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v3_17 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.b);
                v4_10 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return v1_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final String e()
    {
        return com.yunke.helper.script.wechat.WechatSendMoneyScript.c;
    }

    public final Object f(com.yunke.repository.model.BtyxQueueIdBody p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getNewMoneyData--");
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.wechat.WechatSendMoneyScript$getNewMoneyData$2(p4, 0), p5);
    }

    public final String g(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "childPath");
        if (!android.text.TextUtils.isEmpty(p9)) {
            int v3_2;
            com.yunke.util.LogUtils v9_3 = p9.substring((kotlin.text.StringsKt.lastIndexOf$default(p9, "/", 0, 0, 6, 0) + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "this as java.lang.String).substring(startIndex)");
            int v3_1 = com.yunke.helper.UiApp.mContext.getExternalFilesDir(android.os.Environment.DIRECTORY_DOWNLOADS);
            if (v3_1 == 0) {
                v3_2 = 0;
            } else {
                v3_2 = v3_1.getPath();
            }
            String v10_3 = new java.io.File(new java.io.File(new java.io.File(v3_2, p10), "voice"), v9_3);
            if (!v10_3.exists()) {
                String v10_4 = v10_3.getPath();
                StringBuilder v0_6 = new StringBuilder();
                v0_6.append("---语音文件不存在: ");
                v0_6.append(v10_4);
                com.yunke.util.LogUtils.a.c(v0_6.toString());
                return 0;
            } else {
                return v10_3.getAbsolutePath();
            }
        } else {
            return 0;
        }
    }

    public final Object i(com.yunke.repository.model.BtyxSendMoneyPendingQueueModel p18, kotlin.coroutines.Continuation p19)
    {
        Object v3_1;
        String v1_0 = p18;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$e)) {
            v3_1 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$e(this, p19);
        } else {
            v3_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$e) p19);
            com.yunke.helper.script.wechat.WechatSendMoneyScript v4_16 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$e) p19).e;
            if ((v4_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$e) p19).e = (v4_16 - -2147483648);
            }
        }
        int v2_7;
        int v16;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v4_4;
        int v2_0;
        String v1_5;
        com.yunke.helper.script.wechat.WechatSendMoneyScript$e v7 = v3_1;
        int v2_4 = v7.c;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatSendMoneyScript v4_9 = v7.e;
        if (v4_9 == null) {
            kotlin.ResultKt.throwOnFailure(v2_4);
            int v2_10 = com.yunke.helper.script.Script.a;
            com.yunke.helper.script.wechat.WechatSendMoneyScript v4_10 = v2_10.n();
            int v9_2 = new StringBuilder();
            v9_2.append("---上次操作群组ID--");
            v9_2.append(com.yunke.helper.script.wechat.WechatSendMoneyScript.b);
            com.yunke.util.j.c(v4_10, v9_2.toString());
            com.yunke.helper.script.wechat.WechatSendMoneyScript v4_11 = v2_10.n();
            int v8_4 = com.yunke.util.GsonUtils.a.d(p18);
            int v9_4 = new StringBuilder();
            v9_4.append("---当前要进入的群组--");
            v9_4.append(v8_4);
            com.yunke.util.j.c(v4_11, v9_4.toString());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p18.getGroupId(), com.yunke.helper.script.wechat.WechatSendMoneyScript.b)) {
                v16 = 0;
                v4_4 = this;
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索群组，请勿操作");
                v7.a = v4_4;
                v7.b = v1_0;
                v7.e = 3;
                v2_4 = com.yunke.helper.script.util.WechatChattingManager.a.U(v7);
                if (v2_4 != v3_2) {
                    int v2_5 = ((String) v2_4);
                    if (v2_5 == 0) {
                        v7.a = v4_4;
                        v7.b = v1_0;
                        v7.e = 4;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_2) {
                            String v1_4 = v1_0.getGroupName();
                            v2_7 = v16;
                            v7.a = v2_7;
                            v7.b = v2_7;
                            v7.e = 5;
                            v1_5 = v4_4.o(v1_4, v7);
                            if (v1_5 == v3_2) {
                                return v3_2;
                            }
                        }
                    } else {
                        return v2_5;
                    }
                }
            } else {
                com.yunke.helper.script.wechat.WechatSendMoneyScript v4_15 = com.yunke.helper.script.util.WechatScriptUtil.a.G();
                int v8_7 = v2_10.n();
                int v9_5 = p18.getGroupName();
                StringBuilder v12_4 = new StringBuilder();
                v16 = 0;
                v12_4.append("---当前所在群聊--");
                v12_4.append(v4_15);
                v12_4.append("---要发送的群聊--");
                v12_4.append(v9_5);
                com.yunke.util.j.c(v8_7, v12_4.toString());
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_15, p18.getGroupName())) {
                    v7.a = this;
                    v7.b = p18;
                    v7.e = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_2) {
                        v2_0 = this;
                        v7.a = v2_0;
                        v7.b = v1_0;
                        v7.e = 2;
                        if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v7, 2, 0) != v3_2) {
                            v4_4 = v2_0;
                        }
                    }
                } else {
                    com.yunke.util.j.c(v2_10.n(), "---不用返回，直接发送");
                    return 0;
                }
            }
        } else {
            if (v4_9 == 1) {
                v1_0 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v7.b);
                com.yunke.helper.script.wechat.WechatSendMoneyScript v4_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
                v2_0 = v4_1;
                v16 = 0;
            } else {
                if (v4_9 == 2) {
                    v1_0 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v7.b);
                    v4_4 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                    v16 = 0;
                } else {
                    if (v4_9 == 3) {
                        v1_0 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v7.b);
                        v4_4 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v7.a);
                        kotlin.ResultKt.throwOnFailure(v2_4);
                        v16 = 0;
                    } else {
                        if (v4_9 == 4) {
                            v1_0 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v7.b);
                            v4_4 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v7.a);
                            kotlin.ResultKt.throwOnFailure(v2_4);
                            v16 = 0;
                        } else {
                            if (v4_9 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v2_4);
                                v1_5 = v2_4;
                                v2_7 = 0;
                            }
                        }
                    }
                }
            }
        }
        String v1_8 = ((String) v1_5);
        if (v1_8 == null) {
            return v2_7;
        } else {
            return v1_8;
        }
    }

    public final boolean j(com.yunke.repository.model.BtyxSendMoneyPendingQueueModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "firstData");
        if (((!android.text.TextUtils.isEmpty(p7.getGroupId())) && ((!android.text.TextUtils.isEmpty(p7.getGroupName())) && ((!android.text.TextUtils.isEmpty(p7.getInviterWxAlias())) || (!android.text.TextUtils.isEmpty(p7.getInviterWxNickName()))))) && ((p7.getQueueType() != 1) || (p7.getRedPacketAmount() > 0))) {
            if (p7.getQueueType() == 2) {
                boolean v7_1 = p7.getPhraseryMsgs();
                if ((!v7_1) || (v7_1.isEmpty())) {
                    return 1;
                }
            }
            return 0;
        }
        return 1;
    }

    public final Object k(com.yunke.repository.model.BtyxSendMoneyPendingQueueModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.wechat.WechatSendMoneyScript$f v0_2;
        if (!(p11 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$f)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$f(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$f) p11);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$f) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$f) p11).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatSendMoneyScript v2_2;
        Object v11_7 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_7);
                com.yunke.helper.script.wechat.WechatSendMoneyScript.c = p10.getId();
                Object v11_25 = com.yunke.helper.script.Script.a.n();
                long v7_2 = new StringBuilder();
                v7_2.append("---msgId--");
                v7_2.append(com.yunke.helper.script.wechat.WechatSendMoneyScript.c);
                com.yunke.util.j.c(v11_25, v7_2.toString());
                if (p10.getPhraseryMsgs() != null) {
                    Object v11_27 = p10.getPhraseryMsgs();
                    if ((v11_27 != null) && (!v11_27.isEmpty())) {
                        com.yunke.helper.script.wechat.WechatSendMoneyScript v2_11 = p10.getPhraseryMsgs();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_11);
                        v0_2.a = this;
                        v0_2.b = p10;
                        v0_2.e = 1;
                        v11_7 = com.yunke.helper.script.util.WechatScriptUtil.a.x(v2_11, 1, v0_2);
                        if (v11_7 != v1_1) {
                            v2_2 = this;
                            if (((Boolean) v11_7).booleanValue()) {
                                v0_2.a = v2_2;
                                v0_2.b = p10;
                                v0_2.e = 2;
                                v11_7 = v2_2.i(p10, v0_2);
                                if (v11_7 != v1_1) {
                                    Object v11_1 = ((String) v11_7);
                                    if (v11_1 == null) {
                                        v0_2.a = v2_2;
                                        v0_2.b = p10;
                                        v0_2.e = 3;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                            if (p10.getQueueType() != 1) {
                                                Object v11_13 = p10.getPhraseryMsgs();
                                                if ((v11_13 != null) && (!v11_13.isEmpty())) {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发素材}");
                                                    Object v11_17 = p10.getPhraseryMsgs();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v11_17);
                                                    v0_2.a = v2_2;
                                                    v0_2.b = p10;
                                                    v0_2.e = 6;
                                                    if (v2_2.l(v11_17, v0_2) != v1_1) {
                                                        v2_2.m();
                                                        String v10_1 = p10.getId();
                                                        v0_2.a = 0;
                                                        v0_2.b = 0;
                                                        v0_2.e = 7;
                                                        if (v2_2.v(v10_1, 2, "", v0_2) != v1_1) {
                                                            return 0;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送红包");
                                                v0_2.a = v2_2;
                                                v0_2.b = p10;
                                                v0_2.e = 4;
                                                v11_7 = v2_2.p(p10, v0_2);
                                                if (v11_7 != v1_1) {
                                                    Object v11_9 = ((String) v11_7);
                                                    if (v11_9 == null) {
                                                        Object v11_11 = com.yunke.rpa.api.By.a.V0("支付密码错误");
                                                        v0_2.a = v2_2;
                                                        v0_2.b = p10;
                                                        v0_2.e = 5;
                                                        v11_7 = v11_11.l0(1500, v0_2);
                                                        if (v11_7 != v1_1) {
                                                            if (((com.yunke.rpa.uni.UiObject) v11_7) == null) {
                                                            } else {
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---支付密码错误---");
                                                                return "支付密码错误";
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        return v11_9;
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        return v11_1;
                                    }
                                } else {
                                }
                            } else {
                                return "素材下载失败";
                            }
                        } else {
                        }
                    }
                }
                v2_2 = this;
            case 1:
                p10 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_7);
                break;
            case 2:
                p10 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_7);
                break;
            case 3:
                p10 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_7);
                break;
            case 4:
                p10 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_7);
                break;
            case 5:
                p10 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_7);
                break;
            case 6:
                p10 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_7);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v11_7);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public final Object l(java.util.List p34, kotlin.coroutines.Continuation p35)
    {
        com.yunke.helper.script.wechat.WechatSendMoneyScript v2_0;
        String v1_1;
        if (!(p35 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$g)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$g(this, p35);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$g) p35);
            com.yunke.helper.script.wechat.WechatSendMoneyScript v2_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$g) p35).i;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$g) p35).i = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        String v14_9;
        String v14_1;
        int v13_8;
        String v0_13;
        int v12_0;
        int v12_2;
        String v15_1;
        String v0_1;
        int v13_6;
        String v15_5;
        String v14_12;
        int v13_4;
        long v4_0;
        long v4_1;
        int v13_0;
        int v12_1;
        int v13_9;
        int v13_3;
        String v14_10;
        String v0_5 = v1_1.g;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "processMaterialMsgs------ ");
                v4_1 = 0;
                v12_2 = 0;
                v13_3 = v2_0;
                v0_1 = p34;
                while (v12_2 < v0_1.size()) {
                    String v14_8 = ((com.yunke.repository.model.BtyxPhraseryMsgs) v0_1.get(v12_2));
                    String v15_4 = v14_8.getType();
                    switch (v15_4.hashCode()) {
                        case 49:
                            int v8 = 1500;
                            if (v15_4.equals("1")) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                String v14_20 = v14_8.getContent();
                                v1_1.a = v13_3;
                                v1_1.b = v0_1;
                                v1_1.c = 0;
                                v1_1.d = v12_2;
                                v1_1.e = v4_1;
                                v1_1.i = 1;
                                String v18_2 = v1_1;
                                if (com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v14_20, 0, 0, 0, 0, v18_2, 30, 0) != v3_0) {
                                    v12_1 = v12_2;
                                    v1_1 = v18_2;
                                    v12_2 = (v12_1 + 1);
                                } else {
                                    return v3_0;
                                }
                            } else {
                            }
                        case 50:
                            if (v15_4.equals("2")) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                int v8_10 = 1;
                                while(true) {
                                    boolean v9_1 = (v12_2 + v8_10);
                                    if ((v9_1 >= v0_1.size()) || (v8_10 >= 5)) {
                                        break;
                                    }
                                    boolean v9_3 = ((com.yunke.repository.model.BtyxPhraseryMsgs) v0_1.get(v9_1));
                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v9_3.getType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v9_3.getType(), "3"))) {
                                        break;
                                    }
                                    v8_10++;
                                }
                                v1_1.a = v13_3;
                                v1_1.b = v0_1;
                                v1_1.c = 0;
                                v1_1.d = v12_2;
                                v1_1.e = v4_1;
                                v1_1.f = v8_10;
                                v1_1.i = 2;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                    v14_1 = v0_1;
                                    v15_1 = v13_3;
                                    v13_0 = v12_2;
                                    v12_0 = v4_1;
                                    v4_0 = v8_10;
                                    v1_1.a = v15_1;
                                    v1_1.b = v14_1;
                                    v1_1.d = v13_0;
                                    v1_1.e = v12_0;
                                    v1_1.f = v4_0;
                                    v1_1.i = 3;
                                    int v26_1 = v1_1;
                                    v0_5 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v26_1, 2, 0);
                                    if (v0_5 != v3_0) {
                                        v1_1 = v26_1;
                                        if (!((Boolean) v0_5).booleanValue()) {
                                            v8 = 1500;
                                            v0_1 = v14_1;
                                            v4_1 = (v4_0 + v12_0);
                                            v12_2 = (v13_0 + v4_0);
                                            v13_3 = v15_1;
                                        } else {
                                            v1_1.a = v15_1;
                                            v1_1.b = v14_1;
                                            v1_1.d = v13_0;
                                            v1_1.e = v12_0;
                                            v1_1.f = v4_0;
                                            v1_1.i = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                v1_1.a = v15_1;
                                                v1_1.b = v14_1;
                                                v1_1.d = v13_0;
                                                v1_1.e = v12_0;
                                                v1_1.f = v4_0;
                                                v1_1.i = 5;
                                                int v26_2 = v1_1;
                                                com.yunke.helper.script.util.WechatChattingManager v23_2 = v4_0;
                                                int v22 = v12_0;
                                                if (com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v22, v23_2, 0, 0, v26_2, 12, 0) != v3_0) {
                                                    v12_0 = v22;
                                                    v4_0 = v23_2;
                                                    v1_1 = v26_2;
                                                } else {
                                                    return v3_0;
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    return v3_0;
                                }
                            } else {
                                v8 = 1500;
                            }
                        case 51:
                            if (v15_4.equals("3")) {
                            }
                            break;
                        case 53:
                            if (v15_4.equals("5")) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                v1_1.a = v13_3;
                                v1_1.b = v0_1;
                                v1_1.c = v14_8;
                                v1_1.d = v12_2;
                                v1_1.e = v4_1;
                                v1_1.i = 6;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                    v14_9 = v0_1;
                                    v0_13 = v13_3;
                                    v13_8 = v14_8;
                                    v1_1.a = v0_13;
                                    v1_1.b = v14_9;
                                    v1_1.c = v13_8;
                                    v1_1.d = v12_2;
                                    v1_1.e = v4_1;
                                    v1_1.i = 7;
                                    String v18_0 = v1_1;
                                    String v1_2 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v18_0, 2, 0);
                                    if (v1_2 != v3_0) {
                                        v15_5 = v0_13;
                                        v0_5 = v1_2;
                                        v1_1 = v18_0;
                                        if (!((Boolean) v0_5).booleanValue()) {
                                            v0_1 = v14_9;
                                            v13_3 = v15_5;
                                            v12_2++;
                                        } else {
                                            v1_1.a = v15_5;
                                            v1_1.b = v14_9;
                                            v1_1.c = v13_8;
                                            v1_1.d = v12_2;
                                            v1_1.e = v4_1;
                                            v1_1.i = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                com.yunke.repository.model.BtyxPhraseryMsgs v24_0;
                                                String v0_18 = v13_8.getDesc();
                                                if (v0_18 != null) {
                                                    v24_0 = v0_18;
                                                } else {
                                                    v24_0 = "";
                                                }
                                                v1_1.a = v15_5;
                                                v1_1.b = v14_9;
                                                v1_1.c = 0;
                                                v1_1.d = v12_2;
                                                v1_1.e = v4_1;
                                                v1_1.i = 9;
                                                String v29 = v1_1;
                                                if (com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v24_0, 0, 0, 0, 0, v29, 30, 0) != v3_0) {
                                                    v13_9 = v14_9;
                                                    v14_12 = v15_5;
                                                    v1_1 = v29;
                                                    v1_1.a = v14_12;
                                                    v1_1.b = v13_9;
                                                    v1_1.d = v12_2;
                                                    v1_1.e = v4_1;
                                                    v1_1.i = 10;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                        v0_1 = v13_9;
                                                        v13_3 = v14_12;
                                                    } else {
                                                        return v3_0;
                                                    }
                                                } else {
                                                    return v3_0;
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    return v3_0;
                                }
                            }
                        case 54:
                            if (v15_4.equals("6")) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送语音内容...");
                                v1_1.a = v13_3;
                                v1_1.b = v0_1;
                                v1_1.c = v14_8;
                                v1_1.d = v12_2;
                                v1_1.e = v4_1;
                                v1_1.i = 11;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                    v15_5 = v13_3;
                                    v13_4 = v14_8;
                                    v14_9 = v0_1;
                                    String v0_7 = v13_4.getContent();
                                    if (v0_7 == null) {
                                        v0_7 = "";
                                    }
                                    String v0_8 = com.yunke.helper.script.wechat.WechatSendMoneyScript.h(v15_5, v0_7, 0, 2, 0);
                                    if (v0_8 == null) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音内容获取失败");
                                    } else {
                                        int v8_1 = com.yunke.common.utils.m.s(v0_8);
                                        Object v5_8 = com.yunke.helper.script.Script.a.n();
                                        int v11_3 = new StringBuilder();
                                        v11_3.append("---当前语音时长--");
                                        v11_3.append(v8_1);
                                        com.yunke.util.j.c(v5_8, v11_3.toString());
                                        if (v8_1 <= 0) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音时长太短");
                                            v0_5 = kotlin.Unit.INSTANCE;
                                            if (v0_5 != null) {
                                            } else {
                                            }
                                        } else {
                                            v1_1.a = v15_5;
                                            v1_1.b = v14_9;
                                            v1_1.c = 0;
                                            v1_1.d = v12_2;
                                            v1_1.e = v4_1;
                                            v1_1.i = 12;
                                            v0_5 = com.yunke.helper.script.wechat.WechatSendMoneyScript.a.q(v0_8, v8_1, v1_1);
                                            if (v0_5 != v3_0) {
                                                v13_6 = v14_9;
                                                v14_10 = v15_5;
                                                v15_5 = v14_10;
                                                v14_9 = v13_6;
                                            } else {
                                                return v3_0;
                                            }
                                        }
                                    }
                                } else {
                                    return v3_0;
                                }
                            }
                        default:
                    }
                    v12_2++;
                }
                return kotlin.Unit.INSTANCE;
            case 1:
                v4_1 = v1_1.e;
                v12_1 = v1_1.d;
                int v13_2 = ((java.util.List) v1_1.b);
                String v14_5 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_1 = v13_2;
                v13_3 = v14_5;
                v8 = 1500;
                break;
            case 2:
                v4_0 = v1_1.f;
                v12_0 = v1_1.e;
                v13_0 = v1_1.d;
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 3:
                v4_0 = v1_1.f;
                v12_0 = v1_1.e;
                v13_0 = v1_1.d;
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 4:
                v4_0 = v1_1.f;
                v12_0 = v1_1.e;
                v13_0 = v1_1.d;
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v8 = 1500;
                break;
            case 5:
                v4_0 = v1_1.f;
                v12_0 = v1_1.e;
                v13_0 = v1_1.d;
                v14_1 = ((java.util.List) v1_1.b);
                v15_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 6:
                v4_1 = v1_1.e;
                v12_2 = v1_1.d;
                v13_8 = ((com.yunke.repository.model.BtyxPhraseryMsgs) v1_1.c);
                v14_9 = ((java.util.List) v1_1.b);
                String v15_16 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_13 = v15_16;
                break;
            case 7:
                v4_1 = v1_1.e;
                v12_2 = v1_1.d;
                v13_8 = ((com.yunke.repository.model.BtyxPhraseryMsgs) v1_1.c);
                v14_9 = ((java.util.List) v1_1.b);
                v15_5 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 8:
                v4_1 = v1_1.e;
                v12_2 = v1_1.d;
                v13_8 = ((com.yunke.repository.model.BtyxPhraseryMsgs) v1_1.c);
                v14_9 = ((java.util.List) v1_1.b);
                v15_5 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 9:
                v4_1 = v1_1.e;
                v12_2 = v1_1.d;
                v13_9 = ((java.util.List) v1_1.b);
                v14_12 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 10:
                v4_1 = v1_1.e;
                v12_2 = v1_1.d;
                v13_9 = ((java.util.List) v1_1.b);
                v14_12 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 11:
                v4_1 = v1_1.e;
                v12_2 = v1_1.d;
                v13_4 = ((com.yunke.repository.model.BtyxPhraseryMsgs) v1_1.c);
                v14_9 = ((java.util.List) v1_1.b);
                v15_5 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 12:
                v4_1 = v1_1.e;
                v12_2 = v1_1.d;
                v13_6 = ((java.util.List) v1_1.b);
                v14_10 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
    }

    public final void m()
    {
        com.yunke.helper.script.wechat.WechatSendMoneyScript.c = "";
        return;
    }

    public final Object n(com.yunke.repository.model.BtyxSendMoneyPendingQueueModel p18, kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.script.wechat.WechatSendMoneyScript$h v3_1;
        kotlin.Unit v1_0 = p18;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$h)) {
            v3_1 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$h(this, p19);
        } else {
            v3_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$h) p19);
            Object v4_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$h) p19).i;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$h) p19).i = (v4_2 - -2147483648);
            }
        }
        int v13_3;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v5_1;
        int v19_1;
        kotlin.Unit v1_4;
        int v13_4;
        java.util.Iterator v11_1;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v5_2;
        int v19_2;
        java.util.Iterator v12_4;
        java.util.Iterator v11_2;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v5_3;
        java.util.Iterator v12_5;
        long v14_2;
        int v13_2;
        int v2_1 = v3_1.g;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8_0 = 1;
        switch (v3_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_1);
                if (!this.j(p18)) {
                    int v2_31 = com.yunke.helper.script.Script.a.n();
                    com.yunke.helper.script.wechat.WechatSendMoneyScript v5_11 = com.yunke.util.GsonUtils.a.d(p18);
                    java.util.Iterator v11_10 = new StringBuilder();
                    v11_10.append("---searchAndSend--");
                    v11_10.append(v5_11);
                    com.yunke.util.j.c(v2_31, v11_10.toString());
                    v3_1.a = this;
                    v3_1.b = p18;
                    v3_1.i = 2;
                    v2_1 = this.k(p18, v3_1);
                    if (v2_1 != v4_1) {
                        v5_1 = this;
                        int v2_2 = ((String) v2_1);
                        if (v2_2 == 0) {
                            v3_1.a = v5_1;
                            v3_1.b = v1_0;
                            v3_1.i = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                com.yunke.helper.script.wechat.WechatSendMoneyScript.b = v1_0.getGroupId();
                                v11_1 = v5_1;
                                v5_2 = new kotlin.jvm.internal.Ref$IntRef();
                                v1_4 = 100;
                                int v2_7 = new com.yunke.repository.model.BtyxQueueIdBody(0, com.yunke.helper.script.wechat.WechatSendMoneyScript.b, kotlin.coroutines.jvm.internal.Boxing.boxInt(10));
                                v3_1.a = v11_1;
                                v3_1.b = v5_2;
                                v3_1.c = 0;
                                v3_1.e = v1_4;
                                v3_1.i = 5;
                                v2_1 = v11_1.f(v2_7, v3_1);
                                if (v2_1 != v4_1) {
                                    java.util.Iterator v12_3;
                                    int v2_8 = ((java.util.List) v2_1);
                                    if ((v2_8 != 0) && (!v2_8.isEmpty())) {
                                        v12_3 = 0;
                                    } else {
                                        v12_3 = v8_0;
                                    }
                                    v13_2 = (v12_3 ^ 1);
                                    if ((v12_3 != null) || (v2_8 == 0)) {
                                        v19_1 = v8_0;
                                        if ((v13_2 != 0) && (v5_2.element < v1_4)) {
                                            v8_0 = v19_1;
                                        } else {
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                        v12_4 = v5_2;
                                        v5_3 = v13_2;
                                        v13_3 = v11_1;
                                        v11_2 = v2_8.iterator();
                                        if (!v11_2.hasNext()) {
                                            v19_1 = v8_0;
                                            v11_1 = v13_3;
                                            v13_2 = v5_3;
                                            v5_2 = v12_4;
                                        } else {
                                            int v2_13 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v11_2.next());
                                            long v14_0 = com.yunke.helper.script.wechat.WechatSendMoneyScript.a;
                                            if (!v14_0.j(v2_13)) {
                                                v3_1.a = v13_3;
                                                v3_1.b = v12_4;
                                                v3_1.c = v11_2;
                                                v3_1.d = v2_13;
                                                v3_1.e = v5_3;
                                                v3_1.f = v1_4;
                                                v3_1.i = 7;
                                                long v14_1 = v14_0.k(v2_13, v3_1);
                                                if (v14_1 != v4_1) {
                                                    v12_5 = v2_13;
                                                    v2_1 = v14_1;
                                                    v14_2 = v13_3;
                                                    v13_4 = v12_4;
                                                    int v2_14 = ((String) v2_1);
                                                    if (v2_14 == 0) {
                                                        v19_2 = v8_0;
                                                        v12_4 = v13_4;
                                                        v13_3 = v14_2;
                                                        v12_4.element = (v12_4.element + 1);
                                                        v3_1.a = v13_3;
                                                        v3_1.b = v12_4;
                                                        v3_1.c = v11_2;
                                                        v3_1.d = 0;
                                                        v3_1.e = v5_3;
                                                        v3_1.f = v1_4;
                                                        v3_1.i = 9;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v3_1) != v4_1) {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备执行下一个操作");
                                                            v8_0 = v19_2;
                                                        } else {
                                                            return v4_1;
                                                        }
                                                    } else {
                                                        java.util.Iterator v12_6 = v12_5.getId();
                                                        v3_1.a = v14_2;
                                                        v3_1.b = v13_4;
                                                        v3_1.c = v11_2;
                                                        v3_1.d = 0;
                                                        v3_1.e = v5_3;
                                                        v3_1.f = v1_4;
                                                        v19_2 = v8_0;
                                                        v3_1.i = 8;
                                                        v2_1 = com.yunke.helper.script.wechat.WechatSendMoneyScript.a.v(v12_6, 3, v2_14, v3_1);
                                                        if (v2_1 != v4_1) {
                                                            v12_4 = v13_4;
                                                            v13_3 = v14_2;
                                                            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(((Boolean) v2_1).booleanValue());
                                                        } else {
                                                            return v4_1;
                                                        }
                                                    }
                                                } else {
                                                    return v4_1;
                                                }
                                            } else {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前执行对象异常，准备执行下一个");
                                                int v2_18 = v2_13.getId();
                                                v3_1.a = v13_3;
                                                v3_1.b = v12_4;
                                                v3_1.c = v11_2;
                                                v3_1.e = v5_3;
                                                v3_1.f = v1_4;
                                                v3_1.i = 6;
                                                if (v14_0.v(v2_18, 3, "当前执行对象异常", v3_1) != v4_1) {
                                                    v19_2 = v8_0;
                                                } else {
                                                    return v4_1;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    return v4_1;
                                }
                            } else {
                                return v4_1;
                            }
                        } else {
                            kotlin.Unit v1_6 = v1_0.getId();
                            v3_1.a = 0;
                            v3_1.b = 0;
                            v3_1.i = 3;
                            if (com.yunke.helper.script.wechat.WechatSendMoneyScript.a.v(v1_6, 3, v2_2, v3_1) != v4_1) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                                return v4_1;
                            }
                        }
                    } else {
                        return v4_1;
                    }
                } else {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前执行对象异常，准备执行下一个");
                    kotlin.Unit v1_9 = p18.getId();
                    v3_1.i = 1;
                    if (this.v(v1_9, 3, "当前执行对象异常", v3_1) != v4_1) {
                    } else {
                        return v4_1;
                    }
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 2:
                v1_0 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v3_1.b);
                v5_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v2_1);
                return kotlin.Unit.INSTANCE;
            case 4:
                v1_0 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v3_1.b);
                v5_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 5:
                v1_4 = v3_1.e;
                v5_2 = ((kotlin.jvm.internal.Ref$IntRef) v3_1.b);
                v11_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 6:
                v1_4 = v3_1.f;
                v5_3 = v3_1.e;
                v11_2 = ((java.util.Iterator) v3_1.c);
                v12_4 = ((kotlin.jvm.internal.Ref$IntRef) v3_1.b);
                v13_3 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 7:
                v1_4 = v3_1.f;
                v5_3 = v3_1.e;
                java.util.Iterator v11_6 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v3_1.d);
                java.util.Iterator v12_10 = ((java.util.Iterator) v3_1.c);
                v13_4 = ((kotlin.jvm.internal.Ref$IntRef) v3_1.b);
                v14_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v12_5 = v11_6;
                v11_2 = v12_10;
                break;
            case 8:
                v1_4 = v3_1.f;
                v5_3 = v3_1.e;
                v11_2 = ((java.util.Iterator) v3_1.c);
                v12_4 = ((kotlin.jvm.internal.Ref$IntRef) v3_1.b);
                v13_3 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v19_2 = 1;
                break;
            case 9:
                v1_4 = v3_1.f;
                v5_3 = v3_1.e;
                v11_2 = ((java.util.Iterator) v3_1.c);
                v12_4 = ((kotlin.jvm.internal.Ref$IntRef) v3_1.b);
                v13_3 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v19_2 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object o(String p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$i)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$i(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$i) p15);
            com.yunke.rpa.uni.UiObject v1_3 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$i) p15).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$i) p15).d = (v1_3 - -2147483648);
            }
        }
        int v7;
        int v4_0 = v0_3;
        String v15_2 = v4_0.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4_0.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v15_2);
            String v15_5 = com.yunke.rpa.api.By.a.q("android.widget.EditText").P(2000);
            if (v15_5 == null) {
                return "查找输入框失败";
            } else {
                v4_0.a = p14;
                v4_0.d = 1;
                v15_2 = v15_5.N0(p14, v4_0);
                if (v15_2 != v0_1) {
                    ((Boolean) v15_2).getClass();
                    String v15_8 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    com.yunke.rpa.uni.UiObject v1_5 = new StringBuilder();
                    v1_5.append("正在搜索{");
                    v1_5.append(p14);
                    v1_5.append("}");
                    v15_8.f(v1_5.toString());
                    v4_0.a = 0;
                    v4_0.d = 2;
                    v7 = v4_0;
                    v15_2 = com.yunke.helper.script.util.WechatScriptUtil.q0(com.yunke.helper.script.util.WechatScriptUtil.a, p14, 0, 0, 0, 1, v7, 14, 0);
                    if (v15_2 != v0_1) {
                        com.yunke.rpa.uni.UiObject v1_9 = ((com.yunke.rpa.uni.UiObject) v15_2);
                        if (v1_9 == null) {
                            return "查找群组失败";
                        } else {
                            v7.d = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v7, 3, 0) != v0_1) {
                                v7.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v7) == v0_1) {
                                    return v0_1;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p14 = ((String) v4_0.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v15_2);
                    v7 = v4_0;
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v15_2);
                        v7 = v4_0;
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v15_2);
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object p(com.yunke.repository.model.BtyxSendMoneyPendingQueueModel p14, kotlin.coroutines.Continuation p15)
    {
        String v0_7;
        if (!(p15 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$j)) {
            v0_7 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$j(this, p15);
        } else {
            v0_7 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$j) p15);
            String v1_7 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$j) p15).f;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$j) p15).f = (v1_7 - -2147483648);
            }
        }
        String v1_8;
        int v14_7;
        String v1_1;
        com.yunke.helper.script.wechat.WechatSendMoneyScript$j v4 = v0_7;
        Object v15_8 = v4.d;
        String v0_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_4 = v4.f;
        if (v1_4 == null) {
            kotlin.ResultKt.throwOnFailure(v15_8);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---sendMoney--111");
            v4.a = this;
            v4.b = p14;
            v4.f = 1;
            v15_8 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "红包", 0, v4, 2, 0);
            if (v15_8 != v0_5) {
                v1_8 = this;
                if (((Boolean) v15_8).booleanValue()) {
                    v4.a = v1_8;
                    v4.b = p14;
                    v4.f = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_5) {
                        v4.a = v1_8;
                        v4.b = p14;
                        v4.f = 3;
                        v15_8 = v1_8.d(p14, v4);
                        if (v15_8 != v0_5) {
                            Object v15_21 = ((String) v15_8);
                            if (v15_21 == null) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---sendMoney--222");
                                v4.a = 0;
                                v4.b = 0;
                                v4.f = 4;
                                v15_8 = v1_8.r(p14, v4);
                                if (v15_8 != v0_5) {
                                    Object v15_1 = ((String) v15_8);
                                    if (v15_1 == null) {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---sendMoney--333");
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备输入密码请勿操作}");
                                        int v14_6 = com.yunke.common.utils.b0.h("key_wechat_pay_password", "");
                                        if (v14_6.length() == 0) {
                                            v14_6 = "565899";
                                        }
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_6, "getString(SP.KEY_WECHAT_…    .ifEmpty { \"565899\" }");
                                        v1_1 = v14_6;
                                        v14_7 = 0;
                                        if (v14_7 >= v1_1.length()) {
                                            return 0;
                                        } else {
                                            Object v15_14 = String.valueOf(((char) ((char) v1_1.charAt(v14_7))));
                                            v4.a = v1_1;
                                            v4.c = v14_7;
                                            v4.f = 5;
                                            if (com.yunke.helper.script.wechat.WechatSendMoneyScript.a.b(v15_14, v4) == v0_5) {
                                            }
                                        }
                                    } else {
                                        int v14_9 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                        String v0_3 = new StringBuilder();
                                        v0_3.append("红包发送失败：");
                                        v0_3.append(v15_1);
                                        v14_9.f(v0_3.toString());
                                        return v15_1;
                                    }
                                }
                            } else {
                                int v14_17 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                String v0_10 = new StringBuilder();
                                v0_10.append("专属好友查找失败：");
                                v0_10.append(v15_21);
                                v14_17.f(v0_10.toString());
                                return v15_21;
                            }
                        }
                    }
                } else {
                    return "查找红包按钮失败";
                }
            }
        } else {
            if (v1_4 == 1) {
                p14 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v4.b);
                v1_8 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_8);
            } else {
                if (v1_4 == 2) {
                    p14 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v4.b);
                    v1_8 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v15_8);
                } else {
                    if (v1_4 == 3) {
                        p14 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v4.b);
                        v1_8 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v15_8);
                    } else {
                        if (v1_4 == 4) {
                            kotlin.ResultKt.throwOnFailure(v15_8);
                        } else {
                            if (v1_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v14_7 = v4.c;
                                v1_1 = ((CharSequence) v4.a);
                                kotlin.ResultKt.throwOnFailure(v15_8);
                                v14_7++;
                            }
                        }
                    }
                }
            }
        }
        return v0_5;
    }

    public final Object q(String p22, long p23, kotlin.coroutines.Continuation p25)
    {
        String v1_1;
        if (!(p25 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$k)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$k(this, p25);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$k) p25);
            com.yunke.helper.script.wechat.WechatSendMoneyScript v2_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$k) p25).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$k) p25).e = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatSendMoneyScript$k v6_0 = v1_1;
        long v3_5;
        Object v0_8;
        long v3_2;
        Object v0_28;
        Object v5_10;
        Object v5_6;
        Object v0_7 = v6_0.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_7);
                v0_28 = p22;
                v6_0.a = p22;
                v3_5 = p23;
                v6_0.b = p23;
                v6_0.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v1_2) {
                    Object v5_19 = com.yunke.rpa.api.By.a.z("切换到按住说话").P(1000);
                    if (v5_19 == null) {
                        v5_10 = v0_28;
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将发送语音内容");
                        v6_0.a = v5_10;
                        v6_0.b = v3_5;
                        v6_0.e = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v1_2) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在录制语音，请保持周边环境安静");
                            Object v0_6 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("按住 说话").w0(1);
                            v6_0.a = v5_10;
                            v6_0.b = v3_5;
                            v6_0.e = 4;
                            v0_7 = v0_6.l0(2000, v6_0);
                            if (v0_7 != v1_2) {
                                v0_8 = ((com.yunke.rpa.uni.UiObject) v0_7);
                                if (v0_8 != null) {
                                    Object v9_0 = v5_10;
                                    if (v0_8 != null) {
                                        long v3_0 = (v3_5 + ((long) 1800));
                                        Object v5_2 = new StringBuilder();
                                        v5_2.append("---正在录制语音，长按时长--");
                                        v5_2.append(v3_0);
                                        com.yunke.util.j.d(v5_2.toString());
                                        Object v0_15 = v0_8.l();
                                        int v7_8 = v0_15.centerX();
                                        Object v0_16 = v0_15.centerY();
                                        v6_0.a = v9_0;
                                        v6_0.b = v3_0;
                                        v6_0.e = 6;
                                        com.yunke.helper.script.wechat.WechatSendMoneyScript$k v8_1 = v6_0;
                                        com.yunke.helper.script.wechat.WechatSendMoneyScript$k v6_1 = v3_0;
                                        v3_2 = v6_1;
                                        v6_0 = v8_1;
                                        if (com.yunke.rpa.api.By.a.S(v7_8, v0_16, v6_1, v8_1) != v1_2) {
                                            v5_6 = v9_0;
                                            Object v0_18 = kotlinx.coroutines.Dispatchers.getMain();
                                            int v7_10 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$l(v5_6, 0);
                                            v6_0.a = 0;
                                            v6_0.b = v3_2;
                                            v6_0.e = 7;
                                            if (kotlinx.coroutines.BuildersKt.withContext(v0_18, v7_10, v6_0) != v1_2) {
                                                long v3_4 = (v3_2 + ((long) 2000));
                                                v6_0.e = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(v3_4, v6_0) != v1_2) {
                                                    return 0;
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "没找到按住说话按钮2");
                                        return "找不到按住 说话按钮";
                                    }
                                } else {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "没找到按住说话按钮1");
                                    Object v0_14 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("按住说话").w0(1);
                                    v6_0.a = v5_10;
                                    v6_0.b = v3_5;
                                    v6_0.e = 5;
                                    v0_7 = v0_14.l0(2000, v6_0);
                                    if (v0_7 != v1_2) {
                                        v0_8 = ((com.yunke.rpa.uni.UiObject) v0_7);
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        v6_0.a = v0_28;
                        v6_0.b = v3_5;
                        v6_0.e = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v5_19, 0, 0, v6_0, 3, 0) != v1_2) {
                            v5_10 = v0_28;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v3_5 = v6_0.b;
                Object v5_15 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v0_28 = v5_15;
                break;
            case 2:
                v3_5 = v6_0.b;
                v5_10 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 3:
                v3_5 = v6_0.b;
                v5_10 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 4:
                v3_5 = v6_0.b;
                v5_10 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 5:
                v3_5 = v6_0.b;
                v5_10 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 6:
                v3_2 = v6_0.b;
                v5_6 = ((String) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 7:
                v3_2 = v6_0.b;
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_7);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    public final Object r(com.yunke.repository.model.BtyxSendMoneyPendingQueueModel p18, kotlin.coroutines.Continuation p19)
    {
        String v1_1;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$m)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$m(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$m) p19);
            com.yunke.helper.script.wechat.WechatSendMoneyScript v2_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$m) p19).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$m) p19).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatSendMoneyScript$m v6 = v1_1;
        Object v0_53;
        int v3_21;
        int v13_0;
        Object v0_18;
        Object v0_10;
        Object v0_1 = v6.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---settingMoney--111");
                Object v0_57 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                long v7_9 = p18.getRedPacketAmount();
                int v3_27 = new StringBuilder();
                v3_27.append("准备设置红包金额{");
                v3_27.append(v7_9);
                v3_27.append("}");
                v0_57.f(v3_27.toString());
                v0_53 = p18;
                v6.a = p18;
                v6.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                    int v3_32 = com.yunke.rpa.api.By.a.q("android.widget.EditText").n0("¥0.00");
                    v6.a = v0_53;
                    v6.d = 2;
                    int v3_33 = v3_32.l0(2000, v6);
                    if (v3_33 != v1_2) {
                        v3_21 = v0_53;
                        v0_1 = v3_33;
                        Object v0_58 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        if (v0_58 == null) {
                            return "未找到输入框";
                        } else {
                            int v3_0 = String.valueOf(v3_21.getRedPacketAmount());
                            v6.a = 0;
                            v6.d = 3;
                            v0_1 = v0_58.N0(v3_0, v6);
                            if (v0_1 != v1_2) {
                                ((Boolean) v0_1).getClass();
                                v6.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(500, v6) != v1_2) {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---settingMoney--222");
                                    Object v0_9 = com.yunke.rpa.api.By.a.q("Button").n0("塞钱进红包");
                                    v6.d = 5;
                                    v0_1 = v0_9.l0(2000, v6);
                                    if (v0_1 != v1_2) {
                                        int v3_6 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                        if (v3_6 == 0) {
                                            v13_0 = 2000;
                                            v0_10 = 0;
                                            if (v0_10 != null) {
                                                v6.d = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v1_2) {
                                                    Object v0_17 = com.yunke.rpa.api.By.a.D("付款方式").m("android.widget.Button");
                                                    v6.d = 8;
                                                    v0_1 = v0_17.l0(v13_0, v6);
                                                    if (v0_1 != v1_2) {
                                                        v0_18 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                        if (v0_18 != null) {
                                                            if (v0_18 != null) {
                                                                if (v0_18 != null) {
                                                                } else {
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---settingMoney--555");
                                                                    Object v0_37 = com.yunke.rpa.api.By.a.A("零钱不足").w0(1);
                                                                    v6.d = 13;
                                                                    v0_1 = v0_37.l0(500, v6);
                                                                    if (v0_1 != v1_2) {
                                                                        if (((com.yunke.rpa.uni.UiObject) v0_1) == null) {
                                                                            Object v0_41 = com.yunke.rpa.api.By.a.R0("立即上传").w0(1);
                                                                            v6.d = 14;
                                                                            v0_1 = v0_41.l0(500, v6);
                                                                            if (v0_1 != v1_2) {
                                                                                if (((com.yunke.rpa.uni.UiObject) v0_1) == null) {
                                                                                    Object v0_45 = com.yunke.rpa.api.By.a.S0("可用余额不足").w0(1);
                                                                                    v6.d = 15;
                                                                                    v0_1 = v0_45.l0(500, v6);
                                                                                    if (v0_1 != v1_2) {
                                                                                        if (((com.yunke.rpa.uni.UiObject) v0_1) == null) {
                                                                                        } else {
                                                                                            return "可用余额不足";
                                                                                        }
                                                                                    } else {
                                                                                        return v1_2;
                                                                                    }
                                                                                } else {
                                                                                    return "未实名";
                                                                                }
                                                                            } else {
                                                                                return v1_2;
                                                                            }
                                                                        } else {
                                                                            return "零钱不足";
                                                                        }
                                                                    } else {
                                                                        return v1_2;
                                                                    }
                                                                }
                                                            } else {
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---settingMoney--444");
                                                                v6.d = 11;
                                                                if (kotlinx.coroutines.DelayKt.delay(v13_0, v6) != v1_2) {
                                                                    Object v0_32 = com.yunke.rpa.api.By.a.D("付款方式").w0(1);
                                                                    v6.d = 12;
                                                                    v0_1 = v0_32.l0(500, v6);
                                                                    if (v0_1 != v1_2) {
                                                                        v0_18 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                    } else {
                                                                        return v1_2;
                                                                    }
                                                                } else {
                                                                    return v1_2;
                                                                }
                                                            }
                                                        } else {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---settingMoney--333");
                                                            v6.d = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(v13_0, v6) != v1_2) {
                                                                Object v0_25 = com.yunke.rpa.api.By.a.D("付款方式").w0(1);
                                                                v6.d = 10;
                                                                v0_1 = v0_25.l0(v13_0, v6);
                                                                if (v0_1 != v1_2) {
                                                                    v0_18 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                } else {
                                                                    return v1_2;
                                                                }
                                                            } else {
                                                                return v1_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v1_2;
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            } else {
                                                return "未找到塞钱进红包";
                                            }
                                        } else {
                                            v6.d = 6;
                                            v13_0 = 2000;
                                            if (com.yunke.rpa.uni.UiObject.B(v3_6, 0, 0, v6, 3, 0) != v1_2) {
                                                v0_10 = kotlin.Unit.INSTANCE;
                                            } else {
                                                return v1_2;
                                            }
                                        }
                                    } else {
                                        return v1_2;
                                    }
                                } else {
                                    return v1_2;
                                }
                            } else {
                                return v1_2;
                            }
                        }
                    } else {
                        return v1_2;
                    }
                } else {
                    return v1_2;
                }
            case 1:
                int v3_23 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_53 = v3_23;
                break;
            case 2:
                v3_21 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_0 = 2000;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_0 = 2000;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_0 = 2000;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_0 = 2000;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_0 = 2000;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---settingMoney--666");
        return 0;
    }

    public final Object s(kotlin.coroutines.Continuation p18)
    {
        com.yunke.helper.script.wechat.WechatSendMoneyScript v2_0;
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$n)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$n(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$n) p18);
            com.yunke.helper.script.wechat.WechatSendMoneyScript v2_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$n) p18).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$n) p18).e = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.wechat.WechatSendMoneyScript v9_4;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v4_1;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v9_2;
        Object v0_2;
        com.yunke.helper.script.wechat.WechatSendMoneyScript v4_3;
        Object v0_3 = v1_1.c;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatSendMoneyScript v4_0 = v1_1.e;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_3);
            v2_0.m();
            v4_1 = v2_0;
            v0_2 = 1;
            if (v0_2 == null) {
                return kotlin.Unit.INSTANCE;
            } else {
                com.yunke.helper.script.wechat.WechatSendMoneyScript v9_8 = new com.yunke.repository.model.BtyxQueueIdBody(0, 0, kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                v1_1.a = v4_1;
                v1_1.b = v0_2;
                v1_1.e = 1;
                com.yunke.helper.script.wechat.WechatSendMoneyScript v9_9 = v4_1.f(v9_8, v1_1);
                if (v9_9 != v3_0) {
                    v9_2 = v0_2;
                    v0_3 = v9_9;
                    Object v0_7 = ((java.util.List) v0_3);
                    if ((v0_7 != null) && (!v0_7.isEmpty())) {
                        Object v0_9 = ((com.yunke.repository.model.BtyxSendMoneyPendingQueueModel) kotlin.collections.CollectionsKt.first(v0_7));
                        v1_1.a = v4_1;
                        v1_1.b = v9_2;
                        v1_1.e = 2;
                        if (v4_1.n(v0_9, v1_1) != v3_0) {
                            v9_4 = v4_1;
                            v4_3 = v9_2;
                            v1_1.a = v9_4;
                            v1_1.b = v4_3;
                            v1_1.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                String v13 = v1_1;
                                v13.a = v9_4;
                                v13.b = v4_3;
                                v13.e = 4;
                                if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v13, 2, 0) != v3_0) {
                                    v1_1 = v13;
                                    v0_2 = v4_3;
                                    v4_1 = v9_4;
                                }
                            }
                        }
                    } else {
                        v0_2 = 0;
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                com.yunke.helper.script.wechat.WechatSendMoneyScript v4_2 = v1_1.b;
                com.yunke.helper.script.wechat.WechatSendMoneyScript v9_1 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v9_2 = v4_2;
                v4_1 = v9_1;
            } else {
                if (v4_0 == 2) {
                    v4_3 = v1_1.b;
                    v9_4 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                } else {
                    if (v4_0 == 3) {
                        v4_3 = v1_1.b;
                        v9_4 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_3);
                    } else {
                        if (v4_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v4_3 = v1_1.b;
                            v9_4 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_3);
                        }
                    }
                }
            }
        }
        return v3_0;
    }

    public final Object t(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.wechat.WechatSendMoneyScript$o)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$o(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$o) p11);
            Object v1_4 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript$o) p11).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMoneyScript$o) p11).d = (v1_4 - -2147483648);
            }
        }
        Object v1_2;
        Object v1_8;
        com.yunke.helper.script.wechat.WechatSendMoneyScript$o v4 = v0_3;
        Object v11_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            if (com.yunke.helper.util.g.P()) {
                v4.a = this;
                v4.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                    v1_2 = this;
                    Object v11_5 = kotlinx.coroutines.Dispatchers.getMain();
                    int v5_3 = new com.yunke.helper.script.wechat.WechatSendMoneyScript$p(0);
                    v4.a = v1_2;
                    v4.d = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v11_5, v5_3, v4) != v0_1) {
                        Object v11_7 = v1_2;
                        v4.a = v11_7;
                        v4.d = 3;
                        Object v1_7 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v4, 2, 0);
                        if (v1_7 != v0_1) {
                            v1_8 = v11_7;
                            v11_1 = v1_7;
                            if (((Boolean) v11_1).booleanValue()) {
                                v4.a = 0;
                                v4.d = 4;
                                if (v1_8.s(v4) == v0_1) {
                                    return v0_1;
                                }
                            } else {
                                return "返回微信首页失败";
                            }
                        }
                    }
                }
            } else {
                com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                return "当前系统不适配，请联系管理员";
            }
        } else {
            if (v1_1 == 1) {
                v1_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 == 2) {
                    v1_2 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v1_1 == 3) {
                        v1_8 = ((com.yunke.helper.script.wechat.WechatSendMoneyScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v11_1);
                        }
                    }
                }
            }
        }
        return "";
    }

    public final void u(String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "ids");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "message");
        com.yunke.common.net.r v0_4 = com.yunke.helper.script.Script.a.n();
        com.yunke.repository.model.UpdateBtyxQueueIdBody v1_4 = new StringBuilder();
        v1_4.append("---updateBtyxPendingErrorQueue---");
        v1_4.append(p4);
        v1_4.append("----");
        v1_4.append(p5);
        com.yunke.util.j.c(v0_4, v1_4.toString());
        com.yunke.common.net.d.witchNewWxz().k2(new com.yunke.repository.model.UpdateBtyxQueueIdBody(p4, 2, p5)).enqueue(new com.yunke.helper.script.wechat.WechatSendMoneyScript$updateBtyxPendingErrorQueue$1());
        return;
    }

    public final Object v(String p6, int p7, String p8, kotlin.coroutines.Continuation p9)
    {
        kotlinx.coroutines.CoroutineDispatcher v0_1 = com.yunke.helper.script.Script.a.n();
        com.yunke.helper.script.wechat.WechatSendMoneyScript$updateBtyxPendingQueue$2 v1_3 = System.currentTimeMillis();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---updateBtyxPendingQueue---");
        v3_1.append(p6);
        v3_1.append("--");
        v3_1.append(p7);
        v3_1.append("--");
        v3_1.append(p8);
        v3_1.append("---");
        v3_1.append(v1_3);
        com.yunke.util.j.c(v0_1, v3_1.toString());
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.wechat.WechatSendMoneyScript$updateBtyxPendingQueue$2(p6, p7, p8, 0), p9);
    }
}
