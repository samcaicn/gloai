package com.yunke.helper.script;
public final class WechatSupportCultivateAiVideoScript {
    public static final com.yunke.helper.script.WechatSupportCultivateAiVideoScript a = None;
    private static final String b = "AI视频号浏览";
    private static String c;
    private static String d;
    private static java.util.List e;
    private static com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity f;
    private static java.util.List g;
    private static int h;
    private static final java.util.List i;
    private static boolean j;
    private static java.util.List k;
    private static int l;
    private static String m;
    private static int n;
    private static int o;
    private static final java.util.List p;
    private static int q;
    public static final int r;

    static WechatSupportCultivateAiVideoScript()
    {
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.a = new com.yunke.helper.script.WechatSupportCultivateAiVideoScript();
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.c = "";
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.d = "";
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.e = new java.util.ArrayList();
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f = new com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.g = new java.util.ArrayList();
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.i = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"进入小游戏", "立即玩", "广告"}));
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.j = 1;
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.k = new java.util.ArrayList();
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.m = "";
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.p = new java.util.ArrayList();
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.r = 8;
        return;
    }

    private WechatSupportCultivateAiVideoScript()
    {
        return;
    }

    private final boolean A(String p5)
    {
        this.c();
        if (this.p()) {
            if (!this.b()) {
                if (this.e()) {
                    if (!this.b()) {
                        String v0_2 = com.yunke.helper.script.Script.a.n();
                        long v2_1 = new StringBuilder();
                        v2_1.append("进行");
                        v2_1.append(p5);
                        v2_1.append("---任务");
                        com.yunke.util.j.a(v0_2, v2_1.toString());
                        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setStartTime(System.currentTimeMillis());
                        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setLookTypeName(p5);
                        if ((!kotlin.jvm.internal.Intrinsics.areEqual("AI视频号浏览", p5)) || (!this.C())) {
                            return 0;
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
    }

    private final boolean C()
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
            com.yunke.helper.script.WechatSupportCultivateAiVideoScript.o = (com.yunke.helper.script.WechatSupportCultivateAiVideoScript.o + 1);
            int v1_9 = this.h();
            com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setLookNumber(v1_9);
            com.yunke.rpa.api.By v2_16 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            String v7_4 = new StringBuilder();
            v7_4.append("浏览视频号(1/");
            v7_4.append(v1_9);
            v7_4.append(")");
            v2_16.f(v7_4.toString());
            long v10_2 = (((long) (this.i() - 5)) * 1000);
            com.yunke.rpa.api.By v2_19 = this.l();
            long v6_8 = v6_7.n();
            String v7_7 = new StringBuilder();
            v7_7.append("视频号列表Name");
            v7_7.append(v2_19);
            com.yunke.util.j.a(v6_8, v7_7.toString());
            if (!this.b()) {
                v0_0.P0(v10_2);
                int v0_1 = 1;
                while (v0_1 < v1_9) {
                    if (!this.b()) {
                        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.o = (com.yunke.helper.script.WechatSupportCultivateAiVideoScript.o + 1);
                        com.yunke.rpa.api.By v2_4 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        v0_1++;
                        long v6_1 = new StringBuilder();
                        v6_1.append("浏览视频号(");
                        v6_1.append(v0_1);
                        v6_1.append("/");
                        v6_1.append(v1_9);
                        v6_1.append(")");
                        v2_4.f(v6_1.toString());
                        this.s(1);
                        com.yunke.rpa.api.By.a.P0((((long) this.i()) * 1000));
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

    private final boolean b()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.WechatSupportCultivateAiVideoScript.q;
            if (v2_1 == null) {
                com.yunke.helper.script.WechatSupportCultivateAiVideoScript.q = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final void c()
    {
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setId("");
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setLookNumber(0);
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setEndTime(0);
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setCusWxLabel("");
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setLookTypeName("");
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setStartTime(0);
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setNameList("");
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setFriendMsg("");
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setFriendNumber(0);
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setFriendName("");
        return;
    }

    private final void d()
    {
        com.yunke.rpa.api.By.a.r0((com.blankj.utilcode.util.g1.i() / 2), (com.blankj.utilcode.util.g1.g() / 2));
        return;
    }

    private final boolean e()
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

    private final void f(String p10, int p11, String p12)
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
        v0_3.P0((((long) this.i()) * 1000));
        int v4 = 1;
        StringBuilder v1_9 = com.yunke.rpa.uni.BySelector.Q(v0_3.q("android.widget.ImageView").v("头像"), 0, 1, 0);
        if (v1_9 == null) {
            this.d();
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

    private final int h()
    {
        return kotlin.random.Random.Default.nextInt(10, 21);
    }

    private final int i()
    {
        return kotlin.random.Random.Default.nextInt(15, 41);
    }

    private final String j(java.util.List p3, java.util.List p4)
    {
        String v0_2 = ((String) kotlin.collections.CollectionsKt.random(kotlin.collections.CollectionsKt.minus(p3, p4), kotlin.random.Random.Default));
        p4.add(v0_2);
        if (p4.size() == p3.size()) {
            p4.clear();
        }
        return v0_2;
    }

    private final String k()
    {
        return this.j(com.yunke.helper.script.WechatSupportCultivateAiVideoScript.e, com.yunke.helper.script.WechatSupportCultivateAiVideoScript.p);
    }

    private final String l()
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

    private final void m()
    {
        String v0_2 = com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
        String v1_1 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("无障碍权限");
        v2_1.append(v0_2);
        com.yunke.util.j.a(v1_1, v2_1.toString());
        return;
    }

    private final boolean n()
    {
        if (!this.b()) {
            this.v();
            int v0_2 = com.yunke.rpa.api.By.a;
            if (v0_2.q("android.widget.TextView").n0("正在加载...").P(500) == null) {
                return 1;
            } else {
                v0_2.P0(3000);
                this.n();
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean o()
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

    private final boolean p()
    {
        if (!this.o()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回微信首页，请勿操作");
            int v3_0 = 0;
            while (v3_0 <= 15) {
                if (!this.b()) {
                    if (!this.o()) {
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
                            this.a();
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

    private final void q()
    {
        String v0_6 = com.yunke.common.utils.b0.h("key_ai_wechat_growth_list", "");
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        String v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_6, new com.yunke.helper.script.WechatSupportCultivateAiVideoScript$saveListBean$list$1().getType()));
        if ((v0_2 != null) && (!v0_2.isEmpty())) {
            v2_1.addAll(v0_2);
        }
        v2_1.add(0, com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f);
        com.yunke.common.utils.b0.s("key_ai_wechat_growth_list", com.yunke.util.GsonUtils.a.d(v2_1));
        return;
    }

    private final void r()
    {
        String v2_2;
        int v3_0;
        String v1_0 = "";
        String v2_4 = com.yunke.common.utils.b0.h("key_ai_wechat_growth_time_number", "");
        int v4_0 = 0;
        if (android.text.TextUtils.isEmpty(v2_4)) {
            v2_2 = 0;
            v3_0 = 0;
        } else {
            String v2_1 = ((com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity) new com.google.gson.Gson().fromJson(v2_4, new com.yunke.helper.script.WechatSupportCultivateAiVideoScript$saveTaskNumber$timeBean$1().getType()));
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

    private final boolean s(boolean p14)
    {
        int v0 = com.blankj.utilcode.util.g1.c();
        int v1 = com.blankj.utilcode.util.g1.d();
        if (p14 == 0) {
            double v2_2 = ((double) v0);
            int v7_0 = (v1 / 2);
            com.yunke.rpa.api.By.a.G0(v7_0, ((int) (4605831338911806259 * v2_2)), v7_0, ((int) (v2_2 * 4591870180066957722)), 1300);
        } else {
            int v3 = (v1 / 2);
            com.yunke.rpa.api.By v6_1 = (v0 / 8);
            com.yunke.rpa.api.By.a.G0(v3, (v6_1 * 7), v3, v6_1, 1300);
        }
        return 1;
    }

    private final boolean t()
    {
        int v6 = ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4602678819172646912));
        int v0_3 = ((double) com.blankj.utilcode.util.g1.d());
        com.yunke.rpa.api.By.a.G0(((int) (4605380978949069210 * v0_3)), v6, ((int) (v0_3 * 4596373779694328218)), v6, 1300);
        return 1;
    }

    private final void u()
    {
        if (!this.b()) {
            com.yunke.rpa.api.By.a.G0((com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4596373779694328218)), (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210)), 1300);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动列表");
            return;
        } else {
            return;
        }
    }

    private final void v()
    {
        if (!this.b()) {
            String v0_3 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.M0(v0_3, 0, 0, 3, 0);
            v0_3.P0(1500);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动列表");
            return;
        } else {
            return;
        }
    }

    private final void x(int p4, String p5)
    {
        int v0_2 = (com.yunke.helper.script.WechatSupportCultivateAiVideoScript.k.size() + 1);
        if ((!com.yunke.helper.script.WechatSupportCultivateAiVideoScript.k.contains(p5)) && (com.yunke.helper.script.WechatSupportCultivateAiVideoScript.n != v0_2)) {
            com.yunke.helper.utils.WindowConsoleLogUtils v5_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("浏览朋友圈(");
            v1_1.append(v0_2);
            v1_1.append("/");
            v1_1.append(p4);
            v1_1.append(")");
            v5_2.f(v1_1.toString());
            com.yunke.helper.script.WechatSupportCultivateAiVideoScript.n = v0_2;
        }
        return;
    }

    private final boolean y(java.util.List p7)
    {
        com.yunke.rpa.api.By v0_0 = p7.size();
        ((com.yunke.rpa.uni.UiObject) p7.get(0)).q0();
        com.yunke.rpa.api.By.a.P0(3500);
        if (v0_0 != 1) {
            int v2_0 = 0;
            while (v2_0 < v0_0) {
                if (!this.b()) {
                    com.yunke.rpa.api.By v3_1 = com.yunke.rpa.api.By.a;
                    v3_1.P0(3000);
                    this.t();
                    if (v2_0 == (v0_0 - 1)) {
                        this.d();
                        v3_1.P0(1000);
                    }
                    v2_0++;
                } else {
                    return 0;
                }
            }
        } else {
            this.d();
        }
        com.yunke.rpa.api.By.a.P0(800);
        return 1;
    }

    private final boolean z(String p11)
    {
        int v11_3 = com.yunke.helper.script.Script.a.n();
        int v0_3 = com.yunke.helper.script.WechatSupportCultivateAiVideoScript.e.size();
        int v1_3 = new StringBuilder();
        v1_3.append("开始任务，个数");
        v1_3.append(v0_3);
        com.yunke.util.j.a(v11_3, v1_3.toString());
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.k.clear();
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.o = 0;
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.j = 1;
        int v1_1 = com.yunke.helper.script.WechatSupportCultivateAiVideoScript.e.size();
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.h = v1_1;
        int v2_0 = 0;
        boolean v3_3 = 0;
        while (v2_0 < v1_1) {
            if (!this.b()) {
                com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity v4_3 = this.k();
                StringBuilder v5_2 = com.yunke.helper.script.Script.a;
                String v6_1 = v5_2.n();
                String v7_1 = new StringBuilder();
                v7_1.append("任务名称");
                v7_1.append(v4_3);
                com.yunke.util.j.a(v6_1, v7_1.toString());
                String v6_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                StringBuilder v8_2 = new StringBuilder();
                v8_2.append("AI微信成长任务(");
                v8_2.append(v2_0);
                v8_2.append("/");
                v8_2.append(com.yunke.helper.script.WechatSupportCultivateAiVideoScript.h);
                v8_2.append(")");
                v6_3.j(v8_2.toString());
                if (!this.A(v4_3)) {
                    if (this.b()) {
                        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setCusWxLabel("");
                        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setEndTime(System.currentTimeMillis());
                        this.q();
                        boolean v3_6 = v5_2.n();
                        StringBuilder v5_4 = new StringBuilder();
                        v5_4.append("任务中断");
                        v5_4.append(1);
                        v5_4.append(v4_3);
                        com.yunke.util.j.a(v3_6, v5_4.toString());
                        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.g.add(com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f);
                        if (!this.b()) {
                            v3_3 = 1;
                        } else {
                            return 0;
                        }
                    }
                } else {
                    com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setCusWxLabel("");
                    com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f.setEndTime(System.currentTimeMillis());
                    this.q();
                    boolean v3_0 = v5_2.n();
                    StringBuilder v5_1 = new StringBuilder();
                    v5_1.append("任务结果");
                    v5_1.append(1);
                    v5_1.append(v4_3);
                    com.yunke.util.j.a(v3_0, v5_1.toString());
                    com.yunke.helper.script.WechatSupportCultivateAiVideoScript.g.add(com.yunke.helper.script.WechatSupportCultivateAiVideoScript.f);
                    if (!this.b()) {
                    } else {
                        return 0;
                    }
                }
                v2_0++;
            } else {
                return 0;
            }
        }
        return v3_3;
    }

    public final boolean B(String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskConfig");
        if (p12.length() != 0) {
            com.yunke.helper.script.WechatSupportCultivateAiVideoScript.e.clear();
            com.yunke.helper.script.WechatSupportCultivateAiVideoScript.d = "";
            com.yunke.helper.script.WechatSupportCultivateAiVideoScript.c = "";
            com.yunke.helper.script.WechatSupportCultivateAiVideoScript.l = 0;
            String v2_0 = com.yunke.helper.script.Script.a;
            String v3_5 = v2_0.n();
            int v4_1 = new StringBuilder();
            v4_1.append("任务json==");
            v4_1.append(p12);
            com.yunke.util.j.a(v3_5, v4_1.toString());
            String v3_7 = com.blankj.utilcode.util.n0.k(p12, "videoType");
            int v4_4 = com.blankj.utilcode.util.n0.k(p12, "friendCircleType");
            StringBuilder v5_6 = com.blankj.utilcode.util.n0.k(p12, "sendMsgType");
            String v6_2 = com.blankj.utilcode.util.n0.w(p12, "sendMsg");
            String v12_8 = com.blankj.utilcode.util.n0.w(p12, "labels");
            if (com.blankj.utilcode.util.h.R("com.tencent.mm")) {
                if (!this.b()) {
                    boolean v8_3 = v2_0.n();
                    StringBuilder v9_1 = new StringBuilder();
                    v9_1.append("videoType====");
                    v9_1.append(v3_7);
                    v9_1.append("---friendCircleType====");
                    v9_1.append(v4_4);
                    v9_1.append("---sendMsgType===");
                    v9_1.append(v5_6);
                    v9_1.append("---sendMsg===");
                    v9_1.append(v6_2);
                    v9_1.append("----labels===");
                    v9_1.append(v12_8);
                    com.yunke.util.j.a(v8_3, v9_1.toString());
                    if (v3_7 == 1) {
                        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.e.add("AI视频号浏览");
                    }
                    com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
                    String v3_10 = com.yunke.rpa.api.By.a;
                    v3_10.P0(2000);
                    if (com.yunke.helper.script.util.WechatScriptUtil.a.k()) {
                        v3_10.P0(2000);
                    }
                    if (!this.b()) {
                        String v3_12 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                        v3_12.a().f("启动微信中");
                        if (this.p()) {
                            if (this.e()) {
                                if (!this.b()) {
                                    v3_12.a().f("进入发现页");
                                    this.r();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_8, "labels");
                                    if (this.z(v12_8)) {
                                        String v12_3;
                                        String v12_2 = com.yunke.helper.script.WechatSupportCultivateAiVideoScript.o;
                                        if (v12_2 <= null) {
                                            v12_3 = "";
                                        } else {
                                            String v3_2 = new StringBuilder();
                                            v3_2.append("浏览视频号");
                                            v3_2.append(v12_2);
                                            v3_2.append("个视频，");
                                            v12_3 = v3_2.toString();
                                        }
                                        String v2_1 = v2_0.n();
                                        StringBuilder v5_3 = new StringBuilder();
                                        v5_3.append("AI微信成长任务(共");
                                        v5_3.append(com.yunke.helper.script.WechatSupportCultivateAiVideoScript.h);
                                        v5_3.append("个)：");
                                        v5_3.append(v12_3);
                                        com.yunke.helper.task.data.z0.i(v2_1, v5_3.toString(), 0, "");
                                        return 1;
                                    } else {
                                        this.m();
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
    }

    public final String g()
    {
        return com.yunke.helper.script.WechatSupportCultivateAiVideoScript.m;
    }

    public final void w(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.WechatSupportCultivateAiVideoScript.m = p2;
        return;
    }
}
