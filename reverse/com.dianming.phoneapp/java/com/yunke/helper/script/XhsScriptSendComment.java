package com.yunke.helper.script;
public final class XhsScriptSendComment {
    public static final com.yunke.helper.script.XhsScriptSendComment a;
    private static String b;
    private static java.util.List c;
    private static com.yunke.repository.model.SendCommentModel d;
    private static int e;
    private static final java.util.List f;
    private static volatile boolean g;
    private static java.util.concurrent.Future h;
    private static java.util.concurrent.ScheduledExecutorService i;
    public static final int j;

    static XhsScriptSendComment()
    {
        com.yunke.helper.script.XhsScriptSendComment.a = new com.yunke.helper.script.XhsScriptSendComment();
        com.yunke.helper.script.XhsScriptSendComment.b = "";
        com.yunke.helper.script.XhsScriptSendComment.c = new java.util.ArrayList();
        String v3 = "拒绝";
        String v5 = "暂不公开";
        String v7 = "以后再说";
        String v9 = "知道了";
        String v11 = "仅在使用该应用时允许";
        com.yunke.helper.script.XhsScriptSendComment.f = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        com.yunke.helper.script.XhsScriptSendComment.j = 8;
        return;
    }

    private XhsScriptSendComment()
    {
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.XhsScriptSendComment.d();
        return;
    }

