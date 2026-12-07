package com.yunke.helper.script.wework;
public final class WeworkAddWechatFriend {
    public static final com.yunke.helper.script.wework.WeworkAddWechatFriend a;
    private static java.util.ArrayList b;
    private static int c;
    private static int d;
    public static final int e;

    static WeworkAddWechatFriend()
    {
        com.yunke.helper.script.wework.WeworkAddWechatFriend.a = new com.yunke.helper.script.wework.WeworkAddWechatFriend();
        com.yunke.helper.script.wework.WeworkAddWechatFriend.c = 500;
        com.yunke.helper.script.wework.WeworkAddWechatFriend.e = 8;
        return;
    }

    private WeworkAddWechatFriend()
    {
        return;
    }

    public final void a()
    {
        com.yunke.util.LogUtils v0 = com.yunke.util.LogUtils.a;
        v0.c("---backToFriendsUi---");
        String v1_2 = com.yunke.rpa.api.By.a;
        if (v1_2.R0("个人信息").m("TextView").P(1000) != null) {
            v0.c("---backToFriendsUi---1111");
            v1_2.g(0, 1);
            v1_2.P0(1000);
        }
        if (v1_2.R0("个人信息").m("TextView").P(1000) != null) {
            v1_2.g(0, 1);
            v1_2.P0(1000);
            v0.c("---backToFriendsUi---2222");
        }
        return;
    }

