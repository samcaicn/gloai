package com.yunke.helper.script.growup;
public final class GrowUpSearchXhsScript {
    public static final com.yunke.helper.script.growup.GrowUpSearchXhsScript a;
    private static boolean b;
    private static com.yunke.repository.model.TiktokGrowUpTaskModel c;
    private static java.util.List d;
    private static java.util.List e;
    private static final java.util.List f;
    private static long g;
    private static long h;
    private static boolean i;
    private static long j;
    private static int k;
    private static String l;
    private static boolean m;
    public static final int n;

    static GrowUpSearchXhsScript()
    {
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.a = new com.yunke.helper.script.growup.GrowUpSearchXhsScript();
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.d = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.e = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.f = new java.util.ArrayList();
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.l = "";
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.n = 8;
        return;
    }

    private GrowUpSearchXhsScript()
    {
        return;
    }

    private final boolean A()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1000);
        com.yunke.rpa.uni.UiObject v1_1 = v0_0.q("TextView").n0("筛选").P(1500);
        if ((v0_0.q("androidx.viewpager.widget.ViewPager").P(1500) != null) && (v1_1 != null)) {
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean B()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (com.yunke.helper.script.growup.TiktokGrowUpScript.a.o("1", v1_0.getInteraction())) {
            int v1_1 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
            if (v1_1 != 0) {
                v2 = v1_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return com.yunke.helper.script.growup.XhsGrowUpScript.a.p(v2.getLikeFrequency());
        } else {
            return 0;
        }
    }

    private final boolean C(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p19)
    {
        if (!this.d()) {
            com.yunke.rpa.uni.UiObject v4_16;
            p19.setType(3);
            com.yunke.rpa.api.By v1_2 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v4_2 = v1_2.q("android.widget.Button").z("作者,").P(3000);
            if (v4_2 == null) {
                com.yunke.rpa.uni.UiObject v4_8 = v1_2.q("android.widget.Button").v("分享").P(2000);
                if (v4_8 != null) {
                    com.yunke.rpa.uni.UiObject v4_13 = com.yunke.rpa.uni.BySelector.G(v1_2.n(0, v4_8.l().top, v4_8.l().left, v4_8.l().bottom).m("TextView"), 0, 1, 0);
                    if ((v4_13 != null) && (!v4_13.isEmpty())) {
                        v4_16 = ((com.yunke.rpa.uni.UiObject) v4_13.get(0)).Q0();
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.rpa.uni.UiObject v4_17 = v4_2.F();
                if (v4_17 == null) {
                    v4_16 = "";
                } else {
                    v4_16 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.a.H(v4_17, kotlin.collections.CollectionsKt.listOf(new String[] {"作者", ","})));
                }
            }
            String v11_15 = com.yunke.helper.script.Script.a.n();
            void v12_9 = new StringBuilder();
            v12_9.append("imgDetails-name----");
            v12_9.append(v4_16);
            com.yunke.util.j.a(v11_15, v12_9.toString());
            if (!android.text.TextUtils.isEmpty(v4_16)) {
                p19.setPublisher(v4_16);
                if (!this.d()) {
                    if (!this.w()) {
                        String v11_5;
                        v1_2.P0(5000);
                        if (v1_2.q("android.widget.TextView").v("评论框").P(2000) == null) {
                            String v11_4 = v1_2.q("android.widget.Button").z("评论").w0(1).P(2000);
                            if ((v11_4 == null) || (!com.yunke.helper.script.growup.GrowUpSearchXhsScript.a.g())) {
                                v11_5 = 0;
                            } else {
                                com.yunke.rpa.uni.UiObject.u(v11_4, 0, 0, 2, 0);
                                v11_5 = 1;
                            }
                        } else {
                            v11_5 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.a.g();
                        }
                        void v5_1;
                        if (v11_5 == null) {
                            v5_1 = this;
                        } else {
                            long v14_3 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
                            if (v14_3 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                v14_3 = 0;
                            }
                            if ((v14_3.getReplyType() != 1) || (android.text.TextUtils.isEmpty(p19.getTitle()))) {
                            } else {
                                v5_1 = this.k(p19.getTitle(), String.valueOf(p19.getType()));
                            }
                        }
                        void v5_4 = v5_1.h();
                        kotlin.Unit v6_2 = v1_2.q("android.widget.Button").z("点赞").P(2000);
                        if ((v6_2 != null) && (com.yunke.helper.script.growup.GrowUpSearchXhsScript.a.B())) {
                            if ((!v6_2.isEnabled()) || (!v6_2.isClickable())) {
                                com.yunke.rpa.uni.UiObject.s0(v6_2, 0, 0, 2, 0);
                            } else {
                                com.yunke.rpa.uni.UiObject.u(v6_2, 0, 0, 2, 0);
                            }
                            p19.setLike(1);
                            com.yunke.rpa.api.By.Q0(v1_2, 0, 1, 0);
                        }
                        String v3_2 = v1_2.q("android.widget.Button").z("收藏").P(2000);
                        if ((v3_2 != null) && (com.yunke.helper.script.growup.GrowUpSearchXhsScript.a.f())) {
                            if ((!v3_2.isEnabled()) || (!v3_2.isClickable())) {
                                com.yunke.rpa.uni.UiObject.s0(v3_2, 0, 0, 2, 0);
                            } else {
                                com.yunke.rpa.uni.UiObject.u(v3_2, 0, 0, 2, 0);
                            }
                            p19.setCollection(1);
                            com.yunke.rpa.api.By.Q0(v1_2, 0, 1, 0);
                        }
                        String v3_3 = v5_4.p();
                        if ((v11_5 != null) && (!android.text.TextUtils.isEmpty(v3_3))) {
                            kotlin.Unit v6_11 = v1_2.q("android.widget.TextView").v("评论框").P(2000);
                            if (v6_11 != null) {
                                if ((!v6_11.isEnabled()) || (!v6_11.isClickable())) {
                                    com.yunke.rpa.uni.UiObject.s0(v6_11, 0, 0, 2, 0);
                                } else {
                                    com.yunke.rpa.uni.UiObject.u(v6_11, 0, 0, 2, 0);
                                }
                                kotlin.Unit v6_17;
                                v1_2.P0(1500);
                                kotlin.Unit v6_13 = v1_2.q("android.widget.EditText").P(3000);
                                if (v6_13 == null) {
                                    v6_17 = 0;
                                } else {
                                    v6_13.K0(com.yunke.helper.script.growup.GrowUpSearchXhsScript.a.p(), 0);
                                    com.yunke.rpa.api.By.Q0(v1_2, 0, 1, 0);
                                    kotlin.Unit v6_16 = v1_2.q("android.widget.TextView").n0("发送").P(2000);
                                    if (v6_16 == null) {
                                    } else {
                                        com.yunke.rpa.uni.UiObject.s0(v6_16, 0, 0, 2, 0);
                                        p19.setReply(1);
                                        p19.setReply(v3_3);
                                        com.yunke.rpa.api.By.Q0(v1_2, 0, 1, 0);
                                        v6_17 = kotlin.Unit.INSTANCE;
                                    }
                                }
                                if (v6_17 != null) {
                                    if (!v5_4.d()) {
                                        if (!v5_4.w()) {
                                            com.yunke.rpa.api.By.h(v1_2, 0, 0, 2, 0);
                                            v1_2.P0(1000);
                                            return 1;
                                        } else {
                                            return 1;
                                        }
                                    } else {
                                        return 0;
                                    }
                                }
                            }
                            kotlin.Unit v6_19 = v1_2.q("android.widget.EditText").P(3000);
                            if (v6_19 != null) {
                                void v12_1 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.a;
                                v6_19.K0(v12_1.p(), 0);
                                com.yunke.rpa.api.By.Q0(v1_2, 0, 1, 0);
                                com.yunke.rpa.uni.UiObject v4_7 = v1_2.q("android.widget.TextView").n0("发送").P(2000);
                                if (v4_7 != null) {
                                    void v12_2 = v12_1.J(0);
                                    v1_2.P0(1000);
                                    com.yunke.rpa.uni.UiObject.s0(v4_7, 0, 0, 2, 0);
                                    p19.setReply(1);
                                    p19.setReply(v3_3);
                                    v12_2.J(1);
                                    com.yunke.rpa.api.By.Q0(v1_2, 0, 1, 0);
                                }
                            }
                        }
                    } else {
                        return 1;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean D(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p17)
    {
        if (!this.d()) {
            p17.setType(2);
            com.yunke.rpa.api.By v3 = com.yunke.rpa.api.By.a;
            void v5_7 = v3.q("android.widget.TextView").p0("人看过").P(2000);
            if (v5_7 != 0) {
                void v5_12 = com.yunke.rpa.uni.BySelector.G(v3.n(int v2, v2, v5_7.l().left, (v5_7.l().bottom + v5_7.l().bottom)).m("TextView"), 0, 1, 0);
                if ((v5_12 != 0) && (!v5_12.isEmpty())) {
                    p17.setPublisher(((com.yunke.rpa.uni.UiObject) v5_12.get(0)).Q0());
                    if (!android.text.TextUtils.isEmpty(p17.getPublisher())) {
                        if (!this.d()) {
                            if (!this.w()) {
                                int v10_4;
                                v3.P0(5000);
                                if (v3.q("android.widget.EditText").P(2000) == null) {
                                    v10_4 = 0;
                                } else {
                                    v10_4 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.a.g();
                                }
                                void v13_0;
                                if (v10_4 == 0) {
                                    v13_0 = this;
                                } else {
                                    String v11_1 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
                                    if (v11_1 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                        v11_1 = 0;
                                    }
                                    if ((v11_1.getReplyType() != 1) || (android.text.TextUtils.isEmpty(p17.getTitle()))) {
                                    } else {
                                        v13_0 = this.k(p17.getTitle(), String.valueOf(p17.getType()));
                                    }
                                }
                                void v13_2 = v13_0.i();
                                if (v13_2.B()) {
                                    String v11_8 = com.yunke.helper.script.util.WechatScriptUtil.a;
                                    v11_8.r();
                                    v3.P0(100);
                                    v11_8.r();
                                    v3.P0(100);
                                    v11_8.r();
                                    p17.setLike(1);
                                    com.yunke.rpa.api.By.Q0(v3, 0, 1, 0);
                                }
                                String v6_1 = v13_2.p();
                                if ((v10_4 != 0) && (!android.text.TextUtils.isEmpty(v6_1))) {
                                    com.yunke.rpa.uni.UiObject v7_2 = v3.q("android.widget.EditText").P(3000);
                                    if (v7_2 != null) {
                                        com.yunke.rpa.uni.UiObject.s0(v7_2, 0, 0, 2, 0);
                                        v3.P0(1000);
                                        void v5_2 = v3.q("android.widget.EditText").P(3000);
                                        if (v5_2 != 0) {
                                            v5_2.K0(v6_1, 0);
                                            com.yunke.rpa.api.By.Q0(v3, 0, 1, 0);
                                            com.yunke.rpa.uni.UiObject v4_2 = v3.q("android.widget.TextView").n0("发送").P(2000);
                                            if (v4_2 != null) {
                                                void v5_6 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.a.J(0);
                                                v3.P0(1000);
                                                com.yunke.rpa.uni.UiObject.s0(v4_2, 0, 0, 2, 0);
                                                p17.setReply(1);
                                                p17.setReply(v6_1);
                                                com.yunke.rpa.api.By.Q0(v3, 0, 1, 0);
                                                v5_6.J(1);
                                            }
                                        }
                                    }
                                }
                                if (!v13_2.d()) {
                                    if (!v13_2.w()) {
                                        com.yunke.rpa.api.By.h(v3, 0, 0, 2, 0);
                                        v3.P0(1000);
                                        return 1;
                                    } else {
                                        return 1;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 1;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "video-desc----范围没找到textview");
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean E(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p18)
    {
        if (!this.d()) {
            p18.setType(1);
            com.yunke.rpa.uni.UiObject v3_26 = this.m();
            if (v3_26 != null) {
                com.yunke.rpa.api.By v4 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.uni.UiObject v3_17 = com.yunke.rpa.uni.BySelector.G(v4.n(0, v3_26.l().top, v3_26.l().left, v3_26.l().bottom).m("TextView"), 0, 1, 0);
                if ((v3_17 != null) && (!v3_17.isEmpty())) {
                    p18.setPublisher(((com.yunke.rpa.uni.UiObject) v3_17.get(0)).Q0());
                    if (!android.text.TextUtils.isEmpty(p18.getPublisher())) {
                        if (!this.d()) {
                            if (!this.w()) {
                                void v6_10;
                                v4.P0(5000);
                                if (v4.q("android.widget.EditText").P(2000) == null) {
                                    v6_10 = 0;
                                } else {
                                    v6_10 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.a.g();
                                }
                                void v11_0;
                                if (v6_10 == 0) {
                                    v11_0 = this;
                                } else {
                                    com.yunke.helper.script.util.WechatScriptUtil v9_3 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
                                    if (v9_3 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                        v9_3 = 0;
                                    }
                                    if ((v9_3.getReplyType() != 1) || (android.text.TextUtils.isEmpty(p18.getTitle()))) {
                                    } else {
                                        v11_0 = this.k(p18.getTitle(), String.valueOf(p18.getType()));
                                    }
                                }
                                boolean v16;
                                void v11_2 = v11_0.i();
                                if (!v11_2.B()) {
                                    v16 = "android.widget.EditText";
                                } else {
                                    com.yunke.helper.script.util.WechatScriptUtil v9_0;
                                    com.yunke.helper.script.util.WechatScriptUtil v9_12 = v4.q("android.widget.Button").z("点赞").P(2000);
                                    if (v9_12 == null) {
                                        v9_0 = 0;
                                    } else {
                                        if (com.yunke.helper.script.growup.GrowUpSearchXhsScript.a.B()) {
                                            if ((!v9_12.isEnabled()) || (!v9_12.isClickable())) {
                                                com.yunke.rpa.uni.UiObject.s0(v9_12, 0, 0, 2, 0);
                                            } else {
                                                com.yunke.rpa.uni.UiObject.u(v9_12, 0, 0, 2, 0);
                                            }
                                        }
                                        v9_0 = kotlin.Unit.INSTANCE;
                                    }
                                    if (v9_0 != null) {
                                        v16 = "android.widget.EditText";
                                    } else {
                                        com.yunke.helper.script.util.WechatScriptUtil v9_1 = com.yunke.helper.script.util.WechatScriptUtil.a;
                                        v9_1.r();
                                        v16 = "android.widget.EditText";
                                        v4.P0(100);
                                        v9_1.r();
                                        v4.P0(100);
                                        v9_1.r();
                                    }
                                    p18.setLike(1);
                                    com.yunke.rpa.api.By.Q0(v4, 0, 1, 0);
                                }
                                long v2_3 = v4.q("android.widget.Button").z("收藏").P(2000);
                                if ((v2_3 != 0) && (com.yunke.helper.script.growup.GrowUpSearchXhsScript.a.f())) {
                                    if ((!v2_3.isEnabled()) || (!v2_3.isClickable())) {
                                        com.yunke.rpa.uni.UiObject.s0(v2_3, 0, 0, 2, 0);
                                    } else {
                                        com.yunke.rpa.uni.UiObject.u(v2_3, 0, 0, 2, 0);
                                    }
                                    p18.setCollection(1);
                                    com.yunke.rpa.api.By.Q0(v4, 0, 1, 0);
                                }
                                long v2_4 = v11_2.p();
                                if ((v6_10 != 0) && (!android.text.TextUtils.isEmpty(v2_4))) {
                                    com.yunke.rpa.uni.UiObject v3_6 = v16;
                                    void v6_3 = v4.q(v3_6).P(3000);
                                    if (v6_3 != 0) {
                                        com.yunke.rpa.uni.UiObject.s0(v6_3, 0, 0, 2, 0);
                                        v4.P0(1000);
                                        com.yunke.rpa.uni.UiObject v3_8 = v4.q(v3_6).P(3000);
                                        if (v3_8 != null) {
                                            void v6_4 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.a;
                                            v3_8.K0(v6_4.p(), 0);
                                            com.yunke.rpa.api.By.Q0(v4, 0, 1, 0);
                                            com.yunke.rpa.uni.UiObject v3_13 = v4.q("android.widget.TextView").n0("发送").P(2000);
                                            if (v3_13 != null) {
                                                void v6_5 = v6_4.J(0);
                                                v4.P0(1000);
                                                com.yunke.rpa.uni.UiObject.s0(v3_13, 0, 0, 2, 0);
                                                p18.setReply(1);
                                                p18.setReply(v2_4);
                                                com.yunke.rpa.api.By.Q0(v4, 0, 1, 0);
                                                v6_5.J(1);
                                            }
                                        }
                                    }
                                }
                                if (!v11_2.d()) {
                                    if (!v11_2.w()) {
                                        com.yunke.rpa.api.By.h(v4, 0, 0, 2, 0);
                                        v4.P0(1000);
                                        return 1;
                                    } else {
                                        return 1;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 1;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "video-desc----范围没找到textview");
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean F()
    {
        boolean v0_0 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
        int v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        if (v0_0.isOpenPrivateMsgType()) {
            com.yunke.repository.model.TiktokGrowUpTaskModel v3 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
            if (v3 != null) {
                v1_0 = v3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return com.yunke.helper.script.growup.XhsGrowUpScript.a.p(v1_0.getMessageFrequency());
        } else {
            return 0;
        }
    }

    private final void G(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.growup.GrowUpSearchXhsScript.j) > 1000) {
            com.yunke.helper.script.growup.GrowUpSearchXhsScript.j = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final String H(String p7, java.util.List p8)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            java.util.Iterator v8_1 = p8.iterator();
            String v0_1 = p7;
            while (v8_1.hasNext()) {
                v0_1 = kotlin.text.StringsKt.replace$default(v0_1, ((String) v8_1.next()), "", 0, 4, 0);
            }
            return v0_1;
        } else {
            return "";
        }
    }

    private final void I(boolean p8)
    {
        if ((p8 != null) && (com.yunke.helper.script.growup.GrowUpSearchXhsScript.e.size() > 0)) {
            java.util.List v8_5 = com.yunke.helper.script.Script.a.n();
            int v0_0 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.e.size();
            kotlinx.coroutines.CoroutineScope v1_1 = new StringBuilder();
            v1_1.append("保存的视频信息");
            v1_1.append(v0_0);
            com.yunke.util.j.a(v8_5, v1_1.toString());
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.growup.GrowUpSearchXhsScript$a(this.q(), 0), 3, 0);
        }
        return;
    }

    private final void J(boolean p2)
    {
        com.yunke.helper.ui.windows.Windows.a.d0(p2);
        return;
    }

    public static synthetic boolean L(com.yunke.helper.script.growup.GrowUpSearchXhsScript p1, com.yunke.repository.model.TiktokGrowUpTaskModel p2, com.yunke.repository.db.table.AppInstanceModel p3, Boolean p4, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p5, long p6, int p8, Object p9)
    {
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = Boolean.FALSE;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        return p1.K(p2, p3, p4, p5, p6);
    }

    private final boolean M(String p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        int v0_2 = com.yunke.helper.script.Script.a.n();
        int v1_2 = new StringBuilder();
        v1_2.append("开始任务taskConfig=");
        v1_2.append(p6);
        com.yunke.util.j.a(v0_2, v1_2.toString());
        if (com.blankj.utilcode.util.h.R("com.xingin.xhs")) {
            if (!this.d()) {
                if (!this.w()) {
                    this.r();
                    if (p7) {
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p7.getIndex());
                        com.yunke.helper.script.growup.XhsGrowUpScript.a.n();
                    } else {
                        int v4_1 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
                        com.yunke.helper.script.util.XhsScriptUtil.a.i(v4_1);
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                        com.yunke.helper.script.growup.XhsGrowUpScript.a.n();
                    }
                    android.app.Application v3_3 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "mContext");
                    com.yunke.helper.utils.AppUtils.a.i(v3_3);
                    if (!this.d()) {
                        com.yunke.helper.script.util.WeworkScriptUtil.a.l();
                        if (!this.d()) {
                            if (com.yunke.helper.script.growup.XhsGrowUpScript.a.u()) {
                                if (!this.d()) {
                                    this.G("进入首页...");
                                    com.yunke.rpa.api.By.a.P0(2000);
                                    if (!this.d()) {
                                        if ((this.s(p7)) || (this.s(p7))) {
                                            if (!this.d()) {
                                                if (!this.w()) {
                                                    boolean v6_22 = this.u();
                                                    if (!this.d()) {
                                                        return v6_22;
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 1;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装小红书");
            return 0;
        }
    }

    static synthetic boolean N(com.yunke.helper.script.growup.GrowUpSearchXhsScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.M(p1, p2);
    }

    private final boolean O(com.yunke.repository.db.table.AppInstanceModel p8)
    {
        android.app.Application v3_0;
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        long v1_7 = v0.R0("首页").m("TextView").P(1000);
        if (v1_7 == 0) {
            v3_0 = 0;
        } else {
            v3_0 = v1_7.u0();
        }
        if ((v3_0 == null) || ((!v3_0.isClickable()) || (!v3_0.isEnabled()))) {
            if (v1_7 == 0) {
                if (!this.d()) {
                    if (p8 == null) {
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                        com.yunke.helper.script.growup.XhsGrowUpScript.a.n();
                    } else {
                        com.yunke.helper.script.growup.XhsGrowUpScript.a.n();
                        android.app.Application v3_1 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
                        com.yunke.helper.script.util.XhsScriptUtil.a.i(v3_1);
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p8.getIndex());
                        v0.P0(2000);
                    }
                    v0.P0(3000);
                } else {
                    return 0;
                }
            } else {
                com.yunke.rpa.uni.UiObject.s0(v1_7, 0, 0, 2, 0);
            }
        } else {
            com.yunke.rpa.uni.UiObject.u(v3_0, 0, 0, 2, 0);
        }
        return 1;
    }

    static synthetic boolean P(com.yunke.helper.script.growup.GrowUpSearchXhsScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.O(p1);
    }

    public static final synthetic void a(String p0)
    {
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.l = p0;
        return;
    }

    public static final synthetic void b(boolean p0)
    {
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.m = p0;
        return;
    }

    private final void c(com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p5)
    {
        p5.setEndTime(com.yunke.common.util.DateUtils.a.i());
        java.util.ArrayList v0_8 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.d.iterator();
        while (v0_8.hasNext()) {
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_0 = v0_8.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0).getKey(), p5.getKey())) {
            }
            com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v1_1 = ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel) v1_0);
            if (v1_1 == null) {
                com.yunke.helper.script.growup.GrowUpSearchXhsScript.d.add(p5);
                java.util.ArrayList v0_4 = new java.util.ArrayList();
                v0_4.add(p5);
                com.yunke.helper.script.growup.XhsGrowUpScript.a.w(v0_4);
                return;
            } else {
                com.yunke.helper.script.growup.GrowUpSearchXhsScript.d.remove(v1_1);
                com.yunke.helper.script.growup.GrowUpSearchXhsScript.d.add(p5);
                return;
            }
        }
        v1_0 = 0;
    }

    private final boolean d()
    {
        int v1_2;
        String v0_0 = com.yunke.helper.script.Script.a;
        if ((!v0_0.h()) && (v0_0.o())) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        if (v1_2 != 0) {
            int v3_0 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.k;
            if (v3_0 == 0) {
                com.yunke.helper.script.growup.GrowUpSearchXhsScript.k = (v3_0 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1_2;
    }

    private final boolean e(com.yunke.rpa.uni.UiObject p12, String p13, com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel p14)
    {
        if (!this.d()) {
            if (!this.w()) {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(p13, "相关评论")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p13, "相关搜索"))) {
                    if ((!p12.isClickable()) || (!p12.isEnabled())) {
                        com.yunke.rpa.api.By.x(com.yunke.rpa.api.By.a, p12.unwrap(), 0, 0, 4, 0);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "clickedItem---oldClicks");
                    } else {
                        com.yunke.rpa.uni.UiObject.u(p12, 0, 0, 2, 0);
                    }
                    p14.setTitle(p13);
                    String v12_6 = new StringBuilder();
                    v12_6.append("进入");
                    v12_6.append(p13);
                    this.G(v12_6.toString());
                    p14.setStartTime(com.yunke.common.util.DateUtils.a.i());
                    String v12_10 = com.yunke.rpa.api.By.a;
                    v12_10.P0(2000);
                    if (!this.d()) {
                        boolean v0_12 = v12_10.q("TextView").n0("点击领取").P(1500);
                        com.yunke.rpa.uni.UiObject vtmp21 = v12_10.q("TextView").n0("送你见面礼").P(800);
                        if ((v0_12) && (vtmp21 != null)) {
                            com.yunke.rpa.api.By.h(v12_10, 0, 0, 2, 0);
                            v12_10.P0(1000);
                        }
                        if (v12_10.R0("设备异常，请尝试关闭/卸载风险插件或重启试试").w0(1).P(2000) == null) {
                            int v13_12 = com.yunke.rpa.uni.BySelector.Q(v12_10.q("android.widget.FrameLayout").z("图片,第"), 0, 1, 0);
                            boolean v0_18 = com.yunke.helper.script.growup.XhsGrowUpScript.a;
                            boolean v2_0 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
                            if (!v2_0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                v2_0 = 0;
                            }
                            boolean v2_2 = v0_18.r("9", v2_0.getInteraction());
                            String v6_1 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
                            if (v6_1 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                v6_1 = 0;
                            }
                            boolean v0_2 = v0_18.r("10", v6_1.getInteraction());
                            if ((!v2_2) || ((!v0_2) || (v13_12 != 0))) {
                                int v13_2;
                                if (v13_12 == 0) {
                                    if ((!this.y()) || (v0_2)) {
                                        if (v2_2) {
                                            v13_2 = 0;
                                        } else {
                                            v13_2 = this.E(p14);
                                        }
                                    } else {
                                        v13_2 = this.D(p14);
                                    }
                                } else {
                                    v13_2 = this.C(p14);
                                }
                                if (v13_2 != 0) {
                                    this.c(p14);
                                }
                                if (!this.d()) {
                                    if (!this.A()) {
                                        com.yunke.rpa.api.By.h(v12_10, 0, 0, 2, 0);
                                    }
                                    v12_10.P0(1000);
                                    return v13_2;
                                } else {
                                    return 0;
                                }
                            } else {
                                com.yunke.rpa.api.By.h(v12_10, 0, 0, 2, 0);
                                v12_10.P0(1000);
                                return 0;
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "设备异常，请尝试关闭/卸载风险插件或重启试试");
                            com.yunke.helper.script.growup.GrowUpSearchXhsScript.i = 1;
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final boolean f()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (com.yunke.helper.script.growup.TiktokGrowUpScript.a.o("2", v1_0.getInteraction())) {
            int v1_1 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
            if (v1_1 != 0) {
                v2 = v1_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return com.yunke.helper.script.growup.XhsGrowUpScript.a.p(v2.getCollectFrequency());
        } else {
            return 0;
        }
    }

    private final boolean g()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        if (com.yunke.helper.script.growup.TiktokGrowUpScript.a.o("7", v1_0.getInteraction())) {
            boolean v0_2 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
            if (!v0_2) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                v0_2 = 0;
            }
            if (android.text.TextUtils.isEmpty(v0_2.getReply())) {
                boolean v0_5 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
                if (!v0_5) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                    v0_5 = 0;
                }
                if (v0_5.getReplyType() == 2) {
                    return 0;
                }
            }
            int v1_2 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
            if (v1_2 != 0) {
                v2 = v1_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return com.yunke.helper.script.growup.XhsGrowUpScript.a.p(v2.getReplyFrequency());
        } else {
            return 0;
        }
    }

    private final void h()
    {
        if (!this.w()) {
            String v0_4 = (((long) 60000) * this.o());
            this.v(v0_4);
            String v2_0 = com.yunke.helper.script.Script.a.n();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("当前视频查看");
            v3_1.append(v0_4);
            com.yunke.util.j.a(v2_0, v3_1.toString());
            return;
        } else {
            return;
        }
    }

    private final void i()
    {
        if (!this.w()) {
            String v0_4 = (((long) 60000) * this.o());
            this.x(v0_4);
            String v2_0 = com.yunke.helper.script.Script.a.n();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("当前视频查看");
            v3_1.append(v0_4);
            com.yunke.util.j.a(v2_0, v3_1.toString());
            return;
        } else {
            return;
        }
    }

    private final boolean j()
    {
        boolean v0_0 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
        int v1_0 = 0;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        if (v0_0.isOpenFollowType()) {
            com.yunke.repository.model.TiktokGrowUpTaskModel v3 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
            if (v3 != null) {
                v1_0 = v3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            }
            return com.yunke.helper.script.growup.XhsGrowUpScript.a.p(v1_0.getFollowFrequency());
        } else {
            return 0;
        }
    }

    private final void k(String p17, String p18)
    {
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.l = "";
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.m = 0;
        retrofit2.Call v0_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.script.growup.GrowUpSearchXhsScript$getCommentStr$2 v1_0 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v1_0.setAnalysisType("10");
        v1_0.setAnalysisSubType(p18);
        v1_0.setTitle(p17);
        v0_3.b(v1_0).enqueue(new com.yunke.helper.script.growup.GrowUpSearchXhsScript$getCommentStr$2());
        return;
    }

    private final boolean l(int p7)
    {
        int v0_1 = com.yunke.helper.script.Script.a.n();
        String v1_3 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
        com.yunke.repository.model.TiktokGrowUpTaskModel v2 = 0;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_3 = 0;
        }
        String v1_0 = v1_3.getLookVideoNumber();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("最多浏览数量");
        v4_1.append(v1_0);
        v4_1.append("---当前数量");
        v4_1.append(p7);
        com.yunke.util.j.a(v0_1, v4_1.toString());
        int v0_2 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
        if (v0_2 != 0) {
            v2 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        if (p7 < v2.getLookVideoNumber()) {
            return 0;
        } else {
            return 1;
        }
    }

    private final com.yunke.rpa.uni.UiObject m()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").n0("关注").P(1000);
        if (v2_2 == null) {
            v2_2 = v0_0.q("TextView").n0("已关注").P(1000);
        }
        if (v2_2 == null) {
            v2_2 = v0_0.q("TextView").n0("互相关注").P(1000);
        }
        String v1_2;
        String v0_4 = com.yunke.helper.script.Script.a.n();
        if (v2_2 != null) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("video-desc----");
        v3_1.append(v1_2);
        com.yunke.util.j.a(v0_4, v3_1.toString());
        return v2_2;
    }

    private final com.yunke.rpa.uni.UiObject n()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        int v1_6 = v0_0.q("androidx.viewpager.widget.ViewPager").P(3000);
        if (v1_6 != 0) {
            com.yunke.rpa.uni.UiObject v0_3 = v1_6.I(v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1));
            if ((v0_3 != null) && (!v0_3.isEmpty())) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), String.valueOf(v0_3.size()));
                return ((com.yunke.rpa.uni.UiObject) v0_3.get(0));
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final long o()
    {
        int v1_0 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
        int v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v1_0 = 0;
        }
        int v1_1 = v1_0.getFrequencyLeft();
        com.yunke.repository.model.TiktokGrowUpTaskModel v4 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        return ((long) kotlin.random.Random.Default.nextInt(v1_1, (v2_0.getFrequencyRight() + 1)));
    }

    private final String p()
    {
        String v0_0 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
            v0_0 = 0;
        }
        String v0_1 = v0_0.getReply();
        String v3_1 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
        if (v3_1 != null) {
            v1_0 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
        }
        if (v1_0.getReplyType() == 1) {
            v0_1 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.l;
        }
        String v1_3 = com.yunke.helper.script.Script.a.n();
        String v2_3 = new StringBuilder();
        v2_3.append("getReplyContent text=");
        v2_3.append(v0_1);
        com.yunke.util.j.a(v1_3, v2_3.toString());
        return v0_1;
    }

    private final java.util.List q()
    {
        java.util.Iterator v0_0 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.e;
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_0, 10));
        java.util.Iterator v0_1 = v0_0.iterator();
        while (v0_1.hasNext()) {
            String v2_1 = ((String) v0_1.next());
            com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel v3_1 = new com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
            v3_1.setKey(v2_1);
            v1_1.add(v3_1);
        }
        return v1_1;
    }

    private final void r()
    {
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.f.clear();
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.d.clear();
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.e.clear();
        return;
    }

    private final boolean s(com.yunke.repository.db.table.AppInstanceModel p14)
    {
        if (!this.d()) {
            if (this.O(p14)) {
                com.yunke.rpa.uni.BySelector v2_2 = com.yunke.rpa.api.By.a;
                v2_2.P0(1000);
                this.G("正在进入搜索频道，请稍等...");
                if (!p14) {
                    long v8_0 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_0, "mContext");
                    com.yunke.helper.script.util.XhsScriptUtil.a.l(v8_0);
                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                    com.yunke.helper.script.growup.XhsGrowUpScript.a.n();
                } else {
                    com.yunke.helper.script.growup.XhsGrowUpScript.a.n();
                    int v9_0 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_0, "mContext");
                    com.yunke.helper.script.util.XhsScriptUtil.a.l(v9_0);
                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p14.getIndex());
                    v2_2.P0(2000);
                }
                int v7_3;
                v2_2.P0(2000);
                boolean v14_13 = v2_2.q("EditText").r(1).P(5000);
                int v5_4 = com.yunke.helper.script.Script.a;
                int v6_2 = v5_4.n();
                if (!v14_13) {
                    v7_3 = 0;
                } else {
                    v7_3 = 1;
                }
                long v8_4 = new StringBuilder();
                v8_4.append("进入搜索页searchEditNode!=null ");
                v8_4.append(v7_3);
                v8_4.append(" ");
                com.yunke.util.j.a(v6_2, v8_4.toString());
                if (v14_13) {
                    int v6_3 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
                    if (v6_3 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                        v6_3 = 0;
                    }
                    String v10_1;
                    int v6_5 = v6_3.getIndustry();
                    com.yunke.rpa.uni.UiObject.u(v14_13, 0, 0, 2, 0);
                    v2_2.P0(1000);
                    v14_13.K0(v6_5, 0);
                    boolean v14_15 = new StringBuilder();
                    v14_15.append("开始查找“");
                    v14_15.append(v6_5);
                    v14_15.append("”相关内容，请稍等...");
                    this.G(v14_15.toString());
                    boolean v14_21 = v2_2.q("Button").n0("搜索").w0(1).P(3000);
                    int v5_5 = v5_4.n();
                    if (!v14_21) {
                        v10_1 = 0;
                    } else {
                        v10_1 = 1;
                    }
                    StringBuilder v11_1 = new StringBuilder();
                    v11_1.append("搜索页搜索点击   searchTvNode!=null ");
                    v11_1.append(v10_1);
                    v11_1.append("---");
                    v11_1.append(v6_5);
                    v11_1.append(" ");
                    com.yunke.util.j.a(v5_5, v11_1.toString());
                    if (v14_21) {
                        if (!this.d()) {
                            v2_2.P0(1000);
                            com.yunke.rpa.api.By.x(v2_2, v14_21.unwrap(), 0, 0, 4, 0);
                            v2_2.P0(3000);
                            boolean v14_3 = v2_2.q("androidx.viewpager.widget.ViewPager").P(3000);
                            if (v14_3) {
                                boolean v14_4 = v14_3.I(v2_2.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                if ((v14_4) && (!v14_4.isEmpty())) {
                                    return 1;
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean t(com.yunke.helper.script.growup.GrowUpSearchXhsScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.s(p1);
    }

    private final boolean u()
    {
        do {
            com.yunke.rpa.api.By.a.P0(1500);
            java.util.List v2_14 = 1;
            if (!this.w()) {
                if (!this.z()) {
                    if (!this.d()) {
                        if (!com.yunke.helper.script.growup.XhsGrowUpScript.a.t()) {
                            if (!this.l(com.yunke.helper.script.growup.GrowUpSearchXhsScript.e.size())) {
                                String v1_21 = this.n();
                                if (v1_21 != null) {
                                    int v4 = v1_21.p();
                                    int v5 = 0;
                                    while (v5 < v4) {
                                        if (!this.z()) {
                                            if (!this.d()) {
                                                if (!this.l(com.yunke.helper.script.growup.GrowUpSearchXhsScript.e.size())) {
                                                    if (!this.w()) {
                                                        int v16_0;
                                                        int v6_9 = v1_21.o(v5);
                                                        if (v6_9 != 0) {
                                                            if (v6_9.isVisibleToUser()) {
                                                                com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel v8_2 = new com.yunke.repository.model.TiktokGrowUpLookVideoHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8388607, 0);
                                                                v8_2.setKey("");
                                                                com.yunke.rpa.api.By v7_2 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
                                                                if (v7_2 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                                    v7_2 = 0;
                                                                }
                                                                v8_2.setBatchId(v7_2.getBatchId());
                                                                v8_2.setPlatform("xhs");
                                                                v8_2.setType(v2_14);
                                                                com.yunke.rpa.api.By v7_5 = com.yunke.rpa.api.By.a;
                                                                if (v6_9.N(v7_5.q("TextView").n0("大家都在搜")) == null) {
                                                                    com.yunke.helper.script.growup.XhsGrowUpScript v12_2 = com.yunke.helper.script.growup.XhsGrowUpScript.a;
                                                                    int v14_0 = com.yunke.helper.script.growup.GrowUpSearchXhsScript.c;
                                                                    if (v14_0 == 0) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("settingModel");
                                                                        v14_0 = 0;
                                                                    }
                                                                    com.yunke.helper.script.Script v9_1 = v12_2.r("8", v14_0.getInteraction());
                                                                    int v14_4 = v6_9.N(v7_5.q("TextView").n0("赞助"));
                                                                    v16_0 = v2_14;
                                                                    java.util.List v2_2 = v6_9.N(v7_5.q("TextView").n0("广告"));
                                                                    if ((v9_1 != null) || ((v14_4 == 0) && (v2_2 == null))) {
                                                                        java.util.List v2_4 = v6_9.I(v7_5.q("TextView"));
                                                                        com.yunke.helper.script.Script v9_2 = com.yunke.helper.script.Script.a;
                                                                        String v11_0 = v9_2.n();
                                                                        int v14_5 = v2_4.size();
                                                                        int v15_3 = new StringBuilder();
                                                                        v15_3.append("列表第");
                                                                        v15_3.append(v5);
                                                                        v15_3.append("个------");
                                                                        v15_3.append(v14_5);
                                                                        com.yunke.util.j.a(v11_0, v15_3.toString());
                                                                        if (v2_4.isEmpty()) {
                                                                            v7_5.P0(1000);
                                                                            if (v5 == (v4 - 1)) {
                                                                                if (v12_2.y(v1_21)) {
                                                                                    break;
                                                                                }
                                                                                com.yunke.util.j.a(v9_2.n(), "closed3");
                                                                                return 1;
                                                                            }
                                                                        } else {
                                                                            String v10_6 = ((com.yunke.rpa.uni.UiObject) v2_4.get(0)).Q0();
                                                                            if (kotlin.text.StringsKt.endsWith$default(v10_6, "km", 0, 2, 0)) {
                                                                                v10_6 = ((com.yunke.rpa.uni.UiObject) v2_4.get(v16_0)).Q0();
                                                                            }
                                                                            v8_2.setKey(v10_6);
                                                                            if ((!android.text.TextUtils.isEmpty(v10_6)) && (!com.yunke.helper.script.growup.GrowUpSearchXhsScript.e.contains(v8_2.getKey()))) {
                                                                                com.yunke.helper.script.growup.GrowUpSearchXhsScript.e.add(v8_2.getKey());
                                                                                this.e(v6_9, v10_6, v8_2);
                                                                            }
                                                                        }
                                                                        v16_0 = 1;
                                                                    } else {
                                                                        if (v5 == (v4 - 1)) {
                                                                            if (v12_2.y(v1_21)) {
                                                                                break;
                                                                            }
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed3");
                                                                            return v16_0;
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (v5 != (v4 - 1)) {
                                                                        v16_0 = v2_14;
                                                                    } else {
                                                                        if (com.yunke.helper.script.growup.XhsGrowUpScript.a.y(v1_21)) {
                                                                            break;
                                                                        }
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed3");
                                                                        return v2_14;
                                                                    }
                                                                }
                                                            } else {
                                                                if (v5 != (v4 - 1)) {
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                            if (v5 != (v4 - 1)) {
                                                            } else {
                                                                if (com.yunke.helper.script.growup.XhsGrowUpScript.a.y(v1_21)) {
                                                                    break;
                                                                }
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed2");
                                                                return v2_14;
                                                            }
                                                        }
                                                        v5++;
                                                        v2_14 = v16_0;
                                                    } else {
                                                        return v2_14;
                                                    }
                                                } else {
                                                    return v2_14;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return v2_14;
                                        }
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 1;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } while(com.yunke.helper.script.growup.XhsGrowUpScript.a.y(v1_21));
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed2");
        return v2_14;
    }

    private final boolean v(long p6)
    {
        int v1 = 0;
        while (((long) v1) <= p6) {
            if (!this.w()) {
                if (!this.d()) {
                    com.yunke.rpa.api.By.a.P0(10000);
                    v1 += 10000;
                    com.yunke.helper.script.growup.XhsGrowUpScript.a.x();
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 1;
    }

    private final boolean w()
    {
        int v0_2;
        if (com.yunke.helper.script.growup.GrowUpSearchXhsScript.h > (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpSearchXhsScript.g)) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if (v0_2 != 0) {
            String v1_1 = com.yunke.helper.script.Script.a.n();
            String v2_1 = (System.currentTimeMillis() - com.yunke.helper.script.growup.GrowUpSearchXhsScript.g);
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append(v2_1);
            v6_1.append("----到时间了");
            v6_1.append(com.yunke.helper.script.growup.GrowUpSearchXhsScript.h);
            com.yunke.util.j.a(v1_1, v6_1.toString());
        }
        return v0_2;
    }

    private final boolean x(long p6)
    {
        int v1 = 0;
        while (((long) v1) <= p6) {
            if (!this.w()) {
                if (!this.d()) {
                    com.yunke.rpa.api.By.a.P0(10000);
                    v1 += 10000;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 1;
    }

    private final boolean y()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1500);
        if ((v0_0.q("android.widget.TextView").p0("人看过").P(2000) == null) || (v0_0.q("android.widget.TextView").p0("赞").P(2000) == null)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean z()
    {
        return com.yunke.helper.script.growup.GrowUpSearchXhsScript.i;
    }

    public final boolean K(com.yunke.repository.model.TiktokGrowUpTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, Boolean p3, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "taskModel");
        if (p3 != 0) {
            com.yunke.helper.script.growup.GrowUpSearchXhsScript.b = p3.booleanValue();
        }
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.i = 0;
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.c = p1;
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.h = p5;
        com.yunke.helper.script.growup.GrowUpSearchXhsScript.g = System.currentTimeMillis();
        boolean v1_2 = this.M("", p2);
        if (!this.d()) {
            return v1_2;
        } else {
            return 0;
        }
    }
}
