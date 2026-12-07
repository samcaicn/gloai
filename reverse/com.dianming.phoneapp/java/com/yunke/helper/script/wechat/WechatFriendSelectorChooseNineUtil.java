package com.yunke.helper.script.wechat;
public final class WechatFriendSelectorChooseNineUtil {
    public static final com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil a;
    public static final int b;

    static WechatFriendSelectorChooseNineUtil()
    {
        com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil.a = new com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil();
        return;
    }

    private WechatFriendSelectorChooseNineUtil()
    {
        return;
    }

    public final Object a(com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState p12, com.yunke.helper.script.entity.WechatSendFileEntity p13, kotlin.coroutines.Continuation p14)
    {
        Object v0_3;
        if (!(p14 instanceof com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$a)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$a(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$a) p14);
            boolean v1_7 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$a) p14).g;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$a) p14).g = (v1_7 - -2147483648);
            }
        }
        String v13_1;
        com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil v14_7;
        Object v12_1;
        com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil v14_6;
        boolean v1_8;
        Object v3_4;
        boolean v1_6;
        com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$a v7 = v0_3;
        com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil v14_1 = v7.e;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v1_5 = v7.g;
        if (!v1_5) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p13.getLabelSelector(), "1")) {
                v14_6 = "androidx.recyclerview.widget.RecyclerView";
                v1_6 = this;
                Object v3_6 = v14_6;
                String v4_0 = p13.getMessage();
                String v5_0 = p13.getLabelSelector();
                v7.a = p12;
                v7.b = p13;
                v7.c = 0;
                v7.d = 0;
                v7.g = 4;
                v14_1 = v1_6.c(p12, v3_6, v4_0, v5_0, 0, v7);
                if (v14_1 != v0_1) {
                    v12_1 = p13;
                    v13_1 = p12;
                    com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil v14_2 = ((String) v14_1);
                    if (v14_2 == null) {
                        return 0;
                    } else {
                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v12_1.getLabelSelector(), "1")) || (!kotlin.jvm.internal.Intrinsics.areEqual(v14_2, "rest"))) {
                            return v14_2;
                        } else {
                            v7.a = 0;
                            v7.b = 0;
                            v7.g = 5;
                            Object v12_3 = com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil.a.a(v13_1, v12_1, v7);
                            if (v12_3 != v0_1) {
                                return v12_3;
                            }
                        }
                    }
                }
            } else {
                v7.a = this;
                v7.b = p12;
                v7.c = p13;
                v7.g = 1;
                v14_1 = this.b(p12, v7);
                if (v14_1 != v0_1) {
                    v1_8 = this;
                    v14_7 = ((String) v14_1);
                    if (v14_7 == null) {
                        v7.a = v1_8;
                        v7.b = p12;
                        v7.c = p13;
                        v14_6 = "ListView";
                        v7.d = "ListView";
                        v7.g = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v0_1) {
                            v3_4 = v1_8;
                            v1_6 = v3_4;
                        }
                    } else {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_7, "未选择数据")) {
                            return v14_7;
                        } else {
                            p12.s(1);
                            if (p12.k() != 0) {
                                String v13_5 = p13.getMessage();
                                v7.a = 0;
                                v7.b = 0;
                                v7.c = 0;
                                v7.g = 2;
                                v14_1 = com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil.a.d(v13_5, v7);
                                if (v14_1 != v0_1) {
                                    v14_7 = ((String) v14_1);
                                    return v14_7;
                                }
                            } else {
                                return 0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_5 == 1) {
                p13 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v7.c);
                p12 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v7.b);
                v1_8 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v1_5 == 2) {
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v1_5 == 3) {
                        Object v12_11 = ((String) v7.d);
                        p13 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v7.c);
                        boolean v1_13 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v7.b);
                        v3_4 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil) v7.a);
                        kotlin.ResultKt.throwOnFailure(v14_1);
                        v14_6 = v12_11;
                        p12 = v1_13;
                    } else {
                        if (v1_5 == 4) {
                            v12_1 = ((com.yunke.helper.script.entity.WechatSendFileEntity) v7.b);
                            v13_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v7.a);
                            kotlin.ResultKt.throwOnFailure(v14_1);
                        } else {
                            if (v1_5 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v14_1);
                                return v14_1;
                            }
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public final Object b(com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState p18, kotlin.coroutines.Continuation p19)
    {
        Object v3_1;
        Object v1_0 = p18;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$b)) {
            v3_1 = new com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$b(this, p19);
        } else {
            v3_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$b) p19);
            com.yunke.rpa.uni.UiObject v4_9 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$b) p19).e;
            if ((v4_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$b) p19).e = (v4_9 - -2147483648);
            }
        }
        String v2_13;
        com.yunke.rpa.uni.UiObject v4_6;
        com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$b v7 = v3_1;
        String v2_4 = v7.c;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v4_4 = v7.e;
        int v10 = 0;
        if (v4_4 == null) {
            kotlin.ResultKt.throwOnFailure(v2_4);
            if (this.f(p18, 0).length() != 0) {
                String v2_11 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                v7.a = this;
                v7.b = p18;
                v7.e = 1;
                v2_4 = v2_11.l0(3000, v7);
                if (v2_4 != v3_2) {
                    v4_6 = this;
                    String v2_12 = ((com.yunke.rpa.uni.UiObject) v2_4);
                    if (v2_12 == null) {
                        v2_13 = 0;
                        if (v2_13 != null) {
                            v7.a = v4_6;
                            v7.b = v1_0;
                            v7.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v7) != v3_2) {
                                String v2_17 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_LABLE);
                                if ((v2_17 != null) && (v2_17.getChildCount() > 0)) {
                                    int v5_1 = v2_17.getChildCount();
                                    while (v10 < v5_1) {
                                        int v6_0 = v2_17.getChild(v10);
                                        if (v6_0 != 0) {
                                            int v8_0 = v6_0.getText();
                                            if ((v8_0 != 0) && (kotlin.jvm.internal.Intrinsics.areEqual(v1_0.l(), v8_0.toString()))) {
                                                String v2_3 = com.yunke.helper.script.Script.a.n();
                                                Object v1_2 = v1_0.l();
                                                com.yunke.rpa.uni.UiObject v4_2 = new StringBuilder();
                                                v4_2.append("---当前选择的标签---");
                                                v4_2.append(v1_2);
                                                com.yunke.util.j.c(v2_3, v4_2.toString());
                                                com.yunke.rpa.uni.UiObject v4_3 = com.yunke.rpa.api.By.a.y(v6_0);
                                                if (v4_3 == null) {
                                                    return 0;
                                                } else {
                                                    v7.a = 0;
                                                    v7.b = 0;
                                                    v7.e = 4;
                                                    if (com.yunke.rpa.uni.UiObject.w(v4_3, 0, 0, v7, 3, 0) != v3_2) {
                                                        return 0;
                                                    } else {
                                                        return v3_2;
                                                    }
                                                }
                                            }
                                        }
                                        v10++;
                                    }
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "没找到，直接找下一个");
                                    v4_6.f(v1_0, 1);
                                    v7.a = 0;
                                    v7.b = 0;
                                    v7.e = 5;
                                    Object v1_1 = v4_6.b(v1_0, v7);
                                    if (v1_1 != v3_2) {
                                        return v1_1;
                                    }
                                } else {
                                    return "根据微信改版，请至少存在两行标签";
                                }
                            }
                        } else {
                            return "未找到标签输入框";
                        }
                    } else {
                        v7.a = v4_6;
                        v7.b = v1_0;
                        v7.e = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v2_12, 0, 0, v7, 3, 0) != v3_2) {
                            v2_13 = kotlin.Unit.INSTANCE;
                        }
                    }
                }
            } else {
                return "未选择数据";
            }
        } else {
            if (v4_4 == 1) {
                v1_0 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v7.b);
                v4_6 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_4);
            } else {
                if (v4_4 == 2) {
                    v1_0 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v7.b);
                    v4_6 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_4);
                } else {
                    if (v4_4 == 3) {
                        v1_0 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v7.b);
                        v4_6 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil) v7.a);
                        kotlin.ResultKt.throwOnFailure(v2_4);
                    } else {
                        if (v4_4 == 4) {
                            kotlin.ResultKt.throwOnFailure(v2_4);
                        } else {
                            if (v4_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v2_4);
                                return v2_4;
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object c(com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState p19, String p20, String p21, String p22, int p23, kotlin.coroutines.Continuation p24)
    {
        long v3_1;
        if (!(p24 instanceof com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$c)) {
            v3_1 = new com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$c(this, p24);
        } else {
            v3_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$c) p24);
            Object v4_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$c) p24).m;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$c) p24).m = (v4_2 - -2147483648);
            }
        }
        String v9_4;
        String v1_8;
        int v0_11;
        String v15_0;
        String v15_1;
        String v6_2;
        Object v8_1;
        int v11_1;
        String v9_9;
        int v5_1;
        Object v8_3;
        int v16_0;
        int v16_1;
        String v7_2;
        int v11_4;
        Object v10_1;
        String v9_12;
        int v0_1;
        Object v10_3;
        int v11_7;
        Object v10_4;
        long v13_11;
        com.yunke.rpa.uni.UiObject v12_13;
        int v11_8;
        long v13_12;
        com.yunke.rpa.uni.UiObject v12_14;
        String v1_2;
        Object v2_3;
        String v9_1;
        Object v10_9;
        com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil v14_1;
        long v3_2;
        com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil v14_2;
        int v5_13;
        String v9_3;
        Object v10_11;
        Object v2_2 = v3_1.k;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v6_3 = 9;
        String v7_4 = 1;
        switch (v3_1.m) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_2);
                Object v2_1 = new kotlin.jvm.internal.Ref$IntRef();
                v2_1.element = p23;
                int v5_5 = com.yunke.rpa.api.By.a.q(p20).w0(1);
                v3_1.a = this;
                v3_1.b = p19;
                v3_1.c = p20;
                v3_1.d = p21;
                v3_1.e = p22;
                v3_1.f = v2_1;
                v3_1.m = 1;
                int v5_6 = v5_5.l0(30000, v3_1);
                if (v5_6 != v4_1) {
                    v9_1 = p20;
                    v1_2 = v2_1;
                    v2_2 = v5_6;
                    v5_1 = p22;
                    v10_1 = p19;
                    v8_1 = p21;
                    v11_1 = this;
                    v2_3 = ((com.yunke.rpa.uni.UiObject) v2_2);
                    if (v2_3 != null) {
                        v11_4 = v3_1;
                        v3_2 = v8_1;
                        v8_3 = v11_1;
                        v14_1 = v9_1;
                        v15_0 = v10_1;
                        v9_3 = v2_3.p();
                        v10_3 = 0;
                        if (v10_3 >= v9_3) {
                            v16_0 = v7_4;
                            int v0_2 = v8_3;
                            if (v15_0.k() < 9) {
                                String v7_1 = v15_0.j();
                                v11_4.a = v0_2;
                                v11_4.b = v15_0;
                                v11_4.c = v14_1;
                                v11_4.d = v3_2;
                                v11_4.e = v5_1;
                                v11_4.f = v1_2;
                                v11_4.g = 0;
                                v11_4.m = 6;
                                v2_2 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.y(v2_3, v7_1, v11_4);
                                if (v2_2 != v4_1) {
                                    v10_4 = v0_2;
                                    v6_2 = v3_2;
                                    v3_1 = v11_4;
                                    v7_2 = v14_1;
                                    v9_4 = v15_0;
                                    if (!((Boolean) v2_2).booleanValue()) {
                                        int v0_4 = com.yunke.helper.script.Script.a;
                                        com.yunke.util.j.c(v0_4.n(), "当前无法滑动结束");
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_1, "1")) {
                                            if (v9_4.k() != 0) {
                                                v3_1.a = 0;
                                                v3_1.b = 0;
                                                v3_1.c = 0;
                                                v3_1.d = 0;
                                                v3_1.e = 0;
                                                v3_1.f = 0;
                                                v3_1.m = 12;
                                                int v0_6 = v10_4.d(v6_2, v3_1);
                                                if (v0_6 != v4_1) {
                                                    return v0_6;
                                                } else {
                                                }
                                            } else {
                                                com.yunke.util.j.c(v0_4.n(), "---没数据了，一个没选，返回首页然后结束---");
                                                v9_4.s(1);
                                                return 0;
                                            }
                                        } else {
                                            v10_4.f(v9_4, v16_0);
                                            com.yunke.util.j.c(v0_4.n(), "当前选择完了，直接删除");
                                            if (v1_2.element != 0) {
                                                v3_1.a = 0;
                                                v3_1.b = 0;
                                                v3_1.c = 0;
                                                v3_1.d = 0;
                                                v3_1.e = 0;
                                                v3_1.f = 0;
                                                v3_1.m = 9;
                                                v2_2 = com.yunke.helper.script.util.WechatScriptUtil.a.F(v3_1);
                                                if (v2_2 != v4_1) {
                                                    Object v8_5 = v3_1;
                                                    int v5_9 = ((com.yunke.rpa.uni.UiObject) v2_2);
                                                    if (v5_9 == 0) {
                                                        v3_1 = v8_5;
                                                        v0_11 = 0;
                                                        if (v0_11 != 0) {
                                                            v3_1.a = 0;
                                                            v3_1.b = 0;
                                                            v3_1.c = 0;
                                                            v3_1.d = 0;
                                                            v3_1.e = 0;
                                                            v3_1.f = 0;
                                                            v3_1.m = 11;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                                                return "rest";
                                                            } else {
                                                            }
                                                        } else {
                                                            return "找不到发送按钮--";
                                                        }
                                                    } else {
                                                        v8_5.m = 10;
                                                        if (com.yunke.rpa.uni.UiObject.B(v5_9, 0, 0, v8_5, 3, 0) != v4_1) {
                                                            v3_1 = v8_5;
                                                            v0_11 = kotlin.Unit.INSTANCE;
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.rpa.api.By.a.f();
                                            }
                                        }
                                    } else {
                                        v3_1.a = v10_4;
                                        v3_1.b = v9_4;
                                        v3_1.c = v7_2;
                                        v3_1.d = v6_2;
                                        v3_1.e = v5_1;
                                        v3_1.f = v1_2;
                                        v3_1.m = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(2700, v3_1) != v4_1) {
                                            int v11_6 = v3_1;
                                            Object v8_6 = v6_2;
                                            String v6_5 = v9_4;
                                            String v9_6 = v5_1;
                                            int v5_10 = v10_4;
                                            Object v10_6 = v1_2.element;
                                            v11_6.a = 0;
                                            v11_6.b = 0;
                                            v11_6.c = 0;
                                            v11_6.d = 0;
                                            v11_6.e = 0;
                                            v11_6.f = 0;
                                            v11_6.m = 8;
                                            int v0_23 = v5_10.c(v6_5, v7_2, v8_6, v9_6, v10_6, v11_6);
                                            if (v0_23 != v4_1) {
                                                return v0_23;
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                v11_4.a = 0;
                                v11_4.b = 0;
                                v11_4.c = 0;
                                v11_4.d = 0;
                                v11_4.e = 0;
                                v11_4.f = 0;
                                v11_4.g = 0;
                                v11_4.m = 5;
                                int v0_24 = v0_2.d(v3_2, v11_4);
                                if (v0_24 != v4_1) {
                                    return v0_24;
                                } else {
                                }
                            }
                        } else {
                            if (v15_0.k() < v6_3) {
                                com.yunke.rpa.uni.UiObject v12_9 = com.yunke.helper.script.Script.a;
                                long v13_1 = v12_9.n();
                                v16_1 = v7_4;
                                String v7_8 = new StringBuilder();
                                v7_8.append("---index---");
                                v7_8.append(v10_3);
                                com.yunke.util.j.c(v13_1, v7_8.toString());
                                String v6_9 = v2_3.o(v10_3);
                                if (v6_9 == null) {
                                    String v6 = v9_3;
                                    v10_3++;
                                    v7_4 = v16_1;
                                    v6_3 = 9;
                                } else {
                                    String v6_10;
                                    int v0_25;
                                    int v17_1;
                                    String v7_10 = com.yunke.rpa.api.By.a;
                                    long v13_4 = v6_9.N(v7_10.q("CheckBox"));
                                    if ((v13_4 == 0) || ((v13_4.isChecked()) || ((!v13_4.isVisibleToUser()) || (!v6_9.isVisibleToUser())))) {
                                        v0_25 = v8_3;
                                        v6_10 = v9_3;
                                        v17_1 = v10_3;
                                        com.yunke.util.j.c(v12_9.n(), "----当前item没有checkBox--或者被选择过了");
                                    } else {
                                        String v6_11 = v6_9.I(v7_10.q("TextView"));
                                        if (!v6_11.isEmpty()) {
                                            String v6_13 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v6_11));
                                            String v7_15 = String.valueOf(v6_13.getText());
                                            long v13_8 = v12_9.n();
                                            int v0_27 = new StringBuilder();
                                            com.yunke.rpa.uni.UiObject v19_1 = v6_13;
                                            v0_27.append("--list.last().text---");
                                            v0_27.append(v7_15);
                                            com.yunke.util.j.c(v13_8, v0_27.toString());
                                            if ((v7_15.length() > 0) && (!v15_0.o().contains(v7_15))) {
                                                if (v15_0.p() <= 0) {
                                                    int v0_33 = v12_9.n();
                                                    String v6_16 = new StringBuilder();
                                                    v6_16.append("--选择当前好友---");
                                                    v6_16.append(v7_15);
                                                    com.yunke.util.j.c(v0_33, v6_16.toString());
                                                    v11_4.a = v8_3;
                                                    v11_4.b = v15_0;
                                                    v11_4.c = v14_1;
                                                    v11_4.d = v3_2;
                                                    v11_4.e = v5_1;
                                                    v11_4.f = v1_2;
                                                    v11_4.g = v2_3;
                                                    v11_4.h = v7_15;
                                                    v11_4.i = v10_3;
                                                    v11_4.j = v9_3;
                                                    v11_4.m = 3;
                                                    v0_1 = v8_3;
                                                    if (com.yunke.rpa.uni.UiObject.w(v19_1, 0, 0, v11_4, 3, 0) != v4_1) {
                                                        v10_9 = v2_3;
                                                        v13_11 = v3_2;
                                                        v12_13 = v5_1;
                                                        v9_9 = v7_15;
                                                        v3_1 = v11_4;
                                                        v5_13 = v10_3;
                                                        v11_7 = v1_2;
                                                        v1_8 = v9_3;
                                                        v15_0.q((v15_0.k() + 1));
                                                        v15_0.o().add(v9_9);
                                                        v11_7.element = (v11_7.element + 1);
                                                        v3_1.a = v0_1;
                                                        v3_1.b = v15_0;
                                                        v3_1.c = v14_1;
                                                        v3_1.d = v13_11;
                                                        v3_1.e = v12_13;
                                                        v3_1.f = v11_7;
                                                        v3_1.g = v10_9;
                                                        v3_1.h = 0;
                                                        v3_1.i = v5_13;
                                                        v3_1.j = v1_8;
                                                        v3_1.m = 4;
                                                        if (kotlinx.coroutines.DelayKt.delay(500, v3_1) != v4_1) {
                                                            v9_12 = v10_9;
                                                            v10_11 = v11_7;
                                                            v11_8 = v12_13;
                                                            v12_14 = v13_11;
                                                            v13_12 = v14_1;
                                                            v14_2 = v15_0;
                                                            v15_1 = v0_1;
                                                            v2_3 = v9_12;
                                                            v8_3 = v15_1;
                                                            v9_3 = v1_8;
                                                            v1_2 = v10_11;
                                                            v15_0 = v14_2;
                                                            v10_3 = v5_13;
                                                            v5_1 = v11_8;
                                                            v14_1 = v13_12;
                                                            v11_4 = v3_1;
                                                            v3_2 = v12_14;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    v15_0.t((v15_0.p() - 1));
                                                    v15_0.o().add(v7_15);
                                                }
                                            }
                                        }
                                        v0_25 = v8_3;
                                        v6_10 = v9_3;
                                        v17_1 = v10_3;
                                    }
                                    v8_3 = v0_25;
                                    v9_3 = v6_10;
                                    v10_3 = v17_1;
                                }
                            } else {
                                v11_4.a = 0;
                                v11_4.b = 0;
                                v11_4.c = 0;
                                v11_4.d = 0;
                                v11_4.e = 0;
                                v11_4.f = 0;
                                v11_4.g = 0;
                                v11_4.m = 2;
                                String v1_10 = v8_3.d(v3_2, v11_4);
                                if (v1_10 != v4_1) {
                                    return v1_10;
                                } else {
                                }
                            }
                        }
                    } else {
                        return "暂未找到好友列表";
                    }
                } else {
                }
            case 1:
                v1_2 = ((kotlin.jvm.internal.Ref$IntRef) v3_1.f);
                v5_1 = ((String) v3_1.e);
                v8_1 = ((String) v3_1.d);
                v9_1 = ((String) v3_1.c);
                v10_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v3_1.b);
                v11_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v2_2);
                return v2_2;
            case 3:
                v1_8 = v3_1.j;
                v5_13 = v3_1.i;
                v9_9 = ((String) v3_1.h);
                v10_9 = ((com.yunke.rpa.uni.UiObject) v3_1.g);
                v11_7 = ((kotlin.jvm.internal.Ref$IntRef) v3_1.f);
                v12_13 = ((String) v3_1.e);
                v13_11 = ((String) v3_1.d);
                v14_1 = ((String) v3_1.c);
                v15_0 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v3_1.b);
                Object v8_11 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v16_1 = 1;
                v0_1 = v8_11;
                break;
            case 4:
                v1_8 = v3_1.j;
                v5_13 = v3_1.i;
                v9_12 = ((com.yunke.rpa.uni.UiObject) v3_1.g);
                v10_11 = ((kotlin.jvm.internal.Ref$IntRef) v3_1.f);
                v11_8 = ((String) v3_1.e);
                v12_14 = ((String) v3_1.d);
                v13_12 = ((String) v3_1.c);
                v14_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v3_1.b);
                v15_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v16_1 = 1;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v2_2);
                return v2_2;
            case 6:
                v1_2 = ((kotlin.jvm.internal.Ref$IntRef) v3_1.f);
                v5_1 = ((String) v3_1.e);
                String v9_11 = ((String) v3_1.d);
                Object v10_12 = ((String) v3_1.c);
                int v11_10 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v3_1.b);
                com.yunke.rpa.uni.UiObject v12_17 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v16_0 = 1;
                v6_2 = v9_11;
                v7_2 = v10_12;
                v9_4 = v11_10;
                v10_4 = v12_17;
                break;
            case 7:
                v1_2 = ((kotlin.jvm.internal.Ref$IntRef) v3_1.f);
                v5_1 = ((String) v3_1.e);
                v6_2 = ((String) v3_1.d);
                v7_2 = ((String) v3_1.c);
                v9_4 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState) v3_1.b);
                v10_4 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v2_2);
                return v2_2;
            case 9:
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v2_2);
                return "rest";
            case 12:
                kotlin.ResultKt.throwOnFailure(v2_2);
                return v2_2;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v4_1;
    }

    public final Object d(String p19, kotlin.coroutines.Continuation p20)
    {
        int v1_1;
        if (!(p20 instanceof com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$d)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$d(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$d) p20);
            com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil v2_2 = ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$d) p20).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$d) p20).f = (v2_2 - -2147483648);
            }
        }
        Object v12_1;
        String v4_3;
        Object v0_12;
        int v11_3;
        int v14;
        Object v0_14;
        String v4_5;
        int v1_2;
        int v11_4;
        Object v12_4;
        int v11_0;
        Object v0_2;
        Object v0_1 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v4_3 = 0;
                v11_4 = 3;
                v0_14 = p19;
                if (v4_3 >= v11_4) {
                    if (android.text.TextUtils.isEmpty(v0_14)) {
                        Object v0_25 = com.yunke.rpa.api.By.a.R0("发送").m("Button");
                        v1_1.a = 0;
                        v1_1.f = 8;
                        v0_1 = v0_25.l0(2000, v1_1);
                        if (v0_1 != v3_0) {
                            String v7_0 = v1_1;
                            String v4_1 = ((com.yunke.rpa.uni.UiObject) v0_1);
                            if (v4_1 == null) {
                                v0_2 = 0;
                            } else {
                                v7_0.f = 9;
                                if (com.yunke.rpa.uni.UiObject.B(v4_1, 0, 0, v7_0, 3, 0) != v3_0) {
                                    v0_2 = kotlin.Unit.INSTANCE;
                                } else {
                                    return v3_0;
                                }
                            }
                        } else {
                            return v3_0;
                        }
                    } else {
                        String v4_9 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                        v1_1.a = v0_14;
                        v1_1.f = 6;
                        String v4_11 = v4_9.l0(3000, v1_1);
                        if (v4_11 != v3_0) {
                            v4_5 = v0_14;
                            v0_1 = v4_11;
                            Object v0_22 = ((com.yunke.rpa.uni.UiObject) v0_1);
                            if (v0_22 == null) {
                            } else {
                                v1_1.a = 0;
                                v1_1.f = 7;
                                if (v0_22.N0(v4_5, v1_1) != v3_0) {
                                } else {
                                    return v3_0;
                                }
                            }
                        } else {
                            return v3_0;
                        }
                    }
                } else {
                    v1_1.a = v0_14;
                    v1_1.b = v11_4;
                    v1_1.c = v4_3;
                    v1_1.f = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                        v12_1 = v0_14;
                        Object v0_9 = com.yunke.rpa.api.By.a.q("android.widget.EditText").n0("发消息").w0(1);
                        v1_1.a = v12_1;
                        v1_1.b = v11_4;
                        v1_1.c = v4_3;
                        v1_1.f = 2;
                        v0_1 = v0_9.l0(1000, v1_1);
                        if (v0_1 != v3_0) {
                            if (v0_1 == null) {
                                v1_1.a = v12_1;
                                v1_1.b = v11_4;
                                v1_1.c = v4_3;
                                v1_1.f = 4;
                                v0_1 = com.yunke.helper.script.util.WechatScriptUtil.a.F(v1_1);
                                if (v0_1 != v3_0) {
                                    v14 = v1_1;
                                    v1_2 = v11_4;
                                    v11_0 = v12_1;
                                    Object v0_11 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                    if (v0_11 == null) {
                                        v0_12 = 0;
                                        if (v0_12 != null) {
                                            v0_14 = v11_0;
                                            v11_4 = v1_2;
                                            v1_1 = v14;
                                            v4_3++;
                                        } else {
                                            return "找不到发送按钮";
                                        }
                                    } else {
                                        v14.a = v11_0;
                                        v14.b = v1_2;
                                        v14.c = v4_3;
                                        v14.f = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v0_11, 0, 0, v14, 3, 0) != v3_0) {
                                            v12_4 = v11_0;
                                            v11_3 = v1_2;
                                            v1_1 = v14;
                                            v0_12 = kotlin.Unit.INSTANCE;
                                            v14 = v1_1;
                                            v1_2 = v11_3;
                                            v11_0 = v12_4;
                                        } else {
                                            return v3_0;
                                        }
                                    }
                                } else {
                                    return v3_0;
                                }
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---到弹窗界面了----不去点击发送了--准备下一步");
                                v1_1.a = v12_1;
                                v1_1.b = v11_4;
                                v1_1.c = v4_3;
                                v1_1.f = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                    v0_14 = v12_1;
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
            case 1:
                v4_3 = v1_1.c;
                v11_4 = v1_1.b;
                v12_1 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v4_3 = v1_1.c;
                v11_4 = v1_1.b;
                v12_1 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v4_3 = v1_1.c;
                v11_4 = v1_1.b;
                v12_1 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v4_3 = v1_1.c;
                v11_4 = v1_1.b;
                v12_1 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                v4_3 = v1_1.c;
                v11_3 = v1_1.b;
                v12_4 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                v4_5 = ((String) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v0_2 != null) {
            return 0;
        } else {
            return "找不到弹窗发送按钮";
        }
    }

    public final com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState e(com.yunke.helper.script.entity.WechatSendFileEntity p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "entity");
        com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState v1_0 = new com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState(0, 0, 0, 0, 0, 0, 0, 127, 0);
        v1_0.s(0);
        v1_0.q(0);
        v1_0.o().clear();
        v1_0.n().clear();
        v1_0.r("");
        v1_0.t(p12.getStartIndex());
        if (kotlin.jvm.internal.Intrinsics.areEqual(p12.getLabelSelector(), "1")) {
            v1_0.n().addAll(kotlin.text.StringsKt.split$default(p12.getLabels(), new String[] {","}), 0, 0, 6, 0));
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(p12.getLabelSelector(), "2")) {
            java.util.ArrayList v0_8 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
            String v2_18 = com.yunke.helper.script.Script.a.n();
            java.util.List v4_9 = new StringBuilder();
            v4_9.append("----哈哈哈哈---json---");
            v4_9.append(v0_8);
            com.yunke.util.j.c(v2_18, v4_9.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "json");
            if (v0_8.length() > 0) {
                java.util.List v12_6 = kotlin.text.StringsKt.split$default(p12.getLabels(), new String[] {","}), 0, 0, 6, 0);
                java.util.ArrayList v0_10 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$createState$1().getType()));
                if (v0_10 != null) {
                    String v2_24 = new java.util.ArrayList();
                    java.util.ArrayList v0_11 = v0_10.iterator();
                    while (v0_11.hasNext()) {
                        String v3_5 = v0_11.next();
                        if (v12_6.contains(((com.yunke.helper.task.data.LabelEntity) v3_5).getLabelName())) {
                            v2_24.add(v3_5);
                        }
                    }
                    java.util.List v12_1 = new java.util.ArrayList();
                    java.util.ArrayList v0_1 = v2_24.iterator();
                    while (v0_1.hasNext()) {
                        String v2_8 = ((com.yunke.helper.task.data.LabelEntity) v0_1.next()).getLabelFriends();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "it.labelFriends");
                        kotlin.collections.CollectionsKt.addAll(v12_1, v2_8);
                    }
                    java.util.ArrayList v0_3 = new java.util.ArrayList();
                    java.util.List v12_2 = v12_1.iterator();
                    while (v12_2.hasNext()) {
                        String v2_5 = v12_2.next();
                        if (!v1_0.o().contains(((String) v2_5))) {
                            v0_3.add(v2_5);
                        }
                    }
                    java.util.List v12_4 = com.yunke.helper.script.Script.a.n();
                    String v2_3 = new StringBuilder();
                    v2_3.append("----哈哈哈哈---");
                    v2_3.append(v0_3);
                    com.yunke.util.j.c(v12_4, v2_3.toString());
                    v1_0.o().addAll(v0_3);
                }
            }
        }
        return v1_0;
    }

    public final String f(com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        if ((p3 != null) || (p2.l().length() == 0)) {
            String v3_2 = ((String) p2.n().removeFirstOrNull());
            if (v3_2 == null) {
                v3_2 = "";
            }
            p2.r(v3_2);
        }
        return p2.l();
    }

    public final void g(com.yunke.helper.script.wechat.WechatFriendSelectorChooseNineUtil$FriendSelectorState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        p2.q(0);
        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(p2.j());
        return;
    }
}
