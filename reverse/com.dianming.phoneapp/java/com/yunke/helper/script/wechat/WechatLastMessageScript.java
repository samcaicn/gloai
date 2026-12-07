package com.yunke.helper.script.wechat;
public final class WechatLastMessageScript {
    public static final com.yunke.helper.script.wechat.WechatLastMessageScript a;
    private static java.util.List b;
    private static boolean c;
    private static int d;
    private static String e;
    private static String f;
    private static String g;
    private static int h;
    private static int i;
    private static int j;
    public static final int k;

    static WechatLastMessageScript()
    {
        com.yunke.helper.script.wechat.WechatLastMessageScript.a = new com.yunke.helper.script.wechat.WechatLastMessageScript();
        com.yunke.helper.script.wechat.WechatLastMessageScript.e = "";
        com.yunke.helper.script.wechat.WechatLastMessageScript.f = "";
        com.yunke.helper.script.wechat.WechatLastMessageScript.g = "";
        com.yunke.helper.script.wechat.WechatLastMessageScript.k = 8;
        return;
    }

    private WechatLastMessageScript()
    {
        return;
    }

    public static final synthetic Object A(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w0(p1);
    }

    private final void A0()
    {
        String v0_7;
        com.yunke.helper.script.wechat.WechatLastMessageScript.b = new java.util.ArrayList();
        if (!com.yunke.common.utils.b0.b("key_last_message_more", 0)) {
            v0_7 = 1;
        } else {
            v0_7 = 5;
        }
        com.yunke.helper.script.wechat.WechatLastMessageScript.d = v0_7;
        String v0_3 = com.yunke.helper.script.Script.a.n();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---maxQuantity--");
        v3_1.append(com.yunke.helper.script.wechat.WechatLastMessageScript.d);
        com.yunke.util.j.c(v0_3, v3_1.toString());
        com.yunke.helper.script.wechat.WechatLastMessageScript.f = "";
        com.yunke.helper.script.wechat.WechatLastMessageScript.g = "";
        com.yunke.helper.script.wechat.WechatLastMessageScript.e = "";
        com.yunke.helper.script.wechat.WechatLastMessageScript.i = 0;
        com.yunke.helper.script.wechat.WechatLastMessageScript.h = 0;
        return;
    }

    public static final synthetic Object B(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.x0(p1);
    }

    private final boolean B0(com.yunke.rpa.uni.UiObject p3)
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

    public static final synthetic Object C(com.yunke.helper.script.wechat.WechatLastMessageScript p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.y0(p1, p2);
    }

