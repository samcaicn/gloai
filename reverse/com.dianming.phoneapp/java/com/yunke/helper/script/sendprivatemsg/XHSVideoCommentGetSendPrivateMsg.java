package com.yunke.helper.script.sendprivatemsg;
public final class XHSVideoCommentGetSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg a;
    private static java.util.List b;
    private static java.util.List c;
    private static java.util.List d;
    private static com.yunke.repository.model.TiktokSendActionModel e;
    private static com.yunke.repository.model.WechatVideoCommentTaskModel f;
    private static int g;
    private static boolean h;
    private static int i;
    private static String j;
    private static String k;
    private static int l;
    private static boolean m;
    public static final int n;

    static XHSVideoCommentGetSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.b = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.c = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.d = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.g = 50;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.j = "";
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.k = "";
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.n = 8;
        return;
    }

    private XHSVideoCommentGetSendPrivateMsg()
    {
        return;
    }

    private final boolean A(com.yunke.repository.db.table.AppInstanceModel p33)
    {
        void v0_0 = this;
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入评论列表");
        while(true) {
            String v2_4 = 0;
            if (!v0_0.b()) {
                void v0_1 = v0_0.M(1000);
                int v1_1 = 1;
                String v5_0 = 0;
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.y(v0_1, 0, 1, 0);
                if (!v0_1.I()) {
                    if (!v0_1.q()) {
                        int v6_2 = com.yunke.helper.script.Script.a;
                        com.yunke.util.j.a(v6_2.n(), "进入");
                        com.yunke.rpa.uni.UiObject v7_1 = v0_1.e();
                        if (v7_1 != null) {
                            int v8_1 = v7_1.p();
                            int v6_3 = v6_2.n();
                            String v9_4 = new StringBuilder();
                            v9_4.append("进入消息列表---");
                            v9_4.append(v8_1);
                            com.yunke.util.j.a(v6_3, v9_4.toString());
                            if (v8_1 != 0) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读评论");
                                int v6_6 = 0;
                                while (v6_6 < v8_1) {
                                    if (!v0_1.b()) {
                                        if (!v0_1.q()) {
                                            int v18_0;
                                            String v9_18 = v7_1.o(v6_6);
                                            if (v9_18 != null) {
                                                if (v9_18.isVisibleToUser()) {
                                                    String v10_6 = com.yunke.rpa.api.By.a;
                                                    com.yunke.rpa.api.By v12_14 = v9_18.N(v10_6.q("android.widget.TextView").n0("查看历史消息").w0(v1_1));
                                                    if (v12_14 == null) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表继续");
                                                        String v10_8 = v9_18.I(v10_6.q("android.widget.TextView"));
                                                        if ((v10_8 != null) && ((!v10_8.isEmpty()) && (v10_8.size() >= 3))) {
                                                            com.yunke.rpa.api.By v12_20 = new java.util.ArrayList();
                                                            String v10_9 = v10_8.iterator();
                                                            while (v10_9.hasNext()) {
                                                                String v15_5 = ((com.yunke.rpa.uni.UiObject) v10_9.next()).Q0();
                                                                if (!android.text.TextUtils.isEmpty(v15_5)) {
                                                                    v12_20.add(v15_5);
                                                                }
                                                            }
                                                            if ((!v12_20.isEmpty()) && (v12_20.size() >= 3)) {
                                                                String v10_2 = ((String) v12_20.get(v2_4));
                                                                int v14_0 = v12_20.size();
                                                                String v15_0 = v2_4;
                                                                while (v15_0 < v14_0) {
                                                                    com.yunke.repository.db.table.AppInstanceModel v4_1 = ((String) v12_20.get(v15_0));
                                                                    int v17_0 = v2_4;
                                                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v4_1, "评论了你的笔记")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v4_1, "回复了你的评论"))) {
                                                                        v15_0++;
                                                                        v2_4 = v17_0;
                                                                    }
                                                                    if (v15_0 == -1) {
                                                                        v18_0 = v1_1;
                                                                        if (v6_6 == (v8_1 - 1)) {
                                                                            if (v0_1.G(v7_1)) {
                                                                                if (!v0_1.b()) {
                                                                                    v0_0 = v0_1.M(1000);
                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                                return v18_0;
                                                                            } else {
                                                                                return v18_0;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        String v2_5 = (v15_0 + 1);
                                                                        String v3_2 = v12_20.size();
                                                                        com.yunke.repository.db.table.AppInstanceModel v4_2 = v2_5;
                                                                        while (v4_2 < v3_2) {
                                                                            String v5_1 = ((String) v12_20.get(v4_2));
                                                                            if (!v0_1.s(v5_1)) {
                                                                                v4_2++;
                                                                            }
                                                                            if (v2_5 < v12_20.size()) {
                                                                                v5_1 = ((String) v12_20.get(v2_5));
                                                                            }
                                                                            String v2_8;
                                                                            String v15_1 = (v15_0 + 2);
                                                                            if (v15_1 >= v12_20.size()) {
                                                                                v2_8 = "";
                                                                            } else {
                                                                                v2_8 = ((String) v12_20.get(v15_1));
                                                                            }
                                                                            if (v2_8.length() > 0) {
                                                                                v2_8 = kotlin.text.StringsKt.trim(new kotlin.text.Regex("\\[视频\\]").replace(new kotlin.text.Regex("\\[表情\\]").replace(new kotlin.text.Regex("\\[图片\\]").replace(v2_8, ""), ""), "")).toString();
                                                                            }
                                                                            String v3_11 = com.yunke.helper.script.Script.a;
                                                                            com.yunke.repository.db.table.AppInstanceModel v4_6 = v3_11.n();
                                                                            com.yunke.rpa.api.By v12_1 = new StringBuilder();
                                                                            v12_1.append("id===-----");
                                                                            v12_1.append(v10_2);
                                                                            v12_1.append("=====");
                                                                            v12_1.append(v5_1);
                                                                            v12_1.append("=====");
                                                                            v12_1.append(v2_8);
                                                                            com.yunke.util.j.a(v4_6, v12_1.toString());
                                                                            if (!v0_1.b()) {
                                                                                com.yunke.repository.db.table.AppInstanceModel v4_8 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.f;
                                                                                if (v4_8 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                                    v4_8 = 0;
                                                                                }
                                                                                if ((v4_8.getFilterEnabled() != v1_1) || (v0_1.c(com.yunke.common.util.DateUtils.a.b(v5_1)) < v1_1)) {
                                                                                    if ((!android.text.TextUtils.isEmpty(v10_2)) && ((!android.text.TextUtils.isEmpty(v2_8)) && (!kotlin.text.StringsKt.contains$default(v2_8, "原评论已删除", v17_0, 2, 0)))) {
                                                                                        com.yunke.repository.db.table.AppInstanceModel v4_18 = v3_11.n();
                                                                                        com.yunke.rpa.api.By v12_5 = new StringBuilder();
                                                                                        v12_5.append("进入消息列表---index---");
                                                                                        v12_5.append(v6_6);
                                                                                        v12_5.append("---");
                                                                                        v12_5.append(v8_1);
                                                                                        v12_5.append("---");
                                                                                        v12_5.append(v10_2);
                                                                                        v12_5.append("---");
                                                                                        v12_5.append(v5_1);
                                                                                        v12_5.append("--");
                                                                                        v12_5.append(v2_8);
                                                                                        com.yunke.util.j.a(v4_18, v12_5.toString());
                                                                                        if (!v0_1.b()) {
                                                                                            com.yunke.repository.db.table.AppInstanceModel v4_20 = com.yunke.helper.ui.windows.Windows.a;
                                                                                            v4_20.d0(0);
                                                                                            void v0_2 = v0_1.M(1000);
                                                                                            if (android.text.TextUtils.isEmpty(v5_1)) {
                                                                                                int v20_0 = (v9_18.l().right - ((v9_18.l().right - v9_18.l().left) / 20));
                                                                                                int v21_0 = (v9_18.l().top + ((v9_18.l().bottom - v9_18.l().top) / 2));
                                                                                                com.yunke.rpa.api.By.t0(com.yunke.rpa.api.By.a, v20_0, v21_0, 0, 0, 8, 0);
                                                                                                int v1_8 = v20_0;
                                                                                                String v5_12 = v21_0;
                                                                                                String v9_2 = v3_11.n();
                                                                                                StringBuilder v11_3 = new StringBuilder();
                                                                                                v11_3.append("点击列表坐标---index---x==");
                                                                                                v11_3.append(v1_8);
                                                                                                v11_3.append("---y==");
                                                                                                v11_3.append(v5_12);
                                                                                                com.yunke.util.j.a(v9_2, v11_3.toString());
                                                                                            } else {
                                                                                                int v1_11;
                                                                                                com.yunke.rpa.api.By v12_9 = com.yunke.rpa.api.By.a;
                                                                                                String v5_15 = v9_18.N(v12_9.q("android.widget.TextView").o0(v5_1).w0(v1_1));
                                                                                                if (v5_15 == null) {
                                                                                                    v1_11 = 0;
                                                                                                } else {
                                                                                                    com.yunke.rpa.uni.UiObject.s0(v5_15, 0, 0, 2, 0);
                                                                                                    v1_11 = kotlin.Unit.INSTANCE;
                                                                                                }
                                                                                                if (v1_11 == 0) {
                                                                                                    int v20_1 = (v9_18.l().right - ((v9_18.l().right - v9_18.l().left) / 20));
                                                                                                    int v21_1 = (v9_18.l().top + ((v9_18.l().bottom - v9_18.l().top) / 2));
                                                                                                    com.yunke.rpa.api.By.t0(v12_9, v20_1, v21_1, 0, 0, 8, 0);
                                                                                                    int v1_17 = v20_1;
                                                                                                    String v5_24 = v21_1;
                                                                                                    String v9_7 = v3_11.n();
                                                                                                    StringBuilder v11_10 = new StringBuilder();
                                                                                                    v11_10.append("点击列表坐标---index---x==");
                                                                                                    v11_10.append(v1_17);
                                                                                                    v11_10.append("---y==");
                                                                                                    v11_10.append(v5_24);
                                                                                                    com.yunke.util.j.a(v9_7, v11_10.toString());
                                                                                                }
                                                                                            }
                                                                                            v0_1 = v0_2.M(1000);
                                                                                            v4_20.d0(1);
                                                                                            int v1_20 = new com.yunke.repository.model.WechatVideoCommentSimpleRecordModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                                                                                            v1_20.setTaskKey(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.k);
                                                                                            v1_20.setPlatform("xhs");
                                                                                            int v14_11 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e;
                                                                                            if (v14_11 == 0) {
                                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                v14_11 = 0;
                                                                                            }
                                                                                            v1_20.setThirdUserId(v14_11.getId());
                                                                                            int v14_12 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e;
                                                                                            if (v14_12 == 0) {
                                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                v14_12 = 0;
                                                                                            }
                                                                                            v1_20.setThirdUserNickName(v14_12.getName());
                                                                                            if (v0_1.S(p33, v1_20, v10_2, v2_8)) {
                                                                                                if (!v0_1.b()) {
                                                                                                    v0_1.w();
                                                                                                    if (v6_6 == (v8_1 - 1)) {
                                                                                                        if (v0_1.G(v7_1)) {
                                                                                                            int v1_25 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.i;
                                                                                                            if (v1_25 < 2) {
                                                                                                            } else {
                                                                                                                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.i = (v1_25 - 1);
                                                                                                            }
                                                                                                        } else {
                                                                                                            return 1;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    return 0;
                                                                                                }
                                                                                            } else {
                                                                                                com.yunke.util.j.a(v3_11.n(), "限制了，下次再进");
                                                                                                return 0;
                                                                                            }
                                                                                        } else {
                                                                                            return 0;
                                                                                        }
                                                                                    } else {
                                                                                        if (v6_6 == (v8_1 - 1)) {
                                                                                            if (v0_1.G(v7_1)) {
                                                                                            } else {
                                                                                                return 1;
                                                                                            }
                                                                                            v6_6++;
                                                                                            v1_1 = v18_0;
                                                                                            v2_4 = 0;
                                                                                            v5_0 = 0;
                                                                                        }
                                                                                    }
                                                                                    v18_0 = 1;
                                                                                } else {
                                                                                    com.yunke.util.j.a(v3_11.n(), "时间不符");
                                                                                    return v1_1;
                                                                                }
                                                                            } else {
                                                                                return v17_0;
                                                                            }
                                                                        }
                                                                        v5_1 = "";
                                                                    }
                                                                }
                                                                v17_0 = v2_4;
                                                                v15_0 = -1;
                                                            } else {
                                                                v18_0 = v1_1;
                                                                if (v6_6 == (v8_1 - 1)) {
                                                                    if (v0_1.G(v7_1)) {
                                                                        break;
                                                                    }
                                                                    return v18_0;
                                                                }
                                                            }
                                                        } else {
                                                            v18_0 = v1_1;
                                                            if (v6_6 == (v8_1 - 1)) {
                                                                if (v0_1.G(v7_1)) {
                                                                    break;
                                                                }
                                                                return v18_0;
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject.s0(v12_14, v2_4, v2_4, 2, v5_0);
                                                        v0_1 = v0_1.M(1500);
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表点击查看历史消息");
                                                        if (v6_6 != (v8_1 - 1)) {
                                                            v18_0 = v1_1;
                                                        } else {
                                                            if (v0_1.G(v7_1)) {
                                                                break;
                                                            }
                                                            return v1_1;
                                                        }
                                                    }
                                                } else {
                                                    if (v6_6 != (v8_1 - 1)) {
                                                    } else {
                                                        if (v0_1.G(v7_1)) {
                                                            break;
                                                        }
                                                        return v1_1;
                                                    }
                                                }
                                            } else {
                                                if (v6_6 != (v8_1 - 1)) {
                                                } else {
                                                    if (v0_1.G(v7_1)) {
                                                        break;
                                                    }
                                                    return v1_1;
                                                }
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    } else {
                                        return v2_4;
                                    }
                                }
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
                    return 1;
                }
            } else {
                return 0;
            }
        }
        return v18_0;
    }

    static synthetic boolean B(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.A(p1);
    }

    private final void C(String p2)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p2);
        return;
    }

    private final void D()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final boolean E(String p5)
    {
        String v0_0 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.f;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        String v0_3 = v0_0.getReplyScope();
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            return kotlin.text.StringsKt.contains$default(v0_3, p5, 0, 2, 0);
        } else {
            return kotlin.jvm.internal.Intrinsics.areEqual(p5, "1");
        }
    }

    private final void F()
    {
        int v0_2 = kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(1, 5), kotlin.random.Random.Default);
        int v1_4 = com.yunke.helper.script.Script.a.n();
        void v2_1 = new StringBuilder();
        v2_1.append("随机滑动次数: ");
        v2_1.append(v0_2);
        com.yunke.util.j.a(v1_4, v2_1.toString());
        int v1_1 = 0;
        while (v1_1 < v0_2) {
            void v2_4 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.a;
            if (v2_4.b()) {
                break;
            }
            com.yunke.helper.accessibility.n.k1(500, (com.blankj.utilcode.util.g1.g() + -400), 300, Boolean.FALSE, Boolean.FALSE);
            long v3_5 = com.yunke.helper.script.Script.a.n();
            v1_1++;
            String v4_2 = new StringBuilder();
            v4_2.append("完成第 ");
            v4_2.append(v1_1);
            v4_2.append(" 次滑动");
            com.yunke.util.j.a(v3_5, v4_2.toString());
            v2_4.M(2000);
        }
        return;
    }

    private final boolean G(com.yunke.rpa.uni.UiObject p4)
    {
        return com.yunke.rpa.uni.UiObject.E0(p4, 0, 0, 2, 0);
    }

    private final boolean I()
    {
        if ((!com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.b.isEmpty()) && (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.b.size() >= com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.g)) {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            v0_2.addAll(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.b);
            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.b.clear();
            this.z(v0_2);
            this.M(3000);
        }
        return 0;
    }

    private final void M(long p4)
    {
        com.yunke.rpa.api.By.a.P0(kotlin.ranges.RangesKt.coerceAtLeast((p4 + ((long) kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 2000), kotlin.random.Random.Default))), 500));
        return;
    }

    public static synthetic boolean O(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.N(p1, p2);
    }

    private final boolean P(com.yunke.repository.db.table.AppInstanceModel p6)
    {
        this.D();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.b.clear();
        if (!this.b()) {
            if (p6 != null) {
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", p6.getIndex());
                this.o();
            } else {
                int v4_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
                com.yunke.helper.script.util.XhsScriptUtil.a.i(v4_1);
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                this.o();
            }
            int v3_3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "mContext");
            boolean v0_2 = com.yunke.helper.utils.AppUtils.a.l(v3_3);
            String v2_1 = new StringBuilder();
            v2_1.append("已装版本：小红书V");
            v2_1.append(v0_2);
            this.C(v2_1.toString());
            boolean v0_4 = com.yunke.helper.script.util.WeworkScriptUtil.a;
            v0_4.l();
            this.M(2000);
            if (!this.b()) {
                if (com.yunke.helper.script.XhsExtensionGuestScript.v0(com.yunke.helper.script.XhsExtensionGuestScript.a, 0, 1, 0)) {
                    v0_4.s();
                    if (!this.b()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                        if (!android.text.TextUtils.isEmpty(this.i().getId())) {
                            if (!this.b()) {
                                this.u();
                                if ((this.U()) || (this.U())) {
                                    if (!this.b()) {
                                        if (this.R()) {
                                            if (!this.b()) {
                                                if (!this.I()) {
                                                    this.A(p6);
                                                    return 1;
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean Q(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.P(p1);
    }

    private final boolean R()
    {
        this.M(1500);
        void v0_1 = com.yunke.rpa.api.By.a;
        String v1_0 = v0_1.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(1000);
        if (v1_0 != null) {
            String v1_5;
            this.V(v1_0);
            String v1_4 = v0_1.q("android.widget.RelativeLayout").z("评论和@").P(3000);
            if (v1_4 == null) {
                v1_5 = 0;
            } else {
                if ((!v1_4.isClickable()) || (!v1_4.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(v1_4, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v1_4, 0, 0, 2, 0);
                }
                long v8_3 = com.yunke.helper.script.Script.a.n();
                String v1_7 = v1_4.F();
                StringBuilder v9_1 = new StringBuilder();
                v9_1.append("点击评论和@按钮---");
                v9_1.append(v1_7);
                com.yunke.util.j.a(v8_3, v9_1.toString());
                v1_5 = kotlin.Unit.INSTANCE;
            }
            if (v1_5 != null) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入了评论和@按钮页面");
                this.M(2000);
                void v0_5 = v0_1.q("android.widget.TextView").n0("查看历史消息").w0(1).P(1000);
                if (v0_5 != 0) {
                    com.yunke.rpa.uni.UiObject.s0(v0_5, 0, 0, 2, 0);
                    com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.a.M(1000);
                }
                return 1;
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到评论和@按钮");
                return 0;
            }
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到列表01");
            return 0;
        }
    }

    private final boolean S(com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p4, String p5, String p6)
    {
        String v3_3 = com.yunke.helper.script.Script.a.n();
        int v0_3 = new StringBuilder();
        v0_3.append("进入详情页---");
        v0_3.append(p5);
        com.yunke.util.j.a(v3_3, v0_3.toString());
        p4.setThirdFriendNickName(p5);
        this.M(3500);
        if (!com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.y(this, 0, 1, 0)) {
            this.k("", p6, p4);
            return 1;
        } else {
            return 0;
        }
    }

    static synthetic boolean T(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = 0;
        }
        return p0.S(p1, p2, p3, p4);
    }

    private final boolean U()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.y(this, 0, 1, 0);
        com.yunke.rpa.uni.UiObject v3_4 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").z("消息").w0(1).P(1000);
        if (v3_4 != null) {
            com.yunke.rpa.uni.UiObject.s0(v3_4, 0, 0, 2, 0);
            this.M(1000);
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean V(com.yunke.rpa.uni.UiObject p6)
    {
        int v0 = 0;
        while (this.v(p6)) {
            v0++;
            this.M(500);
            if (v0 >= 10) {
                return 1;
            }
        }
        return 1;
    }

    private final void a(String p2)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.c.add(p2);
        if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.c.size() > 1000) {
            java.util.List v2_5 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.c;
            com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.c = kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.drop(v2_5, (v2_5.size() / 2)));
        }
        return;
    }

    private final boolean b()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.l;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.l = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final int c(String p7)
    {
        int v0_0 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.f;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        int v0_2 = v0_0.getTimeFilterDays();
        int v1_2 = com.yunke.helper.script.Script.a.n();
        long v2_1 = new StringBuilder();
        v2_1.append("当前获取的时间");
        v2_1.append(p7);
        v2_1.append("---");
        v2_1.append(v0_2);
        com.yunke.util.j.a(v1_2, v2_1.toString());
        if (v0_2 > 0) {
            int v7_2 = ((int) ((System.currentTimeMillis() - com.blankj.utilcode.util.p1.X0(p7)) / ((long) 86400000)));
            if (v7_2 >= 0) {
                if (v7_2 < v0_2) {
                    return 0;
                } else {
                    return 2;
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final boolean d()
    {
        if (com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("图片,第").w0(1).P(1000) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private final com.yunke.rpa.uni.UiObject e()
    {
        this.M(1000);
        com.yunke.rpa.uni.UiObject v0_1 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v0_1 != null) && (!v0_1.isEmpty())) {
            com.yunke.rpa.uni.UiObject v0_4;
            int v3_1 = v0_1.size();
            if (v3_1 == 1) {
                v0_4 = ((com.yunke.rpa.uni.UiObject) v0_1.get(0));
            } else {
                if (v3_1 == 2) {
                    v0_4 = ((com.yunke.rpa.uni.UiObject) v0_1.get(0));
                } else {
                    v0_4 = 0;
                }
            }
            if (v0_4 != null) {
                return v0_4;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void g()
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.h = 0;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.c.clear();
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.d.clear();
        String v0_12 = com.yunke.common.utils.b0.h("key_xhs_video_comment_history", "");
        if (!android.text.TextUtils.isEmpty(v0_12)) {
            String v0_3 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_12, new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg$getHistory$fromJson$1().getType()));
            if ((v0_3 != null) && (!v0_3.isEmpty())) {
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.c.addAll(v0_3);
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.h = 1;
            }
        }
        String v0_5 = com.yunke.common.utils.b0.h("key_xhs_combined_video_comment_history", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            String v0_8 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_5, new com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg$getHistory$fromCombined$1().getType()));
            if ((v0_8 != null) && (!v0_8.isEmpty())) {
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.d.addAll(v0_8);
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.h = 1;
            }
        }
        String v0_10 = com.yunke.helper.script.Script.a.n();
        java.util.List v1_6 = com.yunke.util.GsonUtils.a.d(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.c);
        java.util.List v2_10 = new StringBuilder();
        v2_10.append("记录---");
        v2_10.append(v1_6);
        com.yunke.util.j.a(v0_10, v2_10.toString());
        return;
    }

    private final String h()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        boolean v1_1 = v0_0.q("android.widget.FrameLayout").z("图片,第").w0(1).P(1000);
        if (v1_1) {
            String v0_3 = com.yunke.rpa.uni.BySelector.G(v0_0.n(0, v1_1.l().bottom, com.blankj.utilcode.util.g1.d(), com.blankj.utilcode.util.g1.c()).m("TextView"), 0, 1, 0);
            if ((v0_3 != null) && (!v0_3.isEmpty())) {
                String v0_6 = ((com.yunke.rpa.uni.UiObject) v0_3.get(0)).getText();
                if (!android.text.TextUtils.isEmpty(v0_6)) {
                    return String.valueOf(v0_6);
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    private final com.yunke.repository.model.TiktokSendActionModel i()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        com.yunke.repository.model.TiktokSendActionModel v1_18 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
        if ((v1_18 != null) && (v1_18.length() != 0)) {
            com.yunke.repository.model.TiktokSendActionModel v1_20 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e;
            if (v1_20 != null) {
                return v1_20;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                return 0;
            }
        } else {
            String v9_7;
            void v0_1 = this.M(2500);
            com.yunke.helper.script.XhsExtensionGuestScript.a.W();
            com.yunke.repository.model.TiktokSendActionModel v1_22 = com.yunke.rpa.api.By.a;
            long v4_10 = v1_22.D("头像,").P(3000);
            int v5_6 = com.yunke.helper.script.Script.a;
            String v6_7 = v5_6.n();
            int v7_1 = 0;
            String v8_0 = 1;
            if (v4_10 == 0) {
                v9_7 = 0;
            } else {
                v9_7 = 1;
            }
            StringBuilder v10_2;
            if (v4_10 == 0) {
                v10_2 = 0;
            } else {
                v10_2 = v4_10.l();
            }
            String v11_4 = new StringBuilder();
            v11_4.append("userAvatarNode!=null ");
            v11_4.append(v9_7);
            v11_4.append(" bounds=");
            v11_4.append(v10_2);
            com.yunke.util.j.a(v6_7, v11_4.toString());
            if (v4_10 != 0) {
                com.yunke.repository.model.TiktokSendActionModel v1_2 = com.yunke.rpa.uni.BySelector.G(v1_22.n(v4_10.l().right, v4_10.l().top, com.blankj.utilcode.util.g1.d(), v4_10.l().bottom).m("TextView"), 0, 1, 0);
                int v5_1 = v5_6.n();
                if (v1_2 == null) {
                    v8_0 = 0;
                }
                String v6_1 = new StringBuilder();
                v6_1.append("tvArray!=null ");
                v6_1.append(v8_0);
                com.yunke.util.j.a(v5_1, v6_1.toString());
                if ((v1_2 != null) && (!v1_2.isEmpty())) {
                    int v5_3 = v1_2.size();
                    String v6_4 = "";
                    while (v7_1 < v5_3) {
                        if (!v0_1.b()) {
                            String v8_3 = com.yunke.helper.script.Script.a.n();
                            String v9_3 = ((com.yunke.rpa.uni.UiObject) v1_2.get(v7_1)).Q0();
                            StringBuilder v10_1 = new StringBuilder();
                            v10_1.append("tvArray[");
                            v10_1.append(v7_1);
                            v10_1.append("] ");
                            v10_1.append(v9_3);
                            v10_1.append(" ");
                            com.yunke.util.j.a(v8_3, v10_1.toString());
                            if (v7_1 == 0) {
                                v6_4 = ((com.yunke.rpa.uni.UiObject) v1_2.get(v7_1)).Q0();
                            }
                            v7_1++;
                        } else {
                            com.yunke.repository.model.TiktokSendActionModel v1_14 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e;
                            if (v1_14 != null) {
                                return v1_14;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                return 0;
                            }
                        }
                    }
                    com.yunke.repository.model.TiktokSendActionModel v1_9;
                    com.yunke.repository.model.TiktokSendActionModel v1_6 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号：").P(2000);
                    if (v1_6 == null) {
                        v1_9 = 0;
                    } else {
                        com.yunke.repository.model.TiktokSendActionModel v1_7 = v1_6.Q0();
                        if (v1_7 == null) {
                        } else {
                            com.yunke.repository.model.TiktokSendActionModel v1_8 = v1_7.substring(5);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "this as java.lang.String).substring(startIndex)");
                            if (v1_8 == null) {
                            } else {
                                v1_9 = kotlin.text.StringsKt.trim(v1_8).toString();
                            }
                        }
                    }
                    com.yunke.repository.model.TiktokSendActionModel v1_11 = String.valueOf(v1_9);
                    long v4_5 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e;
                    if (v4_5 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                        v4_5 = 0;
                    }
                    v4_5.setId(v1_11);
                    com.yunke.repository.model.TiktokSendActionModel v1_12 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e;
                    if (v1_12 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                        v1_12 = 0;
                    }
                    v1_12.setName(v6_4);
                    v0_1.M(1000);
                    com.yunke.repository.model.TiktokSendActionModel v1_13 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e;
                    if (v1_13 != null) {
                        return v1_13;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                        return 0;
                    }
                } else {
                    com.yunke.repository.model.TiktokSendActionModel v1_15 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e;
                    if (v1_15 != null) {
                        return v1_15;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                        return 0;
                    }
                }
            } else {
                com.yunke.repository.model.TiktokSendActionModel v1_16 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e;
                if (v1_16 != null) {
                    return v1_16;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    return 0;
                }
            }
        }
    }

    private final boolean k(String p8, String p9, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p10)
    {
        p10.setComment(p9);
        if (!this.b()) {
            String v3_2;
            String v8_8 = this.m(p10);
            String v1_4 = ((String) v8_8.component1());
            String v8_6 = ((Boolean) v8_8.component2()).booleanValue();
            com.yunke.helper.script.Script v2 = com.yunke.helper.script.Script.a;
            String v3_0 = v2.n();
            boolean v4_1 = new StringBuilder();
            v4_1.append("videoName===");
            v4_1.append(v1_4);
            v4_1.append("---isAuthor===");
            v4_1.append(v8_6);
            com.yunke.util.j.a(v3_0, v4_1.toString());
            if (!android.text.TextUtils.isEmpty(v1_4)) {
                v3_2 = String.valueOf(v1_4);
            } else {
                v3_2 = "";
            }
            p10.setVideoName(v3_2);
            String v3_3 = p10.getThirdFriendNickName();
            boolean v4_3 = p10.getVideoName();
            String v5_3 = new StringBuilder();
            v5_3.append(v3_3);
            v5_3.append(p9);
            v5_3.append(v4_3);
            String v3_4 = v5_3.toString();
            if (!com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.d.contains(v3_4)) {
                String v9_7 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.c.contains(v3_4);
                if ((!com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.c.isEmpty()) && (v9_7 != null)) {
                    com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.i = (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.i + 1);
                } else {
                    com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.i = 0;
                    if ((v1_4 == null) || (!this.r(v8_6))) {
                        String v9_9 = v2.n();
                        StringBuilder v0_3 = p10.getThirdFriendNickName();
                        StringBuilder v10_4 = p10.getComment();
                        String v1_2 = new StringBuilder();
                        v1_2.append(v0_3);
                        v1_2.append("--");
                        v1_2.append(v10_4);
                        v1_2.append("不在回复范围内或未获取到标题 isAuthor=");
                        v1_2.append(v8_6);
                        com.yunke.util.j.a(v9_9, v1_2.toString());
                    } else {
                        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.b.add(p10);
                        String v8_13 = v2.n();
                        String v9_11 = com.yunke.util.GsonUtils.a.d(p10);
                        StringBuilder v0_5 = new StringBuilder();
                        v0_5.append("获取内容实体---");
                        v0_5.append(v9_11);
                        com.yunke.util.j.a(v8_13, v0_5.toString());
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("获取评论完成");
                        String v8_2 = v2.n();
                        String v9_2 = p10.getThirdFriendNickName();
                        StringBuilder v10_2 = new StringBuilder();
                        v10_2.append(v9_2);
                        v10_2.append("获取消息完成");
                        com.yunke.util.j.a(v8_2, v10_2.toString());
                    }
                    this.a(v3_4);
                }
                return 1;
            } else {
                String v8_5 = v2.n();
                StringBuilder v10_3 = p10.getThirdFriendNickName();
                StringBuilder v0_1 = new StringBuilder();
                v0_1.append("组合脚本已处理，忽略：");
                v0_1.append(v10_3);
                v0_1.append("--");
                v0_1.append(p9);
                com.yunke.util.j.a(v8_5, v0_1.toString());
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final kotlin.Pair m(com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p11)
    {
        int v6_0;
        Boolean v0_0 = p11.getThirdUserNickName();
        kotlin.Pair v1_1 = com.yunke.helper.accessibility.n.O("com.xingin.xhs:id/nickNameTV");
        String v2_2 = com.yunke.helper.accessibility.n.O("com.xingin.xhs:id/moreOperateIV");
        int v3_0 = com.yunke.helper.script.Script.a.n();
        int v5 = 0;
        if (v1_1 != null) {
            v6_0 = 0;
        } else {
            v6_0 = 1;
        }
        long v7_0;
        if (v2_2 != null) {
            v7_0 = 0;
        } else {
            v7_0 = 1;
        }
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("getVideoName----");
        v8_1.append(v6_0);
        v8_1.append("--====--");
        v8_1.append(v7_0);
        com.yunke.util.j.a(v3_0, v8_1.toString());
        if ((v1_1 != null) || (v2_2 != null)) {
            if (v1_1 == null) {
                return new kotlin.Pair(0, Boolean.FALSE);
            } else {
                kotlin.Pair v1_3;
                kotlin.Pair v1_2 = v1_1.getText();
                if (v1_2 == null) {
                    v1_3 = "";
                } else {
                    v1_3 = v1_2.toString();
                    if (v1_3 == null) {
                    }
                }
                Boolean v0_2 = kotlin.jvm.internal.Intrinsics.areEqual(v0_0, v1_3);
                if ((v0_2 == null) && (v1_3.length() > 0)) {
                    p11.setVideoOwnerNickName(v1_3);
                }
                if (this.r(v0_2)) {
                    this.p();
                    do {
                        kotlin.Pair v11_4 = this.h();
                        if (android.text.TextUtils.isEmpty(v11_4)) {
                            this.M(500);
                            v5++;
                            if ((v5 != 1) || (!android.text.TextUtils.isEmpty(v11_4))) {
                            } else {
                                return new kotlin.Pair("", Boolean.valueOf(v0_2));
                            }
                        } else {
                            return new kotlin.Pair(v11_4, Boolean.valueOf(v0_2));
                        }
                    } while(v5 < 2);
                    return new kotlin.Pair(0, Boolean.valueOf(v0_2));
                } else {
                    return new kotlin.Pair(0, Boolean.valueOf(v0_2));
                }
            }
        } else {
            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
            kotlin.Pair v11_12 = this.n(p11);
            this.t();
            return v11_12;
        }
    }

    private final kotlin.Pair n(com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p17)
    {
        void v0 = this;
        kotlin.Pair v1_4 = p17.getThirdUserNickName();
        Boolean v2_3 = this.E("2");
        int v4 = 0;
        do {
            String v6_0;
            v0 = v0.M(2500);
            int v5_0 = 1;
            v4++;
            String v6_2 = com.yunke.helper.accessibility.n.O("com.xingin.xhs:id/matrixNickNameView");
            String v7 = "";
            if (v6_2 == null) {
                v6_0 = "";
            } else {
                String v6_3 = v6_2.getText();
                if (v6_3 == null) {
                } else {
                    v6_0 = v6_3.toString();
                    if (v6_0 == null) {
                    }
                }
            }
            int v10_3;
            String v8_3 = com.yunke.rpa.api.By.a;
            int v10_0 = v8_3.q("android.widget.Button");
            int v11_1 = new StringBuilder();
            v11_1.append("作者");
            v11_1.append(v1_4);
            if (v10_0.z(v11_1.toString()).P(1000) == null) {
                v10_3 = 0;
            } else {
                v10_3 = 1;
            }
            int v11_3 = com.yunke.helper.script.Script.a;
            String v15 = v11_3.n();
            com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v3_3 = new StringBuilder();
            v3_3.append("getVideoTitle----type===");
            v3_3.append(v10_3);
            com.yunke.util.j.a(v15, v3_3.toString());
            if ((v10_3 != 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v6_0, v1_4))) {
                v5_0 = v10_3;
            } else {
                com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v3_6 = v11_3.n();
                int v10_5 = new StringBuilder();
                v10_5.append("getVideoTitle----type2222===");
                v10_5.append(1);
                com.yunke.util.j.a(v3_6, v10_5.toString());
            }
            if (v5_0 == 0) {
                if (v6_0.length() <= 0) {
                    String v6_8;
                    String v6_6 = v8_3.q("android.widget.Button").z("作者").P(500);
                    if (v6_6 == null) {
                        v6_8 = "";
                    } else {
                        String v6_7 = v6_6.F();
                        if (v6_7 == null) {
                        } else {
                            v6_8 = v6_7.toString();
                            if (v6_8 == null) {
                            }
                        }
                    }
                    v6_0 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.substringBefore$default(kotlin.text.StringsKt.substringBefore$default(kotlin.text.StringsKt.removePrefix(v6_8, "作者"), "，", 0, 2, 0), ",", 0, 2, 0)).toString();
                }
            } else {
                v6_0 = v1_4;
            }
            if ((v5_0 == 0) && (v2_3 == null)) {
            } else {
                v0 = v0.M(1000);
                String v8_2 = com.yunke.helper.accessibility.n.O("com.xingin.xhs:id/noteContentText");
                if (v8_2 == null) {
                    if (v4 != 2) {
                    }
                } else {
                    kotlin.Pair v1_0 = v8_2.getText();
                    if (!android.text.TextUtils.isEmpty(v1_0)) {
                        v7 = v1_0.toString();
                    }
                }
            }
            if ((v5_0 == 0) && (v6_0.length() > 0)) {
                p17.setVideoOwnerNickName(v6_0);
            }
            return new kotlin.Pair(v7, Boolean.valueOf(v5_0));
        } while(v4 < 3);
        v7 = 0;
    }

    private final void o()
    {
        com.yunke.helper.script.util.WeworkScriptUtil v0 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        v0.l();
        this.M(2000);
        v0.s();
        return;
    }

    private final boolean q()
    {
        if (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.i <= 2) {
            return 0;
        } else {
            int v0_4 = com.yunke.helper.script.Script.a.n();
            StringBuilder v2_0 = new StringBuilder();
            v2_0.append("重复次数超过了");
            v2_0.append(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.i);
            com.yunke.util.j.a(v0_4, v2_0.toString());
            return 1;
        }
    }

    private final boolean r(boolean p5)
    {
        String v0_0 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.f;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        String v0_2 = v0_0.getReplyScope();
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            boolean v5_1;
            if (!p5) {
                v5_1 = "2";
            } else {
                v5_1 = "1";
            }
            return kotlin.text.StringsKt.contains$default(v0_2, v5_1, 0, 2, 0);
        } else {
            return p5;
        }
    }

    private final void t()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.j, "motorola")) {
            if (kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 100), kotlin.random.Random.Default) >= 30) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "跳过随机操作");
                return;
            } else {
                this.F();
                return;
            }
        } else {
            return;
        }
    }

    private final void u()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.j, "motorola")) {
            String v2_0 = kotlin.random.Random.Default;
            if (kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 100), v2_0) >= 40) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "跳过随机操作");
                return;
            } else {
                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                void v0_2 = this.M(1500);
                String v2_6 = ((String) kotlin.collections.CollectionsKt.random(kotlin.collections.CollectionsKt.listOf(new String[] {"我", "首页"})), v2_0));
                com.yunke.helper.script.Script v6_3 = com.yunke.helper.script.Script.a;
                long v7_0 = v6_3.n();
                String v8_1 = new StringBuilder();
                v8_1.append("执行随机操作: ");
                v8_1.append(v2_6);
                com.yunke.util.j.a(v7_0, v8_1.toString());
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_6, "我")) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v2_6, "首页")) {
                        com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "首页", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
                        v0_2.M(2000).F();
                        com.yunke.util.j.a(v6_3.n(), "点击了首页");
                    }
                } else {
                    com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
                    v0_2.M(2000).F();
                    com.yunke.util.j.a(v6_3.n(), "点击了我");
                }
                com.yunke.helper.script.XhsExtensionGuestScript.v0(com.yunke.helper.script.XhsExtensionGuestScript.a, 0, 1, 0);
                return;
            }
        } else {
            return;
        }
    }

    private final boolean v(com.yunke.rpa.uni.UiObject p2)
    {
        return com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(p2);
    }

    private final boolean w()
    {
        int v1 = 0;
        do {
            this.M(1000);
            if (!this.b()) {
                String v4_2 = com.yunke.rpa.api.By.a;
                if ((v4_2.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(500) == null) || (v4_2.q("android.widget.TextView").n0("收到的评论和@").w0(1).P(500) == null)) {
                    v1++;
                    if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
                        com.yunke.rpa.api.By.h(v4_2, 0, 0, 2, 0);
                        this.M(1000);
                        int v2_2 = com.yunke.helper.script.Script.a.n();
                        String v3_1 = new StringBuilder();
                        v3_1.append("返回次数");
                        v3_1.append(v1);
                        com.yunke.util.j.a(v2_2, v3_1.toString());
                    } else {
                        return 0;
                    }
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } while(v1 < 10);
        return 0;
    }

    public static synthetic boolean y(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.x(p1);
    }

    private final void z(java.util.List p5)
    {
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v0_3 = com.yunke.helper.script.Script.a.n();
        String v1_2 = com.yunke.util.GsonUtils.a.d(p5);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("发送内容实体---");
        v2_1.append(v1_2);
        com.yunke.util.j.a(v0_3, v2_1.toString());
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.m = 1;
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.D(p5);
        return;
    }

    public final void H()
    {
        if (!this.b()) {
            com.yunke.rpa.api.By.K0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
            this.M(1500);
            return;
        } else {
            return;
        }
    }

    public final void J(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.j = p2;
        return;
    }

    public final void K(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.m = p1;
        return;
    }

    public final void L(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.k = p2;
        return;
    }

    public final boolean N(String p10, com.yunke.repository.db.table.AppInstanceModel p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskConfigs");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p10);
        Object v7 = 0;
        if (!android.text.TextUtils.isEmpty(p10)) {
            Object v10_7 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(p10, com.yunke.common.net.entity.TaskEntity));
            if (v10_7 != null) {
                if (v10_7.getInteractConfig() == null) {
                    Object v10_8 = com.yunke.common.utils.b0.h("key_auto_xhs_video_comment_setting", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_8, "getString(SP.KEY_AUTO_XH…IDEO_COMMENT_SETTING, \"\")");
                    if (!android.text.TextUtils.isEmpty(v10_8)) {
                        Object v10_9 = new com.google.gson.Gson().fromJson(v10_8, com.yunke.repository.model.WechatVideoCommentTaskModel);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_9, "Gson().fromJson(taskConf…entTaskModel::class.java)");
                        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.f = ((com.yunke.repository.model.WechatVideoCommentTaskModel) v10_9);
                    } else {
                        return 0;
                    }
                } else {
                    StringBuilder v1_26 = v10_7.getInteractConfig();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_26, "it.interactConfig");
                    com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.f = v1_26;
                    Object v10_11 = v10_7.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_11, "it.taskKey");
                    com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.k = v10_11;
                }
            }
        } else {
            Object v10_12 = com.yunke.common.utils.b0.h("key_auto_xhs_video_comment_setting", "");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_12, "getString(SP.KEY_AUTO_XH…IDEO_COMMENT_SETTING, \"\")");
            if (!android.text.TextUtils.isEmpty(v10_12)) {
                Object v10_13 = new com.google.gson.Gson().fromJson(v10_12, com.yunke.repository.model.WechatVideoCommentTaskModel);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_13, "Gson().fromJson(taskConf…entTaskModel::class.java)");
                com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.f = ((com.yunke.repository.model.WechatVideoCommentTaskModel) v10_13);
            } else {
                return 0;
            }
        }
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.i = 0;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.m = 0;
        com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.b.clear();
        this.g();
        Object v10_3 = this.P(p11);
        if (!com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.c.isEmpty()) {
            String v2_10 = new java.util.ArrayList();
            StringBuilder v1_35 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.c.iterator();
            while (v1_35.hasNext()) {
                com.yunke.repository.db.table.PendingTasksModel v3_7 = v1_35.next();
                if (!com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.d.contains(((String) v3_7))) {
                    v2_10.add(v3_7);
                }
            }
            if (!v2_10.isEmpty()) {
                com.yunke.common.utils.b0.s("key_xhs_video_comment_history", com.yunke.util.GsonUtils.a.d(v2_10));
            }
        }
        com.yunke.common.utils.b0.t("key_xhs_combined_video_comment_history");
        if (!com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.b.isEmpty()) {
            this.z(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.b);
        }
        com.yunke.common.utils.b0.s("key_auto_xhs_video_comment_time", com.yunke.helper.utils.DateTimeFormatterUtil.a.n());
        String v2_1 = -1;
        if ((!this.q()) || (!com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.b.isEmpty())) {
            if ((!com.yunke.util.TaskAutoManager.a.k()) && (com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.m)) {
                com.yunke.helper.task.data.z0.j(com.yunke.helper.script.Script.a.n(), "评论获取完成，等待生成回复中", 0, "", -1);
                v10_3 = 1;
            }
        } else {
            com.yunke.helper.task.data.z0.j(com.yunke.helper.script.Script.a.n(), "没有获取到新评论", 0, "", -1);
            v10_3 = 1;
            v7 = 1;
        }
        if (v7 == null) {
            if (v10_3 != null) {
                v2_1 = 2;
            }
        } else {
            v2_1 = 3;
        }
        StringBuilder v1_10 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.a;
        v1_10.u(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.k, v2_1);
        v1_10.f(p11, v10_3, com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.k);
        String v11_1 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e;
        StringBuilder v1_11 = 0;
        if (v11_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v11_1 = 0;
        }
        if ((!android.text.TextUtils.isEmpty(v11_1.getId())) && ((!android.text.TextUtils.isEmpty(com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.k)) && (v10_3 != null))) {
            String v11_6 = com.yunke.repository.db.AppDB.Companion;
            com.yunke.repository.db.table.PendingTasksModel v3_3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "mContext");
            com.yunke.repository.db.table.PendingTasksModel v3_5 = v11_6.get(v3_3).getPendingTasksDao();
            String v4_2 = com.yunke.common.i.d().getUserId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "getUser().userId");
            com.yunke.repository.db.table.PendingTasksModel v3_6 = v3_5.getPendingTasks(v4_2, com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.k);
            if (v3_6 != null) {
                StringBuilder v1_14;
                if (v3_6.getWechatId().length() <= 0) {
                    String v4_5 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e;
                    if (v4_5 != null) {
                        v1_11 = v4_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    }
                    v1_14 = v1_11.getId();
                } else {
                    String v4_6 = v3_6.getWechatId();
                    com.yunke.repository.model.TiktokSendActionModel v5_3 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.e;
                    if (v5_3 != null) {
                        v1_11 = v5_3;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    }
                    StringBuilder v1_15 = v1_11.getId();
                    String v2_5 = new StringBuilder();
                    v2_5.append(v4_6);
                    v2_5.append(",");
                    v2_5.append(v1_15);
                    v1_14 = v2_5.toString();
                }
                v3_6.setWechatId(v1_14);
                StringBuilder v1_18 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_18, "mContext");
                v11_6.get(v1_18).getPendingTasksDao().pendingTasksInsert(v3_6);
                String v11_13 = com.yunke.helper.script.Script.a.n();
                String v0_3 = v3_6.getWechatId();
                StringBuilder v1_20 = new StringBuilder();
                v1_20.append("更新任务wechatId成功: ");
                v1_20.append(v0_3);
                com.yunke.util.j.a(v11_13, v1_20.toString());
                return v10_3;
            }
        }
        return v10_3;
    }

    public final String f()
    {
        return com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.j;
    }

    public final boolean j()
    {
        return com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.m;
    }

    public final String l()
    {
        return com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.k;
    }

    public final void p()
    {
        int v0 = 0;
        while (!this.b()) {
            v0++;
            this.H();
            this.M(700);
            if ((this.d()) || (v0 >= 8)) {
                break;
            }
        }
        return;
    }

    public final boolean s(String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "text");
        if (!kotlin.text.StringsKt.isBlank(p11)) {
            boolean v2_6 = new kotlin.text.Regex("\\d{4}年\\d{1,2}月\\d{1,2}日");
            new kotlin.text.Regex("(昨天|前天|今天)\\s+\\d{1,2}:\\d{2}");
            new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)\\s+\\d{1,2}:\\d{2}");
            new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)(?!\\s*\\d{1,2}:\\d{2})");
            new kotlin.text.Regex("\\d{1,2}月\\d{1,2}日");
            new kotlin.text.Regex("\\d+(小时|分钟|天|时|分)前");
            new kotlin.text.Regex("\\d+秒前");
            java.util.Iterator v0_10 = kotlin.collections.CollectionsKt.listOf(new kotlin.text.Regex[] {v2_6, new kotlin.text.Regex("刚刚")}));
            if ((v0_10 == null) || (!v0_10.isEmpty())) {
                java.util.Iterator v0_11 = v0_10.iterator();
                while (v0_11.hasNext()) {
                    if (((kotlin.text.Regex) v0_11.next()).matches(p11)) {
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
    }

    public final boolean x(boolean p18)
    {
        this.M(500);
        com.yunke.rpa.api.By v3 = com.yunke.rpa.api.By.a;
        int v5 = 1;
        if (v3.R0("安全限制").w0(1).P(1000) == null) {
            return 0;
        } else {
            int v16;
            void v10_4;
            com.yunke.helper.script.Script v4_1 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v4_1.n(), "找到，安全限制");
            void v10_3 = v3.R0("知道了").w0(1).P(500);
            kotlin.Unit v15 = 0;
            if (v10_3 == 0) {
                v16 = 0;
                v10_4 = 0;
            } else {
                com.yunke.rpa.uni.UiObject.s0(v10_3, 0, 0, 2, 0);
                void v10_6 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.a.M(10000);
                if (p18) {
                    com.yunke.rpa.api.By.h(v3, 0, 0, 2, 0);
                    v10_6.M(1000);
                }
                com.yunke.util.j.a(v4_1.n(), "有限制，闲置10秒");
                v10_4 = kotlin.Unit.INSTANCE;
                v16 = 1;
            }
            if (v10_4 != 0) {
                return v16;
            } else {
                String v0_1 = v3.z("知道了").w0(1).P(500);
                if (v0_1 == null) {
                    v5 = v16;
                } else {
                    com.yunke.rpa.uni.UiObject.s0(v0_1, 0, 0, 2, 0);
                    void v10_9 = com.yunke.helper.script.sendprivatemsg.XHSVideoCommentGetSendPrivateMsg.a.M(10000);
                    if (p18) {
                        com.yunke.rpa.api.By.h(v3, 0, 0, 2, 0);
                        v10_9.M(1000);
                    }
                    com.yunke.util.j.a(v4_1.n(), "有限制，闲置10秒");
                    v15 = kotlin.Unit.INSTANCE;
                }
                if (v15 == null) {
                    com.yunke.util.j.a(v4_1.n(), "没找到，知道了按钮");
                }
                return v5;
            }
        }
    }
}
