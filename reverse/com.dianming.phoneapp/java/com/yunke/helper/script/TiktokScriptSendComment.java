package com.yunke.helper.script;
public final class TiktokScriptSendComment {
    public static final com.yunke.helper.script.TiktokScriptSendComment a;
    private static String b;
    private static java.util.List c;
    private static com.yunke.repository.model.SendCommentModel d;
    private static final java.util.List e;
    private static volatile boolean f;
    private static java.util.concurrent.Future g;
    private static java.util.concurrent.ScheduledExecutorService h;
    private static int i;
    public static final int j;

    static TiktokScriptSendComment()
    {
        com.yunke.helper.script.TiktokScriptSendComment.a = new com.yunke.helper.script.TiktokScriptSendComment();
        com.yunke.helper.script.TiktokScriptSendComment.b = "";
        com.yunke.helper.script.TiktokScriptSendComment.c = new java.util.ArrayList();
        String v3 = "拒绝";
        String v5 = "暂不公开";
        String v7 = "以后再说";
        String v9 = "知道了";
        String v11 = "仅在使用该应用时允许";
        com.yunke.helper.script.TiktokScriptSendComment.e = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        com.yunke.helper.script.TiktokScriptSendComment.j = 8;
        return;
    }

    private TiktokScriptSendComment()
    {
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.TiktokScriptSendComment.d();
        return;
    }