    private final boolean C0(String p6)
    {
        if ((p6) && ((p6.length() != 0) && ((!kotlin.text.StringsKt.contains$default(p6, "你们已互相关注对方", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "撤回了一条消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "对方关注或回复你之前", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "可以开始聊天了", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "「温馨提示」", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "可发送一条文字消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "可点亮火花", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(p6, "您已进入咨询会话", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(p6, "你已进入咨询会话", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(p6, "您已进入咨询服务模式", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "你已进入企业号咨询会话", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p6, "已连续聊天", 0, 2, 0))))))))))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final synthetic Object D(com.yunke.helper.script.wechat.WechatLastMessageScript p0, int p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.z0(p1, p2, p3);
    }

    private final boolean D0()
    {
        int v0_1 = (com.yunke.helper.script.wechat.WechatLastMessageScript.h + 1);
        com.yunke.helper.script.wechat.WechatLastMessageScript.h = v0_1;
        if (v0_1 < 3) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final synthetic Object E(com.yunke.helper.script.wechat.WechatLastMessageScript p0, int p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.K0(p1, p2, p3);
    }

    private final boolean E0()
    {
        int v0_1 = (com.yunke.helper.script.wechat.WechatLastMessageScript.i + 1);
        com.yunke.helper.script.wechat.WechatLastMessageScript.i = v0_1;
        if (v0_1 < 3) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final synthetic Object F(com.yunke.helper.script.wechat.WechatLastMessageScript p0, int p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.L0(p1, p2, p3);
    }

    private final boolean F0(java.util.List p3)
    {
        if ((p3 != 0) && (!p3.isEmpty())) {
            if (((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(p3)).l().left >= 200) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public static final synthetic Object G(com.yunke.helper.script.wechat.WechatLastMessageScript p0, int p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.M0(p1, p2, p3);
    }

    private final boolean G0(String p6)
    {
        if ((p6) && ((p6.length() != 0) && ((!kotlin.text.StringsKt.contains$default(p6, "现在可以开始聊天了", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "你们已成为朋友", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "和朋友打个招呼吧", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "回车键发送消息上线啦", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "并向你发起聊天", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "撤回了一条消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "你修改群名为", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "你邀请微信的", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "填写群名称", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "此群为外部群", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "移出了外部群", 0, 2, 0)) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p6, "个人名片")) && ((!kotlin.text.StringsKt.contains$default(p6, "你关注或回复对方之前", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(p6, "消息发出2分钟后无法撤回", 0, 2, 0)) && ((!kotlin.text.StringsKt.endsWith$default(p6, "加入了外部群", 0, 2, 0)) && (!kotlin.text.StringsKt.endsWith$default(p6, "加入了群聊", 0, 2, 0))))))))))))))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final synthetic Object H(com.yunke.helper.script.wechat.WechatLastMessageScript p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.P0(p1, p2);
    }

    private final boolean H0(String p5)
    {
        if ((!kotlin.text.StringsKt.endsWith$default(p5, "\"", 0, 2, 0)) || (p5.length() > 3)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean I0(com.yunke.rpa.uni.UiObject p3)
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

    private final Object J(com.yunke.rpa.uni.UiObject p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.script.wechat.WechatLastMessageScript$a v0_2;
        if (!(p15 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$a)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$a(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$a) p15);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$a) p15).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$a) p15).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatLastMessageScript v14_15;
        com.yunke.helper.script.wechat.WechatLastMessageScript v14_2;
        int v15_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_5 = v0_2.e;
        try {
            if (v2_5 == null) {
                kotlin.ResultKt.throwOnFailure(v15_1);
                int v15_7 = (p14.p() - 1);
                while (-1 < v15_7) {
                    String v2_7 = p14.o(v15_7);
                    if (v2_7 != null) {
                        if (v2_7.isVisibleToUser()) {
                            String v2_8 = v2_7.I(com.yunke.rpa.api.By.a.q("android.widget.ImageView").w0(1));
                            if (this.F0(v2_8)) {
                                com.yunke.helper.script.wechat.WechatLastMessageScript v14_12 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v2_8));
                                String v2_10;
                                int v15_9 = com.yunke.helper.script.Script.a.n();
                                if (v14_12 == null) {
                                    v2_10 = 0;
                                } else {
                                    v2_10 = 1;
                                }
                                StringBuilder v11_6 = new StringBuilder();
                                v11_6.append("企微路径2 点头像 targetAvatar=");
                                v11_6.append(v2_10);
                                com.yunke.util.j.c(v15_9, v11_6.toString());
                                if (v14_12 != null) {
                                    v0_2.a = this;
                                    v0_2.e = 1;
                                    if (v14_12.v(0, 1, v0_2) != v1_1) {
                                        v14_15 = this;
                                        v0_2.a = v14_15;
                                        v0_2.e = 2;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                                            v0_2.a = v14_15;
                                            v0_2.e = 3;
                                            v15_1 = v14_15.O(v0_2);
                                            if (v15_1 != v1_1) {
                                                int v15_11 = ((String) v15_1);
                                                String v2_0 = com.yunke.helper.script.Script.a.n();
                                                String v6_1 = new StringBuilder();
                                                v6_1.append("企微路径2 联系人详情页取到 name=");
                                                v6_1.append(v15_11);
                                                com.yunke.util.j.c(v2_0, v6_1.toString());
                                                com.yunke.rpa.api.By.a.g(0, 1);
                                                v0_2.a = v14_15;
                                                v0_2.b = v15_11;
                                                v0_2.e = 4;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                                                    v14_2 = v15_11;
                                                    if (v14_2.length() > 0) {
                                                        com.yunke.helper.script.wechat.WechatLastMessageScript.g = v14_2;
                                                        com.yunke.helper.script.wechat.WechatLastMessageScript.f = v14_2;
                                                    }
                                                    return v14_2;
                                                } else {
                                                    return v1_1;
                                                }
                                            } else {
                                                return v1_1;
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                } else {
                                    return "";
                                }
                            }
                        }
                    } else {
                    }
                    v15_7--;
                }
                v14_12 = 0;
            } else {
                if (v2_5 == 1) {
                    v14_15 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v15_1);
                } else {
                    if (v2_5 == 2) {
                        v14_15 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v15_1);
                    } else {
                        if (v2_5 == 3) {
                            v14_15 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v15_1);
                        } else {
                            if (v2_5 == 4) {
                                v14_2 = ((String) v0_2.b);
                                kotlin.ResultKt.throwOnFailure(v15_1);
                            } else {
                                if (v2_5 != 5) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    kotlin.ResultKt.throwOnFailure(v15_1);
                                }
                            }
                        }
                    }
                }
            }
        } catch (com.yunke.helper.script.wechat.WechatLastMessageScript v14_4) {
            int v15_4 = com.yunke.helper.script.Script.a.n();
            com.yunke.helper.script.wechat.WechatLastMessageScript v14_5 = v14_4.getMessage();
            String v2_4 = new StringBuilder();
            v2_4.append("企微点头像异常：");
            v2_4.append(v14_5);
            com.yunke.util.j.c(v15_4, v2_4.toString());
            com.yunke.rpa.api.By.a.g(0, 1);
            v0_2.a = 0;
            v0_2.b = 0;
            v0_2.e = 5;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
            }
            return v14_2;
        } catch (Exception) {
        }
        return "";
    }

    private final boolean J0(String p6)
    {
        if ((p6) && ((p6.length() != 0) && ((!kotlin.text.StringsKt.contains$default(p6, "撤回了一条消息", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p6, "只能发送1条文字消息", 0, 2, 0))))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final Object K(com.yunke.rpa.uni.UiObject p18, boolean p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$b)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatLastMessageScript$b(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$b) p20);
            Object v3_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$b) p20).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$b) p20).f = (v3_2 - -2147483648);
            }
        }
        try {
            String v4_0;
            com.yunke.rpa.api.By v5_3;
            String v12_0;
            String v11_0;
            String v11_1;
            String v4_8;
            String v11_7;
            int v0_5 = v2_1.d;
            Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (v2_1.f) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    int v0_24 = com.yunke.rpa.api.By.a.X("com.tencent.wework:id/n8v").w0(1);
                    v2_1.a = this;
                    v4_8 = p18;
                    v2_1.b = p18;
                    v11_7 = p19;
                    v2_1.c = p19;
                    v2_1.f = 1;
                    v0_5 = v0_24.l0(1500, v2_1);
                    if (v0_5 != v3_1) {
                        v12_0 = this;
                        int v15;
                        int v0_25 = ((com.yunke.rpa.uni.UiObject) v0_5);
                        String v13_0 = com.yunke.helper.script.Script.a;
                        String v14 = v13_0.n();
                        if (v0_25 == 0) {
                            v15 = 0;
                        } else {
                            v15 = 1;
                        }
                        com.yunke.rpa.api.By v5_9 = new StringBuilder();
                        v5_9.append("企微路径3 n8v moreView=");
                        v5_9.append(v15);
                        com.yunke.util.j.c(v14, v5_9.toString());
                        if (v0_25 == 0) {
                            int v0_26 = v4_8.l();
                            String v4_12 = (v0_26.right - 5);
                            int v0_28 = (v0_26.top - 5);
                            com.yunke.rpa.api.By v5_12 = v13_0.n();
                            String v6_11 = new StringBuilder();
                            v6_11.append("企微路径3 坐标兜底点击 x=");
                            v6_11.append(v4_12);
                            v6_11.append(" y=");
                            v6_11.append(v0_28);
                            com.yunke.util.j.c(v5_12, v6_11.toString());
                            com.yunke.rpa.api.By.a.C0(v4_12, v0_28);
                            v4_0 = v11_7;
                            v2_1.a = v12_0;
                            v2_1.b = 0;
                            v2_1.c = v4_0;
                            v2_1.f = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                v11_1 = v12_0;
                                v2_1.a = v11_1;
                                v2_1.c = v4_0;
                                v2_1.f = 4;
                                v0_5 = v11_1.O(v2_1);
                                if (v0_5 != v3_1) {
                                    v5_3 = ((String) v0_5);
                                    int v0_7 = com.yunke.helper.script.Script.a.n();
                                    String v6_2 = new StringBuilder();
                                    v6_2.append("企微路径3 聊天信息页取到 name=");
                                    v6_2.append(v5_3);
                                    com.yunke.util.j.c(v0_7, v6_2.toString());
                                    com.yunke.rpa.api.By.a.g(0, 1);
                                    v2_1.a = v11_1;
                                    v2_1.b = v5_3;
                                    v2_1.c = v4_0;
                                    v2_1.f = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                        if (v5_3.length() > 0) {
                                            com.yunke.helper.script.wechat.WechatLastMessageScript.g = v5_3;
                                            com.yunke.helper.script.wechat.WechatLastMessageScript.f = v5_3;
                                            int v0_12 = com.yunke.helper.script.Script.a.n();
                                            String v6_6 = new StringBuilder();
                                            v6_6.append("企微聊天信息页：name=");
                                            v6_6.append(v5_3);
                                            v6_6.append(" isGroup=");
                                            v6_6.append(v4_0);
                                            com.yunke.util.j.c(v0_12, v6_6.toString());
                                        }
                                        return v5_3;
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            v2_1.a = v12_0;
                            v2_1.b = 0;
                            v2_1.c = v11_7;
                            v2_1.f = 2;
                            if (v0_25.v(0, 1, v2_1) != v3_1) {
                                v4_0 = v11_7;
                                v11_0 = v12_0;
                                v12_0 = v11_0;
                            } else {
                            }
                        }
                    } else {
                    }
                case 1:
                    String v4_7 = v2_1.c;
                    String v11_6 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                    v12_0 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v11_7 = v4_7;
                    v4_8 = v11_6;
                    break;
                case 2:
                    v4_0 = v2_1.c;
                    v11_0 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    break;
                case 3:
                    v4_0 = v2_1.c;
                    v11_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    break;
                case 4:
                    v4_0 = v2_1.c;
                    v11_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    break;
                case 5:
                    v4_0 = v2_1.c;
                    v5_3 = ((String) v2_1.b);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    break;
                case 6:
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    return "";
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Exception) {
            return "";
        } catch (int v0_13) {
            String v4_5 = com.yunke.helper.script.Script.a.n();
            int v0_14 = v0_13.getMessage();
            com.yunke.rpa.api.By v5_6 = new StringBuilder();
            v5_6.append("企微路径3 异常：");
            v5_6.append(v0_14);
            com.yunke.util.j.c(v4_5, v5_6.toString());
            com.yunke.rpa.api.By.a.g(0, 1);
            v2_1.a = 0;
            v2_1.b = 0;
            v2_1.f = 6;
            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                return "";
            } else {
            }
        }
        return v3_1;
    }

    private final Object K0(int p7, int p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.wechat.WechatLastMessageScript$g0 v0_2;
        if (!(p9 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$g0)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$g0(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$g0) p9);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$g0) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$g0) p9).c = (v1_2 - -2147483648);
            }
        }
        String v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            if (p7 == 1) {
                v0_2.c = 1;
                v9_1 = this.X(v0_2);
                if (v9_1 != v1_1) {
                    String v9_3 = ((String) v9_1);
                    if (v9_3 != null) {
                        return v9_3;
                    }
                    return 0;
                }
            } else {
                if (p7 == 2) {
                    v0_2.c = 2;
                    v9_1 = this.a0(v0_2);
                    if (v9_1 != v1_1) {
                        String v9_4 = ((String) v9_1);
                        if (v9_4 != null) {
                            return v9_4;
                        }
                        return 0;
                    }
                } else {
                    if ((p7 == 3) || (p7 == 4)) {
                        v0_2.c = 3;
                        v9_1 = this.d0(p7, p8, v0_2);
                        if (v9_1 != v1_1) {
                            String v9_5 = ((String) v9_1);
                            if (v9_5 != null) {
                                return v9_5;
                            }
                            return 0;
                        }
                    }
                }
            }
            return v1_1;
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        return 0;
    }

    private final String L(java.util.List p6)
    {
        if ((p6 != null) && (!p6.isEmpty())) {
            int v1_2 = p6.size();
            String v3 = 0;
            if (v1_2 == 1) {
                String v6_3 = ((com.yunke.rpa.uni.UiObject) p6.get(0)).Q0();
                if (v6_3 != null) {
                    v3 = v6_3.toString();
                }
                if (v3 != null) {
                    return v3;
                } else {
                    return "";
                }
            } else {
                if (v1_2 == 2) {
                    String v6_6 = ((com.yunke.rpa.uni.UiObject) p6.get(1)).Q0();
                    if (v6_6 != null) {
                        v3 = v6_6.toString();
                    }
                    if (v3 != null) {
                        return v3;
                    } else {
                        return "";
                    }
                } else {
                    String v6_8 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.lastOrNull(p6));
                    if (v6_8 != null) {
                        String v6_9 = v6_8.Q0();
                        if (v6_9 != null) {
                            v3 = v6_9.toString();
                        }
                    }
                    if (v3 != null) {
                        return v3;
                    } else {
                        return "";
                    }
                }
            }
        } else {
            return "";
        }
    }

    private final Object L0(int p7, int p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.wechat.WechatLastMessageScript$h0 v0_2;
        if (!(p9 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$h0)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$h0(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$h0) p9);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$h0) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$h0) p9).c = (v1_2 - -2147483648);
            }
        }
        String v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            if (p7 == 1) {
                v0_2.c = 1;
                v9_1 = this.l0(v0_2);
                if (v9_1 != v1_1) {
                    String v9_3 = ((String) v9_1);
                    if (v9_3 != null) {
                        return v9_3;
                    }
                    return 0;
                }
            } else {
                if (p7 == 2) {
                    v0_2.c = 2;
                    v9_1 = this.n0(v0_2);
                    if (v9_1 != v1_1) {
                        String v9_4 = ((String) v9_1);
                        if (v9_4 != null) {
                            return v9_4;
                        }
                        return 0;
                    }
                } else {
                    if ((p7 == 3) || (p7 == 4)) {
                        v0_2.c = 3;
                        v9_1 = this.r0(p7, p8, v0_2);
                        if (v9_1 != v1_1) {
                            String v9_5 = ((String) v9_1);
                            if (v9_5 != null) {
                                return v9_5;
                            }
                            return 0;
                        }
                    }
                }
            }
            return v1_1;
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        return 0;
    }

    private final Object M(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$c)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatLastMessageScript$c(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$c) p12);
            String v1_4 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$c) p12).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$c) p12).d = (v1_4 - -2147483648);
            }
        }
        String v12_3 = v0_3.b;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_4 = v0_3.d;
        if (v2_4 == null) {
            kotlin.ResultKt.throwOnFailure(v12_3);
            String v12_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("抖音号");
            v0_3.a = this;
            v0_3.d = 1;
            v12_3 = v12_8.l0(3000, v0_3);
            if (v12_3 == v1_3) {
                return v1_3;
            }
        } else {
            if (v2_4 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v12_3);
            }
        }
        String v12_11 = ((com.yunke.rpa.uni.UiObject) v12_3);
        String v0_1 = "";
        if (v12_11 != null) {
            String v1_7 = v12_11.Q0().toString().substring(4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "this as java.lang.String).substring(startIndex)");
            String v1_9 = kotlin.text.StringsKt.trim(v1_7).toString();
            String v12_13 = v12_11.l().top;
            StringBuilder v2_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1).F(2000);
            if (v2_11 == null) {
                v2_11 = kotlin.collections.CollectionsKt.emptyList();
            }
            boolean v4_4 = new java.util.ArrayList();
            StringBuilder v2_12 = v2_11.iterator();
            while(true) {
                int v6_0 = 0;
                if (!v2_12.hasNext()) {
                    break;
                }
                String v8_1;
                int v5_1 = v2_12.next();
                com.yunke.rpa.uni.UiObject v7_1 = ((com.yunke.rpa.uni.UiObject) v5_1);
                String v8_0 = v7_1.Q0();
                if (v8_0 == null) {
                    v8_1 = 0;
                } else {
                    v8_1 = v8_0.toString();
                }
                if (v8_1 == null) {
                    v8_1 = "";
                }
                if ((v8_1.length() > 0) && ((!kotlin.text.StringsKt.startsWith$default(v8_1, "抖音号", 0, 2, 0)) && (v7_1.l().bottom <= v12_13))) {
                    v4_4.add(v5_1);
                }
            }
            StringBuilder v2_0;
            String v12_14 = v4_4.iterator();
            if (v12_14.hasNext()) {
                v2_0 = v12_14.next();
                if (v12_14.hasNext()) {
                    String v3_0 = ((com.yunke.rpa.uni.UiObject) v2_0).l().bottom;
                    do {
                        boolean v4_5 = v12_14.next();
                        int v5_0 = ((com.yunke.rpa.uni.UiObject) v4_5).l().bottom;
                        if (v3_0 < v5_0) {
                            v2_0 = v4_5;
                            v3_0 = v5_0;
                        }
                    } while(v12_14.hasNext());
                }
            } else {
                v2_0 = 0;
            }
            StringBuilder v2_1 = ((com.yunke.rpa.uni.UiObject) v2_0);
            if (v2_1 != null) {
                String v12_1 = v2_1.Q0();
                if (v12_1 != null) {
                    v6_0 = v12_1.toString();
                }
            }
            if (v6_0 != 0) {
                v0_1 = v6_0;
            }
            if (v0_1.length() > 0) {
                com.yunke.helper.script.wechat.WechatLastMessageScript.g = v0_1;
                com.yunke.helper.script.wechat.WechatLastMessageScript.f = v1_9;
                String v12_5 = com.yunke.helper.script.Script.a.n();
                StringBuilder v2_3 = new StringBuilder();
                v2_3.append("抖音好友信息：id=");
                v2_3.append(v1_9);
                v2_3.append(", name=");
                v2_3.append(v0_1);
                com.yunke.util.j.c(v12_5, v2_3.toString());
            }
            return v0_1;
        } else {
            return "";
        }
    }

    private final Object M0(int p7, int p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.script.wechat.WechatLastMessageScript$i0 v0_2;
        if (!(p9 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$i0)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$i0(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$i0) p9);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$i0) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$i0) p9).c = (v1_2 - -2147483648);
            }
        }
        String v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            if (p7 == 1) {
                v0_2.c = 1;
                v9_1 = this.t0(v0_2);
                if (v9_1 != v1_1) {
                    String v9_3 = ((String) v9_1);
                    if (v9_3 != null) {
                        return v9_3;
                    }
                    return 0;
                }
            } else {
                if (p7 == 2) {
                    v0_2.c = 2;
                    v9_1 = this.w0(v0_2);
                    if (v9_1 != v1_1) {
                        String v9_4 = ((String) v9_1);
                        if (v9_4 != null) {
                            return v9_4;
                        }
                        return 0;
                    }
                } else {
                    if ((p7 == 3) || (p7 == 4)) {
                        v0_2.c = 3;
                        v9_1 = this.z0(p7, p8, v0_2);
                        if (v9_1 != v1_1) {
                            String v9_5 = ((String) v9_1);
                            if (v9_5 != null) {
                                return v9_5;
                            }
                            return 0;
                        }
                    }
                }
            }
            return v1_1;
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        return 0;
    }

    private final Object N(com.yunke.rpa.uni.UiObject p4, java.util.List p5, kotlin.coroutines.Continuation p6)
    {
        String v5_3;
        if (!(p6 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$d)) {
            v5_3 = new com.yunke.helper.script.wechat.WechatLastMessageScript$d(this, p6);
        } else {
            v5_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$d) p6);
            com.yunke.helper.script.wechat.WechatLastMessageScript$extractQiweiGroupSender$lambda$44$$inlined$thenByDescending$1 v0_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$d) p6).c;
            if ((v0_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$d) p6).c = (v0_3 - -2147483648);
            }
        }
        int v6_1 = v5_3.a;
        com.yunke.helper.script.wechat.WechatLastMessageScript$extractQiweiGroupSender$lambda$44$$inlined$thenByDescending$1 v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = v5_3.c;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            int v6_3 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a.b();
            v5_3.c = 1;
            v6_1 = this.T(p4, v6_3, v5_3);
            if (v6_1 == v0_1) {
                return v0_1;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        int v6_4 = ((com.yunke.rpa.uni.UiObject) v6_1);
        if (v6_4 != 0) {
            String v5_12;
            String v5_10 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.getOrNull(kotlin.collections.CollectionsKt.sortedWith(v6_4.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1)), new com.yunke.helper.script.wechat.WechatLastMessageScript$extractQiweiGroupSender$lambda$44$$inlined$thenByDescending$2(new com.yunke.helper.script.wechat.WechatLastMessageScript$extractQiweiGroupSender$lambda$44$$inlined$thenByDescending$1(new com.yunke.helper.script.wechat.WechatLastMessageScript$extractQiweiGroupSender$lambda$44$$inlined$compareBy$1()))), 2));
            if (v5_10 == null) {
                v5_12 = 0;
            } else {
                String v5_11 = v5_10.Q0();
                if (v5_11 == null) {
                } else {
                    v5_12 = v5_11.toString();
                }
            }
            if (v5_12 == null) {
                v5_12 = "";
            }
            if (v5_12.length() > 0) {
                return v5_12;
            }
        }
        return "";
    }

    private final Object O(kotlin.coroutines.Continuation p11)
    {
        String v0_6;
        if (!(p11 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$e)) {
            v0_6 = new com.yunke.helper.script.wechat.WechatLastMessageScript$e(this, p11);
        } else {
            v0_6 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$e) p11);
            String v1_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$e) p11).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$e) p11).d = (v1_3 - -2147483648);
            }
        }
        String v0_7;
        String v11_3 = v0_6.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_10 = v0_6.d;
        boolean v5_7 = 1;
        if (v2_10 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_3);
            String v11_7 = com.yunke.rpa.api.By.a;
            int v2_14 = v11_7.q("TextView").w0(1).F(2000);
            if (v2_14 != 0) {
                String v11_9 = v11_7.R0("查找聊天记录").w0(1);
                v0_6.a = v2_14;
                v0_6.d = 1;
                v11_3 = v11_9.l0(1500, v0_6);
                if (v11_3 != v1_1) {
                    v0_7 = v2_14;
                } else {
                    return v1_1;
                }
            } else {
                return "";
            }
        } else {
            if (v2_10 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_7 = ((java.util.List) v0_6.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
            }
        }
        String v11_12 = ((com.yunke.rpa.uni.UiObject) v11_3);
        String v1_5 = com.yunke.helper.script.Script.a.n();
        if (v11_12 == null) {
            v5_7 = 0;
        }
        int v2_17 = new StringBuilder();
        v2_17.append("企微 extractQiweiProfileName 锚点=");
        v2_17.append(v5_7);
        com.yunke.util.j.c(v1_5, v2_17.toString());
        String v1_2 = 0;
        if (v11_12 != null) {
            String v11_14 = v11_12.l().top;
            int v2_20 = new java.util.ArrayList();
            boolean v5_16 = v0_7.iterator();
            while (v5_16.hasNext()) {
                boolean v8_1;
                String v6_2 = v5_16.next();
                int v7_3 = ((com.yunke.rpa.uni.UiObject) v6_2);
                boolean v8_0 = v7_3.Q0();
                if (!v8_0) {
                    v8_1 = 0;
                } else {
                    v8_1 = v8_0.toString();
                }
                if (!v8_1) {
                    v8_1 = "";
                }
                if ((v8_1.length() > 0) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v8_1, "查找聊天记录")) && (v7_3.l().bottom <= v11_14))) {
                    v2_20.add(v6_2);
                }
            }
            int v2_0;
            String v11_15 = v2_20.iterator();
            if (v11_15.hasNext()) {
                v2_0 = v11_15.next();
                if (v11_15.hasNext()) {
                    boolean v3_0 = ((com.yunke.rpa.uni.UiObject) v2_0).l().bottom;
                    do {
                        boolean v5_17 = v11_15.next();
                        String v6_10 = ((com.yunke.rpa.uni.UiObject) v5_17).l().bottom;
                        if (v3_0 < v6_10) {
                            v2_0 = v5_17;
                            v3_0 = v6_10;
                        }
                    } while(v11_15.hasNext());
                }
            } else {
                v2_0 = 0;
            }
            String v11_2;
            int v2_1 = ((com.yunke.rpa.uni.UiObject) v2_0);
            if (v2_1 == 0) {
                v11_2 = 0;
            } else {
                String v11_1 = v2_1.Q0();
                if (v11_1 == null) {
                } else {
                    v11_2 = v11_1.toString();
                }
            }
            if (v11_2 == null) {
                v11_2 = "";
            }
            if (v11_2.length() > 0) {
                return v11_2;
            }
        }
        String v11_4 = com.blankj.utilcode.util.g1.c();
        int v2_4 = new java.util.ArrayList();
        String v0_1 = v0_7.iterator();
        while (v0_1.hasNext()) {
            String v6_1;
            boolean v3_5 = v0_1.next();
            boolean v5_6 = ((com.yunke.rpa.uni.UiObject) v3_5);
            String v6_0 = v5_6.Q0();
            if (v6_0 == null) {
                v6_1 = 0;
            } else {
                v6_1 = v6_0.toString();
            }
            if (v6_1 == null) {
                v6_1 = "";
            }
            if ((v6_1.length() > 0) && ((v5_6.l().top < (v11_4 / 3)) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "详细资料")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "个人信息")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "聊天信息")))))) {
                v2_4.add(v3_5);
            }
        }
        String v0_3;
        String v11_5 = v2_4.iterator();
        if (v11_5.hasNext()) {
            v0_3 = v11_5.next();
            if (v11_5.hasNext()) {
                int v2_9 = ((com.yunke.rpa.uni.UiObject) v0_3).l().top;
                do {
                    boolean v3_2 = v11_5.next();
                    boolean v5_4 = ((com.yunke.rpa.uni.UiObject) v3_2).l().top;
                    if (v2_9 > v5_4) {
                        v0_3 = v3_2;
                        v2_9 = v5_4;
                    }
                } while(v11_5.hasNext());
            }
        } else {
            v0_3 = 0;
        }
        String v0_4 = ((com.yunke.rpa.uni.UiObject) v0_3);
        if (v0_4 != null) {
            String v11_6 = v0_4.Q0();
            if (v11_6 != null) {
                v1_2 = v11_6.toString();
            }
        }
        if (v1_2 != null) {
            return v1_2;
        } else {
            return "";
        }
    }

    public static synthetic Object O0(com.yunke.helper.script.wechat.WechatLastMessageScript p0, java.util.List p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.N0(p1, p2, p3);
    }

    private final String P(java.util.List p6)
    {
        if ((p6 != null) && (!p6.isEmpty())) {
            int v1_2 = p6.size();
            String v3 = 0;
            if (v1_2 == 1) {
                String v6_3 = ((com.yunke.rpa.uni.UiObject) p6.get(0)).Q0();
                if (v6_3 != null) {
                    v3 = v6_3.toString();
                }
                if (v3 != null) {
                    return v3;
                } else {
                    return "";
                }
            } else {
                if (v1_2 == 2) {
                    String v6_6 = ((com.yunke.rpa.uni.UiObject) p6.get(1)).Q0();
                    if (v6_6 != null) {
                        v3 = v6_6.toString();
                    }
                    if (v3 != null) {
                        return v3;
                    } else {
                        return "";
                    }
                } else {
                    String v6_8 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.lastOrNull(p6));
                    if (v6_8 != null) {
                        String v6_9 = v6_8.Q0();
                        if (v6_9 != null) {
                            v3 = v6_9.toString();
                        }
                    }
                    if (v3 != null) {
                        return v3;
                    } else {
                        return "";
                    }
                }
            }
        } else {
            return "";
        }
    }

    private final Object P0(java.util.List p23, kotlin.coroutines.Continuation p24)
    {
        int v1_1;
        if (!(p24 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$j0)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatLastMessageScript$j0(this, p24);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$j0) p24);
            com.yunke.helper.script.wechat.WechatLastMessageScript v2_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$j0) p24).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$j0) p24).h = (v2_2 - -2147483648);
            }
        }
        int v11_12;
        int v4_3;
        boolean v12_0;
        int v11_8;
        String v10_0;
        boolean v12_10;
        int v4_0;
        String v10_1;
        String v0_3;
        int v4_1;
        String v0_4 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_3 = p23;
                v4_3 = 0;
                v10_0 = 0;
                while (v4_3 < v0_3.size()) {
                    v11_12 = ((com.yunke.helper.entity.LastMessageMqttItemEntity) v0_3.get(v4_3));
                    boolean v12_21 = v11_12.getAnswer_type();
                    switch (v12_21.hashCode()) {
                        case 49:
                            if (v12_21.equals("1")) {
                                boolean v13_12;
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                int v11_10 = v11_12.getAnswer();
                                if (v0_3.size() <= 1) {
                                    v13_12 = 0;
                                } else {
                                    v13_12 = 1;
                                }
                                boolean v13_13 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_12);
                                v1_1.a = v0_3;
                                v1_1.c = v4_3;
                                v1_1.d = v10_0;
                                v1_1.h = 1;
                                int v16_4 = v1_1;
                                if (com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v11_10, v13_13, 0, 0, 0, v16_4, 28, 0) != v3_0) {
                                    v10_1 = v4_3;
                                    v4_0 = v10_0;
                                    v1_1 = v16_4;
                                    v10_0 = v4_0;
                                    v4_3 = (v10_1 + 1);
                                } else {
                                    return v3_0;
                                }
                            } else {
                            }
                        case 50:
                            if (v12_21.equals("2")) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                int v11_7 = 1;
                                while(true) {
                                    boolean v12_2 = (v4_3 + v11_7);
                                    if ((v12_2 >= v0_3.size()) || (v11_7 >= 5)) {
                                        break;
                                    }
                                    boolean v12_4 = ((com.yunke.helper.entity.LastMessageMqttItemEntity) v0_3.get(v12_2));
                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v12_4.getAnswer_type(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v12_4.getAnswer_type(), "3"))) {
                                        break;
                                    }
                                    v11_7++;
                                }
                                v1_1.a = v0_3;
                                v1_1.c = v4_3;
                                v1_1.d = v10_0;
                                v1_1.e = v11_7;
                                v1_1.h = 2;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                    v11_8 = v4_3;
                                    v4_1 = v11_7;
                                    v12_10 = v0_3;
                                    v1_1.a = v12_10;
                                    v1_1.c = v11_8;
                                    v1_1.d = v10_0;
                                    v1_1.e = v4_1;
                                    v1_1.h = 3;
                                    int v16_1 = v1_1;
                                    v0_4 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v16_1, 2, 0);
                                    if (v0_4 != v3_0) {
                                        v1_1 = v16_1;
                                        if (!((Boolean) v0_4).booleanValue()) {
                                            v0_3 = v12_10;
                                            v10_0 += v4_1;
                                            v4_3 = (v11_8 + v4_1);
                                        } else {
                                            v1_1.a = v12_10;
                                            v1_1.c = v11_8;
                                            v1_1.d = v10_0;
                                            v1_1.e = v4_1;
                                            v1_1.h = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                int v15_2 = v4_1;
                                                int v14_2 = v10_0;
                                                v1_1.a = v12_10;
                                                v1_1.c = v11_8;
                                                v1_1.d = v14_2;
                                                v1_1.e = v15_2;
                                                v1_1.h = 5;
                                                int v18_2 = v1_1;
                                                if (com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v14_2, v15_2, 0, 0, v18_2, 12, 0) != v3_0) {
                                                    v10_0 = v14_2;
                                                    v4_1 = v15_2;
                                                    v1_1 = v18_2;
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
                            }
                        case 51:
                            if (v12_21.equals("3")) {
                            } else {
                            }
                            break;
                        case 52:
                            if (v12_21.equals("4")) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                v1_1.a = v0_3;
                                v1_1.b = v11_12;
                                v1_1.c = v4_3;
                                v1_1.d = v10_0;
                                v1_1.h = 6;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                    v10_1 = v4_3;
                                    v4_0 = v10_0;
                                    v12_0 = v0_3;
                                    int v11_2 = v11_12.getFile_url().substring((kotlin.text.StringsKt.lastIndexOf$default(v11_12.getFile_url(), "/", 0, 0, 6, 0) + 1));
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "this as java.lang.String).substring(startIndex)");
                                    v1_1.a = v12_0;
                                    v1_1.b = 0;
                                    v1_1.c = v10_1;
                                    v1_1.d = v4_0;
                                    v1_1.h = 7;
                                    if (com.yunke.helper.script.util.WechatChattingManager.a.o0(v11_2, v1_1) != v3_0) {
                                        v0_3 = v12_0;
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    return v3_0;
                                }
                            } else {
                            }
                        default:
                    }
                    v4_3++;
                }
                return "";
            case 1:
            case 7:
                v4_0 = v1_1.d;
                v10_1 = v1_1.c;
                int v11_14 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v0_3 = v11_14;
                break;
            case 2:
                v4_1 = v1_1.e;
                v10_0 = v1_1.d;
                v11_8 = v1_1.c;
                v12_10 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 3:
                v4_1 = v1_1.e;
                v10_0 = v1_1.d;
                v11_8 = v1_1.c;
                v12_10 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 4:
                v4_1 = v1_1.e;
                v10_0 = v1_1.d;
                v11_8 = v1_1.c;
                v12_10 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 5:
                v4_1 = v1_1.e;
                v10_0 = v1_1.d;
                v11_8 = v1_1.c;
                v12_10 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 6:
                v4_0 = v1_1.d;
                v10_1 = v1_1.c;
                v11_12 = ((com.yunke.helper.entity.LastMessageMqttItemEntity) v1_1.b);
                v12_0 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    private final Object Q(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$f)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatLastMessageScript$f(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$f) p12);
            String v1_4 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$f) p12).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$f) p12).d = (v1_4 - -2147483648);
            }
        }
        String v12_3 = v0_3.b;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_4 = v0_3.d;
        if (v2_4 == null) {
            kotlin.ResultKt.throwOnFailure(v12_3);
            String v12_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("小红书号：");
            v0_3.a = this;
            v0_3.d = 1;
            v12_3 = v12_8.l0(3000, v0_3);
            if (v12_3 == v1_3) {
                return v1_3;
            }
        } else {
            if (v2_4 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v12_3);
            }
        }
        String v12_11 = ((com.yunke.rpa.uni.UiObject) v12_3);
        String v0_1 = "";
        if (v12_11 != null) {
            String v1_7 = v12_11.Q0().toString().substring(5);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "this as java.lang.String).substring(startIndex)");
            String v1_9 = kotlin.text.StringsKt.trim(v1_7).toString();
            String v12_13 = v12_11.l().top;
            StringBuilder v2_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1).F(2000);
            if (v2_11 == null) {
                v2_11 = kotlin.collections.CollectionsKt.emptyList();
            }
            boolean v4_4 = new java.util.ArrayList();
            StringBuilder v2_12 = v2_11.iterator();
            while(true) {
                int v6_0 = 0;
                if (!v2_12.hasNext()) {
                    break;
                }
                String v8_1;
                int v5_1 = v2_12.next();
                com.yunke.rpa.uni.UiObject v7_1 = ((com.yunke.rpa.uni.UiObject) v5_1);
                String v8_0 = v7_1.Q0();
                if (v8_0 == null) {
                    v8_1 = 0;
                } else {
                    v8_1 = v8_0.toString();
                }
                if (v8_1 == null) {
                    v8_1 = "";
                }
                if ((v8_1.length() > 0) && ((!kotlin.text.StringsKt.startsWith$default(v8_1, "小红书号：", 0, 2, 0)) && (v7_1.l().bottom <= v12_13))) {
                    v4_4.add(v5_1);
                }
            }
            StringBuilder v2_0;
            String v12_14 = v4_4.iterator();
            if (v12_14.hasNext()) {
                v2_0 = v12_14.next();
                if (v12_14.hasNext()) {
                    String v3_0 = ((com.yunke.rpa.uni.UiObject) v2_0).l().bottom;
                    do {
                        boolean v4_5 = v12_14.next();
                        int v5_0 = ((com.yunke.rpa.uni.UiObject) v4_5).l().bottom;
                        if (v3_0 < v5_0) {
                            v2_0 = v4_5;
                            v3_0 = v5_0;
                        }
                    } while(v12_14.hasNext());
                }
            } else {
                v2_0 = 0;
            }
            StringBuilder v2_1 = ((com.yunke.rpa.uni.UiObject) v2_0);
            if (v2_1 != null) {
                String v12_1 = v2_1.Q0();
                if (v12_1 != null) {
                    v6_0 = v12_1.toString();
                }
            }
            if (v6_0 != 0) {
                v0_1 = v6_0;
            }
            if (v0_1.length() > 0) {
                com.yunke.helper.script.wechat.WechatLastMessageScript.g = v0_1;
                com.yunke.helper.script.wechat.WechatLastMessageScript.f = v1_9;
                String v12_5 = com.yunke.helper.script.Script.a.n();
                StringBuilder v2_3 = new StringBuilder();
                v2_3.append("小红书好友信息：id=");
                v2_3.append(v1_9);
                v2_3.append(", name=");
                v2_3.append(v0_1);
                com.yunke.util.j.c(v12_5, v2_3.toString());
            }
            return v0_1;
        } else {
            return "";
        }
    }

    public static synthetic Object R0(com.yunke.helper.script.wechat.WechatLastMessageScript p1, int p2, int p3, int p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.Q0(p2, p3, p4, p5);
    }

    private final com.yunke.rpa.uni.UiObject S(java.util.List p7)
    {
        if ((p7 != 0) && (!p7.isEmpty())) {
            com.yunke.rpa.uni.UiObject v1_0 = ((com.yunke.rpa.uni.UiObject) p7.get(0));
            int v0_2 = ((com.yunke.rpa.uni.UiObject) p7.get(0)).l().bottom;
            int v2 = p7.size();
            int v3 = 1;
            while (v3 < v2) {
                com.yunke.rpa.uni.UiObject v4_1 = ((com.yunke.rpa.uni.UiObject) p7.get(v3));
                int v5_1 = v4_1.l().bottom;
                if (v5_1 > v0_2) {
                    v1_0 = v4_1;
                    v0_2 = v5_1;
                }
                v3++;
            }
            return v1_0;
        } else {
            return 0;
        }
    }

    private final Object T(com.yunke.rpa.uni.UiObject p2, java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            com.yunke.rpa.uni.UiObject v4_2 = p2.N(com.yunke.rpa.api.By.a.X(((String) v3_1.next())).w0(1));
            if (v4_2 != null) {
                return v4_2;
            }
        }
        return 0;
    }

    private final com.yunke.rpa.uni.UiObject U(com.yunke.rpa.uni.UiObject p5)
    {
        com.yunke.rpa.uni.BySelector v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = p5.N(v0_0.q("android.widget.ImageView").x("头像").w0(1));
        if (v2_0 != null) {
            return v2_0;
        } else {
            return p5.N(v0_0.q("android.widget.ImageView").w0(1));
        }
    }

    private final Object W(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$i)) {
            v0_4 = new com.yunke.helper.script.wechat.WechatLastMessageScript$i(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$i) p12);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$i) p12).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$i) p12).g = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_2;
        kotlin.Unit v8_3;
        Object v12_4;
        int v2_6;
        com.yunke.rpa.uni.UiObject v6_6;
        Object v12_5 = v0_4.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_7 = v0_4.g;
        if (v2_7 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_5);
            v12_4 = this;
            int v2_3 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
            if ((v2_3 != 0) && (!v2_3.isEmpty())) {
                int v2_5 = ((com.yunke.rpa.uni.UiObject) v2_3.get(0));
                com.yunke.rpa.uni.UiObject v6_3 = v2_5.p();
                if (v6_3 > null) {
                    com.yunke.rpa.uni.UiObject v7_1 = com.yunke.helper.script.Script.a.n();
                    kotlin.Unit v8_1 = new StringBuilder();
                    v8_1.append("--抖音 rv.childCount--");
                    v8_1.append(v6_3);
                    com.yunke.util.j.c(v7_1, v8_1.toString());
                    v8_3 = v12_4;
                    v7_2 = v2_5;
                    v2_6 = (v6_3 - 1);
                    if (-1 < v2_6) {
                        Object v12_6 = com.yunke.helper.script.Script.a;
                        if (!v12_6.h()) {
                            v6_6 = v7_2.o(v2_6);
                            if ((v6_6 != null) && (v6_6.isVisibleToUser())) {
                                if (v8_3.B0(v6_6.N(com.yunke.rpa.api.By.a.q("android.widget.Button").w0(1)))) {
                                    if ((com.yunke.helper.script.wechat.WechatLastMessageScript.f.length() != 0) && (com.yunke.helper.script.wechat.WechatLastMessageScript.g.length() != 0)) {
                                        Object v12_27 = v8_3.L(v6_6.I(com.yunke.rpa.api.By.a.q("android.widget.TextView")));
                                        if ((!android.text.TextUtils.isEmpty(v12_27)) && (!v8_3.C0(v12_27))) {
                                            com.yunke.rpa.uni.UiObject v6_10 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_10);
                                            if (!v6_10.contains(v12_27)) {
                                                com.yunke.rpa.uni.UiObject v6_12 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_12);
                                                v6_12.add(0, v12_27);
                                                com.yunke.rpa.uni.UiObject v6_14 = com.yunke.helper.script.Script.a.n();
                                                boolean v9_11 = new StringBuilder();
                                                v9_11.append("抖音添加消息内容：");
                                                v9_11.append(v12_27);
                                                com.yunke.util.j.c(v6_14, v9_11.toString());
                                                Object v12_29 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_29);
                                                if (v12_29.size() < com.yunke.helper.script.wechat.WechatLastMessageScript.d) {
                                                    if (v2_6 == 0) {
                                                        if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v7_2)) {
                                                            v12_4 = v8_3;
                                                        } else {
                                                            return kotlin.Unit.INSTANCE;
                                                        }
                                                    }
                                                } else {
                                                    return kotlin.Unit.INSTANCE;
                                                }
                                            } else {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---抖音重复内容，舍弃---");
                                                if (v2_6 == 0) {
                                                    if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v7_2)) {
                                                    } else {
                                                        return kotlin.Unit.INSTANCE;
                                                    }
                                                }
                                            }
                                        } else {
                                            com.yunke.rpa.uni.UiObject v6_18 = com.yunke.helper.script.Script.a.n();
                                            boolean v9_1 = new StringBuilder();
                                            v9_1.append("抖音过滤内容：");
                                            v9_1.append(v12_27);
                                            com.yunke.util.j.c(v6_18, v9_1.toString());
                                            if (v2_6 == 0) {
                                                if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v7_2)) {
                                                } else {
                                                    return kotlin.Unit.INSTANCE;
                                                }
                                            }
                                        }
                                    } else {
                                        v0_4.a = v8_3;
                                        v0_4.b = v7_2;
                                        v0_4.c = v6_6;
                                        v0_4.d = v2_6;
                                        v0_4.g = 1;
                                        v12_5 = v8_3.Y(v6_6, v0_4);
                                        if (v12_5 != v1_1) {
                                            if (((String) v12_5) == null) {
                                            } else {
                                                return kotlin.Unit.INSTANCE;
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    }
                                } else {
                                    com.yunke.util.j.c(v12_6.n(), "抖音是自己发的不处理");
                                    return kotlin.Unit.INSTANCE;
                                }
                            } else {
                                if (v2_6 == 0) {
                                    if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v7_2)) {
                                    } else {
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_7 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_6 = v0_4.d;
                v6_6 = ((com.yunke.rpa.uni.UiObject) v0_4.c);
                v7_2 = ((com.yunke.rpa.uni.UiObject) v0_4.b);
                v8_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v12_5);
            }
        }
        v2_6 += -1;
    }

    private final Object X(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$j)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$j(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$j) p8);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$j) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$j) p8).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_1;
        Object v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.a = this;
            v0_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                v2_1 = this;
                v0_2.a = 0;
                v0_2.d = 2;
                if (v2_1.W(v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        return 0;
    }

    private final Object Y(com.yunke.rpa.uni.UiObject p12, kotlin.coroutines.Continuation p13)
    {
        StringBuilder v0_3;
        if (!(p13 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$k)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatLastMessageScript$k(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$k) p13);
            String v1_4 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$k) p13).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$k) p13).d = (v1_4 - -2147483648);
            }
        }
        Object v12_2;
        com.yunke.helper.script.wechat.WechatLastMessageScript$k v4 = v0_3;
        int v13_1 = v4.b;
        StringBuilder v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v4.d;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(v13_1);
                String v1_3 = p12.N(com.yunke.rpa.api.By.a.q("android.widget.Button").w0(1));
                if (v1_3 != null) {
                    v4.a = this;
                    v4.d = 1;
                    if (com.yunke.rpa.uni.UiObject.w(v1_3, 0, 0, v4, 2, 0) != v0_1) {
                        v12_2 = this;
                        v4.a = v12_2;
                        v4.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                            v4.a = 0;
                            v4.d = 3;
                            if (v12_2.M(v4) != v0_1) {
                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                v4.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v4) == v0_1) {
                                    return v0_1;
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
                    return 0;
                }
            } else {
                if (v1_1 == 1) {
                    v12_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v1_1 == 2) {
                        v12_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    } else {
                        if (v1_1 == 3) {
                            kotlin.ResultKt.throwOnFailure(v13_1);
                        } else {
                            if (v1_1 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_1);
                            }
                        }
                    }
                }
            }
        } catch (StringBuilder v0_5) {
            Object v12_11 = v0_5;
            int v13_9 = com.yunke.helper.script.Script.a.n();
            Object v12_12 = v12_11.getMessage();
            StringBuilder v0_7 = new StringBuilder();
            v0_7.append("抖音获取好友信息异常：");
            v0_7.append(v12_12);
            com.yunke.util.j.c(v13_9, v0_7.toString());
            return 0;
        }
        return 0;
    }

    private final Object Z(kotlin.coroutines.Continuation p10)
    {
        kotlin.Unit v10_9 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v10_9 != null) && (!v10_9.isEmpty())) {
            kotlin.Unit v10_2 = ((com.yunke.rpa.uni.UiObject) v10_9.get(0));
            if (v10_2.p() > 0) {
                int v2_2 = (v10_2.p() - 1);
                while (-1 < v2_2) {
                    String v3_1 = com.yunke.helper.script.Script.a;
                    if (!v3_1.h()) {
                        String v4_1 = v10_2.o(v2_2);
                        if (v4_1 != null) {
                            StringBuilder v5_0 = com.yunke.rpa.api.By.a;
                            String v6_3 = v4_1.N(v5_0.q("android.widget.Button").w0(1));
                            if (v6_3 != null) {
                                String v6_5;
                                if (!this.B0(v6_3)) {
                                    v6_5 = "我";
                                } else {
                                    v6_5 = "对方";
                                }
                                String v4_3 = this.L(v4_1.I(v5_0.q("android.widget.TextView")));
                                if ((!android.text.TextUtils.isEmpty(v4_3)) && (!this.C0(v4_3))) {
                                    StringBuilder v5_4 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4);
                                    StringBuilder v7_2 = new StringBuilder();
                                    v7_2.append("nickname:");
                                    v7_2.append(v6_5);
                                    v7_2.append(",content:");
                                    v7_2.append(v4_3);
                                    v5_4.add(0, v7_2.toString());
                                    String v3_2 = v3_1.n();
                                    StringBuilder v5_6 = new StringBuilder();
                                    v5_6.append("抖音群添加消息内容：");
                                    v5_6.append(v4_3);
                                    com.yunke.util.j.c(v3_2, v5_6.toString());
                                }
                            }
                        }
                        v2_2--;
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
                kotlin.Unit v10_3 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v10_3);
                if (!v10_3.isEmpty()) {
                    kotlin.Unit v10_6 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v10_6);
                    v10_6.add("请从我的角度回复群聊消息，仅输出回复内容即可，不需要声明");
                }
                return kotlin.Unit.INSTANCE;
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public static final synthetic Object a(com.yunke.helper.script.wechat.WechatLastMessageScript p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.J(p1, p2);
    }

    private final Object a0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$l)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$l(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$l) p7);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$l) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$l) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = this.b0(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                Object v7_2 = ((String) v7_1);
                if (!android.text.TextUtils.isEmpty(v7_2)) {
                    com.yunke.helper.script.wechat.WechatLastMessageScript.g = v7_2;
                    com.yunke.helper.script.wechat.WechatLastMessageScript.f = v7_2;
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v2_1.Z(v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return "获取群聊名称失败";
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return 0;
    }

    public static final synthetic Object b(com.yunke.helper.script.wechat.WechatLastMessageScript p0, com.yunke.rpa.uni.UiObject p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.K(p1, p2, p3);
    }

    private final Object b0(kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$m)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatLastMessageScript$m(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$m) p19);
            int v3_19 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$m) p19).d;
            if ((v3_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$m) p19).d = (v3_19 - -2147483648);
            }
        }
        int v3_1;
        Object v0_10;
        boolean v11_0;
        com.yunke.helper.script.wechat.WechatLastMessageScript$m v6 = v2_1;
        Object v0_2 = v6.b;
        String v2_7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_10 = v6.d;
        try {
            if (v3_10 == 0) {
                kotlin.ResultKt.throwOnFailure(v0_2);
                v6.a = this;
                v6.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_7) {
                    v0_10 = this;
                    int v3_16 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
                    if (v3_16 != 0) {
                        if (!v3_16.isEmpty()) {
                            int v3_18 = ((com.yunke.rpa.uni.UiObject) v3_16.get(0));
                            int v7_4 = (v3_18.p() - 1);
                            while (-1 < v7_4) {
                                int v8_1 = v3_18.o(v7_4);
                                if (v8_1 != 0) {
                                    if (v8_1.isVisibleToUser()) {
                                        int v8_2 = v8_1.N(com.yunke.rpa.api.By.a.q("android.widget.Button").w0(1));
                                        if ((v8_2 != 0) && (v0_10.B0(v8_2))) {
                                            int v3_20 = v8_2;
                                            if (v3_20 != 0) {
                                                v6.a = v0_10;
                                                v6.d = 2;
                                                v11_0 = 2;
                                                if (com.yunke.rpa.uni.UiObject.w(v3_20, 0, 0, v6, 2, 0) != v2_7) {
                                                    v3_1 = v0_10;
                                                    v6.a = v3_1;
                                                    v6.d = 3;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_7) {
                                                        v6.a = 0;
                                                        v6.d = 4;
                                                        v0_2 = v3_1.M(v6);
                                                        if (v0_2 != v2_7) {
                                                            Object v0_3 = ((String) v0_2);
                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, v11_0, 0);
                                                            v6.a = v0_3;
                                                            v6.d = 5;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_7) {
                                                                return v0_3;
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return "";
                                            }
                                        }
                                    }
                                } else {
                                }
                                v7_4--;
                                String v15 = 0;
                            }
                            v3_20 = 0;
                        } else {
                            return "";
                        }
                    } else {
                        return "";
                    }
                } else {
                }
            } else {
                if (v3_10 == 1) {
                    int v3_12 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v0_10 = v3_12;
                } else {
                    if (v3_10 == 2) {
                        v3_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v6.a);
                        kotlin.ResultKt.throwOnFailure(v0_2);
                        v11_0 = 2;
                    } else {
                        if (v3_10 == 3) {
                            v3_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v6.a);
                            kotlin.ResultKt.throwOnFailure(v0_2);
                            v11_0 = 2;
                        } else {
                            if (v3_10 == 4) {
                                kotlin.ResultKt.throwOnFailure(v0_2);
                                v11_0 = 2;
                            } else {
                                if (v3_10 != 5) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    String v2_4 = ((String) v6.a);
                                    kotlin.ResultKt.throwOnFailure(v0_2);
                                    return v2_4;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Object v0_6) {
            String v2_6 = com.yunke.helper.script.Script.a.n();
            Object v0_7 = v0_6.getMessage();
            int v3_9 = new StringBuilder();
            v3_9.append("抖音获取好友名称异常：");
            v3_9.append(v0_7);
            com.yunke.util.j.c(v2_6, v3_9.toString());
            return "";
        }
        return v2_7;
    }

    public static final synthetic Object c(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.M(p1);
    }

    private final Object c0(int p7, kotlin.coroutines.Continuation p8)
    {
        kotlin.Pair v8_13 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v8_13 != null) && (!v8_13.isEmpty())) {
            kotlin.Pair v8_4 = ((com.yunke.rpa.uni.UiObject) v8_13.get(0));
            if (v8_4.p() > 0) {
                String v1_1 = (v8_4.p() - 1);
                while (-1 < v1_1) {
                    String v3_3 = v8_4.o(v1_1);
                    if (v3_3 != null) {
                        String v4_0 = v3_3.l();
                        if ((v4_0.top < p7) && (v4_0.bottom > p7)) {
                            String v7_8 = com.yunke.rpa.api.By.a;
                            kotlin.Pair v8_9 = v3_3.I(v7_8.q("android.widget.TextView"));
                            String v1_3 = this.L(v8_9);
                            if (!android.text.TextUtils.isEmpty(v1_3)) {
                                String v7_17;
                                String v7_11 = v3_3.N(v7_8.q("android.widget.Button").w0(1));
                                if (v7_11 == null) {
                                    if ((v8_9 == null) || (v8_9.size() != 1)) {
                                        return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "该类型暂不支持");
                                    } else {
                                        v7_17 = this.B0(((com.yunke.rpa.uni.UiObject) v8_9.get(0)));
                                    }
                                } else {
                                    v7_17 = this.B0(v7_11);
                                }
                                String v7_18;
                                if (v7_17 == null) {
                                    v7_18 = "我";
                                } else {
                                    v7_18 = "对方";
                                }
                                Boolean v0_4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                StringBuilder v2_2 = new StringBuilder();
                                v2_2.append("nickname:");
                                v2_2.append(v7_18);
                                v2_2.append(",content:");
                                v2_2.append(v1_3);
                                return new kotlin.Pair(v0_4, v2_2.toString());
                            } else {
                                return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "该聊天类型暂不支持");
                            }
                        }
                    }
                    v1_1--;
                }
                return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "暂未找到聊天内容");
            } else {
                return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "聊天列表为空");
            }
        } else {
            return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "聊天列表为空");
        }
    }

    public static final synthetic Object d(com.yunke.helper.script.wechat.WechatLastMessageScript p0, com.yunke.rpa.uni.UiObject p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        return p0.N(p1, p2, p3);
    }

    private final Object d0(int p10, int p11, kotlin.coroutines.Continuation p12)
    {
        boolean v0_2;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$n)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$n(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$n) p12);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$n) p12).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$n) p12).f = (v1_2 - -2147483648);
            }
        }
        String v11_2;
        String v11_5;
        Object v12_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_2.f;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v0_2.a = this;
            v0_2.c = p10;
            v0_2.f = 1;
            v12_1 = this.c0(p11, v0_2);
            if (v12_1 != v1_1) {
                v11_2 = this;
                Object v12_2 = ((kotlin.Pair) v12_1);
                boolean v2_2 = com.yunke.helper.script.Script.a.n();
                String v4_1 = v12_2.getFirst();
                Object v5 = v12_2.getSecond();
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append("---抖音单条结果");
                v6_1.append(v4_1);
                v6_1.append("----内容--");
                v6_1.append(v5);
                com.yunke.util.j.c(v2_2, v6_1.toString());
                if ((!((Boolean) v12_2.getFirst()).booleanValue()) || (android.text.TextUtils.isEmpty(((CharSequence) v12_2.getSecond())))) {
                    return v12_2.getSecond();
                } else {
                    v0_2.a = v11_2;
                    v0_2.b = v12_2;
                    v0_2.c = p10;
                    v0_2.f = 2;
                    String v11_4 = v11_2.b0(v0_2);
                    if (v11_4 != v1_1) {
                        v12_1 = v11_4;
                        v11_5 = v12_2;
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p10 = v0_2.c;
                v11_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p10 = v0_2.c;
                    v11_5 = ((kotlin.Pair) v0_2.b);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                }
            }
        }
        Object v12_3 = ((String) v12_1);
        if (!android.text.TextUtils.isEmpty(v12_3)) {
            com.yunke.helper.script.wechat.WechatLastMessageScript.g = v12_3;
            com.yunke.helper.script.wechat.WechatLastMessageScript.f = v12_3;
            int v10_7 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
            if (v10_7 != 0) {
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_7.add(v11_5.getSecond()));
            }
            return 0;
        } else {
            if (p10 != 3) {
                return "获取好友名称失败";
            } else {
                return "获取群聊名称失败";
            }
        }
    }

    public static final synthetic Object e(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.O(p1);
    }

    public static final synthetic Object f(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Q(p1);
    }

    public static final synthetic Object g(com.yunke.helper.script.wechat.WechatLastMessageScript p0, com.yunke.rpa.uni.UiObject p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        return p0.T(p1, p2, p3);
    }

    public static final synthetic Object h(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.W(p1);
    }

    public static final synthetic Object i(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.X(p1);
    }

    public static final synthetic Object j(com.yunke.helper.script.wechat.WechatLastMessageScript p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Y(p1, p2);
    }

    public static final synthetic Object k(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Z(p1);
    }

    private final Object k0(kotlin.coroutines.Continuation p15)
    {
        String v0_3;
        if (!(p15 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$t)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatLastMessageScript$t(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$t) p15);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$t) p15).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$t) p15).g = (v1_2 - -2147483648);
            }
        }
        int v2_0;
        com.yunke.rpa.uni.UiObject v8_7;
        kotlin.Unit v15_19;
        com.yunke.rpa.uni.UiObject v8_8;
        int v2_2;
        kotlin.Unit v9_6;
        String v10_5;
        kotlin.Unit v15_9 = v0_3.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_1 = v0_3.g;
        if (v2_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v15_9);
            v2_0 = this;
            kotlin.Unit v15_18 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1);
            v0_3.a = v2_0;
            v0_3.b = 0;
            v0_3.c = 0;
            v0_3.g = 1;
            v15_9 = v15_18.l0(2000, v0_3);
            if (v15_9 != v1_1) {
                v15_19 = ((com.yunke.rpa.uni.UiObject) v15_9);
                if (v15_19 != null) {
                    com.yunke.rpa.uni.UiObject v8_6 = v15_19.p();
                    if (v8_6 > null) {
                        kotlin.Unit v9_1 = com.yunke.helper.script.Script.a.n();
                        String v10_1 = new StringBuilder();
                        v10_1.append("--企微 listView.childCount--");
                        v10_1.append(v8_6);
                        com.yunke.util.j.c(v9_1, v10_1.toString());
                        v8_7 = (v8_6 - 1);
                        if (-1 < v8_7) {
                            kotlin.Unit v9_2 = com.yunke.helper.script.Script.a;
                            if (!v9_2.h()) {
                                String v10_4 = v15_19.o(v8_7);
                                if ((v10_4 != null) && (v10_4.isVisibleToUser())) {
                                    if (v2_0.F0(v10_4.I(com.yunke.rpa.api.By.a.q("android.widget.ImageView").w0(1)))) {
                                        kotlin.Unit v9_4 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a.c();
                                        v0_3.a = v2_0;
                                        v0_3.b = v15_19;
                                        v0_3.c = v10_4;
                                        v0_3.d = v8_7;
                                        v0_3.g = 2;
                                        kotlin.Unit v9_5 = v2_0.T(v10_4, v9_4, v0_3);
                                        if (v9_5 != v1_1) {
                                            v9_6 = v15_19;
                                            v15_9 = v9_5;
                                            v10_5 = v2_0;
                                            v2_2 = v8_7;
                                            v8_8 = v10_4;
                                            if (((com.yunke.rpa.uni.UiObject) v15_9) == null) {
                                                kotlin.Unit v15_22 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a.d();
                                                v0_3.a = v10_5;
                                                v0_3.b = v9_6;
                                                v0_3.c = v8_8;
                                                v0_3.d = v2_2;
                                                v0_3.g = 3;
                                                v15_9 = v10_5.T(v8_8, v15_22, v0_3);
                                                if (v15_9 == v1_1) {
                                                    return v1_1;
                                                } else {
                                                    kotlin.Unit v15_38 = ((com.yunke.rpa.uni.UiObject) v15_9);
                                                    if (v15_38 == null) {
                                                        kotlin.Unit v15_42 = v8_8.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1));
                                                        if (v15_42 == null) {
                                                            v15_38 = 0;
                                                        } else {
                                                            v15_38 = com.yunke.helper.script.wechat.WechatLastMessageScript.a.S(v15_42);
                                                        }
                                                    }
                                                    kotlin.Unit v15_44;
                                                    if (v15_38 == null) {
                                                        v15_44 = 0;
                                                    } else {
                                                        kotlin.Unit v15_43 = v15_38.Q0();
                                                        if (v15_43 == null) {
                                                        } else {
                                                            v15_44 = v15_43.toString();
                                                        }
                                                    }
                                                    if (v15_44 == null) {
                                                        v15_44 = "";
                                                    }
                                                    if ((!android.text.TextUtils.isEmpty(v15_44)) && (!v10_5.G0(v15_44))) {
                                                        com.yunke.rpa.uni.UiObject v8_16 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_16);
                                                        if (!v8_16.contains(v15_44)) {
                                                            com.yunke.rpa.uni.UiObject v8_18 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v8_18);
                                                            v8_18.add(0, v15_44);
                                                            com.yunke.rpa.uni.UiObject v8_20 = com.yunke.helper.script.Script.a.n();
                                                            StringBuilder v11_12 = new StringBuilder();
                                                            v11_12.append("企微添加消息内容：");
                                                            v11_12.append(v15_44);
                                                            com.yunke.util.j.c(v8_20, v11_12.toString());
                                                            kotlin.Unit v15_1 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v15_1);
                                                            if (v15_1.size() < com.yunke.helper.script.wechat.WechatLastMessageScript.d) {
                                                                if (v2_2 != 0) {
                                                                    v8_7 = v2_2;
                                                                    v15_19 = v9_6;
                                                                    v2_0 = v10_5;
                                                                } else {
                                                                    if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v9_6)) {
                                                                        v2_0 = v10_5;
                                                                    } else {
                                                                        return kotlin.Unit.INSTANCE;
                                                                    }
                                                                }
                                                            } else {
                                                                return kotlin.Unit.INSTANCE;
                                                            }
                                                        } else {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---企微重复内容，舍弃---");
                                                            if (v2_2 != 0) {
                                                            } else {
                                                                if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v9_6)) {
                                                                } else {
                                                                    return kotlin.Unit.INSTANCE;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject v8_3 = com.yunke.helper.script.Script.a.n();
                                                        StringBuilder v11_1 = new StringBuilder();
                                                        v11_1.append("企微过滤内容：");
                                                        v11_1.append(v15_44);
                                                        com.yunke.util.j.c(v8_3, v11_1.toString());
                                                        if (v2_2 != 0) {
                                                        } else {
                                                            if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v9_6)) {
                                                            } else {
                                                                return kotlin.Unit.INSTANCE;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "企微跳过图片/视频项");
                                                if (v2_2 != 0) {
                                                } else {
                                                    if (!com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v9_6)) {
                                                        return kotlin.Unit.INSTANCE;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        com.yunke.util.j.c(v9_2.n(), "企微是自己发的不处理");
                                        return kotlin.Unit.INSTANCE;
                                    }
                                } else {
                                    if (v8_7 == null) {
                                        if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v15_19)) {
                                        } else {
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    }
                                }
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_1 == 1) {
                v2_0 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_9);
            } else {
                if (v2_1 == 2) {
                    v2_2 = v0_3.d;
                    v8_8 = ((com.yunke.rpa.uni.UiObject) v0_3.c);
                    v9_6 = ((com.yunke.rpa.uni.UiObject) v0_3.b);
                    v10_5 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v15_9);
                } else {
                    if (v2_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_2 = v0_3.d;
                        v8_8 = ((com.yunke.rpa.uni.UiObject) v0_3.c);
                        v9_6 = ((com.yunke.rpa.uni.UiObject) v0_3.b);
                        v10_5 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_3.a);
                        kotlin.ResultKt.throwOnFailure(v15_9);
                    }
                }
            }
        }
        v8_7 += -1;
    }

    public static final synthetic Object l(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.a0(p1);
    }

    private final Object l0(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$u)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$u(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$u) p9);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$u) p9).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$u) p9).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_1;
        Object v9_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            v0_2.a = this;
            v0_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                v2_1 = this;
                v0_2.a = v2_1;
                v0_2.d = 2;
                v9_1 = v2_1.o0(0, v0_2);
                if (v9_1 != v1_1) {
                    if (!android.text.TextUtils.isEmpty(((String) v9_1))) {
                        v0_2.a = 0;
                        v0_2.d = 3;
                        if (v2_1.k0(v0_2) == v1_1) {
                            return v1_1;
                        }
                    } else {
                        return "获取好友名称失败";
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        return 0;
    }

    public static final synthetic Object m(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.b0(p1);
    }

    private final Object m0(kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$v)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatLastMessageScript$v(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$v) p19);
            Object v3_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$v) p19).i;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$v) p19).i = (v3_2 - -2147483648);
            }
        }
        String v9_2;
        boolean v4_2;
        com.yunke.rpa.uni.UiObject v13_12;
        java.util.List v12_7;
        int v10_9;
        Object v1_3;
        String v9_0;
        boolean v4_0;
        int v10_10;
        String v9_1;
        com.yunke.helper.script.wechat.WechatLastMessageScript v11_1;
        Object v1_14;
        boolean v14_4;
        Object v1_8 = v2_1.g;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v4_1 = v2_1.i;
        if (!v4_1) {
            kotlin.ResultKt.throwOnFailure(v1_8);
            Object v1_18 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1);
            v2_1.a = this;
            v2_1.i = 1;
            v1_8 = v1_18.l0(2000, v2_1);
            if (v1_8 != v3_1) {
                v4_0 = this;
                v1_3 = ((com.yunke.rpa.uni.UiObject) v1_8);
                if (v1_3 != null) {
                    if (v1_3.p() > 0) {
                        v9_0 = (v1_3.p() - 1);
                        if (-1 >= v9_0) {
                            Object v1_4 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
                            if (!v1_4.isEmpty()) {
                                Object v1_6 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_6);
                                v1_6.add("请从我的角度回复群聊消息，仅输出回复内容即可，不需要声明");
                            }
                            return kotlin.Unit.INSTANCE;
                        } else {
                            if (!com.yunke.helper.script.Script.a.h()) {
                                com.yunke.helper.script.wechat.WechatLastMessageScript v11_0 = v1_3.o(v9_0);
                                if ((v11_0 != null) && (v11_0.isVisibleToUser())) {
                                    int v10_5 = com.yunke.rpa.api.By.a;
                                    v12_7 = kotlin.collections.CollectionsKt.sortedWith(v11_0.I(v10_5.q("android.widget.TextView").w0(1)), new com.yunke.helper.script.wechat.WechatLastMessageScript$getQiweiGroupContent$$inlined$thenByDescending$2(new com.yunke.helper.script.wechat.WechatLastMessageScript$getQiweiGroupContent$$inlined$thenByDescending$1(new com.yunke.helper.script.wechat.WechatLastMessageScript$getQiweiGroupContent$$inlined$compareBy$1())));
                                    if (!v12_7.isEmpty()) {
                                        v10_9 = v4_0.F0(v11_0.I(v10_5.q("android.widget.ImageView").w0(1)));
                                        com.yunke.rpa.uni.UiObject v13_10 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a.d();
                                        v2_1.a = v4_0;
                                        v2_1.b = v1_3;
                                        v2_1.c = v11_0;
                                        v2_1.d = v12_7;
                                        v2_1.e = v9_0;
                                        v2_1.f = v10_9;
                                        v2_1.i = 2;
                                        com.yunke.rpa.uni.UiObject v13_11 = v4_0.T(v11_0, v13_10, v2_1);
                                        if (v13_11 != v3_1) {
                                            v9_1 = v1_3;
                                            v1_8 = v13_11;
                                            v13_12 = v11_0;
                                            v11_1 = v4_0;
                                            v4_2 = v9_0;
                                            Object v1_9 = ((com.yunke.rpa.uni.UiObject) v1_8);
                                            boolean v14_2 = v11_1.S(v12_7);
                                            if (!v14_2) {
                                                v14_4 = 0;
                                            } else {
                                                boolean v14_3 = v14_2.Q0();
                                                if (!v14_3) {
                                                } else {
                                                    v14_4 = v14_3.toString();
                                                }
                                            }
                                            boolean v16 = "";
                                            if (!v14_4) {
                                                v14_4 = "";
                                            }
                                            if (v1_9 != null) {
                                                Object v1_11;
                                                Object v1_10 = v1_9.Q0();
                                                if (v1_10 == null) {
                                                    v1_11 = 0;
                                                } else {
                                                    v1_11 = v1_10.toString();
                                                }
                                                if (v1_11 != null) {
                                                    v16 = v1_11;
                                                }
                                                v14_4 = v16;
                                            }
                                            if ((!android.text.TextUtils.isEmpty(v14_4)) && (!v11_1.G0(v14_4))) {
                                                if (v10_9 == 0) {
                                                    v1_14 = "我";
                                                    int v10_14 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v10_14);
                                                    java.util.List v12_12 = new StringBuilder();
                                                    v12_12.append("nickname:");
                                                    v12_12.append(v1_14);
                                                    v12_12.append(",content:");
                                                    v12_12.append(v14_4);
                                                    v10_14.add(0, v12_12.toString());
                                                    int v10_1 = com.yunke.helper.script.Script.a.n();
                                                    java.util.List v12_2 = new StringBuilder();
                                                    v12_2.append("企微群添加消息内容：");
                                                    v12_2.append(v1_14);
                                                    v12_2.append(":");
                                                    v12_2.append(v14_4);
                                                    com.yunke.util.j.c(v10_1, v12_2.toString());
                                                    v1_3 = v9_1;
                                                    v9_0 = v4_2;
                                                    v4_0 = v11_1;
                                                    v9_0 += -1;
                                                } else {
                                                    v2_1.a = v11_1;
                                                    v2_1.b = v9_1;
                                                    v2_1.c = v14_4;
                                                    v2_1.d = 0;
                                                    v2_1.e = v4_2;
                                                    v2_1.i = 3;
                                                    v1_8 = v11_1.N(v13_12, v12_7, v2_1);
                                                    if (v1_8 != v3_1) {
                                                        v10_10 = v9_1;
                                                        v9_2 = v14_4;
                                                        Object v1_23 = ((CharSequence) v1_8);
                                                        if (v1_23.length() == 0) {
                                                            v1_23 = "对方";
                                                        }
                                                        v1_14 = ((String) v1_23);
                                                        v14_4 = v9_2;
                                                        v9_1 = v10_10;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v4_1 == 1) {
                v4_0 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
            } else {
                if (v4_1 == 2) {
                    boolean v4_5 = v2_1.f;
                    String v9_6 = v2_1.e;
                    int v10_12 = ((java.util.List) v2_1.d);
                    com.yunke.helper.script.wechat.WechatLastMessageScript v11_3 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                    java.util.List v12_9 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                    com.yunke.rpa.uni.UiObject v13_14 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_8);
                    v10_9 = v4_5;
                    v4_2 = v9_6;
                    v9_1 = v12_9;
                    v12_7 = v10_12;
                    v13_12 = v11_3;
                    v11_1 = v13_14;
                } else {
                    if (v4_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v4_2 = v2_1.e;
                        v9_2 = ((String) v2_1.c);
                        v10_10 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                        v11_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v1_8);
                    }
                }
            }
        }
        return v3_1;
    }

    public static final synthetic Object n(com.yunke.helper.script.wechat.WechatLastMessageScript p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.c0(p1, p2);
    }

    private final Object n0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$w)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$w(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$w) p7);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$w) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$w) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = this.o0(1, v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                Object v7_2 = ((String) v7_1);
                if (!android.text.TextUtils.isEmpty(v7_2)) {
                    com.yunke.helper.script.wechat.WechatLastMessageScript.g = v7_2;
                    com.yunke.helper.script.wechat.WechatLastMessageScript.f = v7_2;
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v2_1.m0(v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return "获取群聊名称失败";
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return 0;
    }

    public static final synthetic Object o(com.yunke.helper.script.wechat.WechatLastMessageScript p0, int p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.d0(p1, p2, p3);
    }

    private final Object o0(boolean p17, kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$x)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatLastMessageScript$x(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$x) p18);
            String v3_4 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$x) p18).f;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$x) p18).f = (v3_4 - -2147483648);
            }
        }
        java.util.List v9_0;
        String v6_3;
        boolean v4_2;
        String v1_6;
        com.yunke.helper.script.Script v7_5;
        String v1_1 = v2_1.d;
        String v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v4_0 = v2_1.f;
        if (!v4_0) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            String v1_10 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1);
            v2_1.a = this;
            v4_2 = p17;
            v2_1.c = p17;
            v2_1.f = 1;
            v1_1 = v1_10.l0(2000, v2_1);
            if (v1_1 != v3_1) {
                v9_0 = this;
                v1_6 = ((com.yunke.rpa.uni.UiObject) v1_1);
                if (v1_6 != null) {
                    StringBuilder v12_7;
                    String v11_1 = v1_6.l().top;
                    com.yunke.helper.script.Script v7_10 = com.yunke.rpa.api.By.a.q("TextView").w0(1).F(2000);
                    if (v7_10 == null) {
                        v12_7 = 0;
                    } else {
                        v12_7 = new java.util.ArrayList();
                        com.yunke.helper.script.Script v7_11 = v7_10.iterator();
                        while (v7_11.hasNext()) {
                            String v13_9 = v7_11.next();
                            if (((com.yunke.rpa.uni.UiObject) v13_9).l().bottom <= (v11_1 + 10)) {
                                v12_7.add(v13_9);
                            }
                        }
                    }
                    if (v12_7 == null) {
                        v12_7 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    com.yunke.helper.script.Script v7_13 = com.yunke.helper.script.Script.a.n();
                    String v13_12 = v12_7.size();
                    String v14_7 = new StringBuilder();
                    v14_7.append("企微路径1 标题栏候选数=");
                    v14_7.append(v13_12);
                    v14_7.append(" listTop=");
                    v14_7.append(v11_1);
                    v14_7.append(" isGroup=");
                    v14_7.append(v4_2);
                    com.yunke.util.j.c(v7_13, v14_7.toString());
                    com.yunke.helper.script.Script v7_16 = kotlin.collections.CollectionsKt.take(v12_7, 5).iterator();
                    while (v7_16.hasNext()) {
                        String v13_6 = ((com.yunke.rpa.uni.UiObject) v7_16.next());
                        String v14_1 = com.yunke.helper.script.Script.a.n();
                        String v15_0 = v13_6.Q0();
                        String v5_12 = v13_6.l().top;
                        String v13_8 = v13_6.l().bottom;
                        int v8_13 = new StringBuilder();
                        v8_13.append("  候选: text=");
                        v8_13.append(v15_0);
                        v8_13.append(" top=");
                        v8_13.append(v5_12);
                        v8_13.append(" bottom=");
                        v8_13.append(v13_8);
                        com.yunke.util.j.c(v14_1, v8_13.toString());
                        String v6 = 2;
                    }
                    String v5_20 = new java.util.ArrayList();
                    String v6_0 = v12_7.iterator();
                    while (v6_0.hasNext()) {
                        com.yunke.helper.script.Script v7_7 = v6_0.next();
                        if (((com.yunke.rpa.uni.UiObject) v7_7).Q0().length() > 0) {
                            v5_20.add(v7_7);
                        }
                    }
                    com.yunke.helper.script.Script v7_2;
                    String v6_1 = v5_20.iterator();
                    if (v6_1.hasNext()) {
                        v7_2 = v6_1.next();
                        if (v6_1.hasNext()) {
                            int v8_4 = ((com.yunke.rpa.uni.UiObject) v7_2).l().top;
                            do {
                                StringBuilder v12_0 = v6_1.next();
                                String v13_3 = ((com.yunke.rpa.uni.UiObject) v12_0).l().top;
                                if (v8_4 > v13_3) {
                                    v7_2 = v12_0;
                                    v8_4 = v13_3;
                                }
                            } while(v6_1.hasNext());
                        }
                    } else {
                        v7_2 = 0;
                    }
                    String v6_2;
                    com.yunke.helper.script.Script v7_3 = ((com.yunke.rpa.uni.UiObject) v7_2);
                    if (v7_3 == null) {
                        v6_2 = 0;
                    } else {
                        v6_2 = v7_3.Q0();
                    }
                    if (v6_2 == null) {
                        v6_2 = "";
                    }
                    com.yunke.helper.script.Script v7_4 = com.yunke.helper.script.Script.a;
                    int v8_5 = v7_4.n();
                    String v5_0 = v5_20.size();
                    StringBuilder v12_3 = new StringBuilder();
                    v12_3.append("企微路径1 非空候选数=");
                    v12_3.append(v5_0);
                    v12_3.append(" rawText=");
                    v12_3.append(v6_2);
                    com.yunke.util.j.c(v8_5, v12_3.toString());
                    String v5_7 = kotlin.text.StringsKt.trim(new kotlin.text.Regex("\\(\\d+\\)\\s*$").replace(v6_2, "")).toString();
                    if (v5_7.length() > 0) {
                        com.yunke.helper.script.wechat.WechatLastMessageScript.g = v5_7;
                        com.yunke.helper.script.wechat.WechatLastMessageScript.f = v5_7;
                        String v1_2 = v7_4.n();
                        String v2_3 = new StringBuilder();
                        v2_3.append("企微标题栏：rawText=");
                        v2_3.append(v6_2);
                        v2_3.append(" name=");
                        v2_3.append(v5_7);
                        v2_3.append(" isGroup=");
                        v2_3.append(v4_2);
                        com.yunke.util.j.c(v1_2, v2_3.toString());
                        return v5_7;
                    }
                }
                if (v1_6 != null) {
                    if (v4_2) {
                        v2_1.a = 0;
                        v2_1.b = 0;
                        v2_1.f = 3;
                        String v1_7 = v9_0.K(v1_6, v4_2, v2_1);
                        if (v1_7 != v3_1) {
                            return v1_7;
                        }
                    } else {
                        v2_1.a = v9_0;
                        v2_1.b = v1_6;
                        v2_1.c = v4_2;
                        v2_1.f = 2;
                        String v5_9 = v9_0.J(v1_6, v2_1);
                        if (v5_9 != v3_1) {
                            v6_3 = v1_6;
                            v1_1 = v5_9;
                            v7_5 = v9_0;
                            String v1_4 = ((String) v1_1);
                            if (v1_4.length() <= 0) {
                                v1_6 = v6_3;
                                v9_0 = v7_5;
                            } else {
                                return v1_4;
                            }
                        }
                    }
                } else {
                    return "";
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = v2_1.c;
                v9_0 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
            } else {
                if (v4_0 == 2) {
                    v4_2 = v2_1.c;
                    v6_3 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                    v7_5 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                } else {
                    if (v4_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v1_1);
                        return v1_1;
                    }
                }
            }
        }
        return v3_1;
    }

    public static final synthetic Object p(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.k0(p1);
    }

    static synthetic Object p0(com.yunke.helper.script.wechat.WechatLastMessageScript p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.o0(p1, p2);
    }

    public static final synthetic Object q(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l0(p1);
    }

    private final Object q0(int p12, kotlin.coroutines.Continuation p13)
    {
        String v0_5;
        if (!(p13 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$y)) {
            v0_5 = new com.yunke.helper.script.wechat.WechatLastMessageScript$y(this, p13);
        } else {
            v0_5 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$y) p13);
            StringBuilder v1_4 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$y) p13).h;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$y) p13).h = (v1_4 - -2147483648);
            }
        }
        boolean v12_1;
        java.util.List v2_2;
        boolean v8_2;
        com.yunke.helper.script.wechat.WechatLastMessageScript v7_1;
        boolean v4_0;
        Object v13_12;
        boolean v12_10;
        Object v13_3 = v0_5.f;
        StringBuilder v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_3 = v0_5.h;
        if (v2_3 == null) {
            kotlin.ResultKt.throwOnFailure(v13_3);
            Object v13_20 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1);
            v0_5.a = this;
            v0_5.d = p12;
            v0_5.h = 1;
            v13_3 = v13_20.l0(2000, v0_5);
            if (v13_3 != v1_1) {
                v7_1 = this;
                Object v13_21 = ((com.yunke.rpa.uni.UiObject) v13_3);
                if (v13_21 != null) {
                    if (v13_21.p() > 0) {
                        java.util.List v2_0 = (v13_21.p() - 1);
                        while (-1 < v2_0) {
                            boolean v8_5 = v13_21.o(v2_0);
                            if (v8_5) {
                                String v9_1 = v8_5.l();
                                if ((v9_1.top < p12) && (v9_1.bottom > p12)) {
                                    boolean v12_20 = com.yunke.rpa.api.By.a;
                                    v2_2 = kotlin.collections.CollectionsKt.sortedWith(v8_5.I(v12_20.q("android.widget.TextView").w0(1)), new com.yunke.helper.script.wechat.WechatLastMessageScript$getQiweiOneContent$$inlined$thenByDescending$2(new com.yunke.helper.script.wechat.WechatLastMessageScript$getQiweiOneContent$$inlined$thenByDescending$1(new com.yunke.helper.script.wechat.WechatLastMessageScript$getQiweiOneContent$$inlined$compareBy$1())));
                                    if (!v2_2.isEmpty()) {
                                        boolean v12_23 = v8_5.I(v12_20.q("android.widget.ImageView").w0(1));
                                        if ((v12_23) && (!v12_23.isEmpty())) {
                                            v12_1 = v7_1.F0(v12_23);
                                            Object v13_2 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a.d();
                                            v0_5.a = v7_1;
                                            v0_5.b = v8_5;
                                            v0_5.c = v2_2;
                                            v0_5.e = v12_1;
                                            v0_5.h = 2;
                                            v13_3 = v7_1.T(v8_5, v13_2, v0_5);
                                            if (v13_3 != v1_1) {
                                                v4_0 = v8_5;
                                                Object v13_8 = ((com.yunke.rpa.uni.UiObject) v13_3);
                                                boolean v8_0 = v7_1.S(v2_2);
                                                if (!v8_0) {
                                                    v8_2 = 0;
                                                } else {
                                                    boolean v8_1 = v8_0.Q0();
                                                    if (!v8_1) {
                                                    } else {
                                                        v8_2 = v8_1.toString();
                                                    }
                                                }
                                                boolean v10_0 = "";
                                                if (!v8_2) {
                                                    v8_2 = "";
                                                }
                                                if (v13_8 != null) {
                                                    Object v13_10;
                                                    Object v13_9 = v13_8.Q0();
                                                    if (v13_9 == null) {
                                                        v13_10 = 0;
                                                    } else {
                                                        v13_10 = v13_9.toString();
                                                    }
                                                    if (v13_10 != null) {
                                                        v10_0 = v13_10;
                                                    }
                                                    v8_2 = v10_0;
                                                }
                                                if (!android.text.TextUtils.isEmpty(v8_2)) {
                                                    if (!v12_1) {
                                                        v13_12 = "我";
                                                    } else {
                                                        v0_5.a = v8_2;
                                                        v0_5.b = 0;
                                                        v0_5.c = 0;
                                                        v0_5.h = 3;
                                                        v13_3 = v7_1.N(v4_0, v2_2, v0_5);
                                                        if (v13_3 != v1_1) {
                                                            v12_10 = v8_2;
                                                            Object v13_15 = ((CharSequence) v13_3);
                                                            if (v13_15.length() == 0) {
                                                                v13_15 = "对方";
                                                            }
                                                            v13_12 = ((String) v13_15);
                                                            v8_2 = v12_10;
                                                        } else {
                                                            return v1_1;
                                                        }
                                                    }
                                                } else {
                                                    return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "该聊天类型暂不支持");
                                                }
                                                String v0_4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                StringBuilder v1_3 = new StringBuilder();
                                                v1_3.append("nickname:");
                                                v1_3.append(v13_12);
                                                v1_3.append(",content:");
                                                v1_3.append(v8_2);
                                                return new kotlin.Pair(v0_4, v1_3.toString());
                                            }
                                        } else {
                                            return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "该类型暂不支持");
                                        }
                                    } else {
                                        return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "该类型暂不支持");
                                    }
                                }
                            }
                            v2_0--;
                        }
                        return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "暂未找到聊天内容");
                    } else {
                        return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "聊天列表为空");
                    }
                } else {
                    return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "聊天列表为空");
                }
            }
        } else {
            if (v2_3 == 1) {
                p12 = v0_5.d;
                java.util.List v2_7 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                v7_1 = v2_7;
            } else {
                if (v2_3 == 2) {
                    v12_1 = v0_5.e;
                    v2_2 = ((java.util.List) v0_5.c);
                    v4_0 = ((com.yunke.rpa.uni.UiObject) v0_5.b);
                    v7_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_5.a);
                    kotlin.ResultKt.throwOnFailure(v13_3);
                } else {
                    if (v2_3 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v12_10 = ((String) v0_5.a);
                        kotlin.ResultKt.throwOnFailure(v13_3);
                    }
                }
            }
        }
        v0_4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        v1_3 = new StringBuilder();
        v1_3.append("nickname:");
        v1_3.append(v13_12);
        v1_3.append(",content:");
        v1_3.append(v8_2);
        return new kotlin.Pair(v0_4, v1_3.toString());
    }

    public static final synthetic Object r(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.m0(p1);
    }

    private final Object r0(int p10, int p11, kotlin.coroutines.Continuation p12)
    {
        boolean v0_2;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$z)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$z(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$z) p12);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$z) p12).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$z) p12).f = (v1_2 - -2147483648);
            }
        }
        String v11_4;
        String v11_2;
        int v10_7;
        Object v12_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.f;
        int v4 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v0_2.a = this;
            v0_2.c = p10;
            v0_2.f = 1;
            v12_1 = this.q0(p11, v0_2);
            if (v12_1 != v1_1) {
                v11_2 = this;
                Object v12_2 = ((kotlin.Pair) v12_1);
                int v2_2 = com.yunke.helper.script.Script.a.n();
                String v5_0 = v12_2.getFirst();
                Object v6 = v12_2.getSecond();
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append("---企微单条结果");
                v7_1.append(v5_0);
                v7_1.append("----内容--");
                v7_1.append(v6);
                com.yunke.util.j.c(v2_2, v7_1.toString());
                if ((!((Boolean) v12_2.getFirst()).booleanValue()) || (android.text.TextUtils.isEmpty(((CharSequence) v12_2.getSecond())))) {
                    return v12_2.getSecond();
                } else {
                    if (p10 != 3) {
                        v4 = 0;
                    }
                    v0_2.a = v11_2;
                    v0_2.b = v12_2;
                    v0_2.c = v4;
                    v0_2.f = 2;
                    int v10_6 = v11_2.o0(v4, v0_2);
                    if (v10_6 != v1_1) {
                        v11_4 = v12_2;
                        v12_1 = v10_6;
                        v10_7 = v4;
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p10 = v0_2.c;
                v11_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v10_7 = v0_2.c;
                    v11_4 = ((kotlin.Pair) v0_2.b);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                }
            }
        }
        Object v12_3 = ((String) v12_1);
        if (!android.text.TextUtils.isEmpty(v12_3)) {
            com.yunke.helper.script.wechat.WechatLastMessageScript.g = v12_3;
            com.yunke.helper.script.wechat.WechatLastMessageScript.f = v12_3;
            int v10_10 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
            if (v10_10 != 0) {
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_10.add(v11_4.getSecond()));
            }
            return 0;
        } else {
            if (v10_7 == 0) {
                return "获取好友名称失败";
            } else {
                return "获取群聊名称失败";
            }
        }
    }

    public static final synthetic Object s(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.n0(p1);
    }

    private final Object s0(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$a0)) {
            v0_4 = new com.yunke.helper.script.wechat.WechatLastMessageScript$a0(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$a0) p12);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$a0) p12).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$a0) p12).g = (v1_2 - -2147483648);
            }
        }
        int v7_2;
        kotlin.Unit v8_3;
        int v2_7;
        Object v12_14;
        int v6_11;
        Object v12_6 = v0_4.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_1 = v0_4.g;
        if (v2_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_6);
            v12_14 = this;
            int v2_4 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
            if ((v2_4 != 0) && (!v2_4.isEmpty())) {
                int v2_6 = ((com.yunke.rpa.uni.UiObject) v2_4.get(0));
                int v6_8 = v2_6.p();
                if (v6_8 > 0) {
                    int v7_1 = com.yunke.helper.script.Script.a.n();
                    kotlin.Unit v8_1 = new StringBuilder();
                    v8_1.append("--小红书 rv.childCount--");
                    v8_1.append(v6_8);
                    com.yunke.util.j.c(v7_1, v8_1.toString());
                    v8_3 = v12_14;
                    v7_2 = v2_6;
                    v2_7 = (v6_8 - 1);
                    if (-1 < v2_7) {
                        Object v12_15 = com.yunke.helper.script.Script.a;
                        if (!v12_15.h()) {
                            v6_11 = v7_2.o(v2_7);
                            if ((v6_11 != 0) && (v6_11.isVisibleToUser())) {
                                if (v8_3.I0(v8_3.U(v6_11))) {
                                    if ((com.yunke.helper.script.wechat.WechatLastMessageScript.f.length() == 0) || (com.yunke.helper.script.wechat.WechatLastMessageScript.g.length() == 0)) {
                                        v0_4.a = v8_3;
                                        v0_4.b = v7_2;
                                        v0_4.c = v6_11;
                                        v0_4.d = v2_7;
                                        v0_4.g = 1;
                                        if (v8_3.u0(v6_11, v0_4) == v1_1) {
                                            return v1_1;
                                        } else {
                                            Object v12_35 = v8_3.P(v6_11.I(com.yunke.rpa.api.By.a.q("android.widget.TextView")));
                                            if ((!android.text.TextUtils.isEmpty(v12_35)) && (!v8_3.J0(v12_35))) {
                                                if ((!com.yunke.helper.utils.DateTimeFormatterUtil.a.p(v12_35)) && ((!kotlin.text.StringsKt.startsWith$default(v12_35, "刚刚", 0, 2, 0)) && ((!kotlin.text.StringsKt.startsWith$default(v12_35, "昨天", 0, 2, 0)) || (v12_35.length() >= 10)))) {
                                                    int v6_22 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_22);
                                                    if (!v6_22.contains(v12_35)) {
                                                        int v6_24 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_24);
                                                        v6_24.add(0, v12_35);
                                                        int v6_26 = com.yunke.helper.script.Script.a.n();
                                                        boolean v9_12 = new StringBuilder();
                                                        v9_12.append("小红书添加消息内容：");
                                                        v9_12.append(v12_35);
                                                        com.yunke.util.j.c(v6_26, v9_12.toString());
                                                        Object v12_37 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v12_37);
                                                        if (v12_37.size() < com.yunke.helper.script.wechat.WechatLastMessageScript.d) {
                                                            if (v2_7 == 0) {
                                                                if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v7_2)) {
                                                                    v12_14 = v8_3;
                                                                } else {
                                                                    return kotlin.Unit.INSTANCE;
                                                                }
                                                            }
                                                        } else {
                                                            return kotlin.Unit.INSTANCE;
                                                        }
                                                    } else {
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---小红书重复内容，舍弃---");
                                                        if (v2_7 == 0) {
                                                            if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v7_2)) {
                                                            } else {
                                                                return kotlin.Unit.INSTANCE;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    int v6_2 = com.yunke.helper.script.Script.a.n();
                                                    boolean v9_1 = new StringBuilder();
                                                    v9_1.append("小红书忽略时间字符串：");
                                                    v9_1.append(v12_35);
                                                    com.yunke.util.j.c(v6_2, v9_1.toString());
                                                    if (v2_7 == 0) {
                                                        if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v7_2)) {
                                                        } else {
                                                            return kotlin.Unit.INSTANCE;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int v6_4 = com.yunke.helper.script.Script.a.n();
                                                boolean v9_3 = new StringBuilder();
                                                v9_3.append("小红书过滤内容：");
                                                v9_3.append(v12_35);
                                                com.yunke.util.j.c(v6_4, v9_3.toString());
                                                if (v2_7 == 0) {
                                                    if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v7_2)) {
                                                    } else {
                                                        return kotlin.Unit.INSTANCE;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    com.yunke.util.j.c(v12_15.n(), "小红书是自己发的不处理");
                                    return kotlin.Unit.INSTANCE;
                                }
                            } else {
                                if (v2_7 == 0) {
                                    if (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(v7_2)) {
                                    } else {
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                            }
                        } else {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_7 = v0_4.d;
                v6_11 = ((com.yunke.rpa.uni.UiObject) v0_4.c);
                v7_2 = ((com.yunke.rpa.uni.UiObject) v0_4.b);
                v8_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v12_6);
            }
        }
        v2_7 += -1;
    }

    public static final synthetic Object t(com.yunke.helper.script.wechat.WechatLastMessageScript p0, boolean p1, kotlin.coroutines.Continuation p2)
    {
        return p0.o0(p1, p2);
    }

    private final Object t0(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$b0)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$b0(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$b0) p8);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$b0) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$b0) p8).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_1;
        Object v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.a = this;
            v0_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                v2_1 = this;
                v0_2.a = 0;
                v0_2.d = 2;
                if (v2_1.s0(v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        return 0;
    }

    public static final synthetic Object u(com.yunke.helper.script.wechat.WechatLastMessageScript p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.q0(p1, p2);
    }

    private final Object u0(com.yunke.rpa.uni.UiObject p12, kotlin.coroutines.Continuation p13)
    {
        StringBuilder v0_3;
        if (!(p13 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$c0)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatLastMessageScript$c0(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$c0) p13);
            String v1_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$c0) p13).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$c0) p13).d = (v1_3 - -2147483648);
            }
        }
        kotlin.Unit v12_2;
        com.yunke.helper.script.wechat.WechatLastMessageScript$c0 v4 = v0_3;
        int v13_1 = v4.b;
        StringBuilder v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v4.d;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(v13_1);
                String v1_2 = this.U(p12);
                if (v1_2 != null) {
                    v4.a = this;
                    v4.d = 1;
                    if (com.yunke.rpa.uni.UiObject.w(v1_2, 0, 0, v4, 2, 0) != v0_1) {
                        v12_2 = this;
                        v4.a = v12_2;
                        v4.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                            v4.a = 0;
                            v4.d = 3;
                            if (v12_2.Q(v4) != v0_1) {
                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                v4.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v4) == v0_1) {
                                    return v0_1;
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
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v1_1 == 1) {
                    v12_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v1_1 == 2) {
                        v12_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    } else {
                        if (v1_1 == 3) {
                            kotlin.ResultKt.throwOnFailure(v13_1);
                        } else {
                            if (v1_1 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_1);
                            }
                        }
                    }
                }
            }
        } catch (StringBuilder v0_4) {
            kotlin.Unit v12_12 = v0_4;
            int v13_6 = com.yunke.helper.script.Script.a.n();
            kotlin.Unit v12_13 = v12_12.getMessage();
            StringBuilder v0_7 = new StringBuilder();
            v0_7.append("小红书获取好友信息异常：");
            v0_7.append(v12_13);
            com.yunke.util.j.c(v13_6, v0_7.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object v(com.yunke.helper.script.wechat.WechatLastMessageScript p0, int p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.r0(p1, p2, p3);
    }

    private final Object v0(kotlin.coroutines.Continuation p9)
    {
        kotlin.Unit v9_9 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v9_9 != null) && (!v9_9.isEmpty())) {
            kotlin.Unit v9_2 = ((com.yunke.rpa.uni.UiObject) v9_9.get(0));
            if (v9_2.p() > 0) {
                int v2_2 = (v9_2.p() - 1);
                while (-1 < v2_2) {
                    String v0_3 = com.yunke.helper.script.Script.a;
                    if (!v0_3.h()) {
                        String v3_1 = v9_2.o(v2_2);
                        if (v3_1 != null) {
                            StringBuilder v4_0 = this.U(v3_1);
                            if (v4_0 != null) {
                                StringBuilder v4_2;
                                if (!this.I0(v4_0)) {
                                    v4_2 = "我";
                                } else {
                                    v4_2 = "对方";
                                }
                                String v3_3 = this.P(v3_1.I(com.yunke.rpa.api.By.a.q("android.widget.TextView")));
                                if ((!android.text.TextUtils.isEmpty(v3_3)) && (!this.J0(v3_3))) {
                                    String v5_4 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4);
                                    StringBuilder v6_2 = new StringBuilder();
                                    v6_2.append("nickname:");
                                    v6_2.append(v4_2);
                                    v6_2.append(",content:");
                                    v6_2.append(v3_3);
                                    v5_4.add(0, v6_2.toString());
                                    String v0_5 = v0_3.n();
                                    StringBuilder v4_6 = new StringBuilder();
                                    v4_6.append("小红书群添加消息内容：");
                                    v4_6.append(v3_3);
                                    com.yunke.util.j.c(v0_5, v4_6.toString());
                                }
                            }
                        }
                        v2_2--;
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
                kotlin.Unit v9_3 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v9_3);
                if (!v9_3.isEmpty()) {
                    kotlin.Unit v9_6 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v9_6);
                    v9_6.add("请从我的角度回复群聊消息，仅输出回复内容即可，不需要声明");
                }
                return kotlin.Unit.INSTANCE;
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public static final synthetic Object w(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s0(p1);
    }

    private final Object w0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$d0)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$d0(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$d0) p7);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$d0) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$d0) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = this.x0(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                Object v7_2 = ((String) v7_1);
                if (!android.text.TextUtils.isEmpty(v7_2)) {
                    com.yunke.helper.script.wechat.WechatLastMessageScript.g = v7_2;
                    com.yunke.helper.script.wechat.WechatLastMessageScript.f = v7_2;
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v2_1.v0(v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return "获取群聊名称失败";
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return 0;
    }

    public static final synthetic Object x(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t0(p1);
    }

    private final Object x0(kotlin.coroutines.Continuation p14)
    {
        String v0_9;
        if (!(p14 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$e0)) {
            v0_9 = new com.yunke.helper.script.wechat.WechatLastMessageScript$e0(this, p14);
        } else {
            v0_9 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$e0) p14);
            com.yunke.helper.script.wechat.WechatLastMessageScript v1_9 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$e0) p14).d;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$e0) p14).d = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatLastMessageScript v1_13;
        com.yunke.helper.script.wechat.WechatLastMessageScript$e0 v4 = v0_9;
        Object v14_6 = v4.b;
        String v0_7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatLastMessageScript v1_5 = v4.d;
        try {
            if (v1_5 == null) {
                kotlin.ResultKt.throwOnFailure(v14_6);
                Object v14_10 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
                if (v14_10 != null) {
                    if (!v14_10.isEmpty()) {
                        Object v14_12 = ((com.yunke.rpa.uni.UiObject) v14_10.get(0));
                        com.yunke.helper.script.wechat.WechatLastMessageScript v1_11 = (v14_12.p() - 1);
                        while (-1 < v1_11) {
                            int v3_1 = v14_12.o(v1_11);
                            if (v3_1 != 0) {
                                if (v3_1.isVisibleToUser()) {
                                    int v3_2 = this.U(v3_1);
                                    if (this.I0(v3_2)) {
                                        com.yunke.helper.script.wechat.WechatLastMessageScript v1_12 = v3_2;
                                        if (v1_12 != null) {
                                            v4.a = this;
                                            v4.d = 1;
                                            if (com.yunke.rpa.uni.UiObject.w(v1_12, 0, 0, v4, 2, 0) != v0_7) {
                                                v1_13 = this;
                                                v4.a = v1_13;
                                                v4.d = 2;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_7) {
                                                    v4.a = 0;
                                                    v4.d = 3;
                                                    v14_6 = v1_13.Q(v4);
                                                    if (v14_6 != v0_7) {
                                                        Object v14_15 = ((String) v14_6);
                                                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                        v4.a = v14_15;
                                                        v4.d = 4;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_7) {
                                                            return v14_15;
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return "";
                                        }
                                    }
                                }
                            } else {
                            }
                            v1_11--;
                        }
                        v1_12 = 0;
                    } else {
                        return "";
                    }
                } else {
                    return "";
                }
            } else {
                if (v1_5 == 1) {
                    v1_13 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v14_6);
                } else {
                    if (v1_5 == 2) {
                        v1_13 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v14_6);
                    } else {
                        if (v1_5 == 3) {
                            kotlin.ResultKt.throwOnFailure(v14_6);
                        } else {
                            if (v1_5 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                String v0_3 = ((String) v4.a);
                                kotlin.ResultKt.throwOnFailure(v14_6);
                                return v0_3;
                            }
                        }
                    }
                }
            }
        } catch (String v0_4) {
            Object v14_3 = v0_4;
            String v0_6 = com.yunke.helper.script.Script.a.n();
            Object v14_4 = v14_3.getMessage();
            com.yunke.helper.script.wechat.WechatLastMessageScript v1_4 = new StringBuilder();
            v1_4.append("小红书获取好友名称异常：");
            v1_4.append(v14_4);
            com.yunke.util.j.c(v0_6, v1_4.toString());
            return "";
        }
        return v0_7;
    }

    public static final synthetic Object y(com.yunke.helper.script.wechat.WechatLastMessageScript p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.u0(p1, p2);
    }

    private final Object y0(int p7, kotlin.coroutines.Continuation p8)
    {
        Boolean v8_12 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v8_12 != null) && (!v8_12.isEmpty())) {
            Boolean v8_2 = ((com.yunke.rpa.uni.UiObject) v8_12.get(0));
            if (v8_2.p() > 0) {
                kotlin.Pair v1_2 = (v8_2.p() - 1);
                while (-1 < v1_2) {
                    String v3_3 = v8_2.o(v1_2);
                    if (v3_3 != null) {
                        int v4_0 = v3_3.l();
                        if ((v4_0.top < p7) && (v4_0.bottom > p7)) {
                            String v7_3 = this.U(v3_3);
                            if (v7_3 != null) {
                                String v7_5;
                                if (!this.I0(v7_3)) {
                                    v7_5 = "我";
                                } else {
                                    v7_5 = "对方";
                                }
                                Boolean v8_8 = this.P(v3_3.I(com.yunke.rpa.api.By.a.q("android.widget.TextView")));
                                if (!android.text.TextUtils.isEmpty(v8_8)) {
                                    Boolean v0_3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    StringBuilder v2_2 = new StringBuilder();
                                    v2_2.append("nickname:");
                                    v2_2.append(v7_5);
                                    v2_2.append(",content:");
                                    v2_2.append(v8_8);
                                    return new kotlin.Pair(v0_3, v2_2.toString());
                                } else {
                                    return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "该聊天类型暂不支持");
                                }
                            } else {
                                return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "该类型暂不支持");
                            }
                        }
                    }
                    v1_2--;
                }
                return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "暂未找到聊天内容");
            } else {
                return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "聊天列表为空");
            }
        } else {
            return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "聊天列表为空");
        }
    }

    public static final synthetic Object z(com.yunke.helper.script.wechat.WechatLastMessageScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.v0(p1);
    }

    private final Object z0(int p10, int p11, kotlin.coroutines.Continuation p12)
    {
        boolean v0_2;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$f0)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$f0(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$f0) p12);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$f0) p12).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$f0) p12).f = (v1_2 - -2147483648);
            }
        }
        String v11_2;
        String v11_5;
        Object v12_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_2.f;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v0_2.a = this;
            v0_2.c = p10;
            v0_2.f = 1;
            v12_1 = this.y0(p11, v0_2);
            if (v12_1 != v1_1) {
                v11_2 = this;
                Object v12_2 = ((kotlin.Pair) v12_1);
                boolean v2_2 = com.yunke.helper.script.Script.a.n();
                String v4_1 = v12_2.getFirst();
                Object v5 = v12_2.getSecond();
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append("---小红书单条结果");
                v6_1.append(v4_1);
                v6_1.append("----内容--");
                v6_1.append(v5);
                com.yunke.util.j.c(v2_2, v6_1.toString());
                if ((!((Boolean) v12_2.getFirst()).booleanValue()) || (android.text.TextUtils.isEmpty(((CharSequence) v12_2.getSecond())))) {
                    return v12_2.getSecond();
                } else {
                    v0_2.a = v11_2;
                    v0_2.b = v12_2;
                    v0_2.c = p10;
                    v0_2.f = 2;
                    String v11_4 = v11_2.x0(v0_2);
                    if (v11_4 != v1_1) {
                        v12_1 = v11_4;
                        v11_5 = v12_2;
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p10 = v0_2.c;
                v11_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p10 = v0_2.c;
                    v11_5 = ((kotlin.Pair) v0_2.b);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                }
            }
        }
        Object v12_3 = ((String) v12_1);
        if (!android.text.TextUtils.isEmpty(v12_3)) {
            com.yunke.helper.script.wechat.WechatLastMessageScript.g = v12_3;
            com.yunke.helper.script.wechat.WechatLastMessageScript.f = v12_3;
            int v10_7 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
            if (v10_7 != 0) {
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_7.add(v11_5.getSecond()));
            }
            return 0;
        } else {
            if (p10 != 3) {
                return "获取好友名称失败";
            } else {
                return "获取群聊名称失败";
            }
        }
    }

    public final Object I(com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.script.wechat.WechatLastMessageScript$chattingAnalysis$2(p4, 0), p5);
    }

    public final Object N0(java.util.List p6, int p7, kotlin.coroutines.Continuation p8)
    {
        if (p7 == 0) {
            return this.P0(p6, p8);
        } else {
            String v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p6, 10));
            Object v6_1 = p6.iterator();
            while (v6_1.hasNext()) {
                String v3_2;
                String v1_3 = ((com.yunke.helper.entity.LastMessageMqttItemEntity) v6_1.next());
                com.yunke.common.net.entity.MaterialMsgsEntity v2_1 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getAnswer_type(), "4")) {
                    v3_2 = v1_3.getAnswer_type();
                } else {
                    v3_2 = "5";
                }
                v2_1.setType(v3_2);
                v2_1.setContent(v1_3.getAnswer());
                v2_1.setDesc(v1_3.getFile_url());
                v0_2.add(v2_1);
            }
            return com.yunke.helper.script.ChatContentScript.a.k(com.yunke.util.GsonUtils.a.d(v0_2), p7, p8);
        }
    }

    public final Object Q0(int p19, int p20, int p21, kotlin.coroutines.Continuation p22)
    {
        com.yunke.helper.script.wechat.WechatLastMessageScript$k0 v4_1;
        String v1_0 = p19;
        if (!(p22 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$k0)) {
            v4_1 = new com.yunke.helper.script.wechat.WechatLastMessageScript$k0(this, p22);
        } else {
            v4_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$k0) p22);
            Object v5_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$k0) p22).h;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$k0) p22).h = (v5_2 - -2147483648);
            }
        }
        Object v2_1;
        String v1_5;
        com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody v10_4;
        Object v2_21;
        com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody v10_0;
        Object v3_4;
        Object v6_8;
        String v1_2;
        Object v2_4;
        com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody v10_6;
        Object v3_0 = v4_1.f;
        Object v5_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v3_0);
                if (com.yunke.helper.util.g.P()) {
                    Object v3_19 = com.yunke.helper.script.Script.a.n();
                    Object v6_12 = new StringBuilder();
                    v6_12.append("--type");
                    v6_12.append(p19);
                    v6_12.append("--platform");
                    v6_12.append(p21);
                    com.yunke.util.j.c(v3_19, v6_12.toString());
                    v4_1.a = this;
                    v4_1.c = p19;
                    v4_1.d = p20;
                    v4_1.e = p21;
                    v4_1.h = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v4_1) != v5_1) {
                        v3_4 = p21;
                        v2_21 = p20;
                        v10_6 = this;
                        com.yunke.helper.script.wechat.WechatLastMessageScript.j = v3_4;
                        v10_0 = v10_6.A0();
                        if (v3_4 == null) {
                            if (v1_0 == 1) {
                                v4_1.a = v10_0;
                                v4_1.c = v3_4;
                                v4_1.h = 2;
                                String v1_1 = v10_0.e0(v4_1);
                                if (v1_1 != v5_1) {
                                    v3_0 = v1_1;
                                    v1_2 = v3_4;
                                    v2_1 = v10_0;
                                    Object v3_1 = ((String) v3_0);
                                    if (v3_1 == null) {
                                        Object v3_8 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_8);
                                        if (v3_8.size() > 0) {
                                            Object v3_12;
                                            Object v3_11 = com.yunke.helper.script.Script.a.n();
                                            com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody v10_2 = new StringBuilder();
                                            v10_2.append("--friendWxid");
                                            v10_2.append(com.yunke.helper.script.wechat.WechatLastMessageScript.f);
                                            v10_2.append("--friendName");
                                            v10_2.append(com.yunke.helper.script.wechat.WechatLastMessageScript.g);
                                            com.yunke.util.j.c(v3_11, v10_2.toString());
                                            if (v1_2 != 3) {
                                                v3_12 = com.yunke.helper.script.wechat.WechatLastMessageScript.f;
                                            } else {
                                                v3_12 = com.yunke.helper.script.wechat.WechatLastMessageScript.g;
                                            }
                                            v6_8 = v3_12;
                                            if (v6_8.length() != 0) {
                                                int v8_3;
                                                Object v3_15 = new com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody();
                                                v3_15.setAnalysisType("24");
                                                java.util.List v9_1 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                if (v9_1 == null) {
                                                    v8_3 = 0;
                                                } else {
                                                    v8_3 = kotlin.collections.CollectionsKt.joinToString$default(v9_1, ",", 0, 0, 0, 0, 0, 62, 0);
                                                }
                                                v3_15.setContent(v8_3);
                                                v3_15.setThirdFriendId(v6_8);
                                                v3_15.setThirdFriendNickName(com.yunke.helper.script.wechat.WechatLastMessageScript.g);
                                                v4_1.a = v6_8;
                                                v4_1.b = v3_15;
                                                v4_1.c = v1_2;
                                                v4_1.h = 8;
                                                Object v2_9 = v2_1.I(v3_15, v4_1);
                                                if (v2_9 != v5_1) {
                                                    v10_4 = v3_15;
                                                    v3_0 = v2_9;
                                                    int v12_1 = v1_2;
                                                    java.util.List v9_2 = v6_8;
                                                    int v11_3 = ((kotlin.Pair) v3_0);
                                                    if (((Boolean) v11_3.getFirst()).booleanValue()) {
                                                        com.yunke.util.TaskGlobalTimesManager.a.m("key_last_message", System.currentTimeMillis());
                                                        String v1_13 = kotlinx.coroutines.Dispatchers.getMain();
                                                        int v8_7 = new com.yunke.helper.script.wechat.WechatLastMessageScript$l0(v9_2, v10_4, v11_3, v12_1, 0);
                                                        v4_1.a = 0;
                                                        v4_1.b = 0;
                                                        v4_1.h = 9;
                                                        if (kotlinx.coroutines.BuildersKt.withContext(v1_13, v8_7, v4_1) != v5_1) {
                                                            return "";
                                                        } else {
                                                        }
                                                    } else {
                                                        return v11_3.getSecond();
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return "获取客户信息失败";
                                            }
                                        } else {
                                            return "没有用户的最新消息";
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                }
                            } else {
                                if (v1_0 == 2) {
                                    v4_1.a = v10_0;
                                    v4_1.c = v3_4;
                                    v4_1.h = 3;
                                    String v1_3 = v10_0.g0(v4_1);
                                    if (v1_3 != v5_1) {
                                        v3_0 = v1_3;
                                        v1_2 = v3_4;
                                        v2_1 = v10_0;
                                        Object v3_2 = ((String) v3_0);
                                        if (v3_2 == null) {
                                        } else {
                                            return v3_2;
                                        }
                                    } else {
                                    }
                                } else {
                                    if ((v1_0 == 3) || (v1_0 == 4)) {
                                        v4_1.a = v10_0;
                                        v4_1.c = v3_4;
                                        v4_1.h = 4;
                                        String v1_4 = v10_0.j0(v1_0, v2_21, v4_1);
                                        if (v1_4 != v5_1) {
                                            v3_0 = v1_4;
                                            v1_5 = v3_4;
                                            v2_4 = v10_0;
                                            Object v3_3 = ((String) v3_0);
                                            if (v3_3 == null) {
                                                v3_4 = v1_5;
                                                v10_0 = v2_4;
                                                v1_2 = v3_4;
                                                v2_1 = v10_0;
                                            } else {
                                                return v3_3;
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                }
                            }
                        } else {
                            if (v3_4 == 1) {
                                v4_1.a = v10_0;
                                v4_1.c = v3_4;
                                v4_1.h = 5;
                                String v1_6 = v10_0.K0(v1_0, v2_21, v4_1);
                                if (v1_6 != v5_1) {
                                    v3_0 = v1_6;
                                    v1_2 = v3_4;
                                    v2_1 = v10_0;
                                    Object v3_5 = ((String) v3_0);
                                    if (v3_5 == null) {
                                    } else {
                                        return v3_5;
                                    }
                                } else {
                                }
                            } else {
                                if (v3_4 == 2) {
                                    v4_1.a = v10_0;
                                    v4_1.c = v3_4;
                                    v4_1.h = 6;
                                    String v1_7 = v10_0.M0(v1_0, v2_21, v4_1);
                                    if (v1_7 != v5_1) {
                                        v3_0 = v1_7;
                                        v1_2 = v3_4;
                                        v2_1 = v10_0;
                                        Object v3_6 = ((String) v3_0);
                                        if (v3_6 == null) {
                                        } else {
                                            return v3_6;
                                        }
                                    } else {
                                    }
                                } else {
                                    if (v3_4 == 3) {
                                        v4_1.a = v10_0;
                                        v4_1.c = v3_4;
                                        v4_1.h = 7;
                                        String v1_8 = v10_0.L0(v1_0, v2_21, v4_1);
                                        if (v1_8 != v5_1) {
                                            v3_0 = v1_8;
                                            v1_2 = v3_4;
                                            v2_1 = v10_0;
                                            Object v3_7 = ((String) v3_0);
                                            if (v3_7 == null) {
                                            } else {
                                                return v3_7;
                                            }
                                        } else {
                                        }
                                    } else {
                                        return "未知平台";
                                    }
                                }
                            }
                        }
                    } else {
                    }
                } else {
                    com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                    return "当前系统不适配，请联系管理员";
                }
            case 1:
                String v1_23 = v4_1.e;
                v2_21 = v4_1.d;
                Object v6_10 = v4_1.c;
                v10_6 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                v3_4 = v1_23;
                v1_0 = v6_10;
                break;
            case 2:
                v1_2 = v4_1.c;
                v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 3:
                v1_2 = v4_1.c;
                v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 4:
                v1_5 = v4_1.c;
                v2_4 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 5:
                v1_2 = v4_1.c;
                v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 6:
                v1_2 = v4_1.c;
                v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 7:
                v1_2 = v4_1.c;
                v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                break;
            case 8:
                v1_2 = v4_1.c;
                Object v2_12 = ((com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody) v4_1.b);
                v6_8 = ((String) v4_1.a);
                kotlin.ResultKt.throwOnFailure(v3_0);
                v10_4 = v2_12;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v3_0);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v5_1;
    }

    public final Object R(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$g)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatLastMessageScript$g(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$g) p5);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$g) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$g) p5).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Pair v5_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            com.yunke.helper.script.wechat.WechatLastMessageScript.g = "";
            com.yunke.helper.script.wechat.WechatLastMessageScript.f = "";
            v0_3.c = 1;
            v5_1 = this.b0(v0_3);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        return kotlin.TuplesKt.to(((String) v5_1), com.yunke.helper.script.wechat.WechatLastMessageScript.f);
    }

    public final Object V(kotlin.coroutines.Continuation p21)
    {
        String v2_1;
        if (!(p21 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$h)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatLastMessageScript$h(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$h) p21);
            Object v3_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$h) p21).h;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$h) p21).h = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatLastMessageScript v13_10;
        kotlin.Unit v12_5;
        int v4_0;
        kotlin.Unit v1_3;
        com.yunke.helper.script.Script v21_1;
        int v14_7;
        int v4_2;
        int v6_1;
        kotlin.Unit v12_4;
        kotlin.Unit v1_2 = v2_1.f;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_6 = -1;
        switch (v2_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                kotlin.Unit v1_42 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                int v4_6 = com.yunke.helper.util.WechatUI.ID_CHAT_LIST;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "ID_CHAT_LIST");
                kotlin.Unit v1_1 = v1_42.V(v4_6);
                v2_1.a = this;
                v2_1.h = 1;
                v1_2 = v1_1.l0(2000, v2_1);
                if (v1_2 != v3_1) {
                    v4_0 = this;
                    v1_3 = ((com.yunke.rpa.uni.UiObject) v1_2);
                    if ((v1_3 != null) && (v1_3.getChildCount() > 0)) {
                        kotlin.Unit v12_2 = com.yunke.helper.script.Script.a.n();
                        com.yunke.helper.script.wechat.WechatLastMessageScript v13_0 = v1_3.getChildCount();
                        int v14_1 = new StringBuilder();
                        v14_1.append("--rv.childCount--");
                        v14_1.append(v13_0);
                        com.yunke.util.j.c(v12_2, v14_1.toString());
                        v12_4 = (v1_3.getChildCount() - 1);
                        while (v5_6 < v12_4) {
                            v6_1 = v1_3.o(v12_4);
                            if (v6_1 != 0) {
                                com.yunke.helper.script.wechat.WechatLastMessageScript v13_2 = com.yunke.helper.script.Script.a;
                                int v14_2 = v13_2.n();
                                int v15_2 = new StringBuilder();
                                v21_1 = v5_6;
                                v15_2.append("---index--");
                                v15_2.append(v12_4);
                                com.yunke.util.j.c(v14_2, v15_2.toString());
                                int v5_8 = v6_1.N(com.yunke.rpa.api.By.a.q("ImageView").x("头像"));
                                if (v5_8 != 0) {
                                    if (v5_8.l().left <= 200) {
                                        if ((com.yunke.helper.script.wechat.WechatLastMessageScript.f.length() != 0) && (com.yunke.helper.script.wechat.WechatLastMessageScript.g.length() != 0)) {
                                            int v5_16 = com.yunke.rpa.api.By.a.q("TextView");
                                            com.yunke.helper.script.wechat.WechatLastMessageScript v13_12 = com.yunke.helper.util.WechatUI.ID_SEND_KEYS_NEWS;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_12, "ID_SEND_KEYS_NEWS");
                                            int v5_18 = v6_1.N(v5_16.V(v13_12));
                                            if (v5_18 != 0) {
                                                int v5_20;
                                                int v5_19 = v5_18.getText();
                                                if (v5_19 == 0) {
                                                    v5_20 = 0;
                                                } else {
                                                    v5_20 = v5_19.toString();
                                                }
                                                if (v5_20 == 0) {
                                                    v5_20 = "";
                                                }
                                                if (v5_20.length() != 0) {
                                                    if (v12_4 == null) {
                                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.wechat.WechatLastMessageScript.e, v5_20)) || (!v4_0.D0())) {
                                                            com.yunke.helper.script.wechat.WechatLastMessageScript.e = v5_20;
                                                        } else {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--到达顶部，终止--");
                                                            return kotlin.Unit.INSTANCE;
                                                        }
                                                    }
                                                    if (!v4_0.H0(v5_20)) {
                                                        int v6_9 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_9);
                                                        if (!v6_9.contains(v5_20)) {
                                                            int v6_11 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_11);
                                                            v6_11.add(0, v5_20);
                                                            int v6_13 = com.yunke.helper.script.Script.a.n();
                                                            com.yunke.helper.script.wechat.WechatLastMessageScript v13_16 = new StringBuilder();
                                                            v13_16.append("添加消息内容：");
                                                            v13_16.append(v5_20);
                                                            com.yunke.util.j.c(v6_13, v13_16.toString());
                                                            int v5_22 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_22);
                                                            if (v5_22.size() < com.yunke.helper.script.wechat.WechatLastMessageScript.d) {
                                                            } else {
                                                                return kotlin.Unit.INSTANCE;
                                                            }
                                                        } else {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---重复内容，舍弃---");
                                                        }
                                                    } else {
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "当前是语音类型，过滤");
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            v2_1.a = v4_0;
                                            v2_1.b = v1_3;
                                            v2_1.c = v6_1;
                                            v2_1.d = v5_8;
                                            v2_1.e = v12_4;
                                            v2_1.h = 2;
                                            if (kotlinx.coroutines.DelayKt.delay(500, v2_1) != v3_1) {
                                                v13_10 = v4_0;
                                                v14_7 = v5_8;
                                                v4_2 = v12_4;
                                                v12_5 = v1_3;
                                                v2_1.a = v13_10;
                                                v2_1.b = v12_5;
                                                v2_1.c = v6_1;
                                                v2_1.d = 0;
                                                v2_1.e = v4_2;
                                                v2_1.h = 3;
                                                String v17 = v2_1;
                                                if (com.yunke.rpa.uni.UiObject.w(v14_7, 0, 0, v17, 3, 0) != v3_1) {
                                                    v2_1 = v17;
                                                    v2_1.a = v13_10;
                                                    v2_1.b = v12_5;
                                                    v2_1.c = v6_1;
                                                    v2_1.e = v4_2;
                                                    v2_1.h = 4;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                        int v5_9 = com.yunke.helper.util.WechatUI.ID_WECHAT_ID;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_9, "ID_WECHAT_ID");
                                                        kotlin.Unit v1_17 = com.yunke.rpa.api.By.a.X(v5_9);
                                                        v2_1.a = v13_10;
                                                        v2_1.b = v12_5;
                                                        v2_1.c = v6_1;
                                                        v2_1.e = v4_2;
                                                        v2_1.h = 5;
                                                        if (v1_17.l0(3000, v2_1) != v3_1) {
                                                            kotlin.Unit v1_19 = b3.e.h();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_19, "getFriendWxid()");
                                                            com.yunke.helper.script.wechat.WechatLastMessageScript.f = v1_19;
                                                            kotlin.Unit v1_20 = b3.e.e();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_20, "getFriendName()");
                                                            com.yunke.helper.script.wechat.WechatLastMessageScript.g = v1_20;
                                                            com.yunke.rpa.api.By.a.f();
                                                            v2_1.a = v13_10;
                                                            v2_1.b = v12_5;
                                                            v2_1.c = v6_1;
                                                            v2_1.e = v4_2;
                                                            v2_1.h = 6;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                                kotlin.Unit v1_25 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                                                                int v5_13 = com.yunke.helper.util.WechatUI.ID_CHAT_LIST;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_13, "ID_CHAT_LIST");
                                                                kotlin.Unit v1_26 = v1_25.V(v5_13);
                                                                v2_1.a = v13_10;
                                                                v2_1.b = v12_5;
                                                                v2_1.c = v6_1;
                                                                v2_1.e = v4_2;
                                                                v2_1.h = 7;
                                                                if (v1_26.l0(2000, v2_1) != v3_1) {
                                                                    v1_3 = v12_5;
                                                                    v12_4 = v4_2;
                                                                    v4_0 = v13_10;
                                                                } else {
                                                                    return v3_1;
                                                                }
                                                            } else {
                                                                return v3_1;
                                                            }
                                                        } else {
                                                            return v3_1;
                                                        }
                                                    } else {
                                                        return v3_1;
                                                    }
                                                } else {
                                                    return v3_1;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    } else {
                                        com.yunke.util.j.c(v13_2.n(), "是自己发的不处理");
                                        return kotlin.Unit.INSTANCE;
                                    }
                                } else {
                                    int v5_28 = v13_2.n();
                                    int v14_13 = new StringBuilder();
                                    v14_13.append("---头像为空，不处理---");
                                    v14_13.append(com.yunke.helper.script.wechat.WechatLastMessageScript.i);
                                    com.yunke.util.j.c(v5_28, v14_13.toString());
                                    if (!v4_0.E0()) {
                                    } else {
                                        com.yunke.util.j.c(v13_2.n(), "--头像错误数上限，终止--");
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                            } else {
                                v21_1 = v5_6;
                            }
                        }
                        int v5_0 = com.yunke.helper.script.Script.a;
                        com.yunke.util.j.c(v5_0.n(), "----准备滑动---");
                        if (!v1_3.z0()) {
                            com.yunke.util.j.c(v5_0.n(), "---到达聊天界面底部---");
                            return kotlin.Unit.INSTANCE;
                        } else {
                            v2_1.a = v4_0;
                            v2_1.b = 0;
                            v2_1.c = 0;
                            v2_1.h = 8;
                            if (kotlinx.coroutines.DelayKt.delay(1300, v2_1) != v3_1) {
                                v2_1.a = 0;
                                v2_1.h = 9;
                                if (v4_0.V(v2_1) != v3_1) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
                                    return v3_1;
                                }
                            } else {
                                return v3_1;
                            }
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---RecyclerView为空或无数据---");
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return v3_1;
                }
            case 1:
                v4_0 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 2:
                v4_2 = v2_1.e;
                int v6_24 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                kotlin.Unit v12_12 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                com.yunke.helper.script.wechat.WechatLastMessageScript v13_22 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                int v14_15 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_7 = v6_24;
                v6_1 = v12_12;
                v12_5 = v13_22;
                v13_10 = v14_15;
                v21_1 = -1;
                break;
            case 3:
                v4_2 = v2_1.e;
                v6_1 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                v12_5 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                v13_10 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = -1;
                break;
            case 4:
                v4_2 = v2_1.e;
                v6_1 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                v12_5 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                v13_10 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = -1;
                break;
            case 5:
                v4_2 = v2_1.e;
                v6_1 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                v12_5 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                v13_10 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = -1;
                break;
            case 6:
                v4_2 = v2_1.e;
                v6_1 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                v12_5 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                v13_10 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = -1;
                break;
            case 7:
                v4_2 = v2_1.e;
                v6_1 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                v12_5 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                v13_10 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v21_1 = -1;
                break;
            case 8:
                v4_0 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return kotlin.Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v12_4--;
        v5_6 = v21_1;
    }

    public final Object e0(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$o)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$o(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$o) p10);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$o) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$o) p10).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_5;
        Object v10_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Object v10_3 = com.yunke.rpa.api.By.a.q("TextView");
            com.yunke.helper.script.wechat.WechatLastMessageScript v2_2 = com.yunke.helper.util.WechatUI.ID_CHATTING_TITLE_COMPANY;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "ID_CHATTING_TITLE_COMPANY");
            if (v10_3.V(v2_2).P(10) == null) {
                Object v10_6 = com.yunke.helper.script.util.WechatChattingManager.a;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_6.Q(), "文件传输助手")) {
                    v0_2.a = this;
                    v0_2.d = 1;
                    if (v10_6.c0(v0_2) != v1_1) {
                        v2_5 = this;
                        v0_2.a = v2_5;
                        v0_2.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                            v0_2.a = 0;
                            v0_2.d = 3;
                            if (v2_5.V(v0_2) == v1_1) {
                                return v1_1;
                            }
                        }
                    }
                } else {
                    return "分析失败，文件传输助手不属于私聊，请选择私聊记录";
                }
            } else {
                return "分析失败，暂不支持企业微信好友";
            }
        } else {
            if (v2_0 == 1) {
                v2_5 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    v2_5 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    }
                }
            }
        }
        return 0;
    }

    public final Object f0(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$p)) {
            v0_4 = new com.yunke.helper.script.wechat.WechatLastMessageScript$p(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$p) p15);
            int v1_3 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$p) p15).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$p) p15).d = (v1_3 - -2147483648);
            }
        }
        String v0_5;
        kotlin.Unit v15_1 = v0_4.b;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_3 = v0_4.d;
        if (v2_3 == null) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            kotlin.Unit v15_8 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
            String v2_9 = com.yunke.helper.util.WechatUI.ID_CHAT_LIST;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "ID_CHAT_LIST");
            kotlin.Unit v15_9 = v15_8.V(v2_9);
            v0_4.a = this;
            v0_4.d = 1;
            v15_1 = v15_9.l0(2000, v0_4);
            if (v15_1 != v1_1) {
                v0_5 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_5 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
            }
        }
        kotlin.Unit v15_12 = ((com.yunke.rpa.uni.UiObject) v15_1);
        if ((v15_12 != null) && (v15_12.getChildCount() > 0)) {
            int v1_6 = com.yunke.helper.script.Script.a.n();
            String v2_11 = v15_12.getChildCount();
            StringBuilder v4_11 = new StringBuilder();
            v4_11.append("--rv.childCount--");
            v4_11.append(v2_11);
            com.yunke.util.j.c(v1_6, v4_11.toString());
            int v1_2 = (v15_12.getChildCount() - 1);
            while (-1 < v1_2) {
                String v2_14 = v15_12.o(v1_2);
                if (v2_14 != null) {
                    String v3_4 = com.yunke.helper.script.Script.a;
                    StringBuilder v4_12 = v3_4.n();
                    String v5_12 = new StringBuilder();
                    v5_12.append("---index--");
                    v5_12.append(v1_2);
                    com.yunke.util.j.c(v4_12, v5_12.toString());
                    StringBuilder v4_13 = com.yunke.rpa.api.By.a;
                    String v5_0 = v2_14.N(v4_13.q("ImageView").x("头像"));
                    if (v5_0 != null) {
                        String v5_4;
                        String v7_0 = String.valueOf(v5_0.F());
                        if (v5_0.l().left <= 200) {
                            v5_4 = v7_0.substring(0, kotlin.text.StringsKt.lastIndexOf$default(v7_0, "头像", 0, 0, 6, 0));
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "this as java.lang.String…ing(startIndex, endIndex)");
                        } else {
                            v5_4 = "我";
                        }
                        StringBuilder v6_3 = v3_4.n();
                        String v7_2 = new StringBuilder();
                        v7_2.append("当前姓名：");
                        v7_2.append(v5_4);
                        com.yunke.util.j.c(v6_3, v7_2.toString());
                        StringBuilder v4_0 = v4_13.q("TextView");
                        StringBuilder v6_5 = com.yunke.helper.util.WechatUI.ID_SEND_KEYS_NEWS;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "ID_SEND_KEYS_NEWS");
                        String v2_0 = v2_14.N(v4_0.V(v6_5));
                        if (v2_0 != null) {
                            String v2_2;
                            String v2_1 = v2_0.getText();
                            if (v2_1 == null) {
                                v2_2 = 0;
                            } else {
                                v2_2 = v2_1.toString();
                            }
                            if (v2_2 == null) {
                                v2_2 = "";
                            }
                            if (!v0_5.H0(v2_2)) {
                                StringBuilder v4_3 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_3);
                                StringBuilder v6_7 = new StringBuilder();
                                v6_7.append("nickname:");
                                v6_7.append(v5_4);
                                v6_7.append(",content:");
                                v6_7.append(v2_2);
                                v4_3.add(0, v6_7.toString());
                                String v3_1 = v3_4.n();
                                StringBuilder v4_5 = new StringBuilder();
                                v4_5.append("添加消息内容：");
                                v4_5.append(v2_2);
                                com.yunke.util.j.c(v3_1, v4_5.toString());
                            } else {
                                com.yunke.util.j.c(v3_4.n(), "当前是语音类型，过滤");
                            }
                        }
                    } else {
                        String v2_6 = v3_4.n();
                        String v5_9 = new StringBuilder();
                        v5_9.append("---头像为空，不处理---");
                        v5_9.append(com.yunke.helper.script.wechat.WechatLastMessageScript.i);
                        com.yunke.util.j.c(v2_6, v5_9.toString());
                        if (v0_5.E0()) {
                            com.yunke.util.j.c(v3_4.n(), "--头像错误数上限，终止--");
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
                v1_2--;
            }
            kotlin.Unit v15_13 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v15_13);
            if (!v15_13.isEmpty()) {
                kotlin.Unit v15_15 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v15_15);
                v15_15.add("请从我的角度回复群聊消息，仅输出回复内容即可，不需要声明");
            }
            return kotlin.Unit.INSTANCE;
        } else {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---RecyclerView为空或无数据---");
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object g0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$q)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$q(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$q) p7);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$q) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$q) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatLastMessageScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = this.h0(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                Object v7_2 = ((String) v7_1);
                if (!android.text.TextUtils.isEmpty(v7_2)) {
                    com.yunke.helper.script.wechat.WechatLastMessageScript.g = v7_2;
                    com.yunke.helper.script.wechat.WechatLastMessageScript.f = v7_2;
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v2_1.f0(v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return "获取群聊名称失败";
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return 0;
    }

    public final Object h0(kotlin.coroutines.Continuation p3)
    {
        String v3_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        if (v3_2 != null) {
            if (v3_2.getText() != null) {
                return v3_2.getText().toString();
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    public final Object i0(int p11, kotlin.coroutines.Continuation p12)
    {
        kotlin.Pair v0_8;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$r)) {
            v0_8 = new com.yunke.helper.script.wechat.WechatLastMessageScript$r(this, p12);
        } else {
            v0_8 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$r) p12);
            Boolean v1_6 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$r) p12).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$r) p12).d = (v1_6 - -2147483648);
            }
        }
        String v12_5 = v0_8.b;
        Boolean v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_2 = v0_8.d;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v12_5);
            String v12_12 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
            StringBuilder v2_4 = com.yunke.helper.util.WechatUI.ID_CHAT_LIST;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "ID_CHAT_LIST");
            String v12_13 = v12_12.V(v2_4);
            v0_8.a = p11;
            v0_8.d = 1;
            v12_5 = v12_13.l0(2000, v0_8);
            if (v12_5 == v1_4) {
                return v1_4;
            }
        } else {
            if (v2_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p11 = v0_8.a;
                kotlin.ResultKt.throwOnFailure(v12_5);
            }
        }
        String v12_15 = ((com.yunke.rpa.uni.UiObject) v12_5);
        if ((v12_15 != null) && (v12_15.getChildCount() > 0)) {
            Boolean v1_9 = com.yunke.helper.script.Script.a.n();
            StringBuilder v2_6 = v12_15.getChildCount();
            String v4_4 = new StringBuilder();
            v4_4.append("--rv.childCount--");
            v4_4.append(v2_6);
            com.yunke.util.j.c(v1_9, v4_4.toString());
            Boolean v1_5 = (v12_15.getChildCount() - 1);
            while (-1 < v1_5) {
                StringBuilder v2_9 = v12_15.o(v1_5);
                if (v2_9 != null) {
                    String v4_5 = v2_9.l();
                    if ((v4_5.top < p11) && (v4_5.bottom > p11)) {
                        String v11_16 = com.yunke.rpa.api.By.a;
                        String v12_20 = v2_9.N(v11_16.q("ImageView").x("头像"));
                        if (v12_20 != null) {
                            String v11_17 = v11_16.q("TextView");
                            Boolean v1_13 = com.yunke.helper.util.WechatUI.ID_SEND_KEYS_NEWS;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_13, "ID_SEND_KEYS_NEWS");
                            String v11_1 = v2_9.N(v11_17.V(v1_13));
                            if (v11_1 != null) {
                                String v12_4;
                                String v4_0 = String.valueOf(v12_20.F());
                                if (v12_20.l().left <= 200) {
                                    v12_4 = v4_0.substring(0, kotlin.text.StringsKt.lastIndexOf$default(v4_0, "头像", 0, 0, 6, 0));
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_4, "this as java.lang.String…ing(startIndex, endIndex)");
                                } else {
                                    v12_4 = "我";
                                }
                                Boolean v1_3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                String v11_2 = v11_1.getText();
                                StringBuilder v2_1 = new StringBuilder();
                                v2_1.append("nickname:");
                                v2_1.append(v12_4);
                                v2_1.append(",content:");
                                v2_1.append(v11_2);
                                return new kotlin.Pair(v1_3, v2_1.toString());
                            } else {
                                return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "该聊天类型暂不支持");
                            }
                        } else {
                            return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "该类型暂不支持");
                        }
                    }
                }
                v1_5--;
            }
            return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "暂未找到聊天内容");
        } else {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---RecyclerView为空或无数据---");
            return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), "聊天列表为空");
        }
    }

    public final Object j0(int p10, int p11, kotlin.coroutines.Continuation p12)
    {
        boolean v0_2;
        if (!(p12 instanceof com.yunke.helper.script.wechat.WechatLastMessageScript$s)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLastMessageScript$s(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$s) p12);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript$s) p12).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLastMessageScript$s) p12).f = (v1_2 - -2147483648);
            }
        }
        String v11_5;
        String v11_2;
        Object v12_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_2.f;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v0_2.a = this;
            v0_2.c = p10;
            v0_2.f = 1;
            v12_1 = this.i0(p11, v0_2);
            if (v12_1 != v1_1) {
                v11_2 = this;
                Object v12_2 = ((kotlin.Pair) v12_1);
                boolean v2_2 = com.yunke.helper.script.Script.a.n();
                String v4_1 = v12_2.getFirst();
                Object v5 = v12_2.getSecond();
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append("---当前获取结果");
                v6_1.append(v4_1);
                v6_1.append("----内容--");
                v6_1.append(v5);
                com.yunke.util.j.c(v2_2, v6_1.toString());
                if ((!((Boolean) v12_2.getFirst()).booleanValue()) || (android.text.TextUtils.isEmpty(((CharSequence) v12_2.getSecond())))) {
                    return v12_2.getSecond();
                } else {
                    v0_2.a = v11_2;
                    v0_2.b = v12_2;
                    v0_2.c = p10;
                    v0_2.f = 2;
                    String v11_4 = v11_2.h0(v0_2);
                    if (v11_4 != v1_1) {
                        v12_1 = v11_4;
                        v11_5 = v12_2;
                    } else {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p10 = v0_2.c;
                v11_2 = ((com.yunke.helper.script.wechat.WechatLastMessageScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p10 = v0_2.c;
                    v11_5 = ((kotlin.Pair) v0_2.b);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                }
            }
        }
        Object v12_3 = ((String) v12_1);
        if (!android.text.TextUtils.isEmpty(v12_3)) {
            com.yunke.helper.script.wechat.WechatLastMessageScript.g = v12_3;
            com.yunke.helper.script.wechat.WechatLastMessageScript.f = v12_3;
            int v10_7 = com.yunke.helper.script.wechat.WechatLastMessageScript.b;
            if (v10_7 != 0) {
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_7.add(v11_5.getSecond()));
            }
            return 0;
        } else {
            if (p10 != 3) {
                return "获取好友名称失败";
            } else {
                return "获取群聊名称失败";
            }
        }
    }
}
