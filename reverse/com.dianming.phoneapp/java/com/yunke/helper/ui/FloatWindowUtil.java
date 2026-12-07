package com.yunke.helper.ui;
public class FloatWindowUtil {
    private static final com.yunke.helper.ui.FloatWindowUtil m;
    private static int n;
    private final android.os.Handler a;
    private android.content.Context b;
    private String c;
    private String d;
    private Runnable e;
    private int f;
    private boolean g;
    public int[] h;
    public Class[] i;
    private int j;
    private boolean k;
    private boolean l;

    static FloatWindowUtil()
    {
        com.yunke.helper.ui.FloatWindowUtil.m = new com.yunke.helper.ui.FloatWindowUtil();
        com.yunke.helper.ui.FloatWindowUtil.n = 0;
        return;
    }

    private FloatWindowUtil()
    {
        android.os.Handler v0_1 = new int[2];
        this.h = v0_1;
        this.a = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static synthetic void A()
    {
        com.yunke.helper.a0.n().p().a0();
        return;
    }

    public static synthetic void B(boolean p5)
    {
        com.yhao.floatwindow.e v0 = com.yhao.floatwindow.d.f();
        if (v0 != null) {
            if (p5 == 0) {
                v0.n((com.yunke.common.utils.e0.c(com.yunke.helper.UiApp.mContext) - com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102)));
                v0.q(1, 1053609165);
            } else {
                v0.n(0);
                v0.q(1, 1053609165);
                return;
            }
        }
        return;
    }

    public static synthetic void C(com.yunke.helper.ui.FloatWindowUtil p1)
    {
        p1.getClass();
        if ((com.yhao.floatwindow.d.f() != null) && (com.yhao.floatwindow.d.f().h())) {
            return;
        } else {
            p1.B0("default_float_window_tag");
            return;
        }
    }

    public static synthetic void D(boolean p2)
    {
        int v2_1;
        android.widget.ImageView v0_3 = com.yhao.floatwindow.d.g("default_float_window_tag").c().findViewById(2131363787);
        if (p2 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = 8;
        }
        ((android.widget.ImageView) v0_3).setVisibility(v2_1);
        return;
    }

    static bridge synthetic android.content.Context E(com.yunke.helper.ui.FloatWindowUtil p0)
    {
        return p0.b;
    }

    private void E0()
    {
        com.yunke.helper.task.data.y0.j0(com.yunke.common.utils.b0.b("key_sns_forwarding_setting", 0));
        com.yunke.helper.a0.n().p().t0(118, new com.yunke.helper.ui.e2());
        com.yunke.helper.w0.e(1000, new com.yunke.helper.ui.p2());
        com.yunke.helper.task.TaskId.start(118);
        com.yunke.helper.a0.n().p().t(0);
        com.yunke.helper.task.m4.P1();
        return;
    }

    static bridge synthetic boolean F(com.yunke.helper.ui.FloatWindowUtil p0)
    {
        return p0.k;
    }

    private void F0()
    {
        this.G0(42);
        return;
    }

    static bridge synthetic Runnable G(com.yunke.helper.ui.FloatWindowUtil p0)
    {
        return p0.e;
    }

    private void G0(int p5)
    {
        com.yunke.helper.task.data.y0.g0("", com.yunke.common.utils.b0.b("key_sns_forwarding_setting", 0));
        com.yunke.helper.task.data.y0.l = com.yunke.helper.task.data.y0.l;
        com.yunke.helper.a0.n().p().t(0);
        com.yunke.helper.a0.n().p().t0(p5, new com.yunke.helper.ui.n2());
        com.yunke.helper.w0.e(1000, new com.yunke.helper.ui.o2());
        com.yunke.helper.task.TaskId.start(p5);
        com.yunke.helper.task.m4.P1();
        return;
    }

    static bridge synthetic int H(com.yunke.helper.ui.FloatWindowUtil p0)
    {
        return p0.f;
    }

    static bridge synthetic boolean I(com.yunke.helper.ui.FloatWindowUtil p0)
    {
        return p0.g;
    }

    private void I0()
    {
        this.G0(41);
        return;
    }

    static bridge synthetic void J(com.yunke.helper.ui.FloatWindowUtil p0, boolean p1)
    {
        p0.k = p1;
        return;
    }

    static bridge synthetic void K(com.yunke.helper.ui.FloatWindowUtil p0, boolean p1)
    {
        p0.g = p1;
        return;
    }

    private static Boolean L()
    {
        Boolean v0_3;
        Boolean v0_5 = com.yunke.common.utils.b0.f("key_wechat_contacts_push_local_data", 0);
        com.yunke.common.utils.e.N(v0_5, "yyyy-MM-dd HH:mm:ss");
        long v3_3 = new java.util.Date().getTime();
        com.yunke.common.utils.e.N(v3_3, "yyyy-MM-dd HH:mm:ss");
        if ((v3_3 - v0_5) <= 120000) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        return Boolean.valueOf(v0_3);
    }

    public static boolean M()
    {
        if ((System.currentTimeMillis() - com.yunke.common.utils.b0.f("key_window_show_time", 0)) <= 30000) {
            return 0;
        } else {
            return 1;
        }
    }

