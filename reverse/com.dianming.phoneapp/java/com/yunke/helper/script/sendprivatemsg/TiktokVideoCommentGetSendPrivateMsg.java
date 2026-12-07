package com.yunke.helper.script.sendprivatemsg;
public final class TiktokVideoCommentGetSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg a;
    private static java.util.List b;
    private static java.util.List c;
    private static com.yunke.repository.model.TiktokSendActionModel d;
    private static com.yunke.repository.model.WechatVideoCommentTaskModel e;
    private static int f;
    private static boolean g;
    private static int h;
    private static String i;
    private static int j;
    private static boolean k;
    public static final int l;

    static TiktokVideoCommentGetSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.b = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.c = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.f = 50;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.i = "";
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.l = 8;
        return;
    }

    private TiktokVideoCommentGetSendPrivateMsg()
    {
        return;
    }

    private final boolean A()
    {
        com.yunke.rpa.uni.UiObject v1_2;
        boolean v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_1 = v0_0.q("android.widget.Button").v("搜索").w0(1).P(3000);
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            if ((!v1_1.isClickable()) || (!v1_1.isEnabled())) {
                com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
            } else {
                com.yunke.rpa.uni.UiObject.u(v1_1, 0, 0, 2, 0);
            }
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击搜索");
            v1_2 = kotlin.Unit.INSTANCE;
        }
        if (v1_2 != null) {
            com.yunke.rpa.uni.UiObject v1_10;
            v0_0.P0(2000);
            com.yunke.rpa.uni.UiObject v1_9 = v0_0.q("android.widget.EditText").w0(1).P(1000);
            if (v1_9 == null) {
                v1_10 = 0;
            } else {
                v1_9.K0("互动消息", 0);
                v0_0.P0(1000);
                v1_10 = kotlin.Unit.INSTANCE;
            }
            if (v1_10 != null) {
                com.yunke.rpa.uni.UiObject v1_15 = v0_0.q("android.widget.TextView").n0("互动消息").w0(1).P(1000);
                if (v1_15 == null) {
                    return 0;
                } else {
                    com.yunke.rpa.uni.UiObject.s0(v1_15, 0, 0, 2, 0);
                    v0_0.P0(1000);
                    return com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.a.e();
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean B()
    {
        if ((!com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.b.isEmpty()) && (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.b.size() >= com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.f)) {
            com.yunke.rpa.api.By v0_2 = new java.util.ArrayList();
            v0_2.addAll(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.b);
            com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.b.clear();
            this.t(v0_2);
            com.yunke.rpa.api.By.a.P0(3000);
        }
        return 0;
    }

    public static synthetic boolean F(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.E(p1, p2);
    }

    private final boolean G(com.yunke.repository.db.table.AppInstanceModel p5)
    {
        this.y();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.b.clear();
        if (!this.c()) {
            if (p5 == null) {
                com.yunke.helper.utils.AppUtils.a.u();
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动抖音中，请稍等...");
            }
            String v2_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
            boolean v0_4 = com.yunke.helper.utils.AppUtils.a.i(v2_1);
            String v2_3 = new StringBuilder();
            v2_3.append("已装版本：抖音V");
            v2_3.append(v0_4);
            this.x(v2_3.toString());
            com.yunke.rpa.api.By.a.P0(2000);
            boolean v0_7 = com.yunke.helper.script.util.TiktokScriptUtil.a;
            v0_7.h();
            if (!this.c()) {
                if (v0_7.p()) {
                    if (!this.c()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                        if (!android.text.TextUtils.isEmpty(this.j().getId())) {
                            if (!this.c()) {
                                if ((this.K()) || (this.K())) {
                                    if (!this.c()) {
                                        boolean v0_20 = com.yunke.helper.script.sendprivatemsg.TiktokScriptGetSendPrivateMsg.a;
                                        v0_20.J();
                                        v0_20.z();
                                        if ((this.L()) || (this.A())) {
                                            if (!this.c()) {
                                                if (!this.B()) {
                                                    this.v(p5);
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
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到id");
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    this.x("未找到主界面...");
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean H(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.G(p1);
    }

    private final boolean I(com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p4, String p5, String p6)
    {
        int v3_4 = com.yunke.helper.script.Script.a.n();
        long v0_2 = new StringBuilder();
        v0_2.append("进入详情页---");
        v0_2.append(p5);
        com.yunke.util.j.a(v3_4, v0_2.toString());
        p4.setThirdFriendNickName(p5);
        com.yunke.rpa.api.By.a.P0(2500);
        this.l("", p6, p4);
        return 1;
    }

    static synthetic boolean J(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = 0;
        }
        return p0.I(p1, p2, p3, p4);
    }

    private final boolean K()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
        com.yunke.rpa.api.By v0_4 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_5 = v0_4.q("android.widget.TextView").n0("消息").v("消息，按钮").w0(1).P(1000);
        if (v1_5 != null) {
            com.yunke.rpa.uni.UiObject.s0(v1_5, 0, 0, 2, 0);
            v0_4.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean L()
    {
        long v1_1;
        boolean v0_0 = com.yunke.rpa.api.By.a;
        long v1_14 = v0_0.q("android.widget.Button").z("互动消息").P(3000);
        kotlin.Unit v3_0 = 0;
        if (v1_14 == 0) {
            v1_1 = 0;
        } else {
            if ((!v1_14.isClickable()) || (!v1_14.isEnabled())) {
                com.yunke.rpa.uni.UiObject.s0(v1_14, 0, 0, 2, 0);
            } else {
                com.yunke.rpa.uni.UiObject.u(v1_14, 0, 0, 2, 0);
            }
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击互动消息");
            v1_1 = kotlin.Unit.INSTANCE;
        }
        if (v1_1 == 0) {
            long v1_9 = v0_0.q("android.widget.TextView").n0("互动消息").w0(1).P(1000);
            if (v1_9 != 0) {
                v1_9.q0();
                v3_0 = kotlin.Unit.INSTANCE;
            }
            if (v3_0 == null) {
                return 0;
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入了互动消息页面");
        v0_0.P0(2000);
        return this.e();
    }

    private final void a(String p2)
    {
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.c.add(p2);
        if (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.c.size() > 1000) {
            java.util.List v2_5 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.c;
            com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.c = kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.drop(v2_5, (v2_5.size() / 2)));
        }
        return;
    }

    private final boolean b(String p5)
    {
        if (!kotlin.text.StringsKt.isBlank(p5)) {
            if ((!kotlin.text.StringsKt.endsWith$default(p5, "...", 0, 2, 0)) && (!kotlin.text.StringsKt.endsWith$default(p5, "…", 0, 2, 0))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final boolean c()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.j;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.j = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final int d(String p7)
    {
        int v0_0 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.e;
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

    private final boolean e()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = v0_0.q("android.widget.TextView").n0("全部消息").w0(1).P(2000);
        if (v2_0 == null) {
            v2_0 = v0_0.q("android.widget.TextView").n0("互动消息").w0(1).P(2000);
        }
        if (v2_0 != null) {
            com.yunke.rpa.uni.UiObject.s0(v2_0, 0, 0, 2, 0);
            v0_0.P0(1000);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入收到的评论列表");
            com.yunke.rpa.uni.UiObject v2_7 = v0_0.z("收到的评论").P(2000);
            if (v2_7 != null) {
                if ((!v2_7.isClickable()) || (!v2_7.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(v2_7, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v2_7, 0, 0, 2, 0);
                }
                v0_0.P0(1000);
                return 1;
            } else {
                return 0;
            }
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到选择按钮111");
            return 0;
        }
    }

    public static synthetic void g(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, boolean p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = "";
        }
        p0.f(p1, p2, p3);
        return;
    }

    private final com.yunke.rpa.uni.UiObject h()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1000);
        com.yunke.rpa.uni.UiObject v0_1 = v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v0_1 != null) && (!v0_1.isEmpty())) {
            com.yunke.rpa.uni.UiObject v0_3;
            int v3_1 = v0_1.size();
            if (v3_1 == 1) {
                v0_3 = ((com.yunke.rpa.uni.UiObject) v0_1.get(0));
            } else {
                if (v3_1 == 2) {
                    v0_3 = ((com.yunke.rpa.uni.UiObject) v0_1.get(0));
                } else {
                    v0_3 = 0;
                }
            }
            if (v0_3 != null) {
                return v0_3;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void i()
    {
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.g = 0;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.c.clear();
        int v0_8 = com.yunke.common.utils.b0.h("key_tiktok_video_comment_history", "");
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            int v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg$getHistory$fromJson$1().getType()));
            if ((v0_2 != 0) && (!v0_2.isEmpty())) {
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.c.addAll(v0_2);
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.g = 1;
            }
            int v0_6 = com.yunke.helper.script.Script.a.n();
            java.util.List v1_5 = com.yunke.util.GsonUtils.a.d(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.c);
            StringBuilder v2_5 = new StringBuilder();
            v2_5.append("记录---");
            v2_5.append(v1_5);
            com.yunke.util.j.a(v0_6, v2_5.toString());
            return;
        } else {
            return;
        }
    }

    private final com.yunke.repository.model.TiktokSendActionModel j()
    {
        String v9_5;
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.d = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        String v0_1 = com.yunke.rpa.api.By.a;
        String v1_5 = com.yunke.rpa.uni.BySelector.Q(v0_1.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme"), 0, 1, 0);
        v0_1.P0(1000);
        int v6_10 = com.yunke.helper.script.Script.a;
        String v7_6 = v6_10.n();
        if (v1_5 == null) {
            v9_5 = 0;
        } else {
            v9_5 = 1;
        }
        String v1_8;
        if (v1_5 == null) {
            v1_8 = 0;
        } else {
            String v1_7 = v1_5.u0();
            if (v1_7 == null) {
            } else {
                v1_8 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v1_7, 0, 0, 2, 0));
            }
        }
        String v13_1;
        int v11_7 = new StringBuilder();
        v11_7.append("mineNode!=null ");
        v11_7.append(v9_5);
        v11_7.append(" click=");
        v11_7.append(v1_8);
        com.yunke.util.j.a(v7_6, v11_7.toString());
        v0_1.P0(2500);
        com.yunke.helper.script.TokerTiktokVideoScript.a.V();
        String v7_9 = v0_1.q("ImageView").w("用户头像").P(3000);
        String v9_8 = v6_10.n();
        if (v7_9 == null) {
            v13_1 = 0;
        } else {
            v13_1 = 1;
        }
        String v14_3;
        if (v7_9 == null) {
            v14_3 = 0;
        } else {
            v14_3 = v7_9.l();
        }
        String v15_4 = new StringBuilder();
        v15_4.append("userAvatarNode!=null ");
        v15_4.append(v13_1);
        v15_4.append(" bounds=");
        v15_4.append(v14_3);
        com.yunke.util.j.a(v9_8, v15_4.toString());
        if (v7_9 == null) {
            String v9_0;
            v7_9 = v0_1.q("ImageView").v("添加头像").P(3000);
            String v1_15 = v6_10.n();
            if (v7_9 == null) {
                v9_0 = 0;
            } else {
                v9_0 = 1;
            }
            int v11_0;
            if (v7_9 == null) {
                v11_0 = 0;
            } else {
                v11_0 = v7_9.l();
            }
            int v12_1 = new StringBuilder();
            v12_1.append("userAvatarNode!=null ");
            v12_1.append(v9_0);
            v12_1.append(" bounds=");
            v12_1.append(v11_0);
            v12_1.append(" 添加头像");
            com.yunke.util.j.a(v1_15, v12_1.toString());
        }
        if (v7_9 != null) {
            String v7_2;
            long v2_7 = com.yunke.rpa.uni.BySelector.G(v0_1.n(v7_9.l().right, v7_9.l().top, com.blankj.utilcode.util.g1.d(), v7_9.l().bottom).m("TextView"), 0, 1, 0);
            int v6_0 = v6_10.n();
            if (v2_7 == 0) {
                v7_2 = 0;
            } else {
                v7_2 = 1;
            }
            String v9_2;
            if (v2_7 == 0) {
                v9_2 = 0;
            } else {
                v9_2 = Integer.valueOf(v2_7.size());
            }
            int v11_2 = new StringBuilder();
            v11_2.append("tvArray!=null ");
            v11_2.append(v7_2);
            v11_2.append(" size=");
            v11_2.append(v9_2);
            com.yunke.util.j.a(v6_0, v11_2.toString());
            if ((v2_7 != 0) && (!v2_7.isEmpty())) {
                String v0_7;
                String v0_5 = v0_1.q("TextView").r0("抖音号：").w0(1).P(2000);
                if (v0_5 == null) {
                    v0_7 = "";
                } else {
                    String v0_6 = v0_5.Q0();
                    if ((v0_6.length() <= 0) || (!kotlin.text.StringsKt.startsWith$default(v0_6, "抖音号", 0, 2, 0))) {
                    } else {
                        String v0_8 = v0_6.substring(4);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "this as java.lang.String).substring(startIndex)");
                        v0_7 = kotlin.text.StringsKt.trim(v0_8).toString();
                    }
                }
                int v11_5 = v2_7.size();
                int v12_3 = 0;
                String v13_0 = "";
                while (v12_3 < v11_5) {
                    if (!this.c()) {
                        String v14_2 = com.yunke.helper.script.Script.a.n();
                        String v15_2 = ((com.yunke.rpa.uni.UiObject) v2_7.get(v12_3)).Q0();
                        int v4_1 = new StringBuilder();
                        v4_1.append("tvArray[");
                        v4_1.append(v12_3);
                        v4_1.append("] ");
                        v4_1.append(v15_2);
                        v4_1.append(" ");
                        com.yunke.util.j.a(v14_2, v4_1.toString());
                        if (v12_3 == 0) {
                            v13_0 = ((com.yunke.rpa.uni.UiObject) v2_7.get(v12_3)).Q0();
                        }
                        if (android.text.TextUtils.isEmpty(v0_7)) {
                            if (v2_7.size() <= 2) {
                                if (v12_3 == 1) {
                                    String v0_15 = ((com.yunke.rpa.uni.UiObject) v2_7.get(v12_3)).Q0();
                                    if ((v0_15.length() <= 0) || (!kotlin.text.StringsKt.startsWith$default(v0_15, "抖音号", 0, 2, 0))) {
                                        v0_7 = "";
                                    } else {
                                        String v0_16 = v0_15.substring(4);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "this as java.lang.String).substring(startIndex)");
                                        v0_7 = kotlin.text.StringsKt.trim(v0_16).toString();
                                    }
                                }
                            } else {
                                if (v12_3 == 2) {
                                    String v0_20 = ((com.yunke.rpa.uni.UiObject) v2_7.get(v12_3)).Q0();
                                    if ((v0_20.length() <= 0) || (!kotlin.text.StringsKt.startsWith$default(v0_20, "抖音号", 0, 2, 0))) {
                                        v0_7 = "";
                                    } else {
                                        String v0_21 = v0_20.substring(4);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_21, "this as java.lang.String).substring(startIndex)");
                                        v0_7 = kotlin.text.StringsKt.trim(v0_21).toString();
                                    }
                                }
                            }
                        }
                        v12_3++;
                    } else {
                        String v0_23 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.d;
                        if (v0_23 != null) {
                            return v0_23;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                            return 0;
                        }
                    }
                }
                long v2_10 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.d;
                if (v2_10 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    v2_10 = 0;
                }
                v2_10.setName(v13_0);
                long v2_11 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.d;
                if (v2_11 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    v2_11 = 0;
                }
                v2_11.setId(v0_7);
                com.yunke.rpa.api.By.a.P0(1000);
                String v0_12 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.d;
                if (v0_12 != null) {
                    return v0_12;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    return 0;
                }
            } else {
                String v0_24 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.d;
                if (v0_24 != null) {
                    return v0_24;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    return 0;
                }
            }
        } else {
            String v0_25 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.d;
            if (v0_25 != null) {
                return v0_25;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                return 0;
            }
        }
    }

    private final boolean l(String p11, String p12, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p13)
    {
        p13.setComment(p12);
        String v11_0 = com.yunke.rpa.api.By.a;
        if (v11_0.q("android.widget.EditText").w0(1).P(1000) != null) {
            boolean v0_4 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v0_4.n(), "找到输入框");
            if ((com.yunke.rpa.uni.BySelector.Q(v11_0.q("android.widget.ImageView").v("表情").w0(int v1), 0, 1, 0) != null) && (com.yunke.rpa.uni.BySelector.Q(v11_0.q("android.widget.TextView").n0("发送").w0(1), 0, 1, 0) != null)) {
                com.yunke.rpa.api.By.h(v11_0, 0, 0, 2, 0);
                v11_0.P0(1000);
                com.yunke.util.j.a(v0_4.n(), "找到了弹出输入框，返回下");
            }
        }
        if (!this.c()) {
            boolean v0_25 = this.n(p13.getThirdUserNickName());
            String v5_19 = "";
            if ((v0_25) && (kotlin.jvm.internal.Intrinsics.areEqual(v0_25, ""))) {
                v0_25 = this.n(p13.getThirdUserNickName());
            }
            if (!android.text.TextUtils.isEmpty(v0_25)) {
                v5_19 = String.valueOf(v0_25);
            }
            p13.setVideoName(v5_19);
            String v5_20 = p13.getThirdFriendNickName();
            String v6_10 = p13.getVideoName();
            StringBuilder v7_4 = new StringBuilder();
            v7_4.append(v5_20);
            v7_4.append(p12);
            v7_4.append(v6_10);
            String v12_1 = v7_4.toString();
            String v5_22 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.c.contains(v12_1);
            if ((!com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.c.isEmpty()) && (v5_22 != null)) {
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.h = (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.h + 1);
            } else {
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.h = 0;
                if (!v0_25) {
                    String v11_17 = com.yunke.helper.script.Script.a.n();
                    boolean v0_28 = p13.getThirdFriendNickName();
                    String v13_1 = p13.getComment();
                    String v2_1 = new StringBuilder();
                    v2_1.append(v0_28);
                    v2_1.append("--");
                    v2_1.append(v13_1);
                    v2_1.append("不是作者发的视频");
                    com.yunke.util.j.a(v11_17, v2_1.toString());
                } else {
                    boolean v0_3 = this.b(p13.getComment());
                    com.yunke.helper.script.Script v4_1 = com.yunke.helper.script.Script.a;
                    String v5_0 = v4_1.n();
                    String v6_1 = new StringBuilder();
                    v6_1.append("评论内容是否以省略号结尾: ");
                    v6_1.append(v0_3);
                    com.yunke.util.j.a(v5_0, v6_1.toString());
                    if (v0_3) {
                        boolean v0_9 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removeSuffix(kotlin.text.StringsKt.removeSuffix(p13.getComment(), "..."), "…")).toString();
                        String v5_3 = v4_1.n();
                        String v6_3 = p13.getThirdFriendNickName();
                        StringBuilder v7_2 = new StringBuilder();
                        v7_2.append("去除省略号后的查找字符串: \'");
                        v7_2.append(v0_9);
                        v7_2.append("\'---");
                        v7_2.append(v6_3);
                        com.yunke.util.j.a(v5_3, v7_2.toString());
                        String v11_4 = v11_0.D(p13.getThirdFriendNickName()).w(v0_9).w0(1).P(1000);
                        if (v11_4 != null) {
                            String v11_6 = com.yunke.helper.accessibility.n.N(v11_4.unwrap(), "com.ss.android.ugc.aweme:id/content");
                            if (v11_6 != null) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_6, "findNodeInfosById(it.unw…id.ugc.aweme:id/content\")");
                                String v11_7 = v11_6.getText();
                                boolean v0_12 = v4_1.n();
                                String v2_2 = p13.getComment();
                                StringBuilder v3_1 = new StringBuilder();
                                v3_1.append("找到完整内容: 原始=\'");
                                v3_1.append(v2_2);
                                v3_1.append("\', 完整=\'");
                                v3_1.append(v11_7);
                                v3_1.append("\'");
                                com.yunke.util.j.a(v0_12, v3_1.toString());
                                if (!android.text.TextUtils.isEmpty(v11_7)) {
                                    p13.setComment(v11_7.toString());
                                }
                            }
                        }
                    }
                    com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.b.add(p13);
                    String v11_10 = v4_1.n();
                    boolean v0_16 = com.yunke.util.GsonUtils.a.d(p13);
                    String v2_7 = new StringBuilder();
                    v2_7.append("获取内容实体---");
                    v2_7.append(v0_16);
                    com.yunke.util.j.a(v11_10, v2_7.toString());
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("获取评论完成");
                    String v11_13 = v4_1.n();
                    String v13_4 = p13.getThirdFriendNickName();
                    boolean v0_20 = new StringBuilder();
                    v0_20.append(v13_4);
                    v0_20.append("获取消息完成");
                    com.yunke.util.j.a(v11_13, v0_20.toString());
                }
                this.a(v12_1);
            }
            return 1;
        } else {
            return 0;
        }
    }

    private final String n(String p20)
    {
        String v1_0 = com.yunke.rpa.api.By.a;
        v1_0.P0(1500);
        StringBuilder v3_3 = 1;
        String v2_0 = v1_0.q("android.widget.HorizontalScrollView").w0(1).P(1000);
        if (v2_0 != null) {
            String v1_19 = v2_0.I(v1_0.q("android.widget.TextView").w0(1));
            if ((v1_19 != null) && (!v1_19.isEmpty())) {
                String v2_20 = kotlin.collections.CollectionsKt.listOf(new String[] {"浏览", "评论", "赞", "收藏"}));
                String v1_33 = v1_19.iterator();
                String v7_6 = 0;
                while (v1_33.hasNext()) {
                    String v8_8 = ((com.yunke.rpa.uni.UiObject) v1_33.next()).Q0();
                    String v11_12 = com.yunke.helper.script.Script.a.n();
                    int v12_15 = new StringBuilder();
                    v12_15.append("检查文本: \'");
                    v12_15.append(v8_8);
                    v12_15.append("\'");
                    com.yunke.util.j.a(v11_12, v12_15.toString());
                    String v10_1 = v2_20.iterator();
                    while (v10_1.hasNext()) {
                        String v11_15 = ((String) v10_1.next());
                        if (kotlin.text.StringsKt.contains$default(v8_8, v11_15, 0, 2, 0)) {
                            v7_6++;
                            String v8_10 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v9_3 = new StringBuilder();
                            v9_3.append("找到关键词: ");
                            v9_3.append(v11_15);
                            v9_3.append(", 当前匹配数: ");
                            v9_3.append(v7_6);
                            com.yunke.util.j.a(v8_10, v9_3.toString());
                            break;
                        }
                    }
                }
                if (v7_6 >= 3) {
                    String v2_23 = this.h();
                    if (v2_23 != null) {
                        String v7_7 = v2_23.p();
                        if (v7_7 != null) {
                            String v8_12 = v2_23.o(0);
                            if (v8_12 != null) {
                                String v11_16 = com.yunke.rpa.api.By.a;
                                if ((v8_12.N(v11_16.q("android.widget.TextView").n0("AI评论总结")) != null) && (v7_7 > 1)) {
                                    v8_12 = v2_23.o(1);
                                    if (v8_12 == null) {
                                        return 0;
                                    }
                                }
                                String v2_26 = v8_12.I(v11_16.q("android.widget.TextView"));
                                if ((v2_26 != null) && (!v2_26.isEmpty())) {
                                    String v5_7 = new java.util.ArrayList();
                                    String v7_8 = v2_26.size();
                                    String v8_5 = 0;
                                    while (v8_5 < v7_8) {
                                        String v11_9 = ((com.yunke.rpa.uni.UiObject) v2_26.get(v8_5)).Q0();
                                        if (v11_9.length() > 0) {
                                            v5_7.add(v11_9);
                                            int v12_13 = com.yunke.helper.script.Script.a.n();
                                            int v13_6 = new StringBuilder();
                                            v13_6.append("TextView[");
                                            v13_6.append(v8_5);
                                            v13_6.append("]: \'");
                                            v13_6.append(v11_9);
                                            v13_6.append("\'");
                                            com.yunke.util.j.a(v12_13, v13_6.toString());
                                        }
                                        v8_5++;
                                    }
                                    String v2_27 = v5_7.iterator();
                                    String v7_5 = 0;
                                    String v8_4 = 0;
                                    while (v2_27.hasNext()) {
                                        String v11_5 = ((String) v2_27.next());
                                        if (kotlin.text.StringsKt.contains$default(v11_5, p20, 0, 2, 0)) {
                                            String v7_3 = com.yunke.helper.script.Script.a.n();
                                            int v12_5 = new StringBuilder();
                                            v12_5.append("找到用户名: ");
                                            v12_5.append(p20);
                                            v12_5.append(" 在文本: \'");
                                            v12_5.append(v11_5);
                                            v12_5.append("\'");
                                            com.yunke.util.j.a(v7_3, v12_5.toString());
                                            v7_5 = 1;
                                        }
                                        if (kotlin.text.StringsKt.contains$default(v11_5, "作者", 0, 2, 0)) {
                                            String v8_3 = com.yunke.helper.script.Script.a.n();
                                            int v12_10 = new StringBuilder();
                                            v12_10.append("找到作者标识在文本: \'");
                                            v12_10.append(v11_5);
                                            v12_10.append("\'");
                                            com.yunke.util.j.a(v8_3, v12_10.toString());
                                            v8_4 = 1;
                                        }
                                    }
                                    if ((v7_5 == null) || ((v8_4 == null) || (v5_7.size() < 3))) {
                                        String v0_18 = com.yunke.helper.script.Script.a.n();
                                        String v1_35 = v5_7.size();
                                        String v2_30 = new StringBuilder();
                                        v2_30.append("条件不满足 - hasUserName: ");
                                        v2_30.append(v7_5);
                                        v2_30.append(", hasAuthor: ");
                                        v2_30.append(v8_4);
                                        v2_30.append(", textList.size: ");
                                        v2_30.append(v1_35);
                                        com.yunke.util.j.a(v0_18, v2_30.toString());
                                    } else {
                                        String v0_2 = ((String) v5_7.get(2));
                                        String v11_1 = new kotlin.text.Regex("\\s*\\d{4}年\\d{1,2}月\\d{1,2}日\\s*$");
                                        new kotlin.text.Regex("\\s*(昨天|前天|今天)\\s+\\d{1,2}:\\d{2}\\s*$");
                                        new kotlin.text.Regex("\\s*(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)\\s+\\d{1,2}:\\d{2}\\s*$");
                                        new kotlin.text.Regex("\\s*(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)\\s*$");
                                        new kotlin.text.Regex("\\s*\\d{1,2}月\\d{1,2}日\\s*$");
                                        new kotlin.text.Regex("\\s*\\d+(小时|分钟|天|时|分)前\\s*$");
                                        kotlin.text.Regex v17 = new kotlin.text.Regex("\\s*\\d+秒前\\s*$");
                                        String v1_11 = kotlin.collections.CollectionsKt.listOf(new kotlin.text.Regex[] {v11_1, new kotlin.text.Regex("\\s*刚刚\\s*$")})).iterator();
                                        while (v1_11.hasNext()) {
                                            String v2_7 = kotlin.text.Regex.find$default(((kotlin.text.Regex) v1_11.next()), v0_2, 0, 2, 0);
                                            if (v2_7 != null) {
                                                String v1_14 = v0_2.substring(0, v2_7.getRange().getFirst());
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "this as java.lang.String…ing(startIndex, endIndex)");
                                                String v1_17 = kotlin.text.StringsKt.trim(v1_14).toString();
                                                String v0_3 = v0_2.substring(v2_7.getRange().getFirst());
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "this as java.lang.String).substring(startIndex)");
                                                String v2_10 = com.yunke.helper.script.Script.a;
                                                String v4_2 = v2_10.n();
                                                StringBuilder v9_1 = new StringBuilder();
                                                v9_1.append("通过正则移除的部分: \'");
                                                v9_1.append(v0_3);
                                                v9_1.append("\'");
                                                com.yunke.util.j.a(v4_2, v9_1.toString());
                                                String v0_5 = v2_10.n();
                                                String v2_12 = new StringBuilder();
                                                v2_12.append("去除后的视频名称: \'");
                                                v2_12.append(v1_17);
                                                v2_12.append("\'");
                                                com.yunke.util.j.a(v0_5, v2_12.toString());
                                                String v11_2 = v1_17;
                                            }
                                            if (v3_3 == null) {
                                                String v0_7 = Math.max(kotlin.text.StringsKt.lastIndexOf$default(v11_2, 32, 0, 0, 6, 0), kotlin.text.StringsKt.lastIndexOf$default(v11_2, 10, 0, 0, 6, 0));
                                                if (v0_7 > null) {
                                                    String v1_22 = v11_2.substring((v0_7 + 1));
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_22, "this as java.lang.String).substring(startIndex)");
                                                    String v0_8 = v11_2.substring(0, v0_7);
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "this as java.lang.String…ing(startIndex, endIndex)");
                                                    v11_2 = kotlin.text.StringsKt.trim(v0_8).toString();
                                                    String v0_10 = com.yunke.helper.script.Script.a;
                                                    String v2_15 = v0_10.n();
                                                    StringBuilder v3_5 = new StringBuilder();
                                                    v3_5.append("通过分隔符移除的部分: \'");
                                                    v3_5.append(v1_22);
                                                    v3_5.append("\'");
                                                    com.yunke.util.j.a(v2_15, v3_5.toString());
                                                    String v0_11 = v0_10.n();
                                                    String v1_25 = new StringBuilder();
                                                    v1_25.append("去除后的视频名称: \'");
                                                    v1_25.append(v11_2);
                                                    v1_25.append("\'");
                                                    com.yunke.util.j.a(v0_11, v1_25.toString());
                                                }
                                            }
                                            String v0_13 = com.yunke.helper.script.Script.a.n();
                                            String v1_28 = new StringBuilder();
                                            v1_28.append("最终视频名称: \'");
                                            v1_28.append(v11_2);
                                            v1_28.append("\'");
                                            com.yunke.util.j.a(v0_13, v1_28.toString());
                                            return v11_2;
                                        }
                                        v11_2 = v0_2;
                                        v3_3 = 0;
                                    }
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
                    String v0_15 = com.yunke.helper.script.Script.a.n();
                    String v1_31 = new StringBuilder();
                    v1_31.append("关键词不足3个: ");
                    v1_31.append(v7_6);
                    com.yunke.util.j.a(v0_15, v1_31.toString());
                    return 0;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final boolean o()
    {
        if (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.h <= 2) {
            return 0;
        } else {
            int v0_4 = com.yunke.helper.script.Script.a.n();
            StringBuilder v2_0 = new StringBuilder();
            v2_0.append("重复次数超过了");
            v2_0.append(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.h);
            com.yunke.util.j.a(v0_4, v2_0.toString());
            return 1;
        }
    }

    private final boolean p()
    {
        int v1 = 0;
        do {
            int v2_0 = com.yunke.rpa.api.By.a;
            v2_0.P0(1000);
            if (!this.c()) {
                if (v2_0.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(500) != null) {
                    com.yunke.rpa.uni.UiObject v9_3 = v2_0.q("android.widget.TextView").n0("收到的评论").w0(1).P(500);
                    if (v9_3 == null) {
                        v9_3 = v2_0.q("android.widget.TextView").n0("互动消息").w0(1).P(500);
                    }
                    if (v9_3 != null) {
                        return 1;
                    }
                }
                v1++;
                com.yunke.rpa.api.By.h(v2_0, 0, 0, 2, 0);
                v2_0.P0(1000);
                int v2_2 = com.yunke.helper.script.Script.a.n();
                String v3_2 = new StringBuilder();
                v3_2.append("返回次数");
                v3_2.append(v1);
                com.yunke.util.j.a(v2_2, v3_2.toString());
            } else {
                return 0;
            }
        } while(v1 < 10);
        return 0;
    }

    private final void t(java.util.List p5)
    {
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v0_3 = com.yunke.helper.script.Script.a.n();
        String v1_2 = com.yunke.util.GsonUtils.a.d(p5);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("发送内容实体---");
        v2_1.append(v1_2);
        com.yunke.util.j.a(v0_3, v2_1.toString());
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.k = 1;
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.y(p5);
        return;
    }

    private final boolean v(com.yunke.repository.db.table.AppInstanceModel p34)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入评论列表");
        while(true) {
            int v2_6 = 0;
            if (!this.c()) {
                com.yunke.rpa.api.By.a.P0(1000);
                if (!this.B()) {
                    if (!this.o()) {
                        int v1_4 = com.yunke.helper.script.Script.a;
                        com.yunke.util.j.a(v1_4.n(), "进入");
                        com.yunke.rpa.uni.UiObject v6_1 = this.h();
                        if (v6_1 != null) {
                            int v7_1 = v6_1.p();
                            int v1_11 = v1_4.n();
                            com.yunke.repository.db.table.AppInstanceModel v8_14 = new StringBuilder();
                            v8_14.append("进入消息列表---");
                            v8_14.append(v7_1);
                            com.yunke.util.j.a(v1_11, v8_14.toString());
                            if (v7_1 != 0) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读评论");
                                int v1_15 = 0;
                                while (v1_15 < v7_1) {
                                    if (!this.c()) {
                                        if (!this.o()) {
                                            int v19;
                                            com.yunke.repository.db.table.AppInstanceModel v8_19 = v6_1.o(v1_15);
                                            if (v8_19 != null) {
                                                if (v8_19.isVisibleToUser()) {
                                                    String v9_6 = com.yunke.rpa.api.By.a;
                                                    int v10_9 = v8_19.I(v9_6.q("android.view.ViewGroup").w0(1));
                                                    if ((v10_9 != 0) && (!v10_9.isEmpty())) {
                                                        int v10_13 = String.valueOf(((com.yunke.rpa.uni.UiObject) v10_9.get(v2_6)).F());
                                                        String v11_8 = this.q(v10_13);
                                                        String v15_1 = ((String) v11_8.component1());
                                                        StringBuilder v12_5 = ((String) v11_8.component2());
                                                        String v11_10 = ((String) v11_8.component3());
                                                        com.yunke.helper.script.Script v16 = com.yunke.helper.script.Script.a;
                                                        long v13_14 = v16.n();
                                                        int v14_10 = new StringBuilder();
                                                        v14_10.append("baseText===-----");
                                                        v14_10.append(v10_13);
                                                        com.yunke.util.j.a(v13_14, v14_10.toString());
                                                        com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v3_1 = v16.n();
                                                        int v4_1 = new StringBuilder();
                                                        v4_1.append("解析结果 timeStr=");
                                                        v4_1.append(v11_10);
                                                        v4_1.append("--nameStr=\'");
                                                        v4_1.append(v15_1);
                                                        v4_1.append("\', content=\'");
                                                        v4_1.append(v12_5);
                                                        v4_1.append("\'");
                                                        com.yunke.util.j.a(v3_1, v4_1.toString());
                                                        if (!android.text.TextUtils.isEmpty(v12_5)) {
                                                            if (!this.c()) {
                                                                if (!this.c()) {
                                                                    if (!this.c()) {
                                                                        com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v3_7 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.e;
                                                                        if (v3_7 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                            v3_7 = 0;
                                                                        }
                                                                        if ((v3_7.getFilterEnabled() != 1) || (this.d(com.yunke.common.util.DateUtils.a.b(v11_10)) < 1)) {
                                                                            if ((!android.text.TextUtils.isEmpty(v15_1)) && ((!android.text.TextUtils.isEmpty(v12_5)) && (!kotlin.text.StringsKt.contains$default(v12_5, "此评论已删除", v2_6, 2, 0)))) {
                                                                                com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v3_17 = v16.n();
                                                                                long v13_1 = new StringBuilder();
                                                                                v13_1.append("进入消息列表---index---");
                                                                                v13_1.append(v1_15);
                                                                                v13_1.append("---");
                                                                                v13_1.append(v7_1);
                                                                                v13_1.append("---");
                                                                                v13_1.append(v15_1);
                                                                                v13_1.append("---");
                                                                                v13_1.append(v11_10);
                                                                                v13_1.append("--");
                                                                                v13_1.append(v12_5);
                                                                                com.yunke.util.j.a(v3_17, v13_1.toString());
                                                                                if (!this.c()) {
                                                                                    com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v3_19 = com.yunke.helper.ui.windows.Windows.a;
                                                                                    v3_19.d0(v2_6);
                                                                                    v9_6.P0(1000);
                                                                                    int v10_5 = (v8_19.l().top + ((v8_19.l().bottom - v8_19.l().top) / 2));
                                                                                    com.yunke.repository.db.table.AppInstanceModel v8_3 = v9_6;
                                                                                    String v9_0 = (v8_19.l().right - ((v8_19.l().right - v8_19.l().left) / 20));
                                                                                    v19 = v2_6;
                                                                                    int v2_0 = v12_5;
                                                                                    com.yunke.rpa.api.By.t0(v8_3, v9_0, v10_5, 0, 0, 8, 0);
                                                                                    String v11_6 = v16.n();
                                                                                    StringBuilder v12_2 = new StringBuilder();
                                                                                    v12_2.append("点击列表坐标---index---x==");
                                                                                    v12_2.append(v9_0);
                                                                                    v12_2.append("---y==");
                                                                                    v12_2.append(v10_5);
                                                                                    com.yunke.util.j.a(v11_6, v12_2.toString());
                                                                                    v8_3.P0(1000);
                                                                                    v3_19.d0(1);
                                                                                    com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v3_20 = new com.yunke.repository.model.WechatVideoCommentSimpleRecordModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                                                                                    v3_20.setTaskKey(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.i);
                                                                                    v3_20.setPlatform("tiktok");
                                                                                    com.yunke.repository.db.table.AppInstanceModel v8_6 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.d;
                                                                                    if (v8_6 == null) {
                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                        v8_6 = 0;
                                                                                    }
                                                                                    com.yunke.repository.model.TiktokSendActionModel v17_1;
                                                                                    v3_20.setThirdUserId(v8_6.getId());
                                                                                    com.yunke.repository.db.table.AppInstanceModel v8_8 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.d;
                                                                                    if (v8_8 != null) {
                                                                                        v17_1 = v8_8;
                                                                                    } else {
                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                        v17_1 = 0;
                                                                                    }
                                                                                    v3_20.setThirdUserNickName(v17_1.getName());
                                                                                    this.I(p34, v3_20, v15_1, v2_0);
                                                                                    if (!this.c()) {
                                                                                        this.p();
                                                                                        if (v1_15 == (v7_1 - 1)) {
                                                                                            if (this.z(v6_1)) {
                                                                                                int v1_6 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.h;
                                                                                                if (v1_6 < 2) {
                                                                                                    if (!this.c()) {
                                                                                                        com.yunke.rpa.api.By.a.P0(1000);
                                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
                                                                                                    } else {
                                                                                                        return v19;
                                                                                                    }
                                                                                                    return 1;
                                                                                                } else {
                                                                                                    com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.h = (v1_6 - 1);
                                                                                                }
                                                                                            } else {
                                                                                                return 1;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        return v19;
                                                                                    }
                                                                                } else {
                                                                                    return v2_6;
                                                                                }
                                                                            } else {
                                                                                v19 = v2_6;
                                                                                if (v1_15 == (v7_1 - 1)) {
                                                                                    if (this.z(v6_1)) {
                                                                                    } else {
                                                                                        return 1;
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            com.yunke.util.j.a(v16.n(), "时间不符");
                                                                            return 1;
                                                                        }
                                                                    } else {
                                                                        return v2_6;
                                                                    }
                                                                } else {
                                                                    return v2_6;
                                                                }
                                                            } else {
                                                                return v2_6;
                                                            }
                                                        } else {
                                                            if (v1_15 != (v7_1 - 1)) {
                                                                v19 = v2_6;
                                                            } else {
                                                                if (this.z(v6_1)) {
                                                                    break;
                                                                }
                                                                return 1;
                                                            }
                                                        }
                                                    } else {
                                                        v19 = v2_6;
                                                        if (v1_15 == (v7_1 - 1)) {
                                                            if (this.z(v6_1)) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (v1_15 != (v7_1 - 1)) {
                                                    } else {
                                                        if (this.z(v6_1)) {
                                                            break;
                                                        }
                                                        return 1;
                                                    }
                                                }
                                            } else {
                                                if (v1_15 != (v7_1 - 1)) {
                                                } else {
                                                    if (this.z(v6_1)) {
                                                        break;
                                                    }
                                                    return 1;
                                                }
                                            }
                                            v1_15++;
                                            v2_6 = v19;
                                        } else {
                                            return 1;
                                        }
                                    } else {
                                        return v2_6;
                                    }
                                }
                                v19 = v2_6;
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
        return 1;
    }

    static synthetic boolean w(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.v(p1);
    }

    private final void x(String p2)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p2);
        return;
    }

    private final void y()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final boolean z(com.yunke.rpa.uni.UiObject p4)
    {
        return com.yunke.rpa.uni.UiObject.E0(p4, 0, 0, 2, 0);
    }

    public final void C(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.k = p1;
        return;
    }

    public final void D(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.i = p2;
        return;
    }

    public final boolean E(String p10, com.yunke.repository.db.table.AppInstanceModel p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskConfigs");
        int v7 = 0;
        if (!android.text.TextUtils.isEmpty(p10)) {
            StringBuilder v1_14 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(p10, com.yunke.common.net.entity.TaskEntity));
            if (v1_14 != null) {
                if (v1_14.getInteractConfig() == null) {
                    p10 = com.yunke.common.utils.b0.h("key_auto_tiktok_video_comment_setting", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p10, "getString(SP.KEY_AUTO_TI…IDEO_COMMENT_SETTING, \"\")");
                    if (!android.text.TextUtils.isEmpty(p10)) {
                        StringBuilder v1_25 = new com.google.gson.Gson().fromJson(p10, com.yunke.repository.model.WechatVideoCommentTaskModel);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_25, "Gson().fromJson(taskConf…entTaskModel::class.java)");
                        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.e = ((com.yunke.repository.model.WechatVideoCommentTaskModel) v1_25);
                    } else {
                        return 0;
                    }
                } else {
                    String v2_6 = v1_14.getInteractConfig();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "it.interactConfig");
                    com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.e = v2_6;
                    StringBuilder v1_28 = v1_14.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_28, "it.taskKey");
                    com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.i = v1_28;
                }
            }
            StringBuilder v1_30 = com.yunke.helper.script.Script.a.n();
            String v2_10 = new StringBuilder();
            v2_10.append("taskConfig===");
            v2_10.append(p10);
            com.yunke.util.j.a(v1_30, v2_10.toString());
        } else {
            int v10_7 = com.yunke.common.utils.b0.h("key_auto_tiktok_video_comment_setting", "");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_7, "getString(SP.KEY_AUTO_TI…IDEO_COMMENT_SETTING, \"\")");
            if (!android.text.TextUtils.isEmpty(v10_7)) {
                int v10_8 = new com.google.gson.Gson().fromJson(v10_7, com.yunke.repository.model.WechatVideoCommentTaskModel);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_8, "Gson().fromJson(taskConf…entTaskModel::class.java)");
                com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.e = ((com.yunke.repository.model.WechatVideoCommentTaskModel) v10_8);
            } else {
                return 0;
            }
        }
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.h = 0;
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.b.clear();
        com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.k = 0;
        this.i();
        int v10_3 = this.G(p11);
        if (!com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.c.isEmpty()) {
            com.yunke.common.utils.b0.s("key_tiktok_video_comment_history", com.yunke.util.GsonUtils.a.d(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.c));
        }
        if (!com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.b.isEmpty()) {
            this.t(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.b);
        }
        com.yunke.common.utils.b0.s("key_auto_tiktok_video_comment_time", com.yunke.helper.utils.DateTimeFormatterUtil.a.n());
        String v2_0 = -1;
        if ((!this.o()) || (!com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.b.isEmpty())) {
            if ((!com.yunke.util.TaskAutoManager.a.k()) && (com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.k)) {
                com.yunke.helper.task.data.z0.j(com.yunke.helper.script.Script.a.n(), "评论获取完成，等待生成回复中", 0, "", -1);
                v10_3 = 1;
            }
        } else {
            com.yunke.helper.task.data.z0.j(com.yunke.helper.script.Script.a.n(), "没有获取到新评论", 0, "", -1);
            v10_3 = 1;
            v7 = 1;
        }
        if (v7 == 0) {
            if (v10_3 != 0) {
                v2_0 = 2;
            }
        } else {
            v2_0 = 3;
        }
        this.u(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.i, v2_0);
        this.f(p11, v10_3, com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.i);
        String v11_1 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.d;
        StringBuilder v1_12 = 0;
        if (v11_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v11_1 = 0;
        }
        if ((!android.text.TextUtils.isEmpty(v11_1.getId())) && ((!android.text.TextUtils.isEmpty(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.i)) && (v10_3 != 0))) {
            String v11_6 = com.yunke.repository.db.AppDB.Companion;
            com.yunke.repository.db.table.PendingTasksModel v3_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
            com.yunke.repository.db.table.PendingTasksModel v3_3 = v11_6.get(v3_1).getPendingTasksDao();
            String v4_1 = com.yunke.common.i.d().getUserId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getUser().userId");
            com.yunke.repository.db.table.PendingTasksModel v3_4 = v3_3.getPendingTasks(v4_1, com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.i);
            if (v3_4 != null) {
                StringBuilder v1_15;
                if (v3_4.getWechatId().length() <= 0) {
                    String v4_4 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.d;
                    if (v4_4 != null) {
                        v1_12 = v4_4;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    }
                    v1_15 = v1_12.getId();
                } else {
                    String v4_5 = v3_4.getWechatId();
                    com.yunke.repository.model.TiktokSendActionModel v5_2 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.d;
                    if (v5_2 != null) {
                        v1_12 = v5_2;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    }
                    StringBuilder v1_16 = v1_12.getId();
                    String v2_3 = new StringBuilder();
                    v2_3.append(v4_5);
                    v2_3.append(",");
                    v2_3.append(v1_16);
                    v1_15 = v2_3.toString();
                }
                v3_4.setWechatId(v1_15);
                StringBuilder v1_19 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_19, "mContext");
                v11_6.get(v1_19).getPendingTasksDao().pendingTasksInsert(v3_4);
                String v11_13 = com.yunke.helper.script.Script.a.n();
                String v0_3 = v3_4.getWechatId();
                StringBuilder v1_21 = new StringBuilder();
                v1_21.append("更新任务wechatId成功: ");
                v1_21.append(v0_3);
                com.yunke.util.j.a(v11_13, v1_21.toString());
                return v10_3;
            }
        }
        return v10_3;
    }

    public final void f(com.yunke.repository.db.table.AppInstanceModel p2, boolean p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskKey");
        if ((p2 == null) && ((p3 == null) && (!android.text.TextUtils.isEmpty(p4)))) {
            try {
                String v3_5 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "mContext");
                String v2_2 = com.yunke.repository.db.AppDB.Companion.get(v3_5).getPendingTasksDao();
                String v3_2 = com.yunke.common.i.d().getUserId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getUser().userId");
                v2_2.pendingTasksDeleteTask(v3_2, p4);
                return;
            } catch (String v2_3) {
                String v3_4 = com.yunke.helper.script.Script.a.n();
                String v2_4 = v2_3.getMessage();
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("删除任务失败: ");
                v4_2.append(v2_4);
                com.yunke.util.j.c(v3_4, v4_2.toString());
            }
        }
        return;
    }

    public final boolean k()
    {
        return com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.k;
    }

    public final String m()
    {
        return com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.i;
    }

    public final kotlin.Triple q(String p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "baseText");
        String v6 = "";
        if (!kotlin.text.StringsKt.isBlank(p22)) {
            kotlin.Triple v1_30 = com.yunke.helper.script.Script.a.n();
            String v2_1 = new StringBuilder();
            v2_1.append("开始解析baseText: \'");
            v2_1.append(p22);
            v2_1.append("\'");
            com.yunke.util.j.a(v1_30, v2_1.toString());
            kotlin.Triple v1_15 = kotlin.text.StringsKt.indexOf$default(p22, ",", 0, 0, 6, 0);
            if (v1_15 != -1) {
                int v12_1;
                kotlin.Triple v1_16 = p22.substring(0, v1_15);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "this as java.lang.String…ing(startIndex, endIndex)");
                String v11 = kotlin.text.StringsKt.trim(v1_16).toString();
                int v12_0 = kotlin.text.StringsKt.indexOf$default(p22, "评论了你:", 0, 0, 6, 0);
                kotlin.Triple v1_21 = kotlin.text.StringsKt.indexOf$default(p22, "回复:", 0, 0, 6, 0);
                if (v12_0 == -1) {
                    if (v1_21 == -1) {
                        return new kotlin.Triple(v11, "", "");
                    } else {
                        v12_1 = (v1_21 + 3);
                    }
                } else {
                    v12_1 = (v12_0 + 5);
                }
                int v13_1 = new kotlin.text.Regex("\\d{4}年\\d{1,2}月\\d{1,2}日");
                new kotlin.text.Regex("(昨天|前天|今天)\\s+\\d{1,2}:\\d{2}");
                new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)\\s+\\d{1,2}:\\d{2}");
                new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)(?!\\s*\\d{1,2}:\\d{2})");
                String v2_11 = new kotlin.text.Regex("\\d{1,2}月\\d{1,2}日");
                new kotlin.text.Regex("\\d+(小时|分钟|天|时|分)前");
                kotlin.text.Regex v17 = v2_11;
                kotlin.text.Regex v19 = new kotlin.text.Regex("\\d+秒前");
                kotlin.Triple v1_29 = kotlin.collections.CollectionsKt.listOf(new kotlin.text.Regex[] {v13_1, new kotlin.text.Regex("刚刚")}));
                String v2_12 = p22.substring(v12_1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "this as java.lang.String).substring(startIndex)");
                kotlin.Triple v1_31 = v1_29.iterator();
                while (v1_31.hasNext()) {
                    String v3_2 = kotlin.text.Regex.find$default(((kotlin.text.Regex) v1_31.next()), v2_12, 0, 2, 0);
                    if (v3_2 != null) {
                        kotlin.Triple v1_1 = (v3_2.getRange().getFirst() + v12_1);
                        v6 = v3_2.getValue();
                    }
                    if (v1_1 == -1) {
                        v1_1 = kotlin.text.StringsKt.lastIndexOf$default(p22, ",按钮", 0, 0, 6, 0);
                        if (v1_1 == -1) {
                            v1_1 = p22.length();
                        }
                    }
                    String v0_1 = p22.substring(v12_1, v1_1);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "this as java.lang.String…ing(startIndex, endIndex)");
                    String v0_3 = kotlin.text.StringsKt.trim(v0_1).toString();
                    if ((kotlin.text.StringsKt.endsWith$default(v0_3, "，", 0, 2, 0)) || (kotlin.text.StringsKt.endsWith$default(v0_3, ",", 0, 2, 0))) {
                        v0_3 = kotlin.text.StringsKt.dropLast(v0_3, 1);
                    }
                    kotlin.Triple v1_11 = com.yunke.helper.script.Script.a.n();
                    String v2_4 = new StringBuilder();
                    v2_4.append("baseText解析结果: 用户名=\'");
                    v2_4.append(v11);
                    v2_4.append("\', 内容=\'");
                    v2_4.append(v0_3);
                    v2_4.append("\', 时间=\'");
                    v2_4.append(v6);
                    v2_4.append("\'");
                    com.yunke.util.j.a(v1_11, v2_4.toString());
                    return new kotlin.Triple(v11, v0_3, v6);
                }
                v1_1 = -1;
            } else {
                return new kotlin.Triple("", "", "");
            }
        } else {
            return new kotlin.Triple("", "", "");
        }
    }

    public final kotlin.Pair r(String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "baseText");
        if (!kotlin.text.StringsKt.isBlank(p15)) {
            kotlin.Pair v0_24 = com.yunke.helper.script.Script.a.n();
            String v2_0 = new StringBuilder();
            v2_0.append("开始从baseText解析内容和时间: \'");
            v2_0.append(p15);
            v2_0.append("\'");
            com.yunke.util.j.a(v0_24, v2_0.toString());
            int v4_1 = new kotlin.text.Regex("\\d{4}年\\d{1,2}月\\d{1,2}日");
            new kotlin.text.Regex("(昨天|前天|今天)\\s+\\d{1,2}:\\d{2}");
            new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)\\s+\\d{1,2}:\\d{2}");
            new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)(?!\\s*\\d{1,2}:\\d{2})");
            new kotlin.text.Regex("\\d{1,2}月\\d{1,2}日");
            new kotlin.text.Regex("\\d+(小时|分钟|天|时|分)前");
            new kotlin.text.Regex("\\d+秒前");
            kotlin.Pair v0_21 = kotlin.collections.CollectionsKt.listOf(new kotlin.text.Regex[] {v4_1, new kotlin.text.Regex("刚刚")})).iterator();
            while (v0_21.hasNext()) {
                String v2_7 = kotlin.text.Regex.find$default(((kotlin.text.Regex) v0_21.next()), p15, 0, 2, 0);
                if (v2_7 != null) {
                    String v15_9;
                    String v7_1 = v2_7.getValue();
                    String v15_8 = kotlin.text.StringsKt.indexOf$default(p15, "评论了你:", 0, 0, 6, 0);
                    int v9_3 = kotlin.text.StringsKt.indexOf$default(p15, "回复:", 0, 0, 6, 0);
                    if (v15_8 == -1) {
                        if (v9_3 == -1) {
                            v15_9 = -1;
                        } else {
                            v15_9 = (v9_3 + 3);
                        }
                    } else {
                        v15_9 = (v15_8 + 5);
                    }
                    if (v15_9 == -1) {
                    } else {
                        String v15_10 = p15.substring(v15_9, v2_7.getRange().getFirst());
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_10, "this as java.lang.String…ing(startIndex, endIndex)");
                        String v15_1 = kotlin.text.StringsKt.trim(v15_10).toString();
                        if ((kotlin.text.StringsKt.endsWith$default(v15_1, "，", 0, 2, 0)) || (kotlin.text.StringsKt.endsWith$default(v15_1, ",", 0, 2, 0))) {
                            v15_1 = kotlin.text.StringsKt.dropLast(v15_1, 1);
                        }
                        kotlin.Pair v0_7 = com.yunke.helper.script.Script.a.n();
                        String v1_1 = new StringBuilder();
                        v1_1.append("从baseText解析成功: 内容=\'");
                        v1_1.append(v15_1);
                        v1_1.append("\', 时间=\'");
                        v1_1.append(v7_1);
                        v1_1.append("\'");
                        com.yunke.util.j.a(v0_7, v1_1.toString());
                        return new kotlin.Pair(v15_1, v7_1);
                    }
                }
            }
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "从baseText未找到时间模式");
            return new kotlin.Pair("", "");
        } else {
            return new kotlin.Pair("", "");
        }
    }

    public final kotlin.Pair s(String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "msgText");
        if (!kotlin.text.StringsKt.isBlank(p13)) {
            kotlin.Pair v13_15 = kotlin.text.StringsKt.trim(p13).toString();
            String v0_2 = com.yunke.helper.script.Script.a.n();
            String v2_8 = new StringBuilder();
            v2_8.append("解析消息文本: \'");
            v2_8.append(v13_15);
            v2_8.append("\'");
            com.yunke.util.j.a(v0_2, v2_8.toString());
            String v4_3 = new kotlin.text.Regex("\\d{4}年\\d{1,2}月\\d{1,2}日");
            new kotlin.text.Regex("(昨天|前天|今天)\\s+\\d{1,2}:\\d{2}");
            new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)\\s+\\d{1,2}:\\d{2}");
            new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)(?!\\s*\\d{1,2}:\\d{2})");
            new kotlin.text.Regex("\\d{1,2}月\\d{1,2}日");
            new kotlin.text.Regex("\\d+(小时|分钟|天|时|分)前");
            new kotlin.text.Regex("\\d+秒前");
            String v0_14 = kotlin.collections.CollectionsKt.listOf(new kotlin.text.Regex[] {v4_3, new kotlin.text.Regex("刚刚")})).iterator();
            while (v0_14.hasNext()) {
                String v2_17 = kotlin.text.Regex.find$default(((kotlin.text.Regex) v0_14.next()), v13_15, 0, 2, 0);
                if (v2_17 != null) {
                    String v0_19 = v2_17.getValue();
                    String v1_5 = v13_15.substring(0, v2_17.getRange().getFirst());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "this as java.lang.String…ing(startIndex, endIndex)");
                    String v1_1 = kotlin.text.StringsKt.trim(v1_5).toString();
                    kotlin.Pair v13_1 = v13_15.substring((v2_17.getRange().getLast() + 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_1, "this as java.lang.String).substring(startIndex)");
                    kotlin.Pair v13_3 = kotlin.text.StringsKt.trim(v13_1).toString();
                    if (v13_3.length() > 0) {
                        if (v1_1.length() > 0) {
                            String v2_4 = new StringBuilder();
                            v2_4.append(v1_1);
                            v2_4.append(" ");
                            v2_4.append(v13_3);
                            v13_3 = v2_4.toString();
                        }
                        v1_1 = v13_3;
                    }
                    if ((kotlin.text.StringsKt.endsWith$default(v1_1, "，", 0, 2, 0)) || (kotlin.text.StringsKt.endsWith$default(v1_1, ",", 0, 2, 0))) {
                        v1_1 = kotlin.text.StringsKt.dropLast(v1_1, 1);
                    }
                    kotlin.Pair v13_9 = com.yunke.helper.script.Script.a.n();
                    String v2_7 = new StringBuilder();
                    v2_7.append("解析成功: 内容=\'");
                    v2_7.append(v1_1);
                    v2_7.append("\', 时间=\'");
                    v2_7.append(v0_19);
                    v2_7.append("\'");
                    com.yunke.util.j.a(v13_9, v2_7.toString());
                    return new kotlin.Pair(v1_1, v0_19);
                }
            }
            String v0_16 = com.yunke.helper.script.Script.a.n();
            String v2_13 = new StringBuilder();
            v2_13.append("未找到时间模式，返回全文本作为内容: \'");
            v2_13.append(v13_15);
            v2_13.append("\'");
            com.yunke.util.j.a(v0_16, v2_13.toString());
            return new kotlin.Pair(v13_15, "");
        } else {
            return new kotlin.Pair("", "");
        }
    }

    public final void u(String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskKeyStr");
        if (!android.text.TextUtils.isEmpty(p3)) {
            StringBuilder v0_6 = new com.yunke.common.net.request.TaskCompleteBody();
            v0_6.setUserId(com.yunke.common.i.d().getUserId());
            v0_6.setTaskKey(p3);
            v0_6.setDoStatus(p4);
            String v3_3 = com.yunke.common.net.d.with().O0(v0_6).execute();
            String v4_2 = com.yunke.helper.script.Script.a.n();
            String v3_5 = com.yunke.util.GsonUtils.a.d(v3_3.body());
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("上传数据---");
            v0_3.append(v3_5);
            com.yunke.util.j.c(v4_2, v0_3.toString());
            return;
        } else {
            return;
        }
    }
}
