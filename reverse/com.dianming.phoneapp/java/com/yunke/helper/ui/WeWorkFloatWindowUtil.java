package com.yunke.helper.ui;
public class WeWorkFloatWindowUtil {
    private static final com.yunke.helper.ui.WeWorkFloatWindowUtil d;
    private final android.os.Handler a;
    private boolean b;
    private String c;

    static WeWorkFloatWindowUtil()
    {
        com.yunke.helper.ui.WeWorkFloatWindowUtil.d = new com.yunke.helper.ui.WeWorkFloatWindowUtil();
        return;
    }

    public WeWorkFloatWindowUtil()
    {
        this.a = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static synthetic void a()
    {
        if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
            com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
        }
        if ((com.yhao.floatwindow.d.g("fl_bottom_progress") != null) && ((!com.yhao.floatwindow.d.g("fl_bottom_progress").h()) && (com.yhao.floatwindow.d.g("fl_bottom_progress").c() != null))) {
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365970)).setVisibility(8);
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365517)).setText("(正在执行，请勿操作)");
            com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
        }
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.WeWorkFloatWindowUtil p6)
    {
        p6.getClass();
        if (com.yhao.floatwindow.d.g("fl_bottom_progress").c() != null) {
            com.yunke.helper.ui.FloatWindowUtils v6_1;
            if (android.text.TextUtils.isEmpty(p6.c)) {
                v6_1 = "";
            } else {
                int v2_4 = new StringBuilder();
                v2_4.append("正在进行");
                v2_4.append(p6.c);
                v6_1 = v2_4.toString();
            }
            int v3_2;
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365970)).setText(v6_1);
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365517)).setText(com.yunke.helper.task.data.n.g());
            com.yunke.helper.ui.FloatWindowUtils v6_7 = com.yunke.helper.task.data.n.f();
            android.view.View vtmp22 = com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365514);
            int v4 = 0;
            if (!android.text.TextUtils.isEmpty(v6_7)) {
                v3_2 = 0;
            } else {
                v3_2 = 8;
            }
            ((android.widget.TextView) vtmp22).setVisibility(v3_2);
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365514)).setText(v6_7);
            android.view.View vtmp29 = com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131364261);
            if (android.text.TextUtils.isEmpty(v6_7)) {
                v4 = 8;
            }
            ((com.yunke.view.SmartProgressBar) vtmp29).setVisibility(v4);
            com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
        }
        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_window_wework_start", com.yunke.helper.a0.n().p().a());
        return;
    }

    public static com.yunke.helper.ui.WeWorkFloatWindowUtil c()
    {
        return com.yunke.helper.ui.WeWorkFloatWindowUtil.d;
    }

    public void d()
    {
        this.b = (this.b ^ 1);
        this.g();
        return;
    }

    public void e(String p1)
    {
        this.c = p1;
        this.b = 1;
        this.g();
        return;
    }

    public void f()
    {
        if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
            com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
        }
        if (com.yhao.floatwindow.d.g("fl_bottom_progress") != null) {
            this.a.post(new com.yunke.helper.ui.i8(this));
        }
        return;
    }

    public void g()
    {
        if (!this.b) {
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_wework_start");
            com.yunke.helper.task.m4.j5();
        } else {
            if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
                this.f();
            }
        }
        if ((com.yhao.floatwindow.d.g("fl_window_wework_start") != null) && (com.yhao.floatwindow.d.g("fl_window_wework_start").c() != null)) {
            int v1_3;
            android.view.View vtmp8 = com.yhao.floatwindow.d.g("fl_window_wework_start").c().findViewById(2131363787);
            if (!this.b) {
                v1_3 = 2131232162;
            } else {
                v1_3 = 2131232163;
            }
            ((android.widget.ImageView) vtmp8).setImageResource(v1_3);
        }
        return;
    }

    public void h(String p1, int p2)
    {
        if (com.yhao.floatwindow.d.f() != null) {
            this.a.post(new com.yunke.helper.ui.j8());
            return;
        } else {
            return;
        }
    }
}
