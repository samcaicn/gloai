package com.yunke.helper.newScript.wechat;
public final class WechatGroupPicker {
    public static final com.yunke.helper.newScript.wechat.WechatGroupPicker a = None;
    public static final int b = 40;
    public static final int c = 30;
    private static final long d = 6000;
    private static final long e = 60000;
    public static final int f;

    static WechatGroupPicker()
    {
        com.yunke.helper.newScript.wechat.WechatGroupPicker.a = new com.yunke.helper.newScript.wechat.WechatGroupPicker();
        return;
    }

    private WechatGroupPicker()
    {
        return;
    }

    public static synthetic Object D(com.yunke.helper.newScript.wechat.WechatGroupPicker p6, com.yunke.rpa.uni.UiObject p7, String p8, String p9, int p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = 6;
        }
        return p6.C(p7, p8, p9, p10, p11);
    }

    public static synthetic Object K(com.yunke.helper.newScript.wechat.WechatGroupPicker p0, java.util.List p1, boolean p2, kotlin.jvm.functions.Function2 p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.J(p1, p2, p3, p4);
    }

    public static synthetic Object M(com.yunke.helper.newScript.wechat.WechatGroupPicker p0, com.yunke.rpa.uni.BySelector p1, long p2, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 2000;
        }
        return p0.L(p1, p2, p4);
    }

    private final Object N(int p9, String p10, kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$x)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$x(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$x) p11);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$x) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$x) p11).e = (v1_2 - -2147483648);
            }
        }
        Boolean v9_5;
        StringBuilder v11_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.e;
        int v3_0 = 0;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v0_2.b = p10;
            v0_2.a = p9;
            v0_2.e = 1;
            v11_1 = this.G(v0_2);
            if (v11_1 != v1_1) {
                StringBuilder v11_2 = ((Integer) v11_1);
                String v2_2 = com.yunke.helper.script.Script.a.n();
                long v6_1 = new StringBuilder();
                v6_1.append("---标签提交：选人页完成计数=");
                v6_1.append(v11_2);
                v6_1.append("（预期≥");
                v6_1.append(p9);
                v6_1.append("）");
                com.yunke.util.j.c(v2_2, v6_1.toString());
                if (v11_2 == null) {
                    Boolean v9_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(p10).w0(1);
                    v0_2.b = p10;
                    v0_2.e = 2;
                    v11_1 = v9_4.l0(1000, v0_2);
                    if (v11_1 != v1_1) {
                        v9_5 = p10;
                    } else {
                        return v1_1;
                    }
                } else {
                    if (v11_2.intValue() >= p9) {
                        v3_0 = 1;
                    }
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
                }
            }
        } else {
            if (v2_0 == 1) {
                p9 = v0_2.a;
                p10 = ((String) v0_2.b);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v9_5 = ((String) v0_2.b);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                }
            }
        }
        if (v11_1 != null) {
            v3_0 = 1;
        }
        String v10_5 = com.yunke.helper.script.Script.a.n();
        StringBuilder v11_5 = new StringBuilder();
        v11_5.append("---标签提交：完成计数缺失，选人页标题[");
        v11_5.append(v9_5);
        v11_5.append("]在场=");
        v11_5.append(v3_0);
        com.yunke.util.j.c(v10_5, v11_5.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
    }

    public static final synthetic Object a(com.yunke.helper.newScript.wechat.WechatGroupPicker p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.p(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.newScript.wechat.WechatGroupPicker p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s(p1);
    }

    public static final synthetic Object c(com.yunke.helper.newScript.wechat.WechatGroupPicker p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.u(p1, p2);
    }

    public static final synthetic Object d(com.yunke.helper.newScript.wechat.WechatGroupPicker p0, String p1, Integer p2, kotlin.coroutines.Continuation p3)
    {
        return p0.w(p1, p2, p3);
    }

    public static final synthetic Object e(com.yunke.helper.newScript.wechat.WechatGroupPicker p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.z(p1, p2);
    }

    public static final synthetic Object f(com.yunke.helper.newScript.wechat.WechatGroupPicker p0, int p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.N(p1, p2, p3);
    }

    public static synthetic Object i(com.yunke.helper.newScript.wechat.WechatGroupPicker p14, com.yunke.common.net.entity.GroupSettingEntity p15, java.util.List p16, java.util.List p17, kotlin.jvm.functions.Function3 p18, kotlin.jvm.functions.Function1 p19, kotlin.jvm.functions.Function3 p20, kotlin.jvm.functions.Function1 p21, kotlin.jvm.functions.Function1 p22, Integer p23, kotlin.coroutines.Continuation p24, int p25, Object p26)
    {
        kotlin.jvm.functions.Function3 v9;
        if ((p25 & 32) == 0) {
            v9 = p20;
        } else {
            v9 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$c(0);
        }
        kotlin.jvm.functions.Function1 v10;
        if ((p25 & 64) == 0) {
            v10 = p21;
        } else {
            v10 = 0;
        }
        kotlin.jvm.functions.Function1 v11;
        if ((p25 & 128) == 0) {
            v11 = p22;
        } else {
            v11 = 0;
        }
        Integer v12;
        if ((p25 & 256) == 0) {
            v12 = p23;
        } else {
            v12 = 0;
        }
        return p14.h(p15, p16, p17, p18, p19, v9, v10, v11, v12, p24);
    }

    public static synthetic Object k(com.yunke.helper.newScript.wechat.WechatGroupPicker p1, com.yunke.common.net.entity.GroupFriendsEntity p2, int p3, String p4, java.util.Set p5, kotlin.jvm.functions.Function2 p6, kotlin.coroutines.Continuation p7, int p8, Object p9)
    {
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        return p1.j(p2, p3, p4, p5, p6, p7);
    }

    private final Object p(String p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.newScript.wechat.WechatGroupPicker$i v0_2;
        if (!(p9 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$i)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$i(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$i) p9);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$i) p9).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$i) p9).d = (v1_2 - -2147483648);
            }
        }
        int v9_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            int v9_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0(p8).w0(1);
            v0_2.a = p8;
            v0_2.d = 1;
            v9_1 = v9_5.l0(200, v0_2);
            if (v9_1 != v1_1) {
                int v9_6 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v9_6 != 0) {
                    return v9_6;
                } else {
                    Object v8_3 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(p8).w0(1);
                    v0_2.a = 0;
                    v0_2.d = 2;
                    Object v8_4 = v8_3.l0(200, v0_2);
                    if (v8_4 != v1_1) {
                        return v8_4;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p8 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                    return v9_1;
                }
            }
        }
        return v1_1;
    }

    private final Object s(kotlin.coroutines.Continuation p15)
    {
        String v0_8;
        if (!(p15 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$l)) {
            v0_8 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$l(this, p15);
        } else {
            v0_8 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$l) p15);
            String v1_7 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$l) p15).f;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$l) p15).f = (v1_7 - -2147483648);
            }
        }
        java.util.Iterator v10_1;
        Object v2_17;
        Object v2_22;
        Object v11_1;
        Object v2_19;
        Object v2_10;
        Boolean v15_4 = v0_8.d;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_8.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_4);
                Boolean v15_26 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("当前群聊人数较多。为减少打扰，对方同意邀请后才会进入群聊").w0(1);
                v0_8.a = this;
                v0_8.f = 1;
                v15_4 = v15_26.l0(200, v0_8);
                if (v15_4 != v1_1) {
                    v2_22 = this;
                    Boolean v15_27 = ((com.yunke.rpa.uni.UiObject) v15_4);
                    if (v15_27 == null) {
                        v10_1 = kotlin.collections.CollectionsKt.listOf(new String[] {"需要发送验证申请，等对方通过", "群聊只支持微信联系人"})).iterator();
                        v11_1 = v2_22;
                        if (!v10_1.hasNext()) {
                            v2_17 = 0;
                            if (v2_17 == null) {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            } else {
                                v0_8.a = v2_17;
                                v0_8.b = 0;
                                v0_8.c = 0;
                                v0_8.f = 6;
                                v15_4 = v11_1.p("确定", v0_8);
                                if (v15_4 != v1_1) {
                                    Boolean v15_5 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                    if (v15_5 != null) {
                                        String v3_1 = com.yunke.helper.script.Script.a.n();
                                        String v4_0 = v2_17.getFirst();
                                        Object v2_2 = ((com.yunke.rpa.uni.UiObject) v2_17.getSecond()).Q0();
                                        StringBuilder v5_1 = new StringBuilder();
                                        v5_1.append("---选人弹窗：命中[");
                                        v5_1.append(v4_0);
                                        v5_1.append("]→点[确定] 正文=");
                                        v5_1.append(v2_2);
                                        v5_1.append("---");
                                        com.yunke.util.j.c(v3_1, v5_1.toString());
                                        v0_8.a = 0;
                                        v0_8.f = 7;
                                        if (v15_5.z(1, 1, v0_8) != v1_1) {
                                            v0_8.f = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_8) != v1_1) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        Boolean v15_11 = com.yunke.helper.script.Script.a.n();
                                        String v0_1 = v2_17.getFirst();
                                        String v1_4 = ((com.yunke.rpa.uni.UiObject) v2_17.getSecond()).Q0();
                                        Object v2_8 = new StringBuilder();
                                        v2_8.append("---选人弹窗：正文[");
                                        v2_8.append(v0_1);
                                        v2_8.append("]在但未找到[确定]按钮 正文=");
                                        v2_8.append(v1_4);
                                        v2_8.append("---");
                                        com.yunke.util.j.c(v15_11, v2_8.toString());
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                }
                            }
                        } else {
                            v2_19 = ((String) v10_1.next());
                            Boolean v15_37 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0(v2_19).w0(1);
                            v0_8.a = v11_1;
                            v0_8.b = v10_1;
                            v0_8.c = v2_19;
                            v0_8.f = 5;
                            v15_4 = v15_37.l0(200, v0_8);
                            if (v15_4 != v1_1) {
                                Boolean v15_39;
                                Boolean v15_38 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                if (v15_38 == null) {
                                    v15_39 = 0;
                                } else {
                                    v15_39 = kotlin.TuplesKt.to(v2_19, v15_38);
                                }
                                if (v15_39 == null) {
                                } else {
                                    v2_17 = v15_39;
                                }
                            } else {
                            }
                        }
                    } else {
                        v0_8.a = v15_27;
                        v0_8.f = 2;
                        Object v2_9 = v2_22.p("邀请", v0_8);
                        if (v2_9 != v1_1) {
                            v2_10 = v15_27;
                            v15_4 = v2_9;
                            Boolean v15_13 = ((com.yunke.rpa.uni.UiObject) v15_4);
                            if (v15_13 != null) {
                                String v3_7 = com.yunke.helper.script.Script.a.n();
                                Object v2_11 = v2_10.Q0();
                                String v4_3 = new StringBuilder();
                                v4_3.append("---选人弹窗：命中大群邀请确认→点[邀请] 正文=");
                                v4_3.append(v2_11);
                                v4_3.append("---");
                                com.yunke.util.j.c(v3_7, v4_3.toString());
                                v0_8.a = 0;
                                v0_8.f = 3;
                                if (v15_13.z(1, 1, v0_8) != v1_1) {
                                    v0_8.f = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(3000, v0_8) != v1_1) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                                Boolean v15_19 = com.yunke.helper.script.Script.a.n();
                                String v0_5 = v2_10.Q0();
                                String v1_6 = new StringBuilder();
                                v1_6.append("---选人弹窗：大群邀请正文在但未找到[邀请]按钮 正文=");
                                v1_6.append(v0_5);
                                v1_6.append("---");
                                com.yunke.util.j.c(v15_19, v1_6.toString());
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v2_22 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 2:
                v2_10 = ((com.yunke.rpa.uni.UiObject) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_4);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 5:
                v2_19 = ((String) v0_8.c);
                v10_1 = ((java.util.Iterator) v0_8.b);
                v11_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 6:
                v2_17 = ((kotlin.Pair) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_4);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    private final Object u(String p32, kotlin.coroutines.Continuation p33)
    {
        String v2_1;
        if (!(p33 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$n)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$n(this, p33);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$n) p33);
            int v3_22 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$n) p33).g;
            if ((v3_22 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$n) p33).g = (v3_22 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupPicker$n v6 = v2_1;
        int v3_0;
        Object v1_31;
        int v3_10;
        String v10_5;
        int v3_20;
        Object v1_14;
        String v10_1;
        int v3_16;
        Object v1_1;
        int v15_0;
        Object v4_9;
        com.yunke.helper.newScript.wechat.WechatGroupPicker v11_1;
        String v7_4;
        int v3_4;
        Object v1_6 = v6.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v12_0 = 3;
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                Object v1_4 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                v6.a = this;
                v6.b = p32;
                v6.g = 1;
                Object v1_5 = v1_4.l0(3000, v6);
                if (v1_5 != v2_2) {
                    v3_4 = v1_5;
                    v1_1 = p32;
                    v10_1 = this;
                    int v3_7 = ((com.yunke.rpa.uni.UiObject) v3_4);
                    if (v3_7 != 0) {
                        v6.a = v10_1;
                        v6.b = v1_1;
                        v6.g = 2;
                        p33 = 2;
                        v15_0 = "android.widget.EditText";
                        if (com.yunke.rpa.uni.UiObject.B(v3_7, 0, 0, v6, 3, 0) != v2_2) {
                            v3_0 = v1_1;
                            v6.a = v10_1;
                            v6.b = v3_0;
                            v6.g = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                Object v1_10 = com.yunke.rpa.api.By.a.q("android.widget.ScrollView").w0(1);
                                v6.a = v10_1;
                                v6.b = v3_0;
                                v6.g = 4;
                                v1_6 = v1_10.l0(2000, v6);
                                if (v1_6 != v2_2) {
                                    int v5_1;
                                    Object v1_11 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                    if (v1_11 == null) {
                                        v5_1 = 0;
                                    } else {
                                        v5_1 = v1_11.N(com.yunke.rpa.api.By.a.q("android.view.ViewGroup").w0(1));
                                    }
                                    if ((v5_1 != 0) && (v5_1.p() >= 1)) {
                                        Object v1_13 = com.blankj.utilcode.util.g1.g();
                                        Object v4_7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(((v1_13 * 45) / 100));
                                        v6.a = v10_1;
                                        v6.b = v3_0;
                                        v6.c = v1_13;
                                        v6.g = 8;
                                        Object v4_8 = v10_1.w(v3_0, v4_7, v6);
                                        if (v4_8 != v2_2) {
                                            v11_1 = v10_1;
                                            v10_5 = v3_0;
                                            v3_10 = v1_13;
                                            v1_6 = v4_8;
                                            v1_14 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                            if (v1_14 != null) {
                                                v4_9 = 1000;
                                                v7_4 = 0;
                                                if ((v1_14 != null) || (v7_4 >= v12_0)) {
                                                    if (v1_14 != null) {
                                                        int v3_12 = com.yunke.helper.script.Script.a.n();
                                                        Object v4_11 = v1_14.l();
                                                        int v5_6 = new StringBuilder();
                                                        v5_6.append("---标签面板：命中chip ");
                                                        v5_6.append(v10_5);
                                                        v5_6.append(" bounds=");
                                                        v5_6.append(v4_11);
                                                        v5_6.append(" 中心点点击");
                                                        com.yunke.util.j.c(v3_12, v5_6.toString());
                                                        v6.a = 0;
                                                        v6.b = 0;
                                                        v6.g = 14;
                                                        if (v1_14.z(1, 1, v6) != v2_2) {
                                                            v6.g = 15;
                                                            if (kotlinx.coroutines.DelayKt.delay(2500, v6) != v2_2) {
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
                                                    int v24 = (com.blankj.utilcode.util.g1.i() / 2);
                                                    double v19 = ((double) v3_10);
                                                    com.yunke.rpa.api.By.a.G0(v24, ((int) (v19 * 4603129179135383962)), v24, ((int) (v19 * 4599976659396224614)), 800);
                                                    String v7_7 = (v7_4 + 1);
                                                    v6.a = v11_1;
                                                    v6.b = v10_5;
                                                    v6.c = v3_10;
                                                    v6.d = v7_7;
                                                    v6.g = 12;
                                                    if (kotlinx.coroutines.DelayKt.delay(v4_9, v6) != v2_2) {
                                                        v1_31 = v3_10;
                                                        v3_16 = v7_7;
                                                        v6.a = v11_1;
                                                        v6.b = v10_5;
                                                        v6.c = v1_31;
                                                        v6.d = v3_16;
                                                        v6.g = 13;
                                                        int v12_4 = v11_1.w(v10_5, 0, v6);
                                                        if (v12_4 != v2_2) {
                                                            v7_4 = v3_16;
                                                            v3_10 = v1_31;
                                                            v1_6 = v12_4;
                                                            v1_14 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                                            v12_0 = 3;
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                }
                                            } else {
                                                com.yunke.rpa.api.By.a.f();
                                                v6.a = v11_1;
                                                v6.b = v10_5;
                                                v6.c = v3_10;
                                                v6.g = 9;
                                                v4_9 = 1000;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                    Object v1_20 = com.yunke.rpa.api.By.a.q(v15_0).w0(1);
                                                    v6.a = v11_1;
                                                    v6.b = v10_5;
                                                    v6.c = v3_10;
                                                    v6.g = 10;
                                                    v1_6 = v1_20.l0(v4_9, v6);
                                                    if (v1_6 != v2_2) {
                                                        if (v1_6 != null) {
                                                            v6.a = v11_1;
                                                            v6.b = v10_5;
                                                            v6.c = v3_10;
                                                            v6.g = 11;
                                                            v1_6 = v11_1.w(v10_5, 0, v6);
                                                            if (v1_6 != v2_2) {
                                                                v1_14 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            Object v1_33 = com.yunke.helper.script.Script.a.n();
                                                            String v2_5 = new StringBuilder();
                                                            v2_5.append("---标签选人：收键盘后选人页丢失 label=");
                                                            v2_5.append(v10_5);
                                                            com.yunke.util.j.c(v1_33, v2_5.toString());
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
                                        Object v1_36 = com.yunke.helper.script.Script.a.n();
                                        Object v4_16 = new StringBuilder();
                                        v4_16.append("---标签选人：面板chip容器空=账号标签不足两行微信不暴露节点(群发助手行数判断)，label=");
                                        v4_16.append(v3_0);
                                        v4_16.append(" 直接失败");
                                        com.yunke.util.j.c(v1_36, v4_16.toString());
                                        com.yunke.rpa.api.By.a.f();
                                        v6.a = 0;
                                        v6.b = 0;
                                        v6.g = 5;
                                        v3_20 = 800;
                                        if (kotlinx.coroutines.DelayKt.delay(800, v6) != v2_2) {
                                            Object v1_42 = com.yunke.rpa.api.By.a.q("android.widget.ScrollView").w0(1);
                                            v6.g = 6;
                                            v1_6 = v1_42.l0(v3_20, v6);
                                            if (v1_6 != v2_2) {
                                                if (v1_6 == null) {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                } else {
                                                    com.yunke.rpa.api.By.a.f();
                                                    v6.g = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(1200, v6) != v2_2) {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
                int v3_3 = ((String) v6.b);
                v10_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v3_4 = v1_6;
                v1_1 = v3_3;
                break;
            case 2:
                v3_0 = ((String) v6.b);
                v10_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v15_0 = "android.widget.EditText";
                break;
            case 3:
                v3_0 = ((String) v6.b);
                v10_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v15_0 = "android.widget.EditText";
                break;
            case 4:
                v3_0 = ((String) v6.b);
                v10_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v15_0 = "android.widget.EditText";
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_6);
                v3_20 = 800;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_6);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 8:
                v3_10 = v6.c;
                v10_5 = ((String) v6.b);
                v11_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v15_0 = "android.widget.EditText";
                break;
            case 9:
                v3_10 = v6.c;
                v10_5 = ((String) v6.b);
                v11_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v15_0 = "android.widget.EditText";
                v4_9 = 1000;
                break;
            case 10:
                v3_10 = v6.c;
                Object v4_21 = ((String) v6.b);
                String v10_11 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v11_1 = v10_11;
                v10_5 = v4_21;
                v4_9 = 1000;
                break;
            case 11:
                v3_10 = v6.c;
                Object v4_19 = ((String) v6.b);
                String v10_9 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v11_1 = v10_9;
                v10_5 = v4_19;
                v4_9 = 1000;
                break;
            case 12:
                v3_16 = v6.d;
                Object v4_17 = v6.c;
                v10_5 = ((String) v6.b);
                v11_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v1_31 = v4_17;
                v4_9 = 1000;
                break;
            case 13:
                int v3_15 = v6.d;
                Object v4_14 = v6.c;
                v10_5 = ((String) v6.b);
                v11_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                v7_4 = v3_15;
                v3_10 = v4_14;
                v4_9 = 1000;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object w(String p12, Integer p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.newScript.wechat.WechatGroupPicker$p v0_2;
        if (!(p14 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$p)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$p(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$p) p14);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$p) p14).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$p) p14).e = (v1_2 - -2147483648);
            }
        }
        int v12_8;
        Object v14_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            Object v14_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(p12).w0(1);
            v0_2.a = p12;
            v0_2.b = p13;
            v0_2.e = 1;
            v14_1 = this.L(v14_5, 2000, v0_2);
            if (v14_1 != v1_1) {
                Object v14_7 = ((Iterable) v14_1).iterator();
                while (v14_7.hasNext()) {
                    StringBuilder v2_3 = v14_7.next();
                    int v8_1 = ((com.yunke.rpa.uni.UiObject) v2_3);
                    if ((v8_1.l().top > 380) && ((p13 == 0) || (v8_1.l().bottom <= p13.intValue()))) {
                    }
                    StringBuilder v2_5 = ((com.yunke.rpa.uni.UiObject) v2_3);
                    if (v2_5 == null) {
                        StringBuilder v2_7 = new StringBuilder();
                        v2_7.append(p12);
                        v2_7.append("标签未选中");
                        int v12_7 = com.yunke.rpa.api.By.a.z(v2_7.toString()).w0(1);
                        v0_2.a = p13;
                        v0_2.b = 0;
                        v0_2.e = 2;
                        v14_1 = v12_7.l0(2000, v0_2);
                        if (v14_1 != v1_1) {
                            v12_8 = p13;
                        } else {
                            return v1_1;
                        }
                    } else {
                        return v2_5;
                    }
                }
                v2_3 = 0;
            }
        } else {
            if (v2_0 == 1) {
                p13 = ((Integer) v0_2.b);
                p12 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v12_8 = ((Integer) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v14_1);
                }
            }
        }
        Object v14_9 = ((com.yunke.rpa.uni.UiObject) v14_1);
        if (v14_9 == null) {
            return 0;
        } else {
            if ((v12_8 != 0) && (v14_9.l().bottom > v12_8.intValue())) {
                return 0;
            } else {
                return v14_9;
            }
        }
    }

    public static synthetic Object y(com.yunke.helper.newScript.wechat.WechatGroupPicker p0, String p1, int p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.x(p1, p2, p3, p4);
    }

    private final Object z(String p17, kotlin.coroutines.Continuation p18)
    {
        Object v2_1;
        if (!(p18 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$r)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$r(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$r) p18);
            com.yunke.rpa.uni.UiObject v3_3 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$r) p18).e;
            if ((v3_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$r) p18).e = (v3_3 - -2147483648);
            }
        }
        String v4_1;
        Object v2_11;
        com.yunke.rpa.uni.UiObject v3_4;
        StringBuilder v12_7;
        java.util.Iterator v1_1 = v2_1.c;
        com.yunke.rpa.uni.UiObject v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v2_1.e;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            java.util.Iterator v1_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("微信号").w0(1);
            v2_1.a = this;
            v4_1 = p17;
            v2_1.b = p17;
            v2_1.e = 1;
            v1_1 = this.L(v1_10, 2000, v2_1);
            if (v1_1 != v3_2) {
                v12_7 = this;
                java.util.Iterator v1_11 = ((java.util.Collection) v1_1);
                boolean v10_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("昵称").w0(1);
                v2_1.a = v4_1;
                v2_1.b = v1_11;
                v2_1.e = 2;
                Object v2_10 = v12_7.L(v10_10, 2000, v2_1);
                if (v2_10 != v3_2) {
                    v3_4 = v1_11;
                    v1_1 = v2_10;
                    v2_11 = v4_1;
                } else {
                    return v3_2;
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = ((String) v2_1.b);
                v12_7 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v3_4 = ((java.util.Collection) v2_1.b);
                    v2_11 = ((String) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                }
            }
        }
        java.util.Iterator v1_16 = kotlin.collections.CollectionsKt.plus(v3_4, ((Iterable) v1_1)).iterator();
        do {
            com.yunke.rpa.uni.UiObject v3_7;
            Object v6_0 = 0;
            if (!v1_16.hasNext()) {
                v3_7 = 0;
                break;
            } else {
                StringBuilder v12_10;
                v3_7 = v1_16.next();
                boolean v10_12 = ((com.yunke.rpa.uni.UiObject) v3_7);
                StringBuilder v12_9 = v10_12.Q0();
                if (v12_9 == null) {
                    v12_10 = "";
                } else {
                    v12_10 = v12_9.toString();
                    if (v12_10 == null) {
                    }
                }
                StringBuilder v12_4 = kotlin.jvm.internal.Intrinsics.areEqual(kotlin.text.StringsKt.trim(kotlin.text.StringsKt.substringAfter$default(kotlin.text.StringsKt.substringAfter$default(v12_10, ":", 0, 2, 0), "：", 0, 2, 0)).toString(), v2_11);
                boolean v10_0 = v10_12.u0();
                if (v10_0) {
                    boolean v10_2 = v10_0.I(com.yunke.rpa.api.By.a.q("android.widget.TextView")).iterator();
                    while (v10_2.hasNext()) {
                        boolean v14_3;
                        com.yunke.rpa.uni.UiObject v13_4 = v10_2.next();
                        boolean v14_2 = ((com.yunke.rpa.uni.UiObject) v13_4).Q0();
                        if (!v14_2) {
                            v14_3 = "";
                        } else {
                            v14_3 = v14_2.toString();
                            if (!v14_3) {
                            }
                        }
                        if ((v14_3.length() > 0) && ((!kotlin.text.StringsKt.contains$default(v14_3, "微信号", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v14_3, "昵称", 0, 2, 0)))) {
                        }
                        boolean v10_4;
                        com.yunke.rpa.uni.UiObject v13_5 = ((com.yunke.rpa.uni.UiObject) v13_4);
                        if (v13_5 == null) {
                            v10_4 = 0;
                        } else {
                            boolean v10_3 = v13_5.Q0();
                            if (!v10_3) {
                            } else {
                                v10_4 = v10_3.toString();
                            }
                        }
                    }
                    v13_4 = 0;
                }
            }
        } while((v12_4 == null) && (!kotlin.jvm.internal.Intrinsics.areEqual(v10_4, v2_11)));
        com.yunke.rpa.uni.UiObject v3_1 = ((com.yunke.rpa.uni.UiObject) v3_7);
        if (v3_1 != null) {
            java.util.Iterator v1_3 = com.yunke.helper.script.Script.a.n();
            boolean v10_6 = v3_1.Q0();
            StringBuilder v12_6 = new StringBuilder();
            v12_6.append("---搜人选人：主行未命中，按副行定位 值=");
            v12_6.append(v2_11);
            v12_6.append(" 副行=");
            v12_6.append(v10_6);
            com.yunke.util.j.c(v1_3, v12_6.toString());
            java.util.Iterator v1_4 = v3_1.u0();
            if (v1_4 != null) {
                java.util.Iterator v1_6 = v1_4.I(com.yunke.rpa.api.By.a.q("android.widget.TextView")).iterator();
                while (v1_6.hasNext()) {
                    boolean v9_3;
                    Object v2_7 = v1_6.next();
                    boolean v9_2 = ((com.yunke.rpa.uni.UiObject) v2_7).Q0();
                    if (!v9_2) {
                        v9_3 = "";
                    } else {
                        v9_3 = v9_2.toString();
                        if (!v9_3) {
                        }
                    }
                    if ((v9_3.length() > 0) && ((!kotlin.text.StringsKt.contains$default(v9_3, "微信号", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v9_3, "昵称", 0, 2, 0)))) {
                        v6_0 = v2_7;
                        break;
                    }
                }
                Object v6_1 = ((com.yunke.rpa.uni.UiObject) v6_0);
                if (v6_1 != null) {
                    return v6_1;
                } else {
                    return v3_1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final Object A(kotlin.coroutines.Continuation p7)
    {
        int v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$s)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$s(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$s) p7);
            kotlin.text.Regex v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$s) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$s) p7).c = (v1_2 - -2147483648);
            }
        }
        Integer v7_1 = v0_2.a;
        kotlin.text.Regex v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Integer v7_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("聊天信息").w0(1);
            v0_2.c = 1;
            v7_1 = v7_5.l0(3000, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        Integer v7_8 = ((com.yunke.rpa.uni.UiObject) v7_1);
        if (v7_8 != null) {
            Integer v7_10;
            kotlin.text.Regex v1_4 = new kotlin.text.Regex("^聊天信息[（(](\\d+)[）)]");
            Integer v7_9 = v7_8.Q0();
            if (v7_9 == null) {
                v7_10 = "";
            } else {
                v7_10 = v7_9.toString();
                if (v7_10 == null) {
                }
            }
            Integer v7_11 = kotlin.text.Regex.find$default(v1_4, v7_10, 0, 2, 0);
            if (v7_11 != null) {
                return kotlin.text.StringsKt.toIntOrNull(((String) v7_11.getGroupValues().get(1)));
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final int B(com.yunke.common.net.entity.GroupSettingEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "group");
        int v2_2 = p2.getWxGroupType();
        if ((v2_2 == 0) || (v2_2.intValue() != 2)) {
            return 500;
        } else {
            return 200;
        }
    }

    public final Object C(com.yunke.rpa.uni.UiObject p18, String p19, String p20, int p21, kotlin.coroutines.Continuation p22)
    {
        StringBuilder v2_3;
        Boolean v0_0 = p19;
        if (!(p22 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$t)) {
            v2_3 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$t(this, p22);
        } else {
            v2_3 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$t) p22);
            com.yunke.helper.newScript.wechat.WechatGroupPicker v3_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$t) p22).h;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$t) p22).h = (v3_2 - -2147483648);
            }
        }
        int v13_4;
        String v15_0;
        String v15_1;
        String v14_1;
        String v1_9;
        Boolean v0_4;
        int v11_5;
        int v5_0;
        String v1_3 = v2_3.f;
        String v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_1 = v2_3.h;
        if (v5_1 == 0) {
            String v1_11;
            kotlin.ResultKt.throwOnFailure(v1_3);
            String v1_10 = p18.Q0();
            if (v1_10 == null) {
                v1_11 = "";
            } else {
                v1_11 = v1_10.toString();
                if (v1_11 == null) {
                }
            }
            int v5_3 = com.yunke.helper.script.Script.a.n();
            int v13_5 = v1_11.length();
            String v14_3 = new StringBuilder();
            v14_3.append("---");
            v15_1 = p20;
            v14_3.append(p20);
            v14_3.append("：输入前当前文本=");
            v14_3.append(v1_11);
            v14_3.append(" size=");
            v14_3.append(v13_5);
            v14_3.append(" 即输=");
            v14_3.append(p19);
            com.yunke.util.j.c(v5_3, v14_3.toString());
            if ((v1_11.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_11, "搜索"))) {
                p18.c0(v1_11.length(), p19);
            } else {
                p18.i0(p19);
            }
            v1_9 = p21;
            v5_0 = 0;
            v11_5 = 0;
            if ((v5_0 != 0) || (v11_5 >= v1_9)) {
                String v1_1;
                Boolean v0_2 = com.yunke.helper.script.Script.a.n();
                if (v5_0 == 0) {
                    v1_1 = 0;
                } else {
                    v1_1 = 1;
                }
                int v11_0;
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("---");
                v2_2.append(v15_1);
                v2_2.append("：输入后文本就绪=");
                v2_2.append(v1_1);
                com.yunke.util.j.c(v0_2, v2_2.toString());
                if (v5_0 == 0) {
                    v11_0 = 0;
                } else {
                    v11_0 = 1;
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_0);
            } else {
                int v13_2 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                v2_3.a = v0_0;
                v2_3.b = v15_1;
                v2_3.c = v1_9;
                v2_3.d = v5_0;
                v2_3.e = v11_5;
                v2_3.h = 1;
                int v13_3 = v13_2.l0(1000, v2_3);
                if (v13_3 != v4_1) {
                    v13_4 = v1_9;
                    v1_3 = v13_3;
                    String v1_6;
                    String v1_4 = ((com.yunke.rpa.uni.UiObject) v1_3);
                    if (v1_4 == null) {
                        v1_6 = "";
                    } else {
                        String v1_5 = v1_4.Q0();
                        if (v1_5 == null) {
                        } else {
                            v1_6 = v1_5.toString();
                            if (v1_6 == null) {
                            }
                        }
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_6, v0_0)) {
                        v2_3.a = v0_0;
                        v2_3.b = v15_1;
                        v2_3.c = v13_4;
                        v2_3.d = v5_0;
                        v2_3.e = v11_5;
                        v2_3.h = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_3) != v4_1) {
                            v14_1 = v15_1;
                            v15_0 = v0_0;
                            v0_4 = v11_5;
                            v1_9 = v13_4;
                            v11_5 = (v0_4 + 1);
                            v0_0 = v15_0;
                            v15_1 = v14_1;
                        }
                    } else {
                        v5_0 = 1;
                        v1_9 = v13_4;
                    }
                }
            }
        } else {
            if (v5_1 == 1) {
                Boolean v0_5 = v2_3.e;
                v5_0 = v2_3.d;
                v13_4 = v2_3.c;
                String v14_5 = ((String) v2_3.b);
                String v15_3 = ((String) v2_3.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v11_5 = v0_5;
                v0_0 = v15_3;
                v15_1 = v14_5;
            } else {
                if (v5_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = v2_3.e;
                    v5_0 = v2_3.d;
                    v13_4 = v2_3.c;
                    v14_1 = ((String) v2_3.b);
                    v15_0 = ((String) v2_3.a);
                    kotlin.ResultKt.throwOnFailure(v1_3);
                }
            }
        }
        return v4_1;
    }

    public final String E(String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "nickname");
        return kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(p14, 65312, 64, 0, 4, 0), 65131, 64, 0, 4, 0);
    }

    public final String F(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nickname");
        if (p3 == 5) {
            p2 = this.E(p2);
        }
        return p2;
    }

    public final Object G(kotlin.coroutines.Continuation p8)
    {
        int v0_2;
        if (!(p8 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$u)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$u(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$u) p8);
            kotlin.text.Regex v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$u) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$u) p8).c = (v1_2 - -2147483648);
            }
        }
        Integer v8_1 = v0_2.a;
        kotlin.text.Regex v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            Integer v8_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("完成").w0(1);
            v0_2.c = 1;
            v8_1 = v8_5.l0(1500, v0_2);
            if (v8_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        Integer v8_8 = ((com.yunke.rpa.uni.UiObject) v8_1);
        if (v8_8 != null) {
            Integer v8_9 = v8_8.Q0();
            if (v8_9 != null) {
                Integer v8_10 = v8_9.toString();
                if (v8_10 != null) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_10, "完成")) {
                        Integer v8_11 = kotlin.text.Regex.find$default(new kotlin.text.Regex("完成[（(](\\d+)[）)]"), v8_10, 0, 2, 0);
                        if (v8_11 != null) {
                            Integer v8_12 = v8_11.getGroupValues();
                            if (v8_12 != null) {
                                Integer v8_14 = ((String) v8_12.get(1));
                                if (v8_14 != null) {
                                    return kotlin.text.StringsKt.toIntOrNull(v8_14);
                                }
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final String H(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nickname");
        if (p3 == 5) {
            p2 = this.I(this.F(p2, p3));
        }
        return p2;
    }

    public final String I(String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "nickname");
        if (!kotlin.text.StringsKt.contains$default(p11, "@", 0, 2, 0)) {
            return p11;
        } else {
            String v11_2 = p11.substring(0, kotlin.text.StringsKt.lastIndexOf$default(p11, "@", 0, 0, 6, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "this as java.lang.String…ing(startIndex, endIndex)");
            return v11_2;
        }
    }

    public final Object J(java.util.List p21, boolean p22, kotlin.jvm.functions.Function2 p23, kotlin.coroutines.Continuation p24)
    {
        int v2_1;
        if (!(p24 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$v)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$v(this, p24);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$v) p24);
            int v3_31 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$v) p24).l;
            if ((v3_31 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$v) p24).l = (v3_31 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupPicker$v v6 = v2_1;
        long v4_1;
        long v1_23;
        long v1_24;
        Object v7_1;
        long v4_20;
        long v4_3;
        int v3_1;
        boolean v12_4;
        int v3_20;
        kotlin.jvm.functions.Function2 v5_1;
        int v10_10;
        int v18_0;
        long v4_6;
        kotlin.jvm.functions.Function2 v5_3;
        boolean v12_7;
        kotlin.jvm.functions.Function2 v5_22;
        int v3_5;
        long v4_25;
        int v3_24;
        int v3_25;
        kotlin.jvm.functions.Function2 v5_6;
        long v4_10;
        String v13_0;
        int v3_26;
        String v13_1;
        int v3_27;
        int v10_16;
        int v3_9;
        kotlin.jvm.functions.Function2 v5_10;
        int v10_0;
        long v4_14;
        Object v7_14;
        String v11_1;
        int v3_13;
        int v2_4;
        long v4_33;
        Object v7_15;
        long v1_2;
        long v4_34;
        int v14_1;
        Object v7_16;
        int v3_15;
        kotlin.jvm.functions.Function2 v5_14;
        boolean v12_0;
        long v1_1 = v6.j;
        int v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.l) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6.a = this;
                v1_2 = p21;
                v6.b = p21;
                v6.c = p23;
                v6.h = p22;
                v6.l = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                    v4_14 = p23;
                    v3_15 = p22;
                    v5_10 = this;
                    if (v3_15 != 0) {
                        v3_9 = v4_14;
                        v4_10 = v1_2;
                        v6.a = v5_10;
                        v6.b = v4_10;
                        v6.c = v3_9;
                        v6.l = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                            long v1_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群管理员").w0(1);
                            v6.a = v5_10;
                            v6.b = v4_10;
                            v6.c = v3_9;
                            v6.l = 4;
                            v1_1 = v1_8.l0(5000, v6);
                            if (v1_1 != v2_2) {
                                int v10_5 = v3_9;
                                int v14_2 = v4_10;
                                int v3_17 = v5_10;
                                long v1_9 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                if (v1_9 != 0) {
                                    v6.a = v3_17;
                                    v6.b = v14_2;
                                    v6.c = v10_5;
                                    v6.l = 6;
                                    v12_0 = 2000;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v6, 3, 0) != v2_2) {
                                        v5_6 = v3_17;
                                        v3_5 = v10_5;
                                        v4_6 = v14_2;
                                        v6.a = v5_6;
                                        v6.b = v4_6;
                                        v6.c = v3_5;
                                        v6.l = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(v12_0, v6) != v2_2) {
                                            long v1_16 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("添加成员").w0(1);
                                            v6.a = v5_6;
                                            v6.b = v4_6;
                                            v6.c = v3_5;
                                            v6.l = 8;
                                            v1_1 = v1_16.l0(5000, v6);
                                            if (v1_1 != v2_2) {
                                                int v10_6 = v3_5;
                                                int v14_3 = v4_6;
                                                int v3_21 = v5_6;
                                                long v1_17 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                if (v1_17 != 0) {
                                                    v6.a = v3_21;
                                                    v6.b = v14_3;
                                                    v6.c = v10_6;
                                                    v6.l = 10;
                                                    if (com.yunke.rpa.uni.UiObject.B(v1_17, 0, 0, v6, 3, 0) != v2_2) {
                                                        v5_3 = v3_21;
                                                        v3_1 = v10_6;
                                                        v4_3 = v14_3;
                                                        v6.a = v5_3;
                                                        v6.b = v4_3;
                                                        v6.c = v3_1;
                                                        v6.l = 11;
                                                        if (kotlinx.coroutines.DelayKt.delay(v12_0, v6) != v2_2) {
                                                            v7_15 = v4_3.iterator();
                                                            v4_1 = new java.util.ArrayList();
                                                            v14_1 = v3_1;
                                                            v3_24 = v5_3;
                                                            v5_1 = new java.util.LinkedHashMap();
                                                            v1_23 = 1;
                                                            while (v7_15.hasNext()) {
                                                                boolean v8_10 = ((com.yunke.common.net.entity.GroupFriendsEntity) v7_15.next());
                                                                v10_16 = v8_10.getNickname();
                                                                if (v10_16 == 0) {
                                                                    v10_16 = "";
                                                                }
                                                                Boolean v16_1 = ((Boolean) v5_1.get(v10_16));
                                                                if (v16_1 == null) {
                                                                    boolean v12_5 = v8_10.getType();
                                                                    v6.a = v3_24;
                                                                    v6.b = v14_1;
                                                                    v6.c = v5_1;
                                                                    v6.d = v4_1;
                                                                    v6.e = v7_15;
                                                                    v6.f = v8_10;
                                                                    v6.g = v10_16;
                                                                    v6.i = v1_23;
                                                                    v6.l = 12;
                                                                    boolean v12_6 = v3_24.l(v10_16, v12_5, "选择群成员", v6);
                                                                    if (v12_6 != v2_2) {
                                                                        v13_0 = v7_15;
                                                                        v7_1 = v3_24;
                                                                        v3_27 = v1_23;
                                                                        v1_1 = v12_6;
                                                                        v12_7 = v8_10;
                                                                        long v1_58 = ((Boolean) v1_1).booleanValue();
                                                                        v5_1.put(v10_16, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_58));
                                                                        if (v1_58 == 0) {
                                                                            long v1_60 = com.yunke.helper.script.Script.a.n();
                                                                            int v3_29 = new StringBuilder();
                                                                            v3_29.append("---设置管理员：未找到成员:");
                                                                            v3_29.append(v10_16);
                                                                            com.yunke.util.j.c(v1_60, v3_29.toString());
                                                                            v14_1.invoke(v12_7, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                                                                            v1_23 = 0;
                                                                        } else {
                                                                            v4_1.add(v12_7);
                                                                            v1_23 = v3_27;
                                                                        }
                                                                        v3_24 = v7_1;
                                                                        v7_15 = v13_0;
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    if (!v16_1.booleanValue()) {
                                                                        v1_23 = 0;
                                                                    }
                                                                }
                                                            }
                                                            if (!v4_1.isEmpty()) {
                                                                v7_16 = 1500;
                                                                kotlin.jvm.functions.Function2 v5_27 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("完成").w0(1);
                                                                v6.a = v3_24;
                                                                v6.b = v14_1;
                                                                v6.c = v4_1;
                                                                v6.d = 0;
                                                                v6.e = 0;
                                                                v6.f = 0;
                                                                v6.g = 0;
                                                                v6.i = v1_23;
                                                                v6.l = 15;
                                                                kotlin.jvm.functions.Function2 v5_28 = v5_27.l0(3000, v6);
                                                                if (v5_28 != v2_2) {
                                                                    v10_10 = v3_24;
                                                                    v12_4 = v4_1;
                                                                    v13_1 = v14_1;
                                                                    v3_25 = v1_23;
                                                                    v1_1 = v5_28;
                                                                    v1_24 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                    if (v1_24 != 0) {
                                                                        v4_25 = v3_25;
                                                                        v3_26 = v10_10;
                                                                        if (v1_24 != 0) {
                                                                            v18_0 = 2;
                                                                            v6.a = v3_26;
                                                                            v6.b = v13_1;
                                                                            v6.c = v12_4;
                                                                            v6.i = v4_25;
                                                                            v6.l = 19;
                                                                            if (v3_26.n(v1_24, v6) != v2_2) {
                                                                                v7_14 = v3_26;
                                                                                v3_20 = v4_25;
                                                                                v4_20 = v12_4;
                                                                                v5_22 = v13_1;
                                                                                v6.a = v7_14;
                                                                                v6.b = v5_22;
                                                                                v6.c = v4_20;
                                                                                v6.i = v3_20;
                                                                                v6.l = 20;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                                    long v1_35 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("最多可设置").w0(1);
                                                                                    v6.a = v7_14;
                                                                                    v6.b = v5_22;
                                                                                    v6.c = v4_20;
                                                                                    v6.i = v3_20;
                                                                                    v6.l = 21;
                                                                                    if (v1_35.l0(8000, v6) != v2_2) {
                                                                                        v6.a = v7_14;
                                                                                        v6.b = v5_22;
                                                                                        v6.c = v4_20;
                                                                                        v6.i = v3_20;
                                                                                        v6.l = 22;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                                            long v1_40 = com.yunke.helper.script.Script.a.n();
                                                                                            boolean v8_5 = v4_20.size();
                                                                                            int v10_15 = new StringBuilder();
                                                                                            v10_15.append("---设置管理员：完成 共选");
                                                                                            v10_15.append(v8_5);
                                                                                            v10_15.append("人");
                                                                                            com.yunke.util.j.c(v1_40, v10_15.toString());
                                                                                            long v1_41 = v4_20.iterator();
                                                                                            while (v1_41.hasNext()) {
                                                                                                v5_22.invoke(((com.yunke.common.net.entity.GroupFriendsEntity) v1_41.next()), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                                                                                            }
                                                                                            v6.a = 0;
                                                                                            v6.b = 0;
                                                                                            v6.c = 0;
                                                                                            v6.i = v3_20;
                                                                                            v6.l = 23;
                                                                                            if (v7_14.g(v6) != v2_2) {
                                                                                                v2_4 = v3_20;
                                                                                                int v14_5;
                                                                                                if (v2_4 == 0) {
                                                                                                    v14_5 = v18_0;
                                                                                                } else {
                                                                                                    v14_5 = 1;
                                                                                                }
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v14_5);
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
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            com.yunke.rpa.api.By.a.f();
                                                                            v6.a = v3_26;
                                                                            v4_33 = 0;
                                                                            v6.b = 0;
                                                                            v6.c = 0;
                                                                            v6.l = 17;
                                                                            if (kotlinx.coroutines.DelayKt.delay(v7_16, v6) != v2_2) {
                                                                                v6.a = v4_33;
                                                                                v6.l = 18;
                                                                                if (v3_26.g(v6) != v2_2) {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        long v1_28 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("完成").w0(1);
                                                                        v6.a = v10_10;
                                                                        v6.b = v13_1;
                                                                        v6.c = v12_4;
                                                                        v6.i = v3_25;
                                                                        v6.l = 16;
                                                                        v1_1 = v1_28.l0(2000, v6);
                                                                        if (v1_1 != v2_2) {
                                                                            v11_1 = v10_10;
                                                                            v1_24 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                            v4_25 = v3_25;
                                                                            v3_26 = v11_1;
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                com.yunke.rpa.api.By.a.f();
                                                                v6.a = v3_24;
                                                                v4_34 = 0;
                                                                v6.b = 0;
                                                                v6.c = 0;
                                                                v6.d = 0;
                                                                v6.e = 0;
                                                                v6.f = 0;
                                                                v6.g = 0;
                                                                v6.l = 13;
                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                                    v6.a = v4_34;
                                                                    v6.l = 14;
                                                                    if (v3_24.g(v6) != v2_2) {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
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
                                                } else {
                                                    v6.a = 0;
                                                    v6.b = 0;
                                                    v6.c = 0;
                                                    v6.l = 9;
                                                    if (v3_21.g(v6) != v2_2) {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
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
                                    v6.a = 0;
                                    v6.b = 0;
                                    v6.c = 0;
                                    v6.l = 5;
                                    if (v3_17.g(v6) != v2_2) {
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
                        v6.a = v5_10;
                        v6.b = v1_2;
                        v6.c = v4_14;
                        v3_13 = 2;
                        v6.l = 2;
                        int v10_2 = v5_10.m("群管理", v6);
                        if (v10_2 != v2_2) {
                            v5_14 = v1_2;
                            v1_1 = v10_2;
                            v10_0 = v5_10;
                            if (v1_1 == 0) {
                                v3_9 = v4_14;
                                v4_10 = v5_14;
                                v5_10 = v10_0;
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v3_13);
                            }
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_15 = v6.h;
                v4_14 = ((kotlin.jvm.functions.Function2) v6.c);
                kotlin.jvm.functions.Function2 v5_16 = ((java.util.List) v6.b);
                Object v7_4 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_2 = v5_16;
                v5_10 = v7_4;
                break;
            case 2:
                int v3_12 = ((kotlin.jvm.functions.Function2) v6.c);
                long v4_13 = ((java.util.List) v6.b);
                kotlin.jvm.functions.Function2 v5_13 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = v5_13;
                v5_14 = v4_13;
                v4_14 = v3_12;
                v3_13 = 2;
                break;
            case 3:
                v3_9 = ((kotlin.jvm.functions.Function2) v6.c);
                v4_10 = ((java.util.List) v6.b);
                v5_10 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_9 = ((kotlin.jvm.functions.Function2) v6.c);
                v4_10 = ((java.util.List) v6.b);
                v5_10 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v3_5 = ((kotlin.jvm.functions.Function2) v6.c);
                v4_6 = ((java.util.List) v6.b);
                v5_6 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 2000;
                break;
            case 7:
                v3_5 = ((kotlin.jvm.functions.Function2) v6.c);
                v4_6 = ((java.util.List) v6.b);
                v5_6 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 2000;
                break;
            case 8:
                v3_5 = ((kotlin.jvm.functions.Function2) v6.c);
                v4_6 = ((java.util.List) v6.b);
                v5_6 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 2000;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
            case 10:
                v3_1 = ((kotlin.jvm.functions.Function2) v6.c);
                v4_3 = ((java.util.List) v6.b);
                v5_3 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = 2000;
                break;
            case 11:
                v3_1 = ((kotlin.jvm.functions.Function2) v6.c);
                v4_3 = ((java.util.List) v6.b);
                v5_3 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 12:
                v3_27 = v6.i;
                v10_16 = ((String) v6.g);
                v12_7 = ((com.yunke.common.net.entity.GroupFriendsEntity) v6.f);
                v13_0 = ((java.util.Iterator) v6.e);
                v4_1 = ((java.util.List) v6.d);
                v5_1 = ((java.util.Map) v6.c);
                v14_1 = ((kotlin.jvm.functions.Function2) v6.b);
                v7_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 13:
                v3_24 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_34 = 0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
            case 15:
                v3_25 = v6.i;
                v12_4 = ((java.util.List) v6.c);
                v13_1 = ((kotlin.jvm.functions.Function2) v6.b);
                v10_10 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v7_16 = 1500;
                break;
            case 16:
                v3_25 = v6.i;
                Object v7_22 = ((java.util.List) v6.c);
                boolean v8_15 = ((kotlin.jvm.functions.Function2) v6.b);
                v11_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_4 = v7_22;
                v13_1 = v8_15;
                v7_16 = 1500;
                break;
            case 17:
                v3_26 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_33 = 0;
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
            case 19:
                v3_20 = v6.i;
                v4_20 = ((java.util.List) v6.c);
                v5_22 = ((kotlin.jvm.functions.Function2) v6.b);
                v7_14 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v18_0 = 2;
                break;
            case 20:
                v3_20 = v6.i;
                v4_20 = ((java.util.List) v6.c);
                v5_22 = ((kotlin.jvm.functions.Function2) v6.b);
                v7_14 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v18_0 = 2;
                break;
            case 21:
                v3_20 = v6.i;
                v4_20 = ((java.util.List) v6.c);
                v5_22 = ((kotlin.jvm.functions.Function2) v6.b);
                v7_14 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v18_0 = 2;
                break;
            case 22:
                v3_20 = v6.i;
                v4_20 = ((java.util.List) v6.c);
                v5_22 = ((kotlin.jvm.functions.Function2) v6.b);
                v7_14 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v18_0 = 2;
                break;
            case 23:
                v2_4 = v6.i;
                kotlin.ResultKt.throwOnFailure(v1_1);
                v18_0 = 2;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
    }

    public final Object L(com.yunke.rpa.uni.BySelector p7, long p8, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.newScript.wechat.WechatGroupPicker$w v0_2;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$w)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$w(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$w) p10);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$w) p10).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$w) p10).e = (v1_2 - -2147483648);
            }
        }
        long v4_1;
        Object v10_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v4_1 = (System.currentTimeMillis() + p8);
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                java.util.List v7_3 = v0_2.b;
                boolean v9_1 = ((com.yunke.rpa.uni.BySelector) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
                v4_1 = v7_3;
                p7 = v9_1;
            }
        }
        do {
            Object v8_3 = com.yunke.rpa.uni.BySelector.G(p7, 0, 1, 0);
            if (v8_3 == null) {
                v8_3 = kotlin.collections.CollectionsKt.emptyList();
            }
            if (v8_3.isEmpty()) {
                if (System.currentTimeMillis() < v4_1) {
                    v0_2.a = p7;
                    v0_2.b = v4_1;
                    v0_2.e = 1;
                } else {
                    return kotlin.collections.CollectionsKt.emptyList();
                }
            } else {
                return v8_3;
            }
        } while(kotlinx.coroutines.DelayKt.delay(100, v0_2) != v1_1);
        return v1_1;
    }

    public final Object g(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$a)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$a(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$a) p18);
            Object v3_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$a) p18).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$a) p18).f = (v3_2 - -2147483648);
            }
        }
        int v4_0;
        int v12_1;
        int v13_0;
        int v4_2;
        int v4_3;
        int v12_0;
        Object v1_2 = v2_1.d;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v2_1.f;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_2);
            v2_1.f = 1;
            if (this.r(v2_1) != v3_1) {
                v4_2 = 0;
                v12_0 = 2;
                if (v4_2 >= v12_0) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    Object v1_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群聊名称").w0(1);
                    v2_1.a = v12_0;
                    v2_1.b = v4_2;
                    v2_1.f = 2;
                    v1_2 = v1_10.l0(1500, v2_1);
                    if (v1_2 != v3_1) {
                        Object v1_11;
                        if (v1_2 == null) {
                            v1_11 = 0;
                        } else {
                            v1_11 = 1;
                        }
                        int v13_4 = com.yunke.rpa.api.By.a.A("信息");
                        v2_1.a = v12_0;
                        v2_1.b = v4_2;
                        v2_1.c = v1_11;
                        v2_1.f = 3;
                        int v13_5 = v13_4.l0(1000, v2_1);
                        if (v13_5 != v3_1) {
                            v4_3 = v1_11;
                            v1_2 = v13_5;
                            v13_0 = v12_0;
                            v12_1 = v4_2;
                            Object v1_12;
                            if (v1_2 == null) {
                                v1_12 = 0;
                            } else {
                                v1_12 = 1;
                            }
                            if ((v4_3 != 0) || (v1_12 != null)) {
                                return kotlin.Unit.INSTANCE;
                            } else {
                                com.yunke.rpa.api.By.a.f();
                                v2_1.a = v13_0;
                                v2_1.b = v12_1;
                                v2_1.f = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                                    v4_0 = v12_1;
                                    v12_0 = v13_0;
                                    v4_2 = (v4_0 + 1);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v1_2);
            } else {
                if (v4_1 == 2) {
                    v4_2 = v2_1.b;
                    v12_0 = v2_1.a;
                    kotlin.ResultKt.throwOnFailure(v1_2);
                } else {
                    if (v4_1 == 3) {
                        v4_3 = v2_1.c;
                        v12_1 = v2_1.b;
                        v13_0 = v2_1.a;
                        kotlin.ResultKt.throwOnFailure(v1_2);
                    } else {
                        if (v4_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v4_0 = v2_1.b;
                            v12_0 = v2_1.a;
                            kotlin.ResultKt.throwOnFailure(v1_2);
                        }
                    }
                }
            }
        }
        return v3_1;
    }

    public final Object h(com.yunke.common.net.entity.GroupSettingEntity p34, java.util.List p35, java.util.List p36, kotlin.jvm.functions.Function3 p37, kotlin.jvm.functions.Function1 p38, kotlin.jvm.functions.Function3 p39, kotlin.jvm.functions.Function1 p40, kotlin.jvm.functions.Function1 p41, Integer p42, kotlin.coroutines.Continuation p43)
    {
        long v1_2;
        long v2_0;
        if (!(p43 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$b)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$b(this, p43);
        } else {
            v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$b) p43);
            long v2_87 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$b) p43).u;
            if ((v2_87 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$b) p43).u = (v2_87 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.common.net.entity.GroupFriendsEntity v0_53;
        com.yunke.common.net.entity.GroupFriendsEntity v6_22;
        int v34_31;
        String v9_7;
        StringBuilder v10_0;
        Boolean v12_23;
        int v34_32;
        long v2_52;
        com.yunke.common.net.entity.GroupFriendsEntity v0_128;
        long v2_53;
        com.yunke.common.net.entity.GroupFriendsEntity v0_203;
        com.yunke.common.net.entity.GroupFriendsEntity v0_130;
        Boolean v15_10;
        com.yunke.common.net.entity.GroupFriendsEntity v6_26;
        Boolean v12_27;
        Boolean v15_11;
        com.yunke.common.net.entity.GroupFriendsEntity v0_132;
        Boolean v15_12;
        String v4_5;
        int v28_21;
        StringBuilder v10_7;
        long v2_57;
        String v11_15;
        com.yunke.common.net.entity.GroupFriendsEntity v6_29;
        int v28_22;
        long v2_58;
        int v16_1;
        com.yunke.common.net.entity.GroupFriendsEntity v6_30;
        Boolean v12_32;
        int v7_27;
        com.yunke.common.net.entity.GroupFriendsEntity v6_31;
        Boolean v12_33;
        Number v3_63;
        StringBuilder v10_12;
        Number v3_64;
        int v8_0;
        int v8_1;
        int v7_31;
        int v29_4;
        com.yunke.common.net.entity.GroupFriendsEntity v0_212;
        int v8_2;
        com.yunke.common.net.entity.GroupFriendsEntity v0_68;
        String v4_13;
        com.yunke.common.net.entity.GroupFriendsEntity v6_37;
        int v8_3;
        int v7_33;
        com.yunke.common.net.entity.GroupFriendsEntity v6_38;
        int v8_4;
        int v7_34;
        long v2_67;
        String v9_24;
        int v8_5;
        String v11_25;
        int v5_1;
        long v1_1;
        int v7_36;
        com.yunke.common.net.entity.GroupFriendsEntity v0_144;
        String v11_26;
        com.yunke.common.net.entity.GroupFriendsEntity v6_41;
        String v4_17;
        String v9_26;
        int v8_7;
        com.yunke.common.net.entity.GroupFriendsEntity v6_42;
        int v5_3;
        long v1_3;
        Object v26_0;
        Number v3_0;
        String v9_27;
        int v8_8;
        Number v3_1;
        long v1_4;
        Object v26_1;
        Number v3_2;
        int v5_5;
        StringBuilder v10_22;
        long v1_5;
        Object v26_2;
        Number v3_3;
        String v11_31;
        String v9_30;
        long v1_6;
        Number v3_4;
        int v5_7;
        long v1_7;
        long v2_1;
        Number v3_5;
        String v27_1;
        String v4_23;
        int v7_43;
        com.yunke.common.net.entity.GroupFriendsEntity v0_6;
        long v2_2;
        StringBuilder v10_25;
        Number v3_6;
        String v9_33;
        int v5_0;
        String v27_2;
        int v5_9;
        long v1_9;
        String v4_25;
        long v2_4;
        com.yunke.common.net.entity.GroupFriendsEntity v0_81;
        StringBuilder v10_27;
        int v5_10;
        StringBuilder v10_28;
        int v7_46;
        com.yunke.common.net.entity.GroupFriendsEntity v0_83;
        int v8_17;
        int v5_12;
        long v2_6;
        int v8_18;
        long v1_13;
        com.yunke.common.net.entity.GroupFriendsEntity v0_156;
        com.yunke.common.net.entity.GroupFriendsEntity v0_85;
        long v2_8;
        StringBuilder v10_31;
        StringBuilder v10_32;
        long v2_9;
        String v4_30;
        String v4_31;
        int v7_51;
        String v4_0;
        long v2_10;
        com.yunke.common.net.entity.GroupFriendsEntity v0_233;
        int v30_3;
        String v27_10;
        long v2_11;
        String v4_32;
        int v13_0;
        long v2_12;
        com.yunke.common.net.entity.GroupFriendsEntity v0_161;
        int v13_1;
        String v27_0;
        StringBuilder v10_37;
        String v9_44;
        String v27_13;
        int v13_2;
        StringBuilder v10_38;
        String v9_45;
        StringBuilder v10_39;
        String v9_46;
        int v5_22;
        int v7_57;
        com.yunke.common.net.entity.GroupFriendsEntity v0_20;
        com.yunke.common.net.entity.GroupFriendsEntity v0_239;
        int v5_23;
        int v8_29;
        int v13_6;
        String v4_39;
        Number v3_21;
        Number v3_22;
        Boolean v24_0;
        int v7_60;
        Object v14_0;
        Object v14_1;
        int v5_26;
        int v7_61;
        kotlin.jvm.functions.Function1 v22_0;
        Object v14_2;
        int v5_27;
        String v4_42;
        long v1_27;
        int v34_2;
        com.yunke.common.net.entity.GroupFriendsEntity v0_99;
        long v1_28;
        Object v14_3;
        String v4_45;
        int v7_65;
        Number v3_27;
        int v34_5;
        String v4_46;
        int v8_37;
        com.yunke.common.net.entity.GroupFriendsEntity v0_248;
        long v2_26;
        int v34_7;
        int v8_38;
        Boolean v12_0;
        long v1_8;
        String v4_49;
        int v7_70;
        String v27_28;
        com.yunke.common.net.entity.GroupFriendsEntity v6_1;
        long v1_36;
        int v7_71;
        com.yunke.common.net.entity.GroupFriendsEntity v0_179;
        int v7_72;
        String v27_30;
        Boolean v12_4;
        int v34_12;
        Number v3_35;
        int v7_2;
        int v34_14;
        Number v3_37;
        Boolean v12_7;
        com.yunke.common.net.entity.GroupFriendsEntity v6_6;
        String v27_33;
        long v2_34;
        String v27_34;
        long v1_42;
        long v1_43;
        java.util.List v23;
        long v2_37;
        Object v14_19;
        int v7_7;
        com.yunke.common.net.entity.GroupFriendsEntity v6_10;
        Number v3_42;
        int v25_0;
        long v2_39;
        long v2_40;
        String v11_0;
        com.yunke.common.net.entity.GroupFriendsEntity v6_13;
        long v2_41;
        Object v14_23;
        long v2_42;
        String v9_0;
        int v7_12;
        Boolean v15_0;
        Boolean v15_1;
        int v28_8;
        Boolean v15_2;
        com.yunke.common.net.entity.GroupFriendsEntity v6_17;
        Boolean v15_3;
        String v9_4;
        int v28_10;
        int v7_16;
        int v34_28;
        com.yunke.common.net.entity.GroupFriendsEntity v0_127 = v1_2.s;
        Number v3_7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v14_14 = "添加成员";
        int v8_15 = "android.widget.TextView";
        int v17_0 = 0;
        switch (v1_2.u) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_127);
                v4_30 = p36;
                v6_30 = p37;
                v7_34 = p38;
                v9_27 = p39;
                v10_28 = p40;
                v11_25 = p41;
                v12_27 = p42;
                v23 = "android.widget.Button";
                v24_0 = "选择联系人";
                v22_0 = "完成";
                v13_2 = 0;
                v5_9 = new kotlin.jvm.internal.Ref$IntRef();
                v15_3 = v1_2;
                v0_161 = p34;
                v1_9 = p35;
                if ((v13_2 == 0) || ((!v4_30.isEmpty()) || (!v1_9.isEmpty()))) {
                    v25_0 = v8_15;
                    if (v13_2 < 30) {
                        v8_5 = (v13_2 + 1);
                        v15_3.a = v2_0;
                        v15_3.b = v0_161;
                        v15_3.c = v1_9;
                        v15_3.d = v4_30;
                        v15_3.e = v6_30;
                        v15_3.f = v7_34;
                        v15_3.g = v9_27;
                        v15_3.h = v10_28;
                        v15_3.i = v11_25;
                        v15_3.j = v12_27;
                        v15_3.k = v5_9;
                        v15_3.n = v8_5;
                        v15_3.u = 1;
                        int v13_4 = v2_0.t(v15_3);
                        if (v13_4 != v3_7) {
                            v1_8 = v0_161;
                            v0_156 = v13_4;
                            v13_0 = v6_30;
                            v6_29 = v5_9;
                            v5_1 = v4_30;
                            v4_5 = v1_9;
                            v11_0 = v7_34;
                            v7_33 = v11_25;
                            v10_27 = v9_27;
                            v9_26 = v10_28;
                            String v27_3;
                            if (((Boolean) v0_156).booleanValue()) {
                                v27_3 = v3_7;
                                v26_2 = v14_14;
                            } else {
                                com.yunke.common.net.entity.GroupFriendsEntity v0_172 = com.yunke.helper.script.Script.a.n();
                                v26_2 = v14_14;
                                Object v14_5 = new StringBuilder();
                                v27_3 = v3_7;
                                v14_5.append("---批次轮");
                                v14_5.append(v8_5);
                                v14_5.append("：起点复位失败，不在群信息页---");
                                com.yunke.util.j.c(v0_172, v14_5.toString());
                            }
                            com.yunke.common.net.entity.GroupFriendsEntity v0_173 = v2_0.B(v1_8);
                            v15_3.a = v2_0;
                            v15_3.b = v1_8;
                            v15_3.c = v4_5;
                            v15_3.d = v5_1;
                            v15_3.e = v13_0;
                            v15_3.f = v11_0;
                            v15_3.g = v10_27;
                            v15_3.h = v9_26;
                            v15_3.i = v7_33;
                            v15_3.j = v12_27;
                            v15_3.k = v6_29;
                            v15_3.n = v8_5;
                            v15_3.o = v0_173;
                            v15_3.u = 2;
                            Number v3_14 = v2_0.A(v15_3);
                            v14_2 = v27_3;
                            if (v3_14 != v14_2) {
                                v1_7 = v0_173;
                                v0_144 = v3_14;
                                v3_6 = v1_8;
                                v7_31 = v6_29;
                                v6_26 = v9_26;
                                v9_24 = v12_27;
                                v12_23 = v10_27;
                                v10_25 = v7_33;
                                int v34_18;
                                int v8_9;
                                com.yunke.common.net.entity.GroupFriendsEntity v0_174 = ((Integer) v0_144);
                                if (v9_24 == null) {
                                    v34_18 = v8_5;
                                    v8_9 = 0;
                                } else {
                                    v34_18 = v8_5;
                                    v8_9 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v9_24.intValue() - v7_31.element));
                                }
                                if ((v8_9 == 0) || (v8_9.intValue() > 0)) {
                                    com.yunke.common.net.entity.GroupFriendsEntity v35_13;
                                    String v27_7;
                                    if (v0_174 == null) {
                                        v27_7 = v7_31;
                                        v35_13 = v8_9;
                                        v7_7 = 0;
                                    } else {
                                        v35_13 = v8_9;
                                        int v8_11 = (v1_7 - v0_174.intValue());
                                        v27_7 = v7_31;
                                        if (v35_13 != null) {
                                            v8_11 = Math.min(v8_11, v35_13.intValue());
                                        }
                                        v7_7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v8_11);
                                    }
                                    if ((v7_7 == 0) || (v7_7.intValue() > 0)) {
                                        int v8_13 = v26_2;
                                        com.yunke.common.net.entity.GroupFriendsEntity v0_176 = com.yunke.rpa.api.By.a.z(v8_13);
                                        v15_3.a = v2_0;
                                        v15_3.b = v3_6;
                                        v15_3.c = v4_5;
                                        v15_3.d = v5_1;
                                        v15_3.e = v13_0;
                                        v15_3.f = v11_0;
                                        v15_3.g = v12_23;
                                        v15_3.h = v6_26;
                                        v15_3.i = v10_25;
                                        v15_3.j = v9_24;
                                        v15_3.k = v27_7;
                                        v15_3.l = v35_13;
                                        v15_3.m = v7_7;
                                        v15_3.n = v34_18;
                                        v15_3.u = 6;
                                        Object v26_3 = v2_0;
                                        com.yunke.common.net.entity.GroupFriendsEntity v0_177 = v0_176.l0(5000, v15_3);
                                        if (v0_177 != v14_2) {
                                            v2_12 = v34_18;
                                            v34_14 = v0_177;
                                            v0_128 = v6_26;
                                            v1_6 = v26_3;
                                            v6_10 = v35_13;
                                            v26_0 = v8_13;
                                            v8_4 = v12_23;
                                            v12_7 = v10_25;
                                            v10_7 = v9_24;
                                            v9_7 = v27_7;
                                            v27_10 = ((com.yunke.rpa.uni.UiObject) v34_14);
                                            if (v27_10 != null) {
                                                v3_4 = v2_12;
                                                v0_179 = v1_6;
                                                v1_5 = v3_6;
                                                v2_9 = v15_3;
                                                v15_2 = v8_4;
                                                v8_2 = v0_128;
                                                if (v27_10 != null) {
                                                    v2_9.a = v0_179;
                                                    v2_9.b = v1_5;
                                                    v2_9.c = v4_5;
                                                    v2_9.d = v5_1;
                                                    v2_9.e = v13_0;
                                                    v2_9.f = v11_0;
                                                    v2_9.g = v15_2;
                                                    v2_9.h = v8_2;
                                                    v2_9.i = v12_7;
                                                    v2_9.j = v10_7;
                                                    v2_9.k = v9_7;
                                                    v2_9.l = v6_10;
                                                    v2_9.m = v7_7;
                                                    v2_9.n = v3_4;
                                                    java.util.Iterator v40_1 = v0_179;
                                                    v2_9.u = 13;
                                                    if (com.yunke.rpa.uni.UiObject.B(v27_10, 0, 0, v2_9, 3, 0) != v14_2) {
                                                        v0_81 = v40_1;
                                                        v2_9.a = v0_81;
                                                        v2_9.b = v1_5;
                                                        v2_9.c = v4_5;
                                                        v2_9.d = v5_1;
                                                        v2_9.e = v13_0;
                                                        v2_9.f = v11_0;
                                                        v2_9.g = v15_2;
                                                        v2_9.h = v8_2;
                                                        v2_9.i = v12_7;
                                                        v2_9.j = v10_7;
                                                        v2_9.k = v9_7;
                                                        v2_9.l = v6_10;
                                                        v2_9.m = v7_7;
                                                        v2_9.n = v3_4;
                                                        String v27_12 = v0_81;
                                                        v2_9.u = 14;
                                                        if (kotlinx.coroutines.DelayKt.delay(2500, v2_9) != v14_2) {
                                                            v3_3 = v2_9;
                                                            v0_68 = v27_12;
                                                            v1_4 = v1_5;
                                                            v2_6 = v3_4;
                                                            v27_0 = v14_2;
                                                            int v28_2 = v2_6;
                                                            Object v14_12 = com.yunke.rpa.api.By.a.q(v25_0).n0(v24_0).w0(1);
                                                            v3_3.a = v0_68;
                                                            v3_3.b = v1_4;
                                                            v3_3.c = v4_5;
                                                            v3_3.d = v5_1;
                                                            v3_3.e = v13_0;
                                                            v3_3.f = v11_0;
                                                            v3_3.g = v15_2;
                                                            v3_3.h = v8_2;
                                                            v3_3.i = v12_7;
                                                            v3_3.j = v10_7;
                                                            v3_3.k = v9_7;
                                                            v3_3.l = v6_10;
                                                            v3_3.m = v7_7;
                                                            long v2_33 = v28_2;
                                                            v3_3.n = v2_33;
                                                            int v28_3 = v0_68;
                                                            v3_3.u = 15;
                                                            int v29_2 = v1_4;
                                                            Object v14_13 = v14_12.l0(5000, v3_3);
                                                            v0_53 = v27_0;
                                                            if (v14_13 != v0_53) {
                                                                v34_7 = v14_13;
                                                                v14_1 = v15_2;
                                                                v1_3 = v28_3;
                                                                v15_1 = v8_2;
                                                                v8_1 = v6_10;
                                                                v6_6 = v3_3;
                                                                v3_2 = v2_33;
                                                                v2_4 = v29_2;
                                                                if (v34_7 == 0) {
                                                                    v27_13 = v17_0;
                                                                } else {
                                                                    v27_13 = 1;
                                                                }
                                                                if (v27_13 != null) {
                                                                    int v28 = v3_2;
                                                                    if (v27_13 != null) {
                                                                        int v7_44;
                                                                        if (v7_7 == 0) {
                                                                            v7_44 = 40;
                                                                        } else {
                                                                            v7_44 = v7_7.intValue();
                                                                        }
                                                                        int v8_14;
                                                                        if (v8_1 == 0) {
                                                                            v8_14 = 40;
                                                                        } else {
                                                                            v8_14 = v8_1.intValue();
                                                                        }
                                                                        v7_46 = Math.min(40, Math.min(v7_44, v8_14));
                                                                        v8_17 = v17_0;
                                                                        if ((v4_5.isEmpty()) || (v7_46 <= 0)) {
                                                                            v6_17 = v1_3;
                                                                            v1_2 = v6_6;
                                                                            v8_18 = v8_17;
                                                                            if ((v5_1.isEmpty()) || (v7_46 <= 0)) {
                                                                                if (v8_18 != 0) {
                                                                                    int v7_50 = com.yunke.rpa.api.By.a.q(v23).r0(v22_0).w0(1);
                                                                                    v1_2.a = v6_17;
                                                                                    v1_2.b = v2_4;
                                                                                    v1_2.c = v4_5;
                                                                                    v1_2.d = v5_1;
                                                                                    v1_2.e = v13_0;
                                                                                    v1_2.f = v11_0;
                                                                                    v1_2.g = v14_1;
                                                                                    v1_2.h = v15_1;
                                                                                    v1_2.i = v12_7;
                                                                                    v1_2.j = v10_7;
                                                                                    v1_2.k = v9_7;
                                                                                    v1_2.l = 0;
                                                                                    v1_2.m = 0;
                                                                                    v1_2.n = v3_2;
                                                                                    v1_2.u = 33;
                                                                                    v8_3 = v2_4;
                                                                                    String v27_24 = v3_2;
                                                                                    v7_51 = v7_50.l0(3000, v1_2);
                                                                                    if (v7_51 != v0_53) {
                                                                                        v2_39 = v13_0;
                                                                                        v13_1 = v11_0;
                                                                                        v11_15 = v10_7;
                                                                                        v10_31 = v9_7;
                                                                                        v9_30 = v1_2;
                                                                                        v1_27 = v27_24;
                                                                                        int v7_52 = ((com.yunke.rpa.uni.UiObject) v7_51);
                                                                                        if (v7_52 != 0) {
                                                                                            v2_40 = v7_52;
                                                                                            v7_36 = v1_27;
                                                                                            v1_28 = v5_1;
                                                                                            v5_12 = v25_0;
                                                                                            v3_22 = v2_39;
                                                                                            if (v2_40 != 0) {
                                                                                                v17_0 = 0;
                                                                                                v9_30.a = v6_17;
                                                                                                v9_30.b = v8_3;
                                                                                                v9_30.c = v4_5;
                                                                                                v9_30.d = v1_28;
                                                                                                v9_30.e = v3_22;
                                                                                                v9_30.f = v13_1;
                                                                                                v9_30.g = v14_1;
                                                                                                v9_30.h = v15_1;
                                                                                                v9_30.i = v12_7;
                                                                                                v9_30.j = v11_15;
                                                                                                v9_30.k = v10_31;
                                                                                                v9_30.n = v7_36;
                                                                                                int v34_25 = v1_28;
                                                                                                v9_30.u = 41;
                                                                                                if (v6_17.n(v2_40, v9_30) != v0_53) {
                                                                                                    v1_13 = v34_25;
                                                                                                    v9_30.a = v6_17;
                                                                                                    v9_30.b = v8_3;
                                                                                                    v9_30.c = v4_5;
                                                                                                    v9_30.d = v1_13;
                                                                                                    v9_30.e = v3_22;
                                                                                                    v9_30.f = v13_1;
                                                                                                    v9_30.g = v14_1;
                                                                                                    v9_30.h = v15_1;
                                                                                                    v9_30.i = v12_7;
                                                                                                    v9_30.j = v11_15;
                                                                                                    v9_30.k = v10_31;
                                                                                                    v9_30.n = v7_36;
                                                                                                    v9_30.u = 42;
                                                                                                    if (v6_17.q(v9_30) != v0_53) {
                                                                                                        v27_1 = v5_12;
                                                                                                        long v2_48 = com.yunke.rpa.api.By.a.q(v5_12).n0("群聊名称").w0(1);
                                                                                                        v9_30.a = v6_17;
                                                                                                        v9_30.b = v8_3;
                                                                                                        v9_30.c = v4_5;
                                                                                                        v9_30.d = v1_13;
                                                                                                        v9_30.e = v3_22;
                                                                                                        v9_30.f = v13_1;
                                                                                                        v9_30.g = v14_1;
                                                                                                        v9_30.h = v15_1;
                                                                                                        v9_30.i = v12_7;
                                                                                                        v9_30.j = v11_15;
                                                                                                        v9_30.k = v10_31;
                                                                                                        v9_30.n = v7_36;
                                                                                                        v9_30.u = 43;
                                                                                                        v5_5 = v4_5;
                                                                                                        if (v2_48.l0(8000, v9_30) != v0_53) {
                                                                                                            v4_23 = v10_31;
                                                                                                            v10_22 = v14_1;
                                                                                                            v2_26 = v3_22;
                                                                                                            v9_30.a = v6_17;
                                                                                                            v9_30.b = v8_3;
                                                                                                            v9_30.c = v5_5;
                                                                                                            v9_30.d = v1_13;
                                                                                                            v9_30.e = v2_26;
                                                                                                            v9_30.f = v13_1;
                                                                                                            v9_30.g = v10_22;
                                                                                                            v9_30.h = v15_1;
                                                                                                            v9_30.i = v12_7;
                                                                                                            v9_30.j = v11_15;
                                                                                                            v9_30.k = v4_23;
                                                                                                            v9_30.n = v7_36;
                                                                                                            v9_30.u = 44;
                                                                                                            v3_5 = v1_13;
                                                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v9_30) != v0_53) {
                                                                                                                v2_8 = v4_23;
                                                                                                                v4_17 = v7_36;
                                                                                                                v1_2 = v9_30;
                                                                                                                v7_12 = v10_22;
                                                                                                                v10_12 = v12_7;
                                                                                                                v12_4 = v2_26;
                                                                                                                v9_4 = v15_1;
                                                                                                                if (v9_4 == null) {
                                                                                                                    v15_3 = v1_2;
                                                                                                                    v1_9 = v5_5;
                                                                                                                    v5_9 = v2_8;
                                                                                                                    v2_0 = v6_17;
                                                                                                                    v6_30 = v12_4;
                                                                                                                    v12_27 = v11_15;
                                                                                                                    v11_25 = v10_12;
                                                                                                                    v10_28 = v9_4;
                                                                                                                    v9_27 = v7_12;
                                                                                                                    v7_34 = v13_1;
                                                                                                                    v13_2 = v4_17;
                                                                                                                    v4_30 = v3_5;
                                                                                                                    v3_7 = v0_53;
                                                                                                                    v0_161 = v8_3;
                                                                                                                    v14_14 = v26_0;
                                                                                                                    v8_15 = v27_1;
                                                                                                                } else {
                                                                                                                    v1_2.a = v6_17;
                                                                                                                    v1_2.b = v8_3;
                                                                                                                    v1_2.c = v5_5;
                                                                                                                    v1_2.d = v3_5;
                                                                                                                    v1_2.e = v12_4;
                                                                                                                    v1_2.f = v13_1;
                                                                                                                    v1_2.g = v7_12;
                                                                                                                    v1_2.h = v9_4;
                                                                                                                    v1_2.i = v10_12;
                                                                                                                    v1_2.j = v11_15;
                                                                                                                    v1_2.k = v2_8;
                                                                                                                    v1_2.n = v4_17;
                                                                                                                    v1_2.u = 45;
                                                                                                                    if (v9_4.invoke(v1_2) != v0_53) {
                                                                                                                    } else {
                                                                                                                        return v0_53;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---提交批次失败：关弹窗重找后仍未找到[完成]按钮---");
                                                                                                v2_52 = v1_28.iterator();
                                                                                                v6_37 = v1_28;
                                                                                                v5_22 = v3_22;
                                                                                                v7_60 = v4_5;
                                                                                                v1_2 = v9_30;
                                                                                                v4_45 = v13_1;
                                                                                                while (v2_52.hasNext()) {
                                                                                                    Number v3_52 = ((com.yunke.common.net.entity.GroupFriendsEntity) v2_52.next());
                                                                                                    int v8_25 = kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
                                                                                                    v1_2.a = v7_60;
                                                                                                    v1_2.b = v6_37;
                                                                                                    v1_2.c = v5_22;
                                                                                                    v1_2.d = v4_45;
                                                                                                    v1_2.e = v2_52;
                                                                                                    v1_2.f = 0;
                                                                                                    v1_2.g = 0;
                                                                                                    v1_2.h = 0;
                                                                                                    v1_2.i = 0;
                                                                                                    v1_2.j = 0;
                                                                                                    v1_2.k = 0;
                                                                                                    v1_2.u = 38;
                                                                                                    if (v5_22.invoke(v3_52, v8_25, v1_2) == v0_53) {
                                                                                                        return v0_53;
                                                                                                    }
                                                                                                }
                                                                                                v2_53 = v7_60.iterator();
                                                                                                while (v2_53.hasNext()) {
                                                                                                    Number v3_49 = ((com.yunke.common.net.entity.GroupFriendsEntity) v2_53.next());
                                                                                                    int v8_24 = kotlin.coroutines.jvm.internal.Boxing.boxInt(3);
                                                                                                    v1_2.a = v7_60;
                                                                                                    v1_2.b = v6_37;
                                                                                                    v1_2.c = v5_22;
                                                                                                    v1_2.d = v4_45;
                                                                                                    v1_2.e = v2_53;
                                                                                                    v1_2.f = 0;
                                                                                                    v1_2.g = 0;
                                                                                                    v1_2.h = 0;
                                                                                                    v1_2.i = 0;
                                                                                                    v1_2.j = 0;
                                                                                                    v1_2.k = 0;
                                                                                                    v1_2.u = 39;
                                                                                                    if (v5_22.invoke(v3_49, v8_24, v1_2) == v0_53) {
                                                                                                        return v0_53;
                                                                                                    }
                                                                                                }
                                                                                                v6_37.clear();
                                                                                                v7_60.clear();
                                                                                                v1_2.a = 0;
                                                                                                v1_2.b = 0;
                                                                                                v1_2.c = 0;
                                                                                                v1_2.d = 0;
                                                                                                v1_2.e = 0;
                                                                                                v1_2.f = 0;
                                                                                                v1_2.g = 0;
                                                                                                v1_2.h = 0;
                                                                                                v1_2.i = 0;
                                                                                                v1_2.j = 0;
                                                                                                v1_2.k = 0;
                                                                                                v1_2.u = 40;
                                                                                                if (v4_45.invoke(v1_2) != v0_53) {
                                                                                                    v17_0 = 0;
                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            Number v3_26 = com.yunke.rpa.api.By.a.q(v25_0).r0(v22_0).w0(1);
                                                                                            v9_30.a = v6_17;
                                                                                            v9_30.b = v8_3;
                                                                                            v9_30.c = v4_5;
                                                                                            v9_30.d = v5_1;
                                                                                            v9_30.e = v2_39;
                                                                                            v9_30.f = v13_1;
                                                                                            v9_30.g = v14_1;
                                                                                            v9_30.h = v15_1;
                                                                                            v9_30.i = v12_7;
                                                                                            v9_30.j = v11_15;
                                                                                            v9_30.k = v10_31;
                                                                                            v9_30.n = v1_27;
                                                                                            v9_30.u = 34;
                                                                                            v7_36 = v1_27;
                                                                                            String v27_26 = v2_39;
                                                                                            v3_27 = v3_26.l0(2000, v9_30);
                                                                                            if (v3_27 != v0_53) {
                                                                                                v1_2 = v9_30;
                                                                                                v9_33 = v15_1;
                                                                                                v2_41 = v27_26;
                                                                                                Number v3_28 = ((com.yunke.rpa.uni.UiObject) v3_27);
                                                                                                if (v3_28 != null) {
                                                                                                    v3_22 = v2_41;
                                                                                                    v2_40 = v3_28;
                                                                                                    v15_1 = v9_33;
                                                                                                    v9_30 = v1_2;
                                                                                                    v1_28 = v5_1;
                                                                                                    v5_12 = v25_0;
                                                                                                } else {
                                                                                                    v1_2.a = v6_17;
                                                                                                    v1_2.b = v8_3;
                                                                                                    v1_2.c = v4_5;
                                                                                                    v1_2.d = v5_1;
                                                                                                    v1_2.e = v2_41;
                                                                                                    v1_2.f = v13_1;
                                                                                                    v1_2.g = v14_1;
                                                                                                    v1_2.h = v9_33;
                                                                                                    v1_2.i = v12_7;
                                                                                                    v1_2.j = v11_15;
                                                                                                    v1_2.k = v10_31;
                                                                                                    v1_2.n = v7_36;
                                                                                                    v1_2.u = 35;
                                                                                                    if (v6_17.r(v1_2) != v0_53) {
                                                                                                        Number v3_34 = com.yunke.rpa.api.By.a.q(v23).r0(v22_0).w0(1);
                                                                                                        v1_2.a = v6_17;
                                                                                                        v1_2.b = v8_3;
                                                                                                        v1_2.c = v4_5;
                                                                                                        v1_2.d = v5_1;
                                                                                                        v1_2.e = v2_41;
                                                                                                        v1_2.f = v13_1;
                                                                                                        v1_2.g = v14_1;
                                                                                                        v1_2.h = v9_33;
                                                                                                        v1_2.i = v12_7;
                                                                                                        v1_2.j = v11_15;
                                                                                                        v1_2.k = v10_31;
                                                                                                        v1_2.n = v7_36;
                                                                                                        v1_2.u = 36;
                                                                                                        v15_10 = v4_5;
                                                                                                        String v27_27 = v5_1;
                                                                                                        v3_35 = v3_34.l0(2000, v1_2);
                                                                                                        if (v3_35 != v0_53) {
                                                                                                            v4_39 = v2_41;
                                                                                                            v2_42 = v1_2;
                                                                                                            v1_28 = v27_27;
                                                                                                            Number v3_36 = ((com.yunke.rpa.uni.UiObject) v3_35);
                                                                                                            if (v3_36 != null) {
                                                                                                                v27_28 = v4_39;
                                                                                                                v7_57 = v3_36;
                                                                                                                v3_37 = v7_36;
                                                                                                                v9_30 = v2_42;
                                                                                                                v2_40 = v7_57;
                                                                                                                v7_36 = v3_37;
                                                                                                                v3_22 = v27_28;
                                                                                                                v4_5 = v15_10;
                                                                                                                v15_1 = v9_33;
                                                                                                            } else {
                                                                                                                Number v3_41 = com.yunke.rpa.api.By.a.q(v25_0).r0(v22_0).w0(1);
                                                                                                                v2_42.a = v6_17;
                                                                                                                v2_42.b = v8_3;
                                                                                                                v2_42.c = v15_10;
                                                                                                                v2_42.d = v1_28;
                                                                                                                v2_42.e = v4_39;
                                                                                                                v2_42.f = v13_1;
                                                                                                                v2_42.g = v14_1;
                                                                                                                v2_42.h = v9_33;
                                                                                                                v2_42.i = v12_7;
                                                                                                                v2_42.j = v11_15;
                                                                                                                v2_42.k = v10_31;
                                                                                                                v2_42.n = v7_36;
                                                                                                                v2_42.u = 37;
                                                                                                                v27_28 = v4_39;
                                                                                                                v3_42 = v3_41.l0(1500, v2_42);
                                                                                                                if (v3_42 != v0_53) {
                                                                                                                    v4_42 = v10_31;
                                                                                                                    v10_32 = v14_1;
                                                                                                                    v7_57 = ((com.yunke.rpa.uni.UiObject) v3_42);
                                                                                                                    v3_37 = v7_36;
                                                                                                                    v14_1 = v10_32;
                                                                                                                    v10_31 = v4_42;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---本轮无任何选中（标签可勾尽0/人选失败/已在群过滤），剩余记失败走群级兜底---");
                                                                                    v2_57 = v5_1.iterator();
                                                                                    v7_61 = v4_5;
                                                                                    v6_38 = v5_1;
                                                                                    v4_46 = v11_0;
                                                                                    v5_23 = v13_0;
                                                                                    while (v2_57.hasNext()) {
                                                                                        Number v3_61 = ((com.yunke.common.net.entity.GroupFriendsEntity) v2_57.next());
                                                                                        int v8_27 = kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
                                                                                        v1_2.a = v7_61;
                                                                                        v1_2.b = v6_38;
                                                                                        v1_2.c = v5_23;
                                                                                        v1_2.d = v4_46;
                                                                                        v1_2.e = v2_57;
                                                                                        v1_2.f = 0;
                                                                                        v1_2.g = 0;
                                                                                        v1_2.h = 0;
                                                                                        v1_2.i = 0;
                                                                                        v1_2.j = 0;
                                                                                        v1_2.k = 0;
                                                                                        v1_2.l = 0;
                                                                                        v1_2.m = 0;
                                                                                        v1_2.u = 30;
                                                                                        if (v5_23.invoke(v3_61, v8_27, v1_2) == v0_53) {
                                                                                            return v0_53;
                                                                                        }
                                                                                    }
                                                                                    v2_58 = v7_61.iterator();
                                                                                    while (v2_58.hasNext()) {
                                                                                        Number v3_58 = ((com.yunke.common.net.entity.GroupFriendsEntity) v2_58.next());
                                                                                        int v8_26 = kotlin.coroutines.jvm.internal.Boxing.boxInt(3);
                                                                                        v1_2.a = v7_61;
                                                                                        v1_2.b = v6_38;
                                                                                        v1_2.c = v5_23;
                                                                                        v1_2.d = v4_46;
                                                                                        v1_2.e = v2_58;
                                                                                        v1_2.f = 0;
                                                                                        v1_2.g = 0;
                                                                                        v1_2.h = 0;
                                                                                        v1_2.i = 0;
                                                                                        v1_2.j = 0;
                                                                                        v1_2.k = 0;
                                                                                        v1_2.l = 0;
                                                                                        v1_2.m = 0;
                                                                                        v1_2.u = 31;
                                                                                        if (v5_23.invoke(v3_58, v8_26, v1_2) == v0_53) {
                                                                                            return v0_53;
                                                                                        }
                                                                                    }
                                                                                    v6_38.clear();
                                                                                    v7_61.clear();
                                                                                    v1_2.a = 0;
                                                                                    v1_2.b = 0;
                                                                                    v1_2.c = 0;
                                                                                    v1_2.d = 0;
                                                                                    v1_2.e = 0;
                                                                                    v1_2.f = 0;
                                                                                    v1_2.g = 0;
                                                                                    v1_2.h = 0;
                                                                                    v1_2.i = 0;
                                                                                    v1_2.j = 0;
                                                                                    v1_2.k = 0;
                                                                                    v1_2.l = 0;
                                                                                    v1_2.m = 0;
                                                                                    v1_2.u = 32;
                                                                                    if (v4_46.invoke(v1_2) != v0_53) {
                                                                                        v17_0 = 0;
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                String v27_29 = v0_53;
                                                                                com.yunke.common.net.entity.GroupFriendsEntity v0_227 = ((com.yunke.common.net.entity.GroupFriendsEntity) v5_1.remove(v17_0));
                                                                                int v28_14 = v8_18;
                                                                                int v8_28 = v0_227.getNickname();
                                                                                int v34_27 = v7_46;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_28, "person.nickname");
                                                                                int v7_63 = v0_227.getType();
                                                                                v1_2.a = v6_17;
                                                                                v1_2.b = v2_4;
                                                                                v1_2.c = v4_5;
                                                                                v1_2.d = v5_1;
                                                                                v1_2.e = v13_0;
                                                                                v1_2.f = v11_0;
                                                                                v1_2.g = v14_1;
                                                                                v1_2.h = v15_1;
                                                                                v1_2.i = v12_7;
                                                                                v1_2.j = v10_7;
                                                                                v1_2.k = v9_7;
                                                                                v1_2.l = v0_227;
                                                                                com.yunke.common.net.entity.GroupFriendsEntity v35_22 = v0_227;
                                                                                v1_2.m = 0;
                                                                                v1_2.n = v3_2;
                                                                                v1_2.o = v34_27;
                                                                                v1_2.p = v28_14;
                                                                                v1_2.u = 27;
                                                                                com.yunke.common.net.entity.GroupFriendsEntity v0_232 = v24_0;
                                                                                int v7_64 = v6_17.l(v8_28, v7_63, v0_232, v1_2);
                                                                                v8_29 = v27_29;
                                                                                if (v7_64 != v8_29) {
                                                                                    v9_44 = v34_27;
                                                                                    v34_28 = v7_64;
                                                                                    v7_65 = v15_1;
                                                                                    v15_11 = v10_7;
                                                                                    v10_37 = v3_2;
                                                                                    v3_63 = v1_2;
                                                                                    v1_36 = v14_1;
                                                                                    v14_19 = v9_7;
                                                                                    v24_0 = v0_232;
                                                                                    v0_233 = v12_7;
                                                                                    v27_30 = v28_14;
                                                                                    v12_32 = v35_22;
                                                                                    int v28_18;
                                                                                    if (!((Boolean) v34_28).booleanValue()) {
                                                                                        v28_18 = v14_19;
                                                                                        v14_2 = v8_29;
                                                                                        int v8_30 = kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
                                                                                        v3_63.a = v6_17;
                                                                                        v3_63.b = v2_4;
                                                                                        v3_63.c = v4_5;
                                                                                        v3_63.d = v5_1;
                                                                                        v3_63.e = v13_0;
                                                                                        v3_63.f = v11_0;
                                                                                        v3_63.g = v1_36;
                                                                                        v3_63.h = v7_65;
                                                                                        v3_63.i = v0_233;
                                                                                        v3_63.j = v15_11;
                                                                                        int v29_5 = v0_233;
                                                                                        v3_63.k = v28_18;
                                                                                        v3_63.l = 0;
                                                                                        v3_63.n = v10_37;
                                                                                        v3_63.o = v9_44;
                                                                                        v3_63.p = v27_30;
                                                                                        v3_63.u = 29;
                                                                                        if (v13_0.invoke(v12_32, v8_30, v3_63) != v14_2) {
                                                                                            v0_239 = v1_36;
                                                                                            v1_2 = v3_63;
                                                                                            v3_2 = v10_37;
                                                                                            v10_7 = v15_11;
                                                                                            v8_18 = v27_30;
                                                                                            v12_7 = v29_5;
                                                                                        } else {
                                                                                            v0_53 = v14_2;
                                                                                            return v0_53;
                                                                                        }
                                                                                    } else {
                                                                                        v9_44--;
                                                                                        int v34_29 = v8_29;
                                                                                        v14_19.element = (v14_19.element + 1);
                                                                                        int v8_33 = kotlin.coroutines.jvm.internal.Boxing.boxInt(1);
                                                                                        v3_63.a = v6_17;
                                                                                        v3_63.b = v2_4;
                                                                                        v3_63.c = v4_5;
                                                                                        v3_63.d = v5_1;
                                                                                        v3_63.e = v13_0;
                                                                                        v3_63.f = v11_0;
                                                                                        v3_63.g = v1_36;
                                                                                        v3_63.h = v7_65;
                                                                                        v3_63.i = v0_233;
                                                                                        v3_63.j = v15_11;
                                                                                        v3_63.k = v14_19;
                                                                                        v28_18 = v14_19;
                                                                                        v3_63.l = 0;
                                                                                        v3_63.n = v10_37;
                                                                                        v3_63.o = v9_44;
                                                                                        v3_63.p = 1;
                                                                                        v3_63.u = 28;
                                                                                        v14_2 = v34_29;
                                                                                        if (v13_0.invoke(v12_32, v8_33, v3_63) != v14_2) {
                                                                                            v12_7 = v0_233;
                                                                                            v0_239 = v1_36;
                                                                                            v1_2 = v3_63;
                                                                                            v3_2 = v10_37;
                                                                                            v10_7 = v15_11;
                                                                                            v8_18 = 1;
                                                                                        }
                                                                                    }
                                                                                    v15_1 = v7_65;
                                                                                    v7_46 = v9_44;
                                                                                    v9_7 = v28_18;
                                                                                    v14_1 = v0_239;
                                                                                    v0_53 = v14_2;
                                                                                    v17_0 = 0;
                                                                                } else {
                                                                                    v0_53 = v8_29;
                                                                                    return v0_53;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            int v28_19 = v0_53;
                                                                            com.yunke.common.net.entity.GroupFriendsEntity v0_243 = ((com.yunke.common.net.entity.GroupFriendsEntity) kotlin.collections.CollectionsKt.first(v4_5));
                                                                            String v27_32 = v8_17;
                                                                            int v36_17 = v7_46;
                                                                            int v8_36 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$d(v14_1, v0_243, 0);
                                                                            v6_6.a = v1_3;
                                                                            v6_6.b = v2_4;
                                                                            v6_6.c = v4_5;
                                                                            v6_6.d = v5_1;
                                                                            v6_6.e = v13_0;
                                                                            v6_6.f = v11_0;
                                                                            v6_6.g = v14_1;
                                                                            v6_6.h = v15_1;
                                                                            v6_6.i = v12_7;
                                                                            v6_6.j = v10_7;
                                                                            v6_6.k = v9_7;
                                                                            v6_6.l = v0_243;
                                                                            v6_6.m = 0;
                                                                            v6_6.n = v3_2;
                                                                            int v7_68 = v36_17;
                                                                            v6_6.o = v7_68;
                                                                            com.yunke.common.net.entity.GroupFriendsEntity v35_23 = v0_243;
                                                                            v6_6.p = v27_32;
                                                                            v6_6.q = v7_68;
                                                                            v6_6.u = 25;
                                                                            int v34_30 = v1_3;
                                                                            java.util.Iterator v40_2 = v6_6;
                                                                            com.yunke.common.net.entity.GroupFriendsEntity v0_247 = com.yunke.helper.newScript.wechat.WechatGroupPicker.k(v34_30, v35_23, v36_17, "选择联系人", 0, v8_36, v40_2, 8, 0);
                                                                            v6_41 = v34_30;
                                                                            v1_2 = v40_2;
                                                                            v8_29 = v28_19;
                                                                            if (v0_247 != v8_29) {
                                                                                v34_31 = v0_247;
                                                                                v0_248 = v35_23;
                                                                                v28_21 = v8_29;
                                                                                v8_37 = v9_7;
                                                                                v9_45 = v7_68;
                                                                                v7_70 = v10_7;
                                                                                v10_38 = v3_2;
                                                                                v3_64 = v27_32;
                                                                                v27_33 = v9_45;
                                                                                int v29_9;
                                                                                v30_3 = v3_64;
                                                                                Number v3_65 = ((Number) v34_31).intValue();
                                                                                if (v3_65 <= null) {
                                                                                    v29_9 = 3;
                                                                                } else {
                                                                                    v29_9 = 1;
                                                                                }
                                                                                v34_32 = v3_65;
                                                                                Number v3_66 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v29_9);
                                                                                v1_2.a = v6_41;
                                                                                v1_2.b = v2_4;
                                                                                v1_2.c = v4_5;
                                                                                v1_2.d = v5_1;
                                                                                v1_2.e = v13_0;
                                                                                v1_2.f = v11_0;
                                                                                v1_2.g = v14_1;
                                                                                v1_2.h = v15_1;
                                                                                v1_2.i = v12_7;
                                                                                v1_2.j = v7_70;
                                                                                v1_2.k = v8_37;
                                                                                v1_2.l = v0_248;
                                                                                v1_2.n = v10_38;
                                                                                v1_2.o = v9_45;
                                                                                int v29_10 = v2_4;
                                                                                v1_2.p = v30_3;
                                                                                v1_2.q = v27_33;
                                                                                v1_2.r = v34_32;
                                                                                v1_2.u = 26;
                                                                                v3_7 = v28_21;
                                                                                if (v13_0.invoke(v0_248, v3_66, v1_2) != v3_7) {
                                                                                    v7_71 = v1_2;
                                                                                    v1_3 = v6_41;
                                                                                    v6_42 = v5_1;
                                                                                    v5_26 = v27_33;
                                                                                    v27_34 = v14_1;
                                                                                    v14_23 = v12_7;
                                                                                    v12_33 = v7_70;
                                                                                    v28_22 = v15_1;
                                                                                    v2_4 = v29_10;
                                                                                    v15_12 = v13_0;
                                                                                    v13_6 = v11_0;
                                                                                    v11_31 = v8_37;
                                                                                    v8_38 = v9_45;
                                                                                    v9_46 = v10_38;
                                                                                    v10_39 = v0_248;
                                                                                    com.yunke.common.net.entity.GroupFriendsEntity v0_249 = v34_32;
                                                                                    if (v0_249 >= null) {
                                                                                        v8_38 -= v0_249;
                                                                                        int v34_33 = v1_3;
                                                                                        v11_31.element = (v11_31.element + v0_249);
                                                                                        if (v0_249 > null) {
                                                                                            v30_3 = 1;
                                                                                        }
                                                                                        if ((v0_249 < v5_26) || (v0_249 == null)) {
                                                                                            v4_5.remove(v10_39);
                                                                                        }
                                                                                        v1_3 = v34_33;
                                                                                    } else {
                                                                                        v4_5.remove(v10_39);
                                                                                    }
                                                                                    v0_53 = v3_7;
                                                                                    v5_1 = v6_42;
                                                                                    v6_6 = v7_71;
                                                                                    v7_46 = v8_38;
                                                                                    v3_2 = v9_46;
                                                                                    v9_7 = v11_31;
                                                                                    v10_7 = v12_33;
                                                                                    v11_0 = v13_6;
                                                                                    v12_7 = v14_23;
                                                                                    v13_0 = v15_12;
                                                                                    v14_1 = v27_34;
                                                                                    v15_1 = v28_22;
                                                                                    v8_17 = v30_3;
                                                                                } else {
                                                                                    v0_53 = v3_7;
                                                                                    return v0_53;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---进[添加成员]页失败：未进入选择联系人页---");
                                                                        if (v12_7 == null) {
                                                                            v1_42 = v5_1.iterator();
                                                                            v7_72 = v4_5;
                                                                            v2_67 = v5_1;
                                                                            v4_49 = v11_0;
                                                                            v5_27 = v13_0;
                                                                            while (v1_42.hasNext()) {
                                                                                Number v3_73 = ((com.yunke.common.net.entity.GroupFriendsEntity) v1_42.next());
                                                                                int v8_40 = kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
                                                                                v6_6.a = v7_72;
                                                                                v6_6.b = v2_67;
                                                                                v6_6.c = v5_27;
                                                                                v6_6.d = v4_49;
                                                                                v6_6.e = v1_42;
                                                                                v6_6.f = 0;
                                                                                v6_6.g = 0;
                                                                                v6_6.h = 0;
                                                                                v6_6.i = 0;
                                                                                v6_6.j = 0;
                                                                                v6_6.k = 0;
                                                                                v6_6.l = 0;
                                                                                v6_6.m = 0;
                                                                                v6_6.u = 22;
                                                                                if (v5_27.invoke(v3_73, v8_40, v6_6) == v0_53) {
                                                                                    return v0_53;
                                                                                }
                                                                            }
                                                                            v1_43 = v7_72.iterator();
                                                                            while (v1_43.hasNext()) {
                                                                                Number v3_70 = ((com.yunke.common.net.entity.GroupFriendsEntity) v1_43.next());
                                                                                int v8_39 = kotlin.coroutines.jvm.internal.Boxing.boxInt(3);
                                                                                v6_6.a = v7_72;
                                                                                v6_6.b = v2_67;
                                                                                v6_6.c = v5_27;
                                                                                v6_6.d = v4_49;
                                                                                v6_6.e = v1_43;
                                                                                v6_6.f = 0;
                                                                                v6_6.g = 0;
                                                                                v6_6.h = 0;
                                                                                v6_6.i = 0;
                                                                                v6_6.j = 0;
                                                                                v6_6.k = 0;
                                                                                v6_6.l = 0;
                                                                                v6_6.m = 0;
                                                                                v6_6.u = 23;
                                                                                if (v5_27.invoke(v3_70, v8_39, v6_6) == v0_53) {
                                                                                    return v0_53;
                                                                                }
                                                                            }
                                                                            v2_67.clear();
                                                                            v7_72.clear();
                                                                            v6_6.a = 0;
                                                                            v6_6.b = 0;
                                                                            v6_6.c = 0;
                                                                            v6_6.d = 0;
                                                                            v6_6.e = 0;
                                                                            v6_6.f = 0;
                                                                            v6_6.g = 0;
                                                                            v6_6.h = 0;
                                                                            v6_6.i = 0;
                                                                            v6_6.j = 0;
                                                                            v6_6.k = 0;
                                                                            v6_6.l = 0;
                                                                            v6_6.m = 0;
                                                                            v6_6.u = 24;
                                                                            if (v4_49.invoke(v6_6) != v0_53) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
                                                                            }
                                                                        } else {
                                                                            v6_6.a = 0;
                                                                            v6_6.b = 0;
                                                                            v6_6.c = 0;
                                                                            v6_6.d = 0;
                                                                            v6_6.e = 0;
                                                                            v6_6.f = 0;
                                                                            v6_6.g = 0;
                                                                            v6_6.h = 0;
                                                                            v6_6.i = 0;
                                                                            v6_6.j = 0;
                                                                            v6_6.k = 0;
                                                                            v6_6.l = 0;
                                                                            v6_6.m = 0;
                                                                            v6_6.u = 21;
                                                                            if (v12_7.invoke(v6_6) != v0_53) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    int v34_22 = v0_53;
                                                                    int v28_4 = v3_2;
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---进[添加成员]页失败：未进入选择联系人页，重试一次---");
                                                                    v6_6.a = v1_3;
                                                                    v6_6.b = v2_4;
                                                                    v6_6.c = v4_5;
                                                                    v6_6.d = v5_1;
                                                                    v6_6.e = v13_0;
                                                                    v6_6.f = v11_0;
                                                                    v6_6.g = v14_1;
                                                                    v6_6.h = v15_1;
                                                                    v6_6.i = v12_7;
                                                                    v6_6.j = v10_7;
                                                                    v6_6.k = v9_7;
                                                                    v6_6.l = v8_1;
                                                                    v6_6.m = v7_7;
                                                                    v6_6.n = v28_4;
                                                                    v6_6.u = 16;
                                                                    v0_53 = v34_22;
                                                                    if (v1_3.r(v6_6) != v0_53) {
                                                                        v34_5 = v0_53;
                                                                        v3_1 = v28_4;
                                                                        String v27_15 = v3_1;
                                                                        Number v3_20 = v26_0;
                                                                        com.yunke.common.net.entity.GroupFriendsEntity v0_198 = com.yunke.rpa.api.By.a.z(v3_20);
                                                                        v6_6.a = v1_3;
                                                                        v6_6.b = v2_4;
                                                                        v6_6.c = v4_5;
                                                                        v6_6.d = v5_1;
                                                                        v6_6.e = v13_0;
                                                                        v6_6.f = v11_0;
                                                                        v6_6.g = v14_1;
                                                                        v6_6.h = v15_1;
                                                                        v6_6.i = v12_7;
                                                                        v6_6.j = v10_7;
                                                                        v6_6.k = v9_7;
                                                                        v6_6.l = v8_1;
                                                                        v6_6.m = v7_7;
                                                                        Object v26_4 = v1_3;
                                                                        v6_6.n = v27_15;
                                                                        v6_6.u = 17;
                                                                        int v28_5 = v2_4;
                                                                        com.yunke.common.net.entity.GroupFriendsEntity v0_200 = v0_198.l0(2000, v6_6);
                                                                        v1_1 = v34_5;
                                                                        if (v0_200 != v1_1) {
                                                                            v34_2 = v0_200;
                                                                            v0_20 = v15_1;
                                                                            v2_2 = v26_4;
                                                                            v26_0 = v3_20;
                                                                            v15_0 = v12_7;
                                                                            v3_0 = v14_1;
                                                                            v12_0 = v9_7;
                                                                            v14_0 = v10_7;
                                                                            v9_0 = v7_7;
                                                                            v10_0 = v8_1;
                                                                            v7_2 = v27_15;
                                                                            v8_0 = v6_6;
                                                                            v6_1 = v5_1;
                                                                            v5_0 = v4_5;
                                                                            v4_0 = v28_5;
                                                                            String v27_17 = ((com.yunke.rpa.uni.UiObject) v34_2);
                                                                            if (v27_17 == null) {
                                                                                v0_203 = v2_2;
                                                                                v3_21 = v3_0;
                                                                                v2_34 = v0_20;
                                                                                String v27_19 = v1_1;
                                                                                int v28_9 = v7_2;
                                                                                long v1_25 = com.yunke.rpa.api.By.a.q(v25_0).n0(v24_0).w0(1);
                                                                                v8_0.a = v0_203;
                                                                                v8_0.b = v4_0;
                                                                                v8_0.c = v5_0;
                                                                                v8_0.d = v6_1;
                                                                                v8_0.e = v13_0;
                                                                                v8_0.f = v11_0;
                                                                                v8_0.g = v3_21;
                                                                                v8_0.h = v2_34;
                                                                                v8_0.i = v15_0;
                                                                                v8_0.j = v14_0;
                                                                                v8_0.k = v12_0;
                                                                                v8_0.l = v10_0;
                                                                                v8_0.m = v9_0;
                                                                                v7_43 = v28_9;
                                                                                v8_0.n = v7_43;
                                                                                v28_10 = v0_203;
                                                                                v8_0.u = 20;
                                                                                com.yunke.common.net.entity.GroupFriendsEntity v0_211 = v2_34;
                                                                                v29_4 = v3_21;
                                                                                long v1_26 = v1_25.l0(3000, v8_0);
                                                                                v3_7 = v27_19;
                                                                                if (v1_26 != v3_7) {
                                                                                    v2_37 = v0_211;
                                                                                    v0_212 = v1_26;
                                                                                    v1_2 = v8_0;
                                                                                    com.yunke.common.net.entity.GroupFriendsEntity v0_213;
                                                                                    if (v0_212 == null) {
                                                                                        v0_213 = v17_0;
                                                                                    } else {
                                                                                        v0_213 = 1;
                                                                                    }
                                                                                    v27_13 = v0_213;
                                                                                    v0_53 = v3_7;
                                                                                    v3_2 = v7_43;
                                                                                    v7_7 = v9_0;
                                                                                    v8_1 = v10_0;
                                                                                    v9_7 = v12_0;
                                                                                    v10_7 = v14_0;
                                                                                    v12_7 = v15_0;
                                                                                    v14_1 = v29_4;
                                                                                    v15_1 = v2_37;
                                                                                    v2_4 = v4_0;
                                                                                    v4_5 = v5_0;
                                                                                    v5_1 = v6_1;
                                                                                    v6_6 = v1_2;
                                                                                    v1_3 = v28_10;
                                                                                }
                                                                            } else {
                                                                                v8_0.a = v2_2;
                                                                                v8_0.b = v4_0;
                                                                                v8_0.c = v5_0;
                                                                                v8_0.d = v6_1;
                                                                                v8_0.e = v13_0;
                                                                                v8_0.f = v11_0;
                                                                                v8_0.g = v3_0;
                                                                                v8_0.h = v0_20;
                                                                                v8_0.i = v15_0;
                                                                                v8_0.j = v14_0;
                                                                                v8_0.k = v12_0;
                                                                                v8_0.l = v10_0;
                                                                                v8_0.m = v9_0;
                                                                                v8_0.n = v7_2;
                                                                                int v28_7 = v0_20;
                                                                                v8_0.u = 18;
                                                                                if (com.yunke.rpa.uni.UiObject.B(v27_17, 0, 0, v8_0, 3, 0) != v1_1) {
                                                                                    v0_6 = v2_2;
                                                                                    v2_1 = v28_7;
                                                                                    v8_0.a = v0_6;
                                                                                    v8_0.b = v4_0;
                                                                                    v8_0.c = v5_0;
                                                                                    v8_0.d = v6_1;
                                                                                    v8_0.e = v13_0;
                                                                                    v8_0.f = v11_0;
                                                                                    v8_0.g = v3_0;
                                                                                    v8_0.h = v2_1;
                                                                                    v8_0.i = v15_0;
                                                                                    v8_0.j = v14_0;
                                                                                    v8_0.k = v12_0;
                                                                                    v8_0.l = v10_0;
                                                                                    v8_0.m = v9_0;
                                                                                    v8_0.n = v7_2;
                                                                                    String v27_18 = v0_6;
                                                                                    v8_0.u = 19;
                                                                                    v28_8 = v3_0;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(2500, v8_0) != v1_1) {
                                                                                        v16_1 = v2_1;
                                                                                        v0_203 = v27_18;
                                                                                        v2_34 = v16_1;
                                                                                        v3_21 = v28_8;
                                                                                    } else {
                                                                                        v0_53 = v1_1;
                                                                                        return v0_53;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---进[添加成员]页失败：未找到入口(非群主/管理员?)---");
                                                    if (v12_7 == null) {
                                                        v0_85 = v5_1.iterator();
                                                        v1_2 = v2_9;
                                                        v7_16 = v4_5;
                                                        v6_13 = v5_1;
                                                        v4_13 = v11_0;
                                                        v5_3 = v13_0;
                                                        while (v0_85.hasNext()) {
                                                            long v2_74 = ((com.yunke.common.net.entity.GroupFriendsEntity) v0_85.next());
                                                            Number v3_76 = kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
                                                            v1_2.a = v7_16;
                                                            v1_2.b = v6_13;
                                                            v1_2.c = v5_3;
                                                            v1_2.d = v4_13;
                                                            v1_2.e = v0_85;
                                                            v1_2.f = 0;
                                                            v1_2.g = 0;
                                                            v1_2.h = 0;
                                                            v1_2.i = 0;
                                                            v1_2.j = 0;
                                                            v1_2.k = 0;
                                                            v1_2.l = 0;
                                                            v1_2.m = 0;
                                                            v1_2.u = 10;
                                                            if (v5_3.invoke(v2_74, v3_76, v1_2) == v14_2) {
                                                            }
                                                        }
                                                        v0_83 = v7_16.iterator();
                                                        while (v0_83.hasNext()) {
                                                            long v2_71 = ((com.yunke.common.net.entity.GroupFriendsEntity) v0_83.next());
                                                            Number v3_75 = kotlin.coroutines.jvm.internal.Boxing.boxInt(3);
                                                            v1_2.a = v7_16;
                                                            v1_2.b = v6_13;
                                                            v1_2.c = v5_3;
                                                            v1_2.d = v4_13;
                                                            v1_2.e = v0_83;
                                                            v1_2.f = 0;
                                                            v1_2.g = 0;
                                                            v1_2.h = 0;
                                                            v1_2.i = 0;
                                                            v1_2.j = 0;
                                                            v1_2.k = 0;
                                                            v1_2.l = 0;
                                                            v1_2.m = 0;
                                                            v1_2.u = 11;
                                                            if (v5_3.invoke(v2_71, v3_75, v1_2) == v14_2) {
                                                            }
                                                        }
                                                        v6_13.clear();
                                                        v7_16.clear();
                                                        v1_2.a = 0;
                                                        v1_2.b = 0;
                                                        v1_2.c = 0;
                                                        v1_2.d = 0;
                                                        v1_2.e = 0;
                                                        v1_2.f = 0;
                                                        v1_2.g = 0;
                                                        v1_2.h = 0;
                                                        v1_2.i = 0;
                                                        v1_2.j = 0;
                                                        v1_2.k = 0;
                                                        v1_2.l = 0;
                                                        v1_2.m = 0;
                                                        v1_2.u = 12;
                                                        if (v4_13.invoke(v1_2) != v14_2) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
                                                        }
                                                    } else {
                                                        v2_9.a = 0;
                                                        v2_9.b = 0;
                                                        v2_9.c = 0;
                                                        v2_9.d = 0;
                                                        v2_9.e = 0;
                                                        v2_9.f = 0;
                                                        v2_9.g = 0;
                                                        v2_9.h = 0;
                                                        v2_9.i = 0;
                                                        v2_9.j = 0;
                                                        v2_9.k = 0;
                                                        v2_9.l = 0;
                                                        v2_9.m = 0;
                                                        v2_9.u = 9;
                                                        if (v12_7.invoke(v2_9) != v14_2) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
                                                        }
                                                    }
                                                }
                                            } else {
                                                int v34_19 = v14_2;
                                                com.yunke.common.net.entity.GroupFriendsEntity v35_15 = v2_12;
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---进[添加成员]页失败：未找到入口，关弹窗重找一次---");
                                                v15_3.a = v1_6;
                                                v15_3.b = v3_6;
                                                v15_3.c = v4_5;
                                                v15_3.d = v5_1;
                                                v15_3.e = v13_0;
                                                v15_3.f = v11_0;
                                                v15_3.g = v8_4;
                                                v15_3.h = v0_128;
                                                v15_3.i = v12_7;
                                                v15_3.j = v10_7;
                                                v15_3.k = v9_7;
                                                v15_3.l = v6_10;
                                                v15_3.m = v7_7;
                                                v2_11 = v35_15;
                                                v15_3.n = v2_11;
                                                v15_3.u = 7;
                                                v0_53 = v34_19;
                                                if (v1_6.r(v15_3) != v0_53) {
                                                    v34_12 = v0_53;
                                                    v14_3 = v8_4;
                                                    v8_2 = v0_128;
                                                    v27_2 = v2_11;
                                                    v2_10 = v26_0;
                                                    com.yunke.common.net.entity.GroupFriendsEntity v0_182 = com.yunke.rpa.api.By.a.z(v2_10);
                                                    v15_3.a = v1_6;
                                                    v15_3.b = v3_6;
                                                    v15_3.c = v4_5;
                                                    v15_3.d = v5_1;
                                                    v15_3.e = v13_0;
                                                    v15_3.f = v11_0;
                                                    v15_3.g = v14_3;
                                                    v15_3.h = v8_2;
                                                    v15_3.i = v12_7;
                                                    v15_3.j = v10_7;
                                                    v15_3.k = v9_7;
                                                    v15_3.l = v6_10;
                                                    v15_3.m = v7_7;
                                                    v26_1 = v1_6;
                                                    v15_3.n = v27_2;
                                                    v15_3.u = 8;
                                                    v1_5 = v3_6;
                                                    com.yunke.common.net.entity.GroupFriendsEntity v35_17 = v4_5;
                                                    v0_99 = v0_182.l0(2000, v15_3);
                                                    v3_7 = v34_12;
                                                    if (v0_99 != v3_7) {
                                                        v4_5 = v35_17;
                                                        v27_10 = ((com.yunke.rpa.uni.UiObject) v0_99);
                                                        v0_179 = v26_1;
                                                        v26_0 = v2_10;
                                                        v2_9 = v15_3;
                                                        v15_2 = v14_3;
                                                        v14_2 = v3_7;
                                                        v3_4 = v27_2;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        long v2_77 = com.yunke.helper.script.Script.a.n();
                                        Number v3_78 = new StringBuilder();
                                        v3_78.append("群已满：当前");
                                        v3_78.append(v0_174);
                                        v3_78.append("人/上限");
                                        v3_78.append(v1_7);
                                        v3_78.append("，剩余项记失败");
                                        com.yunke.util.j.c(v2_77, v3_78.toString());
                                        v0_132 = v5_1.iterator();
                                        v7_27 = v4_5;
                                        v6_22 = v5_1;
                                        v4_25 = v11_0;
                                        v5_7 = v13_0;
                                        v1_2 = v15_3;
                                        while (v0_132.hasNext()) {
                                            long v2_84 = ((com.yunke.common.net.entity.GroupFriendsEntity) v0_132.next());
                                            Number v3_80 = kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
                                            v1_2.a = v7_27;
                                            v1_2.b = v6_22;
                                            v1_2.c = v5_7;
                                            v1_2.d = v4_25;
                                            v1_2.e = v0_132;
                                            v1_2.f = 0;
                                            v1_2.g = 0;
                                            v1_2.h = 0;
                                            v1_2.i = 0;
                                            v1_2.j = 0;
                                            v1_2.k = 0;
                                            v1_2.u = 3;
                                            if (v5_7.invoke(v2_84, v3_80, v1_2) == v14_2) {
                                            }
                                        }
                                        v0_130 = v7_27.iterator();
                                        while (v0_130.hasNext()) {
                                            long v2_81 = ((com.yunke.common.net.entity.GroupFriendsEntity) v0_130.next());
                                            Number v3_79 = kotlin.coroutines.jvm.internal.Boxing.boxInt(3);
                                            v1_2.a = v7_27;
                                            v1_2.b = v6_22;
                                            v1_2.c = v5_7;
                                            v1_2.d = v4_25;
                                            v1_2.e = v0_130;
                                            v1_2.f = 0;
                                            v1_2.g = 0;
                                            v1_2.h = 0;
                                            v1_2.i = 0;
                                            v1_2.j = 0;
                                            v1_2.k = 0;
                                            v1_2.u = 4;
                                            if (v5_7.invoke(v2_81, v3_79, v1_2) == v14_2) {
                                            }
                                        }
                                        v6_22.clear();
                                        v7_27.clear();
                                        v1_2.a = 0;
                                        v1_2.b = 0;
                                        v1_2.c = 0;
                                        v1_2.d = 0;
                                        v1_2.e = 0;
                                        v1_2.f = 0;
                                        v1_2.g = 0;
                                        v1_2.h = 0;
                                        v1_2.i = 0;
                                        v1_2.j = 0;
                                        v1_2.k = 0;
                                        v1_2.u = 5;
                                        if (v4_25.invoke(v1_2) != v14_2) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
                                        }
                                    }
                                } else {
                                    com.yunke.common.net.entity.GroupFriendsEntity v0_274 = com.yunke.helper.script.Script.a.n();
                                    long v1_49 = v7_31.element;
                                    long v2_86 = v5_1.size();
                                    Number v3_81 = v4_5.size();
                                    com.yunke.common.net.entity.GroupFriendsEntity v6_48 = new StringBuilder();
                                    v6_48.append("已达任务拉人上限(");
                                    v6_48.append(v9_24);
                                    v6_48.append(")：成功拉入");
                                    v6_48.append(v1_49);
                                    v6_48.append("人，剩余");
                                    v6_48.append(v2_86);
                                    v6_48.append("人/");
                                    v6_48.append(v3_81);
                                    v6_48.append("标签不再选取，正常结束");
                                    com.yunke.util.j.c(v0_274, v6_48.toString());
                                    v5_1.clear();
                                    v4_5.clear();
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            }
                        }
                    }
                }
                v0_53 = v3_7;
                if ((v4_30.isEmpty()) && (v1_9.isEmpty())) {
                } else {
                    v11_26 = v1_9;
                    v8_7 = v4_30;
                    v5_10 = v6_30;
                    v1_2 = v15_3;
                    v4_31 = v4_30.iterator();
                    while (v4_31.hasNext()) {
                        long v2_25 = ((com.yunke.common.net.entity.GroupFriendsEntity) v4_31.next());
                        Number v3_9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(2);
                        v1_2.a = v11_26;
                        v1_2.b = v8_7;
                        v1_2.c = v5_10;
                        v1_2.d = v4_31;
                        v1_2.e = 0;
                        v1_2.f = 0;
                        v1_2.g = 0;
                        v1_2.h = 0;
                        v1_2.i = 0;
                        v1_2.j = 0;
                        v1_2.k = 0;
                        v1_2.u = 46;
                        if (v5_10.invoke(v2_25, v3_9, v1_2) == v0_53) {
                            return v0_53;
                        }
                    }
                    v4_32 = v11_26.iterator();
                    v6_31 = v8_7;
                    v8_8 = v11_26;
                    while (v4_32.hasNext()) {
                        long v2_22 = ((com.yunke.common.net.entity.GroupFriendsEntity) v4_32.next());
                        Number v3_8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(3);
                        v1_2.a = v8_8;
                        v1_2.b = v6_31;
                        v1_2.c = v5_10;
                        v1_2.d = v4_32;
                        v1_2.e = 0;
                        v1_2.f = 0;
                        v1_2.g = 0;
                        v1_2.h = 0;
                        v1_2.i = 0;
                        v1_2.j = 0;
                        v1_2.k = 0;
                        v1_2.u = 47;
                        if (v5_10.invoke(v2_22, v3_8, v1_2) == v0_53) {
                            return v0_53;
                        }
                    }
                    v6_31.clear();
                    v8_8.clear();
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "达到批次轮数上限(30)仍有剩余，记失败");
                }
            case 1:
                kotlin.jvm.functions.Function1 v22_18 = v0_127;
                String v4_29 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                com.yunke.common.net.entity.GroupFriendsEntity v6_28 = ((Integer) v1_2.j);
                v7_33 = ((kotlin.jvm.functions.Function1) v1_2.i);
                v9_26 = ((kotlin.jvm.functions.Function1) v1_2.h);
                v10_27 = ((kotlin.jvm.functions.Function3) v1_2.g);
                v11_0 = ((kotlin.jvm.functions.Function1) v1_2.f);
                Boolean v12_26 = ((kotlin.jvm.functions.Function3) v1_2.e);
                int v34_17 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_11 = ((java.util.List) v1_2.d);
                int v36_11 = ((java.util.List) v1_2.c);
                String v37_12 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_155 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_18);
                v2_0 = v0_155;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v24_0 = "选择联系人";
                v0_156 = v22_18;
                v8_5 = v34_17;
                v5_1 = v35_11;
                v13_0 = v12_26;
                v22_0 = "完成";
                v15_3 = v1_2;
                v12_27 = v6_28;
                v1_8 = v37_12;
                v6_29 = v4_29;
                v4_5 = v36_11;
                break;
            case 2:
                kotlin.jvm.functions.Function1 v22_17 = v0_127;
                String v4_27 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v6_25 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                int v7_30 = ((Integer) v1_2.j);
                String v9_23 = ((kotlin.jvm.functions.Function1) v1_2.i);
                StringBuilder v10_24 = ((kotlin.jvm.functions.Function1) v1_2.h);
                String v11_21 = ((kotlin.jvm.functions.Function3) v1_2.g);
                Boolean v12_21 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v34_15 = v1_2.o;
                com.yunke.common.net.entity.GroupFriendsEntity v35_10 = ((kotlin.jvm.functions.Function3) v1_2.e);
                int v36_10 = ((java.util.List) v1_2.d);
                String v37_11 = ((java.util.List) v1_2.c);
                int v38_10 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_143 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_17);
                v7_31 = v6_25;
                v6_26 = v10_24;
                v10_25 = v9_23;
                v9_24 = v7_30;
                v12_23 = v11_21;
                v11_0 = v12_21;
                v2_0 = v0_143;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v24_0 = "选择联系人";
                v26_2 = "添加成员";
                v0_144 = v22_17;
                v13_0 = v35_10;
                v5_1 = v36_10;
                v14_2 = v3_7;
                v8_5 = v4_27;
                v22_0 = "完成";
                v4_5 = v37_11;
                v3_6 = v38_10;
                v15_3 = v1_2;
                v1_7 = v34_15;
                break;
            case 3:
                v0_132 = ((java.util.Iterator) v1_2.e);
                v4_25 = ((kotlin.jvm.functions.Function1) v1_2.d);
                v5_7 = ((kotlin.jvm.functions.Function3) v1_2.c);
                v6_22 = ((java.util.List) v1_2.b);
                v7_27 = ((java.util.List) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v14_2 = v3_7;
                break;
            case 4:
                v0_130 = ((java.util.Iterator) v1_2.e);
                v4_25 = ((kotlin.jvm.functions.Function1) v1_2.d);
                v5_7 = ((kotlin.jvm.functions.Function3) v1_2.c);
                v6_22 = ((java.util.List) v1_2.b);
                v7_27 = ((java.util.List) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v14_2 = v3_7;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_127);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
            case 6:
                kotlin.jvm.functions.Function1 v22_13 = v0_127;
                String v4_22 = ((Integer) v1_2.m);
                v6_10 = ((Integer) v1_2.l);
                int v7_23 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_19 = ((Integer) v1_2.j);
                StringBuilder v10_20 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v11_19 = ((kotlin.jvm.functions.Function1) v1_2.h);
                Boolean v12_19 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v34_13 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_9 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v36_9 = ((kotlin.jvm.functions.Function3) v1_2.e);
                String v37_10 = ((java.util.List) v1_2.d);
                int v38_9 = ((java.util.List) v1_2.c);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_9 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_126 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_13);
                v2_12 = v34_13;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v8_4 = v12_19;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v34_14 = v22_13;
                v13_0 = v36_9;
                v5_1 = v37_10;
                v14_2 = v3_7;
                v12_7 = v10_20;
                v22_0 = "完成";
                v3_6 = v39_9;
                v15_3 = v1_2;
                v10_7 = v9_19;
                v1_6 = v0_126;
                v9_7 = v7_23;
                v0_128 = v11_19;
                v11_0 = v35_9;
                v7_7 = v4_22;
                v4_5 = v38_9;
                break;
            case 7:
                String v4_19 = ((Integer) v1_2.m);
                v6_10 = ((Integer) v1_2.l);
                int v7_21 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_17 = ((Integer) v1_2.j);
                StringBuilder v10_18 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v11_17 = ((kotlin.jvm.functions.Function1) v1_2.h);
                Boolean v12_17 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v34_11 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_8 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v36_8 = ((kotlin.jvm.functions.Function3) v1_2.e);
                String v37_9 = ((java.util.List) v1_2.d);
                int v38_8 = ((java.util.List) v1_2.c);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_8 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_112 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v2_11 = v34_11;
                v34_12 = v3_7;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v8_2 = v11_17;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v11_0 = v35_8;
                v13_0 = v36_8;
                v5_1 = v37_9;
                v3_6 = v39_8;
                v15_3 = v1_2;
                v14_3 = v12_17;
                v1_6 = v0_112;
                v12_7 = v10_18;
                v10_7 = v9_17;
                v9_7 = v7_21;
                v7_7 = v4_19;
                v4_5 = v38_8;
                break;
            case 8:
                kotlin.jvm.functions.Function1 v22_10 = v0_127;
                String v4_16 = ((Integer) v1_2.m);
                v6_10 = ((Integer) v1_2.l);
                int v7_19 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_15 = ((Integer) v1_2.j);
                StringBuilder v10_16 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v11_14 = ((kotlin.jvm.functions.Function1) v1_2.h);
                Boolean v12_15 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v34_10 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_7 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v36_7 = ((kotlin.jvm.functions.Function3) v1_2.e);
                String v37_8 = ((java.util.List) v1_2.d);
                int v38_7 = ((java.util.List) v1_2.c);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_7 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_98 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_10);
                v27_2 = v34_10;
                v26_1 = v0_98;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v8_2 = v11_14;
                v24_0 = "选择联系人";
                v2_10 = "添加成员";
                v0_99 = v22_10;
                v11_0 = v35_7;
                v13_0 = v36_7;
                v5_1 = v37_8;
                v14_3 = v12_15;
                v22_0 = "完成";
                v15_3 = v1_2;
                v12_7 = v10_16;
                v1_5 = v39_7;
                v10_7 = v9_15;
                v9_7 = v7_19;
                v7_7 = v4_16;
                v4_5 = v38_7;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_127);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
            case 10:
                v0_85 = ((java.util.Iterator) v1_2.e);
                v4_13 = ((kotlin.jvm.functions.Function1) v1_2.d);
                v5_3 = ((kotlin.jvm.functions.Function3) v1_2.c);
                v6_13 = ((java.util.List) v1_2.b);
                v7_16 = ((java.util.List) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v14_2 = v3_7;
                break;
            case 11:
                v0_83 = ((java.util.Iterator) v1_2.e);
                v4_13 = ((kotlin.jvm.functions.Function1) v1_2.d);
                v5_3 = ((kotlin.jvm.functions.Function3) v1_2.c);
                v6_13 = ((java.util.List) v1_2.b);
                v7_16 = ((java.util.List) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v14_2 = v3_7;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_127);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
            case 13:
                String v4_11 = ((Integer) v1_2.m);
                v6_10 = ((Integer) v1_2.l);
                int v7_14 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_13 = ((Integer) v1_2.j);
                StringBuilder v10_14 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v11_12 = ((kotlin.jvm.functions.Function1) v1_2.h);
                Boolean v12_13 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v34_9 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_6 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v36_6 = ((kotlin.jvm.functions.Function3) v1_2.e);
                String v37_7 = ((java.util.List) v1_2.d);
                int v38_6 = ((java.util.List) v1_2.c);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_6 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                v0_81 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v2_9 = v1_2;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v8_2 = v11_12;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v11_0 = v35_6;
                v13_0 = v36_6;
                v5_1 = v37_7;
                v1_5 = v39_6;
                v14_2 = v3_7;
                v15_2 = v12_13;
                v3_4 = v34_9;
                v12_7 = v10_14;
                v10_7 = v9_13;
                v9_7 = v7_14;
                v7_7 = v4_11;
                v4_5 = v38_6;
                break;
            case 14:
                String v4_9 = ((Integer) v1_2.m);
                v6_10 = ((Integer) v1_2.l);
                int v7_11 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_11 = ((Integer) v1_2.j);
                StringBuilder v10_11 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v11_10 = ((kotlin.jvm.functions.Function1) v1_2.h);
                Boolean v12_11 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v34_8 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_5 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v36_5 = ((kotlin.jvm.functions.Function3) v1_2.e);
                String v37_6 = ((java.util.List) v1_2.d);
                int v38_5 = ((java.util.List) v1_2.c);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                v0_68 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v2_6 = v34_8;
                v27_0 = v3_7;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v8_2 = v11_10;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v11_0 = v35_5;
                v13_0 = v36_5;
                v5_1 = v37_6;
                v3_3 = v1_2;
                v15_2 = v12_11;
                v1_4 = v39_5;
                v12_7 = v10_11;
                v10_7 = v9_11;
                v9_7 = v7_11;
                v7_7 = v4_9;
                v4_5 = v38_5;
                break;
            case 15:
                kotlin.jvm.functions.Function1 v22_3 = v0_127;
                String v4_7 = ((Integer) v1_2.m);
                com.yunke.common.net.entity.GroupFriendsEntity v6_8 = ((Integer) v1_2.l);
                int v7_9 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_9 = ((Integer) v1_2.j);
                StringBuilder v10_9 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v11_8 = ((kotlin.jvm.functions.Function1) v1_2.h);
                Boolean v12_9 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v34_6 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_4 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v36_3 = ((kotlin.jvm.functions.Function3) v1_2.e);
                String v37_4 = ((java.util.List) v1_2.d);
                int v38_4 = ((java.util.List) v1_2.c);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_4 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_50 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_3);
                v2_4 = v39_4;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v13_0 = v36_3;
                v5_1 = v37_4;
                v8_1 = v6_8;
                v14_1 = v12_9;
                v6_6 = v1_2;
                v12_7 = v10_9;
                v1_3 = v0_50;
                v0_53 = v3_7;
                v10_7 = v9_9;
                v3_2 = v34_6;
                v9_7 = v7_9;
                v34_7 = v22_3;
                v7_7 = v4_7;
                v22_0 = "完成";
                v4_5 = v38_4;
                v15_1 = v11_8;
                v11_0 = v35_4;
                break;
            case 16:
                String v4_4 = ((Integer) v1_2.m);
                com.yunke.common.net.entity.GroupFriendsEntity v6_5 = ((Integer) v1_2.l);
                int v7_6 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_6 = ((Integer) v1_2.j);
                StringBuilder v10_6 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v11_6 = ((kotlin.jvm.functions.Function1) v1_2.h);
                Boolean v12_6 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v34_3 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_2 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v36_2 = ((kotlin.jvm.functions.Function3) v1_2.e);
                String v37_3 = ((java.util.List) v1_2.d);
                int v38_3 = ((java.util.List) v1_2.c);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_3 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_34 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v3_1 = v34_3;
                v34_5 = v3_7;
                v2_4 = v39_3;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v13_0 = v36_2;
                v5_1 = v37_3;
                v8_1 = v6_5;
                v15_1 = v11_6;
                v14_1 = v12_6;
                v11_0 = v35_2;
                v6_6 = v1_2;
                v12_7 = v10_6;
                v1_3 = v0_34;
                v10_7 = v9_6;
                v9_7 = v7_6;
                v7_7 = v4_4;
                v4_5 = v38_3;
                break;
            case 17:
                kotlin.jvm.functions.Function1 v22_1 = v0_127;
                String v4_2 = ((Integer) v1_2.m);
                com.yunke.common.net.entity.GroupFriendsEntity v6_3 = ((Integer) v1_2.l);
                int v7_4 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_3 = ((Integer) v1_2.j);
                StringBuilder v10_2 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v11_2 = ((kotlin.jvm.functions.Function1) v1_2.h);
                Boolean v12_2 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v34_1 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_1 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v36_1 = ((kotlin.jvm.functions.Function3) v1_2.e);
                String v37_2 = ((java.util.List) v1_2.d);
                int v38_2 = ((java.util.List) v1_2.c);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_19 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_1);
                v2_2 = v0_19;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v0_20 = v11_2;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v11_0 = v35_1;
                v13_0 = v36_1;
                v5_0 = v38_2;
                v8_0 = v1_2;
                v1_1 = v3_7;
                v14_0 = v9_3;
                v3_0 = v12_2;
                v9_0 = v4_2;
                v12_0 = v7_4;
                v7_2 = v34_1;
                v4_0 = v39_2;
                v34_2 = v22_1;
                v22_0 = "完成";
                v15_0 = v10_2;
                v10_0 = v6_3;
                v6_1 = v37_2;
                break;
            case 18:
                String v4_75 = ((Integer) v1_2.m);
                com.yunke.common.net.entity.GroupFriendsEntity v6_74 = ((Integer) v1_2.l);
                int v7_102 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_72 = ((Integer) v1_2.j);
                StringBuilder v10_63 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v11_57 = ((kotlin.jvm.functions.Function1) v1_2.h);
                Boolean v12_57 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v34_45 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_36 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v36_30 = ((kotlin.jvm.functions.Function3) v1_2.e);
                String v37_1 = ((java.util.List) v1_2.d);
                int v38_1 = ((java.util.List) v1_2.c);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_1 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                v0_6 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v2_1 = v11_57;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v11_0 = v35_36;
                v13_0 = v36_30;
                v5_0 = v38_1;
                v8_0 = v1_2;
                v1_1 = v3_7;
                v14_0 = v9_72;
                v15_0 = v10_63;
                v3_0 = v12_57;
                v9_0 = v4_75;
                v10_0 = v6_74;
                v12_0 = v7_102;
                v7_2 = v34_45;
                v6_1 = v37_1;
                v4_0 = v39_1;
                break;
            case 19:
                String v4_72 = ((Integer) v1_2.m);
                com.yunke.common.net.entity.GroupFriendsEntity v6_72 = ((Integer) v1_2.l);
                int v7_100 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_70 = ((Integer) v1_2.j);
                StringBuilder v10_61 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v11_55 = ((kotlin.jvm.functions.Function1) v1_2.h);
                Boolean v12_55 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v34_44 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_35 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v36_29 = ((kotlin.jvm.functions.Function3) v1_2.e);
                String v37_30 = ((java.util.List) v1_2.d);
                int v38_19 = ((java.util.List) v1_2.c);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_18 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                v0_203 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v16_1 = v11_55;
                v28_8 = v12_55;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v11_0 = v35_35;
                v13_0 = v36_29;
                v5_0 = v38_19;
                v8_0 = v1_2;
                v1_1 = v3_7;
                v12_0 = v7_100;
                v14_0 = v9_70;
                v15_0 = v10_61;
                v7_2 = v34_44;
                v9_0 = v4_72;
                v10_0 = v6_72;
                v6_1 = v37_30;
                v4_0 = v39_18;
                break;
            case 20:
                kotlin.jvm.functions.Function1 v22_42 = v0_127;
                String v4_70 = ((Integer) v1_2.m);
                com.yunke.common.net.entity.GroupFriendsEntity v6_70 = ((Integer) v1_2.l);
                int v7_98 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_68 = ((Integer) v1_2.j);
                StringBuilder v10_59 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v11_53 = ((kotlin.jvm.functions.Function1) v1_2.h);
                Boolean v12_53 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v34_43 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_34 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v36_28 = ((kotlin.jvm.functions.Function3) v1_2.e);
                String v37_29 = ((java.util.List) v1_2.d);
                int v38_18 = ((java.util.List) v1_2.c);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_17 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_412 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_42);
                v28_10 = v0_412;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v2_37 = v11_53;
                v29_4 = v12_53;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v0_212 = v22_42;
                v11_0 = v35_34;
                v13_0 = v36_28;
                v5_0 = v38_18;
                v12_0 = v7_98;
                v14_0 = v9_68;
                v22_0 = "完成";
                v7_43 = v34_43;
                v9_0 = v4_70;
                v15_0 = v10_59;
                v4_0 = v39_17;
                v10_0 = v6_70;
                v6_1 = v37_29;
                break;
            case 21:
                kotlin.ResultKt.throwOnFailure(v0_127);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
            case 22:
                com.yunke.common.net.entity.GroupFriendsEntity v0_399 = ((java.util.Iterator) v1_2.e);
                v4_49 = ((kotlin.jvm.functions.Function1) v1_2.d);
                v5_27 = ((kotlin.jvm.functions.Function3) v1_2.c);
                com.yunke.common.net.entity.GroupFriendsEntity v6_68 = ((java.util.List) v1_2.b);
                v7_72 = ((java.util.List) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v2_67 = v6_68;
                v6_6 = v1_2;
                v1_42 = v0_399;
                v0_53 = v3_7;
                break;
            case 23:
                com.yunke.common.net.entity.GroupFriendsEntity v0_397 = ((java.util.Iterator) v1_2.e);
                v4_49 = ((kotlin.jvm.functions.Function1) v1_2.d);
                v5_27 = ((kotlin.jvm.functions.Function3) v1_2.c);
                com.yunke.common.net.entity.GroupFriendsEntity v6_66 = ((java.util.List) v1_2.b);
                v7_72 = ((java.util.List) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v2_67 = v6_66;
                v6_6 = v1_2;
                v1_43 = v0_397;
                v0_53 = v3_7;
                break;
            case 24:
                kotlin.ResultKt.throwOnFailure(v0_127);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
            case 25:
                kotlin.jvm.functions.Function1 v22_37 = v0_127;
                String v4_66 = v1_2.p;
                com.yunke.common.net.entity.GroupFriendsEntity v6_64 = v1_2.o;
                int v7_94 = v1_2.n;
                String v9_66 = ((com.yunke.common.net.entity.GroupFriendsEntity) v1_2.l);
                StringBuilder v10_57 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v11_51 = ((Integer) v1_2.j);
                v12_7 = ((kotlin.jvm.functions.Function1) v1_2.i);
                int v34_42 = v1_2.q;
                com.yunke.common.net.entity.GroupFriendsEntity v35_33 = ((kotlin.jvm.functions.Function1) v1_2.h);
                int v36_27 = ((kotlin.jvm.functions.Function3) v1_2.g);
                String v37_28 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v38_17 = ((kotlin.jvm.functions.Function3) v1_2.e);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_16 = ((java.util.List) v1_2.d);
                java.util.Iterator v40_5 = ((java.util.List) v1_2.c);
                int v41_3 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_395 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_37);
                v6_41 = v0_395;
                v0_248 = v9_66;
                v9_45 = v6_64;
                v27_33 = v34_42;
                v2_4 = v41_3;
                v28_21 = v3_7;
                v3_64 = v4_66;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v8_37 = v10_57;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v34_31 = v22_37;
                v14_1 = v36_27;
                v13_0 = v38_17;
                v5_1 = v39_16;
                v4_5 = v40_5;
                v10_38 = v7_94;
                v7_70 = v11_51;
                v22_0 = "完成";
                v15_1 = v35_33;
                v11_0 = v37_28;
                break;
            case 26:
                String v4_65 = v1_2.q;
                com.yunke.common.net.entity.GroupFriendsEntity v6_63 = v1_2.p;
                int v7_93 = v1_2.o;
                v9_46 = v1_2.n;
                v10_39 = ((com.yunke.common.net.entity.GroupFriendsEntity) v1_2.l);
                v11_31 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                v12_33 = ((Integer) v1_2.j);
                v34_32 = v1_2.r;
                com.yunke.common.net.entity.GroupFriendsEntity v35_32 = ((kotlin.jvm.functions.Function1) v1_2.i);
                int v36_26 = ((kotlin.jvm.functions.Function1) v1_2.h);
                String v37_26 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v38_16 = ((kotlin.jvm.functions.Function1) v1_2.f);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_15 = ((kotlin.jvm.functions.Function3) v1_2.e);
                java.util.Iterator v40_4 = ((java.util.List) v1_2.d);
                int v41_2 = ((java.util.List) v1_2.c);
                int v42_2 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_376 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v28_22 = v36_26;
                v27_34 = v37_26;
                v2_4 = v42_2;
                v23 = "android.widget.Button";
                v30_3 = v6_63;
                v25_0 = "android.widget.TextView";
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v14_23 = v35_32;
                v13_6 = v38_16;
                v15_12 = v39_15;
                v6_42 = v40_4;
                v5_26 = v4_65;
                v8_38 = v7_93;
                v4_5 = v41_2;
                v7_71 = v1_2;
                v1_3 = v0_376;
                break;
            case 27:
                kotlin.jvm.functions.Function1 v22_35 = v0_127;
                String v4_63 = v1_2.o;
                com.yunke.common.net.entity.GroupFriendsEntity v6_62 = v1_2.n;
                int v7_92 = ((com.yunke.common.net.entity.GroupFriendsEntity) v1_2.l);
                String v9_64 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                StringBuilder v10_54 = ((Integer) v1_2.j);
                String v11_48 = ((kotlin.jvm.functions.Function1) v1_2.i);
                Boolean v12_49 = ((kotlin.jvm.functions.Function1) v1_2.h);
                int v34_41 = v1_2.p;
                com.yunke.common.net.entity.GroupFriendsEntity v35_30 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v36_24 = ((kotlin.jvm.functions.Function1) v1_2.f);
                String v37_25 = ((kotlin.jvm.functions.Function3) v1_2.e);
                int v38_15 = ((java.util.List) v1_2.d);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_14 = ((java.util.List) v1_2.c);
                java.util.Iterator v40_3 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_353 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_35);
                v12_32 = v7_92;
                v7_65 = v12_49;
                v27_30 = v34_41;
                v2_4 = v40_3;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v34_28 = v22_35;
                v13_0 = v37_25;
                v5_1 = v38_15;
                v8_29 = v3_7;
                v14_19 = v9_64;
                v22_0 = "完成";
                v3_63 = v1_2;
                v9_44 = v4_63;
                v15_11 = v10_54;
                v1_36 = v35_30;
                v4_5 = v39_14;
                v10_37 = v6_62;
                v6_17 = v0_353;
                v0_233 = v11_48;
                v11_0 = v36_24;
                break;
            case 28:
            case 29:
                String v4_62 = v1_2.o;
                com.yunke.common.net.entity.GroupFriendsEntity v6_61 = v1_2.n;
                int v7_90 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_62 = ((Integer) v1_2.j);
                StringBuilder v10_52 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v11_46 = ((kotlin.jvm.functions.Function1) v1_2.h);
                Boolean v12_46 = ((kotlin.jvm.functions.Function3) v1_2.g);
                int v34_39 = v1_2.p;
                com.yunke.common.net.entity.GroupFriendsEntity v35_29 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v36_23 = ((kotlin.jvm.functions.Function3) v1_2.e);
                String v37_24 = ((java.util.List) v1_2.d);
                int v38_14 = ((java.util.List) v1_2.c);
                com.yunke.helper.newScript.wechat.WechatGroupPicker$d v39_13 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_334 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v2_4 = v39_13;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v8_18 = v34_39;
                v13_0 = v36_23;
                v5_1 = v37_24;
                v14_2 = v3_7;
                v3_2 = v6_61;
                v15_1 = v11_46;
                v11_0 = v35_29;
                v6_17 = v0_334;
                v0_239 = v12_46;
                v12_7 = v10_52;
                v10_7 = v9_62;
                v9_7 = v7_90;
                v7_46 = v4_62;
                v4_5 = v38_14;
                break;
            case 30:
                com.yunke.common.net.entity.GroupFriendsEntity v0_321 = ((java.util.Iterator) v1_2.e);
                v4_46 = ((kotlin.jvm.functions.Function1) v1_2.d);
                v5_23 = ((kotlin.jvm.functions.Function3) v1_2.c);
                v6_38 = ((java.util.List) v1_2.b);
                v7_61 = ((java.util.List) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v2_57 = v0_321;
                v0_53 = v3_7;
                break;
            case 31:
                com.yunke.common.net.entity.GroupFriendsEntity v0_319 = ((java.util.Iterator) v1_2.e);
                v4_46 = ((kotlin.jvm.functions.Function1) v1_2.d);
                v5_23 = ((kotlin.jvm.functions.Function3) v1_2.c);
                v6_38 = ((java.util.List) v1_2.b);
                v7_61 = ((java.util.List) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v2_58 = v0_319;
                v0_53 = v3_7;
                break;
            case 32:
                kotlin.ResultKt.throwOnFailure(v0_127);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
            case 33:
                kotlin.jvm.functions.Function1 v22_29 = v0_127;
                String v4_59 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                com.yunke.common.net.entity.GroupFriendsEntity v6_56 = ((Integer) v1_2.j);
                int v7_85 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v9_59 = ((kotlin.jvm.functions.Function1) v1_2.h);
                StringBuilder v10_49 = ((kotlin.jvm.functions.Function3) v1_2.g);
                String v11_44 = ((kotlin.jvm.functions.Function1) v1_2.f);
                Boolean v12_43 = ((kotlin.jvm.functions.Function3) v1_2.e);
                int v34_38 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_28 = ((java.util.List) v1_2.d);
                int v36_22 = ((java.util.List) v1_2.c);
                String v37_23 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_317 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_29);
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v2_39 = v12_43;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v5_1 = v35_28;
                v8_3 = v37_23;
                v12_7 = v7_85;
                v14_1 = v10_49;
                v13_1 = v11_44;
                v7_51 = v22_29;
                v10_31 = v4_59;
                v11_15 = v6_56;
                v22_0 = "完成";
                v4_5 = v36_22;
                v6_17 = v0_317;
                v0_53 = v3_7;
                v15_1 = v9_59;
                v9_30 = v1_2;
                v1_27 = v34_38;
                break;
            case 34:
                kotlin.jvm.functions.Function1 v22_28 = v0_127;
                String v4_57 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                com.yunke.common.net.entity.GroupFriendsEntity v6_54 = ((Integer) v1_2.j);
                int v7_83 = ((kotlin.jvm.functions.Function1) v1_2.i);
                v9_33 = ((kotlin.jvm.functions.Function1) v1_2.h);
                StringBuilder v10_47 = ((kotlin.jvm.functions.Function3) v1_2.g);
                String v11_40 = ((kotlin.jvm.functions.Function1) v1_2.f);
                Boolean v12_41 = ((kotlin.jvm.functions.Function3) v1_2.e);
                int v34_37 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_27 = ((java.util.List) v1_2.d);
                int v36_21 = ((java.util.List) v1_2.c);
                String v37_22 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_308 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_28);
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v2_41 = v12_41;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v5_1 = v35_27;
                v8_3 = v37_22;
                v12_7 = v7_83;
                v14_1 = v10_47;
                v13_1 = v11_40;
                v7_36 = v34_37;
                v10_31 = v4_57;
                v11_15 = v6_54;
                v4_5 = v36_21;
                v6_17 = v0_308;
                v0_53 = v3_7;
                v3_27 = v22_28;
                v22_0 = "完成";
                break;
            case 35:
                String v4_55 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                com.yunke.common.net.entity.GroupFriendsEntity v6_52 = ((Integer) v1_2.j);
                int v7_81 = ((kotlin.jvm.functions.Function1) v1_2.i);
                v9_33 = ((kotlin.jvm.functions.Function1) v1_2.h);
                StringBuilder v10_45 = ((kotlin.jvm.functions.Function3) v1_2.g);
                String v11_37 = ((kotlin.jvm.functions.Function1) v1_2.f);
                Boolean v12_39 = ((kotlin.jvm.functions.Function3) v1_2.e);
                int v34_36 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_26 = ((java.util.List) v1_2.d);
                int v36_20 = ((java.util.List) v1_2.c);
                String v37_21 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_299 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v2_41 = v12_39;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v5_1 = v35_26;
                v8_3 = v37_21;
                v12_7 = v7_81;
                v14_1 = v10_45;
                v13_1 = v11_37;
                v7_36 = v34_36;
                v10_31 = v4_55;
                v11_15 = v6_52;
                v4_5 = v36_20;
                v6_17 = v0_299;
                v0_53 = v3_7;
                break;
            case 36:
                kotlin.jvm.functions.Function1 v22_26 = v0_127;
                String v4_52 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                com.yunke.common.net.entity.GroupFriendsEntity v6_50 = ((Integer) v1_2.j);
                int v7_79 = ((kotlin.jvm.functions.Function1) v1_2.i);
                v9_33 = ((kotlin.jvm.functions.Function1) v1_2.h);
                StringBuilder v10_43 = ((kotlin.jvm.functions.Function3) v1_2.g);
                String v11_35 = ((kotlin.jvm.functions.Function1) v1_2.f);
                Boolean v12_37 = ((kotlin.jvm.functions.Function3) v1_2.e);
                int v34_35 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_25 = ((java.util.List) v1_2.d);
                int v36_19 = ((java.util.List) v1_2.c);
                String v37_20 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_290 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_26);
                v2_42 = v1_2;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v1_28 = v35_25;
                v8_3 = v37_20;
                v14_1 = v10_43;
                v13_1 = v11_35;
                v10_31 = v4_52;
                v11_15 = v6_50;
                v4_39 = v12_37;
                v6_17 = v0_290;
                v0_53 = v3_7;
                v12_7 = v7_79;
                v3_35 = v22_26;
                v7_36 = v34_35;
                v22_0 = "完成";
                v15_10 = v36_19;
                break;
            case 37:
                kotlin.jvm.functions.Function1 v22_25 = v0_127;
                v4_42 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                com.yunke.common.net.entity.GroupFriendsEntity v6_45 = ((Integer) v1_2.j);
                int v7_75 = ((kotlin.jvm.functions.Function1) v1_2.i);
                v9_33 = ((kotlin.jvm.functions.Function1) v1_2.h);
                v10_32 = ((kotlin.jvm.functions.Function3) v1_2.g);
                String v11_33 = ((kotlin.jvm.functions.Function1) v1_2.f);
                Boolean v12_35 = ((kotlin.jvm.functions.Function3) v1_2.e);
                int v34_34 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_24 = ((java.util.List) v1_2.d);
                int v36_18 = ((java.util.List) v1_2.c);
                String v37_19 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_281 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v22_25);
                v2_42 = v1_2;
                v23 = "android.widget.Button";
                v25_0 = "android.widget.TextView";
                v27_28 = v12_35;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v1_28 = v35_24;
                v8_3 = v37_19;
                v12_7 = v7_75;
                v13_1 = v11_33;
                v7_36 = v34_34;
                v11_15 = v6_45;
                v6_17 = v0_281;
                v0_53 = v3_7;
                v3_42 = v22_25;
                v22_0 = "完成";
                v15_10 = v36_18;
                break;
            case 38:
                com.yunke.common.net.entity.GroupFriendsEntity v0_251 = ((java.util.Iterator) v1_2.e);
                v4_45 = ((kotlin.jvm.functions.Function1) v1_2.d);
                v5_22 = ((kotlin.jvm.functions.Function3) v1_2.c);
                v6_37 = ((java.util.List) v1_2.b);
                v7_60 = ((java.util.List) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v2_52 = v0_251;
                v0_53 = v3_7;
                break;
            case 39:
                com.yunke.common.net.entity.GroupFriendsEntity v0_241 = ((java.util.Iterator) v1_2.e);
                v4_45 = ((kotlin.jvm.functions.Function1) v1_2.d);
                v5_22 = ((kotlin.jvm.functions.Function3) v1_2.c);
                v6_37 = ((java.util.List) v1_2.b);
                v7_60 = ((java.util.List) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v2_53 = v0_241;
                v0_53 = v3_7;
                break;
            case 40:
                kotlin.ResultKt.throwOnFailure(v0_127);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v17_0);
            case 41:
                String v4_37 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                com.yunke.common.net.entity.GroupFriendsEntity v6_36 = ((Integer) v1_2.j);
                int v7_59 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v9_35 = ((kotlin.jvm.functions.Function1) v1_2.h);
                StringBuilder v10_34 = ((kotlin.jvm.functions.Function3) v1_2.g);
                String v11_30 = ((kotlin.jvm.functions.Function1) v1_2.f);
                Boolean v12_31 = ((kotlin.jvm.functions.Function3) v1_2.e);
                int v34_26 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_21 = ((java.util.List) v1_2.d);
                int v36_16 = ((java.util.List) v1_2.c);
                String v37_17 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_222 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v23 = "android.widget.Button";
                v5_12 = "android.widget.TextView";
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                int v25 = 40;
                v8_3 = v37_17;
                v15_1 = v9_35;
                v14_1 = v10_34;
                v13_1 = v11_30;
                v9_30 = v1_2;
                v10_31 = v4_37;
                v11_15 = v6_36;
                v1_13 = v35_21;
                v4_5 = v36_16;
                v6_17 = v0_222;
                v0_53 = v3_7;
                v3_22 = v12_31;
                v12_7 = v7_59;
                v7_36 = v34_26;
                break;
            case 42:
                String v4_35 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                com.yunke.common.net.entity.GroupFriendsEntity v6_34 = ((Integer) v1_2.j);
                int v7_39 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v9_32 = ((kotlin.jvm.functions.Function1) v1_2.h);
                StringBuilder v10_30 = ((kotlin.jvm.functions.Function3) v1_2.g);
                String v11_28 = ((kotlin.jvm.functions.Function1) v1_2.f);
                Boolean v12_29 = ((kotlin.jvm.functions.Function3) v1_2.e);
                int v34_21 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_19 = ((java.util.List) v1_2.d);
                int v36_14 = ((java.util.List) v1_2.c);
                String v37_15 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_204 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v23 = "android.widget.Button";
                v5_12 = "android.widget.TextView";
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v25 = 40;
                v8_3 = v37_15;
                v15_1 = v9_32;
                v14_1 = v10_30;
                v13_1 = v11_28;
                v9_30 = v1_2;
                v10_31 = v4_35;
                v11_15 = v6_34;
                v1_13 = v35_19;
                v4_5 = v36_14;
                v6_17 = v0_204;
                v0_53 = v3_7;
                v3_22 = v12_29;
                v12_7 = v7_39;
                v7_36 = v34_21;
                break;
            case 43:
                v4_23 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                com.yunke.common.net.entity.GroupFriendsEntity v6_20 = ((Integer) v1_2.j);
                int v7_25 = ((kotlin.jvm.functions.Function1) v1_2.i);
                String v9_21 = ((kotlin.jvm.functions.Function1) v1_2.h);
                v10_22 = ((kotlin.jvm.functions.Function3) v1_2.g);
                String v11_23 = ((kotlin.jvm.functions.Function1) v1_2.f);
                Boolean v12_24 = ((kotlin.jvm.functions.Function3) v1_2.e);
                int v34_16 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_12 = ((java.util.List) v1_2.d);
                int v36_12 = ((java.util.List) v1_2.c);
                String v37_13 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_168 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v23 = "android.widget.Button";
                v27_1 = "android.widget.TextView";
                v2_26 = v12_24;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v25 = 40;
                v5_5 = v36_12;
                v8_3 = v37_13;
                v12_7 = v7_25;
                v15_1 = v9_21;
                v13_1 = v11_23;
                v7_36 = v34_16;
                v9_30 = v1_2;
                v11_15 = v6_20;
                v1_13 = v35_12;
                v6_17 = v0_168;
                v0_53 = v3_7;
                break;
            case 44:
                String v4_76 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                com.yunke.common.net.entity.GroupFriendsEntity v6_0 = ((Integer) v1_2.j);
                int v7_1 = ((kotlin.jvm.functions.Function1) v1_2.i);
                v9_4 = ((kotlin.jvm.functions.Function1) v1_2.h);
                StringBuilder v10_4 = ((kotlin.jvm.functions.Function3) v1_2.g);
                String v11_4 = ((kotlin.jvm.functions.Function1) v1_2.f);
                v12_4 = ((kotlin.jvm.functions.Function3) v1_2.e);
                int v34_4 = v1_2.n;
                com.yunke.common.net.entity.GroupFriendsEntity v35_3 = ((java.util.List) v1_2.d);
                int v36_4 = ((java.util.List) v1_2.c);
                String v37_5 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_58 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v10_12 = v7_1;
                v7_12 = v10_4;
                v2_8 = v4_76;
                v23 = "android.widget.Button";
                v27_1 = "android.widget.TextView";
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v25 = 40;
                v4_17 = v34_4;
                v5_5 = v36_4;
                v8_3 = v37_5;
                v13_1 = v11_4;
                v11_15 = v6_0;
                v6_17 = v0_58;
                v0_53 = v3_7;
                v3_5 = v35_3;
                break;
            case 45:
                v4_17 = v1_2.n;
                String v11_42 = ((kotlin.jvm.internal.Ref$IntRef) v1_2.k);
                String v9_60 = ((Integer) v1_2.j);
                v10_12 = ((kotlin.jvm.functions.Function1) v1_2.i);
                com.yunke.common.net.entity.GroupFriendsEntity v6_58 = ((kotlin.jvm.functions.Function1) v1_2.h);
                v7_12 = ((kotlin.jvm.functions.Function3) v1_2.g);
                Boolean v12_47 = ((kotlin.jvm.functions.Function1) v1_2.f);
                int v34_40 = ((kotlin.jvm.functions.Function3) v1_2.e);
                com.yunke.common.net.entity.GroupFriendsEntity v35_31 = ((java.util.List) v1_2.d);
                int v36_25 = ((java.util.List) v1_2.c);
                String v37_27 = ((com.yunke.common.net.entity.GroupSettingEntity) v1_2.b);
                com.yunke.common.net.entity.GroupFriendsEntity v0_378 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v23 = "android.widget.Button";
                v27_1 = "android.widget.TextView";
                v2_8 = v11_42;
                v24_0 = "选择联系人";
                v26_0 = "添加成员";
                v22_0 = "完成";
                v25 = 40;
                v5_5 = v36_25;
                v8_3 = v37_27;
                v11_15 = v9_60;
                v13_1 = v12_47;
                v12_4 = v34_40;
                v9_4 = v6_58;
                v6_17 = v0_378;
                v0_53 = v3_7;
                v3_5 = v35_31;
                break;
            case 46:
                v4_31 = ((java.util.Iterator) v1_2.d);
                v5_10 = ((kotlin.jvm.functions.Function3) v1_2.c);
                v8_7 = ((java.util.List) v1_2.b);
                v11_26 = ((java.util.List) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v0_53 = v3_7;
                break;
            case 47:
                v4_32 = ((java.util.Iterator) v1_2.d);
                v5_10 = ((kotlin.jvm.functions.Function3) v1_2.c);
                v6_31 = ((java.util.List) v1_2.b);
                v8_8 = ((java.util.List) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_127);
                v0_53 = v3_7;
                int v18 = 3;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object j(com.yunke.common.net.entity.GroupFriendsEntity p29, int p30, String p31, java.util.Set p32, kotlin.jvm.functions.Function2 p33, kotlin.coroutines.Continuation p34)
    {
        StringBuilder v2_1;
        if (!(p34 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$e)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$e(this, p34);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$e) p34);
            int v3_24 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$e) p34).s;
            if ((v3_24 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$e) p34).s = (v3_24 - -2147483648);
            }
        }
        int v4_10;
        int v0_4;
        int v11_6;
        long v23_0;
        int v13_16;
        int v0_64;
        int v20_2;
        String v5_7;
        long v23_3;
        String v12_2;
        com.yunke.rpa.api.By v9_2;
        int v26_3;
        String v5_8;
        com.yunke.rpa.api.By v9_4;
        String v12_4;
        int v1_35;
        int v3_0;
        int v22_1;
        String v21_4;
        int v1_43;
        String v15_1;
        int v22_0;
        int v11_0;
        String v15_0;
        int v4_3;
        Integer v19_0;
        Integer v14_20;
        int v7_21;
        int v1_14;
        int v1_13;
        int v0_54;
        int v29_3;
        int v1_12;
        int v1_99;
        int v10_2;
        int v10_1;
        int v10_0;
        com.yunke.rpa.api.By v9_0;
        long v23_4;
        int v0_37;
        Integer v14_15;
        int v10_4;
        int v0_43;
        int v0_42;
        String v6_1;
        int v0_45;
        StringBuilder v2_2;
        int v0_6;
        int v7_10;
        int v11_12;
        int v25_7;
        String v18_1;
        int v8_18;
        int v11_13;
        int v7_8;
        int v13_7;
        String v6_9;
        int v13_8;
        int v3_13;
        String v5_2;
        int v8_11;
        int v13_9;
        String v6_6;
        String v6_22;
        int v20_0;
        int v13_10;
        int v8_2;
        int v3_16;
        int v0_32;
        String v6_11;
        int v4_19;
        int v3_15;
        int v1_107;
        int v3_14;
        int v8_12;
        int v0_33;
        int v1_105;
        int v13_0;
        int v4_5;
        String v18_10;
        int v20_1;
        int v0_8;
        int v1_109;
        int v0_17;
        int v4_9;
        int v25_6;
        int v4_8;
        int v8_9;
        int v3_22;
        int v7_1;
        int v1_1;
        com.yunke.rpa.api.By v9_8;
        int v3_23;
        int v11_9;
        int v1_111;
        int v24_4;
        int v11_8;
        int v4_11;
        int v1_116;
        String v21_0;
        int v1_19 = v2_1.q;
        int v3_8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_3 = "/";
        int v8_0 = "android.widget.TextView";
        int v11_1 = "";
        Integer v14_4 = "确定";
        switch (v2_1.s) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_19);
                v4_5 = p29.getNickname();
                if (v4_5 != 0) {
                    v2_1.a = this;
                    v1_111 = p31;
                    v2_1.b = p31;
                    v6_22 = p32;
                    v2_1.c = p32;
                    v7_21 = p33;
                    v2_1.d = p33;
                    v2_1.e = v4_5;
                    v9_2 = p30;
                    v2_1.l = p30;
                    v2_1.s = 1;
                    int v10_20 = this.u(v4_5, v2_1);
                    if (v10_20 != v3_8) {
                        v18_10 = v10_20;
                        v10_0 = this;
                        if (((Boolean) v18_10).booleanValue()) {
                            int v13_32 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v4_5).w0(1);
                            v2_1.a = v10_0;
                            v2_1.b = v1_111;
                            v2_1.c = v6_22;
                            v2_1.d = v7_21;
                            v2_1.e = v4_5;
                            v2_1.l = v9_2;
                            v2_1.s = 2;
                            v15_0 = v1_111;
                            int v13_33 = v13_32.l0(3000, v2_1);
                            if (v13_33 != v3_8) {
                                v7_1 = v6_22;
                                v6_6 = v7_21;
                                v1_109 = v13_33;
                                if (v1_109 == 0) {
                                    int v13 = v7_1;
                                    v0_54 = 0;
                                    if (v0_54 != 0) {
                                        v0_43 = new java.util.LinkedHashSet();
                                        v13_0 = 0;
                                        v1_35 = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
                                        v18_1 = "android.widget.Button";
                                        v12_2 = "";
                                        if (v13_0 >= v9_2) {
                                            v1_1 = v3_8;
                                            v25_7 = v14_4;
                                            v6_1 = v4_5;
                                            v11_0 = v10_0;
                                            v4_3 = v13_0;
                                            v5_2 = v0_43;
                                            v8_2 = v15_0;
                                            if (v4_3 != 0) {
                                                v3_0 = v18_1;
                                                v9_0 = v25_7;
                                                int v0_63 = com.yunke.rpa.api.By.a.q(v3_0).r0(v9_0).w0(1);
                                                v2_1.a = v11_0;
                                                v2_1.b = v8_2;
                                                v2_1.c = v7_1;
                                                v2_1.d = v6_1;
                                                v2_1.e = v5_2;
                                                v2_1.f = 0;
                                                v2_1.g = 0;
                                                v2_1.h = 0;
                                                v2_1.i = 0;
                                                v2_1.j = 0;
                                                v2_1.k = 0;
                                                v2_1.l = v4_3;
                                                v2_1.s = 12;
                                                v0_42 = v0_63.l0(3000, v2_1);
                                                if (v0_42 != v1_1) {
                                                    int v0_65 = ((com.yunke.rpa.uni.UiObject) v0_42);
                                                    if ((v0_65 == 0) || (!v0_65.H())) {
                                                        Integer v14_40;
                                                        int v3_27 = com.yunke.helper.script.Script.a.n();
                                                        if (v0_65 == 0) {
                                                            v14_40 = 0;
                                                        } else {
                                                            v14_40 = v0_65.Q0();
                                                        }
                                                        int v0_67 = new StringBuilder();
                                                        v0_67.append("---标签提交：确定按钮不可用(okBtn=");
                                                        v0_67.append(v14_40);
                                                        v0_67.append(")退回");
                                                        com.yunke.util.j.c(v3_27, v0_67.toString());
                                                        com.yunke.rpa.api.By.a.f();
                                                        v2_1.a = 0;
                                                        v2_1.b = 0;
                                                        v2_1.c = 0;
                                                        v2_1.d = 0;
                                                        v2_1.e = 0;
                                                        v2_1.s = 22;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v1_1) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                        } else {
                                                            return v1_1;
                                                        }
                                                    } else {
                                                        int v10_25 = com.yunke.helper.script.Script.a.n();
                                                        String v12_7 = v0_65.Q0();
                                                        int v13_35 = v0_65.l();
                                                        Integer v14_43 = new StringBuilder();
                                                        v14_43.append("---标签提交：点确定(");
                                                        v14_43.append(v12_7);
                                                        v14_43.append(") bounds=");
                                                        v14_43.append(v13_35);
                                                        v14_43.append(" 共勾");
                                                        v14_43.append(v4_3);
                                                        v14_43.append(" 人");
                                                        com.yunke.util.j.c(v10_25, v14_43.toString());
                                                        v2_1.a = v11_0;
                                                        v2_1.b = v8_2;
                                                        v2_1.c = v7_1;
                                                        v2_1.d = v6_1;
                                                        v2_1.e = v5_2;
                                                        v2_1.l = v4_3;
                                                        v2_1.s = 13;
                                                        if (v0_65.z(1, 1, v2_1) != v1_1) {
                                                            v2_1.a = v11_0;
                                                            v2_1.b = v8_2;
                                                            v2_1.c = v7_1;
                                                            v2_1.d = v6_1;
                                                            v2_1.e = v5_2;
                                                            v2_1.l = v4_3;
                                                            v2_1.s = 14;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v1_1) {
                                                                v2_1.a = v11_0;
                                                                v2_1.b = v8_2;
                                                                v2_1.c = v7_1;
                                                                v2_1.d = v6_1;
                                                                v2_1.e = v5_2;
                                                                v2_1.l = v4_3;
                                                                v2_1.s = 15;
                                                                v0_4 = v11_0.N(v4_3, v8_2, v2_1);
                                                                if (v0_4 != v1_1) {
                                                                    v0_8 = ((Boolean) v0_4).booleanValue();
                                                                    if (v0_8 != 0) {
                                                                        if (v0_8 != 0) {
                                                                            if (v7_1 != 0) {
                                                                                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_1.addAll(v5_2));
                                                                            }
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(v4_3);
                                                                        } else {
                                                                            int v0_12 = com.yunke.helper.script.Script.a.n();
                                                                            int v4_1 = new StringBuilder();
                                                                            v4_1.append("---标签提交：重试后仍未带回选择，按入口失败处理(返回-1) label=");
                                                                            v4_1.append(v6_1);
                                                                            com.yunke.util.j.c(v0_12, v4_1.toString());
                                                                            int v0_16 = com.yunke.rpa.api.By.a.q(v3_0).r0(v9_0).w0(1);
                                                                            v2_1.a = 0;
                                                                            v2_1.b = 0;
                                                                            v2_1.c = 0;
                                                                            v2_1.d = 0;
                                                                            v2_1.e = 0;
                                                                            v2_1.s = 20;
                                                                            v0_17 = v0_16.l0(1000, v2_1);
                                                                            if (v0_17 != v1_1) {
                                                                                if (v0_17 == 0) {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                                                } else {
                                                                                    com.yunke.rpa.api.By.a.f();
                                                                                    v2_1.s = 21;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v1_1) {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                                                    } else {
                                                                                        return v1_1;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v1_1;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        int v0_81 = com.yunke.rpa.api.By.a.q(v3_0).r0(v9_0).w0(1);
                                                                        v2_1.a = v11_0;
                                                                        v2_1.b = v8_2;
                                                                        v2_1.c = v7_1;
                                                                        v2_1.d = v6_1;
                                                                        v2_1.e = v5_2;
                                                                        v2_1.l = v4_3;
                                                                        v2_1.s = 16;
                                                                        v0_64 = v0_81.l0(2000, v2_1);
                                                                        if (v0_64 != v1_1) {
                                                                            int v0_82 = ((com.yunke.rpa.uni.UiObject) v0_64);
                                                                            if (v0_82 == 0) {
                                                                                v2_1.a = v7_1;
                                                                                v2_1.b = v6_1;
                                                                                v2_1.c = v5_2;
                                                                                v2_1.d = 0;
                                                                                v2_1.e = 0;
                                                                                v2_1.l = v4_3;
                                                                                v2_1.s = 19;
                                                                                v0_6 = v11_0.N(v4_3, v8_2, v2_1);
                                                                                if (v0_6 != v1_1) {
                                                                                    v0_8 = ((Boolean) v0_6).booleanValue();
                                                                                } else {
                                                                                    return v1_1;
                                                                                }
                                                                            } else {
                                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---标签提交：选择未带回，重试确定");
                                                                                v2_1.a = v11_0;
                                                                                v2_1.b = v8_2;
                                                                                v2_1.c = v7_1;
                                                                                v2_1.d = v6_1;
                                                                                v2_1.e = v5_2;
                                                                                v2_1.l = v4_3;
                                                                                v2_1.s = 17;
                                                                                if (v0_82.z(1, 1, v2_1) != v1_1) {
                                                                                    v2_1.a = v11_0;
                                                                                    v2_1.b = v8_2;
                                                                                    v2_1.c = v7_1;
                                                                                    v2_1.d = v6_1;
                                                                                    v2_1.e = v5_2;
                                                                                    v2_1.l = v4_3;
                                                                                    v2_1.s = 18;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v1_1) {
                                                                                    } else {
                                                                                        return v1_1;
                                                                                    }
                                                                                } else {
                                                                                    return v1_1;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v1_1;
                                                                        }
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
                                                    }
                                                } else {
                                                    return v1_1;
                                                }
                                            } else {
                                                int v0_23 = com.yunke.helper.script.Script.a.n();
                                                int v3_5 = new StringBuilder();
                                                v3_5.append("---标签勾选：0人可勾，退回 label=");
                                                v3_5.append(v6_1);
                                                com.yunke.util.j.c(v0_23, v3_5.toString());
                                                com.yunke.rpa.api.By.a.f();
                                                v2_1.a = 0;
                                                v2_1.b = 0;
                                                v2_1.c = 0;
                                                v2_1.d = 0;
                                                v2_1.e = 0;
                                                v2_1.f = 0;
                                                v2_1.g = 0;
                                                v2_1.h = 0;
                                                v2_1.i = 0;
                                                v2_1.j = 0;
                                                v2_1.k = 0;
                                                v2_1.s = 11;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v1_1) {
                                                } else {
                                                    return v1_1;
                                                }
                                            }
                                        } else {
                                            v19_0 = v5_3;
                                            v20_1 = v14_4;
                                            String v5_14 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1);
                                            v2_1.a = v10_0;
                                            v2_1.b = v15_0;
                                            v2_1.c = v7_1;
                                            v2_1.d = v6_6;
                                            v2_1.e = v4_5;
                                            v2_1.f = v0_43;
                                            v2_1.g = v1_35;
                                            v2_1.h = v12_2;
                                            v2_1.i = 0;
                                            v2_1.l = v9_2;
                                            v2_1.m = v13_0;
                                            v2_1.s = 4;
                                            Integer v14_26 = v0_43;
                                            String v21_6 = v1_35;
                                            String v5_15 = v5_14.l0(2000, v2_1);
                                            if (v5_15 != v3_8) {
                                                v0_33 = v4_5;
                                                v1_105 = v5_15;
                                                v5_8 = v6_6;
                                                v4_19 = v9_2;
                                                v6_11 = v12_2;
                                                v9_8 = v14_26;
                                                v12_4 = v7_1;
                                                v7_10 = v21_6;
                                                v1_116 = ((com.yunke.rpa.uni.UiObject) v1_105);
                                                if (v1_116 != 0) {
                                                    String v21 = v5_8;
                                                    if (v1_116 == 0) {
                                                        v25_7 = v20_1;
                                                        v6_1 = v0_33;
                                                        v1_1 = v3_8;
                                                        v5_2 = v9_8;
                                                        v11_0 = v10_0;
                                                        v7_1 = v12_4;
                                                        v4_3 = v13_0;
                                                    } else {
                                                        Integer v14_32 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                        v14_32.element = v11_1;
                                                        v23_3 = 0;
                                                        v22_1 = v3_8;
                                                        v3_15 = v1_116;
                                                        v1_14 = v1_116.p();
                                                        v21_0 = v11_1;
                                                        v11_12 = v14_32;
                                                        v14_20 = v13_0;
                                                        v13_9 = v4_19;
                                                        v4_11 = 0;
                                                        if ((v4_11 >= v1_14) || (v14_20 >= v13_9)) {
                                                            int v1_120 = v3_15;
                                                            int v3_25 = v13_9;
                                                            v13_0 = v14_20;
                                                            v25_7 = v20_1;
                                                            int v4_25 = v22_1;
                                                            v20_2 = v8_0;
                                                            Integer v14_33 = v11_12;
                                                            v11_13 = v19_0;
                                                            if (v23_3 == 0) {
                                                                v6_1 = v0_33;
                                                                v1_1 = v4_25;
                                                            } else {
                                                                int v8_22 = com.yunke.helper.script.Script.a.n();
                                                                int v22_4 = v4_25;
                                                                int v4_26 = v14_33.element;
                                                                int v26_4 = v1_120;
                                                                int v1_122 = new StringBuilder();
                                                                Integer v33_6 = v14_33;
                                                                v1_122.append("---标签勾选：本轮扫完 累计=");
                                                                v1_122.append(v13_0);
                                                                v1_122.append(v11_13);
                                                                v1_122.append(v3_25);
                                                                v1_122.append(" 末行=");
                                                                v1_122.append(v4_26);
                                                                com.yunke.util.j.c(v8_22, v1_122.toString());
                                                                v2_1.a = v10_0;
                                                                v2_1.b = v15_0;
                                                                v2_1.c = v12_4;
                                                                v2_1.d = v5_8;
                                                                v2_1.e = v0_33;
                                                                v2_1.f = v9_8;
                                                                v2_1.g = v7_10;
                                                                v2_1.h = v6_11;
                                                                Integer v14_36 = v33_6;
                                                                v2_1.i = v14_36;
                                                                v2_1.j = 0;
                                                                v2_1.k = 0;
                                                                v2_1.l = v3_25;
                                                                v2_1.m = v13_0;
                                                                v2_1.s = 9;
                                                                v1_43 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.y(v26_4, v7_10, v2_1);
                                                                v4_8 = v22_4;
                                                                if (v1_43 != v4_8) {
                                                                    v8_18 = v3_25;
                                                                    v3_23 = v0_33;
                                                                    v0_45 = v6_11;
                                                                    v6_9 = v7_10;
                                                                    v7_8 = v9_8;
                                                                    v9_4 = v14_36;
                                                                    if (!((Boolean) v1_43).booleanValue()) {
                                                                        v6_1 = v3_23;
                                                                        v1_1 = v4_8;
                                                                        v5_2 = v7_8;
                                                                    } else {
                                                                        v2_1.a = v10_0;
                                                                        v2_1.b = v15_0;
                                                                        v2_1.c = v12_4;
                                                                        v2_1.d = v5_8;
                                                                        v2_1.e = v3_23;
                                                                        v2_1.f = v7_8;
                                                                        v2_1.g = v6_9;
                                                                        v2_1.h = v0_45;
                                                                        v2_1.i = v9_4;
                                                                        v2_1.l = v8_18;
                                                                        v2_1.m = v13_0;
                                                                        v2_1.s = 10;
                                                                        if (kotlinx.coroutines.DelayKt.delay(2500, v2_1) != v4_8) {
                                                                            v15_1 = v8_18;
                                                                            v8_2 = v15_0;
                                                                            v1_35 = v6_9;
                                                                            v0_43 = v7_8;
                                                                            v7_1 = v12_4;
                                                                            v6_6 = v5_8;
                                                                            v5_7 = v13_0;
                                                                            v13_16 = v3_23;
                                                                            v3_22 = v10_0;
                                                                            v10_4 = v0_45;
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(v9_4.element, v10_4)) {
                                                                                v11_0 = v3_22;
                                                                                v1_1 = v4_8;
                                                                                v4_3 = v5_7;
                                                                                v6_1 = v13_16;
                                                                                v5_2 = v0_43;
                                                                            } else {
                                                                                v12_2 = ((String) v9_4.element);
                                                                                v10_0 = v3_22;
                                                                                v3_8 = v4_8;
                                                                                v4_5 = v13_16;
                                                                                v9_2 = v15_1;
                                                                                v14_4 = v25_7;
                                                                                v13_0 = v5_7;
                                                                                v15_0 = v8_2;
                                                                                v5_3 = v11_13;
                                                                                v8_0 = v20_2;
                                                                                v11_1 = v21_0;
                                                                            }
                                                                        } else {
                                                                            v1_1 = v4_8;
                                                                            return v1_1;
                                                                        }
                                                                    }
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                            int v29_1;
                                                            int v30_1;
                                                            int v1_5;
                                                            int v24_0 = v1_14;
                                                            int v1_2 = v3_15.o(v4_11);
                                                            if (v1_2 != 0) {
                                                                v29_1 = v14_20;
                                                                Integer v14_5 = com.yunke.rpa.api.By.a;
                                                                v30_1 = v13_9;
                                                                com.yunke.rpa.uni.UiObject v31_1 = v1_2.N(v14_5.q("android.widget.CheckBox"));
                                                                if (v31_1 != null) {
                                                                    int v1_4 = v1_2.I(v14_5.q(v8_0)).iterator();
                                                                    while (v1_4.hasNext()) {
                                                                        com.yunke.helper.script.Script v32_1;
                                                                        Integer v14_8 = v1_4.next();
                                                                        int v25_2 = ((com.yunke.rpa.uni.UiObject) v14_8).Q0();
                                                                        if (v25_2 == 0) {
                                                                            v32_1 = v21_0;
                                                                        } else {
                                                                            int v25_3 = v25_2.toString();
                                                                            if (v25_3 != 0) {
                                                                                v32_1 = v25_3;
                                                                            }
                                                                        }
                                                                        v1_5 = v20_1;
                                                                        v20_0 = v8_0;
                                                                        if (v32_1.length() > 0) {
                                                                            int v8_3 = v32_1;
                                                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v8_3, v1_5)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v8_3, v0_33))) {
                                                                                Integer v14_9 = ((com.yunke.rpa.uni.UiObject) v14_8);
                                                                                if (v14_9 != null) {
                                                                                    int v8_6;
                                                                                    int v8_5 = v14_9.Q0();
                                                                                    if (v8_5 == 0) {
                                                                                        v8_6 = v21_0;
                                                                                    } else {
                                                                                        v8_6 = v8_5.toString();
                                                                                        if (v8_6 == 0) {
                                                                                        }
                                                                                    }
                                                                                    Integer v14_11;
                                                                                    if (v8_6.length() != 0) {
                                                                                        v14_11 = v8_6;
                                                                                    } else {
                                                                                        v14_11 = ((String) v11_12.element);
                                                                                    }
                                                                                    v11_12.element = v14_11;
                                                                                    com.yunke.helper.script.Script v32_2 = com.yunke.helper.script.Script.a;
                                                                                    Integer v14_14 = v32_2.n();
                                                                                    v25_6 = v1_5;
                                                                                    int v1_6 = v31_1.n();
                                                                                    Integer v33_2 = v11_12;
                                                                                    int v11_3 = v9_8.size();
                                                                                    int v26_0 = v3_15;
                                                                                    int v3_11 = new StringBuilder();
                                                                                    v3_11.append("---标签勾选：item");
                                                                                    v3_11.append(v4_11);
                                                                                    v3_11.append(" name=");
                                                                                    v3_11.append(v8_6);
                                                                                    v3_11.append(" checked=");
                                                                                    v3_11.append(v1_6);
                                                                                    v3_11.append(" 已计");
                                                                                    v3_11.append(v11_3);
                                                                                    v3_11.append("人");
                                                                                    com.yunke.util.j.c(v14_14, v3_11.toString());
                                                                                    if (!v31_1.n()) {
                                                                                        v2_1.a = v10_0;
                                                                                        v2_1.b = v15_0;
                                                                                        v2_1.c = v12_4;
                                                                                        v2_1.d = v5_8;
                                                                                        v2_1.e = v0_33;
                                                                                        v2_1.f = v9_8;
                                                                                        v2_1.g = v7_10;
                                                                                        v2_1.h = v6_11;
                                                                                        int v1_11 = v26_0;
                                                                                        v2_1.i = v1_11;
                                                                                        v14_15 = v33_2;
                                                                                        v2_1.j = v14_15;
                                                                                        v2_1.k = v8_6;
                                                                                        int v3_12 = v30_1;
                                                                                        v2_1.l = v3_12;
                                                                                        v13_7 = v29_1;
                                                                                        v2_1.m = v13_7;
                                                                                        v2_1.n = 1;
                                                                                        v2_1.o = v4_11;
                                                                                        int v11_5 = v24_0;
                                                                                        v2_1.p = v11_5;
                                                                                        int v24_1 = v4_11;
                                                                                        v2_1.s = 6;
                                                                                        v4_8 = v22_1;
                                                                                        if (v31_1.z(1, 1, v2_1) != v4_8) {
                                                                                            v8_9 = v3_12;
                                                                                            v22_0 = v4_8;
                                                                                            v23_0 = v11_5;
                                                                                            v3_13 = v24_1;
                                                                                            v11_6 = 1;
                                                                                            v4_9 = v1_11;
                                                                                            v1_12 = v10_0;
                                                                                            v10_1 = v8_6;
                                                                                            v2_1.a = v1_12;
                                                                                            v2_1.b = v15_0;
                                                                                            v2_1.c = v12_4;
                                                                                            v2_1.d = v5_8;
                                                                                            v2_1.e = v0_33;
                                                                                            v2_1.f = v9_8;
                                                                                            v2_1.g = v7_10;
                                                                                            v2_1.h = v6_11;
                                                                                            v2_1.i = v4_9;
                                                                                            v2_1.j = v14_15;
                                                                                            v2_1.k = v10_1;
                                                                                            v2_1.l = v8_9;
                                                                                            v2_1.m = v13_7;
                                                                                            v2_1.n = v11_6;
                                                                                            v2_1.o = v3_13;
                                                                                            int v24_2 = v0_33;
                                                                                            v2_1.p = v23_0;
                                                                                            v2_1.s = 7;
                                                                                            v1_1 = v22_0;
                                                                                            if (kotlinx.coroutines.DelayKt.delay(800, v2_1) != v1_1) {
                                                                                                v22_1 = v1_1;
                                                                                                v1_13 = v11_6;
                                                                                                v29_3 = v13_7;
                                                                                                v0_32 = v1_12;
                                                                                                v13_8 = v4_9;
                                                                                                v11_8 = v10_1;
                                                                                                v4_10 = v2_1;
                                                                                                v10_2 = v8_9;
                                                                                                v2_2 = v24_2;
                                                                                                v8_11 = v3_13;
                                                                                                v3_14 = v23_0;
                                                                                                if (!v9_8.add(v11_8)) {
                                                                                                    v11_9 = v19_0;
                                                                                                    v0_33 = v2_2;
                                                                                                    v2_1 = v4_10;
                                                                                                    v4_11 = v8_11;
                                                                                                    v3_15 = v13_8;
                                                                                                    v1_14 = v3_14;
                                                                                                    v23_3 = v1_13;
                                                                                                    v8_12 = v29_3;
                                                                                                    v13_9 = v10_2;
                                                                                                    v10_0 = v0_32;
                                                                                                    v4_11++;
                                                                                                    v19_0 = v11_9;
                                                                                                    v11_12 = v14_15;
                                                                                                    v14_20 = v8_12;
                                                                                                    v8_0 = v20_0;
                                                                                                    v20_1 = v25_6;
                                                                                                } else {
                                                                                                    v23_4 = v3_14;
                                                                                                    v3_16 = (v29_3 + 1);
                                                                                                    if (v5_8 == null) {
                                                                                                        v24_4 = v0_32;
                                                                                                        v26_3 = v1_13;
                                                                                                        v1_1 = v22_1;
                                                                                                        StringBuilder v2_3 = v4_10;
                                                                                                        v4_11 = v8_11;
                                                                                                        int v8_13 = v10_2;
                                                                                                        v10_0 = v24_4;
                                                                                                        int v29_4 = v2_2;
                                                                                                        int v0_39 = com.yunke.helper.script.Script.a.n();
                                                                                                        v22_1 = v1_1;
                                                                                                        int v1_16 = new StringBuilder();
                                                                                                        int v30_2 = v2_3;
                                                                                                        v1_16.append("---标签勾选：计入 ");
                                                                                                        v1_16.append(v11_8);
                                                                                                        v1_16.append(" 累计=");
                                                                                                        v1_16.append(v3_16);
                                                                                                        v11_9 = v19_0;
                                                                                                        v1_16.append(v11_9);
                                                                                                        v1_16.append(v8_13);
                                                                                                        com.yunke.util.j.c(v0_39, v1_16.toString());
                                                                                                        v8_12 = v3_16;
                                                                                                        v3_15 = v13_8;
                                                                                                        v13_9 = v8_13;
                                                                                                        v0_33 = v29_4;
                                                                                                        v2_1 = v30_2;
                                                                                                        v1_14 = v23_4;
                                                                                                        v23_3 = v26_3;
                                                                                                    } else {
                                                                                                        v4_10.a = v0_32;
                                                                                                        v4_10.b = v15_0;
                                                                                                        v4_10.c = v12_4;
                                                                                                        v4_10.d = v5_8;
                                                                                                        v4_10.e = v2_2;
                                                                                                        v4_10.f = v9_8;
                                                                                                        v4_10.g = v7_10;
                                                                                                        v4_10.h = v6_11;
                                                                                                        v4_10.i = v13_8;
                                                                                                        v4_10.j = v14_15;
                                                                                                        v4_10.k = v11_8;
                                                                                                        v4_10.l = v10_2;
                                                                                                        v4_10.m = v3_16;
                                                                                                        v4_10.n = v1_13;
                                                                                                        v4_10.o = v8_11;
                                                                                                        v24_4 = v0_32;
                                                                                                        v4_10.p = v23_4;
                                                                                                        v4_10.s = 8;
                                                                                                        v26_3 = v1_13;
                                                                                                        v1_1 = v22_1;
                                                                                                        if (v5_8.invoke(v11_8, v4_10) != v1_1) {
                                                                                                            v0_37 = v13_8;
                                                                                                            v13_10 = v14_15;
                                                                                                            v14_15 = v13_10;
                                                                                                            v13_8 = v0_37;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        int v1_18 = v32_2.n();
                                                                                        int v3_18 = new StringBuilder();
                                                                                        v3_18.append("---标签勾选：");
                                                                                        v3_18.append(v8_6);
                                                                                        v3_18.append(" 已勾(已在群/已选)跳过");
                                                                                        com.yunke.util.j.c(v1_18, v3_18.toString());
                                                                                        v8_12 = v29_1;
                                                                                        v13_9 = v30_1;
                                                                                        v14_15 = v33_2;
                                                                                        v11_9 = v19_0;
                                                                                        v1_14 = v24_0;
                                                                                        v3_15 = v26_0;
                                                                                        v23_3 = 1;
                                                                                    }
                                                                                } else {
                                                                                    int v8_16 = com.yunke.helper.script.Script.a.n();
                                                                                    Integer v14_17 = new StringBuilder();
                                                                                    v14_17.append("---标签勾选：item");
                                                                                    v14_17.append(v4_11);
                                                                                    v14_17.append(" 无姓名文本跳过");
                                                                                    com.yunke.util.j.c(v8_16, v14_17.toString());
                                                                                }
                                                                                v8_12 = v29_1;
                                                                                v13_9 = v30_1;
                                                                                v25_6 = v1_5;
                                                                                v14_15 = v11_12;
                                                                                v11_9 = v19_0;
                                                                                v1_14 = v24_0;
                                                                            }
                                                                        }
                                                                        v8_0 = v20_0;
                                                                        v20_1 = v1_5;
                                                                    }
                                                                    v1_5 = v20_1;
                                                                    v20_0 = v8_0;
                                                                    v14_8 = 0;
                                                                } else {
                                                                    int v1_21 = com.yunke.helper.script.Script.a.n();
                                                                    Integer v14_19 = new StringBuilder();
                                                                    v14_19.append("---标签勾选：item");
                                                                    v14_19.append(v4_11);
                                                                    v14_19.append(" 无CheckBox跳过");
                                                                    com.yunke.util.j.c(v1_21, v14_19.toString());
                                                                    v1_5 = v20_1;
                                                                    v20_0 = v8_0;
                                                                }
                                                            } else {
                                                                v30_1 = v13_9;
                                                                v29_1 = v14_20;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    int v1_119 = com.yunke.rpa.api.By.a.q("android.widget.RecyclerView").w0(1);
                                                    v2_1.a = v10_0;
                                                    v2_1.b = v15_0;
                                                    v2_1.c = v12_4;
                                                    v2_1.d = v5_8;
                                                    v2_1.e = v0_33;
                                                    v2_1.f = v9_8;
                                                    v2_1.g = v7_10;
                                                    v2_1.h = v6_11;
                                                    v2_1.l = v4_19;
                                                    v2_1.m = v13_0;
                                                    v2_1.s = 5;
                                                    Integer v14_30 = v4_19;
                                                    v21_4 = v5_8;
                                                    v1_99 = v1_119.l0(2000, v2_1);
                                                    if (v1_99 != v3_8) {
                                                        v4_19 = v14_30;
                                                        v1_116 = ((com.yunke.rpa.uni.UiObject) v1_99);
                                                        v5_8 = v21_4;
                                                    } else {
                                                        v1_1 = v3_8;
                                                        return v1_1;
                                                    }
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                    }
                                } else {
                                    int v0_52 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("确定").w0(1);
                                    v2_1.a = v10_0;
                                    v2_1.b = v15_0;
                                    v2_1.c = v7_1;
                                    v2_1.d = v6_6;
                                    v2_1.e = v4_5;
                                    v2_1.l = v9_2;
                                    v2_1.s = 3;
                                    int v1_115 = v6_6;
                                    int v13_34 = v7_1;
                                    int v0_53 = v0_52.l0(2000, v2_1);
                                    if (v0_53 != v3_8) {
                                        v6_6 = v1_115;
                                        v7_1 = v13_34;
                                        v1_107 = v0_53;
                                        if (v1_107 == 0) {
                                        } else {
                                            v0_54 = 1;
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            StringBuilder v2_7 = com.yunke.helper.script.Script.a.n();
                            int v3_21 = new StringBuilder();
                            v3_21.append("---标签选人：未命中标签面板 chip label=");
                            v3_21.append(v4_5);
                            v3_21.append(" page=");
                            v3_21.append(v1_111);
                            com.yunke.util.j.c(v2_7, v3_21.toString());
                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                        }
                    } else {
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                }
            case 1:
                v18_10 = v1_19;
                int v1_110 = v2_1.l;
                v4_5 = ((String) v2_1.e);
                String v6_21 = ((kotlin.jvm.functions.Function2) v2_1.d);
                int v7_20 = ((java.util.Set) v2_1.c);
                com.yunke.rpa.api.By v9_18 = ((String) v2_1.b);
                v10_0 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v18_10);
                v9_2 = v1_110;
                v1_111 = v9_18;
                v7_21 = v6_21;
                v6_22 = v7_20;
                break;
            case 2:
                String v18_9 = v1_19;
                int v1_108 = v2_1.l;
                v4_5 = ((String) v2_1.e);
                v6_6 = ((kotlin.jvm.functions.Function2) v2_1.d);
                v7_1 = ((java.util.Set) v2_1.c);
                com.yunke.rpa.api.By v9_16 = ((String) v2_1.b);
                v10_0 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v18_9);
                v15_0 = v9_16;
                v9_2 = v1_108;
                v1_109 = v18_9;
                break;
            case 3:
                String v18_8 = v1_19;
                int v1_106 = v2_1.l;
                v4_5 = ((String) v2_1.e);
                v6_6 = ((kotlin.jvm.functions.Function2) v2_1.d);
                v7_1 = ((java.util.Set) v2_1.c);
                com.yunke.rpa.api.By v9_14 = ((String) v2_1.b);
                v10_0 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v18_8);
                v15_0 = v9_14;
                v9_2 = v1_106;
                v1_107 = v18_8;
                break;
            case 4:
                String v18_7 = v1_19;
                v4_19 = v2_1.l;
                v6_11 = ((String) v2_1.h);
                v7_10 = ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState) v2_1.g);
                v9_8 = ((java.util.Set) v2_1.f);
                int v10_15 = ((String) v2_1.e);
                int v13_27 = ((kotlin.jvm.functions.Function2) v2_1.d);
                String v15_13 = ((java.util.Set) v2_1.c);
                Integer v19_5 = v2_1.m;
                int v29_11 = ((String) v2_1.b);
                int v1_104 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v18_7);
                v19_0 = "/";
                v5_8 = v13_27;
                v13_0 = v19_5;
                v0_33 = v10_15;
                v20_1 = "确定";
                v10_0 = v1_104;
                v1_105 = v18_7;
                v18_1 = "android.widget.Button";
                v12_4 = v15_13;
                v15_0 = v29_11;
                break;
            case 5:
                String v18_6 = v1_19;
                v4_19 = v2_1.l;
                v6_11 = ((String) v2_1.h);
                v7_10 = ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState) v2_1.g);
                v9_8 = ((java.util.Set) v2_1.f);
                int v10_13 = ((String) v2_1.e);
                int v13_25 = ((kotlin.jvm.functions.Function2) v2_1.d);
                String v15_11 = ((java.util.Set) v2_1.c);
                Integer v19_4 = v2_1.m;
                int v29_10 = ((String) v2_1.b);
                int v1_98 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v18_6);
                v0_33 = v10_13;
                v21_4 = v13_25;
                v20_1 = "确定";
                v13_0 = v19_4;
                v10_0 = v1_98;
                v19_0 = "/";
                v1_99 = v18_6;
                v18_1 = "android.widget.Button";
                v12_4 = v15_11;
                v15_0 = v29_10;
                break;
            case 6:
                int v4_18 = v2_1.o;
                String v6_14 = v2_1.n;
                int v7_12 = v2_1.m;
                com.yunke.rpa.api.By v9_10 = v2_1.l;
                v10_1 = ((String) v2_1.k);
                int v13_23 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.j);
                String v15_9 = ((com.yunke.rpa.uni.UiObject) v2_1.i);
                Integer v19_3 = v2_1.p;
                int v29_9 = ((String) v2_1.h);
                int v30_7 = ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState) v2_1.g);
                com.yunke.rpa.uni.UiObject v31_6 = ((java.util.Set) v2_1.f);
                com.yunke.helper.script.Script v32_5 = ((String) v2_1.e);
                Integer v33_5 = ((kotlin.jvm.functions.Function2) v2_1.d);
                int v20_5 = ((java.util.Set) v2_1.c);
                String v21_3 = ((String) v2_1.b);
                v1_12 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_19);
                v0_33 = v32_5;
                v22_0 = v3_8;
                v3_13 = v4_18;
                v18_1 = "android.widget.Button";
                v25_6 = "确定";
                v4_9 = v15_9;
                v23_0 = v19_3;
                v12_4 = v20_5;
                v15_0 = v21_3;
                v19_0 = "/";
                v20_0 = "android.widget.TextView";
                v8_9 = v9_10;
                v21_0 = "";
                v14_15 = v13_23;
                v9_8 = v31_6;
                v5_8 = v33_5;
                v11_6 = v6_14;
                v13_7 = v7_12;
                v6_11 = v29_9;
                v7_10 = v30_7;
                break;
            case 7:
                int v4_17 = v2_1.o;
                String v6_12 = v2_1.n;
                int v7_11 = v2_1.m;
                com.yunke.rpa.api.By v9_9 = v2_1.l;
                int v10_10 = ((String) v2_1.k);
                int v13_21 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.j);
                String v15_7 = ((com.yunke.rpa.uni.UiObject) v2_1.i);
                Integer v19_2 = v2_1.p;
                int v29_8 = ((String) v2_1.h);
                int v30_6 = ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState) v2_1.g);
                com.yunke.rpa.uni.UiObject v31_5 = ((java.util.Set) v2_1.f);
                com.yunke.helper.script.Script v32_4 = ((String) v2_1.e);
                Integer v33_4 = ((kotlin.jvm.functions.Function2) v2_1.d);
                int v20_4 = ((java.util.Set) v2_1.c);
                String v21_2 = ((String) v2_1.b);
                int v1_77 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_19);
                v0_32 = v1_77;
                v22_1 = v3_8;
                v1_13 = v6_12;
                v18_1 = "android.widget.Button";
                v25_6 = "确定";
                v3_14 = v19_2;
                v12_4 = v20_4;
                v6_11 = v29_8;
                v19_0 = "/";
                v29_3 = v7_11;
                v20_0 = "android.widget.TextView";
                v14_15 = v13_21;
                v13_8 = v15_7;
                v15_0 = v21_2;
                v7_10 = v30_6;
                v5_8 = v33_4;
                v8_11 = v4_17;
                v21_0 = "";
                v4_10 = v2_1;
                v11_8 = v10_10;
                v2_2 = v32_4;
                v10_2 = v9_9;
                v9_8 = v31_5;
                break;
            case 8:
                int v4_16 = v2_1.o;
                String v6_10 = v2_1.n;
                int v7_9 = v2_1.m;
                com.yunke.rpa.api.By v9_7 = v2_1.l;
                int v10_8 = ((String) v2_1.k);
                v13_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.j);
                String v15_5 = ((com.yunke.rpa.uni.UiObject) v2_1.i);
                int v29_7 = v2_1.p;
                int v30_5 = ((String) v2_1.h);
                com.yunke.rpa.uni.UiObject v31_4 = ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState) v2_1.g);
                com.yunke.helper.script.Script v32_3 = ((java.util.Set) v2_1.f);
                Integer v33_3 = ((String) v2_1.e);
                Integer v19_1 = ((kotlin.jvm.functions.Function2) v2_1.d);
                int v20_3 = ((java.util.Set) v2_1.c);
                String v21_1 = ((String) v2_1.b);
                int v1_60 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_19);
                v19_0 = "/";
                v5_8 = v19_1;
                v23_4 = v29_7;
                v24_4 = v1_60;
                v1_1 = v3_8;
                v26_3 = v6_10;
                v3_16 = v7_9;
                v18_1 = "android.widget.Button";
                v25_6 = "确定";
                v0_37 = v15_5;
                v12_4 = v20_3;
                v15_0 = v21_1;
                v6_11 = v30_5;
                v7_10 = v31_4;
                v20_0 = "android.widget.TextView";
                v21_0 = "";
                v8_11 = v4_16;
                v11_8 = v10_8;
                v4_10 = v2_1;
                v10_2 = v9_7;
                v9_8 = v32_3;
                v2_2 = v33_3;
                break;
            case 9:
                String v18_2 = v1_19;
                int v4_15 = v2_1.l;
                String v6_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.i);
                int v7_7 = ((String) v2_1.h);
                com.yunke.rpa.api.By v9_6 = ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState) v2_1.g);
                int v10_6 = ((java.util.Set) v2_1.f);
                int v13_18 = ((String) v2_1.e);
                String v15_3 = ((kotlin.jvm.functions.Function2) v2_1.d);
                int v29_6 = v2_1.m;
                int v30_4 = ((java.util.Set) v2_1.c);
                com.yunke.rpa.uni.UiObject v31_3 = ((String) v2_1.b);
                int v1_42 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v18_2);
                v9_4 = v6_8;
                v6_9 = v9_6;
                v0_45 = v7_7;
                v20_2 = "android.widget.TextView";
                v7_8 = v10_6;
                v21_0 = "";
                v25_7 = "确定";
                v10_0 = v1_42;
                v8_18 = v4_15;
                v11_13 = "/";
                v5_8 = v15_3;
                v1_43 = v18_2;
                v15_0 = v31_3;
                v4_8 = v3_8;
                v18_1 = "android.widget.Button";
                v3_23 = v13_18;
                v13_0 = v29_6;
                v12_4 = v30_4;
                break;
            case 10:
                int v4_13 = v2_1.m;
                v15_1 = v2_1.l;
                v9_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.i);
                v10_4 = ((String) v2_1.h);
                String v6_5 = ((com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState) v2_1.g);
                int v7_5 = ((java.util.Set) v2_1.f);
                v13_16 = ((String) v2_1.e);
                int v29_5 = ((kotlin.jvm.functions.Function2) v2_1.d);
                int v30_3 = ((java.util.Set) v2_1.c);
                com.yunke.rpa.uni.UiObject v31_2 = ((String) v2_1.b);
                int v1_34 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_19);
                v0_43 = v7_5;
                v20_2 = "android.widget.TextView";
                v21_0 = "";
                v18_1 = "android.widget.Button";
                v25_7 = "确定";
                v7_1 = v30_3;
                v8_2 = v31_2;
                v11_13 = "/";
                v5_7 = v4_13;
                v4_8 = v3_8;
                v3_22 = v1_34;
                v1_35 = v6_5;
                v6_6 = v29_5;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_19);
                break;
            case 12:
                v4_3 = v2_1.l;
                v5_2 = ((java.util.Set) v2_1.e);
                v6_1 = ((String) v2_1.d);
                v7_1 = ((java.util.Set) v2_1.c);
                v8_2 = ((String) v2_1.b);
                v11_0 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_19);
                v0_42 = v1_19;
                v1_1 = v3_8;
                v3_0 = "android.widget.Button";
                v9_0 = "确定";
                break;
            case 13:
                v4_3 = v2_1.l;
                v5_2 = ((java.util.Set) v2_1.e);
                v6_1 = ((String) v2_1.d);
                v7_1 = ((java.util.Set) v2_1.c);
                v8_2 = ((String) v2_1.b);
                v11_0 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_19);
                v1_1 = v3_8;
                v3_0 = "android.widget.Button";
                v9_0 = "确定";
                break;
            case 14:
                v4_3 = v2_1.l;
                v5_2 = ((java.util.Set) v2_1.e);
                v6_1 = ((String) v2_1.d);
                v7_1 = ((java.util.Set) v2_1.c);
                v8_2 = ((String) v2_1.b);
                v11_0 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_19);
                v1_1 = v3_8;
                v3_0 = "android.widget.Button";
                v9_0 = "确定";
                break;
            case 15:
                v4_3 = v2_1.l;
                v5_2 = ((java.util.Set) v2_1.e);
                v6_1 = ((String) v2_1.d);
                v7_1 = ((java.util.Set) v2_1.c);
                v8_2 = ((String) v2_1.b);
                v11_0 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_19);
                v0_4 = v1_19;
                v1_1 = v3_8;
                v3_0 = "android.widget.Button";
                v9_0 = "确定";
                break;
            case 16:
                v4_3 = v2_1.l;
                v5_2 = ((java.util.Set) v2_1.e);
                v6_1 = ((String) v2_1.d);
                v7_1 = ((java.util.Set) v2_1.c);
                v8_2 = ((String) v2_1.b);
                v11_0 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_19);
                v0_64 = v1_19;
                v1_1 = v3_8;
                v3_0 = "android.widget.Button";
                v9_0 = "确定";
                break;
            case 17:
                v4_3 = v2_1.l;
                v5_2 = ((java.util.Set) v2_1.e);
                v6_1 = ((String) v2_1.d);
                v7_1 = ((java.util.Set) v2_1.c);
                v8_2 = ((String) v2_1.b);
                v11_0 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_19);
                v1_1 = v3_8;
                v3_0 = "android.widget.Button";
                v9_0 = "确定";
                break;
            case 18:
                v4_3 = v2_1.l;
                v5_2 = ((java.util.Set) v2_1.e);
                v6_1 = ((String) v2_1.d);
                v7_1 = ((java.util.Set) v2_1.c);
                v8_2 = ((String) v2_1.b);
                com.yunke.rpa.api.By v9_20 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_19);
                v1_1 = v3_8;
                v11_0 = v9_20;
                v3_0 = "android.widget.Button";
                v9_0 = "确定";
                break;
            case 19:
                v4_3 = v2_1.l;
                v5_2 = ((java.util.Set) v2_1.c);
                v6_1 = ((String) v2_1.b);
                v7_1 = ((java.util.Set) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_19);
                v0_6 = v1_19;
                v1_1 = v3_8;
                v3_0 = "android.widget.Button";
                v9_0 = "确定";
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v1_19);
                v0_17 = v1_19;
                v1_1 = v3_8;
                break;
            case 21:
                kotlin.ResultKt.throwOnFailure(v1_19);
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
            case 22:
                kotlin.ResultKt.throwOnFailure(v1_19);
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
    }

    public final Object l(String p26, int p27, String p28, kotlin.coroutines.Continuation p29)
    {
        String v2_1;
        if (!(p29 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$f)) {
            v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$f(this, p29);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$f) p29);
            String v3_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$f) p29).k;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$f) p29).k = (v3_2 - -2147483648);
            }
        }
        int v6_0;
        int v9_1;
        boolean v4_1;
        int v7_12;
        com.yunke.rpa.uni.BySelector v0_3;
        boolean v4_2;
        String v12_1;
        int v6_3;
        com.yunke.rpa.uni.BySelector v0_20;
        int v13_13;
        int v9_5;
        boolean v4_5;
        int v8_9;
        String v12_3;
        int v6_6;
        boolean v4_7;
        int v8_11;
        String v12_5;
        int v9_8;
        String v14_3;
        int v7_1;
        int v8_13;
        int v29_1;
        Object v1_6;
        long v10_1;
        int v11_6;
        String v14_5;
        boolean v4_10;
        int v13_1;
        int v7_3;
        int v7_4;
        com.yunke.rpa.uni.BySelector v0_2;
        int v6_11;
        int v13_4;
        com.yunke.rpa.uni.BySelector v0_1;
        int v7_7;
        int v8_2;
        int v13_6;
        int v6_15;
        int v7_9;
        int v6_16;
        int v6_17;
        boolean v4_0;
        Object v1_1 = v2_1.i;
        String v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.k) {
            case 0:
                v29_1 = 0;
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_3 = this.H(p26, p27);
                Object v1_4 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                v2_1.a = this;
                v4_5 = p26;
                v2_1.b = p26;
                v7_7 = p28;
                v2_1.c = p28;
                v2_1.d = v6_3;
                v8_2 = p27;
                v2_1.f = p27;
                v2_1.k = 1;
                v1_1 = v1_4.l0(3000, v2_1);
                if (v1_1 != v3_1) {
                    v10_1 = this;
                    Object v1_5 = ((com.yunke.rpa.uni.UiObject) v1_1);
                    if (v1_5 != null) {
                        int v11_3;
                        int v11_2 = v1_5.Q0();
                        if (v11_2 == 0) {
                            v11_3 = "";
                        } else {
                            v11_3 = v11_2.toString();
                            if (v11_3 == 0) {
                            }
                        }
                        if ((kotlin.text.StringsKt.isBlank(v11_3)) || (kotlin.jvm.internal.Intrinsics.areEqual(v11_3, "搜索"))) {
                            v0_2 = v6_3;
                            v12_3 = v7_7;
                            v13_1 = v10_1;
                            v6_0 = v1_5;
                            v1_6 = v8_2;
                            int v9_7 = v2_1;
                            v9_7.a = v13_1;
                            v9_7.b = v4_5;
                            v9_7.c = v12_3;
                            v9_7.d = v0_2;
                            v9_7.e = v6_0;
                            v9_7.f = v1_6;
                            v9_7.k = 6;
                            if (com.yunke.rpa.uni.UiObject.B(v6_0, 0, 0, v9_7, 3, 0) != v3_1) {
                                v7_1 = v0_2;
                                v2_1 = v9_7;
                                v9_1 = v4_5;
                                v4_0 = v1_6;
                                v0_1 = v12_3;
                                v12_1 = v13_1;
                                v2_1.a = v12_1;
                                v2_1.b = v9_1;
                                v2_1.c = v0_1;
                                v2_1.d = v7_1;
                                v2_1.e = v6_0;
                                v2_1.f = v4_0;
                                v2_1.k = 7;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                    com.yunke.helper.newScript.wechat.WechatGroupPicker v17_0 = v6_0;
                                    Object v1_29 = new StringBuilder();
                                    v1_29.append("搜人选人 name=");
                                    v1_29.append(v7_1);
                                    int v19_0 = v1_29.toString();
                                    v2_1.a = v12_1;
                                    v2_1.b = v9_1;
                                    v2_1.c = v0_1;
                                    v2_1.d = v7_1;
                                    v2_1.e = 0;
                                    v2_1.f = v4_0;
                                    v2_1.k = 8;
                                    int v21_0 = v2_1;
                                    String v18_0 = v7_1;
                                    String v16_0 = v12_1;
                                    v1_1 = com.yunke.helper.newScript.wechat.WechatGroupPicker.D(v16_0, v17_0, v18_0, v19_0, 0, v21_0, 8, 0);
                                    if (v1_1 != v3_1) {
                                        v7_12 = v0_1;
                                        v8_11 = v9_1;
                                        v9_8 = v16_0;
                                        v6_15 = v18_0;
                                        v2_1 = v21_0;
                                        if (((Boolean) v1_1).booleanValue()) {
                                            v2_1.a = v9_8;
                                            v2_1.b = v8_11;
                                            v2_1.c = v7_12;
                                            v2_1.d = v6_15;
                                            v2_1.f = v4_0;
                                            v2_1.k = 9;
                                            if (kotlinx.coroutines.DelayKt.delay(3000, v2_1) != v3_1) {
                                                String v18_1 = v4_0;
                                                v4_10 = v6_15;
                                                v6_16 = v7_12;
                                                com.yunke.helper.newScript.wechat.WechatGroupPicker v17_1 = v8_11;
                                                v2_1.a = v9_8;
                                                v2_1.b = v6_16;
                                                v2_1.c = v4_10;
                                                v2_1.d = 0;
                                                v2_1.k = 10;
                                                String v20_1 = v2_1;
                                                String v16_1 = v9_8;
                                                v1_1 = com.yunke.helper.newScript.wechat.WechatGroupPicker.y(v16_1, v17_1, v18_1, 0, v20_1, 4, 0);
                                                if (v1_1 != v3_1) {
                                                    v8_13 = v16_1;
                                                    v2_1 = v20_1;
                                                    com.yunke.rpa.uni.BySelector v0_19 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                    if (v0_19 != null) {
                                                        v2_1.a = v8_13;
                                                        v2_1.b = v6_16;
                                                        v2_1.c = v4_10;
                                                        v2_1.d = v0_19;
                                                        v2_1.k = 11;
                                                        v1_1 = v8_13.G(v2_1);
                                                        if (v1_1 != v3_1) {
                                                            v6_17 = v0_19;
                                                            v0_20 = v6_16;
                                                            int v9_10 = v2_1;
                                                            String v2_6 = v8_13;
                                                            Object v1_35 = ((Integer) v1_1);
                                                            int v7_15 = com.yunke.helper.script.Script.a.n();
                                                            int v8_14 = v6_17.l();
                                                            long v10_12 = new StringBuilder();
                                                            v10_12.append("---搜人选人：命中 name=");
                                                            v10_12.append(v4_10);
                                                            v10_12.append(" 行bounds=");
                                                            v10_12.append(v8_14);
                                                            v10_12.append(" 完成计数=");
                                                            v10_12.append(v1_35);
                                                            com.yunke.util.j.c(v7_15, v10_12.toString());
                                                            v9_10.a = v2_6;
                                                            v9_10.b = v0_20;
                                                            v9_10.c = v4_10;
                                                            v9_10.d = v1_35;
                                                            v9_10.k = 12;
                                                            if (com.yunke.rpa.uni.UiObject.B(v6_17, 0, 0, v9_10, 3, 0) != v3_1) {
                                                                v7_9 = v0_20;
                                                                v8_9 = v2_6;
                                                                v6_11 = v4_10;
                                                                v2_1 = v9_10;
                                                                v4_7 = v1_35;
                                                                v2_1.a = v8_9;
                                                                v2_1.b = v7_9;
                                                                v2_1.c = v6_11;
                                                                v2_1.d = v4_7;
                                                                v2_1.k = 13;
                                                                if (kotlinx.coroutines.DelayKt.delay(2500, v2_1) != v3_1) {
                                                                    v2_1.a = v7_9;
                                                                    v2_1.b = v6_11;
                                                                    v2_1.c = v4_7;
                                                                    v2_1.d = 0;
                                                                    v2_1.k = 14;
                                                                    v1_1 = v8_9.G(v2_1);
                                                                    if (v1_1 != v3_1) {
                                                                        Object v1_37 = ((Integer) v1_1);
                                                                        com.yunke.rpa.uni.BySelector v0_26 = com.yunke.helper.script.Script.a.n();
                                                                        int v8_18 = new StringBuilder();
                                                                        v8_18.append("---搜人选人：点击后 name=");
                                                                        v8_18.append(v6_11);
                                                                        v8_18.append(" 完成计数=");
                                                                        v8_18.append(v1_37);
                                                                        com.yunke.util.j.c(v0_26, v8_18.toString());
                                                                        if ((v1_37 == null) || (!v4_7)) {
                                                                            com.yunke.rpa.uni.BySelector v0_30 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v7_9).w0(1);
                                                                            v2_1.a = 0;
                                                                            v2_1.b = 0;
                                                                            v2_1.c = 0;
                                                                            v2_1.k = 15;
                                                                            v1_1 = v0_30.l0(3000, v2_1);
                                                                            if (v1_1 != v3_1) {
                                                                                String v14_9;
                                                                                if (v1_1 == null) {
                                                                                    v14_9 = v29_1;
                                                                                } else {
                                                                                    v14_9 = 1;
                                                                                }
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_9);
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            String v14_10;
                                                                            if (v1_37.intValue() <= v4_7.intValue()) {
                                                                                v14_10 = v29_1;
                                                                            } else {
                                                                                v14_10 = 1;
                                                                            }
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_10);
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
                                                        com.yunke.rpa.uni.BySelector v0_35 = com.yunke.helper.script.Script.a.n();
                                                        Object v1_43 = new StringBuilder();
                                                        v1_43.append("---搜人选人：未命中结果行 name=");
                                                        v1_43.append(v4_10);
                                                        com.yunke.util.j.c(v0_35, v1_43.toString());
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29_1);
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.rpa.uni.BySelector v0_38 = com.yunke.helper.script.Script.a.n();
                                            Object v1_46 = new StringBuilder();
                                            v1_46.append("---搜人选人：输入未落地(超时6秒文本仍不等于搜索词) name=");
                                            v1_46.append(v6_15);
                                            com.yunke.util.j.c(v0_38, v1_46.toString());
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29_1);
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            Object v1_8 = com.yunke.helper.script.Script.a.n();
                            int v13_12 = new StringBuilder();
                            v13_12.append("---搜人选人：检测到残留搜索词[");
                            v13_12.append(v11_3);
                            v13_12.append("]，back 复位 name=");
                            v13_12.append(v6_3);
                            com.yunke.util.j.c(v1_8, v13_12.toString());
                            v13_13 = v29_1;
                            v11_6 = 1;
                            if (v11_6 >= 3) {
                                v0_3 = v4_5;
                                v4_1 = v8_2;
                                v7_3 = v10_1;
                                v14_5 = v7_7;
                                if (v13_13 != 0) {
                                    v9_5 = v14_5;
                                    v14_3 = v0_3;
                                    if (v13_13 != 0) {
                                        com.yunke.rpa.uni.BySelector v0_13 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                        v2_1.a = v7_3;
                                        v2_1.b = v14_3;
                                        v2_1.c = v9_5;
                                        v2_1.d = v6_3;
                                        v2_1.f = v4_1;
                                        v2_1.k = 5;
                                        v1_1 = v0_13.l0(3000, v2_1);
                                        if (v1_1 != v3_1) {
                                            v13_1 = v7_3;
                                            v12_5 = v14_3;
                                            Object v1_25 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                            if (v1_25 != null) {
                                                v0_2 = v6_3;
                                                v6_0 = v1_25;
                                                v1_6 = v4_1;
                                                v4_5 = v12_5;
                                                v12_3 = v9_5;
                                            } else {
                                                com.yunke.rpa.uni.BySelector v0_40 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29_1);
                                                v0_40.getClass();
                                                Object v1_49 = com.yunke.helper.script.Script.a.n();
                                                String v2_10 = new StringBuilder();
                                                v2_10.append("---搜人选人：复位后未找到搜索框 name=");
                                                v2_10.append(v6_3);
                                                com.yunke.util.j.c(v1_49, v2_10.toString());
                                                return v0_40;
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.rpa.uni.BySelector v0_42 = com.yunke.helper.script.Script.a.n();
                                        Object v1_51 = new StringBuilder();
                                        v1_51.append("---搜人选人：残留复位失败 name=");
                                        v1_51.append(v6_3);
                                        com.yunke.util.j.c(v0_42, v1_51.toString());
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29_1);
                                    }
                                } else {
                                    Object v1_21 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                    v2_1.a = v7_3;
                                    v2_1.b = v0_3;
                                    v2_1.c = v14_5;
                                    v2_1.d = v6_3;
                                    v2_1.f = v4_1;
                                    v2_1.k = 4;
                                    v1_1 = v1_21.l0(1000, v2_1);
                                    if (v1_1 != v3_1) {
                                        v13_4 = v14_5;
                                        v14_3 = v0_3;
                                        com.yunke.rpa.uni.BySelector v0_8;
                                        Object v1_22 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                        if (v1_22 == null) {
                                            v0_8 = 0;
                                        } else {
                                            com.yunke.rpa.uni.BySelector v0_7 = v1_22.Q0();
                                            if (v0_7 == null) {
                                            } else {
                                                v0_8 = v0_7.toString();
                                            }
                                        }
                                        if ((v0_8 == null) || ((!kotlin.text.StringsKt.isBlank(v0_8)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_8, "搜索")))) {
                                            com.yunke.rpa.uni.BySelector v0_10 = v29_1;
                                        } else {
                                            v0_10 = 1;
                                        }
                                        v9_5 = v13_4;
                                        v13_13 = v0_10;
                                    } else {
                                    }
                                }
                            } else {
                                Object v1_12 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                v2_1.a = v10_1;
                                v2_1.b = v4_5;
                                v2_1.c = v7_7;
                                v2_1.d = v6_3;
                                v2_1.f = v8_2;
                                v2_1.g = v13_13;
                                v2_1.h = v11_6;
                                v2_1.k = 2;
                                String v14_8 = v6_3;
                                String v26_2 = v7_7;
                                v1_1 = v1_12.l0(1000, v2_1);
                                if (v1_1 != v3_1) {
                                    v6_6 = v4_5;
                                    v4_2 = v11_6;
                                    v7_4 = v13_13;
                                    v13_6 = v14_8;
                                    v14_5 = v26_2;
                                    Object v1_13 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                    if (v1_13 != null) {
                                        Object v1_14 = v1_13.Q0();
                                        if (v1_14 != null) {
                                            Object v1_15 = v1_14.toString();
                                            if (v1_15 != null) {
                                                if ((!kotlin.text.StringsKt.isBlank(v1_15)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_15, "搜索"))) {
                                                    com.yunke.rpa.api.By.a.f();
                                                    v2_1.a = v10_1;
                                                    v2_1.b = v6_6;
                                                    v2_1.c = v14_5;
                                                    v2_1.d = v13_6;
                                                    v2_1.f = v8_2;
                                                    v2_1.g = v7_4;
                                                    v2_1.h = v4_2;
                                                    v2_1.k = 3;
                                                    if (kotlinx.coroutines.DelayKt.delay(800, v2_1) != v3_1) {
                                                        v7_7 = v14_5;
                                                        v11_6 = (v4_2 + 1);
                                                        v4_5 = v6_6;
                                                        v6_3 = v13_6;
                                                        v13_13 = v7_4;
                                                    } else {
                                                    }
                                                } else {
                                                    v0_3 = v6_6;
                                                    v4_1 = v8_2;
                                                    v7_3 = v10_1;
                                                    v6_3 = v13_6;
                                                    v13_13 = 1;
                                                }
                                            }
                                        }
                                    }
                                    v0_3 = v6_6;
                                    v4_1 = v8_2;
                                    v6_3 = v13_6;
                                    v13_13 = v7_4;
                                    v7_3 = v10_1;
                                } else {
                                }
                            }
                        }
                    } else {
                        Object v1_53 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v29_1);
                        v1_53.getClass();
                        String v2_14 = com.yunke.helper.script.Script.a.n();
                        String v3_5 = new StringBuilder();
                        v3_5.append("---搜人选人：未找到搜索框 name=");
                        v3_5.append(v6_3);
                        com.yunke.util.j.c(v2_14, v3_5.toString());
                        return v1_53;
                    }
                } else {
                }
            case 1:
                v29_1 = 0;
                boolean v4_4 = v2_1.f;
                v6_3 = ((String) v2_1.d);
                v7_7 = ((String) v2_1.c);
                int v8_6 = ((String) v2_1.b);
                v10_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v8_2 = v4_4;
                v4_5 = v8_6;
                break;
            case 2:
                v29_1 = 0;
                v4_2 = v2_1.h;
                int v6_7 = v2_1.g;
                int v7_5 = v2_1.f;
                int v8_4 = ((String) v2_1.d);
                long v10_3 = ((String) v2_1.c);
                int v11_1 = ((String) v2_1.b);
                int v13_8 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_5 = v10_3;
                v10_1 = v13_8;
                v13_6 = v8_4;
                v8_2 = v7_5;
                v7_4 = v6_7;
                v6_6 = v11_1;
                break;
            case 3:
                v29_1 = 0;
                v4_2 = v2_1.h;
                v7_4 = v2_1.g;
                v8_2 = v2_1.f;
                v13_6 = ((String) v2_1.d);
                v14_5 = ((String) v2_1.c);
                v6_6 = ((String) v2_1.b);
                v10_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v29_1 = 0;
                v4_1 = v2_1.f;
                v6_3 = ((String) v2_1.d);
                v13_4 = ((String) v2_1.c);
                v14_3 = ((String) v2_1.b);
                v7_3 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v29_1 = 0;
                v4_1 = v2_1.f;
                v6_3 = ((String) v2_1.d);
                v9_5 = ((String) v2_1.c);
                v12_5 = ((String) v2_1.b);
                v13_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v4_0 = v2_1.f;
                v6_0 = ((com.yunke.rpa.uni.UiObject) v2_1.e);
                int v9_3 = ((String) v2_1.d);
                v12_3 = ((String) v2_1.c);
                v29_1 = 0;
                String v14_1 = ((String) v2_1.b);
                v13_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v7_1 = v9_3;
                v9_1 = v14_1;
                break;
            case 7:
                v4_0 = v2_1.f;
                v6_0 = ((com.yunke.rpa.uni.UiObject) v2_1.e);
                v7_1 = ((String) v2_1.d);
                int v8_1 = ((String) v2_1.c);
                v9_1 = ((String) v2_1.b);
                v12_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v0_1 = v8_1;
                v29_1 = 0;
                break;
            case 8:
                v4_0 = v2_1.f;
                v6_15 = ((String) v2_1.d);
                v7_12 = ((String) v2_1.c);
                v8_11 = ((String) v2_1.b);
                v9_8 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29_1 = 0;
                break;
            case 9:
                v4_0 = v2_1.f;
                v6_15 = ((String) v2_1.d);
                v7_12 = ((String) v2_1.c);
                v8_11 = ((String) v2_1.b);
                v9_8 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29_1 = 0;
                break;
            case 10:
                v4_10 = ((String) v2_1.c);
                v6_16 = ((String) v2_1.b);
                int v7_21 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v8_13 = v7_21;
                v29_1 = 0;
                break;
            case 11:
                boolean v4_12 = ((com.yunke.rpa.uni.UiObject) v2_1.d);
                int v6_20 = ((String) v2_1.c);
                int v7_19 = ((String) v2_1.b);
                v8_13 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_17 = v4_12;
                v4_10 = v6_20;
                v0_20 = v7_19;
                v29_1 = 0;
                break;
            case 12:
                v4_7 = ((Integer) v2_1.d);
                v6_11 = ((String) v2_1.c);
                v7_9 = ((String) v2_1.b);
                v8_9 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29_1 = 0;
                break;
            case 13:
                v4_7 = ((Integer) v2_1.d);
                v6_11 = ((String) v2_1.c);
                v7_9 = ((String) v2_1.b);
                v8_9 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29_1 = 0;
                break;
            case 14:
                v4_7 = ((Integer) v2_1.c);
                v6_11 = ((String) v2_1.b);
                v7_9 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29_1 = 0;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v29_1 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    public final Object m(String p21, kotlin.coroutines.Continuation p22)
    {
        String v3_2;
        IllegalStateException v1_0 = p21;
        if (!(p22 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$g)) {
            v3_2 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$g(this, p22);
        } else {
            v3_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$g) p22);
            long v4_6 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$g) p22).e;
            if ((v4_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$g) p22).e = (v4_6 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v2_1;
        long v4_4;
        com.yunke.rpa.uni.UiObject v2_4;
        String v10_1;
        com.yunke.helper.newScript.wechat.WechatGroupPicker$g v7 = v3_2;
        com.yunke.rpa.uni.UiObject v2_0 = v7.c;
        String v3_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v4_3 = v7.e;
        if (v4_3 == 0) {
            kotlin.ResultKt.throwOnFailure(v2_0);
            com.yunke.rpa.uni.UiObject v2_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(p21).w0(1);
            v7.a = this;
            v7.b = p21;
            v7.e = 1;
            v2_0 = v2_10.l0(3000, v7);
            if (v2_0 != v3_3) {
                v4_4 = this;
                v2_1 = ((com.yunke.rpa.uni.UiObject) v2_0);
                if (v2_1 != null) {
                    long v4_1 = v2_1;
                    if (v4_1 == 0) {
                        com.yunke.rpa.uni.UiObject v2_3 = new StringBuilder();
                        v2_3.append("未找到");
                        v2_3.append(v1_0);
                        return v2_3.toString();
                    } else {
                        v2_4 = 0;
                        v7.a = 0;
                        v7.b = 0;
                        v7.e = 5;
                        if (com.yunke.rpa.uni.UiObject.B(v4_1, 0, 0, v7, 3, 0) == v3_3) {
                            return v3_3;
                        }
                    }
                } else {
                    v7.a = v1_0;
                    v7.b = 0;
                    v7.e = 2;
                    if (v4_4.r(v7) != v3_3) {
                        int v14 = (com.blankj.utilcode.util.g1.i() / 2);
                        double v11_1 = ((double) com.blankj.utilcode.util.g1.g());
                        v10_1 = "android.widget.TextView";
                        com.yunke.rpa.api.By.a.G0(v14, ((int) (v11_1 * 4605380978949069210)), v14, ((int) (v11_1 * 4600877379321698714)), 800);
                        v7.a = v1_0;
                        v7.e = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_3) {
                            com.yunke.rpa.uni.UiObject v2_19 = com.yunke.rpa.api.By.a.q(v10_1).n0(v1_0).w0(1);
                            v7.a = v1_0;
                            v7.e = 4;
                            v2_0 = v2_19.l0(2000, v7);
                            if (v2_0 != v3_3) {
                                v2_1 = ((com.yunke.rpa.uni.UiObject) v2_0);
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_3 == 1) {
                v1_0 = ((String) v7.b);
                v4_4 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_0);
            } else {
                if (v4_3 == 2) {
                    v1_0 = ((String) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_0);
                } else {
                    if (v4_3 == 3) {
                        v1_0 = ((String) v7.a);
                        kotlin.ResultKt.throwOnFailure(v2_0);
                        v10_1 = "android.widget.TextView";
                    } else {
                        if (v4_3 == 4) {
                            v1_0 = ((String) v7.a);
                            kotlin.ResultKt.throwOnFailure(v2_0);
                        } else {
                            if (v4_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v2_0);
                                v2_4 = 0;
                            }
                        }
                    }
                }
            }
        }
        return v2_4;
    }

    public final Object n(com.yunke.rpa.uni.UiObject p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.newScript.wechat.WechatGroupPicker$h v0_2;
        if (!(p8 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$h)) {
            v0_2 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$h(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$h) p8);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$h) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$h) p8).d = (v1_2 - -2147483648);
            }
        }
        Object v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v8_1);
                v0_2.a = p7;
                v0_2.d = 1;
                if (com.yunke.helper.ui.windows.Windows.a.e0(0, v0_2) != v1_1) {
                    v0_2.a = p7;
                    v0_2.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                        v0_2.a = 0;
                        v0_2.d = 3;
                        if (p7.z(1, 1, v0_2) != v1_1) {
                            v0_2.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                v0_2.d = 5;
                                if (com.yunke.helper.ui.windows.Windows.a.e0(1, v0_2) != v1_1) {
                                    return kotlin.Unit.INSTANCE;
                                } else {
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
                p7 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 2:
                p7 = ((com.yunke.rpa.uni.UiObject) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v8_1);
                return kotlin.Unit.INSTANCE;
            case 6:
                Object v7_2 = ((Throwable) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                throw v7_2;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public final String o(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "nickname");
        if (!kotlin.text.StringsKt.contains$default(p8, "@", 0, 2, 0)) {
            return "";
        } else {
            String v8_3 = p8.substring((kotlin.text.StringsKt.lastIndexOf$default(p8, "@", 0, 0, 6, 0) + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "this as java.lang.String).substring(startIndex)");
            return v8_3;
        }
    }

    public final Object q(kotlin.coroutines.Continuation p21)
    {
        String v1_2;
        com.yunke.helper.newScript.wechat.WechatGroupPicker v2_0;
        if (!(p21 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$j)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$j(this, p21);
        } else {
            v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$j) p21);
            com.yunke.helper.newScript.wechat.WechatGroupPicker v2_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$j) p21).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$j) p21).h = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        String v14_1;
        String v4_3;
        long v8_0;
        String v4_0;
        String v0_2;
        long v12_0;
        long v8_1;
        long v10_0;
        String v0_5 = v1_2.f;
        String v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_2 = v1_2.h;
        if (v4_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_5);
            v8_0 = System.currentTimeMillis();
            v0_2 = 0;
            v4_0 = v2_0;
            v10_0 = v8_0;
            long v12_3 = System.currentTimeMillis();
            if ((v12_3 - v8_0) < 60000) {
                v1_2.a = v4_0;
                v1_2.b = v8_0;
                v1_2.c = v10_0;
                v1_2.e = v0_2;
                v1_2.d = v12_3;
                v1_2.h = 1;
                String v14_4 = v4_0.s(v1_2);
                if (v14_4 != v3_2) {
                    v4_3 = v0_2;
                    v0_5 = v14_4;
                    v14_1 = v4_0;
                    v12_0 = v8_0;
                    v8_1 = v12_3;
                    if (!((Boolean) v0_5).booleanValue()) {
                        if ((v8_1 - v10_0) < 6000) {
                            v1_2.a = v14_1;
                            v1_2.b = v12_0;
                            v1_2.c = v10_0;
                            v1_2.e = v4_3;
                            v1_2.h = 2;
                            if (kotlinx.coroutines.DelayKt.delay(500, v1_2) != v3_2) {
                                v0_2 = v4_3;
                            } else {
                                return v3_2;
                            }
                        } else {
                            String v0_13 = com.yunke.helper.script.Script.a.n();
                            String v1_9 = new StringBuilder();
                            v1_9.append("---选人弹窗：清扫退出(静默6秒无弹窗) 共关");
                            v1_9.append(v4_3);
                            v1_9.append(" 个---");
                            com.yunke.util.j.c(v0_13, v1_9.toString());
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        v0_2 = (v4_3 + 1);
                        v10_0 = System.currentTimeMillis();
                    }
                    v8_0 = v12_0;
                    v4_0 = v14_1;
                }
            } else {
                String v1_4 = com.yunke.helper.script.Script.a.n();
                String v3_1 = new StringBuilder();
                v3_1.append("---选人弹窗：清扫退出(总保险60秒到) 共关");
                v3_1.append(v0_2);
                v3_1.append(" 个---");
                com.yunke.util.j.c(v1_4, v3_1.toString());
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v4_2 == 1) {
                v8_1 = v1_2.d;
                v4_3 = v1_2.e;
                v10_0 = v1_2.c;
                v12_0 = v1_2.b;
                v14_1 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
            } else {
                if (v4_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    String v4_4 = v1_2.e;
                    long v8_2 = v1_2.c;
                    long v10_1 = v1_2.b;
                    long v12_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v1_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v10_0 = v8_2;
                    v8_0 = v10_1;
                    v0_2 = v4_4;
                    v4_0 = v12_2;
                }
            }
        }
        return v3_2;
    }

    public final Object r(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$k)) {
            v0_3 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$k(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$k) p9);
            long v1_5 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$k) p9).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$k) p9).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupPicker$k v4 = v0_3;
        Object v9_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v4.c;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            long v1_2 = com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "ID_POP_WINDOW_OK_BUTTON");
            Object v9_3 = com.yunke.rpa.api.By.a.X(v1_2);
            v4.c = 1;
            v9_1 = v9_3.l0(800, v4);
            if (v9_1 != v0_1) {
                long v1_4 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v1_4 != 0) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 3, 0) != v0_1) {
                        v4.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object t(kotlin.coroutines.Continuation p13)
    {
        String v0_4;
        if (!(p13 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$m)) {
            v0_4 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$m(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$m) p13);
            int v1_5 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$m) p13).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$m) p13).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.WechatGroupPicker$m v4 = v0_4;
        int v1_4;
        Boolean v13_2 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v11 = 1;
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_2);
                Boolean v13_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群聊名称").w0(1);
                v4.a = this;
                v4.d = 1;
                v13_2 = v13_11.l0(1500, v4);
                if (v13_2 != v0_2) {
                    v1_4 = this;
                    if (v13_2 == null) {
                        v4.a = 0;
                        v4.d = 2;
                        if (v1_4.g(v4) != v0_2) {
                            Boolean v13_18 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群聊名称").w0(1);
                            v4.d = 3;
                            v13_2 = v13_18.l0(1500, v4);
                            if (v13_2 != v0_2) {
                                if (v13_2 == null) {
                                    Boolean v13_20 = com.yunke.rpa.api.By.a.A("信息");
                                    v4.d = 4;
                                    v13_2 = v13_20.l0(3000, v4);
                                    if (v13_2 != v0_2) {
                                        int v1_10 = ((com.yunke.rpa.uni.UiObject) v13_2);
                                        if (v1_10 == 0) {
                                            Boolean v13_1 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群聊名称").w0(1);
                                            v4.d = 7;
                                            v13_2 = v13_1.l0(3000, v4);
                                            if (v13_2 != v0_2) {
                                                if (v13_2 == null) {
                                                    v11 = 0;
                                                }
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11);
                                            } else {
                                            }
                                        } else {
                                            v4.d = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v4, 3, 0) != v0_2) {
                                                v4.d = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                }
            case 1:
                v1_4 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v4.a);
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
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public final Object v(String p7, kotlin.coroutines.Continuation p8)
    {
        String v0_4;
        if (!(p8 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$o)) {
            v0_4 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$o(this, p8);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$o) p8);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$o) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$o) p8).d = (v1_2 - -2147483648);
            }
        }
        String v8_3 = v0_4.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_4.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_3);
            Object v2_1 = com.yunke.helper.util.WechatUI.ID_SELECT_DEL_MEMBER_ROW_NAME;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "ID_SELECT_DEL_MEMBER_ROW_NAME");
            String v8_6 = com.yunke.rpa.api.By.a.X(v2_1).w0(1);
            v0_4.a = p7;
            v0_4.d = 1;
            v8_3 = this.L(v8_6, 3000, v0_4);
            if (v8_3 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p7 = ((String) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v8_3);
            }
        }
        String v8_8 = ((java.util.List) v8_3);
        Object v1_3 = 0;
        if (!v8_8.isEmpty()) {
            if (v8_8.size() != 1) {
                String v0_7 = v8_8.iterator();
                while (v0_7.hasNext()) {
                    boolean v3_10;
                    Object v2_4 = v0_7.next();
                    boolean v3_9 = ((com.yunke.rpa.uni.UiObject) v2_4).Q0();
                    if (!v3_9) {
                        v3_10 = 0;
                    } else {
                        v3_10 = v3_9.toString();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v3_10, p7)) {
                        v1_3 = v2_4;
                        break;
                    }
                }
                v1_3 = ((com.yunke.rpa.uni.UiObject) v1_3);
            } else {
                v1_3 = ((com.yunke.rpa.uni.UiObject) v8_8.get(0));
            }
        }
        Object v7_7 = com.yunke.helper.script.Script.a.n();
        String v0_8 = v8_8.size();
        Object v2_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_8, 10));
        String v8_9 = v8_8.iterator();
        while (v8_9.hasNext()) {
            v2_6.add(((com.yunke.rpa.uni.UiObject) v8_9.next()).Q0());
        }
        String v8_1;
        if (v1_3 != null) {
            String v8_10 = v1_3.l();
            boolean v3_16 = new StringBuilder();
            v3_16.append("命中bounds=");
            v3_16.append(v8_10);
            v8_1 = v3_16.toString();
        } else {
            v8_1 = "未命中";
        }
        boolean v3_1 = new StringBuilder();
        v3_1.append("---踢人单结果兜底：行数=");
        v3_1.append(v0_8);
        v3_1.append(" 文本=");
        v3_1.append(v2_6);
        v3_1.append(" 结果=");
        v3_1.append(v8_1);
        com.yunke.util.j.c(v7_7, v3_1.toString());
        return v1_3;
    }

    public final Object x(String p33, int p34, boolean p35, kotlin.coroutines.Continuation p36)
    {
        android.graphics.Rect v2_2;
        if (!(p36 instanceof com.yunke.helper.newScript.wechat.WechatGroupPicker$q)) {
            v2_2 = new com.yunke.helper.newScript.wechat.WechatGroupPicker$q(this, p36);
        } else {
            v2_2 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$q) p36);
            java.util.Iterator v3_24 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker$q) p36).t;
            if ((v3_24 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.WechatGroupPicker$q) p36).t = (v3_24 - -2147483648);
            }
        }
        java.util.Iterator v13_1 = v2_2;
        android.graphics.Rect v2_17;
        int v7_1;
        boolean v5_0;
        java.util.Iterator v15_0;
        StringBuilder v4_10;
        String v1_9;
        com.yunke.helper.newScript.wechat.WechatGroupPicker v35_2;
        int v8_16;
        boolean v27;
        java.util.Iterator v3_3;
        String v0_1;
        int v11_4;
        String v1_11;
        int v10_0;
        java.util.Iterator v3_18;
        String v0_2;
        String v29;
        java.util.Iterator v3_5;
        int v7_5;
        android.graphics.Rect v2_3;
        String v0_3;
        String v1_31;
        com.yunke.rpa.uni.UiObject v14_10;
        String v1_12;
        android.graphics.Rect v2_4;
        String v0_4;
        int v20_11;
        int v8_2;
        String v12_0;
        int v36_3;
        int v18_0;
        int v18_1;
        java.util.Iterator v3_8;
        int v8_5;
        StringBuilder v4_2;
        com.yunke.rpa.uni.UiObject v9_0;
        String v6_0;
        java.util.Iterator v13_0;
        String v0_10;
        String v21_1;
        String v6_3;
        java.util.Iterator v13_2;
        android.graphics.Rect v2_12;
        int v28;
        int v34_2;
        int v20_1;
        java.util.Iterator v3_15;
        StringBuilder v4_7;
        String v6_5;
        com.yunke.rpa.uni.UiObject v14_2;
        java.util.Iterator v26_0;
        int v34_4;
        int v20_3;
        String v30;
        String v1_25;
        int v11_0;
        String v1_62;
        String v1_8 = v13_1.r;
        com.yunke.rpa.uni.UiObject v9_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v16 = "未命中";
        switch (v13_1.t) {
            case 0:
                int v8_6;
                kotlin.ResultKt.throwOnFailure(v1_8);
                String v1_14 = this.F(p33, p34);
                if (p34 != 5) {
                    v8_6 = v1_14;
                } else {
                    v8_6 = this.I(v1_14);
                }
                com.yunke.rpa.uni.UiObject v14_3;
                if (p34 != 5) {
                    v14_3 = "";
                } else {
                    v14_3 = this.o(v1_14);
                }
                String v1_19 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v8_6).w0(1);
                v13_1.a = this;
                v13_1.b = v8_6;
                v13_1.c = v14_3;
                v13_1.m = p34;
                v13_1.q = p35;
                v13_1.t = 1;
                v4_7 = v13_1;
                v13_2 = "android.widget.TextView";
                v18_1 = 0;
                int v20_6 = v14_3;
                String v1_20 = com.yunke.helper.newScript.wechat.WechatGroupPicker.M(this, v1_19, 0, v4_7, 1, 0);
                if (v1_20 != v9_1) {
                    v0_3 = this;
                    v2_4 = p34;
                    v7_5 = v8_6;
                    v6_5 = v20_6;
                    v20_3 = v1_20;
                    v1_12 = p35;
                    v3_8 = ((java.util.List) v20_3);
                    if (v6_5.length() != 0) {
                        int v8_8 = new StringBuilder();
                        v8_8.append("@");
                        v8_8.append(v6_5);
                        int v8_9 = v8_8.toString();
                        boolean v5_5 = new StringBuilder();
                        v5_5.append("＠");
                        v5_5.append(v6_5);
                        boolean v5_8 = kotlin.collections.CollectionsKt.listOf(new String[] {v8_9, v5_5.toString()}));
                        int v8_13 = com.yunke.rpa.api.By.a.q(v13_2).r0(v7_5).w0(1);
                        v4_7.a = v0_3;
                        v4_7.b = v7_5;
                        v4_7.c = v6_5;
                        v4_7.d = v3_8;
                        v4_7.e = v5_8;
                        v4_7.m = v2_4;
                        v4_7.q = v1_12;
                        v4_7.t = 3;
                        v18_0 = v1_12;
                        v1_9 = v18_1;
                        v8_5 = " 精确行=";
                        v28 = " company=";
                        v30 = v13_2;
                        v27 = "命中bounds=";
                        v26_0 = " name=";
                        v29 = "@";
                        v13_1 = v4_7;
                        v4_2 = v9_1;
                        v9_0 = v0_3;
                        v0_2 = 0;
                        int v10_3 = com.yunke.helper.newScript.wechat.WechatGroupPicker.M(v9_0, v8_13, 0, v13_1, 1, 0);
                        if (v10_3 != v4_2) {
                            v5_0 = v3_8;
                            v3_5 = v5_8;
                            v20_1 = v10_3;
                            int v20_9 = ((java.util.List) v20_1);
                            v10_0 = new java.util.ArrayList();
                            int v11_3 = v20_9.iterator();
                            while (v11_3.hasNext()) {
                                com.yunke.rpa.uni.UiObject v14_22;
                                String v12_4 = v11_3.next();
                                com.yunke.rpa.uni.UiObject v14_21 = ((com.yunke.rpa.uni.UiObject) v12_4).Q0();
                                if (v14_21 == null) {
                                    v14_22 = "";
                                } else {
                                    v14_22 = v14_21.toString();
                                    if (v14_22 == null) {
                                    }
                                }
                                if ((v3_5 == null) || (!v3_5.isEmpty())) {
                                    java.util.Iterator v15_4 = v3_5.iterator();
                                    while (v15_4.hasNext()) {
                                        boolean v33_4 = v2_4;
                                        int v34_6 = v3_5;
                                        if (!kotlin.text.StringsKt.contains$default(v14_22, ((String) v15_4.next()), v1_9, 2, v0_2)) {
                                            v2_4 = v33_4;
                                            v3_5 = v34_6;
                                        } else {
                                            v10_0.add(v12_4);
                                        }
                                    }
                                    v33_4 = v2_4;
                                    v34_6 = v3_5;
                                }
                                v2_4 = v33_4;
                                v3_5 = v34_6;
                            }
                            int v34_3 = v3_5;
                            v11_0 = new java.util.ArrayList();
                            v15_0 = v7_5;
                            v14_2 = v13_1;
                            v12_0 = v18_0;
                            v2_3 = v20_9;
                            v7_1 = v2_4;
                            v13_0 = v6_5;
                            v6_3 = v34_3.iterator();
                            v3_3 = v34_3;
                            if (!v6_3.hasNext()) {
                                v34_4 = v8_5;
                                int v8_14 = v30;
                                String v0_6 = ((java.util.List) v11_0);
                                v6_0 = com.yunke.helper.script.Script.a.n();
                                v11_4 = v5_0.size();
                                Object v19_0 = v4_2;
                                com.yunke.helper.newScript.wechat.WechatGroupPicker v35_1 = v2_3.size();
                                v4_10 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_3, 10));
                                String v1_24 = v2_3.iterator();
                                while (v1_24.hasNext()) {
                                    int v36_5 = v1_24;
                                    v4_10.add(((com.yunke.rpa.uni.UiObject) v1_24.next()).Q0());
                                    v1_24 = v36_5;
                                }
                                int v36_2 = v0_6.size();
                                String v1_29 = com.yunke.rpa.api.By.a.q(v8_14).w0(1);
                                v14_2.a = v9_0;
                                v14_2.b = v15_0;
                                v14_2.c = v13_0;
                                v14_2.d = v5_0;
                                v14_2.e = v3_3;
                                v14_2.f = v2_3;
                                v14_2.g = v10_0;
                                v14_2.h = v0_6;
                                v14_2.i = v6_0;
                                v14_2.j = v15_0;
                                v14_2.k = v13_0;
                                v14_2.l = v4_10;
                                v14_2.q = v12_0;
                                v14_2.m = v7_1;
                                v14_2.n = v11_4;
                                v8_16 = v35_1;
                                v14_2.o = v8_16;
                                v35_2 = v0_6;
                                v14_2.p = v36_2;
                                v14_2.t = 5;
                                String v0_9 = v2_3;
                                v20_11 = v3_3;
                                String v1_30 = v9_0.L(v1_29, 500, v14_2);
                                v2_17 = v19_0;
                                if (v1_30 != v2_17) {
                                    v3_18 = v36_2;
                                    v21_1 = v0_9;
                                    v36_3 = v1_30;
                                    v0_10 = v14_2;
                                    v1_31 = v15_0;
                                    v14_10 = v13_0;
                                    Object v19_2 = ((Iterable) v36_3);
                                    int v36_4 = v5_0;
                                    boolean v5_11 = new java.util.ArrayList();
                                    Object v19_3 = v19_2.iterator();
                                    while (v19_3.hasNext()) {
                                        int v10_13;
                                        String v22_6;
                                        String v22_5 = ((com.yunke.rpa.uni.UiObject) v19_3.next()).Q0();
                                        if (v22_5 == null) {
                                            v22_6 = v10_0;
                                            v10_13 = 0;
                                        } else {
                                            v22_6 = v10_0;
                                            v10_13 = v22_5.toString();
                                        }
                                        if (v10_13 != 0) {
                                            v5_11.add(v10_13);
                                        }
                                        v10_0 = v22_6;
                                    }
                                    String v22_1 = v10_0;
                                    int v10_6 = new java.util.ArrayList();
                                    boolean v5_12 = v5_11.iterator();
                                    while (v5_12.hasNext()) {
                                        Object v19_6 = v5_12;
                                        boolean v5_39 = v19_6.next();
                                        if (!kotlin.text.StringsKt.isBlank(((String) v5_39))) {
                                            v10_6.add(v5_39);
                                        }
                                        v5_12 = v19_6;
                                    }
                                    boolean v5_14 = kotlin.collections.CollectionsKt.take(v10_6, 15);
                                    int v10_8 = new StringBuilder();
                                    Object v19_5 = v12_0;
                                    v10_8.append("---搜人匹配：公司校验 type=");
                                    v10_8.append(v7_1);
                                    v10_8.append(v26_0);
                                    v10_8.append(v1_31);
                                    v1_25 = v28;
                                    v10_8.append(v1_25);
                                    v10_8.append(v14_10);
                                    v10_8.append(v34_4);
                                    v10_8.append(v11_4);
                                    v10_8.append(" 前缀行=");
                                    v10_8.append(v8_16);
                                    v10_8.append("(文本=");
                                    v10_8.append(v4_10);
                                    v10_8.append(") 公司节点=");
                                    v10_8.append(v3_18);
                                    v10_8.append(" 副行兜底前可见文本=");
                                    v10_8.append(v5_14);
                                    com.yunke.util.j.c(v6_0, v10_8.toString());
                                    java.util.Iterator v3_21 = v36_4.iterator();
                                    while (v3_21.hasNext()) {
                                        com.yunke.rpa.uni.UiObject v14_12 = v3_21.next();
                                        StringBuilder v4_16 = ((com.yunke.rpa.uni.UiObject) v14_12).l();
                                        if ((v35_2 == null) || (!v35_2.isEmpty())) {
                                            boolean v5_16 = v35_2.iterator();
                                            while (v5_16.hasNext()) {
                                                String v6_15 = ((com.yunke.rpa.uni.UiObject) v5_16.next()).l();
                                                if ((v6_15.left >= v4_16.right) && ((v6_15.top < v4_16.bottom) && (v6_15.bottom > v4_16.top))) {
                                                }
                                            }
                                        }
                                        com.yunke.rpa.uni.UiObject v14_14 = ((com.yunke.rpa.uni.UiObject) v14_12);
                                        if (v14_14 == null) {
                                            StringBuilder v4_17 = v22_1.iterator();
                                            while (v4_17.hasNext()) {
                                                boolean v5_21;
                                                com.yunke.rpa.uni.UiObject v14_15 = v4_17.next();
                                                boolean v5_20 = ((com.yunke.rpa.uni.UiObject) v14_15).Q0();
                                                if (!v5_20) {
                                                    v5_21 = "";
                                                } else {
                                                    v5_21 = v5_20.toString();
                                                    if (!v5_21) {
                                                    }
                                                }
                                                if ((v20_11 == 0) || (!v20_11.isEmpty())) {
                                                    String v6_18 = v20_11.iterator();
                                                    while (v6_18.hasNext()) {
                                                        if (kotlin.text.StringsKt.contains$default(v5_21, ((String) v6_18.next()), 0, 2, 0)) {
                                                        }
                                                    }
                                                }
                                                com.yunke.rpa.uni.UiObject v14_16 = ((com.yunke.rpa.uni.UiObject) v14_15);
                                                if (v14_16 == null) {
                                                    if (v19_5 != null) {
                                                        StringBuilder v4_18 = v21_1.iterator();
                                                        while (v4_18.hasNext()) {
                                                            boolean v5_26;
                                                            com.yunke.rpa.uni.UiObject v14_17 = v4_18.next();
                                                            boolean v5_25 = ((com.yunke.rpa.uni.UiObject) v14_17).Q0();
                                                            if (!v5_25) {
                                                                v5_26 = "";
                                                            } else {
                                                                v5_26 = v5_25.toString();
                                                                if (!v5_26) {
                                                                }
                                                            }
                                                            boolean v5_30 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removePrefix(com.yunke.helper.newScript.wechat.WechatGroupPicker.a.E(v5_26), v15_0)).toString();
                                                            String v6_20 = v29;
                                                            if (kotlin.text.StringsKt.startsWith$default(v5_30, v6_20, 0, 2, 0)) {
                                                                boolean v5_33 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removePrefix(v5_30, v6_20)).toString();
                                                                int v7_19 = new char[2];
                                                                v7_19 = {8230, 46};
                                                                boolean v5_34 = kotlin.text.StringsKt.trimEnd(v5_33, v7_19);
                                                                if ((v5_34.length() == 0) || (kotlin.text.StringsKt.startsWith$default(v13_0, v5_34, 0, 2, 0))) {
                                                                    com.yunke.rpa.uni.UiObject v14_18 = ((com.yunke.rpa.uni.UiObject) v14_17);
                                                                    if (v14_18 != null) {
                                                                        String v0_13 = com.yunke.helper.script.Script.a.n();
                                                                        android.graphics.Rect v2_19 = v14_18.l();
                                                                        StringBuilder v4_22 = new StringBuilder();
                                                                        v4_22.append("---搜人匹配：合并形态截断容忍命中 name=");
                                                                        v4_22.append(v15_0);
                                                                        v4_22.append(v1_25);
                                                                        v4_22.append(v13_0);
                                                                        v4_22.append(" bounds=");
                                                                        v4_22.append(v2_19);
                                                                        com.yunke.util.j.c(v0_13, v4_22.toString());
                                                                        return v14_18;
                                                                    }
                                                                    v0_10.a = v15_0;
                                                                    v0_10.b = v13_0;
                                                                    v0_10.c = 0;
                                                                    v0_10.d = 0;
                                                                    v0_10.e = 0;
                                                                    v0_10.f = 0;
                                                                    v0_10.g = 0;
                                                                    v0_10.h = 0;
                                                                    v0_10.i = 0;
                                                                    v0_10.j = 0;
                                                                    v0_10.k = 0;
                                                                    v0_10.l = 0;
                                                                    v0_10.t = 6;
                                                                    v0_4 = v9_0.z(v15_0, v0_10);
                                                                    if (v0_4 != v2_17) {
                                                                        v2_12 = v13_0;
                                                                        v3_15 = v15_0;
                                                                        String v0_11 = ((com.yunke.rpa.uni.UiObject) v0_4);
                                                                        StringBuilder v4_20 = com.yunke.helper.script.Script.a.n();
                                                                        if (v0_11 != null) {
                                                                            boolean v5_36 = v0_11.l();
                                                                            String v6_22 = new StringBuilder();
                                                                            v6_22.append(v27);
                                                                            v6_22.append(v5_36);
                                                                            v16 = v6_22.toString();
                                                                        }
                                                                        boolean v5_37 = v16;
                                                                        String v6_24 = new StringBuilder();
                                                                        v6_24.append("---搜人匹配：公司校验三级全落空 name=");
                                                                        v6_24.append(v3_15);
                                                                        v6_24.append(v1_25);
                                                                        v6_24.append(v2_12);
                                                                        v6_24.append(" 副行兜底=");
                                                                        v6_24.append(v5_37);
                                                                        com.yunke.util.j.c(v4_20, v6_24.toString());
                                                                        return v0_11;
                                                                    } else {
                                                                        return v2_17;
                                                                    }
                                                                }
                                                            }
                                                            v29 = v6_20;
                                                        }
                                                        v14_17 = 0;
                                                    }
                                                } else {
                                                    String v0_15 = com.yunke.helper.script.Script.a.n();
                                                    String v1_47 = v14_16.l();
                                                    android.graphics.Rect v2_21 = new StringBuilder();
                                                    v2_21.append("---搜人匹配：合并形态命中 name=");
                                                    v2_21.append(v15_0);
                                                    v2_21.append(" bounds=");
                                                    v2_21.append(v1_47);
                                                    com.yunke.util.j.c(v0_15, v2_21.toString());
                                                    return v14_16;
                                                }
                                            }
                                            v14_15 = 0;
                                        } else {
                                            String v0_17 = com.yunke.helper.script.Script.a.n();
                                            String v1_50 = v14_14.l();
                                            android.graphics.Rect v2_23 = new StringBuilder();
                                            v2_23.append("---搜人匹配：拆分形态命中 name=");
                                            v2_23.append(v15_0);
                                            v2_23.append(" bounds=");
                                            v2_23.append(v1_50);
                                            com.yunke.util.j.c(v0_17, v2_23.toString());
                                            return v14_14;
                                        }
                                    }
                                    v14_12 = 0;
                                } else {
                                    return v2_17;
                                }
                            } else {
                                v34_2 = v8_5;
                                v8_2 = v30;
                                int v20_15 = com.yunke.rpa.api.By.a.q(v8_2).n0(((String) v6_3.next())).w0(1);
                                v14_2.a = v9_0;
                                v14_2.b = v15_0;
                                v14_2.c = v13_0;
                                v14_2.d = v5_0;
                                v14_2.e = v3_3;
                                v14_2.f = v2_3;
                                v14_2.g = v10_0;
                                v14_2.h = v11_0;
                                v14_2.i = v6_3;
                                v14_2.m = v7_1;
                                v14_2.q = v12_0;
                                v14_2.t = 4;
                                v0_1 = com.yunke.helper.newScript.wechat.WechatGroupPicker.M(com.yunke.helper.newScript.wechat.WechatGroupPicker.a, v20_15, 0, v14_2, 1, 0);
                                if (v0_1 != v4_2) {
                                    while(true) {
                                        kotlin.collections.CollectionsKt.addAll(v11_0, ((java.util.List) v0_1));
                                        v30 = v8_2;
                                        String v1 = 0;
                                        v8_5 = v34_2;
                                    }
                                } else {
                                    v2_17 = v4_2;
                                    return v2_17;
                                }
                            }
                        } else {
                        }
                    } else {
                        v1_62 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v3_8));
                        if (v1_62 != null) {
                        } else {
                            v4_7.a = v7_5;
                            v4_7.b = v3_8;
                            v4_7.c = 0;
                            v4_7.m = v2_4;
                            v4_7.t = 2;
                            v1_11 = v0_3.z(v7_5, v4_7);
                            if (v1_11 != v9_1) {
                                v1_62 = ((com.yunke.rpa.uni.UiObject) v1_11);
                            } else {
                                v2_17 = v9_1;
                                return v2_17;
                            }
                        }
                    }
                } else {
                }
            case 1:
                v20_3 = v1_8;
                v1_12 = v13_1.q;
                v2_4 = v13_1.m;
                java.util.Iterator v3_10 = ((String) v13_1.c);
                StringBuilder v4_6 = ((String) v13_1.b);
                String v6_7 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v13_1.a);
                kotlin.ResultKt.throwOnFailure(v20_3);
                v7_5 = v4_6;
                v0_3 = v6_7;
                v4_7 = v13_1;
                v18_1 = 0;
                v6_5 = v3_10;
                v13_2 = "android.widget.TextView";
                break;
            case 2:
                int v20_2 = v1_8;
                String v1_10 = v13_1.m;
                android.graphics.Rect v2_6 = ((java.util.List) v13_1.b);
                java.util.Iterator v3_7 = ((String) v13_1.a);
                kotlin.ResultKt.throwOnFailure(v20_2);
                v7_5 = v3_7;
                v3_8 = v2_6;
                v2_4 = v1_10;
                v1_11 = v20_2;
                break;
            case 3:
                v20_1 = v1_8;
                String v1_7 = v13_1.q;
                v2_4 = v13_1.m;
                v3_5 = ((java.util.List) v13_1.e);
                StringBuilder v4_4 = ((java.util.List) v13_1.d);
                v6_5 = ((String) v13_1.c);
                v7_5 = ((String) v13_1.b);
                int v8_4 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v13_1.a);
                kotlin.ResultKt.throwOnFailure(v20_1);
                v28 = " company=";
                v18_0 = v1_7;
                v30 = "android.widget.TextView";
                v26_0 = " name=";
                v27 = "命中bounds=";
                v29 = "@";
                v0_2 = 0;
                v1_9 = 0;
                v5_0 = v4_4;
                v4_2 = v9_1;
                v9_0 = v8_4;
                v8_5 = " 精确行=";
                break;
            case 4:
                int v20_0 = v1_8;
                android.graphics.Rect v2_0 = v13_1.m;
                StringBuilder v4_1 = ((java.util.Iterator) v13_1.i);
                int v7_3 = ((java.util.Collection) v13_1.h);
                int v8_1 = ((java.util.List) v13_1.g);
                com.yunke.rpa.uni.UiObject v14_1 = ((java.util.List) v13_1.f);
                String v6_2 = ((java.util.List) v13_1.e);
                java.util.Iterator v3_1 = ((java.util.List) v13_1.d);
                boolean v23_0 = v13_1.q;
                boolean v33_1 = ((String) v13_1.c);
                int v34_1 = ((String) v13_1.b);
                String v1_6 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v13_1.a);
                kotlin.ResultKt.throwOnFailure(v20_0);
                v28 = " company=";
                v26_0 = " name=";
                v27 = "命中bounds=";
                v29 = "@";
                v0_1 = v20_0;
                v12_0 = v23_0;
                v15_0 = v34_1;
                v11_0 = v7_3;
                v34_2 = " 精确行=";
                v7_1 = v2_0;
                v10_0 = v8_1;
                v2_3 = v14_1;
                v8_2 = "android.widget.TextView";
                v14_2 = v13_1;
                v13_0 = v33_1;
                v5_0 = v3_1;
                v3_3 = v6_2;
                v6_3 = v4_1;
                v4_2 = v9_1;
                v9_0 = v1_6;
                break;
            case 5:
                android.graphics.Rect v2_15 = v13_1.p;
                java.util.Iterator v3_17 = v13_1.o;
                boolean v5_9 = v13_1.n;
                String v6_11 = v13_1.m;
                int v7_6 = v13_1.q;
                v4_10 = ((java.util.List) v13_1.l);
                int v8_18 = ((String) v13_1.k);
                com.yunke.rpa.uni.UiObject v14_13 = ((String) v13_1.j);
                int v20_12 = v1_8;
                boolean v33_3 = ((String) v13_1.i);
                int v34_5 = ((java.util.List) v13_1.h);
                com.yunke.helper.newScript.wechat.WechatGroupPicker v35_3 = ((java.util.List) v13_1.g);
                v21_1 = ((java.util.List) v13_1.f);
                String v22_2 = ((java.util.List) v13_1.e);
                boolean v23_2 = ((java.util.List) v13_1.d);
                int v24_1 = ((String) v13_1.c);
                int v25_0 = ((String) v13_1.b);
                String v1_60 = ((com.yunke.helper.newScript.wechat.WechatGroupPicker) v13_1.a);
                kotlin.ResultKt.throwOnFailure(v20_12);
                v35_2 = v34_5;
                v34_4 = " 精确行=";
                v10_0 = v35_3;
                v9_0 = v1_60;
                v1_31 = v14_13;
                v14_10 = v8_18;
                v8_16 = v3_17;
                v3_18 = v2_15;
                v2_17 = v9_1;
                v28 = " company=";
                v26_0 = " name=";
                v27 = "命中bounds=";
                v0_10 = v13_1;
                v29 = "@";
                v36_3 = v20_12;
                v20_11 = v22_2;
                v13_0 = v24_1;
                v15_0 = v25_0;
                v11_4 = v5_9;
                v12_0 = v7_6;
                v5_0 = v23_2;
                v7_1 = v6_11;
                v6_0 = v33_3;
                break;
            case 6:
                v2_12 = ((String) v13_1.b);
                v3_15 = ((String) v13_1.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v0_4 = v1_8;
                v27 = "命中bounds=";
                v1_25 = " company=";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        String v0_26 = com.yunke.helper.script.Script.a.n();
        java.util.Iterator v3_26 = v3_8.size();
        if (v1_62 != null) {
            StringBuilder v4_26 = v1_62.l();
            boolean v5_42 = new StringBuilder();
            v5_42.append("命中bounds=");
            v5_42.append(v4_26);
            v16 = v5_42.toString();
        }
        StringBuilder v4_27 = v16;
        boolean v5_44 = new StringBuilder();
        v5_44.append("---搜人匹配：无公司后缀 type=");
        v5_44.append(v2_4);
        v5_44.append(" name=");
        v5_44.append(v7_5);
        v5_44.append(" 精确行=");
        v5_44.append(v3_26);
        v5_44.append(" 结果=");
        v5_44.append(v4_27);
        com.yunke.util.j.c(v0_26, v5_44.toString());
        return v1_62;
    }
}
