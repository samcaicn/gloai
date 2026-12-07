package com.yunke.helper.ui;
public class FloatWindowUtils {
    private static final com.yunke.helper.ui.FloatWindowUtils b;
    private final android.os.Handler a;

    static FloatWindowUtils()
    {
        com.yunke.helper.ui.FloatWindowUtils.b = new com.yunke.helper.ui.FloatWindowUtils();
        return;
    }

    private FloatWindowUtils()
    {
        this.a = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    private void A(android.content.Context p5)
    {
        if (com.yhao.floatwindow.d.g("fl_window_chat_gpt_count") == null) {
            int v1_0 = android.view.LayoutInflater.from(com.yunke.helper.UiApp.mContext).inflate(2131560538, 0);
            ((android.widget.TextView) v1_0.findViewById(2131365102)).setOnClickListener(new com.yunke.helper.ui.FloatWindowUtils$2(this));
            com.yhao.floatwindow.d.j(p5).p(v1_0).r(com.yunke.helper.ui.DpUtil.c(p5)).h(com.yunke.helper.ui.DpUtil.b(p5)).t(0).v(0).k(3).n("fl_window_chat_gpt_count").f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_chat_gpt_count") != null) {
            com.yhao.floatwindow.e v5_9 = com.yhao.floatwindow.d.g("fl_window_chat_gpt_count");
            java.util.Objects.requireNonNull(v5_9);
            v5_9.l();
        }
        return;
    }

    private void B(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_latest_task") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowLatestTask(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).c(1).e(1).n("fl_window_latest_task").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_latest_task") != null) {
            com.yhao.floatwindow.e v4_11 = com.yhao.floatwindow.d.g("fl_window_latest_task");
            java.util.Objects.requireNonNull(v4_11);
            v4_11.l();
        }
        return;
    }

    private void C(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_look_photo") == null) {
            com.yhao.floatwindow.d.k(com.yunke.helper.UiApp.mContext).p(new com.yunke.helper.ui.WindowLookPhoto(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).e(1).n("fl_window_look_photo").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_look_photo") != null) {
            com.yhao.floatwindow.e v4_10 = com.yhao.floatwindow.d.g("fl_window_look_photo");
            java.util.Objects.requireNonNull(v4_10);
            v4_10.l();
        }
        return;
    }

    private void D(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_look_video") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowLookVideo(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).e(1).n("fl_window_look_video").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_look_video") != null) {
            com.yhao.floatwindow.e v4_10 = com.yhao.floatwindow.d.g("fl_window_look_video");
            java.util.Objects.requireNonNull(v4_10);
            v4_10.l();
        }
        return;
    }

    private void E(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_multi_genjin") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowMutiGenjin(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).e(1).n("fl_window_multi_genjin").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_multi_genjin") != null) {
            com.yhao.floatwindow.e v4_10 = com.yhao.floatwindow.d.g("fl_window_multi_genjin");
            java.util.Objects.requireNonNull(v4_10);
            v4_10.l();
        }
        return;
    }

    private void F(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_new_task_delete_phones") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowNewTaskDeletePhones(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).c(1).e(0).n("fl_window_new_task_delete_phones").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_new_task_delete_phones") != null) {
            com.yhao.floatwindow.e v4_11 = com.yhao.floatwindow.d.g("fl_window_new_task_delete_phones");
            java.util.Objects.requireNonNull(v4_11);
            v4_11.l();
        }
        return;
    }

    private void G(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_new_task_notify") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowNewTaskNotify(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).c(1).e(0).n("fl_window_new_task_notify").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_new_task_notify") != null) {
            com.yhao.floatwindow.e v4_11 = com.yhao.floatwindow.d.g("fl_window_new_task_notify");
            java.util.Objects.requireNonNull(v4_11);
            v4_11.l();
        }
        return;
    }

    private void H(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_new_task_ww_notify") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowNewWwTaskNotify(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).c(1).e(0).n("fl_window_new_task_ww_notify").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_new_task_ww_notify") != null) {
            com.yhao.floatwindow.e v4_11 = com.yhao.floatwindow.d.g("fl_window_new_task_ww_notify");
            java.util.Objects.requireNonNull(v4_11);
            v4_11.l();
        }
        return;
    }

    private void J(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_select_customer_label") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowSelectCustomerLable(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).e(1).n("fl_window_select_customer_label").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_select_customer_label") != null) {
            com.yhao.floatwindow.e v4_10 = com.yhao.floatwindow.d.g("fl_window_select_customer_label");
            java.util.Objects.requireNonNull(v4_10);
            v4_10.l();
        }
        return;
    }

    private void K(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_select_sale_label") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowSelectSaleLable(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).e(1).n("fl_window_select_sale_label").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_select_sale_label") != null) {
            com.yhao.floatwindow.e v4_10 = com.yhao.floatwindow.d.g("fl_window_select_sale_label");
            java.util.Objects.requireNonNull(v4_10);
            v4_10.l();
        }
        return;
    }

    private void L(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_select_sale_progress") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowSelectSaleProgress(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).e(1).n("fl_window_select_sale_progress").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_select_sale_progress") != null) {
            com.yhao.floatwindow.e v4_10 = com.yhao.floatwindow.d.g("fl_window_select_sale_progress");
            java.util.Objects.requireNonNull(v4_10);
            v4_10.l();
        }
        return;
    }

    private void M(android.content.Context p5, boolean p6)
    {
        if (com.yhao.floatwindow.d.g("fl_window_toast") == null) {
            com.yhao.floatwindow.d.j(p5).p(android.view.LayoutInflater.from(p5).inflate(2131560563, 0)).s(0, 1065353216).i(1, 1041865114).u(0, 0).w(1, 1061158912).e(0).d(int v3_0).n("fl_window_toast").f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).k(1).a();
        }
        if ((!p6) && (com.yhao.floatwindow.d.g("fl_window_toast") != null)) {
            com.yhao.floatwindow.e v5_13 = com.yhao.floatwindow.d.g("fl_window_toast");
            java.util.Objects.requireNonNull(v5_13);
            v5_13.l();
        }
        return;
    }

    private void N(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_web_view") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowWebview(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).e(1).n("fl_window_web_view").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_web_view") != null) {
            com.yhao.floatwindow.e v4_10 = com.yhao.floatwindow.d.g("fl_window_web_view");
            java.util.Objects.requireNonNull(v4_10);
            v4_10.l();
        }
        return;
    }

    private void O(android.content.Context p5)
    {
        if (com.yhao.floatwindow.d.g("fl_window_wework_start") == null) {
            int v1_0 = android.view.LayoutInflater.from(com.yunke.helper.UiApp.mContext).inflate(2131560556, 0);
            ((android.widget.ImageView) v1_0.findViewById(2131363787)).setImageResource(2131232161);
            v1_0.setOnClickListener(new com.yunke.helper.ui.FloatWindowUtils$1(this));
            com.yhao.floatwindow.d.j(p5).p(v1_0).r(com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102)).h(com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 70)).t((com.yunke.common.utils.e0.c(com.yunke.helper.UiApp.mContext) - com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102))).w(1, 1053609165).e(0).k(3).n("fl_window_wework_start").f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_wework_start") != null) {
            com.yhao.floatwindow.e v5_12 = com.yhao.floatwindow.d.g("fl_window_wework_start");
            java.util.Objects.requireNonNull(v5_12);
            v5_12.l();
        }
        return;
    }

    public static com.yunke.helper.ui.FloatWindowUtils Q()
    {
        return com.yunke.helper.ui.FloatWindowUtils.b;
    }

    private boolean S(String p2)
    {
        if ((!com.yunke.helper.ui.FloatWindowUtil.Q().g0()) || ((!"fl_bottom_progress".equals(p2)) && (!"fl_window_task_cancel".equals(p2)))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic void a(String p0, boolean p1)
    {
        com.yhao.floatwindow.d.g(p0).k(p1);
        return;
    }

    public static synthetic void b(String p2)
    {
        if ((android.text.TextUtils.isEmpty(p2)) || (!p2.equals("fl_window_cover_phone_jd"))) {
            if (com.yhao.floatwindow.d.g(p2) != null) {
                if (("fl_bottom_progress".equals(p2)) && (com.yhao.floatwindow.d.g("fl_bottom_progress").c() != null)) {
                    ((android.widget.TextView) com.yhao.floatwindow.d.g("fl_bottom_progress").c().findViewById(2131365514)).setText("");
                }
                com.yhao.floatwindow.e v2_1 = com.yhao.floatwindow.d.g(p2);
                java.util.Objects.requireNonNull(v2_1);
                v2_1.g();
            }
            return;
        } else {
            com.yunke.helper.ui.FloatWindowUtilsAccessibility.c();
            return;
        }
    }

    public static synthetic void c(com.yunke.helper.ui.FloatWindowUtils p0, android.view.View p1)
    {
        p0.getClass();
        com.yunke.helper.task.m4.K1();
        p0.R("fl_window_task_cancel");
        p0.R("fl_bottom_progress");
        return;
    }

    public static synthetic void d(android.view.View p1)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().t0(0);
        return;
    }

    public static synthetic void e(android.view.View p1)
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().t0(0);
        return;
    }

    public static synthetic void f(com.yunke.helper.ui.FloatWindowUtils p3, String p4, android.content.Context p5)
    {
        p3.getClass();
        if (com.yhao.floatwindow.d.g(p4) != null) {
            void v3_2 = com.yhao.floatwindow.d.g(p4);
            java.util.Objects.requireNonNull(v3_2);
            if (!v3_2.h()) {
                void v3_1 = com.yhao.floatwindow.d.g(p4);
                java.util.Objects.requireNonNull(v3_1);
                v3_1.l();
            }
        } else {
            p4.getClass();
            int v1_0 = -1;
            switch (p4.hashCode()) {
                case -2038369800:
                    if (p4.equals("fl_window_wework_start")) {
                        v1_0 = 0;
                    } else {
                    }
                    break;
                case -2031301509:
                    if (p4.equals("fl_window_download_loading")) {
                        v1_0 = 1;
                    } else {
                    }
                    break;
                case -1853161282:
                    if (p4.equals("fl_window_task_cancel")) {
                        v1_0 = 2;
                    } else {
                    }
                    break;
                case -1472690621:
                    if (p4.equals("fl_window_new_task_ww_notify")) {
                        v1_0 = 3;
                    } else {
                    }
                    break;
                case -1458206215:
                    if (p4.equals("function_auto_like_comment_function_detail")) {
                        v1_0 = 4;
                    } else {
                    }
                    break;
                case -1340577169:
                    if (p4.equals("fl_menu_friend_detail_contact_info_move")) {
                        v1_0 = 5;
                    } else {
                    }
                    break;
                case -1182668524:
                    if (p4.equals("fl_window_new_task_delete_phones")) {
                        v1_0 = 6;
                    } else {
                    }
                    break;
                case -1111142097:
                    if (p4.equals("function_auto_comment_function_detail")) {
                        v1_0 = 7;
                    } else {
                    }
                    break;
                case -992737458:
                    if (p4.equals("fl_window_wework_chatting_menu")) {
                        v1_0 = 8;
                    } else {
                    }
                    break;
                case -737205814:
                    if (p4.equals("fl_window_chat_gpt_count")) {
                        v1_0 = 9;
                    } else {
                    }
                    break;
                case -710358504:
                    if (p4.equals("fl_window_select_sale_progress")) {
                        v1_0 = 10;
                    } else {
                    }
                    break;
                case -650936709:
                    if (p4.equals("fl_window_multi_genjin")) {
                        v1_0 = 11;
                    } else {
                    }
                    break;
                case -585111255:
                    if (p4.equals("fl_task_repeat_wechat")) {
                        v1_0 = 12;
                    } else {
                    }
                    break;
                case -357606827:
                    if (p4.equals("fl_window_menu")) {
                        v1_0 = 13;
                    } else {
                    }
                    break;
                case -311232858:
                    if (p4.equals("fl_window_web_view")) {
                        v1_0 = 14;
                    } else {
                    }
                    break;
                case -96283052:
                    if (p4.equals(" function_contact_info")) {
                        v1_0 = 15;
                    } else {
                    }
                    break;
                case 622996160:
                    if (p4.equals("fl_window_select_customer_label")) {
                        v1_0 = 16;
                    } else {
                    }
                    break;
                case 1114827016:
                    if (p4.equals("fl_window_look_photo")) {
                        v1_0 = 17;
                    } else {
                    }
                    break;
                case 1120386897:
                    if (p4.equals("fl_window_look_video")) {
                        v1_0 = 18;
                    } else {
                    }
                    break;
                case 1247913387:
                    if (p4.equals("fl_window_wework_contact_label")) {
                        v1_0 = 19;
                    } else {
                    }
                    break;
                case 1313363335:
                    if (p4.equals("fl_window_latest_task")) {
                        v1_0 = 20;
                    } else {
                    }
                    break;
                case 1343926344:
                    if (p4.equals("fl_bottom_progress")) {
                        v1_0 = 21;
                    } else {
                    }
                    break;
                case 1385139350:
                    if (p4.equals("fl_menu_friend_detail_contact_info_fixed")) {
                        v1_0 = 22;
                    } else {
                    }
                    break;
                case 1569446254:
                    if (p4.equals("fl_toast")) {
                        v1_0 = 23;
                    } else {
                    }
                    break;
                case 1647917737:
                    if (p4.equals("fl_window_cover_phone_jd")) {
                        v1_0 = 24;
                    } else {
                    }
                    break;
                case 1745538158:
                    if (p4.equals("fl_window_new_task_notify")) {
                        v1_0 = 25;
                    } else {
                    }
                    break;
                case 1797182698:
                    if (p4.equals("fl_menu_home_move")) {
                        v1_0 = 26;
                    } else {
                    }
                    break;
                case 1805840369:
                    if (p4.equals("fl_window_toast")) {
                        v1_0 = 27;
                    } else {
                    }
                    break;
                case 1923315433:
                    if (p4.equals("fl_window_select_sale_label")) {
                        v1_0 = 28;
                    } else {
                    }
                    break;
                case 2026163383:
                    if (p4.equals("fl_repeat_wechat_notify")) {
                        v1_0 = 29;
                    } else {
                    }
                    break;
                default:
            }
            switch (v1_0) {
                case 0:
                    p3.O(p5);
                    break;
                case 1:
                    p3.z(p5);
                    break;
                case 2:
                    p3.w(p5);
                    break;
                case 3:
                    p3.H(p5);
                    break;
                case 4:
                    p3.p(p5);
                    break;
                case 5:
                    p3.s(p5, 0);
                    break;
                case 6:
                    p3.F(p5);
                    break;
                case 7:
                    p3.o(p5);
                    break;
                case 8:
                    p3.m(p5);
                    break;
                case 9:
                    p3.A(p5);
                    break;
                case 10:
                    p3.L(p5);
                    break;
                case 11:
                    p3.E(p5);
                    break;
                case 12:
                    p3.I(p5);
                    break;
                case 13:
                    p3.k(p5);
                    break;
                case 14:
                    p3.N(p5);
                    break;
                case 15:
                    p3.q(p5, 0);
                    break;
                case 16:
                    p3.J(p5);
                    break;
                case 17:
                    p3.C(p5);
                    break;
                case 18:
                    p3.D(p5);
                    break;
                case 19:
                    p3.n(p5);
                    break;
                case 20:
                    p3.B(p5);
                    break;
                case 21:
                    p3.x(p5, 0);
                    break;
                case 22:
                    p3.r(p5);
                    break;
                case 23:
                    p3.u(p5, 0);
                    break;
                case 24:
                    p3.y();
                    break;
                case 25:
                    p3.G(p5);
                    break;
                case 26:
                    p3.t(p5);
                    break;
                case 27:
                    p3.M(p5, 0);
                    break;
                case 28:
                    p3.K(p5);
                    break;
                case 29:
                    p3.l(p5);
                    break;
                default:
            }
        }
        com.yunke.helper.ui.FloatWindowUpdate.c(p4);
        return;
    }

    public static synthetic void g(android.view.View p1)
    {
        com.yunke.helper.task.data.y0.l = com.yunke.helper.a0.n().p().K("fl_menu_home_move");
        com.yunke.helper.ui.wxWindows.FloatWindowManager.a.u();
        return;
    }

    public static synthetic void h(String p1, int p2, int p3)
    {
        com.yhao.floatwindow.e v0 = com.yhao.floatwindow.d.g(p1);
        if (v0 != null) {
            if ((p2 < 0) || (p3 < 0)) {
                if (p1.equals("fl_menu_home_move")) {
                    v0.n((com.yunke.helper.ui.DpUtil.c(com.yunke.helper.UiApp.mContext) - com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 74)));
                    v0.q(1, 1055286886);
                }
            } else {
                v0.n(p2);
                v0.p(p3);
                return;
            }
        }
        return;
    }

    public static synthetic void i(String p1)
    {
        if (com.yhao.floatwindow.d.g(p1) != null) {
            com.yhao.floatwindow.e v1_1 = com.yhao.floatwindow.d.g(p1);
            java.util.Objects.requireNonNull(v1_1);
            v1_1.b();
        }
        return;
    }

    public static synthetic void j(boolean p2)
    {
        android.widget.ImageView v0_1 = com.yhao.floatwindow.d.g("fl_menu_home_move");
        if (v0_1 != null) {
            int v2_1;
            android.widget.ImageView v0_3 = v0_1.c().findViewById(2131363651);
            if (p2 == 0) {
                v2_1 = 8;
            } else {
                v2_1 = 0;
            }
            ((android.widget.ImageView) v0_3).setVisibility(v2_1);
        }
        return;
    }

    private void o(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("function_auto_comment_function_detail") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowAutoCommentSetting(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).k(1).c(1).e(0).n("function_auto_comment_function_detail").f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("function_auto_comment_function_detail") != null) {
            com.yhao.floatwindow.e v4_11 = com.yhao.floatwindow.d.g("function_auto_comment_function_detail");
            java.util.Objects.requireNonNull(v4_11);
            v4_11.l();
        }
        return;
    }

    private void p(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("function_auto_like_comment_function_detail") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowAutoLikeCommentsSetting(p4)).g().k(1).c(1).e(0).n("function_auto_like_comment_function_detail").f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("function_auto_like_comment_function_detail") != null) {
            com.yhao.floatwindow.e v4_8 = com.yhao.floatwindow.d.g("function_auto_like_comment_function_detail");
            java.util.Objects.requireNonNull(v4_8);
            v4_8.l();
        }
        return;
    }

    private void q(android.content.Context p4, boolean p5)
    {
        if (com.yhao.floatwindow.d.g(" function_contact_info") == null) {
            p4.setTheme(2132082697);
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowContactInfo(p4)).k(1).r(com.yunke.helper.ui.DpUtil.c(p4)).h(-1).t(0).v(0).c(1).e(0).n(" function_contact_info").f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if ((!p5) && (com.yhao.floatwindow.d.g(" function_contact_info") != null)) {
            com.yhao.floatwindow.e v4_11 = com.yhao.floatwindow.d.g(" function_contact_info");
            java.util.Objects.requireNonNull(v4_11);
            v4_11.l();
        }
        return;
    }

    private void r(android.content.Context p5)
    {
        if (com.yhao.floatwindow.d.g("fl_menu_friend_detail_contact_info_fixed") == null) {
            int v1_4 = android.view.LayoutInflater.from(p5).inflate(2131560533, 0);
            v1_4.setOnClickListener(new com.yunke.helper.ui.m3());
            com.yhao.floatwindow.d.j(p5).p(v1_4).e(0).n("fl_menu_friend_detail_contact_info_fixed").k(1).a();
        }
        if (com.yhao.floatwindow.d.g("fl_menu_friend_detail_contact_info_fixed") != null) {
            com.yhao.floatwindow.e v5_7 = com.yhao.floatwindow.d.g("fl_menu_friend_detail_contact_info_fixed");
            java.util.Objects.requireNonNull(v5_7);
            v5_7.l();
        }
        return;
    }

    private void s(android.content.Context p5, boolean p6)
    {
        if (com.yhao.floatwindow.d.g("fl_menu_friend_detail_contact_info_move") == null) {
            int v1_0 = android.view.LayoutInflater.from(com.yunke.helper.UiApp.mContext).inflate(2131560532, 0);
            v1_0.setOnClickListener(new com.yunke.helper.ui.q3());
            com.yhao.floatwindow.d.j(p5).p(v1_0).r(com.yunke.helper.ui.DpUtil.a(p5, 74)).h(com.yunke.helper.ui.DpUtil.a(p5, 74)).t((com.yunke.helper.ui.DpUtil.c(p5) - com.yunke.helper.ui.DpUtil.a(p5, 74))).w(1, 1051931443).e(0).n("fl_menu_friend_detail_contact_info_move").k(3).a();
        }
        if ((!p6) && (com.yhao.floatwindow.d.g("fl_menu_friend_detail_contact_info_move") != null)) {
            com.yhao.floatwindow.e v5_8 = com.yhao.floatwindow.d.g("fl_menu_friend_detail_contact_info_move");
            java.util.Objects.requireNonNull(v5_8);
            v5_8.l();
        }
        return;
    }

    private void t(android.content.Context p5)
    {
        if (com.yhao.floatwindow.d.g("fl_menu_home_move") == null) {
            int v1_0 = ((android.view.ViewGroup) android.view.LayoutInflater.from(p5).inflate(2131560534, 0));
            v1_0.setOnClickListener(new com.yunke.helper.ui.l3());
            com.yhao.floatwindow.d.j(p5).p(v1_0).r(com.yunke.helper.ui.DpUtil.a(p5, 74)).h(com.yunke.helper.ui.DpUtil.a(p5, 74)).t((com.yunke.helper.ui.DpUtil.c(p5) - com.yunke.helper.ui.DpUtil.a(p5, 74))).w(1, 1055286886).n("fl_menu_home_move").k(3).e(0).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_menu_home_move") != null) {
            com.yhao.floatwindow.e v5_9 = com.yhao.floatwindow.d.g("fl_menu_home_move");
            java.util.Objects.requireNonNull(v5_9);
            v5_9.l();
        }
        return;
    }

    private void u(android.content.Context p4, boolean p5)
    {
        if (com.yhao.floatwindow.d.g("fl_toast") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowToast(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).e(0).n("fl_toast").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if ((!p5) && (com.yhao.floatwindow.d.g("fl_toast") != null)) {
            com.yhao.floatwindow.e v4_10 = com.yhao.floatwindow.d.g("fl_toast");
            java.util.Objects.requireNonNull(v4_10);
            v4_10.l();
        }
        return;
    }

    private void v(android.content.Context p1)
    {
        return;
    }

    private void w(android.content.Context p5)
    {
        if (com.yhao.floatwindow.d.g("fl_window_task_cancel") == null) {
            int v1_0 = android.view.LayoutInflater.from(com.yunke.helper.UiApp.mContext).inflate(2131560556, 0);
            ((android.widget.ImageView) v1_0.findViewById(2131363787)).setImageResource(2131232161);
            v1_0.setOnClickListener(new com.yunke.helper.ui.k3(this));
            com.yhao.floatwindow.d.j(p5).p(v1_0).r(com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102)).h(com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 70)).t((com.yunke.common.utils.e0.c(com.yunke.helper.UiApp.mContext) - com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 102))).w(1, 1056293519).e(0).k(3).n("fl_window_task_cancel").f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_task_cancel") != null) {
            com.yhao.floatwindow.e v5_12 = com.yhao.floatwindow.d.g("fl_window_task_cancel");
            java.util.Objects.requireNonNull(v5_12);
            v5_12.l();
        }
        return;
    }

    private void x(android.content.Context p5, boolean p6)
    {
        if (com.yhao.floatwindow.d.g("fl_bottom_progress") == null) {
            com.yhao.floatwindow.d.j(p5).p(android.view.LayoutInflater.from(p5).inflate(2131560521, 0)).g().e(0).n("fl_bottom_progress").f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).d(1).k(1).a();
        }
        if ((p6 == null) && (com.yhao.floatwindow.d.g("fl_bottom_progress") != null)) {
            com.yunke.util.LogUtils.a.c("----启动底部悬浮窗-----");
            com.yhao.floatwindow.e v5_11 = com.yhao.floatwindow.d.g("fl_bottom_progress");
            java.util.Objects.requireNonNull(v5_11);
            v5_11.l();
        }
        return;
    }

    private void y()
    {
        com.yunke.helper.ui.FloatWindowUtilsAccessibility.h();
        return;
    }

    private void z(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_download_loading") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowLoading(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).e(0).n("fl_window_download_loading").k(1).f(0, com.yunke.helper.ui.FloatWindowUtil.Q().i).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_download_loading") != null) {
            com.yhao.floatwindow.e v4_10 = com.yhao.floatwindow.d.g("fl_window_download_loading");
            java.util.Objects.requireNonNull(v4_10);
            v4_10.l();
        }
        return;
    }

    public void I(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_task_repeat_wechat") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowAddFriendRepeatNotify(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).c(1).e(0).n("fl_task_repeat_wechat").k(1).a();
        }
        if (com.yhao.floatwindow.d.g("fl_task_repeat_wechat") != null) {
            com.yhao.floatwindow.e v4_10 = com.yhao.floatwindow.d.g("fl_task_repeat_wechat");
            java.util.Objects.requireNonNull(v4_10);
            v4_10.l();
        }
        return;
    }

    public void P(String p3)
    {
        this.a.post(new com.yunke.helper.ui.o3(p3));
        return;
    }

    public void R(String p3)
    {
        android.os.Handler v0 = this.a;
        if (v0 != null) {
            v0.post(new com.yunke.helper.ui.r3(p3));
            return;
        } else {
            return;
        }
    }

    public void T(boolean p3, String p4)
    {
        try {
            this.a.post(new com.yunke.helper.ui.i3(p4, p3));
        } catch (Exception) {
        }
        return;
    }

    public void U(String p4, android.content.Context p5)
    {
        if (!this.S(p4)) {
            if (com.yhao.floatwindow.d.g(p4) != null) {
                boolean v5_2 = com.yhao.floatwindow.d.g(p4);
                java.util.Objects.requireNonNull(v5_2);
                if (!v5_2.h()) {
                    com.yhao.floatwindow.e v4_1 = com.yhao.floatwindow.d.g(p4);
                    java.util.Objects.requireNonNull(v4_1);
                    v4_1.l();
                }
            } else {
                p4.getClass();
                int v1_0 = -1;
                switch (p4.hashCode()) {
                    case -1340577169:
                        if (p4.equals("fl_menu_friend_detail_contact_info_move")) {
                            v1_0 = 0;
                        } else {
                        }
                        break;
                    case -96283052:
                        if (p4.equals(" function_contact_info")) {
                            v1_0 = 1;
                        } else {
                        }
                        break;
                    case 1343926344:
                        if (p4.equals("fl_bottom_progress")) {
                            v1_0 = 2;
                        } else {
                        }
                        break;
                    case 1569446254:
                        if (p4.equals("fl_toast")) {
                            v1_0 = 3;
                        } else {
                        }
                        break;
                    case 1805840369:
                        if (p4.equals("fl_window_toast")) {
                            v1_0 = 4;
                        } else {
                        }
                        break;
                    default:
                }
                switch (v1_0) {
                    case 0:
                        this.s(p5, 1);
                        return;
                    case 1:
                        this.q(p5, 1);
                        return;
                    case 2:
                        this.x(p5, 1);
                        return;
                    case 3:
                        this.u(p5, 1);
                        return;
                    case 4:
                        this.M(p5, 1);
                        return;
                    default:
                }
            }
            return;
        } else {
            return;
        }
    }

    public void V(String p3, android.content.Context p4)
    {
        if (!this.S(p3)) {
            this.a.post(new com.yunke.helper.ui.j3(this, p3, p4));
            return;
        } else {
            return;
        }
    }

    public void W(boolean p3)
    {
        try {
            this.a.post(new com.yunke.helper.ui.p3(p3));
            return;
        } catch (Exception v3_1) {
            v3_1.getMessage();
            return;
        }
    }

    public void X(int p3, int p4, String p5)
    {
        try {
            this.a.post(new com.yunke.helper.ui.n3(p5, p3, p4));
            return;
        } catch (Exception v3_1) {
            v3_1.getMessage();
            return;
        }
    }

    public void k(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_menu") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowFloatMenu(p4)).g().c(1).e(0).n("fl_window_menu").k(1).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_menu") != null) {
            com.yhao.floatwindow.e v4_7 = com.yhao.floatwindow.d.g("fl_window_menu");
            java.util.Objects.requireNonNull(v4_7);
            v4_7.l();
        }
        return;
    }

    public void l(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_repeat_wechat_notify") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowRepeatFriendNotify(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).c(1).e(0).n("fl_repeat_wechat_notify").k(1).a();
        }
        if (com.yhao.floatwindow.d.g("fl_repeat_wechat_notify") != null) {
            com.yhao.floatwindow.e v4_10 = com.yhao.floatwindow.d.g("fl_repeat_wechat_notify");
            java.util.Objects.requireNonNull(v4_10);
            v4_10.l();
        }
        return;
    }

    public void m(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_wework_chatting_menu") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowWeworkFloatChattingMenu(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).e(0).n("fl_window_wework_chatting_menu").k(1).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_wework_chatting_menu") != null) {
            com.yhao.floatwindow.e v4_7 = com.yhao.floatwindow.d.g("fl_window_wework_chatting_menu");
            java.util.Objects.requireNonNull(v4_7);
            v4_7.l();
        }
        return;
    }

    public void n(android.content.Context p4)
    {
        if (com.yhao.floatwindow.d.g("fl_window_wework_contact_label") == null) {
            com.yhao.floatwindow.d.j(p4).p(new com.yunke.helper.ui.WindowWwContactLabels(p4)).r(com.yunke.helper.ui.DpUtil.c(p4)).h(com.yunke.helper.ui.DpUtil.b(p4)).t(0).v(0).c(1).e(0).n("fl_window_wework_contact_label").k(1).a();
        }
        if (com.yhao.floatwindow.d.g("fl_window_wework_contact_label") != null) {
            com.yhao.floatwindow.e v4_10 = com.yhao.floatwindow.d.g("fl_window_wework_contact_label");
            java.util.Objects.requireNonNull(v4_10);
            v4_10.l();
        }
        return;
    }
}
