package com.yunke.helper.task;
public class a5 {

    public a5()
    {
        return;
    }

    public static void a()
    {
        com.yunke.helper.w0.h(5000);
        com.yunke.rpa.uni.UiObject v0_5 = com.yunke.rpa.api.By.E("com.tencent.wework:id/hbw");
        if (v0_5 != null) {
            com.yunke.helper.accessibility.n.Y0(v0_5);
            com.yunke.helper.w0.h(1500);
            com.yunke.rpa.uni.UiObject v0_7 = com.yunke.rpa.api.By.a;
            com.yunke.helper.accessibility.n.Y0(v0_7.q("TextView").n0("语音通话").P(100));
            com.yunke.helper.w0.h(2000);
            com.yunke.helper.accessibility.n.Y0(v0_7.q("TextView").n0("语音通话").P(100));
        }
        return;
    }

    public static void b()
    {
        if (com.yunke.helper.task.wework.g.f()) {
            com.yunke.rpa.uni.UiObject v0_1 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v2_0 = v0_1.q("TextView").n0("对方同时使用微信和企业微信").P(100);
            if (v2_0 != null) {
                com.yunke.helper.w0.h(1500);
                boolean v7_1 = new android.graphics.Rect();
                v2_0.getBoundsInScreen(v7_1);
                com.yunke.helper.accessibility.n.S0(((float) (v7_1.left + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 50))), ((float) (v7_1.bottom + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 80))));
                com.yunke.helper.w0.h(1500);
                com.yunke.rpa.uni.UiObject v2_6 = v0_1.q("TextView").n0("发消息").P(100);
                if ((v2_6 != null) && (!v2_6.s())) {
                    com.yunke.helper.accessibility.n.Y0(v2_6);
                    com.yunke.helper.w0.h(1500);
                    com.yunke.rpa.uni.UiObject v2_9 = com.yunke.rpa.api.By.E("com.tencent.wework:id/hbw");
                    if (v2_9 != null) {
                        if (!v2_9.s()) {
                            com.yunke.helper.accessibility.n.Y0(v2_9);
                        }
                        com.yunke.helper.w0.h(1500);
                        com.yunke.rpa.uni.UiObject v0_4 = v0_1.q("TextView").n0("语音通话").P(100);
                        if (!v0_4.s()) {
                            com.yunke.helper.accessibility.n.Y0(v0_4);
                        }
                    }
                }
            }
        }
        return;
    }

    public static void c()
    {
        if (com.yunke.helper.task.wework.g.b()) {
            long v0_4 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v2_0 = v0_4.q("TextView").n0("搜索客户手机号添加").P(100);
            if (v2_0 == null) {
                v2_0 = v0_4.q("TextView").n0("搜索手机号添加").P(100);
            }
            if (v2_0 != null) {
                com.yunke.helper.accessibility.n.Y0(v2_0);
                com.yunke.helper.w0.h(1500);
                com.yunke.helper.task.a5.e();
            }
        }
        return;
    }

    public static void d()
    {
        com.yunke.rpa.uni.BySelector v0_2 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_MAIN_BUTTOM);
        if (v0_2 != null) {
            com.yunke.rpa.uni.BySelector v0_1 = v0_2.N(com.yunke.rpa.api.By.a.q("TextView").n0("消息"));
            if (v0_1 != null) {
                if (!v0_1.s()) {
                    com.yunke.helper.accessibility.n.Y0(v0_1);
                }
                com.yunke.helper.w0.h(800);
            }
        }
        com.yunke.rpa.uni.BySelector v0_4 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_HOME_TOP_SEARCH);
        if (v0_4 == null) {
            com.yunke.helper.task.TaskId.stopWeWork("执行异常，请联系管理员");
            return;
        } else {
            if (!v0_4.s()) {
                com.yunke.helper.accessibility.n.Y0(v0_4);
            }
            com.yunke.helper.w0.h(1500);
            com.yunke.rpa.uni.BySelector v0_5 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v5_2 = v0_5.q("ListView").P(100);
            if (v5_2 == null) {
                com.yunke.helper.task.TaskId.stopWeWork("执行异常，请联系管理员");
                return;
            } else {
                com.yunke.rpa.uni.UiObject v2_6 = v5_2.N(v0_5.q("TextView").r0("添加"));
                if (v2_6 == null) {
                    v2_6 = v5_2.N(v0_5.q("TextView").n0("加微信"));
                }
                if (v2_6 != null) {
                    com.yunke.helper.accessibility.n.Y0(v2_6);
                    com.yunke.helper.w0.h(1500);
                    com.yunke.helper.task.a5.c();
                }
                return;
            }
        }
    }

    public static void e()
    {
        if (com.yunke.helper.task.wework.g.d()) {
            com.yunke.rpa.uni.UiObject v0_4 = com.yunke.rpa.api.By.a;
            boolean v1_5 = v0_4.q("EditText").P(100);
            if (v1_5) {
                v1_5.J0("17612256497");
                com.yunke.helper.w0.h(1500);
                com.yunke.rpa.uni.UiObject v0_3 = v0_4.q("TextView").r0("网络查找手机/邮箱").P(100);
                if ((v0_3 != null) && (!v0_3.s())) {
                    com.yunke.helper.accessibility.n.Y0(v0_3);
                    com.yunke.helper.w0.h(1500);
                    com.yunke.helper.task.a5.b();
                }
            }
        }
        return;
    }

    public static void f()
    {
        com.yunke.helper.w0.h(2000);
        com.yunke.rpa.uni.UiObject v2_2 = com.yunke.rpa.api.By.a;
        if (v2_2.S0("想要打开 企业微信").m("TextView").P(100) != null) {
            com.yunke.rpa.uni.UiObject v2_3 = v2_2.R0("允许").m("Button").P(500);
            if (v2_3 != null) {
                v2_3.s();
                com.yunke.helper.w0.h(2000);
            }
        }
        com.yunke.helper.w0.h(2000);
        com.yunke.helper.task.a5.d();
        return;
    }
}
