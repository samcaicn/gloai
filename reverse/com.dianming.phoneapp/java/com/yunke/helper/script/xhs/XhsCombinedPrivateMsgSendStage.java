package com.yunke.helper.script.xhs;
public final class XhsCombinedPrivateMsgSendStage {
    public static final com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage a;
    private static String b;
    private static java.util.List c;
    private static java.util.List d;
    private static int e;
    public static final int f;

    static XhsCombinedPrivateMsgSendStage()
    {
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.a = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage();
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.b = "";
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.c = new java.util.ArrayList();
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.d = new java.util.ArrayList();
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.f = 8;
        return;
    }

    private XhsCombinedPrivateMsgSendStage()
    {
        return;
    }

    private final Object B(kotlin.coroutines.Continuation p13)
    {
        String v0_5;
        if (!(p13 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$g)) {
            v0_5 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$g(this, p13);
        } else {
            v0_5 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$g) p13);
            String v1_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$g) p13).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$g) p13).c = (v1_3 - -2147483648);
            }
        }
        Object v13_2;
        Object v13_1 = v0_5.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_5.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                Object v13_38 = com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1).n0("私信");
                v0_5.c = 1;
                v13_1 = v13_38.l0(3000, v0_5);
                if (v13_1 != v1_1) {
                    v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    if (v13_2 != null) {
                        if (v13_2 != null) {
                            if (v13_2 != null) {
                                if (v13_2 != null) {
                                    if (v13_2 != null) {
                                        if (v13_2 != null) {
                                            if (v13_2 != null) {
                                                if (v13_2 != null) {
                                                    if (v13_2 != null) {
                                                    } else {
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--999");
                                                        Object v13_32 = com.yunke.rpa.api.By.a.z("私信").w0(1);
                                                        v0_5.c = 10;
                                                        v13_1 = v13_32.l0(1000, v0_5);
                                                        if (v13_1 != v1_1) {
                                                            v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                                        } else {
                                                            return v1_1;
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--888");
                                                    Object v13_27 = com.yunke.rpa.api.By.a.z("发私信").w0(1);
                                                    v0_5.c = 9;
                                                    v13_1 = v13_27.l0(1000, v0_5);
                                                    if (v13_1 != v1_1) {
                                                        v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                                    } else {
                                                        return v1_1;
                                                    }
                                                }
                                            } else {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--777");
                                                Object v13_22 = com.yunke.rpa.api.By.a.z("发消息").w0(1);
                                                v0_5.c = 8;
                                                v13_1 = v13_22.l0(1000, v0_5);
                                                if (v13_1 != v1_1) {
                                                    v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                                } else {
                                                    return v1_1;
                                                }
                                            }
                                        } else {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--666");
                                            Object v13_17 = com.yunke.rpa.api.By.a.R0("私信").w0(1);
                                            v0_5.c = 7;
                                            v13_1 = v13_17.l0(1000, v0_5);
                                            if (v13_1 != v1_1) {
                                                v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                            } else {
                                                return v1_1;
                                            }
                                        }
                                    } else {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--555");
                                        Object v13_12 = com.yunke.rpa.api.By.a.R0("发私信").w0(1);
                                        v0_5.c = 6;
                                        v13_1 = v13_12.l0(1000, v0_5);
                                        if (v13_1 != v1_1) {
                                            v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                        } else {
                                            return v1_1;
                                        }
                                    }
                                } else {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--444");
                                    Object v13_7 = com.yunke.rpa.api.By.a.R0("发消息").w0(1);
                                    v0_5.c = 5;
                                    v13_1 = v13_7.l0(1000, v0_5);
                                    if (v13_1 != v1_1) {
                                        v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                    } else {
                                        return v1_1;
                                    }
                                }
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--333");
                                Object v13_56 = com.yunke.rpa.api.By.a.q("android.widget.Button").w0(1).n0("发私信");
                                v0_5.c = 4;
                                v13_1 = v13_56.l0(1000, v0_5);
                                if (v13_1 != v1_1) {
                                    v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                } else {
                                    return v1_1;
                                }
                            }
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--222");
                            Object v13_50 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").w0(1).v("发私信");
                            v0_5.c = 3;
                            v13_1 = v13_50.l0(1000, v0_5);
                            if (v13_1 != v1_1) {
                                v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                            } else {
                                return v1_1;
                            }
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--111");
                        Object v13_44 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").w0(1).v("发消息");
                        v0_5.c = 2;
                        v13_1 = v13_44.l0(1000, v0_5);
                        if (v13_1 != v1_1) {
                            v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return v1_1;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--101010");
        return v13_2;
    }

    private final Object C(kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v2_0;
        String v1_1;
        if (!(p19 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$h)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$h(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$h) p19);
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$h) p19).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$h) p19).f = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Object v0_4;
        Object v12_1;
        int v13_0;
        long v4_4;
        int v19_1;
        String v1_2;
        Object v0_9 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v4_3 = v1_1.f;
        String v8_0 = 5;
        int v10 = 0;
        int v11 = 1;
        if (v4_3 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_9);
            v13_0 = v2_0;
            v4_4 = 0;
            v12_1 = 0;
            if (v4_4 >= v8_0) {
                v19_1 = v11;
                v0_4 = v1_1;
                v1_2 = v12_1;
                if (v1_2 == null) {
                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v0_4.a = 0;
                    v0_4.b = v1_2;
                    v0_4.f = 5;
                    if (kotlinx.coroutines.DelayKt.delay(500, v0_4) == v3_0) {
                        return v3_0;
                    }
                }
            } else {
                int v14_1 = com.yunke.common.b.b();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_1, "getSaveDownFile()");
                Object v0_12 = com.yunke.rpa.api.By.a.R0(v14_1).m("TextView");
                v1_1.a = v13_0;
                v1_1.b = v12_1;
                v1_1.c = v4_4;
                v1_1.f = v11;
                v0_9 = v0_12.l0(1000, v1_1);
                if (v0_9 != v3_0) {
                    String v15_1 = v1_1;
                    Object v0_13 = ((com.yunke.rpa.uni.UiObject) v0_9);
                    String v1_6 = com.yunke.helper.script.Script.a.n();
                    int v14_4 = com.yunke.common.b.b();
                    v19_1 = v11;
                    if (v0_13 != null) {
                        v11 = 0;
                    }
                    String v8_2 = new StringBuilder();
                    v8_2.append(v14_4);
                    v8_2.append(v11);
                    com.yunke.util.j.a(v1_6, v8_2.toString());
                    if (v0_13 != null) {
                        v15_1.a = 0;
                        v15_1.f = 4;
                        if (com.yunke.rpa.uni.UiObject.B(v0_13, 0, 0, v15_1, 2, 0) != v3_0) {
                            v1_1 = v15_1;
                            v0_4 = v1_1;
                            v1_2 = v19_1;
                        }
                    } else {
                        v15_1.a = v13_0;
                        v15_1.b = v12_1;
                        v15_1.c = v4_4;
                        v15_1.f = 2;
                        if (v13_0.I(v15_1) != v3_0) {
                            v1_1 = v15_1;
                            v1_1.a = v13_0;
                            v1_1.b = v12_1;
                            v1_1.c = v4_4;
                            v1_1.f = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) == v3_0) {
                                return v3_0;
                            } else {
                                v4_4++;
                                v11 = v19_1;
                                v8_0 = 5;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_3 == 1) {
                v4_4 = v1_1.c;
                v12_1 = v1_1.b;
                v13_0 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_9);
            } else {
                if (v4_3 == 2) {
                    v4_4 = v1_1.c;
                    v12_1 = v1_1.b;
                    v13_0 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_9);
                    v19_1 = 1;
                } else {
                    if (v4_3 == 3) {
                        v4_4 = v1_1.c;
                        v12_1 = v1_1.b;
                        v13_0 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_9);
                        v19_1 = 1;
                    } else {
                        if (v4_3 == 4) {
                            kotlin.ResultKt.throwOnFailure(v0_9);
                            v19_1 = 1;
                        } else {
                            if (v4_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v1_2 = v1_1.b;
                                kotlin.ResultKt.throwOnFailure(v0_9);
                                v19_1 = 1;
                            }
                        }
                    }
                }
            }
        }
        if (v1_2 != null) {
            v10 = v19_1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10);
    }

    private final Object D(String p6, kotlin.coroutines.Continuation p7)
    {
        String v7_4 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.V0("小红书号"), 0, 1, 0);
        if (v7_4 != null) {
            String v7_1 = v7_4.iterator();
            while (v7_1.hasNext()) {
                com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.rpa.uni.UiObject) v7_1.next());
                if ((v1_2.Q0().length() > 0) && (kotlin.text.StringsKt.endsWith$default(v1_2.Q0(), p6, 0, 2, 0))) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "当前可以匹配到，直接当做正确");
                    return v1_2;
                }
            }
        }
        return 0;
    }

    private final Object E(com.yunke.repository.db.table.AggregateChatModel p19, String p20, com.yunke.repository.model.TokerExecuteUserModel p21, kotlin.coroutines.Continuation p22)
    {
        String v1_1;
        if (!(p22 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$i)) {
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$i(this, p22);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$i) p22);
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$i) p22).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$i) p22).f = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$i v6_0 = v1_1;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v4_12;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v3_12;
        Object v5_11;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v4_1;
        Object v5_0;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v4_3;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v4_0;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v3_1;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v3_4;
        Object v5_4;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v3_0;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v4_22;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v3_14;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v4_16;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v3_9;
        Object v5_15;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v15_1;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v0_4 = v6_0.d;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                if (!android.text.TextUtils.isEmpty(p21.getNickName())) {
                    v3_0 = p19;
                    v6_0.a = p19;
                    v4_0 = p20;
                    v6_0.b = p20;
                    v5_0 = p21;
                    v6_0.c = p21;
                    v6_0.f = 1;
                    v0_4 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.V1(v6_0);
                    if (v0_4 != v1_2) {
                        if (((Boolean) v0_4).booleanValue()) {
                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v0_10 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").z("消息").w0(1);
                            v6_0.a = v3_0;
                            v6_0.b = v4_0;
                            v6_0.c = v5_0;
                            v6_0.f = 2;
                            v0_4 = v0_10.l0(1000, v6_0);
                            if (v0_4 != v1_2) {
                                v4_1 = v3_0;
                                v3_1 = v4_0;
                                v15_1 = v5_0;
                                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v0_11 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                if (v0_11 != null) {
                                    v6_0.a = v4_1;
                                    v6_0.b = v3_1;
                                    v6_0.c = v15_1;
                                    v6_0.f = 3;
                                    if (com.yunke.rpa.uni.UiObject.B(v0_11, 0, 0, v6_0, 2, 0) != v1_2) {
                                        v4_3 = v3_1;
                                        v3_4 = v15_1;
                                        v5_4 = v4_1;
                                        v6_0.a = v5_4;
                                        v6_0.b = v4_3;
                                        v6_0.c = v3_4;
                                        v6_0.f = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v1_2) {
                                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v0_15 = v3_4;
                                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v15_2 = v4_3;
                                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v3_5 = v5_4;
                                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v4_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n((com.blankj.utilcode.util.g1.d() / 2), 0, com.blankj.utilcode.util.g1.d(), (com.blankj.utilcode.util.g1.c() / 5)).m("android.widget.ImageView"), 0, 1, 0);
                                            if ((v4_8 != null) && (!v4_8.isEmpty())) {
                                                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v4_10 = ((com.yunke.rpa.uni.UiObject) v4_8.get(0));
                                                v6_0.a = v3_5;
                                                v6_0.b = v15_2;
                                                v6_0.c = v0_15;
                                                v6_0.f = 5;
                                                if (com.yunke.rpa.uni.UiObject.B(v4_10, 0, 0, v6_0, 2, 0) != v1_2) {
                                                    v3_9 = v0_15;
                                                    v5_11 = v3_5;
                                                    v4_12 = v15_2;
                                                    v6_0.a = v5_11;
                                                    v6_0.b = v4_12;
                                                    v6_0.c = v3_9;
                                                    v6_0.f = 6;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v1_2) {
                                                        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v0_20 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                        v6_0.a = v5_11;
                                                        v6_0.b = v4_12;
                                                        v6_0.c = v3_9;
                                                        v6_0.f = 7;
                                                        v0_4 = v0_20.l0(2000, v6_0);
                                                        if (v0_4 != v1_2) {
                                                            com.yunke.repository.model.TokerExecuteUserModel v10_1 = v3_9;
                                                            String v11 = v4_12;
                                                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v15_3 = v5_11;
                                                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v3_11 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                                            if (v3_11 != null) {
                                                                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v0_22 = com.yunke.helper.script.Script.a.n();
                                                                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v4_13 = v10_1.getNickName();
                                                                Object v5_13 = new StringBuilder();
                                                                v5_13.append("查询内容");
                                                                v5_13.append(v4_13);
                                                                com.yunke.util.j.a(v0_22, v5_13.toString());
                                                                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v4_15 = v10_1.getNickName();
                                                                v6_0.a = v15_3;
                                                                v6_0.b = v11;
                                                                v6_0.c = v10_1;
                                                                v6_0.f = 8;
                                                                int v7_11 = v6_0;
                                                                v6_0 = v7_11;
                                                                if (com.yunke.rpa.uni.UiObject.P0(v3_11, v4_15, 0, 0, v7_11, 4, 0) != v1_2) {
                                                                    v3_12 = v10_1;
                                                                    v4_16 = v11;
                                                                    v5_15 = v15_3;
                                                                    v6_0.a = v5_15;
                                                                    v6_0.b = v4_16;
                                                                    v6_0.c = v3_12;
                                                                    v6_0.f = 9;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v1_2) {
                                                                        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v0_27 = v4_16;
                                                                        Object v9_4 = v5_15;
                                                                        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v3_17 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v3_12.getNickName()).w0(1);
                                                                        v6_0.a = v9_4;
                                                                        v6_0.b = v0_27;
                                                                        v6_0.c = 0;
                                                                        v6_0.f = 10;
                                                                        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v3_18 = com.yunke.rpa.uni.BySelector.m0(v3_17, 0, v6_0, 1, 0);
                                                                        if (v3_18 != v1_2) {
                                                                            v3_14 = v0_27;
                                                                            v0_4 = v3_18;
                                                                            v4_22 = v9_4;
                                                                            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v0_28 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                                                            if (v0_28 == null) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                            } else {
                                                                                v6_0.a = 0;
                                                                                v6_0.b = 0;
                                                                                v6_0.f = 11;
                                                                                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v0_30 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.a.w(v0_28, v3_14, v4_22, v6_0);
                                                                                if (v0_30 != v1_2) {
                                                                                    return v0_30;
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
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
                                    } else {
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v3_30 = ((com.yunke.repository.model.TokerExecuteUserModel) v6_0.c);
                v4_0 = ((String) v6_0.b);
                Object v5_28 = ((com.yunke.repository.db.table.AggregateChatModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v5_0 = v3_30;
                v3_0 = v5_28;
                break;
            case 2:
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v3_28 = ((com.yunke.repository.model.TokerExecuteUserModel) v6_0.c);
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v4_33 = ((String) v6_0.b);
                Object v5_26 = ((com.yunke.repository.db.table.AggregateChatModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v15_1 = v3_28;
                v3_1 = v4_33;
                v4_1 = v5_26;
                break;
            case 3:
                v3_4 = ((com.yunke.repository.model.TokerExecuteUserModel) v6_0.c);
                v4_3 = ((String) v6_0.b);
                v5_4 = ((com.yunke.repository.db.table.AggregateChatModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 4:
                v3_4 = ((com.yunke.repository.model.TokerExecuteUserModel) v6_0.c);
                v4_3 = ((String) v6_0.b);
                v5_4 = ((com.yunke.repository.db.table.AggregateChatModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 5:
                v3_9 = ((com.yunke.repository.model.TokerExecuteUserModel) v6_0.c);
                v4_12 = ((String) v6_0.b);
                v5_11 = ((com.yunke.repository.db.table.AggregateChatModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 6:
                v3_9 = ((com.yunke.repository.model.TokerExecuteUserModel) v6_0.c);
                v4_12 = ((String) v6_0.b);
                v5_11 = ((com.yunke.repository.db.table.AggregateChatModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 7:
                v3_9 = ((com.yunke.repository.model.TokerExecuteUserModel) v6_0.c);
                v4_12 = ((String) v6_0.b);
                v5_11 = ((com.yunke.repository.db.table.AggregateChatModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 8:
                v3_12 = ((com.yunke.repository.model.TokerExecuteUserModel) v6_0.c);
                v4_16 = ((String) v6_0.b);
                v5_15 = ((com.yunke.repository.db.table.AggregateChatModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 9:
                v3_12 = ((com.yunke.repository.model.TokerExecuteUserModel) v6_0.c);
                v4_16 = ((String) v6_0.b);
                v5_15 = ((com.yunke.repository.db.table.AggregateChatModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 10:
                v3_14 = ((String) v6_0.b);
                v4_22 = ((com.yunke.repository.db.table.AggregateChatModel) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_4);
                return v0_4;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    private final Object F(com.yunke.repository.db.table.AggregateChatModel p18, String p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$j)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$j(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$j) p20);
            StringBuilder v3_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$j) p20).j;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$j) p20).j = (v3_4 - -2147483648);
            }
        }
        StringBuilder v7_8;
        int v4_3;
        int v6_6;
        boolean v8_0;
        int v4_5;
        int v5_0;
        boolean v12_2;
        int v4_6;
        boolean v8_2;
        int v6_10;
        boolean v8_4;
        int v20_1;
        String v10_1;
        int v5_9;
        kotlin.jvm.internal.Ref$ObjectRef v9_0;
        int v5_11;
        kotlin.jvm.internal.Ref$ObjectRef v9_2;
        int v5_12;
        StringBuilder v7_5;
        int v5_13;
        int v4_1;
        int v1_4 = v2_1.h;
        StringBuilder v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v13_0 = 1;
        int v14_0 = 0;
        switch (v2_1.j) {
            case 0:
                v20_1 = 0;
                kotlin.ResultKt.throwOnFailure(v1_4);
                int v1_3 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager").w0(1);
                v2_1.a = this;
                v4_1 = p18;
                v2_1.b = p18;
                v12_2 = p19;
                v2_1.c = p19;
                v2_1.j = 1;
                v1_4 = v1_3.l0(3000, v2_1);
                if (v1_4 != v3_1) {
                    v5_0 = this;
                    int v1_5 = ((com.yunke.rpa.uni.UiObject) v1_4);
                    if (v1_5 != 0) {
                        int v6_1 = com.yunke.rpa.api.By.a.V0("小红书号");
                        v2_1.a = v5_0;
                        v2_1.b = v4_1;
                        v2_1.c = v12_2;
                        v2_1.d = v1_5;
                        v2_1.j = 4;
                        int v6_2 = v6_1.l0(100, v2_1);
                        if (v6_2 != v3_1) {
                            v9_0 = v4_1;
                            v10_1 = v5_0;
                            v8_0 = v12_2;
                            v4_3 = v1_5;
                            v1_4 = v6_2;
                            int v1_7;
                            if (((com.yunke.rpa.uni.UiObject) v1_4) == null) {
                                v1_7 = 0;
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "当前存在小红书账号");
                                v1_7 = kotlin.Unit.INSTANCE;
                            }
                            if (v1_7 != 0) {
                                int v1_14 = com.yunke.helper.script.Script.a;
                                com.yunke.util.j.a(v1_14.n(), "start--000");
                                v5_9 = v4_3.I(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                int v6_4 = v1_14.n();
                                boolean v12_3 = v5_9.size();
                                int v15_3 = new StringBuilder();
                                v15_3.append("start--111---rvViewList--");
                                v15_3.append(v12_3);
                                com.yunke.util.j.a(v6_4, v15_3.toString());
                                if (!v5_9.isEmpty()) {
                                    if (v5_9.isEmpty()) {
                                        v5_9 = v4_3.I(com.yunke.rpa.api.By.a.q("android.widget.ScrollView").w0(1));
                                        int v1_32 = com.yunke.helper.script.Script.a.n();
                                        int v4_7 = v5_9.size();
                                        int v6_9 = new StringBuilder();
                                        v6_9.append("小红书号查找失败，使用ScrollView------");
                                        v6_9.append(v4_7);
                                        com.yunke.util.j.a(v1_32, v6_9.toString());
                                    }
                                    int v4_9;
                                    if (v5_9.size() != 1) {
                                        if (v5_9.size() <= 1) {
                                            v4_9 = 0;
                                        } else {
                                            v4_9 = ((com.yunke.rpa.uni.UiObject) v5_9.get(1));
                                        }
                                    } else {
                                        v4_9 = ((com.yunke.rpa.uni.UiObject) v5_9.get(v20_1));
                                    }
                                    int v1_37 = com.yunke.helper.script.Script.a;
                                    com.yunke.util.j.a(v1_37.n(), "start--222");
                                    if (v4_9 != 0) {
                                        com.yunke.util.j.a(v1_37.n(), "start--333");
                                        int v1_39 = v4_9.p();
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备查询好友");
                                        v5_13 = v1_39;
                                        v6_10 = v4_9;
                                        v7_8 = v8_0;
                                        v8_4 = v9_0;
                                        v9_2 = v10_1;
                                        v4_6 = 0;
                                        if (v4_6 >= v5_13) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        } else {
                                            v2_1.a = v9_2;
                                            v2_1.b = v8_4;
                                            v2_1.c = v7_8;
                                            v2_1.d = v6_10;
                                            v2_1.e = v14_0;
                                            v2_1.f = v5_13;
                                            v2_1.g = v4_6;
                                            v2_1.j = 10;
                                            v1_4 = v9_2.u(v2_1);
                                            if (v1_4 != v3_1) {
                                                if (!((Boolean) v1_4).booleanValue()) {
                                                    Object v0_6;
                                                    int v1_43 = v6_10.o(v4_6);
                                                    if (v1_43 != 0) {
                                                        String v10_7 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                        v10_7.element = new java.util.ArrayList();
                                                        boolean v11_10 = v1_43.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(v13_0));
                                                        boolean v12_6 = v11_10.size();
                                                        int v15_4 = 0;
                                                        while (v15_4 < v12_6) {
                                                            ((java.util.List) v10_7.element).add(((com.yunke.rpa.uni.UiObject) v11_10.get(v15_4)).Q0());
                                                            v15_4++;
                                                            int v14 = 0;
                                                        }
                                                        if (((java.util.List) v10_7.element).size() != 0) {
                                                            Object v0_1;
                                                            boolean v11_15 = ((Iterable) v10_7.element);
                                                            if ((!(v11_15 instanceof java.util.Collection)) || (!((java.util.Collection) v11_15).isEmpty())) {
                                                                boolean v11_16 = v11_15.iterator();
                                                                while (v11_16.hasNext()) {
                                                                    boolean v12_13 = ((String) v11_16.next());
                                                                    String v13_1 = v8_4.getCusWxId();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v13_1);
                                                                    if (kotlin.text.StringsKt.contains$default(v12_13, v13_1, 0, 2, 0)) {
                                                                        v0_1 = 1;
                                                                    }
                                                                }
                                                                v0_1 = 0;
                                                            } else {
                                                                v0_1 = 0;
                                                            }
                                                            boolean v11_19 = kotlin.collections.CollectionsKt.contains(((Iterable) v10_7.element), v8_4.getCusNickName());
                                                            boolean v12_17 = com.yunke.helper.script.Script.a.n();
                                                            String v10_8 = v10_7.element;
                                                            String v13_2 = v8_4.getCusWxId();
                                                            int v15_7 = new StringBuilder();
                                                            v15_7.append("TextView");
                                                            v15_7.append(v10_8);
                                                            v15_7.append("--");
                                                            v15_7.append(v0_1);
                                                            v15_7.append("---");
                                                            v15_7.append(v11_19);
                                                            v15_7.append("-");
                                                            v15_7.append(v13_2);
                                                            com.yunke.util.j.a(v12_17, v15_7.toString());
                                                            if ((v0_1 != null) && (v11_19)) {
                                                                v2_1.a = 0;
                                                                v2_1.b = 0;
                                                                v2_1.c = 0;
                                                                v2_1.d = 0;
                                                                v2_1.j = 11;
                                                                Object v0_5 = v9_2.w(v1_43, v7_8, v8_4, v2_1);
                                                                if (v0_5 != v3_1) {
                                                                    return v0_5;
                                                                } else {
                                                                    return v3_1;
                                                                }
                                                            } else {
                                                                v0_6 = 0;
                                                                if (v4_6 == (v5_13 - 1)) {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            }
                                                        } else {
                                                            if (v4_6 != (v5_13 - 1)) {
                                                                v0_6 = 0;
                                                            }
                                                        }
                                                    } else {
                                                        v0_6 = v14_0;
                                                    }
                                                    v4_6++;
                                                    v14_0 = v0_6;
                                                    v13_0 = 1;
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                    com.yunke.util.j.a(v1_14.n(), "start--111---rvViewList.isEmpty()");
                                    v2_1.a = v10_1;
                                    v2_1.b = v9_0;
                                    v2_1.c = v8_0;
                                    v2_1.d = v4_3;
                                    v2_1.j = 6;
                                    v5_11 = 500;
                                    if (kotlinx.coroutines.DelayKt.delay(500, v2_1) != v3_1) {
                                        v4_3.refresh();
                                        v2_1.a = v10_1;
                                        v2_1.b = v9_0;
                                        v2_1.c = v8_0;
                                        v2_1.d = v4_3;
                                        v2_1.j = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(v5_11, v2_1) != v3_1) {
                                            v6_6 = v8_0;
                                            v8_2 = v10_1;
                                            v5_12 = v4_3;
                                            v4_5 = v5_12.I(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                            int v1_23 = com.yunke.helper.script.Script.a;
                                            StringBuilder v7_1 = v1_23.n();
                                            String v10_3 = v4_5.size();
                                            boolean v11_4 = new StringBuilder();
                                            v11_4.append("start--222---rvViewList--");
                                            v11_4.append(v10_3);
                                            com.yunke.util.j.a(v7_1, v11_4.toString());
                                            if (!v4_5.isEmpty()) {
                                                v5_9 = v4_5;
                                                v4_3 = v5_12;
                                                v10_1 = v8_2;
                                                v8_0 = v6_6;
                                            } else {
                                                com.yunke.util.j.a(v1_23.n(), "查找失败，直接用小红书账号查找");
                                                int v1_25 = v9_0.getCusWxId();
                                                if (v1_25 == 0) {
                                                    v1_25 = "";
                                                }
                                                v2_1.a = v8_2;
                                                v2_1.b = v9_0;
                                                v2_1.c = v6_6;
                                                v2_1.d = v5_12;
                                                v2_1.e = v4_5;
                                                v2_1.j = 8;
                                                v1_4 = v8_2.D(v1_25, v2_1);
                                                if (v1_4 != v3_1) {
                                                    v7_5 = v9_0;
                                                    int v1_26 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                                    if (v1_26 == 0) {
                                                        v5_9 = v4_5;
                                                        v4_3 = v5_12;
                                                        v9_0 = v7_5;
                                                    } else {
                                                        int v4_13 = v1_26.u0();
                                                        if ((!v1_26.isClickable()) && ((v4_13 != 0) && (v4_13.isClickable()))) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "如果当前tv不能被点击，那么传递他的父布局");
                                                            v1_26 = v4_13;
                                                        }
                                                        v2_1.a = 0;
                                                        v2_1.b = 0;
                                                        v2_1.c = 0;
                                                        v2_1.d = 0;
                                                        v2_1.e = 0;
                                                        v2_1.j = 9;
                                                        int v1_52 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.a.w(v1_26, v6_6, v7_5, v2_1);
                                                        if (v1_52 != v3_1) {
                                                            return v1_52;
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    }
                                                } else {
                                                    return v3_1;
                                                }
                                            }
                                        } else {
                                            return v3_1;
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "当前不存在小红书账号，休息一下");
                                v2_1.a = v10_1;
                                v2_1.b = v9_0;
                                v2_1.c = v8_0;
                                v2_1.d = v4_3;
                                v2_1.j = 5;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                } else {
                                    return v3_1;
                                }
                            }
                        } else {
                            return v3_1;
                        }
                    } else {
                        v2_1.a = 0;
                        v2_1.b = 0;
                        v2_1.c = 0;
                        v2_1.j = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                            int v1_55 = com.yunke.rpa.api.By.a.V0("小红书号");
                            v2_1.j = 3;
                            v1_4 = v1_55.l0(100, v2_1);
                            if (v1_4 != v3_1) {
                            } else {
                                return v3_1;
                            }
                        } else {
                            return v3_1;
                        }
                    }
                } else {
                    return v3_1;
                }
            case 1:
                int v4_0 = ((String) v2_1.c);
                int v15_1 = ((com.yunke.repository.db.table.AggregateChatModel) v2_1.b);
                v20_1 = 0;
                boolean v12_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v5_0 = v12_1;
                v12_2 = v4_0;
                v4_1 = v15_1;
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v20_1 = 0;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v20_1 = 0;
                break;
            case 4:
                v4_3 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                v8_0 = ((String) v2_1.c);
                v9_0 = ((com.yunke.repository.db.table.AggregateChatModel) v2_1.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v20_1 = 0;
                break;
            case 5:
                v4_3 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                v8_0 = ((String) v2_1.c);
                v9_0 = ((com.yunke.repository.db.table.AggregateChatModel) v2_1.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v20_1 = 0;
                break;
            case 6:
                v4_3 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                v8_0 = ((String) v2_1.c);
                v9_0 = ((com.yunke.repository.db.table.AggregateChatModel) v2_1.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v20_1 = 0;
                v5_11 = 500;
                break;
            case 7:
                v4_3 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                int v5_26 = ((String) v2_1.c);
                int v6_15 = ((com.yunke.repository.db.table.AggregateChatModel) v2_1.b);
                v8_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v9_0 = v6_15;
                v20_1 = 0;
                v6_6 = v5_26;
                break;
            case 8:
                v4_5 = ((java.util.List) v2_1.e);
                v5_12 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                v6_6 = ((String) v2_1.c);
                v7_5 = ((com.yunke.repository.db.table.AggregateChatModel) v2_1.b);
                v8_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v20_1 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_4);
                return v1_4;
            case 10:
                v4_6 = v2_1.g;
                v5_13 = v2_1.f;
                v6_10 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                v7_8 = ((String) v2_1.c);
                v8_4 = ((com.yunke.repository.db.table.AggregateChatModel) v2_1.b);
                v9_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_4);
                return v1_4;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        int v1_56 = ((com.yunke.rpa.uni.UiObject) v1_4);
        if (v1_56 != 0) {
            String v2_5 = com.yunke.helper.script.Script.a.n();
            int v1_57 = v1_56.getText();
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append("当前存在小红书账号-----");
            v3_3.append(v1_57);
            com.yunke.util.j.a(v2_5, v3_3.toString());
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_1);
    }

    private final Object G(String p11, com.yunke.repository.db.table.AggregateChatModel p12, kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$k)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$k(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$k) p13);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$k) p13).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$k) p13).g = (v1_2 - -2147483648);
            }
        }
        Object v5_0;
        IllegalStateException v2_4;
        String v6_2;
        Object v13_4;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v4_0;
        IllegalStateException v2_1;
        Boolean v11_6;
        Object v13_2 = v0_3.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        IllegalStateException v2_3 = v0_3.g;
        if (v2_3 == null) {
            kotlin.ResultKt.throwOnFailure(v13_2);
            v0_3.a = this;
            v0_3.b = p11;
            v0_3.c = p12;
            v0_3.g = 1;
            v13_2 = this.u(v0_3);
            if (v13_2 != v1_1) {
                v2_4 = this;
                if (!((Boolean) v13_2).booleanValue()) {
                    if (com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.d.size() != 0) {
                        Object v13_13 = ((com.yunke.repository.model.TokerExecuteUserModel) com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.d.get(0));
                        v0_3.a = v2_4;
                        v0_3.b = p11;
                        v0_3.c = p12;
                        v0_3.d = v13_13;
                        v0_3.g = 2;
                        String v6_1 = v2_4.s(v0_3);
                        if (v6_1 != v1_1) {
                            v2_1 = p11;
                            v11_6 = v13_13;
                            v13_2 = v6_1;
                            v6_2 = v2_4;
                            Object v13_14 = ((String) v13_2);
                            if (v13_14 == null) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "1111---2222---3333---4444");
                                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.d.remove(v11_6);
                                v0_3.a = v6_2;
                                v0_3.b = v2_1;
                                v0_3.c = p12;
                                v0_3.d = v11_6;
                                v0_3.g = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_1) {
                                    v5_0 = v6_2;
                                    v0_3.a = v5_0;
                                    v0_3.b = v2_1;
                                    v0_3.c = p12;
                                    v0_3.d = v11_6;
                                    v0_3.g = 4;
                                    v13_2 = v5_0.F(p12, v2_1, v0_3);
                                    if (v13_2 != v1_1) {
                                        v4_0 = v5_0;
                                        v13_4 = ((Boolean) v13_2).booleanValue();
                                        if (v13_4 == null) {
                                            v0_3.a = 0;
                                            v0_3.b = 0;
                                            v0_3.c = 0;
                                            v0_3.d = 0;
                                            v0_3.g = 5;
                                            v13_2 = v4_0.E(p12, v2_1, v11_6, v0_3);
                                            if (v13_2 != v1_1) {
                                                v13_4 = ((Boolean) v13_2).booleanValue();
                                            } else {
                                                return v1_1;
                                            }
                                        }
                                    }
                                }
                            } else {
                                Boolean v11_2 = com.yunke.helper.script.Script.a.n();
                                String v12_2 = new StringBuilder();
                                v12_2.append("搜索页面没找到----");
                                v12_2.append(v13_14);
                                com.yunke.util.j.a(v11_2, v12_2.toString());
                                com.yunke.helper.util.f.a("搜索页面没找到");
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有好友了");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v2_3 == 1) {
                p12 = ((com.yunke.repository.db.table.AggregateChatModel) v0_3.c);
                p11 = ((String) v0_3.b);
                v2_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
            } else {
                if (v2_3 == 2) {
                    v11_6 = ((com.yunke.repository.model.TokerExecuteUserModel) v0_3.d);
                    p12 = ((com.yunke.repository.db.table.AggregateChatModel) v0_3.c);
                    v2_1 = ((String) v0_3.b);
                    v6_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v13_2);
                } else {
                    if (v2_3 == 3) {
                        v11_6 = ((com.yunke.repository.model.TokerExecuteUserModel) v0_3.d);
                        p12 = ((com.yunke.repository.db.table.AggregateChatModel) v0_3.c);
                        v2_1 = ((String) v0_3.b);
                        v5_0 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v0_3.a);
                        kotlin.ResultKt.throwOnFailure(v13_2);
                    } else {
                        if (v2_3 == 4) {
                            v11_6 = ((com.yunke.repository.model.TokerExecuteUserModel) v0_3.d);
                            p12 = ((com.yunke.repository.db.table.AggregateChatModel) v0_3.c);
                            v2_1 = ((String) v0_3.b);
                            v4_0 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v0_3.a);
                            kotlin.ResultKt.throwOnFailure(v13_2);
                        } else {
                            if (v2_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_2);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_4);
    }

    private final Object H(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final Object I(kotlin.coroutines.Continuation p4)
    {
        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        return kotlin.Unit.INSTANCE;
    }

    private final Object J(String p26, java.util.List p27, kotlin.coroutines.Continuation p28)
    {
        int v1_1;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v2_0;
        if (!(p28 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$l)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$l(this, p28);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$l) p28);
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$l) p28).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$l) p28).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Boolean v5_12;
        long v12_3;
        com.yunke.rpa.uni.UiObject v4_7;
        com.yunke.rpa.uni.UiObject v4_5;
        Boolean v5_13;
        com.yunke.rpa.uni.UiObject v4_8;
        Object v6_2;
        com.yunke.rpa.uni.UiObject v4_13;
        Boolean v5_10;
        Boolean v5_9;
        int v9_0;
        Boolean v5_2;
        boolean v10_5;
        com.yunke.rpa.uni.UiObject v4_10;
        com.yunke.rpa.uni.UiObject v4_1;
        Object v6_21;
        com.yunke.rpa.uni.UiObject v4_15;
        Boolean v5_15;
        com.yunke.rpa.uni.UiObject v0_7 = v1_1.e;
        String v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v12_2 = 2;
        StringBuilder v13_2 = 1;
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_7);
                com.yunke.rpa.uni.UiObject v0_2 = new java.util.ArrayList();
                v0_2.addAll(p27);
                com.yunke.rpa.uni.UiObject v4_4 = com.yunke.helper.script.Script.a.n();
                Boolean v5_4 = new StringBuilder();
                v5_4.append("发送内容");
                v5_4.append(v0_2);
                com.yunke.util.j.a(v4_4, v5_4.toString());
                v4_1 = v0_2;
                v5_2 = v2_0;
                v1_1.a = v5_2;
                v1_1.b = v4_1;
                v1_1.c = 0;
                v1_1.g = v13_2;
                if (kotlinx.coroutines.DelayKt.delay(500, v1_1) != v3_0) {
                    if (v4_1.size() != 0) {
                        com.yunke.rpa.uni.UiObject v0_6 = ((com.yunke.repository.db.model.MsgContent) v4_1.get(0));
                        v4_1.remove(v0_6);
                        if (!android.text.TextUtils.isEmpty(v0_6.getAnswer())) {
                            Object v6_8 = com.yunke.rpa.api.By.a.q("EditText").w0(v13_2);
                            v1_1.a = v5_2;
                            v1_1.b = v4_1;
                            v1_1.c = v0_6;
                            v1_1.g = v12_2;
                            Object v6_9 = v6_8.l0(3000, v1_1);
                            if (v6_9 != v3_0) {
                                v4_5 = v0_6;
                                v0_7 = v6_9;
                                v6_2 = v4_1;
                                v9_0 = v5_2;
                                boolean v10_0;
                                com.yunke.rpa.uni.UiObject v0_8 = ((com.yunke.rpa.uni.UiObject) v0_7);
                                Boolean v5_7 = com.yunke.helper.script.Script.a.n();
                                if (v0_8 == null) {
                                    v10_0 = 0;
                                } else {
                                    v10_0 = v13_2;
                                }
                                StringBuilder v13_1 = new StringBuilder();
                                v13_1.append("checkContacts eitNode =");
                                v13_1.append(v10_0);
                                v13_1.append(" ");
                                com.yunke.util.j.a(v5_7, v13_1.toString());
                                if (v0_8 != null) {
                                    v1_1.a = v9_0;
                                    v1_1.b = v6_2;
                                    v1_1.c = v4_5;
                                    v1_1.d = v0_8;
                                    v1_1.g = 3;
                                    Boolean v17_0 = v0_8;
                                    int v20_0 = v1_1;
                                    if (com.yunke.rpa.uni.UiObject.B(v17_0, 0, 0, v20_0, 2, 0) != v3_0) {
                                        v5_9 = v4_5;
                                        v4_7 = v17_0;
                                        v1_1 = v20_0;
                                        v1_1.a = v9_0;
                                        v1_1.b = v6_2;
                                        v1_1.c = v5_9;
                                        v1_1.d = v4_7;
                                        v1_1.g = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                            Boolean v17_1 = v4_7;
                                            v4_8 = v6_2;
                                            int v18_1 = String.valueOf(v5_9.getAnswer());
                                            v1_1.a = v9_0;
                                            v1_1.b = v4_8;
                                            v1_1.c = 0;
                                            v1_1.d = 0;
                                            v1_1.g = 5;
                                            int v21_1 = v1_1;
                                            if (com.yunke.rpa.uni.UiObject.P0(v17_1, v18_1, 0, 0, v21_1, 4, 0) != v3_0) {
                                                v5_10 = v9_0;
                                                v1_1 = v21_1;
                                                v1_1.a = v5_10;
                                                v1_1.b = v4_8;
                                                v1_1.g = 6;
                                                v12_3 = 1000;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                    v1_1.a = v5_10;
                                                    v1_1.b = v4_8;
                                                    v1_1.g = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(v12_3, v1_1) != v3_0) {
                                                        com.yunke.rpa.uni.UiObject v0_20 = com.yunke.rpa.api.By.a;
                                                        Object v6_15 = v0_20.q("TextView").n0("发送").r(1).F(2000);
                                                        if (v6_15 != null) {
                                                            com.yunke.rpa.uni.UiObject v0_23;
                                                            if (v6_15.size() <= 1) {
                                                                v0_23 = ((com.yunke.rpa.uni.UiObject) v6_15.get(0));
                                                            } else {
                                                                Object v6_17;
                                                                com.yunke.rpa.uni.UiObject v0_24 = v6_15.iterator();
                                                                if (v0_24.hasNext()) {
                                                                    v6_17 = v0_24.next();
                                                                    if (v0_24.hasNext()) {
                                                                        int v9_10 = ((com.yunke.rpa.uni.UiObject) v6_17).l().bottom;
                                                                        do {
                                                                            boolean v10_3 = v0_24.next();
                                                                            long v12_5 = ((com.yunke.rpa.uni.UiObject) v10_3).l().bottom;
                                                                            if (v9_10 < v12_5) {
                                                                                v6_17 = v10_3;
                                                                                v9_10 = v12_5;
                                                                            }
                                                                        } while(v0_24.hasNext());
                                                                    }
                                                                } else {
                                                                    v6_17 = 0;
                                                                }
                                                                Object v6_18 = ((com.yunke.rpa.uni.UiObject) v6_17);
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到多个发送按钮，选择最下面的按钮");
                                                                v0_23 = v6_18;
                                                            }
                                                            v1_1.a = v5_10;
                                                            v1_1.b = v4_8;
                                                            v1_1.c = v0_23;
                                                            v1_1.g = 8;
                                                            Object v6_20 = v5_10.u(v1_1);
                                                            if (v6_20 != v3_0) {
                                                                v4_10 = v0_23;
                                                                v0_7 = v6_20;
                                                                v6_21 = v5_10;
                                                                v5_12 = v4_8;
                                                                if (!((Boolean) v0_7).booleanValue()) {
                                                                    if (v4_10 != null) {
                                                                        if (v4_10 != null) {
                                                                            long v12 = 2000;
                                                                            if (v4_10 != null) {
                                                                                v1_1.a = v6_21;
                                                                                v1_1.b = v5_12;
                                                                                v1_1.c = v4_10;
                                                                                v1_1.g = 11;
                                                                                v0_7 = v6_21.u(v1_1);
                                                                                if (v0_7 != v3_0) {
                                                                                    if (!((Boolean) v0_7).booleanValue()) {
                                                                                        com.yunke.rpa.uni.UiObject v0_44 = com.yunke.helper.script.Script.a;
                                                                                        com.yunke.util.j.a(v0_44.n(), "checkContacts eitNode 888 ");
                                                                                        if ((!v4_10.isClickable()) || (!v4_10.isEnabled())) {
                                                                                            v10_5 = 2;
                                                                                            v1_1.a = v6_21;
                                                                                            v1_1.b = v5_12;
                                                                                            v1_1.c = 0;
                                                                                            v1_1.g = 12;
                                                                                            int v21_2 = v1_1;
                                                                                            if (com.yunke.rpa.uni.UiObject.B(v4_10, 0, 0, v21_2, 2, 0) != v3_0) {
                                                                                                v4_1 = v5_12;
                                                                                                v5_2 = v6_21;
                                                                                                v1_1 = v21_2;
                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "sendNode oldClicks=");
                                                                                            } else {
                                                                                                return v3_0;
                                                                                            }
                                                                                        } else {
                                                                                            v10_5 = 2;
                                                                                            com.yunke.rpa.uni.UiObject.u(v4_10, 0, 0, 2, 0);
                                                                                            com.yunke.util.j.a(v0_44.n(), "sendNode click=");
                                                                                            v4_1 = v5_12;
                                                                                            v5_2 = v6_21;
                                                                                        }
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                    }
                                                                                } else {
                                                                                    return v3_0;
                                                                                }
                                                                            } else {
                                                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                                                com.yunke.rpa.uni.UiObject v0_53 = com.yunke.helper.script.Script.a.n();
                                                                                int v1_5 = new StringBuilder();
                                                                                v1_5.append("privateLetterSendNode =");
                                                                                v1_5.append(0);
                                                                                v1_5.append(" ");
                                                                                com.yunke.util.j.a(v0_53, v1_5.toString());
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                            }
                                                                        } else {
                                                                            com.yunke.rpa.uni.UiObject v0_39 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1);
                                                                            v1_1.a = v6_21;
                                                                            v1_1.b = v5_12;
                                                                            v1_1.c = 0;
                                                                            v1_1.g = 10;
                                                                            v0_7 = v0_39.l0(2000, v1_1);
                                                                            if (v0_7 != v3_0) {
                                                                                v4_15 = v5_12;
                                                                                v5_15 = v6_21;
                                                                                v6_21 = v5_15;
                                                                                v5_12 = v4_15;
                                                                                v4_10 = ((com.yunke.rpa.uni.UiObject) v0_7);
                                                                            } else {
                                                                                return v3_0;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        com.yunke.rpa.uni.UiObject v0_33 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1);
                                                                        v1_1.a = v6_21;
                                                                        v1_1.b = v5_12;
                                                                        v1_1.c = 0;
                                                                        v1_1.g = 9;
                                                                        v0_7 = v0_33.l0(2000, v1_1);
                                                                        if (v0_7 != v3_0) {
                                                                            v4_13 = v5_12;
                                                                            v5_13 = v6_21;
                                                                            com.yunke.rpa.uni.UiObject v0_34 = ((com.yunke.rpa.uni.UiObject) v0_7);
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "checkContacts eitNode 777 ");
                                                                            v6_21 = v5_13;
                                                                            v5_12 = v4_13;
                                                                            v4_10 = v0_34;
                                                                        } else {
                                                                            return v3_0;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                                return v3_0;
                                                            }
                                                        } else {
                                                            com.yunke.rpa.api.By.h(v0_20, 0, 0, 2, 0);
                                                            com.yunke.rpa.uni.UiObject v0_57 = com.yunke.helper.script.Script.a.n();
                                                            int v1_8 = new StringBuilder();
                                                            v1_8.append("发送私信 =");
                                                            v1_8.append(1);
                                                            v1_8.append(" ");
                                                            com.yunke.util.j.a(v0_57, v1_8.toString());
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                        return v3_0;
                                                    }
                                                } else {
                                                    return v3_0;
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                                return v3_0;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_2);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_2);
                    }
                } else {
                    return v3_0;
                }
            case 1:
                v4_1 = ((java.util.List) v1_1.b);
                v5_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 2:
                v4_5 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                Boolean v5_0 = ((java.util.List) v1_1.b);
                Object v6_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v9_0 = v6_1;
                v6_2 = v5_0;
                break;
            case 3:
                v4_7 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v5_9 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v6_2 = ((java.util.List) v1_1.b);
                v9_0 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 4:
                v4_7 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v5_9 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v6_2 = ((java.util.List) v1_1.b);
                v9_0 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 5:
                v4_8 = ((java.util.List) v1_1.b);
                v5_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 6:
                v4_8 = ((java.util.List) v1_1.b);
                v5_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v12_3 = 1000;
                break;
            case 7:
                v4_8 = ((java.util.List) v1_1.b);
                v5_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 8:
                v4_10 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v5_12 = ((java.util.List) v1_1.b);
                v6_21 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 9:
                v4_13 = ((java.util.List) v1_1.b);
                v5_13 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                break;
            case 10:
                v4_15 = ((java.util.List) v1_1.b);
                v5_15 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v12 = 2000;
                break;
            case 11:
                v4_10 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v5_12 = ((java.util.List) v1_1.b);
                v6_21 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v12 = 2000;
                break;
            case 12:
                v4_1 = ((java.util.List) v1_1.b);
                v5_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v10_5 = 2;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v12_2 = v10_5;
        v13_2 = 1;
    }

    private final Object K(String p15, kotlin.coroutines.Continuation p16)
    {
        String v1_1;
        if (!(p16 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$m)) {
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$m(this, p16);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$m) p16);
            Object v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$m) p16).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$m) p16).f = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v10_1;
        Boolean v9_5;
        Object v0_20;
        long v3_4;
        Boolean v9_1;
        int v16_1;
        Object v0_1 = v1_1.d;
        Object v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v1_1.a = this;
                v0_20 = p15;
                v1_1.b = p15;
                v1_1.f = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v2_1) {
                    v9_5 = this;
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送私信内容");
                    v1_1.a = v9_5;
                    v1_1.b = v0_20;
                    v1_1.f = 2;
                    long v3_14 = v9_5.z(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.c, v1_1);
                    if (v3_14 != v2_1) {
                        v10_1 = v9_5;
                        v9_1 = v0_20;
                        v0_1 = v3_14;
                        Object v0_21 = ((java.util.List) v0_1);
                        v3_4 = (com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.c.size() - v0_21.size());
                        String v11_2 = com.yunke.helper.script.Script.a.n();
                        int v12_1 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.c.size();
                        int v13 = v0_21.size();
                        v16_1 = 1;
                        StringBuilder v5_2 = new StringBuilder();
                        v5_2.append("size===");
                        v5_2.append(v12_1);
                        v5_2.append("---");
                        v5_2.append(v13);
                        com.yunke.util.j.a(v11_2, v5_2.toString());
                        if (v0_21.isEmpty()) {
                            if (v3_4 <= 0) {
                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                v1_1.a = 0;
                                v1_1.b = 0;
                                v1_1.f = 7;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v2_1) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_1);
                                } else {
                                }
                            } else {
                                v1_1.a = 0;
                                v1_1.b = 0;
                                v1_1.f = 5;
                                v0_1 = v10_1.L(v9_1, v3_4, v1_1);
                                if (v0_1 != v2_1) {
                                    if (((Boolean) v0_1).booleanValue()) {
                                        v1_1.f = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(5000, v1_1) != v2_1) {
                                        } else {
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                }
                            }
                        } else {
                            v1_1.a = v10_1;
                            v1_1.b = v9_1;
                            v1_1.c = v3_4;
                            v1_1.f = 3;
                            v0_1 = v10_1.J(v9_1, v0_21, v1_1);
                            if (v0_1 != v2_1) {
                                if (((Boolean) v0_1).booleanValue()) {
                                } else {
                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    v1_1.a = 0;
                                    v1_1.b = 0;
                                    v1_1.f = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v2_1) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
            case 1:
                long v3_8 = ((String) v1_1.b);
                v9_5 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_20 = v3_8;
                break;
            case 2:
                long v3_6 = ((String) v1_1.b);
                Boolean v9_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v10_1 = v9_3;
                v9_1 = v3_6;
                break;
            case 3:
                v3_4 = v1_1.c;
                v9_1 = ((String) v1_1.b);
                v10_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16_1 = 1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16_1 = 1;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16_1 = 1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16_1 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_1;
    }

    private final Object L(String p20, int p21, kotlin.coroutines.Continuation p22)
    {
        String v2_1;
        if (!(p22 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$n)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$n(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$n) p22);
            int v3_24 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$n) p22).g;
            if ((v3_24 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$n) p22).g = (v3_24 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$n v8_0 = v2_1;
        Object v10_12;
        Object v10_14;
        Object v1_7;
        int v16;
        int v9_5;
        int v7_1;
        int v3_13;
        StringBuilder v11_0;
        Object v1_28;
        int v17;
        int v7_3;
        Boolean v12_0;
        int v9_8;
        int v7_5;
        int v3_1;
        int v3_20;
        int v4_10;
        int v4_11;
        Object v1_2;
        Object v1_1 = v8_0.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v8_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v8_0.a = this;
                v1_28 = p21;
                v8_0.b = p21;
                v8_0.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v8_0) != v2_2) {
                    v7_1 = this;
                    int v3_29 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("相册");
                    v8_0.a = v7_1;
                    v8_0.b = v1_28;
                    v8_0.g = 2;
                    int v3_0 = v3_29.l0(2000, v8_0);
                    if (v3_0 != v2_2) {
                        v3_1 = v1_28;
                        v1_1 = v3_0;
                        v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        if (v1_2 != null) {
                            v11_0 = 0;
                            v17 = 1;
                            v12_0 = 2;
                            int v14_6 = v3_1;
                            Object v15_4 = v7_1;
                            int v4_17 = (((v1_2.l().right - v1_2.l().left) / v12_0) + v1_2.l().left);
                            int v5_13 = (v1_2.l().top - ((v1_2.l().bottom - v1_2.l().top) * v12_0));
                            v8_0.a = v15_4;
                            v8_0.b = v14_6;
                            v8_0.c = v4_17;
                            v8_0.d = v5_13;
                            v8_0.g = 8;
                            if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v4_17, v5_13, 0, 0, v8_0, 8, 0) != v2_2) {
                                v7_5 = v4_17;
                                v3_20 = v5_13;
                                v9_8 = v14_6;
                                v10_14 = v15_4;
                                Object v1_19 = com.yunke.helper.script.Script.a.n();
                                int v4_19 = new StringBuilder();
                                v4_19.append("x==");
                                v4_19.append(v7_5);
                                v4_19.append("-----y==");
                                v4_19.append(v3_20);
                                v4_19.append("--");
                                com.yunke.util.j.a(v1_19, v4_19.toString());
                                v8_0.a = 0;
                                v8_0.g = 9;
                                v1_1 = v10_14.v(v9_8, v8_0);
                                if (v1_1 != v2_2) {
                                    if (!((Boolean) v1_1).booleanValue()) {
                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v11_0, v11_0, v12_0, 0);
                                    }
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17);
                                } else {
                                }
                            } else {
                            }
                        } else {
                            Object v1_5 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                            v8_0.a = v7_1;
                            v8_0.b = v3_1;
                            v8_0.g = 3;
                            v1_1 = v1_5.l0(1000, v8_0);
                            if (v1_1 != v2_2) {
                                Object v1_6 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                if (v1_6 == null) {
                                    v16 = 0;
                                    v17 = 1;
                                    v1_7 = 2;
                                    v8_0.a = v7_1;
                                    v8_0.b = v3_1;
                                    v8_0.g = 6;
                                    v4_10 = 2000;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v8_0) != v2_2) {
                                        int v6_15 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("相册");
                                        v8_0.a = v7_1;
                                        v8_0.b = v3_1;
                                        v8_0.g = 7;
                                        v4_11 = v6_15.l0(v4_10, v8_0);
                                        if (v4_11 != v2_2) {
                                            int v4_12 = ((com.yunke.rpa.uni.UiObject) v4_11);
                                            if (v4_12 != 0) {
                                                v12_0 = v1_7;
                                                v1_2 = v4_12;
                                                v11_0 = v16;
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16);
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    int v9_3 = com.yunke.rpa.api.By.a;
                                    int v6_4 = com.yunke.rpa.uni.BySelector.G(v9_3.n(v1_6.l().right, v1_6.l().top, com.blankj.utilcode.util.g1.d(), v1_6.l().bottom).m("android.widget.ImageView"), 0, 1, 0);
                                    if (v6_4 != 0) {
                                        v1_7 = 2;
                                        Object v15_2 = v3_1;
                                        v16 = 0;
                                        v17 = 1;
                                        int v14_1 = v7_1;
                                        int v3_4 = com.yunke.helper.script.Script.a.n();
                                        int v4_0 = v6_4.size();
                                        int v5_1 = new StringBuilder();
                                        v5_1.append(v4_0);
                                        v5_1.append("-------imageview点击");
                                        com.yunke.util.j.a(v3_4, v5_1.toString());
                                        int v3_8 = ((com.yunke.rpa.uni.UiObject) v6_4.get((v6_4.size() - 1)));
                                        v8_0.a = v14_1;
                                        v8_0.b = v15_2;
                                        v8_0.g = 5;
                                        int v6_5 = v8_0;
                                        v8_0 = v6_5;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6_5, 2, 0) != v2_2) {
                                            v7_1 = v14_1;
                                            v3_1 = v15_2;
                                        } else {
                                        }
                                    } else {
                                        int v6_8 = (v1_6.l().top + ((v1_6.l().bottom - v1_6.l().top) / 2));
                                        Object v10_8 = com.yunke.common.utils.e0.b(com.yunke.helper.UiApp.mContext);
                                        Object v10_10 = ((v10_8 - ((v10_8 - v1_6.l().right) / 2)) - 10);
                                        v8_0.a = v7_1;
                                        v8_0.b = v3_1;
                                        v8_0.c = v6_8;
                                        v8_0.d = v10_10;
                                        v8_0.g = 4;
                                        int v5_3 = v6_8;
                                        v16 = 0;
                                        int v4_6 = v10_10;
                                        v17 = 1;
                                        v1_7 = 2;
                                        if (com.yunke.rpa.api.By.R(v9_3, v4_6, v5_3, 0, 0, v8_0, 8, 0) != v2_2) {
                                            v3_13 = v4_6;
                                            v7_3 = v5_3;
                                            v10_12 = v7_1;
                                            v9_5 = v3_1;
                                            int v4_8 = com.yunke.helper.script.Script.a.n();
                                            int v5_6 = new StringBuilder();
                                            v5_6.append("x=");
                                            v5_6.append(v3_13);
                                            v5_6.append("---y=");
                                            v5_6.append(v7_3);
                                            com.yunke.util.j.a(v4_8, v5_6.toString());
                                            v3_1 = v9_5;
                                            v7_1 = v10_12;
                                        } else {
                                        }
                                    }
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                int v3_25 = v8_0.b;
                v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_28 = v3_25;
                break;
            case 2:
                v3_1 = v8_0.b;
                v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v3_1 = v8_0.b;
                v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_13 = v8_0.d;
                v7_3 = v8_0.c;
                v9_5 = v8_0.b;
                v10_12 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                v17 = 1;
                v1_7 = 2;
                break;
            case 5:
                v3_1 = v8_0.b;
                v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                v17 = 1;
                v1_7 = 2;
                break;
            case 6:
                v3_1 = v8_0.b;
                v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                v17 = 1;
                v1_7 = 2;
                v4_10 = 2000;
                break;
            case 7:
                v3_1 = v8_0.b;
                v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = 0;
                v17 = 1;
                v4_11 = v1_1;
                v1_7 = 2;
                break;
            case 8:
                v3_20 = v8_0.d;
                v7_5 = v8_0.c;
                v9_8 = v8_0.b;
                v10_14 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_0 = 0;
                v17 = 1;
                v12_0 = 2;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_0 = 0;
                v17 = 1;
                v12_0 = 2;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public static synthetic Object N(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, String p1, com.yunke.repository.db.table.AggregateChatModel p2, com.yunke.repository.db.table.AppInstanceModel p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.M(p1, p2, p3, p4);
    }

    public static synthetic Object P(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, String p1, com.yunke.repository.db.table.AggregateChatModel p2, com.yunke.repository.db.table.AppInstanceModel p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.O(p1, p2, p3, p4);
    }

    private final Object Q(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$q)) {
            v0_4 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$q(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$q) p15);
            com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$q) p15).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$q) p15).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$q v4 = v0_4;
        Object v15_7 = v4.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v15_7);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
            Object v15_13 = com.yunke.rpa.api.By.a.z("首页").m("android.view.ViewGroup").w0(1);
            v4.c = 1;
            v15_7 = v15_13.l0(200, v4);
            if (v15_7 != v0_2) {
                com.yunke.rpa.uni.UiObject v1_8 = ((com.yunke.rpa.uni.UiObject) v15_7);
                if (v1_8 != null) {
                    if ((!v1_8.isClickable()) || (!v1_8.isEnabled())) {
                        v4.c = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 2, 0) != v0_2) {
                            v4.c = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                Object v15_22 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("搜索").w0(1);
                                v4.c = 4;
                                v15_7 = v15_22.l0(2000, v4);
                                if (v15_7 != v0_2) {
                                    com.yunke.rpa.uni.UiObject v1_14 = ((com.yunke.rpa.uni.UiObject) v15_7);
                                    if (v1_14 != null) {
                                        if ((!v1_14.isClickable()) || (!v1_14.isEnabled())) {
                                            v4.c = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_14, 0, 0, v4, 2, 0) == v0_2) {
                                                return v0_2;
                                            }
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v1_14, 0, 0, 2, 0);
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                }
                            }
                        }
                    } else {
                        com.yunke.rpa.uni.UiObject.u(v1_8, 0, 0, 2, 0);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v15_7);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v15_7);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v15_7);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v15_7);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v15_7);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object a(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s(p1);
    }

    public static final synthetic Object b(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.t(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.v(p1, p2);
    }

    public static final synthetic Object e(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, com.yunke.rpa.uni.UiObject p1, String p2, com.yunke.repository.db.table.AggregateChatModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.w(p1, p2, p3, p4);
    }

    public static final synthetic Object f(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.z(p1, p2);
    }

    public static final synthetic Object g(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.B(p1);
    }

    public static final synthetic Object h(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.C(p1);
    }

    public static final synthetic Object i(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.D(p1, p2);
    }

    public static final synthetic Object j(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, com.yunke.repository.db.table.AggregateChatModel p1, String p2, com.yunke.repository.model.TokerExecuteUserModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.E(p1, p2, p3, p4);
    }

    public static final synthetic Object k(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, com.yunke.repository.db.table.AggregateChatModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.F(p1, p2, p3);
    }

    public static final synthetic Object l(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, String p1, com.yunke.repository.db.table.AggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.G(p1, p2, p3);
    }

    public static final synthetic Object m(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.H(p1);
    }

    public static final synthetic Object n(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.I(p1);
    }

    public static final synthetic Object o(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, String p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        return p0.J(p1, p2, p3);
    }

    public static final synthetic Object p(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.K(p1, p2);
    }

    public static final synthetic Object q(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, String p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.L(p1, p2, p3);
    }

    public static final synthetic Object r(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Q(p1);
    }

    private final Object s(kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$a)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$a(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$a) p19);
            int v3_26 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$a) p19).d;
            if ((v3_26 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$a) p19).d = (v3_26 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$a v7 = v2_1;
        int v3_24;
        long v11;
        int v3_2;
        int v4_12;
        int v4_3;
        String v1_1;
        int v3_4;
        String v1_2 = v7.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7.a = this;
                v7.d = 1;
                v1_2 = this.u(v7);
                if (v1_2 != v2_2) {
                    v3_24 = this;
                    if (!((Boolean) v1_2).booleanValue()) {
                        String v1_30 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                        v7.a = v3_24;
                        v7.d = 2;
                        v1_2 = v1_30.l0(2000, v7);
                        if (v1_2 != v2_2) {
                            String v1_31 = ((com.yunke.rpa.uni.UiObject) v1_2);
                            if (v1_31 != null) {
                                String v6_6 = ((com.yunke.repository.model.TokerExecuteUserModel) com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.d.get(0));
                                int v8_4 = com.yunke.helper.script.Script.a.n();
                                int v4_16 = new StringBuilder();
                                v4_16.append("查询内容");
                                v4_16.append(v6_6);
                                com.yunke.util.j.a(v8_4, v4_16.toString());
                                int v4_0 = v6_6.getThirdUserId();
                                v7.a = v3_24;
                                v7.d = 3;
                                v11 = 2000;
                                v1_1 = 5;
                                if (com.yunke.rpa.uni.UiObject.P0(v1_31, v4_0, 0, 0, v7, 4, 0) != v2_2) {
                                    v3_2 = v3_24;
                                    v7.a = v3_2;
                                    v7.d = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(v11, v7) != v2_2) {
                                        v7.a = v3_2;
                                        v7.d = v1_1;
                                        v4_3 = v3_2.A(v1_1, "android.widget.Button", "搜索", v7);
                                        if (v4_3 != v2_2) {
                                            if (((Boolean) v4_3).booleanValue()) {
                                                v7.a = 0;
                                                v7.d = 6;
                                                v3_4 = v3_2.y(v7);
                                                if (v3_4 != v2_2) {
                                                    int v3_5 = ((String) v3_4);
                                                    if (v3_5 == 0) {
                                                    } else {
                                                        int v4_8 = com.yunke.helper.script.Script.a.n();
                                                        String v5_2 = new StringBuilder();
                                                        v5_2.append("getHorizontalScrollView未找到---");
                                                        v5_2.append(v3_5);
                                                        com.yunke.util.j.a(v4_8, v5_2.toString());
                                                        v7.d = 7;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v2_2) {
                                                            v7.d = 8;
                                                            v1_2 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.a.A(v1_1, "android.widget.Button", "搜索", v7);
                                                            if (v1_2 != v2_2) {
                                                                if (!((Boolean) v1_2).booleanValue()) {
                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "搜索---11---111");
                                                                }
                                                                v7.d = 9;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v2_2) {
                                                                    v7.d = 10;
                                                                    v1_2 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.a.y(v7);
                                                                    if (v1_2 != v2_2) {
                                                                        String v1_10 = ((String) v1_2);
                                                                        if (v1_10 == null) {
                                                                        } else {
                                                                            int v3_15 = com.yunke.helper.script.Script.a.n();
                                                                            int v4_11 = new StringBuilder();
                                                                            v4_11.append("getHorizontalScrollView未找到22222---");
                                                                            v4_11.append(v1_10);
                                                                            com.yunke.util.j.a(v3_15, v4_11.toString());
                                                                            v7.d = 11;
                                                                            v4_12 = 3;
                                                                            v1_2 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.a.A(3, "android.widget.TextView", "用户", v7);
                                                                            if (v1_2 != v2_2) {
                                                                                if (((Boolean) v1_2).booleanValue()) {
                                                                                } else {
                                                                                    v7.d = 12;
                                                                                    v1_2 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.a.A(v4_12, "android.widget.TextView", "账号", v7);
                                                                                    if (v1_2 != v2_2) {
                                                                                        if (((Boolean) v1_2).booleanValue()) {
                                                                                        } else {
                                                                                            return "找不到用户";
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
                                                return "未找到搜索框";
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
                                return "暂未找到输入框";
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        return "任务中断";
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_24 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 2:
                v3_24 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11 = 2000;
                v1_1 = 5;
                break;
            case 4:
                v3_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 5;
                break;
            case 5:
                v3_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v7.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_3 = v1_2;
                v1_1 = 5;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v3_4 = v1_2;
                v1_1 = 5;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 5;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_12 = 3;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "addEditViewMsg----正常，准备下一步");
        return 0;
    }

    private final Object t(String p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$b)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$b(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$b) p20);
            Boolean v3_29 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$b) p20).d;
            if ((v3_29 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$b) p20).d = (v3_29 - -2147483648);
            }
        }
        String v6_1 = v2_1;
        Boolean v3_9;
        Boolean v3_28;
        String v7_2;
        Object v1_1;
        int v9_2;
        Boolean v3_11;
        Boolean v3_25;
        Boolean v3_17;
        String v7_4;
        Object v1_11;
        Object v1_2 = v6_1.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v15 = 0;
        switch (v6_1.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_11 = p19;
                v6_1.a = p19;
                v6_1.d = 1;
                v3_28 = this.u(v6_1);
                if (v3_28 != v2_2) {
                    if ((!((Boolean) v3_28).booleanValue()) && (v1_11 != null)) {
                        Boolean v3_34 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                        v6_1.a = v1_11;
                        v6_1.d = 2;
                        Boolean v3_35 = v3_34.l0(2000, v6_1);
                        if (v3_35 != v2_2) {
                            v3_25 = v1_11;
                            v1_2 = v3_35;
                            Object v1_12 = ((com.yunke.rpa.uni.UiObject) v1_2);
                            if (v1_12 != null) {
                                String v7_7 = com.yunke.helper.script.Script.a.n();
                                int v8_4 = new StringBuilder();
                                v8_4.append("查询内容");
                                v8_4.append(v3_25);
                                com.yunke.util.j.a(v7_7, v8_4.toString());
                                v6_1.a = 0;
                                v6_1.d = 3;
                                v7_2 = v6_1;
                                v1_1 = 1;
                                if (com.yunke.rpa.uni.UiObject.P0(v1_12, v3_25, 0, 0, v7_2, 4, 0) != v2_2) {
                                    v7_2.d = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v7_2) != v2_2) {
                                        Boolean v3_8 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("搜索").w0(v1_1);
                                        v7_2.d = 5;
                                        v3_9 = v3_8.l0(1000, v7_2);
                                        if (v3_9 != v2_2) {
                                            Boolean v3_10 = ((com.yunke.rpa.uni.UiObject) v3_9);
                                            v9_2 = 0;
                                            if (v3_10 == null) {
                                                v3_11 = 0;
                                                if (v3_11 != null) {
                                                    Boolean v3_16 = com.yunke.rpa.api.By.a.q("android.widget.HorizontalScrollView").w0(v1_1);
                                                    v7_2.d = 7;
                                                    v3_17 = v3_16.l0(1000, v7_2);
                                                    if (v3_17 != v2_2) {
                                                        Boolean v3_18 = ((com.yunke.rpa.uni.UiObject) v3_17);
                                                        if (v3_18 == null) {
                                                        } else {
                                                            Boolean v3_19 = v3_18.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("用户").w0(v1_1));
                                                            if (v3_19 == null) {
                                                                if (v15 != null) {
                                                                    v15 = kotlin.Unit.INSTANCE;
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9_2);
                                                                }
                                                            } else {
                                                                v7_2.d = 8;
                                                                String v6_2 = v7_2;
                                                                v7_4 = v6_2;
                                                                if (com.yunke.rpa.uni.UiObject.B(v3_19, 0, 0, v6_2, 2, 0) != v2_2) {
                                                                    v7_4.d = 9;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7_4) != v2_2) {
                                                                        v15 = kotlin.Unit.INSTANCE;
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9_2);
                                                }
                                            } else {
                                                com.yunke.rpa.uni.UiObject.u(v3_10, 0, 0, 2, 0);
                                                v7_2.d = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v7_2) != v2_2) {
                                                    v3_11 = kotlin.Unit.INSTANCE;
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
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    return v2_2;
                }
            case 1:
                Boolean v3_27 = ((String) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v3_28 = v1_2;
                v1_11 = v3_27;
                break;
            case 2:
                v3_25 = ((String) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                v7_2 = v6_1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                v7_2 = v6_1;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v3_9 = v1_2;
                v1_1 = 1;
                v7_2 = v6_1;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                v9_2 = 0;
                v7_2 = v6_1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v3_17 = v1_2;
                v1_1 = 1;
                v9_2 = 0;
                v7_2 = v6_1;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                v9_2 = 0;
                v7_4 = v6_1;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                v9_2 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v15 != null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9_2);
        }
    }

    private final Object u(kotlin.coroutines.Continuation p3)
    {
        String v3_0 = com.yunke.helper.script.Script.a;
        boolean v0 = v3_0.h();
        if (v0) {
            String v1_1 = com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.e;
            if (v1_1 == null) {
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.e = (v1_1 + 1);
                com.yunke.util.j.a(v3_0.n(), "任务主动中断");
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    private final Object v(int p27, kotlin.coroutines.Continuation p28)
    {
        String v2_1;
        if (!(p28 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$c)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$c(this, p28);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$c) p28);
            Boolean v3_16 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$c) p28).g;
            if ((v3_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$c) p28).g = (v3_16 - -2147483648);
            }
        }
        int v6_0 = v2_1;
        Boolean v7_17;
        Boolean v3_12;
        String v4_3;
        String v4_4;
        int v9_0;
        int v11_2;
        String v4_10;
        Boolean v3_6;
        int v5_0;
        Boolean v1_18;
        Boolean v7_11;
        int v8_14;
        int v5_6;
        Boolean v1_1;
        Boolean v1_2 = v6_0.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6_0.a = this;
                v1_1 = p27;
                v6_0.c = p27;
                v6_0.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                    v5_0 = this;
                    Boolean v3_3 = com.yunke.rpa.api.By.a.q("TextView").n0("全部");
                    v6_0.a = v5_0;
                    v6_0.c = v1_1;
                    v6_0.g = 2;
                    Boolean v3_5 = v3_3.l0(1000, v6_0);
                    if (v3_5 != v2_2) {
                        v3_6 = v1_1;
                        v1_2 = v3_5;
                        int v8_0;
                        Boolean v1_3 = ((com.yunke.rpa.uni.UiObject) v1_2);
                        Boolean v7_2 = com.yunke.helper.script.Script.a.n();
                        if (v1_3 == null) {
                            v8_0 = 0;
                        } else {
                            v8_0 = 1;
                        }
                        int v11_1 = new StringBuilder();
                        v11_1.append("全部");
                        v11_1.append(v8_0);
                        com.yunke.util.j.a(v7_2, v11_1.toString());
                        if (v1_3 == null) {
                            int v16 = v5_0;
                            v9_0 = 2000;
                            v11_2 = 0;
                            v6_0.a = v5_0;
                            v6_0.c = v3_6;
                            v6_0.g = 7;
                            v1_2 = v5_0.u(v6_0);
                            if (v1_2 != v2_2) {
                                v4_4 = v5_0;
                                if (!((Boolean) v1_2).booleanValue()) {
                                    Boolean v1_16 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager").w0(1);
                                    v6_0.a = v4_4;
                                    v6_0.c = v3_6;
                                    v6_0.g = 8;
                                    v1_2 = v1_16.l0(v9_0, v6_0);
                                    if (v1_2 != v2_2) {
                                        int v8_3;
                                        Boolean v1_17 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                        int v5_4 = com.yunke.helper.script.Script.a;
                                        Boolean v7_5 = v5_4.n();
                                        if (v1_17 != null) {
                                            v8_3 = v11_2;
                                        } else {
                                            v8_3 = 1;
                                        }
                                        int v9_3 = new StringBuilder();
                                        v9_3.append("vpNode");
                                        v9_3.append(v8_3);
                                        com.yunke.util.j.a(v7_5, v9_3.toString());
                                        if (v1_17 != null) {
                                            v1_18 = v1_17.N(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                            if (v1_18 != null) {
                                                Boolean v7_10 = v1_18.p();
                                                int v5_5 = v5_4.n();
                                                int v8_7 = new StringBuilder();
                                                v8_7.append("recyclerView");
                                                v8_7.append(v11_2);
                                                v8_7.append("---size");
                                                v8_7.append(v7_10);
                                                com.yunke.util.j.a(v5_5, v8_7.toString());
                                                if (v7_10 != null) {
                                                    if (v3_6 > v7_10) {
                                                        v3_6 = v7_10;
                                                    }
                                                    v5_6 = v11_2;
                                                    if (v5_6 >= v3_6) {
                                                        v7_11 = v6_0;
                                                        Boolean v1_21 = com.yunke.rpa.api.By.a.S0("发送").w0(1);
                                                        v7_11.a = v4_4;
                                                        v7_11.b = 0;
                                                        v7_11.g = 11;
                                                        v1_2 = v1_21.l0(3000, v7_11);
                                                        if (v1_2 != v2_2) {
                                                            v3_12 = v4_4;
                                                            int v5_8;
                                                            String v4_7 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                            Boolean v1_23 = com.yunke.helper.script.Script.a.n();
                                                            if (v4_7 != null) {
                                                                v5_8 = v11_2;
                                                            } else {
                                                                v5_8 = 1;
                                                            }
                                                            com.yunke.util.j.a(v1_23, String.valueOf(v5_8));
                                                            if (v4_7 == null) {
                                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v11_2, v11_2, 2, 0);
                                                                v7_11.a = 0;
                                                                v7_11.g = 14;
                                                                v1_2 = v3_12.u(v7_11);
                                                                if (v1_2 != v2_2) {
                                                                    if (!((Boolean) v1_2).booleanValue()) {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_2);
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                v7_11.a = v3_12;
                                                                v7_11.g = 12;
                                                                if (com.yunke.rpa.uni.UiObject.B(v4_7, 0, 0, v7_11, 2, 0) != v2_2) {
                                                                    v6_0 = v7_11;
                                                                    v6_0.a = v3_12;
                                                                    v6_0.g = 13;
                                                                    if (kotlinx.coroutines.DelayKt.delay(3000, v6_0) != v2_2) {
                                                                        v7_11 = v6_0;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        Boolean v7_12 = v1_18.o(v5_6);
                                                        if (v7_12 != null) {
                                                            int v18 = (v7_12.l().right - ((v7_12.l().right - v7_12.l().left) / 25));
                                                            int v19 = (v7_12.l().top + ((v7_12.l().bottom - v7_12.l().top) / 25));
                                                            v6_0.a = v4_4;
                                                            v6_0.b = v1_18;
                                                            v6_0.c = v5_6;
                                                            v6_0.d = v3_6;
                                                            v6_0.g = 9;
                                                            int v22 = v6_0;
                                                            if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v18, v19, 0, 0, v22, 8, 0) != v2_2) {
                                                                v8_14 = v4_4;
                                                                v4_10 = v5_6;
                                                                v6_0 = v22;
                                                                v7_17 = v1_18;
                                                                v6_0.a = v8_14;
                                                                v6_0.b = v7_17;
                                                                v6_0.c = v4_10;
                                                                v6_0.d = v3_6;
                                                                v6_0.g = 10;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                }
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_2);
                                                        }
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_2);
                                                }
                                            }
                                        }
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_2);
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_2);
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            v6_0.a = v5_0;
                            v6_0.c = v3_6;
                            v6_0.g = 3;
                            v9_0 = 2000;
                            v11_2 = 0;
                            if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v6_0, 2, 0) != v2_2) {
                                v4_3 = v5_0;
                                v6_0.a = v4_3;
                                v6_0.c = v3_6;
                                v6_0.g = 4;
                                if (kotlinx.coroutines.DelayKt.delay(v9_0, v6_0) != v2_2) {
                                    v6_0.a = v4_3;
                                    v6_0.c = v3_6;
                                    v6_0.g = 5;
                                    if (v4_3.C(v6_0) != v2_2) {
                                        v6_0.a = v4_3;
                                        v6_0.c = v3_6;
                                        v6_0.g = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                            v5_0 = v4_3;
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
                } else {
                    return v2_2;
                }
            case 1:
                Boolean v3_17 = v6_0.c;
                v5_0 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = v3_17;
                break;
            case 2:
                v3_6 = v6_0.c;
                v5_0 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_6 = v6_0.c;
                v4_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 4:
                v3_6 = v6_0.c;
                v4_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 5:
                v3_6 = v6_0.c;
                v4_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 6:
                v3_6 = v6_0.c;
                v4_3 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 7:
                v3_6 = v6_0.c;
                v4_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = 2000;
                v11_2 = 0;
                break;
            case 8:
                v3_6 = v6_0.c;
                v4_4 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 9:
                v3_6 = v6_0.d;
                v4_10 = v6_0.c;
                v7_17 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_14 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 10:
                v3_6 = v6_0.d;
                v4_10 = v6_0.c;
                v7_17 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v8_14 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 11:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7_11 = v6_0;
                v11_2 = 0;
                break;
            case 12:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 13:
                v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_2 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v1_18 = v7_17;
        v5_6 = (v4_10 + 1);
        v4_4 = v8_14;
    }

    private final Object w(com.yunke.rpa.uni.UiObject p19, String p20, com.yunke.repository.db.table.AggregateChatModel p21, kotlin.coroutines.Continuation p22)
    {
        String v2_1;
        if (!(p22 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$d)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$d(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$d) p22);
            com.yunke.repository.db.table.AggregateChatModel v3_12 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$d) p22).f;
            if ((v3_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$d) p22).f = (v3_12 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$d v6 = v2_1;
        int v8_1;
        int v22_2;
        com.yunke.repository.db.table.AggregateChatModel v3_5;
        Boolean v7_4;
        Object v1_1;
        Boolean v7_5;
        int v22_1;
        Object v1_4 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_6 = 0;
        String v5_2 = 0;
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "-----clickItemAndSendMessage----");
                v6.a = this;
                v1_1 = p20;
                v6.b = p20;
                v6.c = p21;
                v6.f = 1;
                v22_1 = 0;
                if (com.yunke.rpa.uni.UiObject.B(p19, 0, 0, v6, 2, 0) != v2_2) {
                    v3_5 = p21;
                    v8_1 = this;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击item");
                    v6.a = v8_1;
                    v6.b = v1_1;
                    v6.c = v3_5;
                    v6.f = 2;
                    int v4_3 = v8_1.u(v6);
                    if (v4_3 != v2_2) {
                        v7_4 = v1_1;
                        v1_4 = v4_3;
                        if (!((Boolean) v1_4).booleanValue()) {
                            v6.a = v8_1;
                            v6.b = v7_4;
                            v6.c = v3_5;
                            v6.f = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                Object v1_11 = com.yunke.rpa.api.By.a.R0("关注").w0(1);
                                v6.a = v8_1;
                                v6.b = v7_4;
                                v6.c = v3_5;
                                v6.f = 4;
                                v1_4 = v1_11.l0(1000, v6);
                                if (v1_4 != v2_2) {
                                    Object v1_12 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                    if (v1_12 == null) {
                                        v5_2 = v22_1;
                                        v22_2 = 1;
                                        v4_6 = 0;
                                        v6.a = v8_1;
                                        v6.b = v7_4;
                                        v6.c = v3_5;
                                        v6.f = 8;
                                        v1_4 = v8_1.B(v6);
                                        if (v1_4 != v2_2) {
                                            String v10_1;
                                            Object v1_25 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                            String v9_2 = com.yunke.helper.script.Script.a.n();
                                            if (v1_25 != null) {
                                                v10_1 = v5_2;
                                            } else {
                                                v10_1 = v22_2;
                                            }
                                            com.yunke.util.j.a(v9_2, String.valueOf(v10_1));
                                            if (v1_25 != null) {
                                                com.yunke.rpa.uni.UiObject.u(v1_25, v5_2, v5_2, 2, v4_6);
                                                v6.a = v8_1;
                                                v6.b = v7_4;
                                                v6.c = v3_5;
                                                v6.f = 9;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                    Object v1_28 = v7_4;
                                                    v7_5 = v8_1;
                                                    v6.a = v7_5;
                                                    v6.b = v3_5;
                                                    v6.c = v4_6;
                                                    v6.f = 10;
                                                    v1_4 = v7_5.K(v1_28, v6);
                                                    if (v1_4 != v2_2) {
                                                        if (!((Boolean) v1_4).booleanValue()) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_2);
                                                        } else {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("私信发送完成");
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "私信发送完成");
                                                            v6.a = v4_6;
                                                            v6.b = v4_6;
                                                            v6.f = 11;
                                                            if (v7_5.x(v3_5, v6) != v2_2) {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v22_2);
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_2);
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了关注");
                                        v5_2 = v22_1;
                                        v4_6 = 0;
                                        com.yunke.rpa.uni.UiObject.u(v1_12, v5_2, v5_2, 2, 0);
                                        v6.a = v8_1;
                                        v6.b = v7_4;
                                        v6.c = v3_5;
                                        v6.f = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                            v22_2 = 1;
                                            Object v1_17 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("不再提醒");
                                            v6.a = v8_1;
                                            v6.b = v7_4;
                                            v6.c = v3_5;
                                            v6.f = 6;
                                            v1_4 = v1_17.l0(2000, v6);
                                            if (v1_4 != v2_2) {
                                                if (((com.yunke.rpa.uni.UiObject) v1_4) == null) {
                                                } else {
                                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v5_2, v5_2, 2, v4_6);
                                                    v6.a = v8_1;
                                                    v6.b = v7_4;
                                                    v6.c = v3_5;
                                                    v6.f = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "不再提醒");
                                                    } else {
                                                    }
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
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v22_1);
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                v3_5 = ((com.yunke.repository.db.table.AggregateChatModel) v6.c);
                Boolean v7_1 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v22_1 = 0;
                v1_1 = v7_1;
                break;
            case 2:
                v3_5 = ((com.yunke.repository.db.table.AggregateChatModel) v6.c);
                v7_4 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v22_1 = 0;
                break;
            case 3:
                v3_5 = ((com.yunke.repository.db.table.AggregateChatModel) v6.c);
                v7_4 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v22_1 = 0;
                break;
            case 4:
                v3_5 = ((com.yunke.repository.db.table.AggregateChatModel) v6.c);
                v7_4 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v22_1 = 0;
                break;
            case 5:
                v3_5 = ((com.yunke.repository.db.table.AggregateChatModel) v6.c);
                v7_4 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 6:
                v3_5 = ((com.yunke.repository.db.table.AggregateChatModel) v6.c);
                v7_4 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v22_2 = 1;
                break;
            case 7:
                v3_5 = ((com.yunke.repository.db.table.AggregateChatModel) v6.c);
                v7_4 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v22_2 = 1;
                break;
            case 8:
                v3_5 = ((com.yunke.repository.db.table.AggregateChatModel) v6.c);
                v7_4 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v22_2 = 1;
                break;
            case 9:
                v3_5 = ((com.yunke.repository.db.table.AggregateChatModel) v6.c);
                v7_4 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v22_2 = 1;
                break;
            case 10:
                v3_5 = ((com.yunke.repository.db.table.AggregateChatModel) v6.b);
                v7_5 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v22_2 = 1;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v22_2 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v22_2);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    private final Object z(java.util.List p4, kotlin.coroutines.Continuation p5)
    {
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        java.util.Iterator v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            com.yunke.repository.db.model.MsgContent v0_0 = ((com.yunke.repository.db.model.MsgContent) v4_1.next());
            if ((!android.text.TextUtils.isEmpty(v0_0.getAnswer())) && (kotlin.jvm.internal.Intrinsics.areEqual(v0_0.getAnswerType(), "1"))) {
                v5_1.add(v0_0);
            }
        }
        return v5_1;
    }

    public final Object A(int p19, String p20, String p21, kotlin.coroutines.Continuation p22)
    {
        int v1_2;
        if (!(p22 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$f)) {
            v1_2 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$f(this, p22);
        } else {
            v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$f) p22);
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$f) p22).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$f) p22).g = (v2_2 - -2147483648);
            }
        }
        int v1_4;
        com.yunke.rpa.uni.UiObject v4_1;
        int v12_0;
        IllegalStateException v0_5;
        com.yunke.rpa.uni.UiObject v4_2;
        int v13_1;
        int v12_2;
        String v11_0;
        String v11_1;
        IllegalStateException v0_4 = v1_2.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v4_0 = v1_2.g;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_4);
            v0_5 = p19;
            v4_1 = p21;
            v11_0 = v1_2;
            v12_0 = 0;
            v1_4 = p20;
            if (v12_0 >= v0_5) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                v11_0.c = v1_4;
                v11_0.d = v4_1;
                v11_0.a = v0_5;
                v11_0.b = v12_0;
                v11_0.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, v11_0) != v3_0) {
                    v12_2 = v4_1;
                    v4_2 = v12_0;
                    v13_1 = v1_4;
                    v1_2 = v11_0;
                    v11_1 = v0_5;
                    IllegalStateException v0_12 = com.yunke.rpa.api.By.a.q(v13_1).n0(v12_2).w0(1);
                    v1_2.c = v13_1;
                    v1_2.d = v12_2;
                    v1_2.a = v11_1;
                    v1_2.b = v4_2;
                    v1_2.g = 2;
                    v0_4 = v0_12.l0(500, v1_2);
                    if (v0_4 == v3_0) {
                        return v3_0;
                    } else {
                        String v15 = v1_2;
                        v1_4 = v13_1;
                        IllegalStateException v0_6 = ((com.yunke.rpa.uni.UiObject) v0_4);
                        if (v0_6 == null) {
                            v4_1 = v12_2;
                            v12_0 = (v4_2 + 1);
                            v0_5 = v11_1;
                            v11_0 = v15;
                        } else {
                            v15.c = 0;
                            v15.d = 0;
                            v15.g = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v0_6, 0, 0, v15, 2, 0) == v3_0) {
                                return v3_0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = v1_2.b;
                v11_1 = v1_2.a;
                v12_2 = ((String) v1_2.d);
                v13_1 = ((String) v1_2.c);
                kotlin.ResultKt.throwOnFailure(v0_4);
            } else {
                if (v4_0 == 2) {
                    v4_2 = v1_2.b;
                    v11_1 = v1_2.a;
                    v12_2 = ((String) v1_2.d);
                    v13_1 = ((String) v1_2.c);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                } else {
                    if (v4_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v0_4);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object M(String p7, com.yunke.repository.db.table.AggregateChatModel p8, com.yunke.repository.db.table.AppInstanceModel p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$o v9_2;
        if (!(p10 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$o)) {
            v9_2 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$o(this, p10);
        } else {
            v9_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$o) p10);
            Object v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$o) p10).g;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$o) p10).g = (v0_2 - -2147483648);
            }
        }
        int v1_10;
        int v7_1;
        int v7_2;
        Object v8_1;
        Object v8_2;
        Object v10_9 = v9_2.e;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v9_2.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v10_9);
                v9_2.a = this;
                v9_2.b = p7;
                v9_2.c = p8;
                v9_2.g = 1;
                if (this.H(v9_2) != v0_1) {
                    v1_10 = this;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p7);
                    Object v10_3 = com.yunke.helper.service.PrivateSendMessageUtil.a.h(p8);
                    if (v10_3 != null) {
                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.c.addAll(v10_3));
                    }
                    if (!com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.c.isEmpty()) {
                        if (com.blankj.utilcode.util.h.R("com.xingin.xhs")) {
                            v9_2.a = v1_10;
                            v9_2.b = p7;
                            v9_2.c = p8;
                            v9_2.g = 4;
                            v10_9 = v1_10.u(v9_2);
                            if (v10_9 != v0_1) {
                                v8_1 = p7;
                                v7_1 = p8;
                                if (!((Boolean) v10_9).booleanValue()) {
                                    com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.b = v7_1.getLogId();
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备进入小红书...");
                                    v9_2.a = v1_10;
                                    v9_2.b = v8_1;
                                    v9_2.c = v7_1;
                                    v9_2.g = 5;
                                    v10_9 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.V1(v9_2);
                                    if (v10_9 != v0_1) {
                                        if (((Boolean) v10_9).booleanValue()) {
                                            v9_2.a = v1_10;
                                            v9_2.b = v8_1;
                                            v9_2.c = v7_1;
                                            v9_2.g = 6;
                                            v10_9 = v1_10.u(v9_2);
                                            if (v10_9 != v0_1) {
                                                if (!((Boolean) v10_9).booleanValue()) {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                    v9_2.a = v1_10;
                                                    v9_2.b = v8_1;
                                                    v9_2.c = v7_1;
                                                    v9_2.g = 7;
                                                    v10_9 = v1_10.u(v9_2);
                                                    if (v10_9 != v0_1) {
                                                        if (!((Boolean) v10_9).booleanValue()) {
                                                            v9_2.a = v1_10;
                                                            v9_2.b = v8_1;
                                                            v9_2.c = v7_1;
                                                            v9_2.g = 8;
                                                            v10_9 = v1_10.Q(v9_2);
                                                            if (v10_9 != v0_1) {
                                                                if (((Boolean) v10_9).booleanValue()) {
                                                                    v9_2.a = v1_10;
                                                                    v9_2.b = v8_1;
                                                                    v9_2.c = v7_1;
                                                                    v9_2.g = 11;
                                                                    v10_9 = v1_10.u(v9_2);
                                                                    if (v10_9 != v0_1) {
                                                                        Object v10_34 = v8_1;
                                                                        v8_2 = v1_10;
                                                                        if (!((Boolean) v10_9).booleanValue()) {
                                                                            v9_2.a = v8_2;
                                                                            v9_2.b = v7_1;
                                                                            v9_2.c = 0;
                                                                            v9_2.g = 12;
                                                                            v10_9 = v8_2.G(v10_34, v7_1, v9_2);
                                                                            if (v10_9 != v0_1) {
                                                                                Object v10_36 = ((Boolean) v10_9).booleanValue();
                                                                                int v1_6 = com.yunke.helper.script.Script.a.n();
                                                                                String v2_2 = new StringBuilder();
                                                                                v2_2.append("私信发送");
                                                                                v2_2.append(v10_36);
                                                                                com.yunke.util.j.a(v1_6, v2_2.toString());
                                                                                if (v10_36 == null) {
                                                                                    v9_2.a = 0;
                                                                                    v9_2.b = 0;
                                                                                    v9_2.d = v10_36;
                                                                                    v9_2.g = 14;
                                                                                    if (v8_2.R(v7_1, v9_2) == v0_1) {
                                                                                        return v0_1;
                                                                                    }
                                                                                } else {
                                                                                    v9_2.a = 0;
                                                                                    v9_2.b = 0;
                                                                                    v9_2.d = v10_36;
                                                                                    v9_2.g = 13;
                                                                                    if (v8_2.x(v7_1, v9_2) == v0_1) {
                                                                                        return v0_1;
                                                                                    }
                                                                                }
                                                                                v7_2 = v10_36;
                                                                                v9_2.d = v7_2;
                                                                                v9_2.g = 15;
                                                                                if (com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.V1(v9_2) != v0_1) {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2);
                                                                                } else {
                                                                                    return v0_1;
                                                                                }
                                                                            } else {
                                                                                return v0_1;
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                        return v0_1;
                                                                    }
                                                                } else {
                                                                    v9_2.a = v1_10;
                                                                    v9_2.b = v8_1;
                                                                    v9_2.c = v7_1;
                                                                    v9_2.g = 9;
                                                                    v10_9 = v1_10.Q(v9_2);
                                                                    if (v10_9 != v0_1) {
                                                                        if (((Boolean) v10_9).booleanValue()) {
                                                                        } else {
                                                                            v9_2.a = 0;
                                                                            v9_2.b = 0;
                                                                            v9_2.c = 0;
                                                                            v9_2.g = 10;
                                                                            if (v1_10.R(v7_1, v9_2) != v0_1) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                            } else {
                                                                                return v0_1;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v0_1;
                                                                    }
                                                                }
                                                            } else {
                                                                return v0_1;
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                        return v0_1;
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                                return v0_1;
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        return v0_1;
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                                return v0_1;
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装小红书");
                            v9_2.a = 0;
                            v9_2.b = 0;
                            v9_2.c = 0;
                            v9_2.g = 3;
                            if (v1_10.x(p8, v9_2) != v0_1) {
                            } else {
                                return v0_1;
                            }
                        }
                    } else {
                        v9_2.a = 0;
                        v9_2.b = 0;
                        v9_2.c = 0;
                        v9_2.g = 2;
                        if (v1_10.x(p8, v9_2) != v0_1) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        } else {
                            return v0_1;
                        }
                    }
                } else {
                    return v0_1;
                }
            case 1:
                p8 = ((com.yunke.repository.db.table.AggregateChatModel) v9_2.c);
                p7 = ((String) v9_2.b);
                v1_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v9_2.a);
                kotlin.ResultKt.throwOnFailure(v10_9);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v10_9);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 3:
                kotlin.ResultKt.throwOnFailure(v10_9);
                break;
            case 4:
                v7_1 = ((com.yunke.repository.db.table.AggregateChatModel) v9_2.c);
                v8_1 = ((String) v9_2.b);
                v1_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v9_2.a);
                kotlin.ResultKt.throwOnFailure(v10_9);
                break;
            case 5:
                v7_1 = ((com.yunke.repository.db.table.AggregateChatModel) v9_2.c);
                v8_1 = ((String) v9_2.b);
                v1_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v9_2.a);
                kotlin.ResultKt.throwOnFailure(v10_9);
                break;
            case 6:
                v7_1 = ((com.yunke.repository.db.table.AggregateChatModel) v9_2.c);
                v8_1 = ((String) v9_2.b);
                v1_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v9_2.a);
                kotlin.ResultKt.throwOnFailure(v10_9);
                break;
            case 7:
                v7_1 = ((com.yunke.repository.db.table.AggregateChatModel) v9_2.c);
                v8_1 = ((String) v9_2.b);
                v1_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v9_2.a);
                kotlin.ResultKt.throwOnFailure(v10_9);
                break;
            case 8:
                v7_1 = ((com.yunke.repository.db.table.AggregateChatModel) v9_2.c);
                v8_1 = ((String) v9_2.b);
                v1_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v9_2.a);
                kotlin.ResultKt.throwOnFailure(v10_9);
                break;
            case 9:
                v7_1 = ((com.yunke.repository.db.table.AggregateChatModel) v9_2.c);
                v8_1 = ((String) v9_2.b);
                v1_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v9_2.a);
                kotlin.ResultKt.throwOnFailure(v10_9);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v10_9);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 11:
                v7_1 = ((com.yunke.repository.db.table.AggregateChatModel) v9_2.c);
                v8_1 = ((String) v9_2.b);
                v1_10 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v9_2.a);
                kotlin.ResultKt.throwOnFailure(v10_9);
                break;
            case 12:
                v7_1 = ((com.yunke.repository.db.table.AggregateChatModel) v9_2.b);
                v8_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage) v9_2.a);
                kotlin.ResultKt.throwOnFailure(v10_9);
                break;
            case 13:
            case 14:
                v7_2 = v9_2.d;
                kotlin.ResultKt.throwOnFailure(v10_9);
                break;
            case 15:
                v7_2 = v9_2.d;
                kotlin.ResultKt.throwOnFailure(v10_9);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_2);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object O(String p23, com.yunke.repository.db.table.AggregateChatModel p24, com.yunke.repository.db.table.AppInstanceModel p25, kotlin.coroutines.Continuation p26)
    {
        String v3_1;
        if (!(p26 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$p)) {
            v3_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$p(this, p26);
        } else {
            v3_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$p) p26);
            Object v4_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$p) p26).c;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$p) p26).c = (v4_2 - -2147483648);
            }
        }
        Object v2_5 = v3_1.a;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.table.AppInstanceModel v5_0 = v3_1.c;
        if (v5_0 == null) {
            kotlin.ResultKt.throwOnFailure(v2_5);
            if (p24 != null) {
                Object v2_9;
                com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.e = 0;
                if (!android.text.TextUtils.isEmpty(p24.getCusWxId())) {
                    v2_9 = p24.getCusWxId();
                } else {
                    v2_9 = "";
                }
                com.yunke.repository.model.TokerExecuteUserModel v10_1;
                if (!android.text.TextUtils.isEmpty(v2_9)) {
                    v10_1 = v2_9;
                } else {
                    v10_1 = p24.getCusNickName();
                }
                if ((!android.text.TextUtils.isEmpty(v10_1)) && (!android.text.TextUtils.isEmpty(v2_9))) {
                    com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.b = "";
                    com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.c.clear();
                    com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.d.clear();
                    com.yunke.repository.model.TokerExecuteUserModel v10_4 = new com.yunke.repository.model.TokerExecuteUserModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
                    if (!android.text.TextUtils.isEmpty(p24.getCusNickName())) {
                        v10_4.setNickName(String.valueOf(p24.getCusNickName()));
                    }
                    if (!android.text.TextUtils.isEmpty(p24.getCusWxId())) {
                        v10_4.setThirdUserId(String.valueOf(p24.getCusWxId()));
                    }
                    com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.d.add(v10_4);
                    if (!com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.d.isEmpty()) {
                        v3_1.c = 3;
                        v2_5 = this.M(p23, p24, p25, v3_1);
                        if (v2_5 != v4_1) {
                            Object v1_8 = ((Boolean) v2_5).booleanValue();
                            if (v1_8 == null) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "页面没找到");
                                com.yunke.helper.util.f.a("没找到");
                            }
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_8);
                        }
                    } else {
                        v3_1.c = 2;
                        if (this.x(p24, v3_1) != v4_1) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                } else {
                    v3_1.c = 1;
                    if (this.x(p24, v3_1) != v4_1) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
                return v4_1;
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v5_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v2_5);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                if (v5_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v2_5);
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    if (v5_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v2_5);
                    }
                }
            }
        }
    }

    public final Object R(com.yunke.repository.db.table.AggregateChatModel p3, kotlin.coroutines.Continuation p4)
    {
        p3.setFailuresNumber((p3.getFailuresNumber() + 1));
        android.app.Application v0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "mContext");
        com.yunke.helper.service.PrivateSendMessageUtil.a.k(v0, p3);
        return kotlin.Unit.INSTANCE;
    }

    public final Object x(com.yunke.repository.db.table.AggregateChatModel p3, kotlin.coroutines.Continuation p4)
    {
        if (!android.text.TextUtils.isEmpty(p3.getId())) {
            android.app.Application v0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "mContext");
            kotlin.Unit v3_1 = p3.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
            com.yunke.helper.service.PrivateSendMessageUtil.a.a(v0, v3_1);
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object y(kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$e)) {
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$e(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$e) p18);
            com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$e) p18).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$e) p18).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v3_8;
        String v0_1;
        int v12_1;
        String v0_7;
        String v0_15;
        String v0_3;
        com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage$e v6 = v1_1;
        String v0_10 = v6.b;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v3_1 = v6.d;
        if (v3_1 == null) {
            kotlin.ResultKt.throwOnFailure(v0_10);
            String v0_13 = com.yunke.rpa.api.By.a.q("android.widget.HorizontalScrollView").w0(1);
            v6.d = 1;
            v0_10 = v0_13.l0(3000, v6);
            if (v0_10 != v1_3) {
                String v0_14 = ((com.yunke.rpa.uni.UiObject) v0_10);
                if (v0_14 == null) {
                    v0_7 = 0;
                } else {
                    com.yunke.rpa.uni.UiObject v3_7 = v0_14.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("用户").w0(1));
                    if (v3_7 == null) {
                        v12_1 = 1;
                        v3_8 = v0_14;
                        v0_15 = 0;
                        if (v0_15 != null) {
                            v0_7 = kotlin.Unit.INSTANCE;
                        } else {
                            com.yunke.rpa.uni.UiObject v3_0 = v3_8.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("账号").w0(v12_1));
                            if (v3_0 == null) {
                                v0_1 = 0;
                                if (v0_1 != null) {
                                } else {
                                    return "未找到用户按钮";
                                }
                            } else {
                                v6.a = 0;
                                v6.d = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v3_0, 0, 0, v6, 2, 0) != v1_3) {
                                    v0_3 = 5;
                                    v6.d = v0_3;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_3) {
                                        v0_1 = kotlin.Unit.INSTANCE;
                                    } else {
                                        return v1_3;
                                    }
                                }
                            }
                        }
                    } else {
                        v6.a = v0_14;
                        v6.d = 2;
                        v12_1 = 1;
                        if (com.yunke.rpa.uni.UiObject.B(v3_7, 0, 0, v6, 2, 0) != v1_3) {
                            v3_8 = v0_14;
                            v6.a = v3_8;
                            v6.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_3) {
                                v0_15 = kotlin.Unit.INSTANCE;
                            }
                        }
                    }
                }
            }
        } else {
            if (v3_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_10);
            } else {
                if (v3_1 == 2) {
                    v3_8 = ((com.yunke.rpa.uni.UiObject) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_10);
                    v12_1 = 1;
                } else {
                    if (v3_1 == 3) {
                        v3_8 = ((com.yunke.rpa.uni.UiObject) v6.a);
                        kotlin.ResultKt.throwOnFailure(v0_10);
                        v12_1 = 1;
                    } else {
                        if (v3_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v0_10);
                            v0_3 = 5;
                        } else {
                            if (v3_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_10);
                            }
                        }
                    }
                }
            }
        }
        if (v0_7 != null) {
            return 0;
        } else {
            return "未找到HorizontalScrollView";
        }
    }
}
