package com.yunke.helper.script.sendprivatemsg;
public final class XHSGetSendPrivateMsgSuspend {
    public static final com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend a;
    private static java.util.List b;
    private static com.yunke.repository.model.TiktokSendActionModel c;
    private static boolean d;
    private static long e;
    private static boolean f;
    private static boolean g;
    private static int h;
    private static boolean i;
    private static int j;
    public static final int k;

    static XHSGetSendPrivateMsgSuspend()
    {
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.a = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend();
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.b = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.g = 1;
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.k = 8;
        return;
    }

    private XHSGetSendPrivateMsgSuspend()
    {
        return;
    }

    private final Object A(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$b)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$b(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$b) p11);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$b) p11).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$b) p11).c = (v1_2 - -2147483648);
            }
        }
        Boolean v11_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            Boolean v11_5 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").z("消息").w0(1);
            v0_2.c = 1;
            v11_1 = v11_5.l0(200, v0_2);
            if (v11_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v11_1);
            }
        }
        Boolean v11_8 = ((com.yunke.rpa.uni.UiObject) v11_1);
        if (v11_8 == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            com.yunke.rpa.api.By.x(com.yunke.rpa.api.By.a, v11_8.unwrap(), 0, 0, 4, 0);
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object B(String p4, kotlin.coroutines.Continuation p5)
    {
        int v0_1 = 0;
        String v2_1 = 0;
        Integer v4_5 = kotlin.text.Regex.find$default(new kotlin.text.Regex("(\\d+)条未读"), p4, 0, 2, 0);
        if (v4_5 != null) {
            Integer v4_1 = v4_5.getGroupValues();
            if (v4_1 != null) {
                v2_1 = ((String) kotlin.collections.CollectionsKt.getOrNull(v4_1, 1));
            }
        }
        if (v2_1 != null) {
            Integer v4_3 = kotlin.text.StringsKt.toIntOrNull(v2_1);
            if (v4_3 != null) {
                v0_1 = v4_3.intValue();
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_1);
    }

    private final Object C(kotlin.coroutines.Continuation p7)
    {
        int v0_3;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$c)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$c(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$c) p7);
            int v1_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$c) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$c) p7).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_3.c;
        int v3_0 = 1;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(3000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.rpa.uni.UiObject v7_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v3_0), 0, v3_0, 0);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            com.yunke.rpa.uni.UiObject v7_10 = ((com.yunke.rpa.uni.UiObject) v7_8.get(0));
            if (v7_10 != null) {
                return v7_10;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object D(String p9, int p10, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$d v0_2;
        if (!(p12 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$d)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$d(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$d) p12);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$d) p12).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$d) p12).f = (v1_2 - -2147483648);
            }
        }
        Object v9_5;
        Object v9_3;
        int v10_5;
        StringBuilder v12_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v0_2.a = this;
            v0_2.b = p11;
            v0_2.f = 1;
            v12_1 = this.F(p9, p10, p11, v0_2);
            if (v12_1 != v1_1) {
                v9_5 = this;
                int v10_4 = ((Boolean) v12_1).booleanValue();
                if (p11.getUnreads().size() <= 0) {
                    v9_3 = v10_4;
                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v0_2.a = 0;
                    v0_2.b = 0;
                    v0_2.c = v9_3;
                    v0_2.f = 3;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    v0_2.a = p11;
                    v0_2.b = 0;
                    v0_2.c = v10_4;
                    v0_2.f = 2;
                    if (v9_5.x(p11, v0_2) != v1_1) {
                        v9_3 = v10_4;
                        v10_5 = p11;
                        int v11_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        StringBuilder v12_5 = v10_5.getThirdFriendNickName();
                        String v2_3 = new StringBuilder();
                        v2_3.append(v12_5);
                        v2_3.append("获取消息完成");
                        v11_3.f(v2_3.toString());
                        int v11_4 = com.yunke.helper.script.Script.a;
                        String v2_5 = v11_4.n();
                        String v4_1 = v10_5.getThirdFriendNickName();
                        StringBuilder v7_1 = new StringBuilder();
                        v7_1.append(v4_1);
                        v7_1.append("获取消息完成");
                        com.yunke.util.j.a(v2_5, v7_1.toString());
                        int v11_5 = v11_4.n();
                        int v10_7 = com.yunke.util.GsonUtils.a.d(v10_5);
                        StringBuilder v12_10 = new StringBuilder();
                        v12_10.append("获取内容实体---");
                        v12_10.append(v10_7);
                        com.yunke.util.j.a(v11_5, v12_10.toString());
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p11 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_2.b);
                v9_5 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 == 2) {
                    v9_3 = v0_2.c;
                    v10_5 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v9_3 = v0_2.c;
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9_3);
    }

    private final Object F(String p43, int p44, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p45, kotlin.coroutines.Continuation p46)
    {
        int v2_0;
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend v1_1;
        if (!(p46 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$f)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$f(this, p46);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$f) p46);
            int v2_14 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$f) p46).h;
            if ((v2_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$f) p46).h = (v2_14 - -2147483648);
                v2_0 = this;
            }
        }
        Boolean v13_6;
        int v0_1;
        int v11_1;
        String v14_3;
        int v22_0;
        int v12_0;
        int v4_2;
        int v0_2;
        int v10_1;
        int v12_1;
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend v1_3;
        Boolean v13_9;
        int v4_0;
        String v14_2;
        int v11_0;
        int v0_3 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v1_1.h;
        boolean v7_0 = 3;
        int v8_0 = 2;
        String v9_0 = 0;
        int v10_0 = 1;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_3);
            v0_2 = p44;
            v4_2 = v1_1;
            v13_6 = v2_0;
            v11_1 = 0;
            v12_1 = 1;
            v1_3 = p45;
            v4_2.a = v13_6;
            v4_2.b = v1_3;
            v4_2.c = v0_2;
            v4_2.d = v12_1;
            v4_2.e = v11_1;
            v4_2.h = v10_0;
            if (kotlinx.coroutines.DelayKt.delay(2000, v4_2) != v3_0) {
                v14_2 = v1_3;
                v1_1 = v4_2;
                v4_0 = v11_1;
                v11_0 = v12_1;
                v12_0 = v0_2;
                v0_1 = v13_6;
                Boolean v13_3 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v10_0), v9_0, v10_0, 0);
                if ((v13_3 != null) && (!v13_3.isEmpty())) {
                    Boolean v13_5 = ((com.yunke.rpa.uni.UiObject) v13_3.get(v9_0));
                    int v6_0 = (v13_5.p() - 1);
                    while (-1 < v6_0) {
                        if (!v0_1.y()) {
                            String v15_4 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                            if (!v15_4.j(v14_2, v4_0)) {
                                int v22_4;
                                int v6_9;
                                Boolean v23_1;
                                v4_0++;
                                com.yunke.helper.script.sendprivatemsg.GetMsgUtils v5_0 = v13_5.o(v6_0);
                                if (v5_0 != null) {
                                    if (v5_0.isVisibleToUser()) {
                                        boolean v7_1 = com.yunke.rpa.api.By.a;
                                        int v2_6 = v5_0.N(v7_1.q("android.widget.ImageView").x("头像").w0(v10_0));
                                        if (v2_6 == 0) {
                                            v2_6 = v5_0.N(v7_1.q("android.widget.ImageView").w0(v10_0));
                                        }
                                        int v2_9 = v0_1.N(v2_6);
                                        if (!v15_4.i(v2_9, v14_2, v12_0)) {
                                            v11_0 = 0;
                                        }
                                        com.yunke.helper.script.sendprivatemsg.GetMsgUtils v5_2 = v5_0.I(v7_1.q("android.widget.TextView"));
                                        if ((v5_2 != null) && (!v5_2.isEmpty())) {
                                            com.yunke.helper.script.sendprivatemsg.GetMsgUtils v5_3;
                                            boolean v7_4 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                            String v9_2 = "";
                                            if (v5_2.size() != v10_0) {
                                                v23_1 = v6_0;
                                                if (v5_2.size() != 2) {
                                                    v5_3 = "";
                                                } else {
                                                    v9_2 = ((com.yunke.rpa.uni.UiObject) v5_2.get(1)).Q0();
                                                    v5_3 = ((com.yunke.rpa.uni.UiObject) v5_2.get(0)).Q0();
                                                }
                                            } else {
                                                v9_2 = ((com.yunke.rpa.uni.UiObject) v5_2.get(0)).Q0();
                                                v5_3 = "";
                                                v23_1 = v6_0;
                                            }
                                            if (!android.text.TextUtils.isEmpty(v9_2)) {
                                                int v44_1 = v13_5;
                                                v10_1 = 2;
                                                if ((!kotlin.text.StringsKt.contains$default(v9_2, "撤回了一条消息", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v9_2, "只能发送1条文字消息", 0, 2, 0))) {
                                                    if ((!com.yunke.helper.utils.DateTimeFormatterUtil.a.p(v9_2)) && ((!kotlin.text.StringsKt.startsWith$default(v9_2, "刚刚", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(v9_2, "昨天", 0, 2, 0)) || (v9_2.length() >= 10)))) {
                                                        com.yunke.helper.script.sendprivatemsg.GetMsgUtils v5_10;
                                                        v7_4.setContent(v9_2);
                                                        v7_4.setTime(v5_3);
                                                        if (v11_0 == 0) {
                                                            v5_10 = 0;
                                                        } else {
                                                            v5_10 = 1;
                                                        }
                                                        Boolean v13_8;
                                                        if (!v15_4.k(v2_9, v5_10)) {
                                                            v6_9 = v44_1;
                                                            v13_8 = v15_4;
                                                            if (!v13_8.l(v14_2)) {
                                                                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v13_8, v14_2, v7_4, v2_9, 1, 0, 16, 0);
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                            v6_9 = v44_1;
                                                            v13_8 = v15_4;
                                                            com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v13_8, v14_2, v7_4, 0, 0, 0, 28, 0);
                                                        }
                                                        if (v23_1 == null) {
                                                            if (v13_8.p(v6_9)) {
                                                                v13_6 = v0_1;
                                                                v0_2 = v12_0;
                                                                v22_0 = 1;
                                                                v12_1 = v11_0;
                                                                v11_1 = v4_0;
                                                                v4_2 = v1_1;
                                                                v1_3 = v14_2;
                                                                v8_0 = v10_1;
                                                                v10_0 = v22_0;
                                                                v7_0 = 3;
                                                                v9_0 = 0;
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                            }
                                                        }
                                                    } else {
                                                        v6_9 = v44_1;
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "应该是图片之类的，忽略");
                                                        v12_0--;
                                                    }
                                                } else {
                                                    v6_9 = v44_1;
                                                }
                                            } else {
                                                if (v23_1 != null) {
                                                    v6_9 = v13_5;
                                                    com.yunke.helper.script.sendprivatemsg.GetMsgUtils v5 = 0;
                                                    v10_1 = 2;
                                                } else {
                                                    v1_1.a = v0_1;
                                                    v1_1.b = v14_2;
                                                    v1_1.c = v12_0;
                                                    v1_1.d = v11_0;
                                                    v1_1.e = v4_0;
                                                    v1_1.h = 5;
                                                    int v2_13 = v0_1.Q(v13_5, v1_1);
                                                    if (v2_13 != v3_0) {
                                                        v13_9 = v14_2;
                                                        v14_3 = v0_1;
                                                        v0_3 = v2_13;
                                                        if (((Boolean) v0_3).booleanValue()) {
                                                            v0_2 = v12_0;
                                                            v10_1 = 2;
                                                            v22_0 = 1;
                                                            v12_1 = v11_0;
                                                            v11_1 = v4_0;
                                                            v4_2 = v1_1;
                                                            v1_3 = v13_9;
                                                            v13_6 = v14_3;
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        }
                                                        v22_0 = v10_0;
                                                        v0_2 = v12_0;
                                                        v10_1 = v8_0;
                                                    } else {
                                                        return v3_0;
                                                    }
                                                }
                                            }
                                        } else {
                                            v23_1 = v6_0;
                                            v6_9 = v13_5;
                                            v10_1 = 2;
                                            if (v23_1 == null) {
                                                v1_1.a = v0_1;
                                                v1_1.b = v14_2;
                                                v1_1.c = v12_0;
                                                v1_1.d = v11_0;
                                                v1_1.e = v4_0;
                                                v1_1.h = 4;
                                                com.yunke.helper.script.sendprivatemsg.GetMsgUtils v5_12 = v0_1.Q(v6_9, v1_1);
                                                if (v5_12 != v3_0) {
                                                    v13_9 = v14_2;
                                                    v14_3 = v0_1;
                                                    v0_3 = v5_12;
                                                    if (((Boolean) v0_3).booleanValue()) {
                                                        v22_0 = 1;
                                                        v0_2 = v12_0;
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                    }
                                                }
                                                v13_5 = v6_9;
                                                v6_0 = (v23_1 - 1);
                                                v8_0 = v10_1;
                                                v10_0 = v22_4;
                                                v7_0 = 3;
                                                v9_0 = 0;
                                            }
                                        }
                                        v22_4 = 1;
                                    } else {
                                        if (v6_0 != 0) {
                                            v23_1 = v6_0;
                                            v22_4 = v10_0;
                                            v6_9 = v13_5;
                                            v5 = 0;
                                            v10_1 = v8_0;
                                        } else {
                                            v1_1.a = v0_1;
                                            v1_1.b = v14_2;
                                            v1_1.c = v12_0;
                                            v1_1.d = v11_0;
                                            v1_1.e = v4_0;
                                            v1_1.h = v7_0;
                                            com.yunke.helper.script.sendprivatemsg.GetMsgUtils v5_13 = v0_1.Q(v13_5, v1_1);
                                            if (v5_13 != v3_0) {
                                                v13_9 = v14_2;
                                                v14_3 = v0_1;
                                                v0_3 = v5_13;
                                                if (((Boolean) v0_3).booleanValue()) {
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_0);
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (v6_0 != 0) {
                                    } else {
                                        v1_1.a = v0_1;
                                        v1_1.b = v14_2;
                                        v1_1.c = v12_0;
                                        v1_1.d = v11_0;
                                        v1_1.e = v4_0;
                                        v1_1.h = v8_0;
                                        com.yunke.helper.script.sendprivatemsg.GetMsgUtils v5_14 = v0_1.Q(v13_5, v1_1);
                                        if (v5_14 != v3_0) {
                                            v13_9 = v14_2;
                                            v14_3 = v0_1;
                                            v0_3 = v5_14;
                                            if (((Boolean) v0_3).booleanValue()) {
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_0);
                                            }
                                        }
                                    }
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_0);
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9_0);
                        }
                    }
                    v22_0 = v10_0;
                    v10_1 = v8_0;
                    v13_6 = v0_1;
                    v0_2 = v12_0;
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v9_0);
                }
            }
        } else {
            if (v4_1 == 1) {
                v4_0 = v1_1.e;
                v11_0 = v1_1.d;
                v12_0 = v1_1.c;
                Boolean v13_11 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                String v14_5 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_1 = v14_5;
                v14_2 = v13_11;
            } else {
                if (v4_1 == 2) {
                    v4_0 = v1_1.e;
                    v11_0 = v1_1.d;
                    v12_0 = v1_1.c;
                    v13_9 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                    v14_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_3);
                } else {
                    if (v4_1 == 3) {
                        v4_0 = v1_1.e;
                        v11_0 = v1_1.d;
                        v12_0 = v1_1.c;
                        v13_9 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                        v14_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_3);
                    } else {
                        if (v4_1 == 4) {
                            v4_0 = v1_1.e;
                            v11_0 = v1_1.d;
                            v12_0 = v1_1.c;
                            v13_9 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                            v14_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_3);
                            v10_1 = 2;
                        } else {
                            if (v4_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v4_0 = v1_1.e;
                                v11_0 = v1_1.d;
                                v12_0 = v1_1.c;
                                v13_9 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.b);
                                v14_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                                kotlin.ResultKt.throwOnFailure(v0_3);
                            }
                        }
                    }
                }
            }
        }
    }

    private final Object G(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p18, String p19, kotlin.coroutines.Continuation p20)
    {
        int v2_1;
        if (!(p20 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$g)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$g(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$g) p20);
            StringBuilder v3_4 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$g) p20).f;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$g) p20).f = (v3_4 - -2147483648);
            }
        }
        String v8_1;
        Object v1_1;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v13_1;
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend v14_1;
        int v2_4;
        String v7_5;
        long v4_5;
        Object v1_7 = v2_1.d;
        StringBuilder v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v10 = 1;
        switch (v2_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v2_1.a = this;
                v2_1.b = p18;
                v4_5 = p19;
                v2_1.c = p19;
                v2_1.f = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                    v14_1 = this;
                    v13_1 = p18;
                    if (!v14_1.L(v4_5)) {
                        Object v1_37 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.R0("android.widget.TextView").w0(v10), 0, v10, 0);
                        if (v1_37 != null) {
                            int v15_1 = v1_37.size();
                            long v5_13 = 0;
                            while (v5_13 < v15_1) {
                                StringBuilder v6_13 = com.yunke.helper.script.Script.a.n();
                                int v11_1 = ((com.yunke.rpa.uni.UiObject) v1_37.get(v5_13)).Q0();
                                int v12_2 = new StringBuilder();
                                v12_2.append("查询名称111==");
                                v12_2.append(v11_1);
                                com.yunke.util.j.a(v6_13, v12_2.toString());
                                v5_13++;
                                int v12 = 0;
                            }
                        }
                        Object v1_40 = com.yunke.rpa.api.By.a.R0(v4_5).w0(1);
                        v2_1.a = v14_1;
                        v2_1.b = v13_1;
                        v2_1.c = v4_5;
                        v2_1.f = 2;
                        v1_7 = v1_40.l0(2000, v2_1);
                        if (v1_7 != v3_1) {
                            Object v1_41 = ((com.yunke.rpa.uni.UiObject) v1_7);
                            if (v1_41 == null) {
                                v1_1 = 0;
                                v7_5 = v13_1;
                                v8_1 = v14_1;
                                if (v1_1 != null) {
                                    Object v1_11 = com.yunke.helper.script.Script.a.n();
                                    long v5_4 = new StringBuilder();
                                    v5_4.append("查询名称==");
                                    v5_4.append(v4_5);
                                    com.yunke.util.j.a(v1_11, v5_4.toString());
                                    Object v1_14 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号：");
                                    v2_1.a = v8_1;
                                    v2_1.b = v7_5;
                                    v2_1.c = v4_5;
                                    v2_1.f = 4;
                                    v1_7 = v1_14.l0(2000, v2_1);
                                    if (v1_7 != v3_1) {
                                        Object v1_15 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                        if (v1_15 == null) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查询id==失败");
                                            v2_1.a = 0;
                                            v2_1.b = 0;
                                            v2_1.c = 0;
                                            v2_1.f = 6;
                                            Object v1_19 = v8_1.z(v7_5, v4_5, v2_1);
                                            if (v1_19 != v3_1) {
                                                return v1_19;
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            Object v1_21 = v1_15.Q0().substring(5);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_21, "this as java.lang.String).substring(startIndex)");
                                            Object v1_23 = kotlin.text.StringsKt.trim(v1_21).toString();
                                            v7_5.setThirdFriendId(v1_23);
                                            v7_5.setThirdFriendNickName(v4_5);
                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                            v2_1.a = v1_23;
                                            v2_1.b = 0;
                                            v2_1.c = 0;
                                            v2_1.f = 5;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                v2_4 = v1_23;
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                                Object v1_3;
                                Object v1_2 = v1_41.u0();
                                if (v1_2 == null) {
                                    v1_3 = 0;
                                } else {
                                    if ((!v1_2.isEnabled()) || (!v1_2.isClickable())) {
                                        com.yunke.rpa.uni.UiObject.s0(v1_2, 0, 0, 2, 0);
                                    } else {
                                        com.yunke.rpa.uni.UiObject.u(v1_2, 0, 0, 2, 0);
                                    }
                                    StringBuilder v6_5 = com.yunke.helper.script.Script.a.n();
                                    String v7_3 = new StringBuilder();
                                    v7_3.append("点击名称111==");
                                    v7_3.append(v1_2);
                                    v7_3.append("----");
                                    com.yunke.util.j.a(v6_5, v7_3.toString());
                                    v1_3 = kotlin.Unit.INSTANCE;
                                }
                                if (v1_3 != null) {
                                    Object v1_6 = com.yunke.helper.script.Script.a.n();
                                    StringBuilder v6_7 = new StringBuilder();
                                    v6_7.append("点击名称==");
                                    v6_7.append(v4_5);
                                    v6_7.append("----");
                                    com.yunke.util.j.a(v1_6, v6_7.toString());
                                    v2_1.a = v14_1;
                                    v2_1.b = v13_1;
                                    v2_1.c = v4_5;
                                    v2_1.f = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                        v1_1 = kotlin.Unit.INSTANCE;
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            }
                        } else {
                            return v3_1;
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    return v3_1;
                }
            case 1:
                v4_5 = ((String) v2_1.c);
                v13_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v2_1.b);
                v14_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 2:
                v4_5 = ((String) v2_1.c);
                v13_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v2_1.b);
                v14_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 3:
                v4_5 = ((String) v2_1.c);
                v13_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v2_1.b);
                v14_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 4:
                v4_5 = ((String) v2_1.c);
                v7_5 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v2_1.b);
                v8_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 5:
                v2_4 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_7);
                return v1_7;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        Object v1_25 = com.yunke.helper.script.Script.a.n();
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append("查询id==");
        v3_3.append(v2_4);
        com.yunke.util.j.a(v1_25, v3_3.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object H(kotlin.coroutines.Continuation p7)
    {
        int v0_3;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$h)) {
            v0_3 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$h(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$h) p7);
            int v1_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$h) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$h) p7).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        int v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.rpa.uni.UiObject v7_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v3_0), 0, v3_0, 0);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            int v2_2 = v7_8.size();
            if (v2_2 == 1) {
                return ((com.yunke.rpa.uni.UiObject) v7_8.get(0));
            } else {
                if (v2_2 == 2) {
                    return ((com.yunke.rpa.uni.UiObject) v7_8.get(1));
                } else {
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    private final Object I(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$i)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$i(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$i) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$i) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$i) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = this.H(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                Object v7_2 = ((com.yunke.rpa.uni.UiObject) v7_1);
                if (v7_2 == null) {
                    v0_2.a = 0;
                    v0_2.d = 3;
                    Object v7_5 = v2_1.H(v0_2);
                    if (v7_5 != v1_1) {
                        return v7_5;
                    }
                } else {
                    v7_2.refresh();
                    v0_2.a = v2_1;
                    v0_2.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                        return v7_1;
                    }
                }
            }
        }
        return v1_1;
    }

    private final Object J(String p8, kotlin.coroutines.Continuation p9)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            String v8_3 = ((String) kotlin.collections.CollectionsKt.firstOrNull(kotlin.text.StringsKt.split$default(p8, new String[] {"，"}), 0, 0, 6, 0)));
            if (v8_3 != null) {
                return v8_3;
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    private final Object K(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$j)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$j(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$j) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$j) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$j) p7).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.c = 1;
            if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v0_2) != v1_1) {
                v0_2.c = 2;
                if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                    v0_2.c = 3;
                    if (com.yunke.helper.script.util.WeworkScriptUtil.a.t(v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final boolean L(String p5)
    {
        if ((!kotlin.text.StringsKt.contains$default(p5, "活动消息", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p5, "系统消息", 0, 2, 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean N(com.yunke.rpa.uni.UiObject p3)
    {
        if (p3 != 0) {
            if (p3.l().left >= (com.blankj.utilcode.util.g1.i() / 2)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final Object Q(com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(p1));
    }

    private final Object R(kotlin.coroutines.Continuation p7)
    {
        IllegalStateException v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$k)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$k(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$k) p7);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$k) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$k) p7).d = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_4;
        Boolean v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入陌生人消息");
            v0_2.d = 1;
            v7_1 = this.U("", v0_2);
            if (v7_1 != v1_1) {
                Boolean v7_6 = ((Boolean) v7_1).booleanValue();
                com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.i = 1;
                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                v0_2.a = v7_6;
                v0_2.d = 2;
                if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_1) {
                    v0_4 = v7_6;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_4);
    }

    private final Object S(com.yunke.repository.db.table.AppInstanceModel p44, kotlin.coroutines.Continuation p45)
    {
        int v2_0;
        String v1_1;
        if (!(p45 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$l)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$l(this, p45);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$l) p45);
            int v2_22 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$l) p45).i;
            if ((v2_22 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$l) p45).i = (v2_22 - -2147483648);
                v2_0 = this;
            }
        }
        int v8_1;
        boolean v14_11;
        Boolean v13_5;
        int v8_2;
        Boolean v13_6;
        boolean v14_12;
        Boolean v0_13;
        Boolean v13_7;
        String v4_4;
        int v7_0;
        int v7_1;
        int v2_20;
        int v7_2;
        String v4_7;
        int v7_4;
        Boolean v0_3;
        int v2_5;
        int v5_12;
        boolean v15_9;
        boolean v14_9;
        boolean v15_10;
        Boolean v13_3;
        int v8_0;
        boolean v15_12;
        int v45_1;
        Boolean v0_4 = v1_1.g;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_0 = 3;
        StringBuilder v9_7 = 2;
        long v10_3 = 0;
        StringBuilder v11_0 = 0;
        String v12_5 = 1;
        switch (v1_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入消息列表");
                com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.h = 0;
                v0_3 = p44;
                v7_0 = v2_0;
                if (!v7_0.y()) {
                    v1_1.a = v7_0;
                    v1_1.b = v0_3;
                    v1_1.i = v12_5;
                    if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.z0(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a, v11_0, v1_1, v12_5, v10_3) != v3_0) {
                        v4_4 = v0_3;
                        v1_1.a = v7_0;
                        v1_1.b = v4_4;
                        v1_1.i = v9_7;
                        v0_4 = v7_0.Y(v1_1);
                        if (v0_4 != v3_0) {
                            if (!((Boolean) v0_4).booleanValue()) {
                                v1_1.a = v7_0;
                                v1_1.b = v4_4;
                                v1_1.i = v5_0;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                    if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.g) {
                                        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.f = v12_5;
                                    }
                                    com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.g = v11_0;
                                    v1_1.a = v7_0;
                                    v1_1.b = v4_4;
                                    v1_1.i = 4;
                                    v0_4 = v7_0.A(v1_1);
                                    if (v0_4 != v3_0) {
                                        if (((Boolean) v0_4).booleanValue()) {
                                            v1_1.a = v7_0;
                                            v1_1.b = v4_4;
                                            v1_1.i = 5;
                                            v0_4 = v7_0.C(v1_1);
                                            if (v0_4 != v3_0) {
                                                v0_13 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                                if (v0_13 != null) {
                                                    v8_0 = v0_13.p();
                                                    Boolean v13_2 = com.yunke.helper.script.Script.a.n();
                                                    v45_1 = v12_5;
                                                    String v12_1 = new StringBuilder();
                                                    v12_1.append("进入消息列表---");
                                                    v12_1.append(v8_0);
                                                    v12_1.append("--");
                                                    v12_1.append(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.f);
                                                    v12_1.append("---");
                                                    v12_1.append(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.g);
                                                    com.yunke.util.j.a(v13_2, v12_1.toString());
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                                                    v13_3 = v7_0;
                                                    v7_1 = v11_0;
                                                    while (v7_1 < v8_0) {
                                                        if (!v13_3.y()) {
                                                            StringBuilder v9_6 = v0_13.o(v7_1);
                                                            if (v9_6 != null) {
                                                                if (v9_6.isVisibleToUser()) {
                                                                    String v12_4 = com.yunke.helper.script.Script.a;
                                                                    boolean v14_1 = v12_4.n();
                                                                    boolean v15_2 = new StringBuilder();
                                                                    v15_2.append("进入消息列表---index---");
                                                                    v15_2.append(v7_1);
                                                                    com.yunke.util.j.a(v14_1, v15_2.toString());
                                                                    long v10_2 = com.yunke.rpa.api.By.a;
                                                                    boolean v14_4 = v9_6.N(v10_2.q("android.widget.RelativeLayout"));
                                                                    if (v14_4) {
                                                                        int v2_2;
                                                                        long v16_0 = v14_4.F();
                                                                        if ((v16_0 != 0) && (!android.text.TextUtils.isEmpty(v16_0))) {
                                                                            v2_2 = v16_0;
                                                                            if ((v2_2 != 0) && (!android.text.TextUtils.isEmpty(v2_2))) {
                                                                                if ((v7_1 >= 3) || ((!kotlin.text.StringsKt.contains$default(v2_2, "赞和收藏", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v2_2, "新增关注", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v2_2, "评论和@", 0, 2, 0))))) {
                                                                                    StringBuilder v9_10 = v12_4.n();
                                                                                    StringBuilder v11_4 = new StringBuilder();
                                                                                    v11_4.append("进入消息列表---textMsg---");
                                                                                    v11_4.append(v2_2);
                                                                                    com.yunke.util.j.a(v9_10, v11_4.toString());
                                                                                    if (!kotlin.text.StringsKt.contains$default(v2_2, "未读", 0, 2, 0)) {
                                                                                        v5_12 = 0;
                                                                                        if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.f) {
                                                                                            v2_20 = 1;
                                                                                            v7_1 += v2_20;
                                                                                            v45_1 = v2_20;
                                                                                            v11_0 = v5_12;
                                                                                            long v10 = 0;
                                                                                        } else {
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                        }
                                                                                    } else {
                                                                                        int v17_1 = (v14_4.l().left + ((v14_4.l().right - v14_4.l().left) / 2));
                                                                                        int v18 = (v14_4.l().top + ((v14_4.l().bottom - v14_4.l().top) / 2));
                                                                                        com.yunke.rpa.api.By.t0(v10_2, v17_1, v18, 0, 0, 8, 0);
                                                                                        int v5_17 = v17_1;
                                                                                        StringBuilder v9_21 = v18;
                                                                                        long v10_4 = v12_4.n();
                                                                                        StringBuilder v11_8 = new StringBuilder();
                                                                                        v11_8.append("进入消息列表---textMsg---点击了列表--");
                                                                                        v11_8.append(v5_17);
                                                                                        v11_8.append("---");
                                                                                        v11_8.append(v9_21);
                                                                                        com.yunke.util.j.a(v10_4, v11_8.toString());
                                                                                        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.f = 0;
                                                                                        v1_1.a = v13_3;
                                                                                        v1_1.b = v4_4;
                                                                                        v1_1.c = v0_13;
                                                                                        v1_1.d = v2_2;
                                                                                        v1_1.e = v8_0;
                                                                                        v1_1.f = v7_1;
                                                                                        v1_1.i = 6;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                                            v14_9 = v4_4;
                                                                                            v4_7 = v7_1;
                                                                                            v7_2 = v8_0;
                                                                                            v15_10 = v13_3;
                                                                                            v13_5 = v0_13;
                                                                                            v8_1 = v2_2;
                                                                                            if (!kotlin.text.StringsKt.contains$default(v8_1, "陌生人消息", 0, 2, 0)) {
                                                                                                Boolean v0_16 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                                                                v0_16.setType("message_reply_xhs");
                                                                                                int v2_7 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.c;
                                                                                                if (v2_7 == 0) {
                                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                    v2_7 = 0;
                                                                                                }
                                                                                                v0_16.setThirdUserId(v2_7.getId());
                                                                                                int v2_9 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.c;
                                                                                                if (v2_9 == 0) {
                                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                    v2_9 = 0;
                                                                                                }
                                                                                                v0_16.setThirdUserNickName(v2_9.getName());
                                                                                                v1_1.a = v15_10;
                                                                                                v1_1.b = v14_9;
                                                                                                v1_1.c = v13_5;
                                                                                                v1_1.d = 0;
                                                                                                v1_1.e = v7_2;
                                                                                                v1_1.f = v4_7;
                                                                                                v1_1.i = 8;
                                                                                                if (v15_10.g0(v8_1, v14_9, v0_16, v1_1) == v3_0) {
                                                                                                }
                                                                                            } else {
                                                                                                v1_1.a = v15_10;
                                                                                                v1_1.b = v14_9;
                                                                                                v1_1.c = v13_5;
                                                                                                v1_1.d = 0;
                                                                                                v1_1.e = v7_2;
                                                                                                v1_1.f = v4_7;
                                                                                                v1_1.i = 7;
                                                                                                if (v15_10.R(v1_1) == v3_0) {
                                                                                                }
                                                                                            }
                                                                                            v8_2 = v13_5;
                                                                                            v13_7 = v14_9;
                                                                                            v14_12 = v15_10;
                                                                                            Boolean v0_22 = com.yunke.rpa.api.By.a.z("返回").w0(v45_1);
                                                                                            v1_1.a = v14_12;
                                                                                            v1_1.b = v13_7;
                                                                                            v1_1.c = v8_2;
                                                                                            v1_1.e = v7_2;
                                                                                            v1_1.f = v4_7;
                                                                                            v1_1.i = 9;
                                                                                            v0_4 = v0_22.l0(1000, v1_1);
                                                                                            if (v0_4 != v3_0) {
                                                                                                v15_12 = v13_7;
                                                                                                v13_6 = v7_2;
                                                                                                v7_4 = v14_12;
                                                                                                v14_11 = v8_2;
                                                                                                Boolean v0_23 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                                                                                v5_12 = 0;
                                                                                                if (v0_23 == null) {
                                                                                                    v8_0 = v13_6;
                                                                                                    v0_13 = v14_11;
                                                                                                    v13_3 = v7_4;
                                                                                                    v7_1 = v4_7;
                                                                                                    v4_4 = v15_12;
                                                                                                } else {
                                                                                                    com.yunke.rpa.uni.UiObject.s0(v0_23, 0, 0, 2, 0);
                                                                                                    v1_1.a = v7_4;
                                                                                                    v1_1.b = v15_12;
                                                                                                    v1_1.c = v14_11;
                                                                                                    v1_1.e = v13_6;
                                                                                                    v1_1.f = v4_7;
                                                                                                    v1_1.i = 10;
                                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                                                    } else {
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.f = 0;
                                                                                    int v2_17 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.h;
                                                                                    if (v2_17 <= 3) {
                                                                                        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.h = (v2_17 + 1);
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v45_1);
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                v5_12 = 0;
                                                                                v9_7 = 2;
                                                                                if (v7_1 != (v8_0 - 1)) {
                                                                                } else {
                                                                                    com.yunke.util.j.a(v12_4.n(), "111");
                                                                                    if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.f) {
                                                                                        v2_5 = 1;
                                                                                        v1_1.a = v13_3;
                                                                                        v1_1.b = v4_4;
                                                                                        v15_9 = 0;
                                                                                        v1_1.c = 0;
                                                                                        v1_1.i = 11;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(500, v1_1) != v3_0) {
                                                                                            v0_3 = v4_4;
                                                                                            v7_0 = v13_3;
                                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
                                                                                            v12_5 = v2_5;
                                                                                            v11_0 = v5_12;
                                                                                            v10_3 = v15_9;
                                                                                            v5_0 = 3;
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            StringBuilder v11_1;
                                                                            v14_4 = v9_6.N(v10_2.q("android.view.ViewGroup"));
                                                                            StringBuilder v9_8 = v12_4.n();
                                                                            if (!v14_4) {
                                                                                v11_1 = 0;
                                                                            } else {
                                                                                v11_1 = v14_4.F();
                                                                            }
                                                                            int v5_2 = new StringBuilder();
                                                                            v5_2.append("进入消息列表---获取viewGroup--");
                                                                            v5_2.append(v11_1);
                                                                            com.yunke.util.j.a(v9_8, v5_2.toString());
                                                                            if (v14_4) {
                                                                                v2_2 = v14_4.F();
                                                                            } else {
                                                                                if (v7_1 == (v8_0 - 1)) {
                                                                                    if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.f) {
                                                                                        Boolean v0_32 = v12_4.n();
                                                                                        int v2_26 = new StringBuilder();
                                                                                        v2_26.append("000");
                                                                                        v2_26.append(v7_1);
                                                                                        v2_26.append("---");
                                                                                        v2_26.append(v8_0);
                                                                                        com.yunke.util.j.a(v0_32, v2_26.toString());
                                                                                        v2_5 = v45_1;
                                                                                        v5_12 = 0;
                                                                                        v9_7 = 2;
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v45_1);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        v2_20 = v45_1;
                                                                        v5_12 = 0;
                                                                    } else {
                                                                        if (v7_1 != (v8_0 - 1)) {
                                                                            v2_20 = v45_1;
                                                                            v5_12 = v11_0;
                                                                        } else {
                                                                            if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.f) {
                                                                                Boolean v0_35 = v12_4.n();
                                                                                StringBuilder v9_28 = new StringBuilder();
                                                                                v9_28.append("000");
                                                                                v9_28.append(v7_1);
                                                                                v9_28.append("---");
                                                                                v9_28.append(v8_0);
                                                                                com.yunke.util.j.a(v0_35, v9_28.toString());
                                                                                break;
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v45_1);
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (v7_1 != (v8_0 - 1)) {
                                                                    } else {
                                                                        if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.f) {
                                                                            break;
                                                                        }
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v45_1);
                                                                    }
                                                                }
                                                            } else {
                                                                if (v7_1 != (v8_0 - 1)) {
                                                                } else {
                                                                    if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.f) {
                                                                        break;
                                                                    }
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v45_1);
                                                                }
                                                            }
                                                            v10 = 1000;
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
                                                        }
                                                    }
                                                    v2_5 = v45_1;
                                                    v5_12 = v11_0;
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
                                                }
                                            } else {
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v12_5);
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
                }
            case 1:
                v4_4 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v7_0 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 2:
                v4_4 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v7_0 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 3:
                v4_4 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v7_0 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 4:
                v4_4 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v7_0 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 5:
                v4_4 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v7_0 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 6:
                v4_7 = v1_1.f;
                v7_2 = v1_1.e;
                v8_1 = ((String) v1_1.d);
                v13_5 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v14_9 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v15_10 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v45_1 = 1;
                break;
            case 7:
            case 8:
                v4_7 = v1_1.f;
                v7_2 = v1_1.e;
                v8_2 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v13_7 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v14_12 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v45_1 = 1;
                break;
            case 9:
                v4_7 = v1_1.f;
                v7_2 = v1_1.e;
                v8_2 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v13_7 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v14_12 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 10:
                v4_7 = v1_1.f;
                v13_6 = v1_1.e;
                v14_11 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v15_12 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v7_4 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v5_12 = 0;
                break;
            case 11:
                v4_4 = ((com.yunke.repository.db.table.AppInstanceModel) v1_1.b);
                v13_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v15_9 = 0;
                v5_12 = 0;
                v2_5 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    static synthetic Object T(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.S(p1, p2);
    }

    private final Object U(String p40, kotlin.coroutines.Continuation p41)
    {
        String v1_1;
        String v2_0;
        if (!(p41 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$n)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$n(this, p41);
        } else {
            v1_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$n) p41);
            String v2_31 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$n) p41).l;
            if ((v2_31 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$n) p41).l = (v2_31 - -2147483648);
                v2_0 = this;
            }
        }
        int v4_26;
        int v4_8;
        int v8_14;
        int v13_3;
        String v2_33;
        Object v0_29;
        Object v14_8;
        int v19_0;
        int v4_10;
        int v5_0;
        int v8_0;
        int v5_10;
        int v7_0;
        int v10_0;
        int v4_13;
        int v8_2;
        int v7_19;
        int v13_9;
        int v5_13;
        int v7_2;
        String v2_3;
        int v4_15;
        int v8_21;
        int v11_18;
        String v2_4;
        int v8_5;
        Object v0_2;
        int v7_5;
        int v4_0;
        Object v0_3;
        int v18;
        int v4_1;
        String v2_26;
        int v6_0;
        Boolean v9_0;
        Object v14_1;
        int v5_1;
        Object v0_5;
        int v6_1;
        int v4_3;
        int v5_2;
        Boolean v9_2;
        Object v14_3;
        String v16_0;
        int v4_5;
        int v5_4;
        int v17_0;
        Boolean v9_5;
        Object v0_1 = v1_1.j;
        String v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v10_1 = ",";
        int v11_0 = "有未读消息";
        int v15_0 = 1;
        switch (v1_1.l) {
            case 0:
                v16_0 = 0;
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_3 = p40;
                v4_15 = v2_0;
                if (!v4_15.y()) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入陌生人私信列表");
                    v1_1.a = v4_15;
                    v1_1.b = v0_3;
                    v1_1.l = v15_0;
                    if (kotlinx.coroutines.DelayKt.delay(3000, v1_1) != v3_0) {
                        v5_13 = v4_15;
                        v4_13 = v0_3;
                        v1_1.a = v5_13;
                        v1_1.b = v4_13;
                        v1_1.l = 2;
                        v0_1 = v5_13.I(v1_1);
                        if (v0_1 != v3_0) {
                            v0_5 = ((com.yunke.rpa.uni.UiObject) v0_1);
                            if (v0_5 != null) {
                                v6_1 = v0_5.p();
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                                int v7_11 = com.yunke.helper.script.Script.a.n();
                                int v8_10 = new StringBuilder();
                                v8_10.append("准备获取陌生人未读消息count==");
                                v8_10.append(v6_1);
                                com.yunke.util.j.a(v7_11, v8_10.toString());
                                v13_3 = v4_13;
                                v14_8 = v5_13;
                                v4_5 = v16_0;
                                while (v4_5 < v6_1) {
                                    if (!v14_8.y()) {
                                        int v8_12 = v0_5.o(v4_5);
                                        if (v8_12 != 0) {
                                            int v5_21 = com.yunke.rpa.api.By.a;
                                            int v7_15 = v8_12.N(v5_21.q("android.widget.RelativeLayout").w0(v15_0));
                                            if (v7_15 != 0) {
                                                v17_0 = v15_0;
                                                int v15_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                v15_2.element = v7_15.F();
                                                v7_5 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                if (!android.text.TextUtils.isEmpty(((CharSequence) v15_2.element))) {
                                                    v18 = v11_0;
                                                } else {
                                                    int v5_23 = v8_12.I(v5_21.q("android.widget.TextView"));
                                                    Boolean v9_13 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                                                    v7_5.element = v9_13.h(v5_23);
                                                    v18 = v11_0;
                                                    if (v5_23.size() != 4) {
                                                        String v2_7 = v9_13.d(v5_23);
                                                        if (v2_7 != null) {
                                                            v15_2.element = v2_7;
                                                        }
                                                    } else {
                                                        if (kotlin.text.StringsKt.toIntOrNull(((com.yunke.rpa.uni.UiObject) v5_23.get((v5_23.size() - 1))).Q0()) != null) {
                                                            v15_2.element = "";
                                                            String v2_15 = v5_23.size();
                                                            Boolean v9_14 = v16_0;
                                                            while (v9_14 < v2_15) {
                                                                int v11_24 = ((com.yunke.rpa.uni.UiObject) v5_23.get(v9_14)).Q0();
                                                                boolean v40_3 = v2_15;
                                                                if (v9_14 == (v5_23.size() - 1)) {
                                                                    v11_24 = v18;
                                                                }
                                                                String v2_39 = v15_2.element;
                                                                int v19_2 = v9_14;
                                                                Boolean v9_23 = new StringBuilder();
                                                                v9_23.append(v2_39);
                                                                v9_23.append(v11_24);
                                                                v9_23.append(v10_1);
                                                                v15_2.element = v9_23.toString();
                                                                v9_14 = (v19_2 + 1);
                                                                v2_15 = v40_3;
                                                            }
                                                        }
                                                    }
                                                }
                                                String v2_16 = com.yunke.helper.script.Script.a;
                                                int v5_24 = v2_16.n();
                                                Boolean v9_15 = v15_2.element;
                                                int v11_3 = new StringBuilder();
                                                boolean v40_1 = v2_16;
                                                v11_3.append("准备获取陌生人privateBtn");
                                                v11_3.append(v16_0);
                                                v11_3.append("---");
                                                v11_3.append(v9_15);
                                                com.yunke.util.j.a(v5_24, v11_3.toString());
                                                String v2_20 = v15_2.element;
                                                if ((v2_20 != null) && (!android.text.TextUtils.isEmpty(((CharSequence) v2_20)))) {
                                                    String v2_23 = v15_2.element;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_23);
                                                    v19_0 = v10_1;
                                                    if (!kotlin.text.StringsKt.contains$default(((CharSequence) v2_23), "未读", 0, 2, 0)) {
                                                        v2_26 = v6_1;
                                                        v16_0 = 0;
                                                        v10_0 = v18;
                                                        int v15 = 2;
                                                        v7_19 = v13_3;
                                                        v8_14 = v14_8;
                                                        if (v4_5 != (v2_26 - 1)) {
                                                            v13_3 = v7_19;
                                                            v14_8 = v8_14;
                                                            v17_0 = 1;
                                                        } else {
                                                            v1_1.a = v8_14;
                                                            v1_1.b = v7_19;
                                                            v1_1.c = 0;
                                                            v1_1.d = 0;
                                                            v1_1.e = 0;
                                                            v1_1.f = 0;
                                                            v1_1.g = v2_26;
                                                            v1_1.h = v4_5;
                                                            v1_1.l = 14;
                                                            v0_1 = v8_14.X(v0_5, v1_1);
                                                            if (v0_1 != v3_0) {
                                                                if (((Boolean) v0_1).booleanValue()) {
                                                                    v13_3 = v7_19;
                                                                    v14_8 = v8_14;
                                                                    v17_0 = 1;
                                                                    v1_1.a = v14_8;
                                                                    v1_1.b = v13_3;
                                                                    v1_1.c = 0;
                                                                    v1_1.d = 0;
                                                                    v1_1.e = 0;
                                                                    v1_1.f = 0;
                                                                    v1_1.l = 15;
                                                                    if (kotlinx.coroutines.DelayKt.delay(500, v1_1) != v3_0) {
                                                                        v0_3 = v13_3;
                                                                        v4_15 = v14_8;
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取陌生人私信中");
                                                                        v11_0 = v10_0;
                                                                        v15_0 = v17_0;
                                                                        v10_1 = v19_0;
                                                                    } else {
                                                                        return v3_0;
                                                                    }
                                                                } else {
                                                                    Object v0_37 = com.yunke.helper.script.Script.a.n();
                                                                    String v1_4 = new StringBuilder();
                                                                    v1_4.append("1111000");
                                                                    v1_4.append(v4_5);
                                                                    v1_4.append("---");
                                                                    v1_4.append(v2_26);
                                                                    com.yunke.util.j.a(v0_37, v1_4.toString());
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        if (!v14_8.y()) {
                                                            String v2_28 = v15_2.element;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_28);
                                                            String v2_29 = ((String) v2_28);
                                                            v1_1.a = v14_8;
                                                            v1_1.b = v13_3;
                                                            v1_1.c = v0_5;
                                                            v1_1.d = v8_12;
                                                            v1_1.e = v15_2;
                                                            v1_1.f = v7_5;
                                                            v1_1.g = v6_1;
                                                            v1_1.h = v4_5;
                                                            v1_1.l = 6;
                                                            String v2_30 = v14_8.B(v2_29, v1_1);
                                                            if (v2_30 != v3_0) {
                                                                v9_5 = v0_5;
                                                                v0_1 = v2_30;
                                                                v2_4 = v8_12;
                                                                v8_5 = v15_2;
                                                                boolean v40_2;
                                                                int v4_21;
                                                                int v5_27 = v4_5;
                                                                Object v0_7 = ((Number) v0_1).intValue();
                                                                if (v0_7 != null) {
                                                                    v40_2 = v0_7;
                                                                    v10_0 = v18;
                                                                    v4_21 = v40_2;
                                                                } else {
                                                                    int v4_18 = v8_5.element;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_18);
                                                                    v40_2 = v0_7;
                                                                    v10_0 = v18;
                                                                    if (!kotlin.text.StringsKt.contains$default(((CharSequence) v4_18), v10_0, 0, 2, 0)) {
                                                                    } else {
                                                                        v4_21 = v17_0;
                                                                    }
                                                                }
                                                                Object v0_10 = com.yunke.helper.script.Script.a.n();
                                                                int v11_7 = new StringBuilder();
                                                                v11_7.append("准备获取陌生人未读消息数");
                                                                v11_7.append(v4_21);
                                                                com.yunke.util.j.a(v0_10, v11_7.toString());
                                                                if (v4_21 <= 0) {
                                                                    v2_26 = v6_1;
                                                                    v15 = 2;
                                                                    v16_0 = 0;
                                                                    v4_5 = v5_27;
                                                                    v0_5 = v9_5;
                                                                } else {
                                                                    if ((!v2_4.isClickable()) || (!v2_4.isEnabled())) {
                                                                        int v11_9 = 0;
                                                                        com.yunke.rpa.uni.UiObject.s0(v2_4, 0, 0, 2, 0);
                                                                    } else {
                                                                        v11_9 = 0;
                                                                        com.yunke.rpa.uni.UiObject.u(v2_4, 0, 0, 2, 0);
                                                                    }
                                                                    v1_1.a = v14_8;
                                                                    v1_1.b = v13_3;
                                                                    v1_1.c = v9_5;
                                                                    v1_1.d = v8_5;
                                                                    v1_1.e = v7_5;
                                                                    v1_1.f = v11_9;
                                                                    v1_1.g = v6_1;
                                                                    v1_1.h = v5_27;
                                                                    v1_1.i = v4_21;
                                                                    v1_1.l = 7;
                                                                    v2_3 = v4_21;
                                                                    v0_2 = v5_27;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                                        v4_3 = v13_3;
                                                                        v5_4 = v14_8;
                                                                        int v11_10 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                                        v11_10.setType("message_reply_xhs");
                                                                        int v7_21 = ((String) v7_5.element);
                                                                        if (v7_21 == 0) {
                                                                            int v7_22 = v8_5.element;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_22);
                                                                            int v7_23 = kotlin.text.StringsKt.split$default(((CharSequence) v7_22), new String[] {v19_0, v19_0}), 0, 0, 6, 0);
                                                                            int v8_16 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v7_23, 10));
                                                                            int v7_24 = v7_23.iterator();
                                                                            while (v7_24.hasNext()) {
                                                                                v8_16.add(kotlin.text.StringsKt.trim(((String) v7_24.next())).toString());
                                                                            }
                                                                            v7_21 = ((String) kotlin.collections.CollectionsKt.firstOrNull(v8_16));
                                                                        }
                                                                        if (!android.text.TextUtils.isEmpty(v7_21)) {
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_21);
                                                                            v1_1.a = v5_4;
                                                                            v1_1.b = v4_3;
                                                                            v1_1.c = v9_5;
                                                                            v1_1.d = v11_10;
                                                                            v1_1.e = 0;
                                                                            v1_1.g = v6_1;
                                                                            v1_1.h = v0_2;
                                                                            v1_1.i = v2_3;
                                                                            v1_1.l = 9;
                                                                            int v7_28 = v5_4.G(v11_10, v7_21, v1_1);
                                                                            if (v7_28 != v3_0) {
                                                                                v14_3 = v5_4;
                                                                                v8_2 = v9_5;
                                                                                v5_2 = v0_2;
                                                                                v9_2 = v4_3;
                                                                                v0_1 = v7_28;
                                                                                v7_2 = v11_10;
                                                                                v4_1 = v2_3;
                                                                                if (!((Boolean) v0_1).booleanValue()) {
                                                                                    v15 = 2;
                                                                                    v2_26 = v6_1;
                                                                                    v0_5 = v8_2;
                                                                                    v7_19 = v9_2;
                                                                                    v4_5 = v5_2;
                                                                                    v8_14 = v14_3;
                                                                                    v16_0 = 0;
                                                                                } else {
                                                                                    v1_1.a = v14_3;
                                                                                    v1_1.b = v9_2;
                                                                                    v1_1.c = v8_2;
                                                                                    v1_1.d = v7_2;
                                                                                    v1_1.g = v6_1;
                                                                                    v1_1.h = v5_2;
                                                                                    v1_1.i = v4_1;
                                                                                    v1_1.l = 10;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(500, v1_1) != v3_0) {
                                                                                        v4_0 = v4_1;
                                                                                        v5_1 = v5_2;
                                                                                        Object v0_21 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.c;
                                                                                        if (v0_21 == null) {
                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                            v0_21 = 0;
                                                                                        }
                                                                                        v7_2.setThirdUserId(v0_21.getId());
                                                                                        Object v0_23 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.c;
                                                                                        if (v0_23 == null) {
                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                            v0_23 = 0;
                                                                                        }
                                                                                        v7_2.setThirdUserNickName(v0_23.getName());
                                                                                        Object v0_27 = com.yunke.rpa.api.By.a.z("确认聊天").w0(v17_0);
                                                                                        v1_1.a = v14_3;
                                                                                        v1_1.b = v9_2;
                                                                                        v1_1.c = v8_2;
                                                                                        v1_1.d = v7_2;
                                                                                        v1_1.g = v6_1;
                                                                                        v1_1.h = v5_1;
                                                                                        v1_1.i = v4_0;
                                                                                        v1_1.l = 11;
                                                                                        int v11_17 = v4_0;
                                                                                        int v13_8 = v5_1;
                                                                                        v0_1 = v0_27.l0(2000, v1_1);
                                                                                        if (v0_1 != v3_0) {
                                                                                            v4_26 = v11_17;
                                                                                            v5_0 = v14_3;
                                                                                            v14_1 = v9_2;
                                                                                            v9_0 = v8_2;
                                                                                            v8_0 = v7_2;
                                                                                            v7_0 = v6_1;
                                                                                            v6_0 = v13_8;
                                                                                            Object v0_28 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                                            if (v0_28 == null) {
                                                                                                v0_29 = v5_0;
                                                                                                v11_18 = v6_0;
                                                                                                v13_9 = 0;
                                                                                                v2_33 = v0_29;
                                                                                                Object v0_31 = v8_0;
                                                                                                v8_21 = v14_1;
                                                                                                v1_1.a = v2_33;
                                                                                                v1_1.b = v8_21;
                                                                                                v1_1.c = v9_0;
                                                                                                v1_1.d = 0;
                                                                                                v1_1.g = v7_0;
                                                                                                v1_1.h = v11_18;
                                                                                                v1_1.l = 13;
                                                                                                v0_1 = v2_33.D(v8_21, v4_26, v0_31, v1_1);
                                                                                                if (v0_1 != v3_0) {
                                                                                                    v4_5 = v11_18;
                                                                                                    ((Boolean) v0_1).getClass();
                                                                                                    v8_14 = v2_33;
                                                                                                    v2_26 = v7_0;
                                                                                                    v7_19 = v8_21;
                                                                                                    v0_5 = v9_0;
                                                                                                    v16_0 = v13_9;
                                                                                                }
                                                                                            } else {
                                                                                                v13_9 = 0;
                                                                                                com.yunke.rpa.uni.UiObject.s0(v0_28, 0, 0, 2, 0);
                                                                                                v1_1.a = v5_0;
                                                                                                v1_1.b = v14_1;
                                                                                                v1_1.c = v9_0;
                                                                                                v1_1.d = v8_0;
                                                                                                v1_1.g = v7_0;
                                                                                                v1_1.h = v6_0;
                                                                                                v1_1.i = v4_26;
                                                                                                v1_1.l = 12;
                                                                                                v0_29 = v5_0;
                                                                                                v11_18 = v6_0;
                                                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (v0_2 != (v6_1 - 1)) {
                                                                                v13_3 = v4_3;
                                                                                v14_8 = v5_4;
                                                                                v2_26 = v6_1;
                                                                                v15 = 2;
                                                                                v16_0 = 0;
                                                                                v4_5 = v0_2;
                                                                                v0_5 = v9_5;
                                                                            } else {
                                                                                v1_1.a = v5_4;
                                                                                v1_1.b = v4_3;
                                                                                v1_1.c = 0;
                                                                                v1_1.d = 0;
                                                                                v1_1.e = 0;
                                                                                v1_1.l = 8;
                                                                                v0_1 = v5_4.X(v9_5, v1_1);
                                                                                if (v0_1 != v3_0) {
                                                                                    if (((Boolean) v0_1).booleanValue()) {
                                                                                        v13_3 = v4_3;
                                                                                        v14_8 = v5_4;
                                                                                        v15 = 2;
                                                                                        v16_0 = 0;
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    }
                                                } else {
                                                    v2_26 = v6_1;
                                                    v19_0 = v10_1;
                                                    v10_0 = v18;
                                                    v15 = 2;
                                                    v16_0 = 0;
                                                    if (v4_5 != (v2_26 - 1)) {
                                                    } else {
                                                        com.yunke.util.j.a(v40_1.n(), "111");
                                                        v1_1.a = v14_8;
                                                        v1_1.b = v13_3;
                                                        v1_1.c = 0;
                                                        v1_1.d = 0;
                                                        v1_1.e = 0;
                                                        v1_1.f = 0;
                                                        v1_1.l = 5;
                                                        v0_1 = v14_8.X(v0_5, v1_1);
                                                        if (v0_1 != v3_0) {
                                                            v4_8 = v13_3;
                                                            if (((Boolean) v0_1).booleanValue()) {
                                                                v17_0 = 1;
                                                                v13_3 = v4_8;
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (v4_5 == (v6_1 - 1)) {
                                                    int v5_33 = com.yunke.helper.script.Script.a.n();
                                                    int v7_31 = new StringBuilder();
                                                    v7_31.append("000");
                                                    v7_31.append(v4_5);
                                                    v7_31.append("---");
                                                    v7_31.append(v6_1);
                                                    com.yunke.util.j.a(v5_33, v7_31.toString());
                                                    v1_1.a = v14_8;
                                                    v1_1.b = v13_3;
                                                    v1_1.c = 0;
                                                    v1_1.d = 0;
                                                    v1_1.e = 0;
                                                    v1_1.f = 0;
                                                    v1_1.l = 4;
                                                    v0_1 = v14_8.X(v0_5, v1_1);
                                                    if (v0_1 != v3_0) {
                                                        v4_10 = v13_3;
                                                        v5_10 = v14_8;
                                                        if (((Boolean) v0_1).booleanValue()) {
                                                            v13_3 = v4_10;
                                                            v14_8 = v5_10;
                                                            break;
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v15_0);
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            if (v4_5 == (v6_1 - 1)) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "555");
                                                v1_1.a = v14_8;
                                                v1_1.b = v13_3;
                                                v1_1.c = 0;
                                                v1_1.d = 0;
                                                v1_1.e = 0;
                                                v1_1.f = 0;
                                                v1_1.l = 3;
                                                v0_1 = v14_8.X(v0_5, v1_1);
                                                if (v0_1 != v3_0) {
                                                    v4_10 = v13_3;
                                                    v5_10 = v14_8;
                                                    if (((Boolean) v0_1).booleanValue()) {
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v15_0);
                                                    }
                                                }
                                            }
                                        }
                                        v2_26 = v6_1;
                                        v19_0 = v10_1;
                                        v10_0 = v11_0;
                                        v17_0 = v15_0;
                                        v15 = 2;
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_0);
                                    }
                                }
                                v19_0 = v10_1;
                                v10_0 = v11_0;
                                v17_0 = v15_0;
                                v15 = 2;
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v15_0);
                            }
                        } else {
                            return v3_0;
                        }
                    } else {
                        return v3_0;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_0);
                }
            case 1:
                v16_0 = 0;
                v4_13 = ((String) v1_1.b);
                v5_13 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v16_0 = 0;
                v4_13 = ((String) v1_1.b);
                v5_13 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v16_0 = 0;
                v4_10 = ((String) v1_1.b);
                v5_10 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v16_0 = 0;
                v4_10 = ((String) v1_1.b);
                v5_10 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                v16_0 = 0;
                v4_8 = ((String) v1_1.b);
                int v5_8 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v14_8 = v5_8;
                v19_0 = ",";
                v10_0 = "有未读消息";
                v15 = 2;
                break;
            case 6:
                v4_5 = v1_1.h;
                int v5_6 = v1_1.g;
                int v6_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.f);
                int v7_7 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.e);
                int v8_7 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v9_5 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v13_3 = ((String) v1_1.b);
                v14_8 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v2_4 = v8_7;
                v19_0 = ",";
                v18 = "有未读消息";
                v17_0 = 1;
                v8_5 = v7_7;
                v7_5 = v6_3;
                v6_1 = v5_6;
                break;
            case 7:
                int v4_4 = v1_1.i;
                int v5_5 = v1_1.h;
                v6_1 = v1_1.g;
                v7_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.e);
                v8_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.d);
                v9_5 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                Object v14_6 = ((String) v1_1.b);
                int v13_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v2_3 = v4_4;
                v0_2 = v5_5;
                v19_0 = ",";
                v10_0 = "有未读消息";
                v5_4 = v13_1;
                v4_3 = v14_6;
                v17_0 = 1;
                break;
            case 8:
                v4_3 = ((String) v1_1.b);
                v5_4 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v19_0 = ",";
                v10_0 = "有未读消息";
                v17_0 = 1;
                break;
            case 9:
                v4_1 = v1_1.i;
                v5_2 = v1_1.h;
                v6_1 = v1_1.g;
                v7_2 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.d);
                v8_2 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v9_2 = ((String) v1_1.b);
                v14_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v19_0 = ",";
                v10_0 = "有未读消息";
                v17_0 = 1;
                break;
            case 10:
                v4_0 = v1_1.i;
                v5_1 = v1_1.h;
                v6_1 = v1_1.g;
                v7_2 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.d);
                v8_2 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v9_2 = ((String) v1_1.b);
                v14_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v19_0 = ",";
                v10_0 = "有未读消息";
                v17_0 = 1;
                break;
            case 11:
                v4_26 = v1_1.i;
                int v5_36 = v1_1.h;
                int v6_10 = v1_1.g;
                int v7_34 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.d);
                int v8_25 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                Boolean v9_26 = ((String) v1_1.b);
                Object v14_0 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v6_0 = v5_36;
                v5_0 = v14_0;
                v14_1 = v9_26;
                v9_0 = v8_25;
                v8_0 = v7_34;
                v7_0 = v6_10;
                v19_0 = ",";
                v10_0 = "有未读消息";
                break;
            case 12:
                v4_26 = v1_1.i;
                int v6_9 = v1_1.h;
                v7_0 = v1_1.g;
                v8_0 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v1_1.d);
                v9_0 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v14_1 = ((String) v1_1.b);
                int v5_30 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_29 = v5_30;
                v19_0 = ",";
                v10_0 = "有未读消息";
                v13_9 = 0;
                v11_18 = v6_9;
                break;
            case 13:
                v4_5 = v1_1.h;
                int v6_8 = v1_1.g;
                int v7_27 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v8_21 = ((String) v1_1.b);
                Boolean v9_18 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v2_33 = v9_18;
                v19_0 = ",";
                v10_0 = "有未读消息";
                v13_9 = 0;
                v9_0 = v7_27;
                v7_0 = v6_8;
                break;
            case 14:
                v4_5 = v1_1.h;
                int v6_7 = v1_1.g;
                v7_19 = ((String) v1_1.b);
                v8_14 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v2_26 = v6_7;
                v19_0 = ",";
                v10_0 = "有未读消息";
                v15 = 2;
                v16_0 = 0;
                break;
            case 15:
                int v4_17 = ((String) v1_1.b);
                int v6_6 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_3 = v4_17;
                v4_15 = v6_6;
                v19_0 = ",";
                v10_0 = "有未读消息";
                v17_0 = 1;
                int v7 = 500;
                v15 = 2;
                v16_0 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v4_5++;
        v6_1 = v2_26;
        v11_0 = v10_0;
        v15_0 = v17_0;
        v10_1 = v19_0;
    }

    private final void V(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.e) > 1000) {
            com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.e = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final Object W(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final Object X(com.yunke.rpa.uni.UiObject p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向下滚动");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.E0(p3, 0, 0, 2, 0));
    }

    private final Object Y(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$o)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$o(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$o) p8);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$o) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$o) p8).c = (v1_2 - -2147483648);
            }
        }
        Boolean v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.b.isEmpty()) || (com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.b.size() < com.yunke.helper.autoTask.AiTaskAutoUtil.a.h0())) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                Boolean v8_8 = new java.util.ArrayList();
                v8_8.addAll(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.b);
                com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.b.clear();
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, v8_8, 0, 2, 0);
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(5000, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        Boolean v8_13 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.E1("message_reply_xhs");
        if (v8_13 != null) {
            com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.d = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v8_13);
    }

    public static final synthetic Object a(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.x(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.z(p1, p2, p3);
    }

    public static final synthetic Object c(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.A(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.B(p1, p2);
    }

    public static synthetic Object d0(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.c0(p1, p2, p3);
    }

    public static final synthetic Object e(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.C(p1);
    }

    private final Object e0(String p9, com.yunke.repository.db.table.AppInstanceModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$q v0_2;
        if (!(p11 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$q)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$q(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$q) p11);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$q) p11).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$q) p11).f = (v1_2 - -2147483648);
            }
        }
        void v10_11;
        void v10_1;
        int v11_33;
        Object v9_2;
        int v11_4 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_4);
                v0_2.a = this;
                v0_2.b = p9;
                v0_2.c = p10;
                v0_2.f = 1;
                if (this.W(v0_2) != v1_1) {
                    v11_33 = p10;
                    v10_11 = this;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p9);
                    com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.b.clear();
                    if (!v10_11.y()) {
                        Object v9_28 = kotlinx.coroutines.Dispatchers.getMain();
                        int v2_16 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$r(v11_33, 0);
                        v0_2.a = v10_11;
                        v0_2.b = v11_33;
                        v0_2.c = 0;
                        v0_2.f = 2;
                        if (kotlinx.coroutines.BuildersKt.withContext(v9_28, v2_16, v0_2) != v1_1) {
                            v9_2 = v11_33;
                            v0_2.a = v10_11;
                            v0_2.b = v9_2;
                            v0_2.f = 3;
                            if (v10_11.K(v0_2) != v1_1) {
                                int v2_0 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
                                int v11_5 = com.yunke.helper.utils.AppUtils.a.l(v2_0);
                                int v2_2 = com.yunke.helper.script.Script.a.n();
                                long v6_3 = new StringBuilder();
                                v6_3.append("appVersion:");
                                v6_3.append(v11_5);
                                com.yunke.util.j.a(v2_2, v6_3.toString());
                                int v2_4 = new StringBuilder();
                                v2_4.append("已装版本：小红书V");
                                v2_4.append(v11_5);
                                v10_1 = v10_11.V(v2_4.toString());
                                v0_2.a = v10_1;
                                v0_2.b = v9_2;
                                v0_2.f = 4;
                                if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v0_2) != v1_1) {
                                    if (!v10_1.y()) {
                                        v0_2.a = v10_1;
                                        v0_2.b = v9_2;
                                        v0_2.f = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                                            v0_2.a = v10_1;
                                            v0_2.b = v9_2;
                                            v0_2.f = 6;
                                            v11_4 = com.yunke.helper.script.XhsExtensionGuestScript.a.w0(v0_2);
                                            if (v11_4 != v1_1) {
                                                if (((Boolean) v11_4).booleanValue()) {
                                                    if (!v10_1.y()) {
                                                        v0_2.a = v10_1;
                                                        v0_2.b = v9_2;
                                                        v0_2.f = 7;
                                                        if (com.yunke.helper.script.util.WeworkScriptUtil.a.t(v0_2) != v1_1) {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                            v0_2.a = v10_1;
                                                            v0_2.b = v9_2;
                                                            v0_2.f = 8;
                                                            v11_4 = v10_1.E(v0_2);
                                                            if (v11_4 != v1_1) {
                                                                if (!android.text.TextUtils.isEmpty(((com.yunke.repository.model.TiktokSendActionModel) v11_4).getId())) {
                                                                    if (!v10_1.y()) {
                                                                        v0_2.a = v10_1;
                                                                        v0_2.b = v9_2;
                                                                        v0_2.f = 9;
                                                                        v11_4 = v10_1.i0(v0_2);
                                                                        if (v11_4 != v1_1) {
                                                                            if (((Boolean) v11_4).booleanValue()) {
                                                                                if (!v10_1.y()) {
                                                                                    v0_2.a = 0;
                                                                                    v0_2.b = 0;
                                                                                    v0_2.f = 11;
                                                                                    if (v10_1.S(v9_2, v0_2) != v1_1) {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                }
                                                                            } else {
                                                                                v0_2.a = v10_1;
                                                                                v0_2.b = v9_2;
                                                                                v0_2.f = 10;
                                                                                v11_4 = v10_1.i0(v0_2);
                                                                                if (v11_4 != v1_1) {
                                                                                    if (((Boolean) v11_4).booleanValue()) {
                                                                                    } else {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
                            }
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                }
            case 1:
                void v10_14 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                p9 = ((String) v0_2.b);
                int v2_12 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
                v11_33 = v10_14;
                v10_11 = v2_12;
                break;
            case 2:
                v9_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_11 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
                break;
            case 3:
                v9_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_11 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
                break;
            case 4:
                v9_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
                break;
            case 5:
                v9_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
                break;
            case 6:
                v9_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
                break;
            case 7:
                v9_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
                break;
            case 8:
                v9_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
                break;
            case 9:
                v9_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
                break;
            case 10:
                v9_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v11_4);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public static final synthetic Object f(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, String p1, int p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.D(p1, p2, p3, p4);
    }

    static synthetic Object f0(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.e0(p1, p2, p3);
    }

    public static final synthetic Object g(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, String p1, int p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.F(p1, p2, p3, p4);
    }

    private final Object g0(String p12, com.yunke.repository.db.table.AppInstanceModel p13, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p14, kotlin.coroutines.Continuation p15)
    {
        String v13_3;
        if (!(p15 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$s)) {
            v13_3 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$s(this, p15);
        } else {
            v13_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$s) p15);
            Object v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$s) p15).h;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$s) p15).h = (v0_2 - -2147483648);
            }
        }
        Boolean v12_16;
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend v1_3;
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend v9_1;
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend v1_8;
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend v1_13;
        Boolean v12_6;
        Object v15_3 = v13_3.f;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Boolean v2_0 = 3;
        switch (v13_3.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_3);
                if (!this.L(p12)) {
                    v13_3.a = this;
                    v13_3.b = p12;
                    v13_3.c = p14;
                    v13_3.h = 2;
                    if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentSendPrivateMsg.a.x0(1, v13_3) != v0_1) {
                        v1_13 = this;
                        v13_3.a = v1_13;
                        v13_3.b = p12;
                        v13_3.c = p14;
                        v13_3.h = 3;
                        v15_3 = v1_13.J(p12, v13_3);
                        if (v15_3 != v0_1) {
                            v9_1 = v1_13;
                            v1_8 = p12;
                            v12_16 = ((String) v15_3);
                            v13_3.a = v9_1;
                            v13_3.b = v1_8;
                            v13_3.c = p14;
                            v13_3.d = v12_16;
                            v13_3.h = 4;
                            v15_3 = v9_1.B(v1_8, v13_3);
                            if (v15_3 != v0_1) {
                                Object v15_1 = ((Number) v15_3).intValue();
                                if ((v15_1 != null) || (!kotlin.text.StringsKt.contains$default(v1_8, "有未读消息", 0, 2, 0))) {
                                    v2_0 = v15_1;
                                }
                                p14.setThirdFriendNickName(v12_16);
                                if (android.text.TextUtils.isEmpty(p14.getThirdFriendNickName())) {
                                    v13_3.a = 0;
                                    v13_3.b = 0;
                                    v13_3.c = 0;
                                    v13_3.d = 0;
                                    v13_3.h = 8;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v13_3) != v0_1) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    } else {
                                        return v0_1;
                                    }
                                } else {
                                    Boolean v12_4 = com.yunke.helper.script.Script.a.n();
                                    Object v15_2 = p14.getThirdFriendNickName();
                                    com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend v1_2 = new StringBuilder();
                                    v1_2.append("进入消息列表---historyModel.thirdFriendNickName---");
                                    v1_2.append(v15_2);
                                    com.yunke.util.j.a(v12_4, v1_2.toString());
                                    Boolean v12_5 = p14.getThirdFriendNickName();
                                    v13_3.a = v9_1;
                                    v13_3.b = p14;
                                    v13_3.c = 0;
                                    v13_3.d = 0;
                                    v13_3.e = v2_0;
                                    v13_3.h = 5;
                                    v15_3 = v9_1.G(p14, v12_5, v13_3);
                                    if (v15_3 != v0_1) {
                                        v12_6 = v2_0;
                                        v1_3 = v9_1;
                                        if (!((Boolean) v15_3).booleanValue()) {
                                        } else {
                                            v13_3.a = v1_3;
                                            v13_3.b = p14;
                                            v13_3.e = v12_6;
                                            v13_3.h = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(500, v13_3) != v0_1) {
                                                v13_3.a = 0;
                                                v13_3.b = 0;
                                                v13_3.h = 7;
                                                v15_3 = v1_3.D("", v12_6, p14, v13_3);
                                                if (v15_3 != v0_1) {
                                                    ((Boolean) v15_3).getClass();
                                                } else {
                                                    return v0_1;
                                                }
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
                            return v0_1;
                        }
                    } else {
                        return v0_1;
                    }
                } else {
                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v13_3.h = 1;
                    if (kotlinx.coroutines.DelayKt.delay(500, v13_3) != v0_1) {
                    } else {
                        return v0_1;
                    }
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 2:
                p14 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v13_3.c);
                p12 = ((String) v13_3.b);
                v1_13 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v13_3.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 3:
                Boolean v12_18 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v13_3.c);
                long v14_6 = ((String) v13_3.b);
                com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend v1_11 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v13_3.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                v9_1 = v1_11;
                v1_8 = v14_6;
                p14 = v12_18;
                break;
            case 4:
                v12_16 = ((String) v13_3.d);
                p14 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v13_3.c);
                v1_8 = ((String) v13_3.b);
                v9_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v13_3.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 5:
                v12_6 = v13_3.e;
                p14 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v13_3.b);
                v1_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v13_3.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 6:
                v12_6 = v13_3.e;
                p14 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v13_3.b);
                v1_3 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v13_3.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public static final synthetic Object h(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.G(p1, p2, p3);
    }

    static synthetic Object h0(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.g0(p1, p2, p3, p4);
    }

    public static final synthetic Object i(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.H(p1);
    }

    private final Object i0(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$t)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$t(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$t) p9);
            Object v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$t) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$t) p9).c = (v1_2 - -2147483648);
            }
        }
        Boolean v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
            Boolean v9_9 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").z("消息").w0(1);
            v0_2.c = 1;
            v9_1 = v9_9.l0(1000, v0_2);
            if (v9_1 != v1_1) {
                Boolean v9_10 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v9_10 != null) {
                    com.yunke.rpa.uni.UiObject.s0(v9_10, 0, 0, 2, 0);
                    v0_2.c = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object j(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.I(p1);
    }

    public static final synthetic Object k(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.J(p1, p2);
    }

    public static final synthetic Object l(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.K(p1);
    }

    public static final synthetic Object m(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Q(p1, p2);
    }

    public static final synthetic Object n(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.R(p1);
    }

    public static final synthetic Object o(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.S(p1, p2);
    }

    public static final synthetic Object p(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.U(p1, p2);
    }

    public static final synthetic Object q(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.W(p1);
    }

    public static final synthetic Object r(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.X(p1, p2);
    }

    public static final synthetic Object s(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Y(p1);
    }

    public static final synthetic Object t(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.e0(p1, p2, p3);
    }

    public static final synthetic Object u(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.g0(p1, p2, p3, p4);
    }

    public static final synthetic Object v(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p0, kotlin.coroutines.Continuation p1)
    {
        return p0.i0(p1);
    }

    private final void w(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p4, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p5)
    {
        int v0_0 = p4.getUnreads();
        if ((v0_0 == 0) || (!v0_0.isEmpty())) {
            int v0_2 = v0_0.iterator();
            while (v0_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v0_2.next()).getContent(), p5.getContent())) {
                    return;
                }
            }
        }
        p4.getUnreads().add(0, p5);
        return;
    }

    private final Object x(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, kotlin.coroutines.Continuation p4)
    {
        java.util.List v4_0 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.b;
        if ((v4_0 == null) || (!v4_0.isEmpty())) {
            java.util.List v4_2 = v4_0.iterator();
            while (v4_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v4_2.next()).getThirdFriendId(), p3.getThirdFriendId())) {
                }
            }
            com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.b.add(p3);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final boolean y()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.j;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.j = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final Object z(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p17, String p18, kotlin.coroutines.Continuation p19)
    {
        StringBuilder v2_1;
        Object v0_0 = p18;
        if (!(p19 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$a)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$a(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$a) p19);
            com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend v3_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$a) p19).e;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$a) p19).e = (v3_2 - -2147483648);
            }
        }
        long v5_1;
        Object v0_10;
        Object v1_1;
        String v19_1;
        Object v1_7 = v2_1.c;
        String v4_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v5_4 = v2_1.e;
        if (v5_4 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_7);
            Object v1_19 = com.yunke.rpa.api.By.a.R0(p18).w0(1);
            v5_1 = p17;
            v2_1.a = p17;
            v2_1.b = p18;
            v2_1.e = 1;
            v1_7 = v1_19.l0(2000, v2_1);
            if (v1_7 != v4_0) {
                Object v1_20 = ((com.yunke.rpa.uni.UiObject) v1_7);
                if (v1_20 == null) {
                    v19_1 = 1;
                    v1_1 = 0;
                    if (v1_1 != null) {
                        Object v1_3 = com.yunke.helper.script.Script.a.n();
                        String v6_1 = new StringBuilder();
                        v6_1.append("查询名称==");
                        v6_1.append(v0_0);
                        com.yunke.util.j.a(v1_3, v6_1.toString());
                        Object v1_6 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号：");
                        v2_1.a = v5_1;
                        v2_1.b = v0_0;
                        v2_1.e = 3;
                        v1_7 = v1_6.l0(2000, v2_1);
                        if (v1_7 != v4_0) {
                            Object v1_8 = ((com.yunke.rpa.uni.UiObject) v1_7);
                            if (v1_8 == null) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "查询id==失败");
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            } else {
                                Object v1_11 = v1_8.Q0().substring(5);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "this as java.lang.String).substring(startIndex)");
                                Object v1_13 = kotlin.text.StringsKt.trim(v1_11).toString();
                                v5_1.setThirdFriendId(v1_13);
                                v5_1.setThirdFriendNickName(v0_0);
                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                v2_1.a = v1_13;
                                v2_1.b = 0;
                                v2_1.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v4_0) {
                                    v0_10 = v1_13;
                                } else {
                                    return v4_0;
                                }
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    Object v1_22;
                    Object v1_21 = v1_20.u0();
                    if (v1_21 == null) {
                        v19_1 = 1;
                        v1_22 = 0;
                    } else {
                        if ((!v1_21.isEnabled()) || (!v1_21.isClickable())) {
                            com.yunke.rpa.uni.UiObject.s0(v1_21, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.u(v1_21, 0, 0, 2, 0);
                        }
                        String v15_3 = com.yunke.helper.script.Script.a.n();
                        v19_1 = 1;
                        String v10_3 = new StringBuilder();
                        v10_3.append("点击名称111==");
                        v10_3.append(v1_21);
                        v10_3.append("----");
                        com.yunke.util.j.a(v15_3, v10_3.toString());
                        v1_22 = kotlin.Unit.INSTANCE;
                    }
                    if (v1_22 != null) {
                        Object v1_25 = com.yunke.helper.script.Script.a.n();
                        String v6_10 = new StringBuilder();
                        v6_10.append("点击名称==");
                        v6_10.append(v0_0);
                        v6_10.append("----");
                        com.yunke.util.j.a(v1_25, v6_10.toString());
                        v2_1.a = v5_1;
                        v2_1.b = v0_0;
                        v2_1.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v4_0) {
                            v1_1 = kotlin.Unit.INSTANCE;
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            }
        } else {
            if (v5_4 == 1) {
                v0_0 = ((String) v2_1.b);
                v5_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
            } else {
                if (v5_4 == 2) {
                    v0_0 = ((String) v2_1.b);
                    v5_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_7);
                    v19_1 = 1;
                } else {
                    if (v5_4 == 3) {
                        v0_0 = ((String) v2_1.b);
                        v5_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v1_7);
                        v19_1 = 1;
                    } else {
                        if (v5_4 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_10 = ((String) v2_1.a);
                            kotlin.ResultKt.throwOnFailure(v1_7);
                            v19_1 = 1;
                        }
                    }
                }
            }
        }
        Object v1_16 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_3 = new StringBuilder();
        v2_3.append("查询id==");
        v2_3.append(v0_10);
        com.yunke.util.j.a(v1_16, v2_3.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19_1);
    }

    public final Object E(kotlin.coroutines.Continuation p33)
    {
        int v2_1;
        if (!(p33 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$e)) {
            v2_1 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$e(this, p33);
        } else {
            v2_1 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$e) p33);
            Object v3_29 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$e) p33).d;
            if ((v3_29 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$e) p33).d = (v3_29 - -2147483648);
            }
        }
        String v9_8;
        int v14_1;
        Object v3_11;
        Object v3_21;
        int v2_2;
        int v4_0;
        long v5_0;
        com.yunke.repository.model.TiktokSendActionModel v1_4;
        Object v3_1;
        com.yunke.repository.model.TiktokSendActionModel v1_1 = v2_1.b;
        Object v3_7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
                com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.c = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
                v1_4 = v3_7;
                v2_1.a = this;
                v2_1.d = 1;
                int v30 = 1;
                String v26 = v2_1;
                v2_2 = 0;
                v3_1 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, v26, 1990654, 0);
                v4_0 = v26;
                if (v3_1 != v1_4) {
                    v5_0 = this;
                    Object v3_2 = ((String) v3_1);
                    if ((v3_2 != null) && (v3_2.length() != 0)) {
                        com.yunke.repository.model.TiktokSendActionModel v1_2 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.c;
                        if (v1_2 != null) {
                            return v1_2;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                            return v2_2;
                        }
                    } else {
                        v4_0.a = v5_0;
                        v4_0.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2500, v4_0) != v1_4) {
                            v4_0.a = v5_0;
                            v4_0.d = 3;
                            if (com.yunke.helper.script.XhsExtensionGuestScript.a.X(v4_0) != v1_4) {
                                Object v3_10 = com.yunke.rpa.api.By.a.D("头像,");
                                v4_0.a = v5_0;
                                v4_0.d = 4;
                                v3_11 = v3_10.l0(3000, v4_0);
                                if (v3_11 != v1_4) {
                                    String v9_0;
                                    Object v3_12 = ((com.yunke.rpa.uni.UiObject) v3_11);
                                    int v6_5 = com.yunke.helper.script.Script.a;
                                    String v7_0 = v6_5.n();
                                    int v8_0 = 0;
                                    if (v3_12 == null) {
                                        v9_0 = 0;
                                    } else {
                                        v9_0 = 1;
                                    }
                                    String v10_0;
                                    if (v3_12 == null) {
                                        v10_0 = v2_2;
                                    } else {
                                        v10_0 = v3_12.l();
                                    }
                                    String v11_1 = new StringBuilder();
                                    v11_1.append("userAvatarNode!=null ");
                                    v11_1.append(v9_0);
                                    v11_1.append(" bounds=");
                                    v11_1.append(v10_0);
                                    com.yunke.util.j.a(v7_0, v11_1.toString());
                                    if (v3_12 != null) {
                                        int v15_1 = 1;
                                        Object v3_17 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(v3_12.l().right, v3_12.l().top, com.blankj.utilcode.util.g1.d(), v3_12.l().bottom).m("TextView"), 0, 1, v2_2);
                                        int v6_7 = v6_5.n();
                                        if (v3_17 == null) {
                                            v15_1 = 0;
                                        }
                                        String v9_6 = new StringBuilder();
                                        v9_6.append("tvArray!=null ");
                                        v9_6.append(v15_1);
                                        com.yunke.util.j.a(v6_7, v9_6.toString());
                                        if ((v3_17 != null) && (!v3_17.isEmpty())) {
                                            int v6_9 = v3_17.size();
                                            v9_8 = "";
                                            while (v8_0 < v6_9) {
                                                if (!v5_0.y()) {
                                                    String v10_6 = com.yunke.helper.script.Script.a.n();
                                                    String v11_5 = ((com.yunke.rpa.uni.UiObject) v3_17.get(v8_0)).Q0();
                                                    StringBuilder v12_3 = new StringBuilder();
                                                    v12_3.append("tvArray[");
                                                    v12_3.append(v8_0);
                                                    v12_3.append("] ");
                                                    v12_3.append(v11_5);
                                                    v12_3.append(" ");
                                                    com.yunke.util.j.a(v10_6, v12_3.toString());
                                                    if (v8_0 == 0) {
                                                        v9_8 = ((com.yunke.rpa.uni.UiObject) v3_17.get(v8_0)).Q0();
                                                    }
                                                    v8_0++;
                                                } else {
                                                    com.yunke.repository.model.TiktokSendActionModel v1_5 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.c;
                                                    if (v1_5 != null) {
                                                        return v1_5;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                        return v2_2;
                                                    }
                                                }
                                            }
                                            Object v3_20 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号：");
                                            v4_0.a = v9_8;
                                            v14_1 = 5;
                                            v4_0.d = 5;
                                            v3_21 = v3_20.l0(2000, v4_0);
                                            if (v3_21 != v1_4) {
                                                String v7_4;
                                                Object v3_22 = ((com.yunke.rpa.uni.UiObject) v3_21);
                                                if (v3_22 == null) {
                                                    v7_4 = v2_2;
                                                } else {
                                                    Object v3_23 = v3_22.Q0();
                                                    if (v3_23 == null) {
                                                    } else {
                                                        Object v3_24 = v3_23.substring(v14_1);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_24, "this as java.lang.String).substring(startIndex)");
                                                        if (v3_24 == null) {
                                                        } else {
                                                            v7_4 = kotlin.text.StringsKt.trim(v3_24).toString();
                                                        }
                                                    }
                                                }
                                                Object v3_26 = String.valueOf(v7_4);
                                                String v7_5 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.c;
                                                if (v7_5 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                    v7_5 = v2_2;
                                                }
                                                v7_5.setId(v3_26);
                                                String v7_6 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.c;
                                                if (v7_6 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                    v7_6 = v2_2;
                                                }
                                                v7_6.setName(v9_8);
                                                v4_0.a = v2_2;
                                                v4_0.d = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v4_0) != v1_4) {
                                                    com.yunke.repository.model.TiktokSendActionModel v1_3 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.c;
                                                    if (v1_3 != null) {
                                                        return v1_3;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                        return v2_2;
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.repository.model.TiktokSendActionModel v1_6 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.c;
                                            if (v1_6 != null) {
                                                return v1_6;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        com.yunke.repository.model.TiktokSendActionModel v1_7 = com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.c;
                                        if (v1_7 != null) {
                                            return v1_7;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                            return v2_2;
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
            case 1:
                int v4_11 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v3_1 = v1_1;
                v1_4 = v3_7;
                v5_0 = v4_11;
                v4_0 = v2_1;
                v2_2 = 0;
                break;
            case 2:
                int v4_9 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_4 = v3_7;
                v5_0 = v4_9;
                v4_0 = v2_1;
                v2_2 = 0;
                break;
            case 3:
                int v4_7 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_4 = v3_7;
                v5_0 = v4_7;
                v4_0 = v2_1;
                v2_2 = 0;
                break;
            case 4:
                int v4_5 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v3_11 = v1_1;
                v1_4 = v3_7;
                v5_0 = v4_5;
                v4_0 = v2_1;
                v2_2 = 0;
                break;
            case 5:
                int v4_3 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v3_21 = v1_1;
                v1_4 = v3_7;
                v9_8 = v4_3;
                v14_1 = 5;
                v4_0 = v2_1;
                v2_2 = 0;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v2_2 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_4;
    }

    public final boolean M()
    {
        return com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.f;
    }

    public final boolean O()
    {
        return com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.d;
    }

    public final boolean P()
    {
        return com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.i;
    }

    public final void Z(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.f = p1;
        return;
    }

    public final void a0(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.d = p1;
        return;
    }

    public final void b0(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.i = p1;
        return;
    }

    public final Object c0(String p6, com.yunke.repository.db.table.AppInstanceModel p7, kotlin.coroutines.Continuation p8)
    {
        boolean v0_2;
        if (!(p8 instanceof com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$p)) {
            v0_2 = new com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$p(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$p) p8);
            String v1_2 = ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$p) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend$p) p8).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.autoTask.AiTaskAutoUtil v8_1 = v0_2.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.d = 0;
            com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.i = 0;
            com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_XHS_GET_MSG");
            v0_2.a = p7;
            v0_2.d = 1;
            v8_1 = this.e0(p6, p7, v0_2);
            if (v8_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        Boolean v6_4 = ((Boolean) v8_1).booleanValue();
        if (!com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.b.isEmpty()) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.b, 0, 2, 0);
        }
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.D1(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.d, "xhs", p7);
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6_4);
    }
}
