package com.yunke.helper.script.wework;
public final class WeworkAddGroupFriendsScript {
    public static final com.yunke.helper.script.wework.WeworkAddGroupFriendsScript a;
    private static java.util.ArrayList b;
    private static int c;
    private static int d;
    private static int e;
    public static final int f;

    static WeworkAddGroupFriendsScript()
    {
        com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.a = new com.yunke.helper.script.wework.WeworkAddGroupFriendsScript();
        com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.d = 100;
        com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.f = 8;
        return;
    }

    private WeworkAddGroupFriendsScript()
    {
        return;
    }

    public final void a()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        v0.P0(1500);
        if (com.yunke.rpa.uni.BySelector.Q(v0.V0("群成员("), 0, 1, 0) == null) {
            v0.g(0, 1);
            com.yunke.util.LogUtils.a.c("---返回第一次");
            v0.P0(1500);
        }
        if ((!com.yunke.helper.script.Script.a.h()) && (com.yunke.rpa.uni.BySelector.Q(v0.V0("群成员("), 0, 1, 0) == null)) {
            v0.g(0, 1);
            com.yunke.util.LogUtils.a.c("---返回第er次");
            v0.P0(1500);
        }
        return;
    }

    public final boolean b(String p12, boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "message");
        long v0_1 = com.yunke.rpa.api.By.a;
        if (v0_1.q("TextView").n0("发消息").P(100) == null) {
            boolean v2_3 = v0_1.q("TextView").n0("添加为联系人").P(100);
            if (v2_3) {
                com.yunke.helper.script.Script v4_0 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.a(v4_0.n(), "---点击添加为联系人---");
                v2_3.r0(0, 1);
                v0_1.P0(1000);
                if (com.yunke.rpa.uni.BySelector.Q(v0_1.R0("当前功能暂时被限制，请稍后再试").m("android.widget.TextView"), 0, 1, 0) == null) {
                    if (!v4_0.h()) {
                        if (p13 == null) {
                            if (v0_1.q("TextView").n0("发消息").P(5000) != null) {
                                com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.d = (com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.d - 1);
                                return 1;
                            }
                        } else {
                            return com.yunke.helper.script.util.WeworkScriptUtil.a.e0(p12);
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            }
            return 0;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---当前已经是好友---");
            v0_1.g(0, 1);
            v0_1.P0(1000);
            return 1;
        }
    }

    public final boolean c()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_8 = com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.q("android.widget.ListView"), 0, 1, 0);
        if ((v0_8 != null) && (v0_8.p() > 0)) {
            int v2_4 = v0_8.p();
            String v5_2 = 0;
            while (v5_2 < v2_4) {
                int v6_1 = com.yunke.helper.script.Script.a;
                if (!v6_1.h()) {
                    String v7_1 = v0_8.o(v5_2);
                    if (v7_1 != null) {
                        com.yunke.rpa.api.By v8 = com.yunke.rpa.api.By.a;
                        String v9_2 = v7_1.I(v8.q("TextView"));
                        if (v9_2.size() != 2) {
                            v9_2 = 0;
                        }
                        if (v9_2 != null) {
                            String v9_6 = String.valueOf(((com.yunke.rpa.uni.UiObject) v9_2.get(0)).getText());
                            boolean v10_1 = v6_1.n();
                            String v11_2 = new StringBuilder();
                            v11_2.append("name: ");
                            v11_2.append(v9_6);
                            com.yunke.util.j.a(v10_1, v11_2.toString());
                            boolean v10_2 = com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.b;
                            if (!v10_2) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mFriends");
                                v10_2 = 0;
                            }
                            if (v10_2.contains(v9_6)) {
                                com.yunke.util.j.a(v6_1.n(), "---当前已经设置过，直接跳过--");
                            } else {
                                int v6_3 = com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.b;
                                if (v6_3 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mFriends");
                                    v6_3 = 0;
                                }
                                v6_3.add(v9_6);
                                int v6_4 = com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.c;
                                if (v6_4 <= 0) {
                                    if (com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.d != 0) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils v0_10 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                                        int v2_6 = v0_10.a();
                                        long v4_6 = new StringBuilder();
                                        v4_6.append("正在添加");
                                        v4_6.append(v9_6);
                                        v2_6.f(v4_6.toString());
                                        int v2_1 = com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.a.d();
                                        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = v0_10.a();
                                        long v4_1 = new StringBuilder();
                                        v4_1.append("当前休息");
                                        v4_1.append(v2_1);
                                        v4_1.append("秒");
                                        v0_1.f(v4_1.toString());
                                        v8.P0(((long) (v2_1 * 1000)));
                                        v7_1.r0(0, 1);
                                        return 1;
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.c = (v6_4 - 1);
                                }
                            }
                        }
                    }
                    v5_2++;
                } else {
                    return 0;
                }
            }
            if (!v0_8.D0(0, 1)) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---当前已经无法滑动----");
            } else {
                com.yunke.rpa.api.By.a.P0(1500);
                return this.c();
            }
        }
        return 0;
    }

    public final int d()
    {
        int v0_0 = com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.e;
        if (v0_0 == -1) {
            v0_0 = kotlin.random.Random.Default.nextInt(1, 11);
        }
        return v0_0;
    }

    public final boolean e(boolean p17, String p18, int p19, int p20, int p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "message");
        com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.b = new java.util.ArrayList();
        com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.c = p20;
        com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.d = p19;
        com.yunke.helper.script.wework.WeworkAddGroupFriendsScript.e = p21;
        com.yunke.rpa.api.By v2_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
        com.yunke.rpa.uni.UiObject v1_11 = com.yunke.helper.utils.AppUtils.a.k(v2_0);
        com.yunke.rpa.api.By v2_4 = com.yunke.helper.script.Script.a;
        com.yunke.helper.script.wework.WeworkAddGroupFriendsScript v3_3 = v2_4.n();
        boolean v4_2 = new StringBuilder();
        v4_2.append("已装版本：企业微信V");
        v4_2.append(v1_11);
        com.yunke.util.j.a(v3_3, v4_2.toString());
        com.yunke.helper.util.g.T(com.yunke.helper.UiApp.mContext);
        com.yunke.rpa.uni.UiObject v1_17 = com.yunke.rpa.api.By.a;
        v1_17.P0(2000);
        String v5_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
        v5_3.a().f("请进入一个外部群");
        if (v1_17.V0("外部群").m("TextView").P(20000) == null) {
            com.yunke.helper.task.data.z0.i(v2_4.n(), "未进入外部群", 0, "");
            return 0;
        } else {
            if (!v2_4.h()) {
                v1_17.P0(2000);
                v1_17.s0((com.yunke.common.utils.e0.c(com.yunke.helper.a0.n().p().a()) - 20), (com.yunke.common.utils.e0.d(com.yunke.helper.a0.n().p().a()) + 20), 0, 1);
                v1_17.P0(1500);
                com.yunke.rpa.uni.UiObject v6_14 = com.yunke.rpa.uni.BySelector.Q(v1_17.T0("全部群成员").m("android.widget.TextView"), 0, 1, 0);
                v5_3.a().f("正在获取群成员信息");
                if (v6_14 == null) {
                    return 0;
                } else {
                    v6_14.r0(0, 1);
                    if (!v2_4.h()) {
                        v1_17.P0(2000);
                        while (this.c()) {
                            com.yunke.rpa.uni.UiObject v1_2 = com.yunke.helper.script.Script.a;
                            if (v1_2.h()) {
                                break;
                            }
                            com.yunke.util.j.a(v1_2.n(), "---当前正常");
                            com.yunke.rpa.api.By v2_3 = com.yunke.rpa.api.By.a;
                            v2_3.P0(1500);
                            if (!this.b(p18, p17)) {
                                com.yunke.util.j.a(v1_2.n(), "---添加失败一个---");
                                if (com.yunke.rpa.uni.BySelector.Q(v2_3.R0("当前功能暂时被限制，请稍后再试").m("android.widget.TextView").w0(1), 0, 1, 0) != null) {
                                    com.yunke.rpa.uni.UiObject v1_14 = com.yunke.rpa.uni.BySelector.Q(v2_3.R0("我知道了").m("android.widget.TextView").w0(1), 0, 1, 0);
                                    if (v1_14 != null) {
                                        v1_14.r0(0, 1);
                                    }
                                }
                            }
                            this.a();
                        }
                        return 1;
                    } else {
                        return 0;
                    }
                }
            } else {
                return 0;
            }
        }
    }
}
