package com.yunke.helper.script.sendprivatemsg;
public final class WechatVideoCommentGetSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg a;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState b;
    private static java.util.List c;
    private static java.util.List d;
    private static com.yunke.repository.model.TiktokSendActionModel e;
    private static com.yunke.repository.model.WechatVideoCommentTaskModel f;
    private static int g;
    private static boolean h;
    private static int i;
    private static String j;
    private static int k;
    private static boolean l;
    public static final int m;

    static WechatVideoCommentGetSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.b = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.c = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.d = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.g = 50;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.j = "";
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.m = 8;
        return;
    }

    private WechatVideoCommentGetSendPrivateMsg()
    {
        return;
    }

    private final boolean A()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入发现列表页");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入发现列表页");
        int v0_5 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_4 = v0_5.q("TextView").n0("发现").w0(1).P(1000);
        if (v1_4 != null) {
            v1_4.q0();
            v0_5.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean B()
    {
        com.yunke.rpa.uni.UiObject v1_2;
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_1 = v0.q("android.widget.TextView").n0("视频号").w0(1).P(1000);
        kotlin.Unit v5 = 0;
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_1.q0();
            v1_2 = kotlin.Unit.INSTANCE;
        }
        if (v1_2 != null) {
            v0.P0(2000);
            String v7_3 = v0.q("Button").o0("我知道了").P(1000);
            if (v7_3 != null) {
                v7_3.q0();
                v0.P0(1000);
            }
            com.yunke.rpa.uni.UiObject v1_7 = v0.q("Button").o0("不再提醒").P(1000);
            if (v1_7 != null) {
                v1_7.q0();
                v0.P0(1000);
            }
            com.yunke.rpa.uni.UiObject v1_12 = v0.q("android.widget.ImageView").v("个人中心").w0(1).P(1000);
            if (v1_12 != null) {
                v1_12.q0();
                v5 = kotlin.Unit.INSTANCE;
            }
            if (v5 != null) {
                v0.P0(1000);
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void a(String p2)
    {
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.d.add(p2);
        if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.d.size() > 1000) {
            java.util.List v2_5 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.d;
            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.d = kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.drop(v2_5, (v2_5.size() / 2)));
        }
        return;
    }

    private final boolean b()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.k;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.k = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final int c(String p7)
    {
        int v0_0 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.f;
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

    private final com.yunke.rpa.uni.UiObject d()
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
                    v0_3 = ((com.yunke.rpa.uni.UiObject) v0_1.get(1));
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

    private final void e()
    {
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.h = 0;
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.d.clear();
        int v0_8 = com.yunke.common.utils.b0.h("key_wx_video_comment_history", "");
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            int v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg$getHistory$fromJson$1().getType()));
            if ((v0_2 != 0) && (!v0_2.isEmpty())) {
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.d.addAll(v0_2);
                com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.h = 1;
            }
            int v0_6 = com.yunke.helper.script.Script.a.n();
            java.util.List v1_5 = com.yunke.util.GsonUtils.a.d(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.d);
            StringBuilder v2_5 = new StringBuilder();
            v2_5.append("记录---");
            v2_5.append(v1_5);
            com.yunke.util.j.a(v0_6, v2_5.toString());
            return;
        } else {
            return;
        }
    }

    private final com.yunke.repository.model.TiktokSendActionModel f()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.e = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        com.yunke.repository.model.TiktokSendActionModel v0_1 = com.yunke.rpa.api.By.a;
        String v2_10 = v0_1.q("TextView").n0("我").w0(1).P(200);
        if (v2_10 == null) {
            com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, "需要点击“我”按钮，然后进入到我的页面", 0, 0, 0, 0, 0, 0, 0, 0, 0, 2095098, 0);
        } else {
            v2_10.q0();
        }
        v0_1.P0(1000);
        String v2_12 = com.blankj.utilcode.util.g1.i();
        String v1_18 = v0_1.q("TextView").r0("微信号").P(1000);
        if ((v1_18 != null) && (!android.text.TextUtils.isEmpty(v1_18.getText()))) {
            String v8_6 = com.yunke.helper.script.Script.a;
            StringBuilder v9_6 = v8_6.n();
            String v10_3 = v1_18.Q0();
            String v11_3 = new StringBuilder();
            v11_3.append("----微信号：");
            v11_3.append(v10_3);
            com.yunke.util.j.a(v9_6, v11_3.toString());
            StringBuilder v9_9 = String.valueOf(v1_18.getText()).substring(4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_9, "this as java.lang.String).substring(startIndex)");
            String v10_7 = v8_6.n();
            String v11_5 = new StringBuilder();
            v11_5.append("substring---");
            v11_5.append(v9_9);
            com.yunke.util.j.a(v10_7, v11_5.toString());
            String v10_0 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.e;
            if (v10_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                v10_0 = 0;
            }
            v10_0.setId(v9_9);
            String v1_3 = v0_1.q("android.view.View").h(0, 0, v2_12, v1_18.l().top).P(100);
            if (v1_3 != null) {
                String v2_1 = v8_6.n();
                String v8_0 = v1_3.getText();
                StringBuilder v9_4 = new StringBuilder();
                v9_4.append("---text---");
                v9_4.append(v8_0);
                com.yunke.util.j.a(v2_1, v9_4.toString());
                String v2_2 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.e;
                if (v2_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    v2_2 = 0;
                }
                v2_2.setName(v1_3.Q0());
            }
        }
        String v1_6 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.e;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v1_6 = 0;
        }
        if (android.text.TextUtils.isEmpty(v1_6.getName())) {
            String v1_9 = com.yunke.helper.util.WechatUI.ID_MY_PAGE_REMARK_8056;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "ID_MY_PAGE_REMARK_8056");
            String v1_12 = v0_1.X(v1_9).w0(1).P(1000);
            if (v1_12 != null) {
                String v2_5 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.e;
                if (v2_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    v2_5 = 0;
                }
                v2_5.setName(v1_12.Q0());
                String v2_7 = com.yunke.helper.script.Script.a.n();
                String v1_13 = v1_12.getText();
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("---text--id===");
                v3_3.append(v1_13);
                com.yunke.util.j.a(v2_7, v3_3.toString());
            }
        }
        v0_1.P0(1000);
        com.yunke.repository.model.TiktokSendActionModel v0_2 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.e;
        if (v0_2 != null) {
            return v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            return 0;
        }
    }

    private final boolean h(String p16, String p17, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p18)
    {
        p18.setComment(p17);
        String v2_10 = com.yunke.rpa.api.By.a;
        v2_10.P0(2500);
        kotlin.Unit v12 = 0;
        if (v2_10.q("android.view.ViewGroup").w("赞").P(1000) != null) {
            v2_10.f();
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回下111");
        } else {
            v2_10.P0(4000);
            String v5_13 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v5_13.n(), "没找到赞控件");
            if (com.yunke.rpa.uni.BySelector.Q(v2_10.q("android.widget.EditText").w0(1), 0, 1, 0) != null) {
                com.yunke.util.j.a(v5_13.n(), "找到输入框");
                v2_10.f();
                v2_10.P0(2500);
                if (com.yunke.rpa.uni.BySelector.Q(v2_10.q("android.widget.EditText").w0(1), 0, 1, 0) != null) {
                    v2_10.f();
                    v2_10.P0(2000);
                    com.yunke.util.j.a(v5_13.n(), "找到了输入框，返回下1");
                }
                String v3_33;
                v2_10.P0(1500);
                if (com.yunke.rpa.uni.BySelector.Q(v2_10.X("com.tencent.mm:id/d4v").w0(1), 0, 1, 0) == null) {
                    v3_33 = 0;
                } else {
                    v2_10.f();
                    v2_10.P0(2000);
                    com.yunke.util.j.a(v5_13.n(), "还在评论列表页，返回下");
                    v3_33 = kotlin.Unit.INSTANCE;
                }
                if (v3_33 != null) {
                    v2_10.P0(2000);
                    if (com.yunke.rpa.uni.BySelector.Q(v2_10.X("com.tencent.mm:id/rrf").w0(1), 0, 1, 0) == null) {
                        v2_10.P0(2000);
                        if (com.yunke.rpa.uni.BySelector.Q(v2_10.q("android.widget.EditText").w0(1), 0, 1, 0) != null) {
                            v2_10.f();
                            v2_10.P0(2000);
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了输入框，返回下2");
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到了数据分析");
                    }
                    if (com.yunke.rpa.uni.BySelector.Q(v2_10.X("com.tencent.mm:id/aa9").w0(1), 0, 1, 0) != null) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进到了视频播放页，可以去查看标题了");
                    }
                    String v4_5;
                    String v4_4 = v2_10.X("com.tencent.mm:id/o45").w0(1).P(1000);
                    if (v4_4 == null) {
                        v4_5 = 0;
                    } else {
                        p18.setVideoName(v4_4.Q0());
                        v2_10.f();
                        com.yunke.rpa.api.By.Q0(v2_10, 0, 1, 0);
                        v4_5 = kotlin.Unit.INSTANCE;
                    }
                    if (v4_5 == null) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到标题view");
                    }
                    if (!this.b()) {
                        if (android.text.TextUtils.isEmpty(p18.getVideoName())) {
                            String v4_15;
                            v2_10.P0(2000);
                            String v4_14 = v2_10.X("com.tencent.mm:id/o45").w0(1).P(1000);
                            if (v4_14 == null) {
                                v4_15 = 0;
                            } else {
                                p18.setVideoName(v4_14.Q0());
                                v2_10.f();
                                com.yunke.rpa.api.By.Q0(v2_10, 0, 1, 0);
                                v4_15 = kotlin.Unit.INSTANCE;
                            }
                            if (v4_15 == null) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找不到视频名称1");
                            }
                        }
                        if (android.text.TextUtils.isEmpty(p18.getVideoName())) {
                            v2_10.P0(2000);
                            String v3_11 = v2_10.X("com.tencent.mm:id/o45").w0(1).P(1000);
                            if (v3_11 != null) {
                                p18.setVideoName(v3_11.Q0());
                                v2_10.f();
                                com.yunke.rpa.api.By.Q0(v2_10, 0, 1, 0);
                                v12 = kotlin.Unit.INSTANCE;
                            }
                            if (v12 == null) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找不到视频名称2");
                            }
                        }
                        String v2_2 = p18.getThirdFriendNickName();
                        String v3_15 = p18.getVideoName();
                        String v4_22 = new StringBuilder();
                        v4_22.append(v2_2);
                        v4_22.append(p17);
                        v4_22.append(v3_15);
                        int v0_1 = v4_22.toString();
                        String v2_4 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.d.contains(v0_1);
                        if ((!com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.d.isEmpty()) && (v2_4 != null)) {
                            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.i = (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.i + 1);
                        } else {
                            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.i = 0;
                            this.a(v0_1);
                            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.c.add(p18);
                            int v0_5 = com.yunke.helper.script.Script.a;
                            String v2_5 = v0_5.n();
                            String v3_20 = com.yunke.util.GsonUtils.a.d(p18);
                            String v4_25 = new StringBuilder();
                            v4_25.append("获取内容实体---");
                            v4_25.append(v3_20);
                            com.yunke.util.j.a(v2_5, v4_25.toString());
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("获取评论完成");
                            int v0_6 = v0_5.n();
                            String v1_1 = p18.getThirdFriendNickName();
                            String v2_9 = new StringBuilder();
                            v2_9.append(v1_1);
                            v2_9.append("获取消息完成");
                            com.yunke.util.j.a(v0_6, v2_9.toString());
                        }
                        return 1;
                    } else {
                        return 0;
                    }
                }
            }
            if (com.yunke.rpa.uni.BySelector.Q(v2_10.X("com.tencent.mm:id/d4v").w0(1), 0, 1, 0) != null) {
                v2_10.f();
                v2_10.P0(2000);
                com.yunke.util.j.a(v5_13.n(), "还在评论列表页，返回下");
            }
        }
    }

    private final boolean j(com.yunke.repository.db.table.AppInstanceModel p7)
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_1 = v0.q("android.widget.TextView").n0("视频号消息").w0(1).P(1000);
        if (v1_1 != null) {
            v1_1.q0();
            v0.P0(1000);
            com.yunke.rpa.uni.UiObject v1_5 = v0.q("android.widget.HorizontalScrollView").w0(1).P(2000);
            kotlin.Unit v3_2 = 0;
            if (v1_5 != null) {
                com.yunke.rpa.uni.UiObject v1_7 = v1_5.N(v0.A("评论").w0(1));
                if (v1_7 != null) {
                    v1_7.q0();
                    v0.P0(1500);
                    v3_2 = kotlin.Unit.INSTANCE;
                }
                if (v3_2 != null) {
                    v3_2 = kotlin.Unit.INSTANCE;
                } else {
                    return 0;
                }
            }
            if (v3_2 != null) {
                this.n(p7);
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean k()
    {
        if (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.i <= 2) {
            return 0;
        } else {
            int v0_4 = com.yunke.helper.script.Script.a.n();
            StringBuilder v2_0 = new StringBuilder();
            v2_0.append("重复次数超过了");
            v2_0.append(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.i);
            com.yunke.util.j.a(v0_4, v2_0.toString());
            return 1;
        }
    }

    private final boolean l()
    {
        String v1_0 = 0;
        do {
            StringBuilder v2_0 = com.yunke.rpa.api.By.a;
            v2_0.P0(1000);
            if (!this.b()) {
                boolean v5_2 = v2_0.q("android.widget.HorizontalScrollView").w0(1).P(500);
                if ((!v5_2) || (v5_2.N(v2_0.A("评论").w0(1)) == null)) {
                    v1_0++;
                    if (!com.yunke.helper.script.util.WechatScriptUtil.a.d0()) {
                        v2_0.f();
                        v2_0.P0(1000);
                        StringBuilder v2_2 = com.yunke.helper.script.Script.a.n();
                        long v3_2 = new StringBuilder();
                        v3_2.append("返回次数");
                        v3_2.append(v1_0);
                        com.yunke.util.j.a(v2_2, v3_2.toString());
                    } else {
                        if ((this.A()) || (this.A())) {
                            if (!this.b()) {
                                if (this.B()) {
                                    this.j(0);
                                    v2_0.P0(1500);
                                    String v0_3 = com.yunke.helper.script.Script.a.n();
                                    StringBuilder v2_5 = new StringBuilder();
                                    v2_5.append("返回次数");
                                    v2_5.append(v1_0);
                                    v2_5.append("---到首页了，从新进入到评论列表页进行重试");
                                    com.yunke.util.j.a(v0_3, v2_5.toString());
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
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } while(v1_0 < 10);
        return 0;
    }

    private final void m(java.util.List p5)
    {
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v0_3 = com.yunke.helper.script.Script.a.n();
        String v1_2 = com.yunke.util.GsonUtils.a.d(p5);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("发送内容实体---");
        v2_1.append(v1_2);
        com.yunke.util.j.a(v0_3, v2_1.toString());
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.l = 1;
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.z(p5);
        return;
    }

    private final boolean n(com.yunke.repository.db.table.AppInstanceModel p32)
    {
        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.b);
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入评论列表");
        while(true) {
            int v2_0 = 0;
            if (!this.b()) {
                com.yunke.rpa.api.By.a.P0(1000);
                String v5_4 = 1;
                if (!this.r()) {
                    if (!this.k()) {
                        boolean v1_5 = com.yunke.helper.script.Script.a;
                        com.yunke.util.j.a(v1_5.n(), "进入");
                        com.yunke.rpa.uni.UiObject v6_1 = this.d();
                        if (v6_1 != null) {
                            int v7_1 = v6_1.p();
                            boolean v1_6 = v1_5.n();
                            int v8_1 = new StringBuilder();
                            v8_1.append("进入消息列表---");
                            v8_1.append(v7_1);
                            com.yunke.util.j.a(v1_6, v8_1.toString());
                            if (v7_1 != 0) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读评论");
                                boolean v1_17 = 0;
                                while (v1_17 < v7_1) {
                                    if (!this.b()) {
                                        if (!this.k()) {
                                            int v16_0;
                                            int v8_8 = v6_1.o(v1_17);
                                            if (v8_8 != 0) {
                                                if (v8_8.isVisibleToUser()) {
                                                    String v9_12 = com.yunke.rpa.api.By.a;
                                                    java.util.List v11_2 = v8_8.I(v9_12.q("android.widget.TextView").w0(v5_4));
                                                    com.yunke.helper.script.Script v13_10 = v8_8.N(v9_12.S0("回复").w0(v5_4));
                                                    if (v13_10 != null) {
                                                        com.yunke.repository.model.TiktokSendActionModel v14_5 = com.yunke.helper.script.Script.a.n();
                                                        com.yunke.helper.script.Script v13_11 = v13_10.Q0();
                                                        int v15_7 = new StringBuilder();
                                                        v15_7.append("回复找到了1");
                                                        v15_7.append(v13_11);
                                                        com.yunke.util.j.a(v14_5, v15_7.toString());
                                                    }
                                                    com.yunke.repository.db.table.AppInstanceModel v3_18 = v8_8.N(v9_12.z("回复").w0(v5_4));
                                                    if (v3_18 != null) {
                                                        String v4_0 = com.yunke.helper.script.Script.a.n();
                                                        com.yunke.repository.db.table.AppInstanceModel v3_0 = v3_18.F();
                                                        String v9_1 = new StringBuilder();
                                                        v9_1.append("回复找到了2");
                                                        v9_1.append(v3_0);
                                                        com.yunke.util.j.a(v4_0, v9_1.toString());
                                                    }
                                                    if ((v11_2 != null) && (!v11_2.isEmpty())) {
                                                        com.yunke.repository.db.table.AppInstanceModel v3_3 = v11_2.size();
                                                        String v4_1 = v2_0;
                                                        while (v4_1 < v3_3) {
                                                            String v9_10 = com.yunke.helper.script.Script.a.n();
                                                            String v12_10 = v11_2.size();
                                                            com.yunke.helper.script.Script v13_7 = ((com.yunke.rpa.uni.UiObject) v11_2.get(v4_1)).Q0();
                                                            com.yunke.repository.model.TiktokSendActionModel v14_3 = new StringBuilder();
                                                            v14_3.append("baseTextView====");
                                                            v14_3.append(v12_10);
                                                            v14_3.append("----");
                                                            v14_3.append(v4_1);
                                                            v14_3.append("----");
                                                            v14_3.append(v13_7);
                                                            com.yunke.util.j.a(v9_10, v14_3.toString());
                                                            v4_1++;
                                                        }
                                                        if (!this.b()) {
                                                            String v4_6;
                                                            com.yunke.repository.db.table.AppInstanceModel v3_5 = com.yunke.rpa.api.By.a;
                                                            String v4_5 = v8_8.N(v3_5.X("com.tencent.mm:id/kbq").w0(v5_4));
                                                            String v9_2 = "";
                                                            if (v4_5 == null) {
                                                                v4_6 = "";
                                                            } else {
                                                                v4_6 = v4_5.Q0();
                                                            }
                                                            String v12_5;
                                                            String v12_4 = v8_8.N(v3_5.X("com.tencent.mm:id/o7z").w0(v5_4));
                                                            if (v12_4 == null) {
                                                                v12_5 = "";
                                                            } else {
                                                                v12_5 = v12_4.Q0();
                                                            }
                                                            com.yunke.helper.script.Script v13_3 = v8_8.N(v3_5.X("com.tencent.mm:id/jt2").w0(v5_4));
                                                            if (v13_3 != null) {
                                                                v9_2 = v13_3.Q0();
                                                            }
                                                            com.yunke.helper.script.Script v13_4 = com.yunke.helper.script.Script.a;
                                                            com.yunke.repository.model.TiktokSendActionModel v14_0 = v13_4.n();
                                                            int v15_1 = new StringBuilder();
                                                            v16_0 = v5_4;
                                                            v15_1.append("id===-----");
                                                            v15_1.append(v4_6);
                                                            v15_1.append("=====");
                                                            v15_1.append(v12_5);
                                                            v15_1.append("=====");
                                                            v15_1.append(v9_2);
                                                            com.yunke.util.j.a(v14_0, v15_1.toString());
                                                            com.yunke.repository.model.TiktokSendActionModel v14_1 = 0;
                                                            if (!android.text.TextUtils.isEmpty(v4_6)) {
                                                                if (!this.b()) {
                                                                    if ((android.text.TextUtils.isEmpty(v12_5)) && (v11_2.size() >= 3)) {
                                                                        String v5_15 = ((com.yunke.rpa.uni.UiObject) v11_2.get(1)).Q0();
                                                                        if (!kotlin.text.StringsKt.contains$default(v5_15, "互动", 0, 2, 0)) {
                                                                            v12_5 = v5_15;
                                                                        } else {
                                                                            v12_5 = ((com.yunke.rpa.uni.UiObject) v11_2.get(2)).Q0();
                                                                        }
                                                                    }
                                                                    if (!this.b()) {
                                                                        int v2_16 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.f;
                                                                        if (v2_16 == 0) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                            v2_16 = 0;
                                                                        }
                                                                        if ((v2_16.getFilterEnabled() != 1) || (this.c(com.yunke.common.util.DateUtils.a.b(v12_5)) < 1)) {
                                                                            if ((!android.text.TextUtils.isEmpty(v4_6)) && ((!android.text.TextUtils.isEmpty(v9_2)) && (!kotlin.text.StringsKt.contains$default(v9_2, "该评论已删除", 0, 2, 0)))) {
                                                                                int v2_26 = v13_4.n();
                                                                                String v5_19 = new StringBuilder();
                                                                                v5_19.append("进入消息列表---index---");
                                                                                v5_19.append(v1_17);
                                                                                v5_19.append("---");
                                                                                v5_19.append(v7_1);
                                                                                v5_19.append("---");
                                                                                v5_19.append(v4_6);
                                                                                v5_19.append("---");
                                                                                v5_19.append(v12_5);
                                                                                v5_19.append("--");
                                                                                v5_19.append(v9_2);
                                                                                com.yunke.util.j.a(v2_26, v5_19.toString());
                                                                                v5_4 = 1;
                                                                                int v2_29 = v8_8.N(v3_5.R0(v4_6).w0(1));
                                                                                if (v2_29 != 0) {
                                                                                    if (!this.b()) {
                                                                                        if ((!v2_29.isClickable()) || (!v2_29.isEnabled())) {
                                                                                            v2_29.q0();
                                                                                        } else {
                                                                                            v2_29.q0();
                                                                                        }
                                                                                        v3_5.P0(1000);
                                                                                        int v2_30 = new com.yunke.repository.model.WechatVideoCommentSimpleRecordModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                                                                                        v2_30.setTaskKey(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.j);
                                                                                        com.yunke.repository.db.table.AppInstanceModel v3_8 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.e;
                                                                                        if (v3_8 == null) {
                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                            v3_8 = 0;
                                                                                        }
                                                                                        v2_30.setThirdUserId(v3_8.getId());
                                                                                        com.yunke.repository.db.table.AppInstanceModel v3_10 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.e;
                                                                                        if (v3_10 != null) {
                                                                                            v14_1 = v3_10;
                                                                                        } else {
                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                        }
                                                                                        v2_30.setThirdUserNickName(v14_1.getName());
                                                                                        this.y(p32, v2_30, v4_6, v9_2);
                                                                                        if (!this.b()) {
                                                                                            this.l();
                                                                                            if (v1_17 == (v7_1 - 1)) {
                                                                                                if (this.q(v6_1)) {
                                                                                                    break;
                                                                                                }
                                                                                                return 1;
                                                                                            }
                                                                                        } else {
                                                                                            return 0;
                                                                                        }
                                                                                    } else {
                                                                                        return 0;
                                                                                    }
                                                                                } else {
                                                                                    if (v1_17 != (v7_1 - 1)) {
                                                                                        v16_0 = v5_4;
                                                                                    } else {
                                                                                        if (this.q(v6_1)) {
                                                                                            break;
                                                                                        }
                                                                                        return 1;
                                                                                    }
                                                                                    v1_17++;
                                                                                    v5_4 = v16_0;
                                                                                    v2_0 = 0;
                                                                                }
                                                                            } else {
                                                                                v16_0 = 1;
                                                                                if (v1_17 == (v7_1 - 1)) {
                                                                                    if (this.q(v6_1)) {
                                                                                        break;
                                                                                    }
                                                                                    return 1;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            com.yunke.util.j.a(v13_4.n(), "时间不符");
                                                                            return 1;
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                v4_6 = ((com.yunke.rpa.uni.UiObject) v11_2.get(v2_0)).Q0();
                                                                if (!android.text.TextUtils.isEmpty(v4_6)) {
                                                                    String v5_10 = v16_0;
                                                                    int v2_7 = com.yunke.rpa.uni.BySelector.G(v3_5.n(((com.yunke.rpa.uni.UiObject) v11_2.get(v2_0)).l().right, ((com.yunke.rpa.uni.UiObject) v11_2.get(v2_0)).l().top, v8_8.l().right, v8_8.l().bottom).m("android.widget.TextView").w0(v5_10), 0, v5_10, 0);
                                                                    if ((v2_7 != 0) && (!v2_7.isEmpty())) {
                                                                        v9_2 = ((com.yunke.rpa.uni.UiObject) v2_7.get(0)).Q0();
                                                                    } else {
                                                                        if (v1_17 == (v7_1 - 1)) {
                                                                            if (this.q(v6_1)) {
                                                                                break;
                                                                            }
                                                                            return 1;
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (v1_17 != (v7_1 - 1)) {
                                                                    } else {
                                                                        if (this.q(v6_1)) {
                                                                            break;
                                                                        }
                                                                        return v16_0;
                                                                    }
                                                                }
                                                            }
                                                            v16_0 = 1;
                                                        } else {
                                                            return v2_0;
                                                        }
                                                    } else {
                                                        v16_0 = v5_4;
                                                        if (v1_17 == (v7_1 - 1)) {
                                                            if (this.q(v6_1)) {
                                                                break;
                                                            }
                                                            return v16_0;
                                                        }
                                                    }
                                                } else {
                                                    if (v1_17 != (v7_1 - 1)) {
                                                    } else {
                                                        if (this.q(v6_1)) {
                                                            break;
                                                        }
                                                        return v5_4;
                                                    }
                                                }
                                            } else {
                                                if (v1_17 != (v7_1 - 1)) {
                                                } else {
                                                    if (this.q(v6_1)) {
                                                        break;
                                                    }
                                                    return v5_4;
                                                }
                                            }
                                        } else {
                                            return v5_4;
                                        }
                                    } else {
                                        return v2_0;
                                    }
                                }
                                if (!this.b()) {
                                    com.yunke.rpa.api.By.a.P0(1000);
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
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
                        return 1;
                    }
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        }
        return v16_0;
    }

    static synthetic boolean o(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.n(p1);
    }

    private final void p()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final boolean q(com.yunke.rpa.uni.UiObject p4)
    {
        boolean v4_1 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.x(p4, com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.b);
        com.yunke.rpa.api.By.a.P0(1300);
        return v4_1;
    }

    private final boolean r()
    {
        if ((!com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.c.isEmpty()) && (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.c.size() >= com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.g)) {
            com.yunke.rpa.api.By v0_2 = new java.util.ArrayList();
            v0_2.addAll(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.c);
            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.c.clear();
            this.m(v0_2);
            com.yunke.rpa.api.By.a.P0(3000);
        }
        return 0;
    }

    public static synthetic boolean v(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.u(p1, p2);
    }

    private final boolean w(com.yunke.repository.db.table.AppInstanceModel p6)
    {
        this.p();
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.c.clear();
        if (!this.b()) {
            if (p6 == null) {
                com.yunke.helper.util.g.Q(com.yunke.helper.UiApp.mContext);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动微信中，请稍等...");
                boolean v0_4 = com.yunke.rpa.api.By.a;
                v0_4.P0(2000);
                if (com.yunke.helper.script.util.WechatScriptUtil.a.k()) {
                    v0_4.P0(2000);
                }
            }
            boolean v0_5 = com.yunke.helper.script.util.WechatScriptUtil.a;
            if (v0_5.Z()) {
                if (!this.b()) {
                    com.yunke.rpa.api.By.a.P0(3000);
                    if (!this.b()) {
                        String v2_7;
                        if (p6 == null) {
                            v2_7 = 0;
                        } else {
                            v2_7 = p6.getIndex();
                        }
                        if (com.yunke.helper.script.util.WechatScriptUtil.j0(v0_5, v2_7, 0, 2, 0)) {
                            if (!this.b()) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                if (!android.text.TextUtils.isEmpty(this.f().getId())) {
                                    if (!this.b()) {
                                        if ((this.A()) || (this.A())) {
                                            if (!this.b()) {
                                                if (this.B()) {
                                                    if (!this.b()) {
                                                        if (!this.r()) {
                                                            this.j(p6);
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
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                com.yunke.helper.utils.WindowConsoleLogUtils v6_2 = com.yunke.rpa.api.By.a;
                v6_2.U();
                v6_2.P0(1000);
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean x(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.w(p1);
    }

    private final boolean y(com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p4, String p5, String p6)
    {
        int v3_4 = com.yunke.helper.script.Script.a.n();
        long v0_2 = new StringBuilder();
        v0_2.append("进入详情页---");
        v0_2.append(p5);
        com.yunke.util.j.a(v3_4, v0_2.toString());
        p4.setThirdFriendNickName(p5);
        com.yunke.rpa.api.By.a.P0(2500);
        this.h("", p6, p4);
        return 1;
    }

    static synthetic boolean z(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = 0;
        }
        return p0.y(p1, p2, p3, p4);
    }

    public final boolean g()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.l;
    }

    public final String i()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.j;
    }

    public final void s(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.l = p1;
        return;
    }

    public final void t(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.j = p2;
        return;
    }

    public final boolean u(String p10, com.yunke.repository.db.table.AppInstanceModel p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskConfigs");
        StringBuilder v2_0 = 0;
        if (com.yunke.helper.util.g.P()) {
            if (!android.text.TextUtils.isEmpty(p10)) {
                String v1_6 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(p10, com.yunke.common.net.entity.TaskEntity));
                if (v1_6 != null) {
                    if (v1_6.getInteractConfig() == null) {
                        String v1_10 = com.yunke.common.utils.b0.h("key_auto_wechat_video_comment_setting", "");
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "getString(SP.KEY_AUTO_WE…IDEO_COMMENT_SETTING, \"\")");
                        if (!android.text.TextUtils.isEmpty(v1_10)) {
                            String v1_11 = new com.google.gson.Gson().fromJson(v1_10, com.yunke.repository.model.WechatVideoCommentTaskModel);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "Gson().fromJson(taskConf…entTaskModel::class.java)");
                            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.f = ((com.yunke.repository.model.WechatVideoCommentTaskModel) v1_11);
                        } else {
                            return 0;
                        }
                    } else {
                        String v3_15 = v1_6.getInteractConfig();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_15, "it.interactConfig");
                        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.f = v3_15;
                        String v1_14 = v1_6.getTaskKey();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "it.taskKey");
                        com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.j = v1_14;
                    }
                }
            } else {
                String v1_15 = com.yunke.common.utils.b0.h("key_auto_wechat_video_comment_setting", "");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_15, "getString(SP.KEY_AUTO_WE…IDEO_COMMENT_SETTING, \"\")");
                if (!android.text.TextUtils.isEmpty(v1_15)) {
                    String v1_16 = new com.google.gson.Gson().fromJson(v1_15, com.yunke.repository.model.WechatVideoCommentTaskModel);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "Gson().fromJson(taskConf…entTaskModel::class.java)");
                    com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.f = ((com.yunke.repository.model.WechatVideoCommentTaskModel) v1_16);
                } else {
                    return 0;
                }
            }
            String v1_18 = com.yunke.helper.script.Script.a;
            String v3_17 = v1_18.n();
            com.yunke.repository.db.table.PendingTasksModel v4_8 = new StringBuilder();
            v4_8.append("taskConfigs=");
            v4_8.append(p10);
            com.yunke.util.j.a(v3_17, v4_8.toString());
            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.i = 0;
            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.l = 0;
            com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.c.clear();
            this.e();
            int v10_2 = this.w(p11);
            if (!com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.d.isEmpty()) {
                com.yunke.common.utils.b0.s("key_wx_video_comment_history", com.yunke.util.GsonUtils.a.d(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.d));
            }
            if (!com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.c.isEmpty()) {
                this.m(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.c);
            }
            com.yunke.common.utils.b0.s("key_auto_wechat_video_comment_time", com.yunke.helper.utils.DateTimeFormatterUtil.a.n());
            com.yunke.repository.db.table.PendingTasksModel v4_1 = -1;
            if ((!this.k()) || (!com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.c.isEmpty())) {
                if ((!com.yunke.util.TaskAutoManager.a.k()) && (com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.l)) {
                    com.yunke.helper.task.data.z0.j(v1_18.n(), "评论获取完成，等待生成回复中", 0, "", -1);
                    v10_2 = 1;
                }
            } else {
                com.yunke.helper.task.data.z0.j(v1_18.n(), "没有获取到新评论", 0, "", -1);
                v10_2 = 1;
                v2_0 = 1;
            }
            if (v2_0 == null) {
                if (v10_2 != 0) {
                    v4_1 = 2;
                }
            } else {
                v4_1 = 3;
            }
            StringBuilder v2_1 = com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.a;
            v2_1.u(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.j, v4_1);
            v2_1.f(p11, v10_2, com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.j);
            String v11_1 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.e;
            StringBuilder v2_2 = 0;
            if (v11_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                v11_1 = 0;
            }
            if ((!android.text.TextUtils.isEmpty(v11_1.getId())) && ((!android.text.TextUtils.isEmpty(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.j)) && (v10_2 != 0))) {
                String v11_6 = com.yunke.repository.db.AppDB.Companion;
                com.yunke.repository.db.table.PendingTasksModel v4_2 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "mContext");
                com.yunke.repository.db.table.PendingTasksModel v4_4 = v11_6.get(v4_2).getPendingTasksDao();
                String v5_3 = com.yunke.common.i.d().getUserId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "getUser().userId");
                com.yunke.repository.db.table.PendingTasksModel v4_5 = v4_4.getPendingTasks(v5_3, com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.j);
                if (v4_5 == null) {
                    String v1_9 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "mContext");
                    String v0_2 = com.yunke.login.l0.C().userId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getNotNullAPPUser().userId");
                    com.yunke.helper.autoTask.TaskWindowsManager.a.m(v1_9, v0_2, com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.j);
                } else {
                    StringBuilder v2_3;
                    if (v4_5.getWechatId().length() <= 0) {
                        String v5_6 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.e;
                        if (v5_6 != null) {
                            v2_2 = v5_6;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                        }
                        v2_3 = v2_2.getId();
                    } else {
                        String v5_7 = v4_5.getWechatId();
                        com.yunke.repository.model.TiktokSendActionModel v6_3 = com.yunke.helper.script.sendprivatemsg.WechatVideoCommentGetSendPrivateMsg.e;
                        if (v6_3 != null) {
                            v2_2 = v6_3;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                        }
                        StringBuilder v2_4 = v2_2.getId();
                        String v3_12 = new StringBuilder();
                        v3_12.append(v5_7);
                        v3_12.append(",");
                        v3_12.append(v2_4);
                        v2_3 = v3_12.toString();
                    }
                    v4_5.setWechatId(v2_3);
                    StringBuilder v2_7 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "mContext");
                    v11_6.get(v2_7).getPendingTasksDao().pendingTasksInsert(v4_5);
                    String v11_12 = v1_18.n();
                    String v1_7 = v4_5.getWechatId();
                    StringBuilder v2_9 = new StringBuilder();
                    v2_9.append("更新任务wechatId成功: ");
                    v2_9.append(v1_7);
                    com.yunke.util.j.a(v11_12, v2_9.toString());
                }
            }
            return v10_2;
        } else {
            com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
            return 0;
        }
    }
}