    private final boolean b()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.XhsScriptSendComment.e;
            if (v2_1 == null) {
                com.yunke.helper.script.XhsScriptSendComment.e = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
                this.m(com.yunke.helper.script.XhsScriptSendComment.b, 1);
            }
        }
        return v1;
    }

    private final void c()
    {
        int v0_1;
        int v0_0 = com.yunke.helper.script.XhsScriptSendComment.i;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.script.k());
        }
        com.yunke.helper.script.XhsScriptSendComment.h = v0_1;
        return;
    }

    private static final void d()
    {
        while ((!com.yunke.helper.script.XhsScriptSendComment.g) && ((!com.yunke.helper.script.XhsScriptSendComment.a.b()) && (!com.yunke.helper.script.XhsScriptSendComment.g))) {
            java.util.Iterator v0_1 = com.yunke.helper.script.XhsScriptSendComment.f.iterator();
            while (v0_1.hasNext()) {
                String v2_0 = com.yunke.helper.script.XhsScriptSendComment.a;
                if ((!v2_0.b()) && (!com.yunke.helper.script.XhsScriptSendComment.g)) {
                    try {
                        String v1_3 = v2_0.h(((String) v0_1.next()));
                    } catch (Exception) {
                        com.yunke.helper.script.XhsScriptSendComment.a.w();
                    }
                    if (v1_3 != null) {
                        v1_3.s();
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "小红书---------关闭弹窗");
                        Thread.sleep(50);
                    }
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "小红书---------弹窗循环");
                }
            }
        }
        return;
    }

    private final boolean e()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入评论和@按钮");
        return this.x();
    }

    private final boolean f()
    {
        int v11;
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(2000);
        String v3_0 = v0_0.q("TextView").n0("所有照片").P(1000);
        com.yunke.helper.script.Script v7 = com.yunke.helper.script.Script.a;
        String v8 = v7.n();
        if (v3_0 == null) {
            v11 = 0;
        } else {
            v11 = 1;
        }
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("所有照片");
        v12_1.append(v11);
        com.yunke.util.j.a(v8, v12_1.toString());
        if (v3_0 != null) {
            v3_0.q0();
            v0_0.P0(2000);
            this.i();
            v0_0.P0(1000);
        }
        if (!this.b()) {
            String v3_5;
            String v1_1 = v0_0.q("androidx.viewpager.widget.ViewPager").P(2000);
            String v2_0 = v7.n();
            if (v1_1 != null) {
                v3_5 = 0;
            } else {
                v3_5 = 1;
            }
            StringBuilder v4_2 = new StringBuilder();
            v4_2.append("vpNode");
            v4_2.append(v3_5);
            com.yunke.util.j.a(v2_0, v4_2.toString());
            if (v1_1 != null) {
                com.yunke.rpa.uni.UiObject v0_2 = v1_1.N(v0_0.q("androidx.recyclerview.widget.RecyclerView"));
                if (v0_2 != null) {
                    String v1_2 = v7.n();
                    String v2_3 = new StringBuilder();
                    v2_3.append("recyclerView");
                    v2_3.append(0);
                    com.yunke.util.j.a(v1_2, v2_3.toString());
                    com.yunke.rpa.uni.UiObject v0_3 = v0_2.o(1);
                    if (v0_3 != null) {
                        v0_3.q0();
                        return 1;
                    } else {
                        return 0;
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final boolean g()
    {
        if (!this.b()) {
            if (com.yunke.helper.script.XhsScriptSendComment.c.size() != 0) {
                String v2_5;
                String v0_3;
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备进入评论消息");
                String v0_2 = com.yunke.rpa.api.By.a;
                String v2_4 = v0_2.q("android.widget.RelativeLayout").v("评论和@按钮").P(3000);
                if (v2_4 == null) {
                    v2_5 = 0;
                    v0_3 = 0;
                } else {
                    if ((!v2_4.isClickable()) || (!v2_4.isEnabled())) {
                        v2_4.q0();
                    } else {
                        v2_4.s();
                    }
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击评论和@按钮");
                    v0_2.P0(1000);
                    v0_3 = com.yunke.helper.script.XhsScriptSendComment.a.e();
                    v2_5 = kotlin.Unit.INSTANCE;
                }
                if (v2_5 != null) {
                    return v0_3;
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到评论和@按钮");
                    return 0;
                }
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有需要发送的了");
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final com.yunke.rpa.uni.UiObject h(String p8)
    {
        try {
            com.yunke.rpa.api.By v3 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v4_0 = v3.q("Button").n0(p8).P(50);
        } catch (Exception) {
            return 0;
        }
        if (v4_0 != null) {
            return v4_0;
        } else {
            int v1_3 = v3.q("Button").v(p8).P(50);
            if (v1_3 == 0) {
                v1_3 = v3.q("TextView").n0(p8).P(50);
                if (v1_3 == 0) {
                    int v0_3 = v3.q("TextView").v(p8).P(50);
                    if (v0_3 != 0) {
                        return v0_3;
                    } else {
                        com.yunke.rpa.uni.UiObject v8_2 = v3.q("ImageView").v(p8).P(50);
                        if ((v8_2 == null) || ((v8_2.l().left <= 100) || (v8_2.l().top <= 100))) {
                            return 0;
                        } else {
                            return v8_2;
                        }
                    }
                }
            }
            return v1_3;
        }
    }

    private final boolean i()
    {
        int v1_0 = 0;
        while (v1_0 < 5) {
            int v9;
            com.yunke.rpa.api.By v2_2 = com.yunke.rpa.api.By.a;
            int v4_4 = com.yunke.common.b.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "getSaveDownFile()");
            int v4_2 = v2_2.R0(v4_4).m("TextView").P(1000);
            String v7_1 = com.yunke.helper.script.Script.a.n();
            String v8_0 = com.yunke.common.b.b();
            if (v4_2 != 0) {
                v9 = 0;
            } else {
                v9 = 1;
            }
            StringBuilder v10_1 = new StringBuilder();
            v10_1.append(v8_0);
            v10_1.append(v9);
            com.yunke.util.j.a(v7_1, v10_1.toString());
            if (v4_2 != 0) {
                v4_2.q0();
                int v1_1 = 1;
            } else {
                this.q();
                v2_2.P0(1000);
                v1_0++;
            }
            if (v1_1 == 0) {
                com.yunke.rpa.api.By v2_1 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.api.By.h(v2_1, 0, 0, 2, 0);
                com.yunke.rpa.api.By.Q0(v2_1, 0, 1, 0);
            }
            return v1_1;
        }
        v1_1 = 0;
    }

    private final boolean j(String p6)
    {
        int v0_1 = com.yunke.helper.script.XhsScriptSendComment.c.size();
        int v2 = 0;
        while (v2 < v0_1) {
            com.yunke.repository.model.SendCommentModel v3_0 = ((com.yunke.repository.model.SendCommentModel) com.yunke.helper.script.XhsScriptSendComment.c.get(v2));
            if ((v3_0 == null) || ((android.text.TextUtils.isEmpty(v3_0.getCommentPostMsg())) || ((android.text.TextUtils.isEmpty(v3_0.getCommentGetReplyMsg())) || ((!this.k(p6, v3_0.getCommentGetReplyMsg())) || ((!this.k(p6, v3_0.getReplyCommentPersonName())) || (!this.k(p6, v3_0.getCommentGetReplyTime()))))))) {
                v2++;
            } else {
                com.yunke.helper.script.XhsScriptSendComment.d = v3_0;
                return 1;
            }
        }
        return 0;
    }

    private final boolean k(String p4, String p5)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            if (!android.text.TextUtils.isEmpty(p5)) {
                return kotlin.text.StringsKt.contains$default(p4, p5, 0, 2, 0);
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final void m(String p3, boolean p4)
    {
        com.yunke.util.LogUtils v4_2;
        if (!this.b()) {
            v4_2 = 3;
        } else {
            v4_2 = -1;
        }
        StringBuilder v0_4 = new com.yunke.common.net.request.TaskCompleteBody();
        v0_4.setUserId(com.yunke.common.i.d().getUserId());
        v0_4.setTaskKey(p3);
        v0_4.setDoStatus(v4_2);
        String v3_5 = com.yunke.util.GsonUtils.a.d(com.yunke.common.net.d.with().O0(v0_4).execute().body());
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("上传数据---");
        v0_2.append(v3_5);
        com.yunke.util.LogUtils.a.c(v0_2.toString());
        return;
    }

    private final void n()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final void o()
    {
        String v0_2 = (com.blankj.utilcode.util.g1.c() / 10);
        com.yunke.rpa.api.By v1 = com.yunke.rpa.api.By.a;
        String v0_1 = com.yunke.rpa.api.By.I0(v1, (com.blankj.utilcode.util.g1.d() / 3), (v0_2 * 3), (com.blankj.utilcode.util.g1.d() / 2), (v0_2 * 9), 1500, 0, 0, 64, 0);
        long v2_1 = com.yunke.helper.script.Script.a.n();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("列表滚动 scroll=");
        v3_1.append(v0_1);
        com.yunke.util.j.a(v2_1, v3_1.toString());
        v1.P0(1000);
        return;
    }

    private final boolean p(com.yunke.rpa.uni.UiObject p4)
    {
        return com.yunke.rpa.uni.UiObject.E0(p4, 0, 0, 2, 0);
    }

    private final void q()
    {
        com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210)), (com.blankj.utilcode.util.g1.d() / 2), 0, 1500, 0, 0, 64, 0);
        return;
    }

    private final boolean r(String p4)
    {
        com.yunke.rpa.uni.UiObject v0_2 = com.yunke.rpa.api.By.a.q("android.widget.EditText").P(2000);
        if (v0_2 != null) {
            v0_2.K0(p4, 0);
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean s()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送评论");
        com.yunke.helper.ui.windows.Windows v0_2 = com.yunke.helper.ui.windows.Windows.a;
        v0_2.d0(0);
        com.yunke.rpa.uni.UiObject v2_0 = com.yunke.helper.script.XhsScriptSendComment.d;
        String v3_0 = 0;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("sendModel");
            v2_0 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v2_0.getCommentPostMsg())) {
            com.yunke.rpa.uni.UiObject v2_3 = com.yunke.helper.script.XhsScriptSendComment.d;
            if (v2_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("sendModel");
                v2_3 = 0;
            }
            if (this.r(v2_3.getCommentPostMsg())) {
                com.yunke.rpa.api.By.a.P0(2000);
            } else {
                return 0;
            }
        }
        com.yunke.rpa.uni.UiObject v2_7 = com.yunke.helper.script.XhsScriptSendComment.d;
        if (v2_7 != null) {
            v3_0 = v2_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("sendModel");
        }
        if (v3_0.isPhoto()) {
            this.t();
            com.yunke.rpa.api.By.a.P0(1000);
        }
        com.yunke.rpa.uni.UiObject v2_12 = com.yunke.rpa.api.By.a.R0("发送").P(2000);
        if (v2_12 != null) {
            v2_12.q0();
            v0_2.d0(1);
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean t()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        int v1_12 = v0.q("android.widget.EditText").P(2000);
        if (v1_12 != 0) {
            int v1_1 = v1_12.u0();
            if (v1_1 != 0) {
                int v1_7 = com.yunke.rpa.uni.BySelector.G(v0.n(v1_1.l().left, v1_1.l().top, v1_1.l().right, v1_1.l().bottom).m("android.widget.ImageView"), 0, 1, 0);
                if ((v1_7 != 0) && (!v1_7.isEmpty())) {
                    ((com.yunke.rpa.uni.UiObject) v1_7.get((v1_7.size() - 1))).q0();
                    if (!this.f()) {
                        com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
                    }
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

    private final void u()
    {
        com.yunke.helper.script.XhsScriptSendComment.g = 0;
        if (com.yunke.helper.script.XhsScriptSendComment.i == null) {
            com.yunke.helper.script.XhsScriptSendComment.i = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.c();
        return;
    }

    private final void w()
    {
        com.yunke.helper.script.XhsScriptSendComment.g = 1;
        String v1_1 = com.yunke.helper.script.XhsScriptSendComment.i;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        com.yunke.helper.script.XhsScriptSendComment.i = 0;
        String v1_3 = com.yunke.helper.script.XhsScriptSendComment.h;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "小红书---------停止弹窗");
        return;
    }

    private final boolean x()
    {
        do {
            boolean v0_5 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").P(2000);
            if (v0_5) {
                int v4 = v0_5.p();
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备查找评论");
                int v5_2 = 0;
                while (v5_2 < v4) {
                    if (!this.b()) {
                        if (com.yunke.helper.script.XhsScriptSendComment.c.size() != 0) {
                            com.yunke.rpa.uni.UiObject v6_5 = v0_5.o(v5_2);
                            int v8 = (v4 - 1);
                            if (v5_2 != v8) {
                                if (v6_5 != null) {
                                    if (v6_5.isVisibleToUser()) {
                                        boolean v9_4 = v6_5.I(com.yunke.rpa.api.By.a.q("android.widget.TextView"));
                                    } else {
                                        if (v5_2 == v8) {
                                            if (this.p(v0_5)) {
                                                break;
                                            }
                                            return 1;
                                        }
                                    }
                                }
                                v5_2++;
                            } else {
                                if (this.p(v0_5)) {
                                    break;
                                }
                                return 1;
                            }
                        } else {
                            return 1;
                        }
                    } else {
                        return 0;
                    }
                }
            } else {
                return 0;
            }
        } while((v9_4) && (!v9_4.isEmpty()));
        boolean v9_5 = v9_4.iterator();
        String v11_0 = "";
        while (v9_5.hasNext()) {
            String v12_2 = ((com.yunke.rpa.uni.UiObject) v9_5.next()).Q0();
            if (v12_2.length() > 0) {
                StringBuilder v13_2 = new StringBuilder();
                v13_2.append(v11_0);
                v13_2.append(v12_2);
                v11_0 = v13_2.toString();
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v11_0);
        if ((v11_0 != null) && (!android.text.TextUtils.isEmpty(v11_0))) {
            if (!this.j(v11_0)) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("不符合，准备查找下一条评论");
            } else {
                String v11_2 = com.yunke.helper.script.XhsScriptSendComment.d;
                if (v11_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("sendModel");
                    v11_2 = 0;
                }
                com.yunke.helper.script.XhsScriptSendComment.c.remove(v11_2);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("查到符合条件的回复");
                com.yunke.rpa.uni.UiObject v6_8 = v6_5.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("回复").w0(1));
                if ((v6_8 != null) && (!v6_8.isEmpty())) {
                    com.yunke.rpa.uni.UiObject v6_10 = ((com.yunke.rpa.uni.UiObject) v6_8.get((v6_8.size() - 1)));
                    if ((!v6_10.isEnabled()) || (!v6_10.isClickable())) {
                        v6_10.q0();
                    } else {
                        v6_10.s();
                    }
                    this.s();
                }
            }
            com.yunke.rpa.api.By.a.P0(2000);
            if (v5_2 == v8) {
                if (!this.p(v0_5)) {
                    return 1;
                }
            }
        }
    }

    private final boolean y()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        int v0_4 = com.yunke.rpa.api.By.a;
        long v1_2 = v0_4.D("消息，").d0("com.xingin.xhs").m("android.view.ViewGroup").P(200);
        if (v1_2 != 0) {
            v1_2.q0();
            v0_4.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    public final boolean l()
    {
        if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在返回小红书首页，请勿操作");
            int v3_0 = 0;
            while (v3_0 <= 15) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
                        com.yunke.util.LogUtils.a.c("---开始返回首页---");
                        com.yunke.helper.script.XHSScriptSendPrivateMsg.a.b();
                        com.yunke.rpa.api.By.a.P0(2000);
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

    public final boolean v(String p5, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "list");
        this.n();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p5);
        int v0_1 = 0;
        if (!p6.isEmpty()) {
            com.yunke.helper.script.XhsScriptSendComment.c.clear();
            com.yunke.helper.script.XhsScriptSendComment.c.addAll(p6);
            if (com.blankj.utilcode.util.h.R("com.xingin.xhs")) {
                if (!this.b()) {
                    boolean v5_9 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                    v5_9.a().f("正在启动小红书...");
                    long v1_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
                    com.yunke.helper.script.util.XhsScriptUtil.a.i(v1_1);
                    long v1_2 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
                    String v6_5 = com.yunke.helper.utils.AppUtils.a.l(v1_2);
                    StringBuilder v2_2 = new StringBuilder();
                    v2_2.append("appVersion:");
                    v2_2.append(v6_5);
                    com.yunke.util.LogUtils.a.c(v2_2.toString());
                    long v1_4 = v5_9.a();
                    StringBuilder v2_5 = new StringBuilder();
                    v2_5.append("已装版本：小红书V");
                    v2_5.append(v6_5);
                    v1_4.f(v2_5.toString());
                    com.yunke.helper.script.util.WeworkScriptUtil.a.l();
                    if (!this.b()) {
                        com.yunke.rpa.api.By.a.P0(3000);
                        this.u();
                        if (!this.b()) {
                            if (this.l()) {
                                if (!this.b()) {
                                    v5_9.a().f("进入首页...");
                                    this.w();
                                    if (!this.b()) {
                                        if ((this.y()) || (this.y())) {
                                            if (this.b()) {
                                                return 0;
                                            }
                                            while (v0_1 < 10) {
                                                this.o();
                                                v0_1++;
                                            }
                                            boolean v5_16 = this.g();
                                            this.m(com.yunke.helper.script.XhsScriptSendComment.b, v5_16);
                                            return v5_16;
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
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装小红书");
                return 0;
            }
        } else {
            return 0;
        }
    }
}