    public final boolean b(String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "message");
        com.yunke.helper.script.util.WeworkScriptUtil v0_1 = com.yunke.rpa.api.By.a;
        if (v0_1.q("TextView").n0("发消息").P(100) == null) {
            com.yunke.rpa.uni.UiObject v1_2 = v0_1.q("TextView").n0("添加为联系人").P(100);
            if (v1_2 == null) {
                return com.yunke.helper.script.util.WeworkScriptUtil.a.e0(p10);
            } else {
                com.yunke.util.LogUtils.a.c("---点击添加为联系人---");
                v1_2.r0(0, 1);
                v0_1.P0(1000);
                if (!com.yunke.helper.script.Script.a.h()) {
                    return com.yunke.helper.script.util.WeworkScriptUtil.a.e0(p10);
                } else {
                    return 0;
                }
            }
        } else {
            com.yunke.util.LogUtils.a.c("---当前已经是好友---");
            v0_1.g(0, 1);
            v0_1.P0(1000);
            return 1;
        }
    }

    public final boolean c()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        v0.P0(1000);
        com.yunke.rpa.uni.UiObject v3_2 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        String v4_3 = v3_2.w("消息");
        if (v4_3 != null) {
            v4_3.r0(0, 1);
        }
        com.yunke.rpa.uni.UiObject v3_1;
        v0.P0(1500);
        com.yunke.rpa.uni.UiObject v3_0 = v3_2.J();
        if (v3_0 == null) {
            v3_1 = 0;
        } else {
            v3_0.r0(0, 1);
            v3_1 = kotlin.Unit.INSTANCE;
        }
        if (v3_1 != null) {
            v0.P0(1000);
            String v1_3 = v0.q("ListView").P(100);
            if (v1_3 != null) {
                com.yunke.rpa.uni.UiObject v3_5 = v1_3.N(v0.q("TextView").r0("添加"));
                if (v3_5 == null) {
                    com.yunke.util.j.c("wxz", "viewOne == null--加微信");
                    v3_5 = v1_3.N(v0.q("TextView").n0("加微信"));
                }
                if (v3_5 != null) {
                    com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---添加---");
                    v3_5.r0(0, 1);
                    v0.P0(1500);
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final com.yunke.rpa.uni.UiObject d(java.util.List p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "uiObject");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        com.yunke.rpa.uni.UiObject v5_6 = p5.iterator();
        while (v5_6.hasNext()) {
            int v1_2 = v5_6.next();
            if (com.yunke.helper.script.wework.WeworkAddWechatFriend.a.f(((com.yunke.rpa.uni.UiObject) v1_2), p6)) {
                v0_2.add(v1_2);
            }
        }
        kotlin.jvm.functions.Function1[] v6_2 = new kotlin.jvm.functions.Function1[2];
        v6_2[0] = new com.yunke.helper.script.wework.WeworkAddWechatFriend$a(p6);
        v6_2[1] = com.yunke.helper.script.wework.WeworkAddWechatFriend$b.a;
        return ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.minWithOrNull(v0_2, kotlin.comparisons.ComparisonsKt.compareBy(v6_2)));
    }

    public final boolean e()
    {
        com.yunke.util.LogUtils.a.c("---getFriends----");
        com.yunke.rpa.api.By v0_1 = com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.q("android.widget.ListView"), 0, 1, 0);
        if (v0_1 != null) {
            com.yunke.rpa.uni.UiObject v2_0 = v0_1.p();
            int v5 = 0;
            while (v5 < v2_0) {
                int v6_0 = com.yunke.helper.script.Script.a;
                if (!v6_0.h()) {
                    int v7_5 = v0_1.o(v5);
                    int v6_1 = v6_0.n();
                    String v8_4 = new StringBuilder();
                    v8_4.append("child===");
                    v8_4.append(v7_5);
                    com.yunke.util.j.a(v6_1, v8_4.toString());
                    if (v7_5 != 0) {
                        int v6_5 = v7_5.I(com.yunke.rpa.api.By.a.q("TextView").w0(1));
                        if (v6_5 != 0) {
                            if ((v6_5.size() >= 2) && (!v6_5.isEmpty())) {
                                int v7_8 = v6_5.iterator();
                                while (v7_8.hasNext()) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.rpa.uni.UiObject) v7_8.next()).getText(), "添加")) {
                                    }
                                }
                                v6_5 = 0;
                            }
                            if (v6_5 != 0) {
                                int v7_10 = new java.util.ArrayList();
                                String v8_13 = v6_5.iterator();
                                while (v8_13.hasNext()) {
                                    StringBuilder v10_13;
                                    StringBuilder v10_12 = ((com.yunke.rpa.uni.UiObject) v8_13.next()).getText();
                                    if (v10_12 == null) {
                                        v10_13 = 0;
                                    } else {
                                        v10_13 = v10_12.toString();
                                    }
                                    if (v10_13 != null) {
                                        v7_10.add(v10_13);
                                    }
                                }
                                String v11_6 = new java.util.ArrayList();
                                int v7_11 = v7_10.iterator();
                                while (v7_11.hasNext()) {
                                    String v8_2 = v7_11.next();
                                    StringBuilder v10_8 = ((String) v8_2);
                                    if ((v10_8.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v10_8, "添加"))) {
                                        v11_6.add(v8_2);
                                    }
                                }
                                int v7_0 = kotlin.collections.CollectionsKt.joinToString$default(v11_6, "", 0, 0, 0, 0, 0, 62, 0);
                                String v8_0 = com.yunke.helper.script.Script.a;
                                StringBuilder v10_0 = v8_0.n();
                                String v11_0 = v6_5.size();
                                StringBuilder v12_1 = new StringBuilder();
                                v12_1.append("friendName=");
                                v12_1.append(v7_0);
                                v12_1.append("---");
                                v12_1.append(v11_0);
                                com.yunke.util.j.a(v10_0, v12_1.toString());
                                if (v7_0.length() > 0) {
                                    StringBuilder v10_2 = com.yunke.helper.script.wework.WeworkAddWechatFriend.b;
                                    if (v10_2 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mFriends");
                                        v10_2 = 0;
                                    }
                                    if (!v10_2.contains(v7_0)) {
                                        StringBuilder v10_4 = com.yunke.helper.script.wework.WeworkAddWechatFriend.b;
                                        if (v10_4 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mFriends");
                                            v10_4 = 0;
                                        }
                                        v10_4.add(v7_0);
                                        String v8_1 = v8_0.n();
                                        StringBuilder v10_6 = new StringBuilder();
                                        v10_6.append("--当前item");
                                        v10_6.append(v5);
                                        v10_6.append("--好友名---");
                                        v10_6.append(v7_0);
                                        com.yunke.util.j.a(v8_1, v10_6.toString());
                                        int v7_2 = com.yunke.helper.script.wework.WeworkAddWechatFriend.d;
                                        if (v7_2 <= 0) {
                                            com.yunke.rpa.api.By.a.P0(((long) com.yunke.helper.script.wework.WeworkAddWechatFriend.c));
                                            com.yunke.rpa.api.By v0_4 = v6_5.listIterator(v6_5.size());
                                            while (v0_4.hasPrevious()) {
                                                com.yunke.rpa.uni.UiObject v2_4 = ((com.yunke.rpa.uni.UiObject) v0_4.previous());
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(v2_4.getText(), "添加")) {
                                                    v2_4.r0(0, 1);
                                                    com.yunke.rpa.api.By.a.P0(1500);
                                                    return 1;
                                                }
                                            }
                                            throw new java.util.NoSuchElementException("List contains no element matching the predicate.");
                                        } else {
                                            com.yunke.helper.script.wework.WeworkAddWechatFriend.d = (v7_2 - 1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    v5++;
                } else {
                    return 0;
                }
            }
            if (!v0_1.D0(0, 1)) {
                com.yunke.util.LogUtils.a.c("----当前到达上线---");
            } else {
                com.yunke.rpa.api.By.a.P0(1300);
                return com.yunke.helper.script.wework.WeworkAddWechatFriend.a.e();
            }
        }
        return 0;
    }

    public final boolean f(com.yunke.rpa.uni.UiObject p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "point");
        if (p2.l().right < (p3 / 2)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean g(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "message");
        com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
        v0_1.P0(2000);
        boolean v3_1 = v0_1.q("TextView").n0("对方同时使用微信和企业微信").P(500);
        if (!v3_1) {
            return this.b(p8);
        } else {
            v3_1.l();
            int v4_2 = new android.graphics.Rect();
            v3_1.getBoundsInScreen(v4_2);
            v0_1.s0((v4_2.left + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 50)), (v4_2.bottom + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 80)), 0, 1);
            if (!com.yunke.helper.script.Script.a.h()) {
                v0_1.P0(2000);
                return this.b(p8);
            } else {
                return 0;
            }
        }
    }

    public final boolean h(String p11, int p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "message");
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_WEWORK_ADD_WECHAT_FRIEND");
        com.yunke.util.LogUtils v0_2 = com.yunke.util.LogUtils.a;
        int v1_6 = new StringBuilder();
        v1_6.append("---message");
        v1_6.append(p11);
        v1_6.append("--sleepTime");
        v1_6.append(p12);
        v1_6.append("--startIndex:");
        v1_6.append(p13);
        v0_2.c(v1_6.toString());
        if (p13 > null) {
            com.yunke.helper.script.wework.WeworkAddWechatFriend.d = p13;
        }
        com.yunke.helper.script.wework.WeworkAddWechatFriend.b = new java.util.ArrayList();
        if (p12 > null) {
            com.yunke.helper.script.wework.WeworkAddWechatFriend.c = (p12 * 1000);
        }
        String v13_6 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_6, "mContext");
        com.yunke.util.LogUtils v12_8 = com.yunke.helper.utils.AppUtils.a.k(v13_6);
        String v13_7 = com.yunke.helper.script.Script.a;
        int v1_3 = v13_7.n();
        int v2_3 = new StringBuilder();
        v2_3.append("已装版本：企业微信V");
        v2_3.append(v12_8);
        com.yunke.util.j.a(v1_3, v2_3.toString());
        if (com.yunke.helper.script.util.WeworkScriptUtil.a0(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 1, 0)) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在执行，请勿操作");
            if (!v13_7.h()) {
                if (this.c()) {
                    com.yunke.util.LogUtils v12_16 = com.yunke.rpa.api.By.a;
                    v12_16.P0(1500);
                    String v7_2 = com.yunke.rpa.uni.BySelector.Q(v12_16.q("TextView").n0("从微信好友中添加"), 0, 1, 0);
                    if (v7_2 != null) {
                        v7_2.r0(0, 1);
                    }
                    v12_16.P0(1500);
                    if (com.yunke.rpa.uni.BySelector.Q(v12_16.q("TextView").r0("无法获取微信好友"), 0, 1, 0) == null) {
                        if (!v13_7.h()) {
                            v12_16.P0(1500);
                            while (this.e()) {
                                if (!this.g(p11)) {
                                    com.yunke.util.LogUtils.a.c("----提交失败");
                                } else {
                                    com.yunke.util.LogUtils.a.c("----提交成功");
                                    if (com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.R0("需要微信授权"), 0, 1, 0) == null) {
                                        this.a();
                                    } else {
                                        com.yunke.util.j.d("---需要微信授权，直接结束");
                                        return 0;
                                    }
                                }
                            }
                            com.yunke.util.LogUtils.a.c("--正常结束任务---");
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        v0_2.c("-----权限有问题，直接结束---");
                        return 0;
                    }
                } else {
                    v0_2.c("---点击右上角失败");
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
