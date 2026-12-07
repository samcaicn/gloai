package com.yunke.helper.ui.wxWindows;
public class FloatWindowViewUpdate {
    public static final com.yunke.helper.ui.wxWindows.FloatWindowViewUpdate b;
    private final android.os.Handler a;

    static FloatWindowViewUpdate()
    {
        com.yunke.helper.ui.wxWindows.FloatWindowViewUpdate.b = new com.yunke.helper.ui.wxWindows.FloatWindowViewUpdate();
        return;
    }

    private FloatWindowViewUpdate()
    {
        this.a = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static synthetic void a(String p12, String p13, int p14)
    {
        if (com.yhao.floatwindow.d.g("fl_bottom_progress") != null) {
            int v3_1;
            android.view.View vtmp4 = com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365514);
            int v4 = 0;
            if (!android.text.TextUtils.isEmpty(p12)) {
                v3_1 = 0;
            } else {
                v3_1 = 8;
            }
            ((android.widget.TextView) vtmp4).setVisibility(v3_1);
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365514)).setText(p12);
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365517)).setText(p13);
            com.yunke.view.SmartProgressBar v6_1 = ((com.yunke.view.SmartProgressBar) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131364261));
            if (p14 <= 0) {
                v4 = 8;
            }
            v6_1.setVisibility(v4);
            if (p14 > 0) {
                v6_1.I(((float) p14), 0, 200);
            }
        }
        return;
    }

    public static synthetic void b(String p2)
    {
        if (com.yhao.floatwindow.d.g("fl_bottom_progress") != null) {
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365517)).setText(p2);
        }
        return;
    }

    public static synthetic void c(String p2)
    {
        if (com.yhao.floatwindow.d.g("fl_bottom_progress") != null) {
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365517)).setText(p2);
        }
        return;
    }

    public static synthetic void d(String p4)
    {
        if (com.yhao.floatwindow.d.g("fl_bottom_progress").c() != null) {
            int v3_1;
            android.view.View vtmp5 = com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131366034);
            if (!android.text.TextUtils.isEmpty(p4)) {
                v3_1 = 0;
            } else {
                v3_1 = 8;
            }
            ((android.widget.TextView) vtmp5).setVisibility(v3_1);
            android.widget.TextView v0_2 = com.yhao.floatwindow.d.g("fl_bottom_progress").c();
            if (android.text.TextUtils.isEmpty(p4)) {
                p4 = "";
            }
            ((android.widget.TextView) v0_2.findViewById(2131366034)).setText(p4);
        }
        return;
    }

    public static synthetic void e(String p4)
    {
        if (com.yhao.floatwindow.d.g("fl_bottom_progress").c() != null) {
            int v3_1;
            android.view.View vtmp5 = com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131366034);
            if (!android.text.TextUtils.isEmpty(p4)) {
                v3_1 = 0;
            } else {
                v3_1 = 8;
            }
            String v4_2;
            ((android.widget.TextView) vtmp5).setVisibility(v3_1);
            if (!android.text.TextUtils.isEmpty(p4)) {
                StringBuilder v1_5 = new StringBuilder();
                v1_5.append("间隔倒计时（");
                v1_5.append(p4);
                v1_5.append("）");
                v4_2 = v1_5.toString();
            } else {
                v4_2 = "";
            }
            ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131366034)).setText(v4_2);
        }
        return;
    }

    public static com.yunke.helper.ui.wxWindows.FloatWindowViewUpdate f()
    {
        return com.yunke.helper.ui.wxWindows.FloatWindowViewUpdate.b;
    }

    private boolean g()
    {
        return com.yunke.helper.ui.FloatWindowUtil.Q().g0();
    }

    public void h(String p4)
    {
        if (!this.g()) {
            if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
                com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
            }
            this.a.post(new com.yunke.helper.ui.wxWindows.g(p4));
            return;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b().f(p4);
            return;
        }
    }

    public void i(String p4)
    {
        if (!this.g()) {
            if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
                com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
            }
            this.a.post(new com.yunke.helper.ui.wxWindows.d(p4));
            return;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b().f(p4);
            return;
        }
    }

    public void j(String p4, String p5, int p6)
    {
        if (!this.g()) {
            if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
                com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
            }
            this.a.post(new com.yunke.helper.ui.wxWindows.h(p4, p5, p6));
            return;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b().f(p5);
            return;
        }
    }

    public void k(String p4)
    {
        if (!this.g()) {
            if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
                com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
            }
            if (com.yhao.floatwindow.d.g("fl_bottom_progress") != null) {
                this.a.post(new com.yunke.helper.ui.wxWindows.f(p4));
            }
        }
        return;
    }

    public void l(String p4)
    {
        if (!this.g()) {
            if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
                com.yunke.helper.ui.FloatWindowUtils.Q().U("fl_bottom_progress", com.yunke.helper.a0.n().p().a());
            }
            if (com.yhao.floatwindow.d.g("fl_bottom_progress") != null) {
                this.a.post(new com.yunke.helper.ui.wxWindows.e(p4));
            }
        }
        return;
    }
}
