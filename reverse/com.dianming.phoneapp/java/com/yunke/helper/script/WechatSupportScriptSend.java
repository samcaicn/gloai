package com.yunke.helper.script;
public final class WechatSupportScriptSend {
    public static final com.yunke.helper.script.WechatSupportScriptSend a = None;
    private static final String b = "AI视频号浏览";
    private static final String c = "AI朋友圈浏览";
    private static final String d = "AI好友互动";
    private static String e;
    private static String f;
    private static java.util.List g;
    private static com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity h;
    private static java.util.List i;
    private static int j;
    private static final java.util.List k;
    private static boolean l;
    private static java.util.List m;
    private static int n;
    private static int o;
    private static String p;
    private static int q;
    private static int r;
    private static final java.util.List s;
    private static int t;
    public static final int u;

    static WechatSupportScriptSend()
    {
        com.yunke.helper.script.WechatSupportScriptSend.a = new com.yunke.helper.script.WechatSupportScriptSend();
        com.yunke.helper.script.WechatSupportScriptSend.e = "";
        com.yunke.helper.script.WechatSupportScriptSend.f = "";
        com.yunke.helper.script.WechatSupportScriptSend.g = new java.util.ArrayList();
        com.yunke.helper.script.WechatSupportScriptSend.h = new com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        com.yunke.helper.script.WechatSupportScriptSend.i = new java.util.ArrayList();
        com.yunke.helper.script.WechatSupportScriptSend.k = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"进入小游戏", "立即玩", "广告"}));
        com.yunke.helper.script.WechatSupportScriptSend.l = 1;
        com.yunke.helper.script.WechatSupportScriptSend.m = new java.util.ArrayList();
        com.yunke.helper.script.WechatSupportScriptSend.n = 5;
        com.yunke.helper.script.WechatSupportScriptSend.p = "";
        com.yunke.helper.script.WechatSupportScriptSend.s = new java.util.ArrayList();
        com.yunke.helper.script.WechatSupportScriptSend.u = 8;
        return;
    }

    private WechatSupportScriptSend()
    {
        return;
    }

    private final void A()
    {
        String v0_6 = com.yunke.common.utils.b0.h("key_ai_wechat_growth_list", "");
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        String v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_6, new com.yunke.helper.script.WechatSupportScriptSend$saveListBean$list$1().getType()));
        if ((v0_2 != null) && (!v0_2.isEmpty())) {
            v2_1.addAll(v0_2);
        }
        v2_1.add(0, com.yunke.helper.script.WechatSupportScriptSend.h);
        com.yunke.common.utils.b0.s("key_ai_wechat_growth_list", com.yunke.util.GsonUtils.a.d(v2_1));
        return;
    }

    private final void B()
    {
        int v3_0;
        String v2_2;
        String v1_0 = "";
        String v2_4 = com.yunke.common.utils.b0.h("key_ai_wechat_growth_time_number", "");
        int v4_0 = 0;
        if (android.text.TextUtils.isEmpty(v2_4)) {
            v2_2 = 0;
            v3_0 = 0;
        } else {
            String v2_1 = ((com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity) new com.google.gson.Gson().fromJson(v2_4, new com.yunke.helper.script.WechatSupportScriptSend$saveTaskNumber$timeBean$1().getType()));
            if (v2_1 == null) {
            } else {
                String v1_1 = v2_1.getTodayNumber();
                v3_0 = v2_1.getAllNumber();
                v2_2 = v1_1;
                v1_0 = v2_1.getToday();
            }
        }
        String v5_5 = java.text.DateFormat.getDateInstance(3, java.util.Locale.getDefault()).format(new java.util.Date());
        if (kotlin.jvm.internal.Intrinsics.areEqual(v5_5, v1_0)) {
            v4_0 = v2_2;
        }
        int v4_1 = (v4_0 + 1);
        int v3_1 = (v3_0 + 1);
        com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity v6_4 = new com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity(0, 0, 0, 7, 0);
        v6_4.setTodayNumber(v4_1);
        v6_4.setAllNumber(v3_1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "saveToday");
        v6_4.setToday(v5_5);
        com.yunke.common.utils.b0.s("key_ai_wechat_growth_time_number", com.yunke.util.GsonUtils.a.d(v6_4));
        String v0_2 = com.yunke.helper.script.Script.a.n();
        String v1_7 = new StringBuilder();
        v1_7.append("执行数量");
        v1_7.append(v3_1);
        v1_7.append("---");
        v1_7.append(v4_1);
        v1_7.append("--");
        v1_7.append(v5_5);
        com.yunke.util.j.a(v0_2, v1_7.toString());
        return;
    }

    private final boolean C(boolean p14)
    {
        int v0 = com.blankj.utilcode.util.g1.c();
        int v1 = com.blankj.utilcode.util.g1.d();
        if (p14 == 0) {
            double v2_2 = ((double) v0);
            int v7_0 = (v1 / 2);
            com.yunke.rpa.api.By.a.G0(v7_0, ((int) (4605380978949069210 * v2_2)), v7_0, ((int) (v2_2 * 4596373779694328218)), 1300);
        } else {
            int v3 = (v1 / 2);
            com.yunke.rpa.api.By v6_1 = (v0 / 8);
            com.yunke.rpa.api.By.a.G0(v3, (v6_1 * 7), v3, v6_1, 1300);
        }
        return 1;
    }

    private final boolean D()
    {
        int v6 = ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4602678819172646912));
        int v0_3 = ((double) com.blankj.utilcode.util.g1.d());
        com.yunke.rpa.api.By.a.G0(((int) (4605380978949069210 * v0_3)), v6, ((int) (v0_3 * 4596373779694328218)), v6, 1300);
        return 1;
    }

    private final void E()
    {
        if (!this.e()) {
            com.yunke.rpa.api.By.a.G0((com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4596373779694328218)), (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210)), 1300);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动列表");
            return;
        } else {
            return;
        }
    }

    private final void F()
    {
        if (!this.e()) {
            com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 3, 0);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动列表");
            return;
        } else {
            return;
        }
    }

    private final void H(int p4, String p5)
    {
        int v0_2 = (com.yunke.helper.script.WechatSupportScriptSend.m.size() + 1);
        if ((!com.yunke.helper.script.WechatSupportScriptSend.m.contains(p5)) && (com.yunke.helper.script.WechatSupportScriptSend.q != v0_2)) {
            com.yunke.helper.utils.WindowConsoleLogUtils v5_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("浏览朋友圈(");
            v1_1.append(v0_2);
            v1_1.append("/");
            v1_1.append(p4);
            v1_1.append(")");
            v5_2.f(v1_1.toString());
            com.yunke.helper.script.WechatSupportScriptSend.q = v0_2;
        }
        return;
    }

    private final boolean I()
    {
        return 0;
    }

    private final boolean J(java.util.List p7)
    {
        com.yunke.rpa.api.By v0_0 = p7.size();
        ((com.yunke.rpa.uni.UiObject) p7.get(0)).q0();
        com.yunke.rpa.api.By.a.P0(3500);
        if (v0_0 != 1) {
            int v2_0 = 0;
            while (v2_0 < v0_0) {
                if (!this.e()) {
                    com.yunke.rpa.api.By v3_1 = com.yunke.rpa.api.By.a;
                    v3_1.P0(3000);
                    this.D();
                    if (v2_0 == (v0_0 - 1)) {
                        this.g();
                        v3_1.P0(1000);
                    }
                    v2_0++;
                } else {
                    return 0;
                }
            }
        } else {
            this.g();
        }
        com.yunke.rpa.api.By.a.P0(800);
        return 1;
    }

    private final boolean K(String p11)
    {
        int v0_3 = com.yunke.helper.script.Script.a.n();
        int v1_3 = com.yunke.helper.script.WechatSupportScriptSend.g.size();
        int v2_3 = new StringBuilder();
        v2_3.append("开始任务，个数");
        v2_3.append(v1_3);
        com.yunke.util.j.a(v0_3, v2_3.toString());
        com.yunke.helper.script.WechatSupportScriptSend.m.clear();
        com.yunke.helper.script.WechatSupportScriptSend.r = 0;
        com.yunke.helper.script.WechatSupportScriptSend.l = 1;
        int v2_1 = com.yunke.helper.script.WechatSupportScriptSend.g.size();
        com.yunke.helper.script.WechatSupportScriptSend.j = v2_1;
        int v3_0 = 0;
        boolean v4_2 = 0;
        while (v3_0 < v2_1) {
            if (!this.e()) {
                String v5_2 = this.q();
                StringBuilder v6_2 = com.yunke.helper.script.Script.a;
                String v7_1 = v6_2.n();
                String v8_1 = new StringBuilder();
                v8_1.append("任务名称");
                v8_1.append(v5_2);
                com.yunke.util.j.a(v7_1, v8_1.toString());
                String v8_3 = "";
                if (!this.L(v5_2)) {
                    if (this.e()) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual("AI好友互动", v5_2)) {
                            v8_3 = p11;
                        }
                        com.yunke.helper.script.WechatSupportScriptSend.h.setCusWxLabel(v8_3);
                        if (kotlin.jvm.internal.Intrinsics.areEqual("AI好友互动", v5_2)) {
                            com.yunke.helper.script.WechatSupportScriptSend.h.setLookNumber(0);
                        }
                        com.yunke.helper.script.WechatSupportScriptSend.h.setEndTime(System.currentTimeMillis());
                        this.A();
                        boolean v4_7 = v6_2.n();
                        StringBuilder v6_4 = new StringBuilder();
                        v6_4.append("任务中断");
                        v6_4.append(1);
                        v6_4.append(v5_2);
                        com.yunke.util.j.a(v4_7, v6_4.toString());
                        this.a();
                        if (!this.e()) {
                            v4_2 = 1;
                        } else {
                            return 0;
                        }
                    }
                } else {
                    if (kotlin.jvm.internal.Intrinsics.areEqual("AI好友互动", v5_2)) {
                        v8_3 = p11;
                    }
                    com.yunke.helper.script.WechatSupportScriptSend.h.setCusWxLabel(v8_3);
                    if (kotlin.jvm.internal.Intrinsics.areEqual("AI好友互动", v5_2)) {
                        com.yunke.helper.script.WechatSupportScriptSend.h.setLookNumber(0);
                    }
                    com.yunke.helper.script.WechatSupportScriptSend.h.setEndTime(System.currentTimeMillis());
                    this.A();
                    boolean v4_0 = v6_2.n();
                    StringBuilder v6_1 = new StringBuilder();
                    v6_1.append("任务结果");
                    v6_1.append(1);
                    v6_1.append(v5_2);
                    com.yunke.util.j.a(v4_0, v6_1.toString());
                    this.a();
                    if (!this.e()) {
                    } else {
                        return 0;
                    }
                }
                v3_0++;
            } else {
                return 0;
            }
        }
        return v4_2;
    }

    private final boolean L(String p10)
    {
        this.f();
        if (this.y()) {
            if (!this.e()) {
                if (this.h()) {
                    if (!this.e()) {
                        int v0_2 = com.yunke.helper.script.Script.a.n();
                        int v2_1 = new StringBuilder();
                        v2_1.append("进行");
                        v2_1.append(p10);
                        v2_1.append("---任务");
                        com.yunke.util.j.a(v0_2, v2_1.toString());
                        com.yunke.helper.script.WechatSupportScriptSend.h.setStartTime(System.currentTimeMillis());
                        com.yunke.helper.script.WechatSupportScriptSend.h.setLookTypeName(p10);
                        if (!kotlin.jvm.internal.Intrinsics.areEqual("AI视频号浏览", p10)) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual("AI朋友圈浏览", p10)) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p10);
                                if (com.yunke.helper.script.MassTextingScript.R0(com.yunke.helper.script.MassTextingScript.a, com.yunke.helper.script.WechatSupportScriptSend.f, 0, 0, 4, 0)) {
                                    com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity v10_4;
                                    if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.z0.e())) {
                                        v10_4 = "";
                                    } else {
                                        v10_4 = com.yunke.helper.task.data.z0.e();
                                    }
                                    String v3_3 = v10_4;
                                    if (!android.text.TextUtils.isEmpty(v3_3)) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "sendNumber");
                                        com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity v10_7 = kotlin.text.StringsKt.replace$default(v3_3, "分组发消息完毕。", "", 0, 4, 0);
                                        com.yunke.helper.script.WechatSupportScriptSend.e = v10_7;
                                        com.yunke.helper.script.WechatSupportScriptSend.h.setFriendMsg(v10_7);
                                        com.yunke.helper.script.WechatSupportScriptSend.h.setFriendNumber(com.yunke.helper.task.data.z0.g());
                                    }
                                    return 1;
                                }
                            } else {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p10);
                                if (this.M()) {
                                    return 1;
                                }
                            }
                        } else {
                            if (this.P()) {
                                return 1;
                            }
                        }
                        return 0;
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

    private final boolean M()
    {
        com.yunke.rpa.api.By v0_0 = com.yunke.rpa.api.By.a;
        String v1_15 = v0_0.q("TextView").n0("朋友圈").P(100);
        int v2_0 = 0;
        if (v1_15 != null) {
            v1_15.q0();
            v0_0.P0(3000);
            if (com.yunke.rpa.uni.BySelector.Q(v0_0.q("androidx.recyclerview.widget.RecyclerView"), 0, 1, 0) != null) {
                com.yunke.helper.script.WechatSupportScriptSend.n = 0;
                if (com.yunke.helper.script.WechatSupportScriptSend.l) {
                    com.yunke.rpa.api.By v0_4 = 0;
                    while (!this.e()) {
                        if (this.r()) {
                            v0_4 = 1;
                        }
                        com.yunke.helper.script.WechatSupportScriptSend.l = 0;
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "顶部头像获取循环中");
                        if (v0_4 != null) {
                            this.E();
                            com.yunke.rpa.api.By.a.P0(2000);
                        }
                    }
                    return 0;
                }
                com.yunke.rpa.api.By v0_6 = this.n();
                com.yunke.helper.script.WechatSupportScriptSend.o = 0;
                com.yunke.rpa.api.By v0_7 = this.N(v0_6);
                if (!this.e()) {
                    String v1_10 = com.yunke.helper.script.Script.a.n();
                    long v3_5 = new StringBuilder();
                    v3_5.append("朋友圈任务状态");
                    v3_5.append(v0_7);
                    com.yunke.util.j.a(v1_10, v3_5.toString());
                    if (!com.yunke.helper.script.WechatSupportScriptSend.m.isEmpty()) {
                        v2_0 = com.yunke.helper.script.WechatSupportScriptSend.m.size();
                    }
                    com.yunke.helper.script.WechatSupportScriptSend.h.setLookNumber(v2_0);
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
    }

    private final boolean N(int p34)
    {
        void v0_0 = this;
        long v6_1 = 0;
        if (!this.e()) {
            String v1_4 = com.yunke.rpa.api.By.a;
            v1_4.P0(2000);
            String v2_41 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v2_41.n(), "朋友圈任务开始");
            StringBuilder v9_2 = 0;
            int v11_3 = 1;
            com.yunke.rpa.uni.BySelector v12_6 = 0;
            String v4_14 = com.yunke.rpa.uni.BySelector.Q(v1_4.q("androidx.recyclerview.widget.RecyclerView"), 0, 1, 0);
            if (v4_14 != null) {
                com.yunke.util.j.a(v2_41.n(), "朋友圈任务开始1");
                String v2_1 = v4_14.p();
                String v1_3 = 0;
                while (v1_3 < v2_1) {
                    if (!v0_0.e()) {
                        long v14_0;
                        int v16;
                        int v3_4;
                        com.yunke.rpa.uni.UiObject v17_0;
                        int v8_6;
                        long v7_25;
                        int v3_3 = com.yunke.helper.script.Script.a;
                        com.yunke.rpa.api.By v5_12 = v3_3.n();
                        int v13_8 = new StringBuilder();
                        v13_8.append(v1_3);
                        v13_8.append("---开始循环");
                        com.yunke.util.j.a(v5_12, v13_8.toString());
                        com.yunke.rpa.api.By v5_23 = v4_14.o(v1_3);
                        if (v5_23 != null) {
                            if (v5_23.R0()) {
                                int v13_16 = v3_3.n();
                                long v14_5 = new StringBuilder();
                                v14_5.append(v1_3);
                                v14_5.append("---显示完整");
                                com.yunke.util.j.a(v13_16, v14_5.toString());
                                if (!v0_0.l(v5_23)) {
                                    v3_4 = v1_3;
                                    int v13_24 = v5_23.I(com.yunke.rpa.api.By.a.q("TextView"));
                                    int v15_15 = new java.util.ArrayList();
                                    v16 = v6_1;
                                    long v6_16 = v13_24.size();
                                    StringBuilder v9_7 = v16;
                                    String v10_8 = "";
                                    while (v9_7 < v6_16) {
                                        int v20_4 = String.valueOf(((com.yunke.rpa.uni.UiObject) v13_24.get(v9_7)).getText());
                                        if (v9_7 != null) {
                                            com.yunke.rpa.uni.BySelector v12_16;
                                            if (!android.text.TextUtils.isEmpty(v20_4)) {
                                                v12_16 = v20_4;
                                            } else {
                                                v12_16 = "";
                                            }
                                            v15_15.add(v12_16);
                                        } else {
                                            v10_8 = v20_4;
                                        }
                                        v9_7++;
                                    }
                                    long v6_18 = new java.util.ArrayList();
                                    StringBuilder v9_8 = v15_15.iterator();
                                    while (v9_8.hasNext()) {
                                        com.yunke.rpa.uni.BySelector v12_15 = v9_8.next();
                                        if (((String) v12_15).length() > 0) {
                                            v6_18.add(v12_15);
                                        }
                                    }
                                    StringBuilder v9_0;
                                    long v6_19 = v6_18.iterator();
                                    if (v6_19.hasNext()) {
                                        v9_0 = v6_19.next();
                                        if (v6_19.hasNext()) {
                                            com.yunke.rpa.uni.BySelector v12_0 = ((String) v9_0).length();
                                            do {
                                                int v13_0 = v6_19.next();
                                                int v15_2 = ((String) v13_0).length();
                                                if (v12_0 > v15_2) {
                                                    v9_0 = v13_0;
                                                    v12_0 = v15_2;
                                                }
                                            } while(v6_19.hasNext());
                                        }
                                    } else {
                                        v9_0 = 0;
                                    }
                                    boolean v25_0;
                                    StringBuilder v9_1 = ((String) v9_0);
                                    long v6_0 = com.yunke.rpa.api.By.a;
                                    int v13_5 = v5_23.I(v6_0.q("android.view.View").w("图片第").w0(v11_3));
                                    long v7_3 = v5_23.N(v6_0.q("TextView").o0("视频号 · ").w0(v11_3));
                                    v17_0 = v4_14;
                                    String v4_4 = v5_23.N(v6_0.q("android.widget.RelativeLayout").w("的视频").w0(v11_3));
                                    int v15_6 = "视频";
                                    int v8_4 = v5_23.N(v6_0.q("android.widget.RelativeLayout").v("视频").w0(v11_3));
                                    long v22_0 = v4_4;
                                    com.yunke.rpa.uni.UiObject v23 = v5_23.N(v6_0.q("android.widget.ImageView").V("com.tencent.mm:id/hbz").w0(1));
                                    com.yunke.rpa.uni.BySelector v12_5 = v5_23.N(v6_0.q("android.view.View").v("图片").w0(1));
                                    String v4_13 = v5_23.N(v6_0.q("TextView").V("com.tencent.mm:id/odj").w0(1));
                                    int v11_6 = v13_5.isEmpty();
                                    if (v8_4 == 0) {
                                        v25_0 = v16;
                                    } else {
                                        v25_0 = 1;
                                    }
                                    int v26;
                                    if (v23 == null) {
                                        v26 = v16;
                                    } else {
                                        v26 = 1;
                                    }
                                    if ((v22_0 == 0) || (v7_3 == 0)) {
                                        int v27 = v16;
                                    } else {
                                        v27 = 1;
                                    }
                                    String v4_18;
                                    com.yunke.rpa.uni.UiObject v28 = v4_13;
                                    int v29_0 = v7_3;
                                    String v4_17 = v5_23.N(v6_0.q("TextView").V("com.tencent.mm:id/cut"));
                                    if (v4_17 == null) {
                                        v4_18 = 0;
                                    } else {
                                        v4_18 = v4_17.getText();
                                    }
                                    String v4_19 = String.valueOf(v4_18);
                                    if (v11_6 != 0) {
                                        if ((!v25_0) && (v26 == 0)) {
                                            if (v27 == 0) {
                                                if ((v12_5 != null) && (v28 != null)) {
                                                    v15_6 = "链接";
                                                }
                                            } else {
                                                v15_6 = "视频号";
                                            }
                                        }
                                    } else {
                                        v15_6 = "图片";
                                    }
                                    String v4_20;
                                    if (!android.text.TextUtils.isEmpty(v4_19)) {
                                        com.yunke.rpa.api.By v5_2 = new StringBuilder();
                                        v5_2.append(v10_8);
                                        v5_2.append(v4_19);
                                        v5_2.append(v15_6);
                                        v4_20 = v5_2.toString();
                                    } else {
                                        String v4_22 = new StringBuilder();
                                        v4_22.append(v10_8);
                                        v4_22.append(v15_6);
                                        v4_22.append(v9_1);
                                        v4_20 = v4_22.toString();
                                    }
                                    com.yunke.rpa.api.By v5_4;
                                    com.yunke.rpa.api.By v5_3 = v0_0.u(v4_20);
                                    long v7_5 = com.yunke.helper.script.Script.a;
                                    StringBuilder v9_3 = v7_5.n();
                                    int v15_7 = v13_5.size();
                                    boolean v24_1 = v5_3;
                                    if (v22_0 != 0) {
                                        v5_4 = v16;
                                    } else {
                                        v5_4 = 1;
                                    }
                                    long v7_6;
                                    int v29_1;
                                    if (v29_0 != 0) {
                                        v29_1 = v7_5;
                                        v7_6 = v16;
                                    } else {
                                        v29_1 = v7_5;
                                        v7_6 = 1;
                                    }
                                    int v8_5;
                                    com.yunke.rpa.uni.UiObject v30 = v8_4;
                                    if (v12_5 != null) {
                                        v8_5 = v16;
                                    } else {
                                        v8_5 = 1;
                                    }
                                    int v11_10;
                                    boolean v25_1;
                                    boolean v31 = v11_6;
                                    int v11_8 = new StringBuilder();
                                    int v32 = v12_5;
                                    v11_8.append("size");
                                    v11_8.append(v2_1);
                                    v11_8.append("----image");
                                    v11_8.append(v15_7);
                                    v11_8.append("-----index");
                                    v11_8.append(v3_4);
                                    v11_8.append("---videoBaseView==");
                                    v11_8.append(v5_4);
                                    v11_8.append("----video");
                                    v11_8.append(v7_6);
                                    v11_8.append("---other");
                                    v11_8.append(v8_5);
                                    com.yunke.util.j.a(v9_3, v11_8.toString());
                                    if ((!v24_1) || (v31)) {
                                        if ((!v24_1) || ((!v25_0) && (v26 == 0))) {
                                            if ((!v24_1) || (v27 == 0)) {
                                                v25_1 = v2_1;
                                                if ((!v24_1) || ((v28 == null) || (v32 == 0))) {
                                                    v8_6 = 0;
                                                    v14_0 = 0;
                                                    if ((!v24_1) || (v32 == 0)) {
                                                        v11_10 = v16;
                                                        com.yunke.rpa.api.By.a.P0(1000);
                                                        if (v11_10 != 0) {
                                                            v0_0 = v0_0.b(v4_20, p34);
                                                        }
                                                        if (!this.t(p34)) {
                                                            String v2_36 = com.yunke.helper.script.Script.a;
                                                            com.yunke.rpa.api.By v5_33 = v2_36.n();
                                                            long v6_10 = new StringBuilder();
                                                            v6_10.append("next");
                                                            v6_10.append(v3_4);
                                                            v6_10.append("---");
                                                            v7_25 = v25_1;
                                                            v6_10.append(v7_25);
                                                            v6_10.append("--");
                                                            v6_10.append(v4_20);
                                                            com.yunke.util.j.a(v5_33, v6_10.toString());
                                                            if (!v0_0.e()) {
                                                                if (v3_4 != (v7_25 - 1)) {
                                                                    String v2_37 = v2_36.n();
                                                                    String v4_24 = new StringBuilder();
                                                                    v4_24.append("不是底部最后一个");
                                                                    v4_24.append(v3_4);
                                                                    v4_24.append("---");
                                                                    v4_24.append(v7_25);
                                                                    com.yunke.util.j.a(v2_37, v4_24.toString());
                                                                    v1_3 = (v3_4 + 1);
                                                                    v2_1 = v7_25;
                                                                    v12_6 = v8_6;
                                                                    v9_2 = v14_0;
                                                                    v6_1 = v16;
                                                                    v4_14 = v17_0;
                                                                    v11_3 = 1;
                                                                } else {
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.WechatSupportScriptSend.p, v4_20)) {
                                                                        com.yunke.rpa.api.By v5_39 = v2_36.n();
                                                                        StringBuilder v9_6 = new StringBuilder();
                                                                        v9_6.append("底部最后一个，进行滑动");
                                                                        v9_6.append(com.yunke.helper.script.WechatSupportScriptSend.p);
                                                                        v9_6.append("----");
                                                                        v9_6.append(v4_20);
                                                                        com.yunke.util.j.a(v5_39, v9_6.toString());
                                                                        v0_0.w();
                                                                        com.yunke.util.j.a(v2_36.n(), "底部最后一个，进行滑动完成");
                                                                        com.yunke.helper.script.WechatSupportScriptSend.p = v4_20;
                                                                        com.yunke.util.j.a(v2_36.n(), "endType1");
                                                                        this.N(p34);
                                                                    }
                                                                }
                                                            } else {
                                                                return v16;
                                                            }
                                                        } else {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "最大，退出");
                                                        }
                                                        int v20_0 = 1;
                                                        return v20_0;
                                                    } else {
                                                        void v0_1 = v0_0.H(p34, v4_20);
                                                        if ((!v32.isClickable()) || (!v32.isFocusable())) {
                                                            v32.q0();
                                                            com.yunke.util.j.a(v29_1.n(), "点击进入other2");
                                                        } else {
                                                            v32.s();
                                                        }
                                                        v0_0 = v0_1.i(v10_8, v3_4, v4_20);
                                                    }
                                                } else {
                                                    v0_0 = v0_0.H(p34, v4_20);
                                                    String v2_5 = v32.u0();
                                                    if ((v2_5 == null) || ((!v2_5.isClickable()) || (!v2_5.isFocusable()))) {
                                                        if ((!v32.isClickable()) || (!v32.isFocusable())) {
                                                            v32.q0();
                                                            com.yunke.util.j.a(v29_1.n(), "点击进入进入链接2");
                                                        } else {
                                                            v32.s();
                                                        }
                                                    } else {
                                                        v2_5.s();
                                                        com.yunke.util.j.a(v29_1.n(), "点击进入链接");
                                                    }
                                                    String v2_11 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                    long v7_12 = new StringBuilder();
                                                    v7_12.append("查看");
                                                    v7_12.append(v10_8);
                                                    v7_12.append("的链接内容");
                                                    v2_11.f(v7_12.toString());
                                                    v6_0.P0(2000);
                                                    com.yunke.rpa.api.By v5_15 = com.yunke.rpa.uni.BySelector.Q(v6_0.q("android.widget.Button").n0("允许"), 0, 1, 0);
                                                    String v2_15 = com.yunke.rpa.uni.BySelector.Q(v6_0.q("android.widget.Button").n0("取消"), 0, 1, 0);
                                                    if ((v5_15 != null) && (v2_15 != null)) {
                                                        v5_15.q0();
                                                        v6_0.P0(3000);
                                                    }
                                                    String v2_16 = v16;
                                                    while (!v0_0.e()) {
                                                        v2_16++;
                                                        v0_0 = v0_0.F();
                                                        com.yunke.rpa.api.By v5_17 = com.yunke.rpa.api.By.a;
                                                        v5_17.P0(1500);
                                                        if (v2_16 >= 5) {
                                                            v5_17.P0(1000);
                                                            v8_6 = 0;
                                                            v14_0 = 0;
                                                            String v2_19 = com.yunke.rpa.uni.BySelector.Q(v5_17.q("ImageView").v("返回"), 0, 1, 0);
                                                            if (v2_19 == null) {
                                                                v5_17.r0(75, 150);
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "模拟点击");
                                                            } else {
                                                                v2_19.q0();
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "按钮关闭");
                                                            }
                                                            v5_17.P0(1500);
                                                        }
                                                    }
                                                    return v16;
                                                }
                                                v11_10 = 1;
                                            } else {
                                                v0_0 = v0_0.H(p34, v4_20);
                                                int v13_11 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                int v15_10 = new StringBuilder();
                                                v15_10.append("查看");
                                                v15_10.append(v10_8);
                                                v15_10.append("的视频号内容");
                                                v13_11.f(v15_10.toString());
                                                if (v22_0 != 0) {
                                                    v22_0.s();
                                                }
                                                v6_0.P0(2000);
                                                com.yunke.rpa.api.By v5_22 = com.yunke.rpa.uni.BySelector.Q(v6_0.q("TextView").o0("关注"), 0, 1, 0);
                                                v25_1 = v2_1;
                                                String v2_27 = com.yunke.rpa.uni.BySelector.Q(v6_0.q("android.widget.FrameLayout").v("浮窗"), 0, 1, 0);
                                                int v11_12 = com.yunke.rpa.uni.BySelector.Q(v6_0.q("ImageView").v("返回"), 0, 1, 0);
                                                if ((v5_22 != null) || (v2_27 != null)) {
                                                    v6_0.P0((((long) v0_0.o()) * 1000));
                                                }
                                                if (!v0_0.e()) {
                                                    String v2_30 = v29_1.n();
                                                    long v7_22 = new StringBuilder();
                                                    v7_22.append("hasView");
                                                    v7_22.append(v5_22);
                                                    com.yunke.util.j.a(v2_30, v7_22.toString());
                                                    if ((v11_12 == 0) || ((v11_12.isClickable() != 1) || (!v11_12.isFocusable()))) {
                                                        if (v11_12 != 0) {
                                                            v11_12.q0();
                                                        }
                                                    } else {
                                                        v11_12.s();
                                                    }
                                                    v6_0.P0(1000);
                                                    String v2_33 = v29_1.n();
                                                    com.yunke.rpa.api.By v5_26 = new StringBuilder();
                                                    v5_26.append(v3_4);
                                                    v5_26.append("---");
                                                    v5_26.append(v10_8);
                                                    v5_26.append("---进入视频号");
                                                    com.yunke.util.j.a(v2_33, v5_26.toString());
                                                    v8_6 = 0;
                                                    v11_10 = 1;
                                                    v14_0 = 0;
                                                } else {
                                                    return v16;
                                                }
                                            }
                                        } else {
                                            void v0_2 = v0_0.H(p34, v4_20);
                                            if (v30 == null) {
                                                if (v23 != null) {
                                                    v23.q0();
                                                }
                                            } else {
                                                v30.q0();
                                            }
                                            v0_0 = v0_2.i(v10_8, v3_4, v4_20);
                                            v25_1 = v2_1;
                                            v8_6 = 0;
                                            v14_0 = 0;
                                        }
                                    } else {
                                        v0_0 = v0_0.H(p34, v4_20);
                                        long v6_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                        int v11_13 = v13_5.size();
                                        com.yunke.rpa.uni.BySelector v12_14 = new StringBuilder();
                                        v12_14.append("查看");
                                        v12_14.append(v10_8);
                                        v12_14.append("的图片内容(共");
                                        v12_14.append(v11_13);
                                        v12_14.append("张)");
                                        v6_5.f(v12_14.toString());
                                        v0_0.J(v13_5);
                                        com.yunke.rpa.api.By v5_31 = v29_1.n();
                                        long v6_7 = new StringBuilder();
                                        v6_7.append(v3_4);
                                        v6_7.append("---");
                                        v6_7.append(v10_8);
                                        v6_7.append("---进入图片");
                                        com.yunke.util.j.a(v5_31, v6_7.toString());
                                        v25_1 = v2_1;
                                    }
                                } else {
                                    com.yunke.util.j.a(v3_3.n(), "广告显示");
                                    v0_0.j(v1_3, v2_1, "", v4_14, p34);
                                    v3_4 = v1_3;
                                    v7_25 = v2_1;
                                    v17_0 = v4_14;
                                    v16 = v6_1;
                                    v14_0 = v9_2;
                                    v8_6 = v12_6;
                                }
                            } else {
                                if (v1_3 == (v2_1 - 1)) {
                                    v0_0.w();
                                    this.N(p34);
                                }
                                int v3_7 = v3_3.n();
                                com.yunke.rpa.api.By v5_45 = new StringBuilder();
                                v5_45.append(v1_3);
                                v5_45.append("---未显示完整");
                                com.yunke.util.j.a(v3_7, v5_45.toString());
                                v3_4 = v1_3;
                                v7_25 = v2_1;
                                v17_0 = v4_14;
                                v16 = v6_1;
                                v14_0 = v9_2;
                                v8_6 = v12_6;
                            }
                        } else {
                            if (v1_3 != (v2_1 - 1)) {
                            } else {
                                v0_0.w();
                                this.N(p34);
                            }
                        }
                    } else {
                        return v6_1;
                    }
                    return v20_0;
                }
                v20_0 = v11_3;
                return v20_0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean P()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.api.By v2_20 = v0_0.q("TextView").n0("视频号").P(100);
        if (v2_20 != null) {
            v2_20.q0();
            v0_0.P0(5000);
            int v1_3 = v0_0.q("TextView").o0("青少年模式").P(1000);
            com.yunke.rpa.api.By v2_11 = v0_0.q("Button").o0("我知道了").P(1000);
            if ((v1_3 != 0) && (v2_11 != null)) {
                v2_11.q0();
            }
            int v1_4;
            long v6_7 = com.yunke.helper.script.Script.a;
            String v7_2 = v6_7.n();
            if (v1_3 != 0) {
                v1_4 = 0;
            } else {
                v1_4 = 1;
            }
            com.yunke.rpa.api.By v2_12;
            if (v2_11 != null) {
                v2_12 = 0;
            } else {
                v2_12 = 1;
            }
            String v9_1 = new StringBuilder();
            v9_1.append("青少年模式----");
            v9_1.append(v1_4);
            v9_1.append("---");
            v9_1.append(v2_12);
            com.yunke.util.j.a(v7_2, v9_1.toString());
            com.yunke.helper.script.WechatSupportScriptSend.r = (com.yunke.helper.script.WechatSupportScriptSend.r + 1);
            int v1_9 = this.n();
            com.yunke.helper.script.WechatSupportScriptSend.h.setLookNumber(v1_9);
            com.yunke.rpa.api.By v2_16 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            String v7_4 = new StringBuilder();
            v7_4.append("浏览视频号(1/");
            v7_4.append(v1_9);
            v7_4.append(")");
            v2_16.f(v7_4.toString());
            long v10_2 = (((long) (this.o() - 5)) * 1000);
            com.yunke.rpa.api.By v2_19 = this.s();
            long v6_8 = v6_7.n();
            String v7_7 = new StringBuilder();
            v7_7.append("视频号列表Name");
            v7_7.append(v2_19);
            com.yunke.util.j.a(v6_8, v7_7.toString());
            if (!this.e()) {
                v0_0.P0(v10_2);
                int v0_1 = 1;
                while (v0_1 < v1_9) {
                    if (!this.e()) {
                        com.yunke.helper.script.WechatSupportScriptSend.r = (com.yunke.helper.script.WechatSupportScriptSend.r + 1);
                        com.yunke.rpa.api.By v2_4 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        v0_1++;
                        long v6_1 = new StringBuilder();
                        v6_1.append("浏览视频号(");
                        v6_1.append(v0_1);
                        v6_1.append("/");
                        v6_1.append(v1_9);
                        v6_1.append(")");
                        v2_4.f(v6_1.toString());
                        this.C(1);
                        com.yunke.rpa.api.By.a.P0((((long) this.o()) * 1000));
                    } else {
                        return 0;
                    }
                }
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void a()
    {
        String v0_4;
        com.yunke.helper.script.WechatSupportScriptSend.i.add(com.yunke.helper.script.WechatSupportScriptSend.h);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.WechatSupportScriptSend.h.getLookTypeName(), "AI视频号浏览")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.WechatSupportScriptSend.h.getLookTypeName(), "AI朋友圈浏览")) {
                v0_4 = "wxyh_send_tag_msg";
            } else {
                v0_4 = "wxyh_browse_moments";
            }
        } else {
            v0_4 = "wxyh_browse_channel";
        }
        this.z(v0_4);
        return;
    }

    private final void b(String p1, int p2)
    {
        if (!com.yunke.helper.script.WechatSupportScriptSend.m.contains(p1)) {
            com.yunke.helper.script.WechatSupportScriptSend.m.add(p1);
            com.yunke.helper.script.WechatSupportScriptSend.o = (com.yunke.helper.script.WechatSupportScriptSend.o + 1);
        }
        return;
    }

    private final void c()
    {
        com.yunke.rpa.uni.BySelector v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("尝试返回 ... ");
        com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
        if (!v1_1.f()) {
            v0_0.c("尝试返回 ... 2222");
            com.yunke.rpa.uni.UiObject v2_3 = v1_1.q("android.widget.Button").n0("不保留").P(20);
            if (v2_3 == null) {
                v0_0.c("尝试返回 ... 3333");
                v2_3 = v1_1.q("android.widget.Button").n0("取消").P(20);
            }
            if (v2_3 != null) {
                v2_3.q0();
            }
        } else {
            v0_0.c("尝试返回 ... 1111");
            com.yunke.rpa.uni.BySelector v0_5 = v1_1.q("android.widget.Button").n0("取消").P(20);
            if (v0_5 != null) {
                v0_5.q0();
                return;
            }
        }
        return;
    }

    private final boolean d()
    {
        if (!this.k()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回微信朋友圈页，请勿操作");
            int v2_0 = 0;
            while (v2_0 <= 5) {
                if (!this.k()) {
                    com.yunke.rpa.api.By v3_2 = com.yunke.rpa.api.By.a;
                    v3_2.f();
                    v3_2.P0(2000);
                    v2_0++;
                } else {
                    com.yunke.util.LogUtils.a.c("----当前已经到达朋友圈页-----");
                    return 1;
                }
            }
            return 0;
        } else {
            com.yunke.util.LogUtils.a.c("----当前已经到达朋友圈页面-----");
            return 1;
        }
    }

    private final boolean e()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.WechatSupportScriptSend.t;
            if (v2_1 == null) {
                com.yunke.helper.script.WechatSupportScriptSend.t = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final void f()
    {
        com.yunke.helper.script.WechatSupportScriptSend.h.setId("");
        com.yunke.helper.script.WechatSupportScriptSend.h.setLookNumber(0);
        com.yunke.helper.script.WechatSupportScriptSend.h.setEndTime(0);
        com.yunke.helper.script.WechatSupportScriptSend.h.setCusWxLabel("");
        com.yunke.helper.script.WechatSupportScriptSend.h.setLookTypeName("");
        com.yunke.helper.script.WechatSupportScriptSend.h.setStartTime(0);
        com.yunke.helper.script.WechatSupportScriptSend.h.setNameList("");
        com.yunke.helper.script.WechatSupportScriptSend.h.setFriendMsg("");
        com.yunke.helper.script.WechatSupportScriptSend.h.setFriendNumber(0);
        com.yunke.helper.script.WechatSupportScriptSend.h.setFriendName("");
        return;
    }

    private final void g()
    {
        com.yunke.rpa.api.By.a.r0((com.blankj.utilcode.util.g1.i() / 2), (com.blankj.utilcode.util.g1.g() / 2));
        return;
    }

    private final boolean h()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        long v1_4 = v0_0.q("TextView").n0("发现").P(100);
        if (v1_4 == 0) {
            return 0;
        } else {
            v1_4.q0();
            v0_0.P0(1000);
            return 1;
        }
    }

    private final void i(String p10, int p11, String p12)
    {
        com.yunke.rpa.api.By v0_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        StringBuilder v1_8 = new StringBuilder();
        v1_8.append("查看");
        v1_8.append(p10);
        v1_8.append("的视频内容");
        v0_2.f(v1_8.toString());
        String v10_2 = com.yunke.helper.script.Script.a;
        com.yunke.rpa.api.By v0_1 = v10_2.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p11);
        v1_1.append("---");
        v1_1.append(p12);
        v1_1.append("---进入视频");
        com.yunke.util.j.a(v0_1, v1_1.toString());
        com.yunke.rpa.api.By v0_3 = com.yunke.rpa.api.By.a;
        v0_3.P0((((long) this.o()) * 1000));
        int v4 = 1;
        StringBuilder v1_9 = com.yunke.rpa.uni.BySelector.Q(v0_3.q("android.widget.ImageView").v("头像"), 0, 1, 0);
        if (v1_9 == null) {
            this.g();
        }
        String v10_3 = v10_2.n();
        if (v1_9 != null) {
            v4 = 0;
        }
        StringBuilder v1_11 = new StringBuilder();
        v1_11.append(p11);
        v1_11.append("---");
        v1_11.append(p12);
        v1_11.append("---离开视频---");
        v1_11.append(v4);
        com.yunke.util.j.a(v10_3, v1_11.toString());
        v0_3.P0(1000);
        return;
    }

    private final boolean j(int p4, int p5, String p6, com.yunke.rpa.uni.UiObject p7, int p8)
    {
        if (p4 == (p5 - 1)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.WechatSupportScriptSend.p, p6)) {
                String v4_5 = com.yunke.helper.script.Script.a;
                String v5_3 = v4_5.n();
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("底部最后一个，进行滑动");
                v1_1.append(com.yunke.helper.script.WechatSupportScriptSend.p);
                v1_1.append("----");
                v1_1.append(p6);
                com.yunke.util.j.a(v5_3, v1_1.toString());
                this.w();
                com.yunke.util.j.a(v4_5.n(), "底部最后一个，进行滑动完成");
                com.yunke.helper.script.WechatSupportScriptSend.p = p6;
                this.N(p8);
            } else {
                return 0;
            }
        }
        return 1;
    }

    private final boolean k()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("android.widget.ImageView").v("拍照分享").P(10);
        String v1_3 = v0_0.q("android.widget.ImageView").v("返回").P(10);
        if ((v2_2 == null) && (v1_3 == null)) {
            return 0;
        } else {
            if (v0_0.q("androidx.recyclerview.widget.RecyclerView").P(10) == null) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    private final boolean l(com.yunke.rpa.uni.UiObject p7)
    {
        String v0_3 = com.yunke.helper.script.WechatSupportScriptSend.k.size();
        int v2_1 = 0;
        while (v2_1 < v0_3) {
            if (p7.N(com.yunke.rpa.api.By.a.q("TextView").n0(((String) com.yunke.helper.script.WechatSupportScriptSend.k.get(v2_1)))) != null) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入广告");
                return 1;
            } else {
                v2_1++;
            }
        }
        if (p7.N(com.yunke.rpa.api.By.a.q("TextView").V("com.tencent.mm:id/jx")) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private final int n()
    {
        return kotlin.random.Random.Default.nextInt(10, 21);
    }

    private final int o()
    {
        return kotlin.random.Random.Default.nextInt(15, 41);
    }

    private final String p(java.util.List p4, java.util.List p5)
    {
        if (!p4.isEmpty()) {
            String v0_3 = kotlin.collections.CollectionsKt.minus(p4, p5);
            if (!v0_3.isEmpty()) {
                String v0_2 = ((String) kotlin.collections.CollectionsKt.random(v0_3, kotlin.random.Random.Default));
                p5.add(v0_2);
                if (p5.size() == p4.size()) {
                    p5.clear();
                }
                return v0_2;
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    private final String q()
    {
        return this.p(com.yunke.helper.script.WechatSupportScriptSend.g, com.yunke.helper.script.WechatSupportScriptSend.s);
    }

    private final boolean r()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        long v1_1 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").w("轻触更换封面"), 0, 1, 0);
        com.yunke.rpa.uni.UiObject v6_3 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("ImageView").w("我的头像"), 0, 1, 0);
        if ((com.yunke.rpa.uni.BySelector.Q(v0_0.q("android.widget.RelativeLayout").w("朋友圈封面"), 0, 1, 0) == null) && ((v6_3 == null) && (v1_1 == 0))) {
            this.E();
            v0_0.P0(500);
            return 0;
        } else {
            return 1;
        }
    }

    private final String s()
    {
        int v3 = 0;
        java.util.List v0_2 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("TextView"), 0, 1, 0);
        String v1_1 = "";
        if (v0_2 != null) {
            int v2_0 = v0_2.size();
            while (v3 < v2_0) {
                CharSequence v4_2 = ((com.yunke.rpa.uni.UiObject) v0_2.get(v3)).getText();
                StringBuilder v5_1 = new StringBuilder();
                v5_1.append(v1_1);
                v5_1.append(v4_2);
                v1_1 = v5_1.toString();
                v3++;
            }
        }
        return v1_1;
    }

    private final boolean t(int p3)
    {
        if (!com.yunke.helper.script.WechatSupportScriptSend.m.isEmpty()) {
            if (com.yunke.helper.script.WechatSupportScriptSend.o < p3) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final boolean u(String p7)
    {
        if ((!android.text.TextUtils.isEmpty(p7)) && (!com.yunke.helper.script.WechatSupportScriptSend.m.isEmpty())) {
            String v0_1 = com.yunke.helper.script.WechatSupportScriptSend.m.size();
            int v2 = 0;
            int v3_0 = 0;
            while (v3_0 < v0_1) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, com.yunke.helper.script.WechatSupportScriptSend.m.get(v3_0))) {
                    v3_0++;
                } else {
                    v2 = 1;
                    break;
                }
            }
            String v0_2 = com.yunke.helper.script.Script.a;
            int v3_1 = v0_2.n();
            StringBuilder v4_4 = new StringBuilder();
            v4_4.append("getName");
            v4_4.append(p7);
            com.yunke.util.j.a(v3_1, v4_4.toString());
            int v7_2 = v0_2.n();
            int v3_3 = com.yunke.helper.script.WechatSupportScriptSend.m.size();
            StringBuilder v4_6 = new StringBuilder();
            v4_6.append("nameList");
            v4_6.append(v3_3);
            com.yunke.util.j.a(v7_2, v4_6.toString());
            int v7_3 = v0_2.n();
            String v0_5 = new StringBuilder();
            v0_5.append("isNotHasLook: ");
            v0_5.append(v2);
            com.yunke.util.j.a(v7_3, v0_5.toString());
            return (v2 ^ 1);
        } else {
            return 1;
        }
    }

    private final void v()
    {
        String v0_2 = com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
        String v1_1 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("无障碍权限");
        v2_1.append(v0_2);
        com.yunke.util.j.a(v1_1, v2_1.toString());
        return;
    }

    private final boolean w()
    {
        if (!this.e()) {
            this.F();
            int v0_2 = com.yunke.rpa.api.By.a;
            v0_2.P0(1500);
            if (v0_2.q("android.widget.TextView").n0("正在加载...").P(500) == null) {
                return 1;
            } else {
                v0_2.P0(3000);
                this.w();
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean x()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_5 = v0_0.q("android.widget.TextView").n0("微信").P(10);
        com.yunke.rpa.uni.UiObject v5_2 = v0_0.q("android.widget.TextView").n0("WeChat").P(10);
        if ((v2_5 == null) && (v5_2 == null)) {
            return 0;
        } else {
            com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("android.widget.TextView").n0("通讯录").P(10);
            com.yunke.rpa.uni.UiObject v5_6 = v0_0.q("android.widget.TextView").n0("发现").P(10);
            int v0_3 = v0_0.q("android.widget.TextView").n0("我").P(10);
            if ((v2_2 == null) || ((v5_6 == null) || (v0_3 == 0))) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    private final boolean y()
    {
        if (!this.x()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回微信首页，请勿操作");
            int v3_0 = 0;
            while (v3_0 <= 15) {
                if (!this.e()) {
                    if (!this.x()) {
                        if ((v3_0 == 8) || (v3_0 == 13)) {
                            com.yunke.util.LogUtils.a.c("---Retry opening WeChat---");
                            com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
                            com.yunke.rpa.api.By v4_7 = com.yunke.rpa.api.By.a;
                            v4_7.P0(2000);
                            if (com.yunke.helper.script.util.WechatScriptUtil.a.k()) {
                                v4_7.P0(2000);
                            }
                        } else {
                            com.yunke.util.LogUtils.a.c("---开始返回首页---");
                            this.c();
                            com.yunke.rpa.api.By.a.P0(2000);
                        }
                        v3_0++;
                    } else {
                        com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
            return 0;
        } else {
            com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
            return 1;
        }
    }

    private final void z(String p19)
    {
        if (com.yunke.util.TaskAutoManager.a.k()) {
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.putExtra("type", 66);
            android.app.Application v2_0 = com.yunke.util.GsonUtils.a;
            com.yunke.common.net.entity.PostAutoTaskLogModel v4_1 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v4_1.setType(p19);
            Class v3_4 = k3.d.A(com.yunke.helper.script.WechatSupportScriptSend.h.getStartTime());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "timestampToLocalizedDate…e(saveItemBean.startTime)");
            v4_1.setStartTime(v3_4);
            Class v3_6 = k3.d.A(com.yunke.helper.script.WechatSupportScriptSend.h.getEndTime());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "timestampToLocalizedDatetime(saveItemBean.endTime)");
            v4_1.setEndTime(v3_6);
            v4_1.setTarget("");
            v4_1.setContent(v2_0.d(com.yunke.helper.script.WechatSupportScriptSend.h));
            v4_1.setAssId("");
            v1_1.putExtra("body", v2_0.d(v4_1));
            v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v1_1);
            return;
        } else {
            return;
        }
    }

    public final void G(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.WechatSupportScriptSend.p = p2;
        return;
    }

    public final boolean O(String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskConfig");
        if (com.yunke.helper.util.g.P()) {
            if (p12.length() != 0) {
                com.yunke.helper.script.WechatSupportScriptSend.g.clear();
                com.yunke.helper.script.WechatSupportScriptSend.s.clear();
                com.yunke.helper.script.WechatSupportScriptSend.f = "";
                com.yunke.helper.script.WechatSupportScriptSend.e = "";
                com.yunke.helper.script.WechatSupportScriptSend.o = 0;
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WECHAT_GROW_UP");
                String v2_2 = com.yunke.helper.script.Script.a;
                String v3_15 = v2_2.n();
                String v4_20 = new StringBuilder();
                v4_20.append("任务json==");
                v4_20.append(p12);
                com.yunke.util.j.a(v3_15, v4_20.toString());
                String v3_17 = com.blankj.utilcode.util.n0.k(p12, "videoType");
                String v4_23 = com.blankj.utilcode.util.n0.k(p12, "friendCircleType");
                String v5_5 = com.blankj.utilcode.util.n0.k(p12, "sendMsgType");
                StringBuilder v6_6 = com.blankj.utilcode.util.n0.w(p12, "sendMsg");
                String v12_9 = com.blankj.utilcode.util.n0.w(p12, "labels");
                if (com.blankj.utilcode.util.h.R("com.tencent.mm")) {
                    if (!this.e()) {
                        int v8_3 = v2_2.n();
                        long v9_2 = new StringBuilder();
                        v9_2.append("videoType====");
                        v9_2.append(v3_17);
                        v9_2.append("---friendCircleType====");
                        v9_2.append(v4_23);
                        v9_2.append("---sendMsgType===");
                        v9_2.append(v5_5);
                        v9_2.append("---sendMsg===");
                        v9_2.append(v6_6);
                        v9_2.append("----labels===");
                        v9_2.append(v12_9);
                        com.yunke.util.j.a(v8_3, v9_2.toString());
                        if (v3_17 == 1) {
                            com.yunke.helper.script.WechatSupportScriptSend.g.add("AI视频号浏览");
                        }
                        if (v4_23 == 1) {
                            com.yunke.helper.script.WechatSupportScriptSend.g.add("AI朋友圈浏览");
                        }
                        if ((v5_5 == 1) && (!android.text.TextUtils.isEmpty(v6_6))) {
                            String v4_1;
                            com.yunke.helper.script.WechatSupportScriptSend.g.add("AI好友互动");
                            String v3_23 = new com.yunke.common.net.entity.TaskMassTextingLocalityEntity();
                            v3_23.setAllNumber(-1);
                            v3_23.setCondition(v12_9);
                            v3_23.setContent(v6_6);
                            v3_23.setType(1);
                            v3_23.setEndIndex(-1);
                            v3_23.setFirstStart(0);
                            v3_23.setHasImgOrVideo(0);
                            v3_23.isBatch = 1;
                            if (!android.text.TextUtils.isEmpty(v12_9)) {
                                v4_1 = "2";
                            } else {
                                v4_1 = "1";
                            }
                            v3_23.setIsCondition(v4_1);
                            v3_23.setFirstImgAndVideo(0);
                            v3_23.setShield(0);
                            v3_23.setSearchType(1);
                            v3_23.setDivideIntoSeveralBatches(25);
                            v3_23.setNumberOfPeoplePerBatch(200);
                            v3_23.setTaskKey(4);
                            v3_23.isRefreshTitle = 0;
                            String v3_0 = new com.google.gson.Gson().toJson(v3_23);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "gson.toJson(entity)");
                            com.yunke.helper.script.WechatSupportScriptSend.f = v3_0;
                        }
                        com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
                        String v3_2 = com.yunke.rpa.api.By.a;
                        v3_2.P0(2000);
                        if (this.I()) {
                            v3_2.P0(8000);
                        }
                        if (com.yunke.helper.script.util.WechatScriptUtil.a.k()) {
                            v3_2.P0(2000);
                        }
                        if (!this.e()) {
                            String v3_4 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                            v3_4.a().f("启动微信中");
                            if (this.y()) {
                                if (this.h()) {
                                    if (!this.e()) {
                                        v3_4.a().f("进入发现页");
                                        this.B();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_9, "labels");
                                        if (this.K(v12_9)) {
                                            String v12_3;
                                            String v12_2 = com.yunke.helper.script.WechatSupportScriptSend.r;
                                            if (v12_2 <= null) {
                                                v12_3 = "";
                                            } else {
                                                String v3_7 = new StringBuilder();
                                                v3_7.append("浏览视频号");
                                                v3_7.append(v12_2);
                                                v3_7.append("个视频，");
                                                v12_3 = v3_7.toString();
                                            }
                                            String v3_11;
                                            if (com.yunke.helper.script.WechatSupportScriptSend.m.size() <= 0) {
                                                v3_11 = "";
                                            } else {
                                                String v3_13 = com.yunke.helper.script.WechatSupportScriptSend.m.size();
                                                String v4_16 = new StringBuilder();
                                                v4_16.append("浏览");
                                                v4_16.append(v3_13);
                                                v4_16.append("个朋友圈，");
                                                v3_11 = v4_16.toString();
                                            }
                                            String v2_1 = v2_2.n();
                                            StringBuilder v6_4 = new StringBuilder();
                                            v6_4.append("AI微信成长任务(共");
                                            v6_4.append(com.yunke.helper.script.WechatSupportScriptSend.j);
                                            v6_4.append("个)：");
                                            v6_4.append(v12_3);
                                            v6_4.append(v3_11);
                                            v6_4.append(com.yunke.helper.script.WechatSupportScriptSend.e);
                                            com.yunke.helper.task.data.z0.i(v2_1, v6_4.toString(), 0, "");
                                            return 1;
                                        } else {
                                            this.v();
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
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装微信");
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
            return 0;
        }
    }

    public final String m()
    {
        return com.yunke.helper.script.WechatSupportScriptSend.p;
    }
}