    private void O(int p3)
    {
        if (android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserId())) {
            this.t0(p3);
            return;
        } else {
            com.yunke.common.net.d.E().i(com.yunke.common.i.d().getUserId()).enqueue(new com.yunke.helper.ui.FloatWindowUtil$2(this, p3));
            return;
        }
    }

    public static com.yunke.helper.ui.FloatWindowUtil Q()
    {
        return com.yunke.helper.ui.FloatWindowUtil.m;
    }

    private String R(Double p3)
    {
        java.text.DecimalFormat v0_1 = new java.text.DecimalFormat("0.##");
        v0_1.setRoundingMode(java.math.RoundingMode.FLOOR);
        return v0_1.format(p3);
    }

    private static int S()
    {
        if (com.yunke.helper.ui.FloatWindowUtil.n == 0) {
            com.yunke.helper.ui.FloatWindowUtil.n = com.yunke.common.utils.b0.e("key_notch_height", 0);
        }
        return com.yunke.helper.ui.FloatWindowUtil.n;
    }

    private String T()
    {
        com.yunke.helper.w0.j();
        return com.yunke.helper.accessibility.n.g0(com.yunke.helper.util.h.v());
    }

    private static void T0(boolean p1, android.content.Context p2)
    {
        if ((com.yunke.common.net.PrivateDomainAddress.a.a()) && ((p1 != null) && (com.yunke.helper.ui.FloatWindowUtil.L().booleanValue()))) {
            android.content.Intent v1_2 = new android.content.Intent();
            v1_2.setClass(p2, com.yunke.helper.service.WeChatFriendsSyncService);
            p2.startService(v1_2);
        }
        return;
    }

    public static synthetic void a(String p0)
    {
        com.yunke.helper.ui.FloatWindowUtilsAccessibility.e(p0);
        return;
    }

    public static synthetic void b(boolean p4)
    {
        com.yhao.floatwindow.e v0 = com.yhao.floatwindow.d.f();
        if (v0 != null) {
            if (p4 == 0) {
                v0.n((com.yunke.common.utils.e0.c(com.yunke.helper.UiApp.mContext) - com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102)));
                v0.q(1, 1053609165);
                return;
            } else {
                v0.n(0);
                v0.q(1, 1058642330);
                return;
            }
        } else {
            return;
        }
    }

    public static synthetic void c()
    {
        com.yunke.helper.a0.n().p().a0();
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.FloatWindowUtil p1, int p2)
    {
        if (!p1.l) {
            if ((com.yunke.helper.a0.Q(p2)) && (!com.yunke.helper.ui.FloatWindowUtil.Q().V())) {
                android.view.View v1_2 = com.yhao.floatwindow.d.f();
                if (v1_2 != null) {
                    android.view.View v1_3 = v1_2.c();
                    if (v1_3 != null) {
                        v1_3.performClick();
                    }
                }
            }
            return;
        } else {
            android.view.View v1_5;
            if (p2 != 67) {
                v1_5 = "发送语音给群组";
            } else {
                v1_5 = "发送语音给好友";
            }
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_task_cancel");
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_bottom_progress");
            com.yunke.helper.ui.windows.Windows v2_3 = com.yunke.helper.ui.windows.Windows.a;
            v2_3.f0(v1_5);
            v2_3.F();
            return;
        }
    }

    public static boolean d0(com.yunke.common.net.entity.TaskEntity p3)
    {
        if ((!"16".equals(p3.getTaskType())) && (!"17".equals(p3.getTaskType()))) {
            if ((!"15".equals(p3.getTaskType())) || ((!android.text.TextUtils.equals(p3.getIsCondition(), "2")) && (!android.text.TextUtils.equals(p3.getIsCondition(), "1")))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public static synthetic void e(boolean p2)
    {
        if (p2 == null) {
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_cover_phone_jd");
            return;
        } else {
            com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_cover_phone_jd", com.yunke.helper.UiApp.mContext);
            return;
        }
    }

    public static synthetic void f(boolean p3)
    {
        com.yhao.floatwindow.e v0 = com.yhao.floatwindow.d.f();
        if (v0 != null) {
            if (p3 == 0) {
                v0.n((com.yunke.common.utils.e0.c(com.yunke.helper.UiApp.mContext) - com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102)));
                v0.q(1, 1053609165);
                return;
            } else {
                v0.p(0);
                return;
            }
        } else {
            return;
        }
    }

    public static synthetic void g(Float p4)
    {
        com.yhao.floatwindow.e v0 = com.yhao.floatwindow.d.f();
        if (v0 != null) {
            v0.n((com.yunke.common.utils.e0.c(com.yunke.helper.UiApp.mContext) - com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102)));
            v0.q(1, p4.floatValue());
            return;
        } else {
            return;
        }
    }

    public static synthetic void h(com.yunke.helper.ui.FloatWindowUtil p1)
    {
        p1.l = 0;
        return;
    }

    public static synthetic void i()
    {
        return;
    }

    public static synthetic void j()
    {
        if (com.yhao.floatwindow.d.g("fl_window_task_cancel") == null) {
            com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_task_cancel", com.yunke.helper.a0.n().p().a());
        }
        return;
    }

    public static synthetic void k(com.yunke.helper.ui.FloatWindowUtil p5)
    {
        p5.getClass();
        if (com.yhao.floatwindow.d.g("fl_bottom_progress") != null) {
            android.widget.TextView v1_5 = com.yhao.floatwindow.d.g("fl_bottom_progress");
            java.util.Objects.requireNonNull(v1_5);
            if (v1_5.c() != null) {
                android.widget.TextView v5_1;
                if (android.text.TextUtils.isEmpty(p5.d)) {
                    v5_1 = "";
                } else {
                    StringBuilder v2_4 = new StringBuilder();
                    v2_4.append("正在进行");
                    v2_4.append(p5.d);
                    v5_1 = v2_4.toString();
                }
                ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365970)).setText(v5_1);
                ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365514)).setText("");
            }
        }
        return;
    }

    public static synthetic void l(String p0)
    {
        com.yunke.helper.ui.FloatWindowUtilsAccessibility.d(p0);
        return;
    }

    public static synthetic void m()
    {
        return;
    }

    public static synthetic void n()
    {
        com.yhao.floatwindow.d.f().l();
        com.yhao.floatwindow.d.f().c().performClick();
        return;
    }

    public static synthetic void o(com.yunke.helper.ui.FloatWindowUtil p1, boolean p2)
    {
        if (!p2) {
            p1.Z("function_delete_friend");
            return;
        } else {
            p1.B0("function_delete_friend");
            return;
        }
    }

    public static synthetic void p(boolean p2)
    {
        int v2_1;
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131362711);
        if (p2 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = 8;
        }
        ((androidx.constraintlayout.widget.ConstraintLayout) v0_3).setVisibility(v2_1);
        return;
    }

    public static synthetic void q(com.yunke.helper.ui.FloatWindowUtil p8, String p9, String p10)
    {
        p8.getClass();
        com.yunke.helper.task.TaskId.get();
        if ((com.yhao.floatwindow.d.f() != null) && (com.yhao.floatwindow.d.f().c() != null)) {
            ((android.widget.ImageView) com.yhao.floatwindow.d.f().c().findViewById(2131363787)).setImageResource(2131232162);
        }
        if (com.yhao.floatwindow.d.g("fl_toast") == null) {
            com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_toast", p8.b);
        }
        if ((!android.text.TextUtils.isEmpty(p9)) && (com.yhao.floatwindow.d.g("fl_toast") != null)) {
            String v2_13 = ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_toast").c().findViewById(2131365801));
            int v3_6 = ((android.widget.LinearLayout) com.yhao.floatwindow.d.g("fl_toast").c().findViewById(2131363999));
            int v4_12 = p9.startsWith("您已达到");
            String v5_8 = com.yunke.login.l0.A().x();
            if ((v4_12 == 0) || (v5_8 != null)) {
                v2_13.setVisibility(0);
                v3_6.setVisibility(8);
            } else {
                v2_13.setVisibility(8);
                v3_6.setVisibility(0);
            }
            int v4_13;
            String v2_15 = com.yunke.helper.task.TaskId.get().mBreak;
            com.yunke.util.LogUtils v1_10 = com.yhao.floatwindow.d.g("fl_toast").c().findViewById(2131363787);
            if ((v2_15 == null) || (p10 == null)) {
                v4_13 = 0;
            } else {
                v4_13 = 1;
            }
            int v4_1;
            v1_10.setSelected(v4_13);
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_toast").c().findViewById(2131365517)).setMovementMethod(android.text.method.ScrollingMovementMethod.getInstance());
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_toast").c().findViewById(2131365517)).setText(p9);
            android.view.View vtmp36 = com.yhao.floatwindow.d.g("fl_toast").c().findViewById(2131365546);
            if ((v2_15 == null) || (p10 == null)) {
                v4_1 = "完成";
            } else {
                v4_1 = "任务中断";
            }
            String v9_2;
            ((android.widget.TextView) vtmp36).setText(v4_1);
            android.view.View vtmp39 = com.yhao.floatwindow.d.g("fl_toast").c().findViewById(2131365468);
            if (!p9.equals("任务无法完成，请查看下方解决方案")) {
                v9_2 = "不准确？去反馈";
            } else {
                v9_2 = " 查看解决方案";
            }
            int v4_7;
            ((android.widget.TextView) vtmp39).setText(v9_2);
            String v9_3 = com.yunke.helper.task.data.p0.a();
            com.yunke.util.LogUtils v1_8 = com.yunke.util.LogUtils.a;
            int v4_5 = new StringBuilder();
            v4_5.append("--------企业状态");
            v4_5.append(com.yunke.helper.j.c().h());
            v4_5.append("用户状态=");
            v4_5.append(com.yunke.login.l0.A().x());
            v4_5.append(" entity=");
            v4_5.append(v9_3);
            if (v4_5.toString() == null) {
                v4_7 = 0;
            } else {
                v4_7 = 1;
            }
            v1_8.c(Boolean.valueOf(v4_7));
            if ((p10 == null) || ((!com.yunke.helper.j.c().h()) || ((!com.yunke.login.l0.A().x()) || ((v9_3 == null) || (v9_3.getIsEnable() != 1))))) {
                String v9_4 = com.yhao.floatwindow.d.g("fl_toast");
                java.util.Objects.requireNonNull(v9_4);
                v9_4.c().findViewById(2131364366).setVisibility(8);
            } else {
                String v9_7;
                com.yhao.floatwindow.d.g("fl_toast").c().findViewById(2131364366).setVisibility(0);
                com.yhao.floatwindow.d.g("fl_toast").c().findViewById(2131363716).setVisibility(0);
                if (v2_15 == null) {
                    if ((v9_3.getDialog_moeny() == null) || (v9_3.getDialog_moeny().intValue() <= -1)) {
                        v9_7 = "非常遗憾，您来晚了一步\n奖励已经被领完了~";
                    } else {
                        String v9_13 = p8.R(Double.valueOf((((double) v9_3.getDialog_moeny().intValue()) / 4636737291354636288)));
                        StringBuilder v10_16 = new StringBuilder();
                        v10_16.append("恭喜您获得");
                        v10_16.append(v9_13);
                        v10_16.append("元的红包\n可在钱包中查看~");
                        v9_7 = v10_16.toString();
                    }
                } else {
                    v9_7 = "很遗憾，本次操作并未得到红包~";
                }
                ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_toast").c().findViewById(2131365740)).setText(v9_7);
            }
            String v9_16 = new StringBuilder();
            v9_16.append("--TaskAutoManager.INSTANCE.isAutoTaskRunning()--");
            StringBuilder v10_22 = com.yunke.util.TaskAutoManager.a;
            v9_16.append(v10_22.k());
            v1_8.c(v9_16.toString());
            if ((!com.yunke.helper.task.TaskId.get().mTrusteeship) || (v10_22.k())) {
                com.yunke.util.j.d("---托管就不用弹出了---");
                com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_toast", p8.b);
            }
            com.yunke.helper.task.data.p0.b();
        }
        p8.W("default_float_window_tag");
        p8.e = 0;
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_bottom_progress");
        return;
    }

    public static synthetic void r(boolean p7)
    {
        int v0_0 = com.yhao.floatwindow.d.f();
        com.yhao.floatwindow.e v1_1 = com.yhao.floatwindow.d.g("fl_window_task_cancel");
        if (v0_0 != 0) {
            if (p7 == 0) {
                int v7_1 = com.blankj.utilcode.util.g1.i();
                v0_0.n((v7_1 - com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102)));
                v0_0.q(1, 1053609165);
                if (v1_1 != null) {
                    v1_1.n((v7_1 - com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102)));
                    v1_1.q(1, 1056293519);
                }
            } else {
                v0_0.n(0);
                v0_0.q(1, 1053609165);
                if (v1_1 != null) {
                    v1_1.n(0);
                    v1_1.q(1, 1056293519);
                    return;
                }
            }
        }
        return;
    }

    public static synthetic void s(com.yunke.helper.ui.FloatWindowUtil p7)
    {
        p7.getClass();
        if (com.yhao.floatwindow.d.g("fl_bottom_progress").c() != null) {
            com.yunke.helper.ui.FloatWindowUtils v7_1;
            if (android.text.TextUtils.isEmpty(p7.d)) {
                v7_1 = "";
            } else {
                int v2_4 = new StringBuilder();
                v2_4.append("正在进行");
                v2_4.append(p7.d);
                v7_1 = v2_4.toString();
            }
            int v4_2;
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365970)).setText(v7_1);
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365517)).setText(com.yunke.helper.task.data.n.g());
            com.yunke.helper.ui.FloatWindowUtils v7_7 = com.yunke.helper.task.data.n.f();
            android.view.View vtmp18 = com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365514);
            int v5 = 0;
            if (!android.text.TextUtils.isEmpty(v7_7)) {
                v4_2 = 0;
            } else {
                v4_2 = 8;
            }
            ((android.widget.TextView) vtmp18).setVisibility(v4_2);
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365514)).setText(v7_7);
            android.view.View vtmp25 = com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131364261);
            if (android.text.TextUtils.isEmpty(v7_7)) {
                v5 = 8;
            }
            ((com.yunke.view.SmartProgressBar) vtmp25).setVisibility(v5);
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131366034)).setText("");
            com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
        }
        return;
    }

    public static synthetic void t(boolean p3)
    {
        com.yhao.floatwindow.e v0 = com.yhao.floatwindow.d.f();
        if (v0 != null) {
            if (p3 == 0) {
                v0.n((com.yunke.common.utils.e0.c(com.yunke.helper.UiApp.mContext) - com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102)));
                v0.q(1, 1053609165);
                return;
            } else {
                v0.n(0);
                v0.p(0);
                return;
            }
        } else {
            return;
        }
    }

    public static synthetic void u()
    {
        if (com.yhao.floatwindow.d.g("fl_window_toast") != null) {
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_toast");
        }
        return;
    }

    public static synthetic void v(com.yunke.helper.ui.FloatWindowUtil p0, String p1)
    {
        p0.Z(p1);
        return;
    }

    public static synthetic void w(com.yunke.helper.ui.FloatWindowUtil p4, String p5)
    {
        p4.getClass();
        StringBuilder v1_5 = com.yhao.floatwindow.d.g("fl_bottom_progress");
        java.util.Objects.requireNonNull(v1_5);
        if (v1_5.c() != null) {
            com.yunke.helper.ui.FloatWindowUtils v4_1;
            if (android.text.TextUtils.isEmpty(p4.d)) {
                v4_1 = "";
            } else {
                StringBuilder v1_1 = p4.f;
                if ((v1_1 == 44) || (v1_1 == 54)) {
                } else {
                    StringBuilder v1_3 = new StringBuilder();
                    v1_3.append("正在进行");
                    v1_3.append(p4.d);
                    v4_1 = v1_3.toString();
                }
            }
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365970)).setText(v4_1);
            android.view.View vtmp11 = com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365517);
            if (android.text.TextUtils.isEmpty(p5)) {
                p5 = "";
            }
            ((android.widget.TextView) vtmp11).setText(p5);
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131366034)).setText("");
            if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.n.f())) {
                ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365514)).setText("");
            }
            com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
        }
        return;
    }

    public static synthetic void x()
    {
        try {
            com.hjq.window.n.m("task_execute_log");
            com.hjq.window.n.J("task_execute_log");
            com.hjq.window.n.m("script_task_cancel");
            com.hjq.window.n.J("script_task_cancel");
            return;
        } catch (String v0_3) {
            String v1_3 = new StringBuilder();
            v1_3.append("completeTask关闭语音任务悬浮窗失败: ");
            v1_3.append(v0_3.getMessage());
            com.yunke.util.j.c("FloatWindowUtil", v1_3.toString());
            return;
        }
    }

    public static synthetic void y(com.yunke.helper.ui.FloatWindowUtil p1, String p2)
    {
        p1.getClass();
        if (com.yhao.floatwindow.d.g(p2) == null) {
            p2.getClass();
            if (p2.equals("fl_wx_message_delete")) {
                p1.P();
            }
            com.yhao.floatwindow.e v1_1 = com.yhao.floatwindow.d.g(p2);
            java.util.Objects.requireNonNull(v1_1);
            v1_1.l();
        }
        return;
    }

    public static synthetic void z(com.yunke.helper.ui.FloatWindowUtil p3, String p4)
    {
        p3.getClass();
        ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_window_toast").c().findViewById(2131365517)).setText(p4);
        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_toast", com.yunke.helper.UiApp.mContext);
        p3.a.postDelayed(new com.yunke.helper.ui.q2(), 2000);
        return;
    }

    public void A0(boolean p3)
    {
        this.a.post(new com.yunke.helper.ui.e3(p3));
        return;
    }

    public void B0(String p3)
    {
        if (((com.yunke.common.i.d() != null) && (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserId()))) || ("default_float_window_tag".equals(p3))) {
            if (com.yhao.floatwindow.d.g(p3) != null) {
                if (!"default_float_window_tag".equals(p3)) {
                    com.yhao.floatwindow.d.g(p3).l();
                } else {
                    this.b0();
                }
            }
            if (p3.equals("function_delete_friend")) {
                this.N0();
            }
        }
        return;
    }

    public void C0()
    {
        if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
            com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
        }
        if (com.yhao.floatwindow.d.g("fl_bottom_progress") != null) {
            this.a.post(new com.yunke.helper.ui.t2(this));
        }
        return;
    }

    public void D0()
    {
        com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
        return;
    }

    public void H0()
    {
        try {
            if (com.yunke.helper.task.data.y0.l > 0) {
                boolean v1_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
                if (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI")) {
                    if (com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.sns.ui.SnsUserUI")) {
                        String v0_3 = 1;
                        while ((v1_6) && (v0_3 < v1_6.getChildCount())) {
                            android.view.accessibility.AccessibilityNodeInfo v2_1 = v1_6.getChild(v0_3);
                            int v4_2 = new android.graphics.Rect();
                            v2_1.getBoundsInScreen(v4_2);
                            String v6_10 = com.yunke.helper.task.data.y0.l;
                            if ((v4_2.top >= v6_10) || (v4_2.bottom <= v6_10)) {
                                v0_3++;
                            } else {
                                String v0_13 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_VIDEO);
                                boolean v1_5 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_TEXT_OR_LINK);
                                android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_VIDEO_PUBLIC);
                                if ((!v1_5) || (v2_2 != null)) {
                                    if (v2_2 == null) {
                                        if (v0_13 == null) {
                                            this.F0();
                                            return;
                                        } else {
                                            this.I0();
                                            return;
                                        }
                                    } else {
                                        this.I0();
                                        return;
                                    }
                                } else {
                                    this.E0();
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    if ((com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) && (!v1_6)) {
                        v1_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_RECYCLERVIEW_8033);
                    }
                    int v4_0 = 0;
                    while ((v1_6) && (v4_0 < v1_6.getChildCount())) {
                        boolean v5_9 = v1_6.getChild(v4_0);
                        String v6_12 = new android.graphics.Rect();
                        v5_9.getBoundsInScreen(v6_12);
                        android.view.accessibility.AccessibilityNodeInfo v8_2 = com.yunke.helper.task.data.y0.l;
                        if ((v6_12.top < v8_2) && (v6_12.bottom > v8_2)) {
                            String v6_15 = com.yunke.helper.accessibility.n.N(v5_9, com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_FRAME_LAYOUT);
                            if ((v6_15 == null) && (com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a()))) {
                                v6_15 = com.yunke.helper.accessibility.n.N(v5_9, com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_FRAME_LAYOUT_8030);
                            }
                            android.view.accessibility.AccessibilityNodeInfo v7_3;
                            if (!com.yunke.helper.util.g.l(com.yunke.helper.a0.n().p().a())) {
                                v7_3 = com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DETAILS_PHOTO_FRAMELAYOUT;
                            } else {
                                v7_3 = com.yunke.helper.util.WechatUI.ID_SNS_ONE_PHOTO;
                            }
                            android.view.accessibility.AccessibilityNodeInfo v7_4 = com.yunke.helper.accessibility.n.N(v6_15, v7_3);
                            android.view.accessibility.AccessibilityNodeInfo v8_1 = com.yunke.helper.accessibility.n.N(v6_15, com.yunke.helper.util.WechatUI.ID_USER_SNS_VIDEO_VIEW);
                            android.view.accessibility.AccessibilityNodeInfo v9_1 = com.yunke.helper.accessibility.n.N(v6_15, com.yunke.helper.util.WechatUI.ID_USER_SNS_VIDEO_VIEW_LITTLE);
                            String v10_1 = com.yunke.helper.accessibility.n.N(v6_15, com.yunke.helper.util.WechatUI.ID_SNS_ADVERTISING);
                            android.view.accessibility.AccessibilityNodeInfo v11_1 = com.yunke.helper.accessibility.n.N(v6_15, com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_TEXT_OR_LINK);
                            android.view.accessibility.AccessibilityNodeInfo v12_1 = com.yunke.helper.accessibility.n.N(v6_15, com.yunke.helper.util.WechatUI.ID_USER_SNS_TEXT);
                            android.view.accessibility.AccessibilityNodeInfo v13 = com.yunke.helper.accessibility.n.z(v6_15, "视频", 0);
                            if (v11_1 == null) {
                                if (v10_1 == null) {
                                    if (com.yunke.helper.accessibility.n.N(v6_15, com.yunke.helper.util.WechatUI.ID_VIDEO_PUBLIC) == null) {
                                        if ((v8_1 == null) && ((v9_1 == null) && (v13 == null))) {
                                            if (!"视频".equals(com.yunke.helper.accessibility.n.f0(v7_4))) {
                                                if ((v7_4 == null) || (!v7_4.isVisibleToUser())) {
                                                    if ((!com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) || (!android.text.TextUtils.equals("图片", com.yunke.helper.accessibility.n.f0(com.yunke.helper.accessibility.n.N(v5_9, com.yunke.helper.util.WechatUI.ID_SNS_ONE_PHOTO))))) {
                                                        if ((v12_1 == null) || ((android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v12_1))) && (android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.f0(v12_1))))) {
                                                            v4_0++;
                                                        } else {
                                                            com.yunke.util.j.c("wxz", "走到这里说明就剩下文本了");
                                                            this.E0();
                                                            return;
                                                        }
                                                    } else {
                                                        com.yunke.util.j.c("wxz", "有可能是单个图片-1-1-");
                                                        this.F0();
                                                        return;
                                                    }
                                                } else {
                                                    String v0_7 = new StringBuilder();
                                                    v0_7.append("startSnsPhoto------");
                                                    v0_7.append(v7_4.isVisibleToUser());
                                                    com.yunke.util.j.c("wxz", v0_7.toString());
                                                    this.F0();
                                                    return;
                                                }
                                            } else {
                                            }
                                        }
                                        com.yunke.util.j.c("wxz", "startSnsVideo-000");
                                        this.I0();
                                        return;
                                    } else {
                                        com.yunke.util.j.c("wxz", "视频号-start");
                                        this.I0();
                                        return;
                                    }
                                } else {
                                    com.yunke.helper.util.f.a("暂不支持转发此类型");
                                    return;
                                }
                            } else {
                                com.yunke.util.j.c("wxz", "startSnsLink");
                                this.E0();
                                return;
                            }
                        }
                    }
                }
                com.yunke.helper.util.f.a("暂不支持转发此类型");
                return;
            } else {
                return;
            }
        } catch (Exception) {
            return;
        }
    }

    public void J0(int p3, Runnable p4)
    {
        com.yunke.helper.ui.a3 v0_0 = 1;
        this.k = 1;
        this.e = p4;
        this.f = p3;
        if (((p3 != 66) && (p3 != 67)) || ((com.yunke.helper.task.TaskId.get().mVoiceLength <= 0) || (com.yunke.helper.task.TaskId.get().mVoiceLength > 55))) {
            v0_0 = 0;
        }
        this.l = v0_0;
        if (com.yhao.floatwindow.d.f() != null) {
            this.a.post(new com.yunke.helper.ui.a3(this, p3));
            return;
        } else {
            return;
        }
    }

    public void K0(String p1, int p2)
    {
        this.d = p1;
        this.g = 1;
        if (!this.l) {
            this.C0();
        }
        com.yhao.floatwindow.d.f();
        return;
    }

    public void L0()
    {
        try {
            com.yhao.floatwindow.d.e();
            return;
        } catch (Exception v0) {
            android.util.Log.getStackTraceString(v0);
            return;
        }
    }

    public void M0(boolean p5)
    {
        this.a.postDelayed(new com.yunke.helper.ui.y2(p5), 50);
        return;
    }

    public void N(String p3, String p4)
    {
        this.g = 0;
        this.f = -1;
        this.d = "";
        if (this.l) {
            this.a.post(new com.yunke.helper.ui.r2());
            this.l0();
        }
        if (com.yhao.floatwindow.d.f() != null) {
            this.a.post(new com.yunke.helper.ui.s2(this, p3, p4));
            return;
        } else {
            return;
        }
    }

    public void N0()
    {
        com.yhao.floatwindow.e v0_4 = com.yunke.helper.accessibility.n.T("删除").getParent();
        if (v0_4 != null) {
            int v1_6 = new android.graphics.Rect();
            v0_4.getBoundsInScreen(v1_6);
            if ((com.yhao.floatwindow.d.g("function_delete_friend") != null) && (com.yhao.floatwindow.d.g("function_delete_friend").h())) {
                com.yunke.helper.ui.FloatWindowUtil.S();
                if (com.yunke.helper.ui.FloatWindowUtil.S() <= 72) {
                    com.yhao.floatwindow.d.g("function_delete_friend").p((v1_6.top - 4));
                } else {
                    com.yhao.floatwindow.d.g("function_delete_friend").p(((v1_6.top - com.yunke.helper.ui.FloatWindowUtil.S()) - 10));
                    return;
                }
            }
        }
        return;
    }

    public void O0(boolean p5)
    {
        try {
            this.a.postDelayed(new com.yunke.helper.ui.k2(p5), 200);
            return;
        } catch (Exception v5_1) {
            v5_1.getMessage();
            return;
        }
    }

    public void P()
    {
        if (com.yhao.floatwindow.d.g("fl_wx_message_delete") == null) {
            com.yhao.floatwindow.d$a v1_0 = android.view.LayoutInflater.from(com.yunke.helper.UiApp.mContext).inflate(2131559162, 0);
            v1_0.setOnClickListener(new com.yunke.helper.ui.FloatWindowUtil$3(this));
            com.yhao.floatwindow.d.j(com.yunke.helper.UiApp.mContext).p(v1_0).r(com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 130)).h(com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 70)).t(((com.yunke.helper.ui.DpUtil.c(com.yunke.helper.UiApp.mContext) - com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 130)) / 2)).w(1, 0).n("fl_wx_message_delete").k(1).a();
        }
        if (com.yhao.floatwindow.d.g("fl_wx_message_delete").h()) {
            com.yunke.helper.accessibility.n.T("删除");
            com.yunke.helper.accessibility.n.T("取消");
        }
        return;
    }

    public void P0(boolean p5)
    {
        this.a.postDelayed(new com.yunke.helper.ui.g3(p5), 200);
        return;
    }

    public void Q0(boolean p5)
    {
        this.a.postDelayed(new com.yunke.helper.ui.h3(p5), 200);
        return;
    }

    public void R0(boolean p5)
    {
        this.a.postDelayed(new com.yunke.helper.ui.z2(p5), 200);
        return;
    }

    public void S0(Float p5)
    {
        try {
            this.a.postDelayed(new com.yunke.helper.ui.f3(p5), 200);
            return;
        } catch (Exception v5_1) {
            v5_1.getMessage();
            return;
        }
    }

    public Runnable U()
    {
        return this.e;
    }

    public boolean V()
    {
        return this.g;
    }

    public void W(String p3)
    {
        this.a.post(new com.yunke.helper.ui.v2(this, p3));
        return;
    }

    public void X(boolean p4)
    {
        if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
            com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
        }
        if (com.yhao.floatwindow.d.g("fl_bottom_progress") != null) {
            this.a.post(new com.yunke.helper.ui.h2(p4));
        }
        if (com.yhao.floatwindow.d.g("default_float_window_tag") != null) {
            this.a.post(new com.yunke.helper.ui.i2(p4));
        }
        return;
    }

    public void Y()
    {
        try {
            if (this.e == null) {
                com.yhao.floatwindow.d.i();
                return;
            }
        } catch (Exception v0_1) {
            android.util.Log.getStackTraceString(v0_1);
        }
        return;
    }

    public void Z(String p4)
    {
        String v1_1 = new StringBuilder();
        v1_1.append("------隐藏任务 hideWindow=");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        if ((com.yhao.floatwindow.d.g(p4) != null) && ((com.yhao.floatwindow.d.g(p4).c() != null) && (com.yhao.floatwindow.d.g(p4).h()))) {
            com.yhao.floatwindow.d.g(p4).g();
        }
        return;
    }

    public void a0(android.content.Context p7)
    {
        this.b = p7;
        try {
            if (this.i == null) {
                com.yhao.floatwindow.d$a v2_3 = new Class[5];
                this.i = v2_3;
                v2_3[0] = com.yunke.view.YunkeBaseActivity;
                v2_3[1] = com.luck.picture.lib.PictureBaseActivity;
                v2_3[2] = com.yalantis.ucrop.UCropActivity;
                v2_3[3] = com.yunke.helper.ui.home.MainActivity;
                v2_3[4] = com.yunke.helper.ui.newMain.NewMainActivity;
            }
        } catch (com.yhao.floatwindow.d$a v2_11) {
            android.util.Log.getStackTraceString(v2_11);
            int v3_20 = new StringBuilder();
            v3_20.append("init--exc--");
            v3_20.append(v2_11.getMessage());
            com.yunke.util.j.c("wxz", v3_20.toString());
        }
        if (com.yhao.floatwindow.d.f() == null) {
            com.yhao.floatwindow.d$a v2_8 = android.view.LayoutInflater.from(com.yunke.helper.UiApp.mContext).inflate(2131560556, 0);
            v2_8.setOnClickListener(new com.yunke.helper.ui.FloatWindowUtil$1(this, v2_8));
            com.yhao.floatwindow.d.j(com.yunke.helper.UiApp.mContext).p(v2_8).r(com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102)).h(com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 70)).t((com.yunke.common.utils.e0.c(com.yunke.helper.UiApp.mContext) - com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102))).w(1, 1053609165).e(0).k(3).f(0, this.i).a();
        }
        return;
    }

    public void b0()
    {
        if (com.yhao.floatwindow.d.f().c() != null) {
            int v1_1;
            android.view.View vtmp5 = com.yhao.floatwindow.d.f().c().findViewById(2131363787);
            if (!this.g) {
                v1_1 = 2131232162;
            } else {
                v1_1 = 2131232163;
            }
            ((android.widget.ImageView) vtmp5).setImageResource(v1_1);
        }
        com.yhao.floatwindow.d.f().l();
        return;
    }

    public boolean c0()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        boolean v1_1 = com.yunke.helper.accessibility.n.g0(v0_1);
        int v3 = 0;
        if (!android.text.TextUtils.isEmpty(v1_1)) {
            if ((java.util.regex.Pattern.matches(".*?(\\(\\d+\\))$", v1_1.replace("  ", ""))) || (("折叠的群聊".equals(v1_1)) || ("折叠的聊天".equals(v1_1)))) {
                v3 = 1;
            }
            com.yunke.helper.accessibility.n.I1(v0_1);
            return v3;
        } else {
            return 0;
        }
    }

    public boolean e0(String p2)
    {
        if (com.yhao.floatwindow.d.g(p2) == null) {
            return 0;
        } else {
            return com.yhao.floatwindow.d.g(p2).h();
        }
    }

    public boolean f0()
    {
        return this.k;
    }

    public boolean g0()
    {
        return this.l;
    }

    public void h0()
    {
        if ((this.e != null) && (!this.k)) {
            com.yunke.helper.task.TaskId.onAppResume();
            this.g = 0;
            this.e = 0;
        }
        return;
    }

    public void i0()
    {
        this.a.post(new com.yunke.helper.ui.g2());
        return;
    }

    public void j0()
    {
        try {
            if (this.e == null) {
                com.yhao.floatwindow.d.e();
                return;
            }
        } catch (Exception v0_1) {
            android.util.Log.getStackTraceString(v0_1);
        }
        return;
    }

    public void k0()
    {
        try {
            if (this.e == null) {
                com.yhao.floatwindow.d.e();
                return;
            }
        } catch (Exception v0_1) {
            android.util.Log.getStackTraceString(v0_1);
        }
        return;
    }

    public void l0()
    {
        this.a.postDelayed(new com.yunke.helper.ui.x2(this), 3000);
        return;
    }

    public void m0()
    {
        if (!this.l) {
            this.a.post(new com.yunke.helper.ui.u2());
            return;
        } else {
            return;
        }
    }

    public void n0(String p3)
    {
        this.a.post(new com.yunke.helper.ui.b3(p3));
        return;
    }

    public void o0(String p3)
    {
        this.a.post(new com.yunke.helper.ui.w2(p3));
        return;
    }

    public void p0(String p1)
    {
        this.d = p1;
        return;
    }

    public void q0(boolean p1)
    {
        this.g = p1;
        return;
    }

    public void r0(int p4)
    {
        String v0_3 = com.yunke.common.utils.b0.h("key_wxid", "");
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            String v0_2 = ((com.yunke.common.net.entity.CurrentDateWxidEntity) com.yunke.util.GsonUtils.a.a(v0_3, com.yunke.common.net.entity.CurrentDateWxidEntity));
            if ((v0_2 != null) && (com.blankj.utilcode.util.p1.J0(v0_2.getCurrentDate().longValue()))) {
                if ((v0_2.getWxAlias() == null) || (android.text.TextUtils.isEmpty(v0_2.getWxAlias()))) {
                    if ((v0_2.getWxId() == null) || (android.text.TextUtils.isEmpty(v0_2.getWxId()))) {
                        com.yunke.util.j.d("当前出了问题，怎么会没有微信号呢");
                    } else {
                        com.yunke.helper.a0 v1_11 = new StringBuilder();
                        v1_11.append("当前getWxId有东西，并且是当天，设置一下微信号");
                        v1_11.append(v0_2.getWxId());
                        com.yunke.util.j.d(v1_11.toString());
                        com.yunke.helper.a0.n().O(v0_2.getWxId());
                    }
                } else {
                    com.yunke.helper.a0 v1_16 = new StringBuilder();
                    v1_16.append("当前getWxAlias有东西，并且是当天，设置一下微信号");
                    v1_16.append(v0_2.getWxAlias());
                    com.yunke.util.j.d(v1_16.toString());
                    com.yunke.helper.a0.n().O(v0_2.getWxAlias());
                }
                this.t0(p4);
                return;
            } else {
                if (v0_2 == null) {
                    com.yunke.util.j.d("wxidEntity == null。再次获取微信号");
                }
                com.yunke.util.j.d("不是当天了  再次获取一下微信号");
                this.O(p4);
                return;
            }
        } else {
            com.yunke.util.j.d("当前缓存威空");
            this.O(p4);
            return;
        }
    }

    public void s0()
    {
        if (!this.l) {
            if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
                com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
            }
            if (com.yhao.floatwindow.d.g("fl_bottom_progress") != null) {
                this.a.post(new com.yunke.helper.ui.d3(this));
            }
        }
        return;
    }

    public void t0(int p6)
    {
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.a0.n().o())) {
            com.yunke.helper.ui.wxWindows.CustomersInfoUtil.f(p6);
            return;
        } else {
            String v0_5;
            String v1_0 = "";
            if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                v1_0 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE));
                v0_5 = "";
            } else {
                v0_5 = b3.e.h();
                if (v0_5.contains("wxid_")) {
                    v0_5 = "";
                }
                if (android.text.TextUtils.isEmpty(v0_5.trim())) {
                    android.view.accessibility.AccessibilityNodeInfo v3_4 = com.yunke.helper.util.h.m();
                    if (v3_4 == null) {
                        android.view.accessibility.AccessibilityNodeInfo v3_6 = com.yunke.helper.accessibility.n.T("设置备注和标签");
                        if (v3_6 == null) {
                            android.view.accessibility.AccessibilityNodeInfo v3_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_DESPRATION);
                            if (v3_8 != null) {
                                com.yunke.helper.accessibility.n.V0(v3_8);
                                com.yunke.helper.task.m4.b4(0, this.T(), v0_5, p6);
                                return;
                            }
                        } else {
                            com.yunke.helper.accessibility.n.N0(v3_6);
                            com.yunke.helper.task.m4.b4(0, this.T(), v0_5, p6);
                            return;
                        }
                    } else {
                        com.yunke.helper.accessibility.n.N0(v3_4);
                        com.yunke.helper.task.m4.b4(0, this.T(), v0_5, p6);
                        return;
                    }
                }
            }
            com.yunke.helper.task.m4.b4(0, v1_0, v0_5, p6);
            return;
        }
    }

    public void u0(boolean p3)
    {
        this.a.post(new com.yunke.helper.ui.j2(this, p3));
        return;
    }

    public void v0(String p3)
    {
        this.a.post(new com.yunke.helper.ui.l2(this, p3));
        return;
    }

    public void w0(String p3)
    {
        try {
            if (!com.yunke.common.utils.b0.b("key_usage_permissions", 0)) {
                if (this.b == null) {
                    this.j0();
                } else {
                    if ((this.e == null) || ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) && (!com.yunke.helper.a0.Q(this.f)))) {
                        this.W("default_float_window_tag");
                    } else {
                        boolean v3_5 = this.f;
                        if (v3_5 != 66) {
                            if (v3_5 != 67) {
                                this.y0();
                                if (com.yunke.helper.task.TaskId.get().mCurrentId != -1) {
                                    com.yunke.helper.ui.wxWindows.FloatWindowManager.a.h();
                                } else {
                                    if (!com.yunke.common.net.PrivateDomainAddress.a.b()) {
                                        com.yunke.helper.ui.wxWindows.FloatWindowManager.a.B();
                                        com.yunke.helper.ui.FloatWindowUtil.T0(com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.ui.LauncherUI"), com.yunke.helper.a0.n().p().a());
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                        if ((com.yunke.helper.task.TaskId.get().mVoiceLength <= 0) || (com.yunke.helper.task.TaskId.get().mVoiceLength > 55)) {
                            this.y0();
                        } else {
                            this.W("default_float_window_tag");
                        }
                    }
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public void x0(String p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_toast") == null) {
            com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_window_toast", com.yunke.helper.UiApp.mContext);
        }
        if (com.yhao.floatwindow.d.g("fl_window_toast") != null) {
            this.a.post(new com.yunke.helper.ui.m2(this, p4));
        }
        return;
    }

    public void y0()
    {
        com.yunke.util.LogUtils.a.c("------showStartToast-----");
        this.a.postDelayed(new com.yunke.helper.ui.f2(this), 300);
        return;
    }

    public void z0(String p4)
    {
        if (!this.l) {
            if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
                com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
            }
            if (com.yhao.floatwindow.d.g("fl_bottom_progress") != null) {
                this.a.post(new com.yunke.helper.ui.c3(this, p4));
            }
        } else {
            if (!android.text.TextUtils.isEmpty(p4)) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b().f(p4);
                return;
            }
        }
        return;
    }
}
