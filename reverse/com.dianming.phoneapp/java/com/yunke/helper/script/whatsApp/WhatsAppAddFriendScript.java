package com.yunke.helper.script.whatsApp;
public final class WhatsAppAddFriendScript {
    public static final com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript a;
    public static final int b;

    static WhatsAppAddFriendScript()
    {
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript.a = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript();
        return;
    }

    private WhatsAppAddFriendScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript p0, com.yunke.common.net.entity.AddFriendItemEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.d(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript p0, com.yunke.common.net.entity.AddFriendItemEntity p1, String p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.n(p1, p2, p3, p4);
    }

    private final Object d(com.yunke.common.net.entity.AddFriendItemEntity p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$b v0_2;
        if (!(p8 instanceof com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$b)) {
            v0_2 = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$b(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$b) p8);
            Object v1_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$b) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$b) p8).d = (v1_2 - -2147483648);
            }
        }
        Object v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v8_1);
                v0_2.a = p7;
                v0_2.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                    v0_2.a = p7;
                    v0_2.d = 2;
                    v8_1 = com.yunke.helper.script.util.WhatsAppUtil.a.T(0, v0_2);
                    if (v8_1 != v1_1) {
                        if (((Boolean) v8_1).booleanValue()) {
                            v0_2.a = p7;
                            v0_2.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索好友发消息");
                                v0_2.a = p7;
                                v0_2.d = 4;
                                v8_1 = com.yunke.helper.script.util.WhatsAppUtil.a.a(v0_2);
                                if (v8_1 != v1_1) {
                                    if (!((Boolean) v8_1).booleanValue()) {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---点击首页搜索按钮失败");
                                        return "点击首页搜索按钮失败";
                                    } else {
                                        String v2_6 = p7.getFriendKey();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "entity.friendKey");
                                        String v4_3 = p7.getRemark();
                                        String v5 = "";
                                        if (v4_3 == null) {
                                            v4_3 = "";
                                        }
                                        int v7_15 = p7.getMobileCountryCode();
                                        if (v7_15 != 0) {
                                            v5 = v7_15;
                                        }
                                        v0_2.a = 0;
                                        v0_2.d = 5;
                                        v8_1 = com.yunke.helper.script.util.WhatsAppUtil.a.W(v2_6, v4_3, v5, v0_2);
                                        if (v8_1 != v1_1) {
                                            if (((String) v8_1) == null) {
                                                v0_2.d = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                                                    return 0;
                                                } else {
                                                }
                                            } else {
                                                return "搜索好友失败";
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            return "返回首页失败";
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                p7 = ((com.yunke.common.net.entity.AddFriendItemEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 2:
                p7 = ((com.yunke.common.net.entity.AddFriendItemEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 3:
                p7 = ((com.yunke.common.net.entity.AddFriendItemEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 4:
                p7 = ((com.yunke.common.net.entity.AddFriendItemEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v8_1);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    private final Object n(com.yunke.common.net.entity.AddFriendItemEntity p5, String p6, String p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v0_3;
        if (!(p8 instanceof com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$k)) {
            v0_3 = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$k(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$k) p8);
            Object v1_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$k) p8).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$k) p8).g = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v0_2;
        Object v8_1 = v0_3.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.g;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_3.a = this;
            v0_3.b = p5;
            v0_3.c = p6;
            v0_3.d = p7;
            v0_3.g = 1;
            if (this.m(p5, p6, p7, v0_3) != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p7 = ((String) v0_3.d);
                p6 = ((String) v0_3.c);
                p5 = ((com.yunke.common.net.entity.AddFriendItemEntity) v0_3.b);
                v0_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        v0_2.i(p5, p6, p7);
        return p7;
    }

    public final Object c(java.util.List p18, kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v2_0;
        String v1_1;
        if (!(p19 instanceof com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$a)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$a(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$a) p19);
            com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v2_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$a) p19).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$a) p19).f = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        kotlin.Unit v0_14;
        boolean v4_0;
        String v6_1;
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v11_0;
        kotlin.Unit v0_1 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v4_2 = v1_1.f;
        String v6_7 = 0;
        if (!v4_2) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            if (!p18.isEmpty()) {
                v0_14 = p18;
                v11_0 = v2_0;
                boolean v4_13 = ((com.yunke.common.net.entity.AddFriendItemEntity) v0_14.remove(v6_7));
                String v12_7 = com.yunke.helper.script.Script.a;
                String v13_1 = v12_7.n();
                String v14_1 = com.yunke.util.GsonUtils.a.d(v4_13);
                StringBuilder v15_1 = new StringBuilder();
                v15_1.append("当前要添加的----");
                v15_1.append(v14_1);
                com.yunke.util.j.c(v13_1, v15_1.toString());
                if (!android.text.TextUtils.isEmpty(v4_13.getMobileCountryCode())) {
                    v1_1.a = v11_0;
                    v1_1.b = v0_14;
                    v1_1.c = v4_13;
                    v1_1.f = 2;
                    String v6_0 = v11_0.e(v1_1);
                    if (v6_0 != v3_0) {
                        v4_0 = v0_14;
                        v0_1 = v6_0;
                        v6_1 = v4_13;
                        if (!((Boolean) v0_1).booleanValue()) {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----首页点击添加失败---");
                            v1_1.a = v11_0;
                            v1_1.b = v4_0;
                            v1_1.c = 0;
                            v1_1.f = 4;
                            v6_7 = 0;
                            if (com.yunke.helper.script.util.WhatsAppUtil.a.T(0, v1_1) == v3_0) {
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在编辑好友信息，请勿操作");
                            v1_1.a = v11_0;
                            v1_1.b = v4_0;
                            v1_1.c = 0;
                            v1_1.f = 3;
                            v0_1 = v11_0.g(v6_1, v1_1);
                            if (v0_1 != v3_0) {
                                kotlin.Unit v0_8 = ((String) v0_1);
                                String v6_4 = com.yunke.helper.script.Script.a.n();
                                String v12_2 = new StringBuilder();
                                v12_2.append("----当前加好友最终状态---");
                                v12_2.append(v0_8);
                                com.yunke.util.j.c(v6_4, v12_2.toString());
                            }
                        }
                    }
                } else {
                    com.yunke.util.j.c(v12_7.n(), "当前区号异常，直接下一个");
                    v1_1.a = v11_0;
                    v1_1.b = v0_14;
                    v1_1.f = 1;
                    if (v11_0.n(v4_13, "1", "手机号区号异常", v1_1) != v3_0) {
                        v4_0 = v0_14;
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v4_2 == 1) {
                v4_0 = ((java.util.List) v1_1.b);
                v11_0 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                if (v4_2 == 2) {
                    boolean v4_5 = ((com.yunke.common.net.entity.AddFriendItemEntity) v1_1.c);
                    com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v11_3 = ((java.util.List) v1_1.b);
                    String v12_6 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v6_1 = v4_5;
                    v4_0 = v11_3;
                    v11_0 = v12_6;
                } else {
                    if (v4_2 == 3) {
                        v4_0 = ((java.util.List) v1_1.b);
                        v11_0 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_1);
                    } else {
                        if (v4_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v4_0 = ((java.util.List) v1_1.b);
                            v11_0 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_1);
                            v0_14 = v4_0;
                            if ((!v0_14.isEmpty()) && (com.yunke.helper.script.Script.a.v())) {
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    }
                }
            }
        }
        return v3_0;
    }

    public final Object e(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$c)) {
            v0_3 = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$c(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$c) p13);
            com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$c) p13).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$c) p13).c = (v1_4 - -2147483648);
            }
        }
        Boolean v13_3;
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$c v4 = v0_3;
        Boolean v13_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            v4.c = 1;
            v13_1 = com.yunke.helper.script.util.WhatsAppUtil.a.o(v4);
            if (v13_1 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_3 = ((com.yunke.rpa.uni.UiObject) v13_1);
                if (v1_3 == null) {
                    v13_3 = 0;
                    if (v13_3 != null) {
                        v4.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                            v4.c = 4;
                            v13_1 = com.yunke.helper.script.util.WhatsAppUtil.a.p(v4);
                            if (v13_1 != v0_1) {
                                com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                if (v1_7 == null) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                } else {
                                    v4.c = 5;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) == v0_1) {
                                        return v0_1;
                                    }
                                }
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v4, 2, 0) != v0_1) {
                        v13_3 = kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v13_1);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_1);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object f(String p18, String p19, String p20, kotlin.coroutines.Continuation p21)
    {
        String v1_1;
        if (!(p21 instanceof com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$d)) {
            v1_1 = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$d(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$d) p21);
            com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v2_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$d) p21).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$d) p21).f = (v2_2 - -2147483648);
            }
        }
        int v7_1 = v1_1;
        String v3_10;
        int v6_4;
        String v13;
        String v3_5;
        String v3_1;
        int v5_7;
        int v9_0;
        String v4_5;
        String v4_0;
        String v3_2;
        String v3_8;
        String v15;
        String v0_1;
        String v4_6;
        String v0_2 = v7_1.d;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_2);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----editFriendInfo---1111");
                v0_1 = p18;
                v7_1.a = p18;
                v3_1 = p19;
                v7_1.b = p19;
                v4_0 = p20;
                v7_1.c = p20;
                v7_1.f = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v7_1) != v1_2) {
                    int v5_3 = com.yunke.rpa.api.By.a.R0(com.yunke.helper.script.util.WhatsAppUtil.a.y()).m("TextView");
                    v7_1.a = v0_1;
                    v7_1.b = v3_1;
                    v7_1.c = v4_0;
                    v7_1.f = 2;
                    int v5_4 = v5_3.l0(1000, v7_1);
                    if (v5_4 != v1_2) {
                        v15 = v3_1;
                        v9_0 = v4_0;
                        v3_2 = v0_1;
                        v0_2 = v5_4;
                        String v0_3 = ((com.yunke.rpa.uni.UiObject) v0_2);
                        if (v0_3 == null) {
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----editFriendInfo---2222");
                            v7_1.a = v3_2;
                            v7_1.b = v15;
                            v7_1.c = v9_0;
                            v7_1.f = 3;
                            v6_4 = v7_1;
                            if (com.yunke.rpa.uni.UiObject.B(v0_3, 0, 0, v6_4, 2, 0) != v1_2) {
                                v5_7 = v3_2;
                                v3_5 = v9_0;
                                v4_5 = v15;
                                v6_4.a = v5_7;
                                v6_4.b = v4_5;
                                v6_4.c = v3_5;
                                v6_4.f = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v6_4) != v1_2) {
                                    String v0_9 = com.yunke.rpa.api.By.a.q("EditText").n0(com.yunke.helper.script.util.WhatsAppUtil.a.k());
                                    v6_4.a = v5_7;
                                    v6_4.b = v4_5;
                                    v6_4.c = v3_5;
                                    v6_4.f = 5;
                                    v0_2 = v0_9.l0(1000, v6_4);
                                    if (v0_2 != v1_2) {
                                        String v12_0 = v3_5;
                                        v13 = v5_7;
                                        String v3_7 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                        if (v3_7 == null) {
                                            v3_8 = v12_0;
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----editFriendInfo---3333");
                                            v6_4.a = v13;
                                            v6_4.b = v3_8;
                                            v6_4.c = 0;
                                            v6_4.f = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6_4) != v1_2) {
                                                v6_4.a = v13;
                                                v6_4.b = 0;
                                                v6_4.f = 8;
                                                v0_2 = com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript.a.k(v3_8, v6_4);
                                                if (v0_2 != v1_2) {
                                                    v3_10 = v13;
                                                    if (!((Boolean) v0_2).booleanValue()) {
                                                    } else {
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----editFriendInfo---4444");
                                                        v6_4.a = v3_10;
                                                        v6_4.f = 9;
                                                        if (kotlinx.coroutines.DelayKt.delay(800, v6_4) != v1_2) {
                                                            String v0_24 = com.yunke.rpa.api.By.a.q("EditText").n0(com.yunke.helper.script.util.WhatsAppUtil.a.C());
                                                            v6_4.a = v3_10;
                                                            v6_4.f = 10;
                                                            v0_2 = v0_24.l0(3000, v6_4);
                                                            if (v0_2 != v1_2) {
                                                                String v4_16 = v3_10;
                                                                String v3_13 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                                if (v3_13 == null) {
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "没找到手机号输入框");
                                                                } else {
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----editFriendInfo---5555");
                                                                    v6_4.a = 0;
                                                                    v6_4.f = 11;
                                                                    if (com.yunke.rpa.uni.UiObject.P0(v3_13, v4_16, 0, 0, v6_4, 4, 0) != v1_2) {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            } else {
                                                return v1_2;
                                            }
                                        } else {
                                            v6_4.a = v13;
                                            v6_4.b = v12_0;
                                            v6_4.c = 0;
                                            v6_4.f = 6;
                                            int v7_6 = v6_4;
                                            v6_4 = v7_6;
                                            if (com.yunke.rpa.uni.UiObject.P0(v3_7, v4_5, 0, 0, v7_6, 4, 0) != v1_2) {
                                                v3_8 = v12_0;
                                                v4_6 = v13;
                                                v13 = v4_6;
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
                String v3_25 = ((String) v7_1.c);
                String v4_27 = ((String) v7_1.b);
                int v5_17 = ((String) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v4_0 = v3_25;
                v3_1 = v4_27;
                v0_1 = v5_17;
                break;
            case 2:
                String v3_23 = ((String) v7_1.c);
                String v4_25 = ((String) v7_1.b);
                int v5_15 = ((String) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v9_0 = v3_23;
                v15 = v4_25;
                v3_2 = v5_15;
                break;
            case 3:
                v3_5 = ((String) v7_1.c);
                v4_5 = ((String) v7_1.b);
                v5_7 = ((String) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v6_4 = v7_1;
                break;
            case 4:
                v3_5 = ((String) v7_1.c);
                v4_5 = ((String) v7_1.b);
                v5_7 = ((String) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v6_4 = v7_1;
                break;
            case 5:
                v3_5 = ((String) v7_1.c);
                v4_5 = ((String) v7_1.b);
                v5_7 = ((String) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v6_4 = v7_1;
                break;
            case 6:
                v3_8 = ((String) v7_1.b);
                v4_6 = ((String) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v6_4 = v7_1;
                break;
            case 7:
                v3_8 = ((String) v7_1.b);
                String v4_18 = ((String) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13 = v4_18;
                v6_4 = v7_1;
                break;
            case 8:
                v3_10 = ((String) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v6_4 = v7_1;
                break;
            case 9:
                v3_10 = ((String) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v6_4 = v7_1;
                break;
            case 10:
                v3_10 = ((String) v7_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v6_4 = v7_1;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_2);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object g(com.yunke.common.net.entity.AddFriendItemEntity p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$e)) {
            v0_3 = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$e(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$e) p15);
            String v1_26 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$e) p15).g;
            if ((v1_26 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$e) p15).g = (v1_26 - -2147483648);
            }
        }
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$e v4 = v0_3;
        Object v14_15;
        String v1_15;
        String v3_1;
        String v1_22;
        String v2_7;
        String v1_2;
        String v1_6;
        String v1_13;
        String v2_8;
        Object v14_2;
        String v1_16;
        String v2_9;
        String v10_1;
        Object v14_13;
        java.util.Iterator v15_22;
        java.util.Iterator v15_2 = v4.e;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_2);
                java.util.Iterator v15_1 = p14.getFriendKey();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_1, "entity.friendKey");
                String v1_5 = p14.getAddRemark();
                if (v1_5 == null) {
                    v1_5 = "";
                }
                String v10_0 = p14.getMobileCountryCode();
                if (v10_0 == null) {
                    v10_0 = "";
                }
                v4.a = this;
                v4.b = p14;
                v4.g = 1;
                v15_2 = this.f(v15_1, v1_5, v10_0, v4);
                if (v15_2 != v0_1) {
                    v1_2 = this;
                    if (((Boolean) v15_2).booleanValue()) {
                        v4.a = v1_2;
                        v4.b = p14;
                        v4.g = 3;
                        v15_2 = v1_2.h(v4);
                        if (v15_2 != v0_1) {
                            v10_1 = v1_2;
                            v1_6 = p14;
                            v14_2 = ((Number) v15_2).intValue();
                            if (v14_2 > null) {
                                v4.a = v10_1;
                                v4.b = v1_6;
                                v4.g = 10;
                                v15_2 = v10_1.j(v4);
                                if (v15_2 != v0_1) {
                                    v2_8 = v1_6;
                                    v3_1 = v10_1;
                                    java.util.Iterator v15_17 = ((String) v15_2);
                                    if (v15_17 == null) {
                                        v14_13 = v2_8.getPicOrVideoCount();
                                        v1_13 = v2_8.getAddMessage();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_13, "addMessages");
                                        if ((v1_13.isEmpty()) && (v14_13 <= null)) {
                                            v4.a = 0;
                                            v4.b = 0;
                                            v4.c = 0;
                                            v4.g = 19;
                                            Object v14_18 = v3_1.n(v2_8, "4", "", v4);
                                            if (v14_18 != v0_1) {
                                                return v14_18;
                                            } else {
                                            }
                                        } else {
                                            v4.a = v3_1;
                                            v4.b = v2_8;
                                            v4.c = v1_13;
                                            v4.d = v14_13;
                                            v4.g = 12;
                                            v15_2 = v3_1.d(v2_8, v4);
                                            if (v15_2 != v0_1) {
                                                java.util.Iterator v15_21 = ((String) v15_2);
                                                if (v15_21 == null) {
                                                    if (v1_13 == null) {
                                                        if (v14_13 <= null) {
                                                        } else {
                                                            v4.a = v3_1;
                                                            v4.b = v2_8;
                                                            v4.c = 0;
                                                            v4.d = v14_13;
                                                            v4.g = 16;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                                v1_15 = v2_8;
                                                                v2_9 = v3_1;
                                                                v4.a = v2_9;
                                                                v4.b = v1_15;
                                                                v4.g = 17;
                                                                v15_2 = com.yunke.helper.script.util.WhatsAppUtil.a.Y(v14_13, v4);
                                                                if (v15_2 != v0_1) {
                                                                    v14_15 = v1_15;
                                                                    v1_16 = v2_9;
                                                                    java.util.Iterator v15_26 = ((String) v15_2);
                                                                    if (v15_26 == null) {
                                                                        v2_8 = v14_15;
                                                                        v3_1 = v1_16;
                                                                    } else {
                                                                        v4.a = 0;
                                                                        v4.b = 0;
                                                                        v4.g = 18;
                                                                        Object v14_19 = com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript.a.n(v14_15, "1", v15_26, v4);
                                                                        if (v14_19 != v0_1) {
                                                                            return v14_19;
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                        v15_22 = v1_13.iterator();
                                                        if (!v15_22.hasNext()) {
                                                        } else {
                                                            String v1_20 = ((String) v15_22.next());
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_20, "message");
                                                            v4.a = v3_1;
                                                            v4.b = v2_8;
                                                            v4.c = v15_22;
                                                            v4.d = v14_13;
                                                            v4.g = 14;
                                                            String v1_21 = com.yunke.helper.script.util.WhatsAppUtil.a.X(v1_20, v4);
                                                            if (v1_21 != v0_1) {
                                                                v1_22 = v15_22;
                                                                v15_2 = v1_21;
                                                                java.util.Iterator v15_27 = ((String) v15_2);
                                                                if (v15_27 == null) {
                                                                    v15_22 = v1_22;
                                                                } else {
                                                                    v4.a = v3_1;
                                                                    v4.b = v2_8;
                                                                    v4.c = v1_22;
                                                                    v4.d = v14_13;
                                                                    v4.g = 15;
                                                                    if (com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript.a.n(v2_8, "1", v15_27, v4) != v0_1) {
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    v4.a = 0;
                                                    v4.b = 0;
                                                    v4.c = 0;
                                                    v4.g = 13;
                                                    Object v14_21 = com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript.a.n(v2_8, "1", v15_21, v4);
                                                    if (v14_21 != v0_1) {
                                                        return v14_21;
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        v4.a = 0;
                                        v4.b = 0;
                                        v4.g = 11;
                                        Object v14_23 = com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript.a.n(v2_8, "1", v15_17, v4);
                                        if (v14_23 != v0_1) {
                                            return v14_23;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                v4.a = v10_1;
                                v4.b = p14;
                                v4.d = v14_2;
                                v4.g = 4;
                                if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_1) {
                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    v4.a = v10_1;
                                    v4.b = v1_6;
                                    v4.d = v14_2;
                                    v4.g = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_1) {
                                        java.util.Iterator v15_13 = v1_6;
                                        String v1_11 = com.yunke.rpa.api.By.a.R0(com.yunke.helper.script.util.WhatsAppUtil.a.j()).m("Button").P(-1);
                                        if (v1_11 == null) {
                                            v1_6 = v15_13;
                                            if (v14_2 == -2) {
                                                v4.a = 0;
                                                v4.b = 0;
                                                v4.g = 9;
                                                Object v14_5 = v10_1.n(v1_6, "2", "该手机号已经是好友", v4);
                                                if (v14_5 != v0_1) {
                                                    return v14_5;
                                                } else {
                                                }
                                            } else {
                                                if (v14_2 == -1) {
                                                    v4.a = 0;
                                                    v4.b = 0;
                                                    v4.g = 8;
                                                    Object v14_8 = v10_1.n(v1_6, "1", "该好友没有注册WhatsApp", v4);
                                                    if (v14_8 != v0_1) {
                                                        return v14_8;
                                                    } else {
                                                    }
                                                } else {
                                                    if (v14_2 == null) {
                                                        v4.a = 0;
                                                        v4.b = 0;
                                                        v4.g = 7;
                                                        Object v14_11 = v10_1.n(v1_6, "1", "手机号输入失败", v4);
                                                        if (v14_11 != v0_1) {
                                                            return v14_11;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                }
                                            }
                                        } else {
                                            v4.a = v10_1;
                                            v4.b = v15_13;
                                            v4.d = v14_2;
                                            v4.g = 6;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_11, 0, 0, v4, 2, 0) != v0_1) {
                                                v1_6 = v15_13;
                                                v2_7 = v10_1;
                                                v10_1 = v2_7;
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
                        v4.a = 0;
                        v4.b = 0;
                        v4.g = 2;
                        Object v14_24 = v1_2.n(p14, "1", "搜索框手机号输入失败", v4);
                        if (v14_24 != v0_1) {
                            return v14_24;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                p14 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4.b);
                v1_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return v15_2;
            case 3:
                p14 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4.b);
                v1_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 4:
                v14_2 = v4.d;
                v1_6 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4.b);
                v10_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 5:
                v14_2 = v4.d;
                v1_6 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4.b);
                String v2_18 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                v10_1 = v2_18;
                break;
            case 6:
                v14_2 = v4.d;
                v1_6 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4.b);
                v2_7 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return v15_2;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return v15_2;
            case 9:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return v15_2;
            case 10:
                Object v14_28 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4.b);
                String v1_31 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                v2_8 = v14_28;
                v3_1 = v1_31;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return v15_2;
            case 12:
                v14_13 = v4.d;
                v1_13 = ((java.util.List) v4.c);
                v2_8 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4.b);
                v3_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return v15_2;
            case 14:
                v14_13 = v4.d;
                v1_22 = ((java.util.Iterator) v4.c);
                v2_8 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4.b);
                v3_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 15:
                v14_13 = v4.d;
                v1_22 = ((java.util.Iterator) v4.c);
                v2_8 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4.b);
                v3_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 16:
                v14_13 = v4.d;
                v1_15 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4.b);
                v2_9 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 17:
                v14_15 = ((com.yunke.common.net.entity.AddFriendItemEntity) v4.b);
                v1_16 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return v15_2;
            case 19:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return v15_2;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object h(kotlin.coroutines.Continuation p17)
    {
        String v1_1;
        if (!(p17 instanceof com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$f)) {
            v1_1 = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$f(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$f) p17);
            com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v2_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$f) p17).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$f) p17).e = (v2_2 - -2147483648);
            }
        }
        StringBuilder v4_2;
        int v7;
        Object v0_5 = v1_1.c;
        String v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v4_0 = v1_1.e;
        int v6 = 1;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_5);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getPhoneStatus--");
            v7 = 3;
            v4_2 = 0;
        } else {
            if (v4_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v4_2 = v1_1.b;
                v7 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_5);
                v4_2++;
            }
        }
        if (v4_2 >= v7) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "准备获取屏幕上的TextView");
            Object v0_19 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("TextView").w0(v6), 0, v6, 0);
            if ((v0_19 != null) && (!v0_19.isEmpty())) {
                Object v0_20 = v0_19.iterator();
                while (v0_20.hasNext()) {
                    String v1_11 = ((com.yunke.rpa.uni.UiObject) v0_20.next());
                    if (v1_11.Q0().length() > 0) {
                        String v3_8 = com.yunke.helper.script.Script.a.n();
                        String v1_12 = v1_11.Q0();
                        StringBuilder v4_5 = new StringBuilder();
                        v4_5.append("---uiobject--");
                        v4_5.append(v1_12);
                        com.yunke.util.j.c(v3_8, v4_5.toString());
                    }
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
        } else {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getPhoneStatus--11111");
            long v8_4 = com.yunke.rpa.api.By.a;
            com.yunke.helper.script.util.WhatsAppUtil v10 = com.yunke.helper.script.util.WhatsAppUtil.a;
            com.yunke.rpa.uni.UiObject v9_1 = v8_4.q("TextView").r0(v10.P()).P(-1);
            com.yunke.rpa.uni.UiObject v13_2 = v8_4.q("TextView").r0(v10.G()).P(-1);
            com.yunke.rpa.uni.UiObject v14_3 = v8_4.q("TextView").o0(v10.H()).P(-1);
            String v5_2 = v8_4.q("TextView").r0(v10.b()).P(-1);
            Object v0_3 = v8_4.q("TextView").o0(v10.q()).P(-1);
            if ((v13_2 == null) && (v14_3 == null)) {
                if (v5_2 == null) {
                    if ((v9_1 == null) && (v0_3 == null)) {
                        v1_1.a = v7;
                        v1_1.b = v4_2;
                        v1_1.e = 1;
                        if (kotlinx.coroutines.DelayKt.delay(3000, v1_1) != v3_0) {
                        } else {
                            return v3_0;
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(-2);
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(1);
            }
        }
    }

    public final void i(com.yunke.common.net.entity.AddFriendItemEntity p20, String p21, String p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "entity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "status");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "message");
        if (com.yunke.util.TaskAutoManager.a.k()) {
            android.content.Intent v2_1 = new android.content.Intent();
            v2_1.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v4_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v4_2.setType("task_whatsapp_add_friend");
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v5_2 = p20.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "entity.message");
            v4_2.setContent(v5_2);
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v5_3 = p20.getTaskKey();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "entity.taskKey");
            v4_2.setAssId(v5_3);
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v5_5 = k3.d.A(System.currentTimeMillis());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "timestampToLocalizedDate…stem.currentTimeMillis())");
            v4_2.setStartTime(v5_5);
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v5_6 = k3.d.A(System.currentTimeMillis());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "timestampToLocalizedDate…stem.currentTimeMillis())");
            v4_2.setEndTime(v5_6);
            android.app.Application v0_1 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.p(p20);
            if (v0_1 != null) {
                v4_2.setCustomers(kotlin.collections.CollectionsKt.listOf(v0_1));
            }
            v2_1.putExtra("body", com.yunke.util.GsonUtils.a.d(v4_2));
            v2_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v2_1);
            return;
        } else {
            return;
        }
    }

    public final Object j(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$g)) {
            v0_3 = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$g(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$g) p12);
            com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v1_8 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$g) p12).d;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$g) p12).d = (v1_8 - -2147483648);
            }
        }
        Object v12_5;
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v1_7;
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$g v4 = v0_3;
        Object v12_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v1_6 = com.yunke.rpa.api.By.a.q("Button").n0(com.yunke.helper.script.util.WhatsAppUtil.a.I()).P(-1);
            if (v1_6 == null) {
                v1_7 = this;
                v12_5 = 0;
                if (v12_5 != null) {
                    v4.a = v1_7;
                    v4.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                        v4.a = 0;
                        v4.d = 3;
                        if (v1_7.o(1, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return "查找保存按钮失败";
                }
            } else {
                v4.a = this;
                v4.d = 1;
                if (com.yunke.rpa.uni.UiObject.B(v1_6, 0, 0, v4, 2, 0) != v0_1) {
                    v1_7 = this;
                    v12_5 = kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_7 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v1_1 == 2) {
                    v1_7 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    }
                }
            }
        }
        return 0;
    }

    public final Object k(String p26, kotlin.coroutines.Continuation p27)
    {
        String v2_1;
        if (!(p27 instanceof com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$h)) {
            v2_1 = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$h(this, p27);
        } else {
            v2_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$h) p27);
            int v3_27 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$h) p27).e;
            if ((v3_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$h) p27).e = (v3_27 - -2147483648);
            }
        }
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$h v6_0 = v2_1;
        int v3_16;
        Object v8_9;
        Object v1_4;
        int v5_18;
        int v5_23;
        Object v8_1;
        Object v8_6;
        int v3_9;
        int v5_15;
        int v3_5;
        long v15_0;
        int v3_1;
        Object v8_3;
        long v11;
        Object v1_9 = v6_0.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_9);
                Object v1_2 = com.yunke.rpa.api.By.a.q("EditText").o0("+");
                v6_0.a = this;
                v6_0.b = p26;
                v6_0.e = 1;
                Object v1_3 = v1_2.l0(1000, v6_0);
                if (v1_3 != v2_2) {
                    v3_1 = v1_3;
                    v1_4 = p26;
                    v8_1 = this;
                    int v3_2 = ((com.yunke.rpa.uni.UiObject) v3_1);
                    if (v3_2 != 0) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---区号AC +查找成功--");
                        v6_0.a = v8_1;
                        v6_0.b = v1_4;
                        v6_0.e = 2;
                        v15_0 = 0;
                        v11 = 1000;
                        if (com.yunke.rpa.uni.UiObject.B(v3_2, 0, 0, v6_0, 2, 0) != v2_2) {
                            v3_5 = v1_4;
                            v8_3 = v8_1;
                            v6_0.a = v8_3;
                            v6_0.b = v3_5;
                            v6_0.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(v11, v6_0) != v2_2) {
                                Object v1_10 = com.yunke.rpa.api.By.a.q("Button").v(com.yunke.helper.script.util.WhatsAppUtil.a.J());
                                v6_0.a = v8_3;
                                v6_0.b = v3_5;
                                v6_0.e = 4;
                                v1_9 = v1_10.l0(v11, v6_0);
                                if (v1_9 != v2_2) {
                                    int v4_6 = v8_3;
                                    Object v1_11 = ((com.yunke.rpa.uni.UiObject) v1_9);
                                    if (v1_11 != null) {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---区号搜索框查找成功--");
                                        v6_0.a = v4_6;
                                        v6_0.b = v3_5;
                                        v6_0.e = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_11, 0, 0, v6_0, 2, 0) != v2_2) {
                                            v3_9 = v3_5;
                                            v8_6 = v4_6;
                                            v6_0.a = v8_6;
                                            v6_0.b = v3_9;
                                            v6_0.e = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(v11, v6_0) != v2_2) {
                                                Object v1_15 = v8_6;
                                                int v4_9;
                                                if (!kotlin.text.StringsKt.contains$default(v3_9, "+", 0, 2, v15_0)) {
                                                    v4_9 = v3_9;
                                                } else {
                                                    v4_9 = kotlin.text.StringsKt.replace$default(v3_9, "+", "", 0, 4, 0);
                                                }
                                                int v3_11 = com.yunke.helper.script.Script.a;
                                                int v5_6 = v3_11.n();
                                                int v7_4 = new StringBuilder();
                                                v7_4.append("--finalCode--");
                                                v7_4.append(v4_9);
                                                com.yunke.util.j.c(v5_6, v7_4.toString());
                                                int v5_9 = com.yunke.rpa.api.By.a.q("EditText").P(-1);
                                                if (v5_9 != 0) {
                                                    com.yunke.util.j.c(v3_11.n(), "---区号输入框查找成功--");
                                                    v6_0.a = v1_15;
                                                    v6_0.b = v4_9;
                                                    v6_0.e = 7;
                                                    int v7_8 = v6_0;
                                                    v6_0 = v7_8;
                                                    if (com.yunke.rpa.uni.UiObject.P0(v5_9, v4_9, 0, 0, v7_8, 4, 0) != v2_2) {
                                                        v8_9 = v1_15;
                                                        v3_16 = v4_9;
                                                        v6_0.a = v8_9;
                                                        v6_0.b = v3_16;
                                                        v6_0.e = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(2500, v6_0) != v2_2) {
                                                            Object v1_18 = com.yunke.rpa.api.By.a;
                                                            int v4_15 = v1_18.q("android.widget.ListView").w0(1).P(-1);
                                                            if (v4_15 != 0) {
                                                                int v7_11 = com.yunke.helper.script.Script.a;
                                                                com.yunke.util.j.c(v7_11.n(), "---区号搜索结果--list-----");
                                                                Object v1_19 = v1_18.q("TextView");
                                                                int v5_14 = new StringBuilder();
                                                                v5_14.append("+");
                                                                v5_14.append(v3_16);
                                                                int v3_18 = v4_15.N(v1_19.n0(v5_14.toString()));
                                                                if (v3_18 != 0) {
                                                                    com.yunke.util.j.c(v7_11.n(), "---区号列表查找正常--");
                                                                    v6_0.a = v15_0;
                                                                    v6_0.b = v15_0;
                                                                    v6_0.e = 13;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_18, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                        v6_0.e = 14;
                                                                        if (kotlinx.coroutines.DelayKt.delay(v11, v6_0) != v2_2) {
                                                                            v5_15 = 1;
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_15);
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    com.yunke.util.j.c(v7_11.n(), "---区号code查找异常-----");
                                                                    if (v4_15.p() <= 1) {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                    } else {
                                                                        com.yunke.util.j.c(v7_11.n(), "---直接点击第0个-----");
                                                                        int v3_21 = v4_15.o(0);
                                                                        if (v3_21 == 0) {
                                                                            v6_0.a = v15_0;
                                                                            v6_0.b = v15_0;
                                                                            v6_0.e = 12;
                                                                            if (kotlinx.coroutines.DelayKt.delay(v11, v6_0) != v2_2) {
                                                                                v5_18 = 1;
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_18);
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            v6_0.a = v15_0;
                                                                            v6_0.b = v15_0;
                                                                            v6_0.e = 11;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v3_21, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                int v4_19 = com.yunke.helper.script.Script.a;
                                                                com.yunke.util.j.c(v4_19.n(), "---区号list查找失败-----");
                                                                Object v1_36 = v1_18.q("TextView");
                                                                int v5_21 = new StringBuilder();
                                                                v5_21.append("+");
                                                                v5_21.append(v3_16);
                                                                int v3_23 = v1_36.n0(v5_21.toString()).w0(1).P(-1);
                                                                if (v3_23 == 0) {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                } else {
                                                                    com.yunke.util.j.c(v4_19.n(), "---直接查找正常-----");
                                                                    v6_0.a = v15_0;
                                                                    v6_0.b = v15_0;
                                                                    v6_0.e = 9;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_23, 0, 0, v6_0, 2, 0) != v2_2) {
                                                                        v6_0.e = 10;
                                                                        if (kotlinx.coroutines.DelayKt.delay(v11, v6_0) != v2_2) {
                                                                            v5_23 = 1;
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
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
            case 1:
                int v3_33 = ((String) v6_0.b);
                v8_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v3_1 = v1_9;
                v1_4 = v3_33;
                break;
            case 2:
                v3_5 = ((String) v6_0.b);
                v8_3 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v11 = 1000;
                v15_0 = 0;
                break;
            case 3:
                v3_5 = ((String) v6_0.b);
                v8_3 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v11 = 1000;
                v15_0 = 0;
                break;
            case 4:
                v3_5 = ((String) v6_0.b);
                v8_3 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v11 = 1000;
                v15_0 = 0;
                break;
            case 5:
                v3_9 = ((String) v6_0.b);
                v8_6 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v11 = 1000;
                v15_0 = 0;
                break;
            case 6:
                v3_9 = ((String) v6_0.b);
                v8_6 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v11 = 1000;
                v15_0 = 0;
                break;
            case 7:
                v3_16 = ((String) v6_0.b);
                v8_9 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v11 = 1000;
                v15_0 = 0;
                break;
            case 8:
                v3_16 = ((String) v6_0.b);
                kotlin.ResultKt.throwOnFailure(v1_9);
                v11 = 1000;
                v15_0 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_9);
                v11 = 1000;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_9);
                v5_23 = 1;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_9);
                v11 = 1000;
                v15_0 = 0;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_9);
                v5_18 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_18);
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_9);
                v11 = 1000;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_9);
                v5_15 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_15);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_23);
    }

    public final Object l(java.util.List p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$i v0_2;
        if (!(p13 instanceof com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$i)) {
            v0_2 = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$i(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$i) p13);
            Object v1_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$i) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$i) p13).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v2_1;
        com.yunke.helper.utils.WindowConsoleLogUtils v13_2 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_2);
            v0_2.a = this;
            v0_2.b = p12;
            v0_2.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(800, v0_2) != v1_1) {
                v2_1 = this;
                com.yunke.helper.utils.WindowConsoleLogUtils v13_4 = kotlinx.coroutines.Dispatchers.getMain();
                String v9_2 = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$j(0);
                v0_2.a = v2_1;
                v0_2.b = p12;
                v0_2.e = 2;
                if (kotlinx.coroutines.BuildersKt.withContext(v13_4, v9_2, v0_2) != v1_1) {
                    v0_2.a = v2_1;
                    v0_2.b = p12;
                    v0_2.e = 3;
                    if (com.yunke.helper.script.util.WhatsAppUtil.a.R(v0_2) != v1_1) {
                        com.yunke.helper.utils.WindowConsoleLogUtils v13_9 = com.yunke.helper.script.Script.a.n();
                        String v5_1 = p12.size();
                        StringBuilder v6_2 = new StringBuilder();
                        v6_2.append("addFriendInfo----");
                        v6_2.append(v5_1);
                        com.yunke.util.j.c(v13_9, v6_2.toString());
                        v0_2.a = v2_1;
                        v0_2.b = p12;
                        v0_2.e = 4;
                        v13_2 = com.yunke.helper.script.util.WhatsAppUtil.a.T(1, v0_2);
                        if (v13_2 != v1_1) {
                            if (((Boolean) v13_2).booleanValue()) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在添加，请勿操作");
                                v0_2.a = 0;
                                v0_2.b = 0;
                                v0_2.e = 5;
                                if (v2_1.c(p12, v0_2) == v1_1) {
                                    return v1_1;
                                }
                            } else {
                                return "返回首页失败";
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p12 = ((java.util.List) v0_2.b);
                v2_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
            } else {
                if (v2_0 == 2) {
                    p12 = ((java.util.List) v0_2.b);
                    v2_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_2);
                } else {
                    if (v2_0 == 3) {
                        p12 = ((java.util.List) v0_2.b);
                        v2_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v13_2);
                    } else {
                        if (v2_0 == 4) {
                            p12 = ((java.util.List) v0_2.b);
                            v2_1 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v13_2);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_2);
                            }
                        }
                    }
                }
            }
        }
        return "";
    }

    public final Object m(com.yunke.common.net.entity.AddFriendItemEntity p3, String p4, String p5, kotlin.coroutines.Continuation p6)
    {
        p6 = com.yunke.common.net.d.with();
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$updateAddStatus$2 v4_5 = new com.yunke.common.net.request.TaskCompleteBody().friendKey(p3.getFriendKey()).friendStatus(p4).userId(com.yunke.common.i.d().getUserId()).taskKey(p3.getTaskKey()).doStatus(2).num(1).remark(p5);
        kotlin.Unit v3_1 = p3.getRemark();
        if (v3_1 == null) {
            v3_1 = "";
        }
        p6.O0(v4_5.friendNickname(v3_1)).enqueue(new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$updateAddStatus$2());
        return kotlin.Unit.INSTANCE;
    }

    public final Object o(int p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$l v0_2;
        if (!(p9 instanceof com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$l)) {
            v0_2 = new com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$l(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$l) p9);
            Object v1_2 = ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$l) p9).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppAddFriendScript$l) p9).d = (v1_2 - -2147483648);
            }
        }
        Object v9_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            if (p8 >= 5) {
                return kotlin.Unit.INSTANCE;
            } else {
                if (com.yunke.rpa.api.By.a.R0(com.yunke.helper.script.util.WhatsAppUtil.a.y()).w0(1).m("TextView").P(-1) == null) {
                    v0_2.a = p8;
                    v0_2.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                    }
                } else {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---保存成功，已经到达添加之前界面--");
                    v0_2.d = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                        return kotlin.Unit.INSTANCE;
                    }
                }
                return v1_1;
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p8 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v9_1);
                    p8++;
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
