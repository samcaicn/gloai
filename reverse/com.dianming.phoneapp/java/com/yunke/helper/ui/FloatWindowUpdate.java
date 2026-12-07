package com.yunke.helper.ui;
public class FloatWindowUpdate {
    private static int a;

    static FloatWindowUpdate()
    {
        return;
    }

    public FloatWindowUpdate()
    {
        return;
    }

    private static int a()
    {
        if (com.yunke.helper.ui.FloatWindowUpdate.a == 0) {
            com.yunke.helper.ui.FloatWindowUpdate.a = com.yunke.common.utils.b0.e("key_notch_height", 0);
        }
        return com.yunke.helper.ui.FloatWindowUpdate.a;
    }

    private static Boolean b()
    {
        return Boolean.valueOf(com.yunke.common.utils.b0.b("key_has_notch", 0));
    }

    public static void c(String p1)
    {
        p1.getClass();
        if (p1.equals("fl_window_wework_chatting_menu")) {
            com.yunke.helper.ui.FloatWindowUpdate.e();
            return;
        } else {
            if (p1.equals("fl_menu_friend_detail_contact_info_fixed")) {
                com.yunke.helper.ui.FloatWindowUpdate.d();
                return;
            } else {
                return;
            }
        }
    }

    private static void d()
    {
        int v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
        if (v0_1 != 0) {
            String v2_5;
            com.yhao.floatwindow.e v1_2 = new android.graphics.Rect();
            v0_1.getBoundsInScreen(v1_2);
            int v0_3 = v1_2.left;
            if (!com.yunke.helper.util.g.b(com.yunke.helper.a0.n().p().a())) {
                v2_5 = ((v1_2.right - v1_2.left) + com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 20));
            } else {
                v2_5 = com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 20);
            }
            int v0_2 = (v0_3 - v2_5);
            if ((com.yhao.floatwindow.d.g("fl_menu_friend_detail_contact_info_fixed") != null) && (com.yhao.floatwindow.d.g("fl_menu_friend_detail_contact_info_fixed").h())) {
                if (com.yunke.common.utils.b0.e("key_notch_height", 0) <= 70) {
                    com.yhao.floatwindow.d.g("fl_menu_friend_detail_contact_info_fixed").p((v1_2.top + com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 4)));
                } else {
                    com.yhao.floatwindow.d.g("fl_menu_friend_detail_contact_info_fixed").p(((v1_2.top - com.yunke.helper.ui.FloatWindowUpdate.a()) + com.yunke.helper.ui.DpUtil.a(com.yunke.helper.UiApp.mContext, 4)));
                }
                com.yhao.floatwindow.d.g("fl_menu_friend_detail_contact_info_fixed").n(v0_2);
            }
        }
        return;
    }

    private static void e()
    {
        com.yhao.floatwindow.e v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CHATTING_TITLE);
        if (v0_1 != null) {
            int v1_3 = new android.graphics.Rect();
            v0_1.getBoundsInScreen(v1_3);
            com.yunke.helper.ui.FloatWindowUpdate.a();
            if (com.yhao.floatwindow.d.g("fl_window_wework_chatting_menu").h()) {
                int v1_0;
                if (!com.yunke.helper.ui.FloatWindowUpdate.b().booleanValue()) {
                    v1_0 = v1_3.bottom;
                } else {
                    v1_0 = (v1_3.bottom - com.yunke.helper.ui.FloatWindowUpdate.a());
                }
                com.yhao.floatwindow.d.g("fl_window_wework_chatting_menu").p(v1_0);
            }
        }
        return;
    }
}