    private final boolean b()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.TiktokScriptSendComment.i;
            if (v2_1 == null) {
                com.yunke.helper.script.TiktokScriptSendComment.i = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
                this.l(com.yunke.helper.script.TiktokScriptSendComment.b, 1);
            }
        }
        return v1;
    }

    private final void c()
    {
        int v0_1;
        int v0_0 = com.yunke.helper.script.TiktokScriptSendComment.h;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.script.h());
        }
        com.yunke.helper.script.TiktokScriptSendComment.g = v0_1;
        return;
    }

    private static final void d()
    {
        while ((!com.yunke.helper.script.TiktokScriptSendComment.f) && ((!com.yunke.helper.script.TiktokScriptSendComment.a.b()) && (!com.yunke.helper.script.TiktokScriptSendComment.f))) {
            java.util.Iterator v0_1 = com.yunke.helper.script.TiktokScriptSendComment.e.iterator();
            while (v0_1.hasNext()) {
                String v2_0 = com.yunke.helper.script.TiktokScriptSendComment.a;
                if ((!v2_0.b()) && (!com.yunke.helper.script.TiktokScriptSendComment.f)) {
                    try {
                        String v1_3 = v2_0.h(((String) v0_1.next()));
                    } catch (Exception) {
                        com.yunke.helper.script.TiktokScriptSendComment.a.v();
                    }
                    if (v1_3 != null) {
                        v1_3.s();
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------关闭弹窗");
                        Thread.sleep(50);
                    }
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------弹窗循环");
                }
            }
        }
        return;
    }

    private final boolean e()
    {
        boolean v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_8 = v0_0.q("android.widget.TextView").n0("全部消息").P(2000);
        if (v1_8 != null) {
            v1_8.q0();
            v0_0.P0(1000);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入收到的评论列表");
            com.yunke.rpa.uni.UiObject v1_5 = v0_0.z("收到的评论").P(2000);
            if (v1_5 != null) {
                if ((!v1_5.isClickable()) || (!v1_5.isEnabled())) {
                    v1_5.q0();
                } else {
                    v1_5.s();
                }
                v0_0.P0(1000);
                return this.w();
            } else {
                return 0;
            }
        } else {
            return 0;
        }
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
            if (com.yunke.helper.script.TiktokScriptSendComment.c.size() != 0) {
                String v2_5;
                String v0_3;
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备进入互动消息");
                String v0_2 = com.yunke.rpa.api.By.a;
                String v2_4 = v0_2.q("android.widget.Button").z("互动消息").P(3000);
                if (v2_4 == null) {
                    v2_5 = 0;
                    v0_3 = 0;
                } else {
                    if ((!v2_4.isClickable()) || (!v2_4.isEnabled())) {
                        v2_4.q0();
                    } else {
                        v2_4.s();
                    }
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击互动消息");
                    v0_2.P0(1000);
                    v0_3 = com.yunke.helper.script.TiktokScriptSendComment.a.e();
                    v2_5 = kotlin.Unit.INSTANCE;
                }
                if (v2_5 != null) {
                    return v0_3;
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到互动消息");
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
        long v0 = 0;
        int v1_0 = 0;
        while (v1_0 < 5) {
            int v7;
            int v2_2 = com.yunke.rpa.api.By.a;
            long v4_4 = com.yunke.common.b.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "getSaveDownFile()");
            long v4_2 = v2_2.R0(v4_4).m("TextView").P(1000);
            String v5_3 = com.yunke.helper.script.Script.a.n();
            String v6_0 = com.yunke.common.b.b();
            if (v4_2 != 0) {
                v7 = 0;
            } else {
                v7 = 1;
            }
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append(v6_0);
            v8_1.append(v7);
            com.yunke.util.j.a(v5_3, v8_1.toString());
            if (v4_2 != 0) {
                v4_2.q0();
                v0 = 1;
                break;
            } else {
                this.p();
                v2_2.P0(1500);
                v1_0++;
            }
        }
        if (v0 == 0) {
            int v1_1 = com.yunke.rpa.api.By.a;
            v1_1.f();
            com.yunke.rpa.api.By.Q0(v1_1, 0, 1, 0);
        }
        return v0;
    }

    private final boolean j(String p6)
    {
        int v0_1 = com.yunke.helper.script.TiktokScriptSendComment.c.size();
        int v2 = 0;
        while (v2 < v0_1) {
            com.yunke.repository.model.SendCommentModel v3_0 = ((com.yunke.repository.model.SendCommentModel) com.yunke.helper.script.TiktokScriptSendComment.c.get(v2));
            if ((v3_0 == null) || ((android.text.TextUtils.isEmpty(v3_0.getCommentPostMsg())) || ((android.text.TextUtils.isEmpty(v3_0.getCommentGetReplyMsg())) || ((!this.k(p6, v3_0.getCommentGetReplyMsg())) || ((!this.k(p6, v3_0.getReplyCommentPersonName())) || (!this.k(p6, v3_0.getCommentGetReplyTime()))))))) {
                v2++;
            } else {
                com.yunke.helper.script.TiktokScriptSendComment.d = v3_0;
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

    private final void l(String p3, boolean p4)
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

    private final void m()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final void n()
    {
        String v0_2 = (com.blankj.utilcode.util.g1.c() / 10);
        com.yunke.rpa.api.By v1 = com.yunke.rpa.api.By.a;
        String v0_1 = v1.G0((com.blankj.utilcode.util.g1.d() / 3), (v0_2 * 3), (com.blankj.utilcode.util.g1.d() / 2), (v0_2 * 7), 1300);
        long v2_1 = com.yunke.helper.script.Script.a.n();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("列表滚动 scroll=");
        v3_1.append(v0_1);
        com.yunke.util.j.a(v2_1, v3_1.toString());
        v1.P0(1000);
        return;
    }

    private final boolean o(com.yunke.rpa.uni.UiObject p4)
    {
        return com.yunke.rpa.uni.UiObject.E0(p4, 0, 0, 2, 0);
    }

    private final void p()
    {
        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        return;
    }

    private final boolean q(String p4)
    {
        com.yunke.rpa.uni.UiObject v0_2 = com.yunke.rpa.api.By.a.q("android.widget.EditText").P(2000);
        if (v0_2 != null) {
            v0_2.K0(p4, 0);
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean r()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送评论");
        com.yunke.helper.ui.windows.Windows v0_2 = com.yunke.helper.ui.windows.Windows.a;
        v0_2.d0(0);
        com.yunke.rpa.uni.UiObject v2_0 = com.yunke.helper.script.TiktokScriptSendComment.d;
        String v3_0 = 0;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("sendModel");
            v2_0 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v2_0.getCommentPostMsg())) {
            com.yunke.rpa.uni.UiObject v2_3 = com.yunke.helper.script.TiktokScriptSendComment.d;
            if (v2_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("sendModel");
                v2_3 = 0;
            }
            if (this.q(v2_3.getCommentPostMsg())) {
                com.yunke.rpa.api.By.a.P0(2000);
            } else {
                return 0;
            }
        }
        com.yunke.rpa.uni.UiObject v2_7 = com.yunke.helper.script.TiktokScriptSendComment.d;
        if (v2_7 != null) {
            v3_0 = v2_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("sendModel");
        }
        if (v3_0.isPhoto()) {
            this.s();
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

    private final boolean s()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        boolean v1_4 = v0_0.q("android.widget.ImageView").v("插入图片").P(2000);
        if (v1_4) {
            v1_4.q0();
            if (!this.f()) {
                v0_0.f();
            }
            return 1;
        } else {
            return 0;
        }
    }

    private final void t()
    {
        com.yunke.helper.script.TiktokScriptSendComment.f = 0;
        if (com.yunke.helper.script.TiktokScriptSendComment.h == null) {
            com.yunke.helper.script.TiktokScriptSendComment.h = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.c();
        return;
    }

    private final void v()
    {
        com.yunke.helper.script.TiktokScriptSendComment.f = 1;
        String v1_1 = com.yunke.helper.script.TiktokScriptSendComment.h;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        com.yunke.helper.script.TiktokScriptSendComment.h = 0;
        String v1_3 = com.yunke.helper.script.TiktokScriptSendComment.g;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------停止弹窗");
        return;
    }

    private final boolean w()
    {
        do {
            boolean v0_3 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").P(2000);
            if (v0_3) {
                int v4 = v0_3.p();
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备查找评论");
                int v5_0 = 0;
                while (v5_0 < v4) {
                    if (!this.b()) {
                        if (com.yunke.helper.script.TiktokScriptSendComment.c.size() != 0) {
                            com.yunke.rpa.uni.UiObject v6_4 = v0_3.o(v5_0);
                            int v8 = (v4 - 1);
                            if (v5_0 != v8) {
                                if (v6_4 != null) {
                                    if (v6_4.isVisibleToUser()) {
                                        com.yunke.rpa.api.By v9_1 = com.yunke.rpa.api.By.a;
                                        boolean v10_2 = v6_4.I(v9_1.q("android.view.ViewGroup"));
                                        if ((v10_2) && (!v10_2.isEmpty())) {
                                            boolean v10_5 = ((com.yunke.rpa.uni.UiObject) v10_2.get(0)).F();
                                            if ((v10_5) && (!android.text.TextUtils.isEmpty(v10_5))) {
                                                if (!this.j(v10_5)) {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("不符合，准备查找下一条评论");
                                                } else {
                                                    String v11_2 = com.yunke.helper.script.TiktokScriptSendComment.d;
                                                    if (v11_2 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("sendModel");
                                                        v11_2 = 0;
                                                    }
                                                    com.yunke.helper.script.TiktokScriptSendComment.c.remove(v11_2);
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("查到符合条件的回复");
                                                    com.yunke.rpa.uni.UiObject v6_7 = v6_4.N(v9_1.z("回复,按钮").w0(1));
                                                    if (v6_7 != null) {
                                                        if ((!v6_7.isEnabled()) || (!v6_7.isClickable())) {
                                                            v6_7.q0();
                                                        } else {
                                                            v6_7.s();
                                                        }
                                                        this.r();
                                                    } else {
                                                        v5_0++;
                                                    }
                                                }
                                                v9_1.P0(2000);
                                                if (v5_0 == v8) {
                                                    if (this.o(v0_3)) {
                                                        break;
                                                    }
                                                    return 1;
                                                }
                                            }
                                        }
                                    } else {
                                        if (v5_0 == v8) {
                                            if (this.o(v0_3)) {
                                                break;
                                            }
                                            return 1;
                                        }
                                    }
                                }
                            } else {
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
        } while(this.o(v0_3));
        return 1;
    }

    private final boolean x()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        int v0_4 = com.yunke.rpa.api.By.a;
        long v1_3 = v0_4.R0("消息").v("消息，按钮").d0("com.ss.android.ugc.aweme").m("TextView").P(200);
        if (v1_3 != 0) {
            v1_3.q0();
            v0_4.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    public final boolean u(String p5, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "list");
        this.m();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p5);
        int v0_1 = 0;
        if (!p6.isEmpty()) {
            com.yunke.helper.script.TiktokScriptSendComment.c.clear();
            com.yunke.helper.script.TiktokScriptSendComment.c.addAll(p6);
            if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
                if (!this.b()) {
                    String v6_5 = com.yunke.helper.utils.AppUtils.a;
                    v6_5.n("com.ss.android.ugc.aweme");
                    boolean v5_8 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                    v5_8.a().f("启动抖音中...");
                    boolean v1_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
                    String v6_6 = v6_5.i(v1_1);
                    long v2_3 = new StringBuilder();
                    v2_3.append("appVersion:");
                    v2_3.append(v6_6);
                    com.yunke.util.LogUtils.a.c(v2_3.toString());
                    boolean v1_3 = v5_8.a();
                    long v2_6 = new StringBuilder();
                    v2_6.append("已装版本：抖音V");
                    v2_6.append(v6_6);
                    v1_3.f(v2_6.toString());
                    String v6_8 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                    v6_8.h();
                    if (!this.b()) {
                        this.t();
                        com.yunke.rpa.api.By.a.P0(3000);
                        if (!this.b()) {
                            if (v6_8.p()) {
                                if (!this.b()) {
                                    v5_8.a().f("进入首页...");
                                    if (!this.b()) {
                                        this.v();
                                        if ((this.x()) || (this.x())) {
                                            if (this.b()) {
                                                return 0;
                                            }
                                            while (v0_1 < 10) {
                                                this.n();
                                                v0_1++;
                                            }
                                            boolean v5_15 = this.g();
                                            this.l(com.yunke.helper.script.TiktokScriptSendComment.b, v5_15);
                                            return v5_15;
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
                                v5_8.a().f("未找到主界面...");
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
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装抖音");
                return 0;
            }
        } else {
            return 0;
        }
    }
}
