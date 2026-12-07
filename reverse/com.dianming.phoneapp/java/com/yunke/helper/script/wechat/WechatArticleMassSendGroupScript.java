package com.yunke.helper.script.wechat;
public final class WechatArticleMassSendGroupScript {
    public static final com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript a;
    private static java.util.List b;
    private static Boolean c;
    private static int d;
    private static java.util.List e;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState f;
    public static final int g;

    static WechatArticleMassSendGroupScript()
    {
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.a = new com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript();
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.c = Boolean.FALSE;
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.f = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.g = 8;
        return;
    }

    private WechatArticleMassSendGroupScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript p0, com.yunke.common.net.entity.TaskEntity p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.c(p1, p2, p3);
    }

    private final Object c(com.yunke.common.net.entity.TaskEntity p24, boolean p25, kotlin.coroutines.Continuation p26)
    {
        String v2_1;
        if (!(p26 instanceof com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$a)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$a(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$a) p26);
            Object v3_2 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$a) p26).i;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$a) p26).i = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v14_1;
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v4_3;
        Object v1_2;
        int v6_5;
        com.yunke.rpa.uni.UiObject v12_0;
        int v6_1;
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v4_0;
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v5_2;
        com.yunke.rpa.uni.UiObject v12_1;
        com.yunke.rpa.uni.UiObject v26_1;
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v4_1;
        com.yunke.common.net.entity.TaskEntity v13_3;
        com.yunke.rpa.uni.UiObject v26_2;
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v14_0;
        com.yunke.rpa.uni.UiObject v12_2;
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v15_0;
        com.yunke.common.net.entity.TaskEntity v13_4;
        Object v1_1 = v2_1.g;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v7_0 = 0;
        StringBuilder v10_3 = 1;
        switch (v2_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                if (p25) {
                    com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.f);
                }
                Object v1_50 = com.yunke.rpa.api.By.a.q("ListView").w0(1);
                v2_1.a = this;
                v4_0 = p24;
                v2_1.b = p24;
                v2_1.i = 1;
                v1_1 = v1_50.l0(2000, v2_1);
                if (v1_1 != v3_1) {
                    v12_0 = this;
                    v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                    if ((v1_2 != null) && (v1_2.p() > 0)) {
                        if (v1_2 != null) {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----chooseGroup---333");
                            v13_3 = v1_2;
                            v14_0 = v4_0;
                            v4_1 = v1_2.p();
                            v6_5 = 0;
                            v15_0 = v12_0;
                            if (v6_5 >= v4_1) {
                                v26_1 = v10_3;
                                v2_1.a = v15_0;
                                v2_1.b = v14_0;
                                v2_1.c = 0;
                                v2_1.d = 0;
                                v2_1.i = 8;
                                v1_1 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.y(v13_3, com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.f, v2_1);
                                if (v1_1 != v3_1) {
                                    v4_3 = v14_0;
                                    if (!((Boolean) v1_1).booleanValue()) {
                                        if (com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.d != 0) {
                                            v2_1.a = 0;
                                            v2_1.b = 0;
                                            v2_1.i = 11;
                                            Object v1_15 = v15_0.d(v2_1);
                                            if (v1_15 != v3_1) {
                                                return v1_15;
                                            } else {
                                            }
                                        } else {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---没数据了，一个没选，返回首页然后结束---");
                                            com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.c = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v26_1);
                                            return 0;
                                        }
                                    } else {
                                        v2_1.a = v15_0;
                                        v2_1.b = v4_3;
                                        v2_1.i = 9;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                            v5_2 = v15_0;
                                            v2_1.a = 0;
                                            v2_1.b = 0;
                                            v2_1.i = 10;
                                            if (v5_2.c(v4_3, 0, v2_1) != v3_1) {
                                                return 0;
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                if (com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.d < 9) {
                                    v12_1 = v13_3.o(v6_5);
                                    if (v12_1 == null) {
                                        v26_2 = v10_3;
                                        v6_5++;
                                        v10_3 = v26_2;
                                        v7_0 = 0;
                                    } else {
                                        Object v1_24 = com.yunke.rpa.api.By.a;
                                        v26_2 = v10_3;
                                        if (v12_1.N(v1_24.q("CheckBox").l(v7_0)) == null) {
                                        } else {
                                            Object v1_27;
                                            Object v1_26 = v12_1.N(v1_24.q("TextView"));
                                            if (v1_26 == null) {
                                                v1_27 = 0;
                                            } else {
                                                v1_27 = v1_26.getText();
                                            }
                                            if ((v1_27 != null) && (v1_27.length() != 0)) {
                                                StringBuilder v10_7 = com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.b;
                                                if (v10_7 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("sendList");
                                                    v10_7 = 0;
                                                }
                                                if (v10_7.contains(v1_27.toString())) {
                                                } else {
                                                    com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v7_4 = com.yunke.helper.script.Script.a.n();
                                                    StringBuilder v10_9 = new StringBuilder();
                                                    v10_9.append("-----groupName---");
                                                    v10_9.append(v1_27);
                                                    com.yunke.util.j.c(v7_4, v10_9.toString());
                                                    com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v7_5 = com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.b;
                                                    if (v7_5 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("sendList");
                                                        v7_5 = 0;
                                                    }
                                                    v7_5.add(v1_27.toString());
                                                    int v8_4 = v14_0.getSearchType();
                                                    Object v1_28 = v1_27.toString();
                                                    v2_1.a = v15_0;
                                                    v2_1.b = v14_0;
                                                    v2_1.c = v13_3;
                                                    v2_1.d = v12_1;
                                                    v2_1.e = v6_5;
                                                    v2_1.f = v4_1;
                                                    v2_1.i = 5;
                                                    v1_1 = com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.a.h(v8_4, v1_28, v2_1);
                                                    if (v1_1 != v3_1) {
                                                        int v17 = v12_1;
                                                        if (!((Boolean) v1_1).booleanValue()) {
                                                            String v20_0 = v2_1;
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前条件不满足");
                                                            v2_1 = v20_0;
                                                        } else {
                                                            v2_1.a = v15_0;
                                                            v2_1.b = v14_0;
                                                            v2_1.c = v13_3;
                                                            v2_1.d = 0;
                                                            v2_1.e = v6_5;
                                                            v2_1.f = v4_1;
                                                            v2_1.i = 6;
                                                            String v20_1 = v2_1;
                                                            if (com.yunke.rpa.uni.UiObject.B(v17, 0, 0, v20_1, 3, 0) != v3_1) {
                                                                v12_2 = v13_3;
                                                                v13_4 = v14_0;
                                                                v14_1 = v15_0;
                                                                v2_1 = v20_1;
                                                                com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.d = (com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.d + 1);
                                                                v2_1.a = v14_1;
                                                                v2_1.b = v13_4;
                                                                v2_1.c = v12_2;
                                                                v2_1.e = v6_5;
                                                                v2_1.f = v4_1;
                                                                v2_1.i = 7;
                                                                if (kotlinx.coroutines.DelayKt.delay(500, v2_1) != v3_1) {
                                                                    v15_0 = v14_1;
                                                                    v14_0 = v13_4;
                                                                    v13_3 = v12_2;
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        }
                                    }
                                } else {
                                    v2_1.a = 0;
                                    v2_1.b = 0;
                                    v2_1.c = 0;
                                    v2_1.d = 0;
                                    v2_1.i = 4;
                                    Object v1_40 = v15_0.d(v2_1);
                                    if (v1_40 != v3_1) {
                                        return v1_40;
                                    } else {
                                    }
                                }
                            }
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----chooseGroup---2222");
                            com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.c = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            return "暂无群组数据";
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----chooseGroup---1111");
                        v2_1.a = v12_0;
                        v2_1.b = v4_0;
                        v2_1.i = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                            Object v1_9 = com.yunke.rpa.api.By.a.q("ListView").w0(1);
                            v2_1.a = v12_0;
                            v2_1.b = v4_0;
                            v2_1.i = 3;
                            v1_1 = v1_9.l0(2000, v2_1);
                            if (v1_1 != v3_1) {
                                v6_1 = v12_0;
                                v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                v12_0 = v6_1;
                            } else {
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v4_0 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                v12_0 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                v4_0 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                v12_0 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v4_0 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                v6_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return v1_1;
            case 5:
                v4_1 = v2_1.f;
                v6_5 = v2_1.e;
                v12_1 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                v13_3 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                v14_0 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                v15_0 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v26_2 = 1;
                break;
            case 6:
                v4_1 = v2_1.f;
                v6_5 = v2_1.e;
                v12_2 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                v13_4 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v26_2 = 1;
                break;
            case 7:
                v4_1 = v2_1.f;
                v6_5 = v2_1.e;
                v12_2 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                v13_4 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v26_2 = 1;
                break;
            case 8:
                v4_3 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                int v6_9 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15_0 = v6_9;
                v26_1 = 1;
                break;
            case 9:
                v4_3 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                v5_2 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return 0;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return v1_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    public final Object b(com.yunke.common.net.entity.TaskEntity p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----chooseGroup---");
        return this.c(p3, 1, p4);
    }

    public final Object d(kotlin.coroutines.Continuation p13)
    {
        String v0_4;
        if (!(p13 instanceof com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$b)) {
            v0_4 = new com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$b(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$b) p13);
            kotlin.Unit v1_13 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$b) p13).d;
            if ((v1_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$b) p13).d = (v1_13 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$b v4 = v0_4;
        String v13_3;
        String v13_26;
        String v13_31;
        kotlin.Unit v1_12;
        String v13_11;
        String v13_2 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_2);
                String v13_24 = com.yunke.rpa.api.By.a.q("Button").n0("导入").C(1);
                v4.a = this;
                v4.d = 1;
                v13_2 = v13_24.l0(1000, v4);
                if (v13_2 != v0_1) {
                    v1_12 = this;
                    String v13_25 = ((com.yunke.rpa.uni.UiObject) v13_2);
                    if (v13_25 == null) {
                        v13_26 = 0;
                        if (v13_26 != null) {
                            v4.a = 0;
                            v4.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                v4.d = 4;
                                v13_2 = com.yunke.helper.script.util.WechatScriptUtil.a.F(v4);
                                if (v13_2 != v0_1) {
                                    kotlin.Unit v1_19 = ((com.yunke.rpa.uni.UiObject) v13_2);
                                    if (v1_19 == null) {
                                        v13_31 = 0;
                                        if (v13_31 != null) {
                                            v4.d = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                                v4.d = 7;
                                                v13_2 = com.yunke.helper.script.util.WechatScriptUtil.a.F(v4);
                                                if (v13_2 != v0_1) {
                                                    kotlin.Unit v1_3 = ((com.yunke.rpa.uni.UiObject) v13_2);
                                                    if (v1_3 == null) {
                                                        v13_3 = 0;
                                                        if (v13_3 != null) {
                                                            v4.d = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                                                String v13_10 = com.yunke.rpa.api.By.a.R0("发送").m("Button");
                                                                v4.d = 10;
                                                                v13_2 = v13_10.l0(2000, v4);
                                                                if (v13_2 != v0_1) {
                                                                    kotlin.Unit v1_8 = ((com.yunke.rpa.uni.UiObject) v13_2);
                                                                    if (v1_8 == null) {
                                                                        v13_11 = 0;
                                                                    } else {
                                                                        v4.d = 11;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 3, 0) != v0_1) {
                                                                            v13_11 = kotlin.Unit.INSTANCE;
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
                                                            return "找不到发送按钮2";
                                                        }
                                                    } else {
                                                        v4.d = 8;
                                                        if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v4, 3, 0) != v0_1) {
                                                            v13_3 = kotlin.Unit.INSTANCE;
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
                                            return "找不到发送按钮";
                                        }
                                    } else {
                                        v4.d = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_19, 0, 0, v4, 3, 0) != v0_1) {
                                            v13_31 = kotlin.Unit.INSTANCE;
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
                            com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.c = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            return "没有找到导入按钮";
                        }
                    } else {
                        v4.a = v1_12;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v13_25, 0, 0, v4, 3, 0) != v0_1) {
                            v13_26 = kotlin.Unit.INSTANCE;
                        } else {
                            return v0_1;
                        }
                    }
                } else {
                    return v0_1;
                }
            case 1:
                v1_12 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v13_2);
                break;
            case 3:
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
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v13_2);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v13_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v13_11 != null) {
            return 0;
        } else {
            return "找不到弹窗发送按钮";
        }
    }

    public final Object e(int p17, String p18, kotlin.coroutines.Continuation p19)
    {
        int v1_1;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$c)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$c(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$c) p19);
            com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v2_2 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$c) p19).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$c) p19).f = (v2_2 - -2147483648);
            }
        }
        String v4_2;
        int v1_2;
        IllegalStateException v0_2;
        String v4_1;
        int v9_0;
        int v9_1;
        com.yunke.rpa.uni.UiObject v10_1;
        IllegalStateException v0_1 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v1_1.f;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            v0_2 = p17;
            v4_1 = v1_1;
            v9_0 = 0;
            v1_2 = p18;
            if (v9_0 >= v0_2) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                v4_1.c = v1_2;
                v4_1.a = v0_2;
                v4_1.b = v9_0;
                v4_1.f = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, v4_1) != v3_0) {
                    v10_1 = v1_2;
                    v1_1 = v4_1;
                    v4_2 = v9_0;
                    v9_1 = v0_2;
                    IllegalStateException v0_7 = com.yunke.rpa.api.By.a.q("TextView").n0(v10_1);
                    v1_1.c = v10_1;
                    v1_1.a = v9_1;
                    v1_1.b = v4_2;
                    v1_1.f = 2;
                    v0_1 = v0_7.l0(1000, v1_1);
                    if (v0_1 == v3_0) {
                        return v3_0;
                    } else {
                        String v13 = v1_1;
                        v1_2 = v10_1;
                        com.yunke.rpa.uni.UiObject v10_4 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        if (v10_4 == null) {
                            v9_0 = (v4_2 + 1);
                            v0_2 = v9_1;
                            v4_1 = v13;
                        } else {
                            v13.c = 0;
                            v13.f = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v10_4, 0, 0, v13, 3, 0) == v3_0) {
                                return v3_0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = v1_1.b;
                v9_1 = v1_1.a;
                v10_1 = ((String) v1_1.c);
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                if (v4_0 == 2) {
                    v4_2 = v1_1.b;
                    v9_1 = v1_1.a;
                    v10_1 = ((String) v1_1.c);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                } else {
                    if (v4_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v0_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final void f(String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "condition");
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.b = new java.util.ArrayList();
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.e = new java.util.ArrayList();
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.c = Boolean.FALSE;
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.d = 0;
        int v1 = 0;
        if (!android.text.TextUtils.isEmpty(p11)) {
            String v0_3 = com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.e;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupNameList");
                v0_3 = 0;
            }
            v0_3.addAll(kotlin.text.StringsKt.split$default(p11, new String[] {","}), 0, 0, 6, 0));
        }
        java.util.List v11_3 = com.yunke.helper.script.Script.a.n();
        String v0_6 = com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.e;
        if (v0_6 != null) {
            v1 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupNameList");
        }
        String v0_8 = new StringBuilder();
        v0_8.append("--groupNameList--");
        v0_8.append(v1);
        com.yunke.util.j.c(v11_3, v0_8.toString());
        return;
    }

    public final void g()
    {
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.d = 0;
        return;
    }

    public final Object h(int p5, String p6, kotlin.coroutines.Continuation p7)
    {
        int v0 = 0;
        if (!kotlin.text.StringsKt.isBlank(p6)) {
            int v7_3 = com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.e;
            java.util.List v2 = 0;
            if (v7_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupNameList");
                v7_3 = 0;
            }
            if (!v7_3.isEmpty()) {
                if (p5 != null) {
                    if (p5 == 1) {
                        Boolean v5_1 = com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.e;
                        if (v5_1 != null) {
                            v2 = v5_1;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupNameList");
                        }
                        v0 = v2.contains(p6);
                    } else {
                        if (p5 == 2) {
                            Boolean v5_2 = com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.e;
                            if (v5_2 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupNameList");
                                v5_2 = 0;
                            }
                            if ((v5_2 == null) || (!v5_2.isEmpty())) {
                                Boolean v5_3 = v5_2.iterator();
                                while (v5_3.hasNext()) {
                                    if (kotlin.text.StringsKt.contains$default(p6, ((String) v5_3.next()), 0, 2, 0)) {
                                    }
                                }
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
                            }
                        } else {
                            Boolean v5_4 = com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.e;
                            if (v5_4 != null) {
                                v2 = v5_4;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupNameList");
                            }
                            if (v2.contains(p6)) {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
                            }
                        }
                        v0 = 1;
                    }
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object i(com.yunke.common.net.entity.TaskEntity p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$d)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$d(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$d) p15);
            com.yunke.rpa.api.By v1_4 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$d) p15).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$d) p15).d = (v1_4 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v15_6;
        String v14_4;
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$d v6 = v0_3;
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
                        int v3_5 = new StringBuilder();
                        v3_5.append("--rv.childCount--");
                        v3_5.append(v2_5);
                        com.yunke.util.j.c(v1_9, v3_5.toString());
                        com.yunke.rpa.uni.UiObject v15_12 = v15_6.o((v15_6.getChildCount() - 1));
                        if (v15_12 != null) {
                            com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
                            int v2_1 = v1_1.q("TextView");
                            String v14_1 = p14.getTitle();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_1, "taskEntity.title");
                            if (v15_12.N(v2_1.n0(v14_1)) == null) {
                                v14_4 = 0;
                                if (v14_4 == null) {
                                    return "暂未找到对应文章";
                                }
                            } else {
                                String v14_5 = v15_12.l();
                                int v2_2 = v14_5.centerX();
                                int v3_1 = v14_5.centerY();
                                v6.a = 0;
                                v6.d = 4;
                                if (v1_1.S(v2_2, v3_1, 3000, v6) != v0_1) {
                                    v6.d = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v0_1) {
                                        v14_4 = kotlin.Unit.INSTANCE;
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
                p14 = ((com.yunke.common.net.entity.TaskEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
            } else {
                if (v1_2 == 2) {
                    p14 = ((com.yunke.common.net.entity.TaskEntity) v6.a);
                    kotlin.ResultKt.throwOnFailure(v15_1);
                } else {
                    if (v1_2 == 3) {
                        p14 = ((com.yunke.common.net.entity.TaskEntity) v6.a);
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

    public final Object j(com.yunke.common.net.entity.TaskEntity p24, kotlin.coroutines.Continuation p25)
    {
        Object v1_1;
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v2_0;
        if (!(p25 instanceof com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$e)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$e(this, p25);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$e) p25);
            com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v2_2 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$e) p25).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$e) p25).e = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Object v5_27;
        Object v0_12;
        int v13_0;
        boolean v4_1;
        int v15_0;
        Object v5_12;
        Object v0_1;
        String v24_1;
        Object v5_16;
        Object v0_2;
        Object v5_0;
        Object v5_22;
        int v13_1;
        int v14_1;
        Object v5_6;
        Object v0_3 = v1_1.c;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v6_0 = "选择群聊";
        int v9_0 = 1;
        int v10_0 = "TextView";
        switch (v1_1.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_2 = p24;
                v14_1 = v2_0;
                v1_1.a = v14_1;
                v1_1.b = v0_2;
                v1_1.e = v9_0;
                boolean v4_7 = v14_1.i(v0_2, v1_1);
                if (v4_7 != v3_0) {
                    v4_1 = v0_2;
                    v0_3 = v4_7;
                    Object v0_4 = ((String) v0_3);
                    if (v0_4 == null) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在分享中，请勿操作");
                        Object v0_9 = com.yunke.rpa.api.By.a.q(v10_0).n0("转发");
                        v1_1.a = v14_1;
                        v1_1.b = v4_1;
                        v1_1.e = 2;
                        int v15_4 = v14_1;
                        v0_3 = v0_9.l0(5000, v1_1);
                        if (v0_3 != v3_0) {
                            v13_1 = v15_4;
                            Object v0_10 = ((com.yunke.rpa.uni.UiObject) v0_3);
                            if (v0_10 == null) {
                                v14_1 = v13_1;
                                v0_12 = 0;
                                if (v0_12 != null) {
                                    v1_1.a = v14_1;
                                    v1_1.b = v4_1;
                                    v1_1.e = 4;
                                    v13_0 = v6_0;
                                    v0_1 = 0;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                        Object v5_5 = com.yunke.rpa.api.By.a.q(v10_0).n0("多选");
                                        v1_1.a = v14_1;
                                        v1_1.b = v4_1;
                                        v1_1.e = 5;
                                        v15_0 = v10_0;
                                        v5_0 = v5_5.l0(3000, v1_1);
                                        if (v5_0 != v3_0) {
                                            com.yunke.helper.script.util.WechatScriptUtil v16_3 = ((com.yunke.rpa.uni.UiObject) v5_0);
                                            if (v16_3 == null) {
                                                v5_6 = 0;
                                                if (v5_6 != null) {
                                                    com.yunke.rpa.api.By.a.F0();
                                                    v1_1.a = v14_1;
                                                    v1_1.b = v4_1;
                                                    v1_1.e = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                        v1_1.a = v14_1;
                                                        v1_1.b = v4_1;
                                                        v1_1.e = 8;
                                                        v5_12 = com.yunke.helper.script.util.WechatScriptUtil.a.p(v1_1);
                                                        if (v5_12 != v3_0) {
                                                            Object v5_13 = ((String) v5_12);
                                                            if (v5_13 == null) {
                                                                v1_1.a = v14_1;
                                                                v1_1.b = v4_1;
                                                                v1_1.e = 9;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                    v1_1.a = v14_1;
                                                                    v1_1.b = v4_1;
                                                                    v1_1.e = 10;
                                                                    v5_16 = v14_1.e(3, v13_0, v1_1);
                                                                    if (v5_16 != v3_0) {
                                                                        if (((Boolean) v5_16).booleanValue()) {
                                                                            Object v5_21 = com.yunke.rpa.api.By.a.q(v15_0).n0(v13_0);
                                                                            v1_1.a = v14_1;
                                                                            v1_1.b = v4_1;
                                                                            v1_1.e = 11;
                                                                            v5_22 = v5_21.l0(1000, v1_1);
                                                                            if (v5_22 != v3_0) {
                                                                                com.yunke.helper.script.util.WechatScriptUtil v16_5 = ((com.yunke.rpa.uni.UiObject) v5_22);
                                                                                if (v16_5 == null) {
                                                                                    v1_1.a = v14_1;
                                                                                    v1_1.b = v4_1;
                                                                                    v1_1.e = 13;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                                        v1_1.a = v14_1;
                                                                                        v1_1.b = v4_1;
                                                                                        v1_1.e = 14;
                                                                                        v5_27 = v14_1.b(v4_1, v1_1);
                                                                                        if (v5_27 != v3_0) {
                                                                                            Object v5_28 = ((String) v5_27);
                                                                                            if (v5_28 == null) {
                                                                                                Object v0_18;
                                                                                                Object v5_30 = com.yunke.helper.script.Script.a.n();
                                                                                                int v10_2 = new StringBuilder();
                                                                                                v24_1 = v0_1;
                                                                                                v10_2.append("---群组选择完成---chooseCount--");
                                                                                                v10_2.append(com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.d);
                                                                                                com.yunke.util.j.c(v5_30, v10_2.toString());
                                                                                                if (com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.d >= 9) {
                                                                                                    v0_18 = v24_1;
                                                                                                } else {
                                                                                                    v0_18 = 1;
                                                                                                }
                                                                                                com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.c = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_18);
                                                                                                v14_1.g();
                                                                                                v1_1.a = v14_1;
                                                                                                v1_1.b = v4_1;
                                                                                                v1_1.e = 15;
                                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                                                    v0_2 = v4_1;
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.c, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1))) {
                                                                                                        v6_0 = v13_0;
                                                                                                        v10_0 = v15_0;
                                                                                                        v9_0 = 1;
                                                                                                    } else {
                                                                                                        v1_1.a = 0;
                                                                                                        v1_1.b = 0;
                                                                                                        v1_1.e = 16;
                                                                                                        if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v1_1, 2, 0) != v3_0) {
                                                                                                            return 0;
                                                                                                        } else {
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                }
                                                                                            } else {
                                                                                                return v5_28;
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    v1_1.a = v14_1;
                                                                                    v1_1.b = v4_1;
                                                                                    v1_1.e = 12;
                                                                                    Object v19_1 = v1_1;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v16_5, 0, 0, v19_1, 3, 0) != v3_0) {
                                                                                        v1_1 = v19_1;
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            return "选择群聊查找失败";
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                return v5_13;
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    return "多选查找失败";
                                                }
                                            } else {
                                                v1_1.a = v14_1;
                                                v1_1.b = v4_1;
                                                v1_1.e = 6;
                                                Object v19_0 = v1_1;
                                                if (com.yunke.rpa.uni.UiObject.B(v16_3, 0, 0, v19_0, 3, 0) != v3_0) {
                                                    v1_1 = v19_0;
                                                    v5_6 = kotlin.Unit.INSTANCE;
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
                                v1_1.a = v13_1;
                                v1_1.b = v4_1;
                                v1_1.e = 3;
                                com.yunke.helper.script.util.WechatScriptUtil v16_1 = v1_1;
                                if (com.yunke.rpa.uni.UiObject.B(v0_10, 0, 0, v16_1, 3, 0) != v3_0) {
                                    v14_1 = v13_1;
                                    v1_1 = v16_1;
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
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 2:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v14_6 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v13_1 = v14_6;
                break;
            case 3:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 4:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v13_0 = "选择群聊";
                v0_1 = 0;
                break;
            case 5:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v5_0 = v0_3;
                v13_0 = "选择群聊";
                v15_0 = "TextView";
                v0_1 = 0;
                break;
            case 6:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v13_0 = "选择群聊";
                v15_0 = "TextView";
                v0_1 = 0;
                break;
            case 7:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v13_0 = "选择群聊";
                v15_0 = "TextView";
                v0_1 = 0;
                break;
            case 8:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v5_12 = v0_3;
                v13_0 = "选择群聊";
                v15_0 = "TextView";
                v0_1 = 0;
                break;
            case 9:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v13_0 = "选择群聊";
                v15_0 = "TextView";
                v0_1 = 0;
                break;
            case 10:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v5_16 = v0_3;
                v13_0 = "选择群聊";
                v15_0 = "TextView";
                v0_1 = 0;
                break;
            case 11:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v5_22 = v0_3;
                v13_0 = "选择群聊";
                v15_0 = "TextView";
                v0_1 = 0;
                break;
            case 12:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v13_0 = "选择群聊";
                v15_0 = "TextView";
                v0_1 = 0;
                break;
            case 13:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v13_0 = "选择群聊";
                v15_0 = "TextView";
                v0_1 = 0;
                break;
            case 14:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v5_27 = v0_3;
                v13_0 = "选择群聊";
                v15_0 = "TextView";
                v0_1 = 0;
                break;
            case 15:
                v4_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v13_0 = "选择群聊";
                v15_0 = "TextView";
                v24_1 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v0_3);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object k(kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$f)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$f(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$f) p19);
            int v3_17 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$f) p19).c;
            if ((v3_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$f) p19).c = (v3_17 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$f v6_0 = v2_1;
        int v10_1;
        Object v1_5;
        Object v1_13;
        Object v1_1 = v6_0.a;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_0.c = 1;
                v1_1 = this.e(5, "搜索", v6_0);
                if (v1_1 != v2_2) {
                    if (((Boolean) v1_1).booleanValue()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在查找文件传输助手");
                        v6_0.c = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                            Object v1_38 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                            v6_0.c = 3;
                            v1_1 = v1_38.l0(3000, v6_0);
                            if (v1_1 != v2_2) {
                                Object v1_39 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                if (v1_39 != null) {
                                    v6_0.c = 4;
                                    if (v1_39.N0("文件传输助手", v6_0) != v2_2) {
                                        v6_0.c = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                                            v6_0.c = 6;
                                            com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$f v9_1 = v6_0;
                                            v1_1 = com.yunke.helper.script.util.WechatScriptUtil.q0(com.yunke.helper.script.util.WechatScriptUtil.a, "文件传输助手", 0, 0, 0, 0, v9_1, 30, 0);
                                            v6_0 = v9_1;
                                            if (v1_1 != v2_2) {
                                                int v3_1 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                if (v3_1 != 0) {
                                                    v6_0.c = 9;
                                                    if (com.yunke.rpa.uni.UiObject.B(v3_1, 0, 0, v6_0, 3, 0) != v2_2) {
                                                        v6_0.c = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                            Object v1_12 = com.yunke.rpa.api.By.a.R0("发送").m("Button");
                                                            v6_0.c = 11;
                                                            v10_1 = 3000;
                                                            v1_1 = v1_12.l0(3000, v6_0);
                                                            if (v1_1 != v2_2) {
                                                                int v3_9 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                if (v3_9 == 0) {
                                                                    v1_13 = 0;
                                                                    if (v1_13 != null) {
                                                                        Object v1_18 = com.yunke.rpa.api.By.a.R0("留在微信").m("Button");
                                                                        v6_0.c = 13;
                                                                        v1_1 = v1_18.l0(v10_1, v6_0);
                                                                        if (v1_1 != v2_2) {
                                                                            int v3_14 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                            if (v3_14 == 0) {
                                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("文件传输助手发送成功，准备分享");
                                                                                v6_0.c = 15;
                                                                                if (kotlinx.coroutines.DelayKt.delay(v10_1, v6_0) != v2_2) {
                                                                                    return 0;
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                                v6_0.c = 14;
                                                                                if (com.yunke.rpa.uni.UiObject.B(v3_14, 0, 0, v6_0, 3, 0) != v2_2) {
                                                                                } else {
                                                                                }
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        return "发送按钮查找失败";
                                                                    }
                                                                } else {
                                                                    v6_0.c = 12;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_9, 0, 0, v6_0, 3, 0) != v2_2) {
                                                                        v1_13 = kotlin.Unit.INSTANCE;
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
                                                    v6_0.c = 7;
                                                    com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$f v9_0 = v6_0;
                                                    v1_1 = com.yunke.helper.script.util.WechatScriptUtil.q0(com.yunke.helper.script.util.WechatScriptUtil.a, "文件传输助手", 0, 0, 0, 0, v9_0, 30, 0);
                                                    v6_0 = v9_0;
                                                    if (v1_1 != v2_2) {
                                                        int v3_5 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                        if (v3_5 == 0) {
                                                            v1_5 = 0;
                                                            if (v1_5 != null) {
                                                            } else {
                                                                return "查找文件传输助手失败";
                                                            }
                                                        } else {
                                                            v6_0.c = 8;
                                                            if (com.yunke.rpa.uni.UiObject.B(v3_5, 0, 0, v6_0, 3, 0) != v2_2) {
                                                                v1_5 = kotlin.Unit.INSTANCE;
                                                            } else {
                                                            }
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
                                    return "查找输入框失败";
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
            case 1:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_1 = 3000;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_1 = 3000;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_1 = 3000;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_1 = 3000;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object l(com.yunke.common.net.entity.TaskEntity p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v0_5;
        if (!(p11 instanceof com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$g)) {
            v0_5 = new com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$g(this, p11);
        } else {
            v0_5 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$g) p11);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$g) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$g) p11).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v2_1;
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v0_2;
        String v11_4 = v0_5.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript v2_0 = v0_5.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_4);
            if (com.yunke.helper.util.g.P()) {
                v0_5.a = this;
                v0_5.b = p10;
                v0_5.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_5) != v1_1) {
                    v2_1 = this;
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备分享卡片中，请勿操作");
                    String v11_9 = p10.getCondition();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_9, "taskEntity.condition");
                    v2_1.f(v11_9);
                    com.yunke.helper.task.m4.e2(p10.getImagePath(), p10.getRemark(), p10.getLinkUrl(), p10.getTitle());
                    v0_5.a = v2_1;
                    v0_5.b = p10;
                    v0_5.e = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_5) != v1_1) {
                        v0_5.a = v2_1;
                        v0_5.b = p10;
                        v0_5.e = 3;
                        v11_4 = v2_1.k(v0_5);
                        if (v11_4 != v1_1) {
                            String v11_12 = ((String) v11_4);
                            if (v11_12 == null) {
                                v0_5.a = v2_1;
                                v0_5.b = p10;
                                v0_5.e = 4;
                                v11_4 = v2_1.j(p10, v0_5);
                                if (v11_4 != v1_1) {
                                    v0_2 = v2_1;
                                } else {
                                    return v1_1;
                                }
                            } else {
                                return com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.a.m(p10, v11_12);
                            }
                        }
                    }
                }
            } else {
                com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                return "当前系统不适配，请联系管理员";
            }
        } else {
            if (v2_0 == 1) {
                p10 = ((com.yunke.common.net.entity.TaskEntity) v0_5.b);
                v2_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
            } else {
                if (v2_0 == 2) {
                    p10 = ((com.yunke.common.net.entity.TaskEntity) v0_5.b);
                    v2_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v0_5.a);
                    kotlin.ResultKt.throwOnFailure(v11_4);
                } else {
                    if (v2_0 == 3) {
                        p10 = ((com.yunke.common.net.entity.TaskEntity) v0_5.b);
                        v2_1 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v0_5.a);
                        kotlin.ResultKt.throwOnFailure(v11_4);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            p10 = ((com.yunke.common.net.entity.TaskEntity) v0_5.b);
                            v0_2 = ((com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript) v0_5.a);
                            kotlin.ResultKt.throwOnFailure(v11_4);
                        }
                    }
                }
            }
        }
        String v11_2 = ((String) v11_4);
        if (v11_2 == null) {
            return v0_2.m(p10, "");
        } else {
            return com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.a.m(p10, v11_2);
        }
    }

    public final String m(com.yunke.common.net.entity.TaskEntity p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "result");
        com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$updateAndResult$1 v0_9 = com.yunke.helper.script.Script.a.n();
        int v1_10 = new StringBuilder();
        v1_10.append("-------updateAndResult---");
        v1_10.append(p5);
        com.yunke.util.j.c(v0_9, v1_10.toString());
        if (!android.text.TextUtils.isEmpty(p4.getTaskKey())) {
            com.yunke.helper.task.data.n.u(1);
            com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$updateAndResult$1 v0_5 = com.yunke.common.net.d.with();
            retrofit2.Call v4_2 = new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p4.getTaskKey());
            int v1_4 = com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript.b;
            if (v1_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("sendList");
                v1_4 = 0;
            }
            int v1_8;
            retrofit2.Call v4_3 = v4_2.num(v1_4.size());
            if (!android.text.TextUtils.isEmpty(p5)) {
                v1_8 = -1;
            } else {
                v1_8 = 3;
            }
            v0_5.O0(v4_3.doStatus(v1_8)).enqueue(new com.yunke.helper.script.wechat.WechatArticleMassSendGroupScript$updateAndResult$1());
            return p5;
        } else {
            return p5;
        }
    }
}
