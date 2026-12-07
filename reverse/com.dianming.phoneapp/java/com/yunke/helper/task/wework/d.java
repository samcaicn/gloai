package com.yunke.helper.task.wework;
public class d {

    public d()
    {
        return;
    }

    private static void a()
    {
        com.yunke.util.j.d("--clickMiniShare---");
        com.yunke.helper.task.wework.b.A(1000);
        com.yunke.rpa.uni.BySelector v2_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v3_1 = v2_0.q("android.widget.ImageButton").v("更多").P(50);
        if (v3_1 == null) {
            com.yunke.helper.task.wework.c.c(0, "转发小程序异常", com.yunke.helper.task.data.u0.g());
            com.yunke.helper.task.wework.b.b(1);
            return;
        } else {
            com.yunke.util.j.d(" more.oldClicks();");
            v3_1.q0();
            com.yunke.helper.task.wework.b.A(1500);
            com.yunke.rpa.uni.UiObject v11_2 = v2_0.q("TextView").n0("转发").P(50);
            if (v11_2 == null) {
                com.yunke.helper.task.wework.b.A(2000);
                v2_0.f();
                com.yunke.helper.task.wework.b.A(1000);
                v3_1.q0();
                v11_2 = v2_0.q("TextView").n0("转发").P(50);
                com.yunke.helper.task.wework.b.A(1000);
            }
            if (v11_2 == null) {
                com.yunke.helper.task.wework.c.c(0, "小程转发序异常", com.yunke.helper.task.data.u0.g());
                com.yunke.helper.task.wework.b.b(1);
                return;
            } else {
                v11_2.u0().q0();
                com.yunke.helper.task.wework.b.A(1500);
                com.yunke.helper.task.wework.d.c();
                return;
            }
        }
    }

    private static void b(int p4)
    {
        com.yunke.rpa.uni.UiObject v0_1 = new StringBuilder();
        v0_1.append("---clickPermission---count");
        v0_1.append(p4);
        com.yunke.util.j.d(v0_1.toString());
        if (p4 <= 7) {
            com.yunke.helper.task.wework.b.A(2000);
            com.yunke.rpa.uni.UiObject v0_3 = com.yunke.rpa.api.By.a;
            String v1_4 = v0_3.q("Button").n0("允许").P(50);
            if (v1_4 == null) {
                if (v0_3.q("android.widget.ImageButton").v("更多").P(50) == null) {
                    com.yunke.helper.task.wework.d.b((p4 + 1));
                } else {
                    return;
                }
            } else {
                v1_4.q0();
                com.yunke.helper.task.wework.d.b((p4 + 1));
                return;
            }
        }
        return;
    }

    private static void c()
    {
        com.yunke.util.j.d("---clickSearchButton-----");
        int v0_7 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_HOME_TOP_SEARCH);
        if (v0_7 == 0) {
            com.yunke.util.j.d("---小程序转发搜索好友异常--00000");
            com.yunke.helper.task.wework.c.c(0, "小程序转发搜索好友异常", com.yunke.helper.task.data.u0.g());
            com.yunke.helper.task.wework.b.b(1);
            return;
        } else {
            String v1_2 = new android.graphics.Rect();
            v0_7.getBoundsInScreen(v1_2);
            com.yunke.helper.accessibility.n.S0((((float) v1_2.left) - (((float) v1_2.width()) / 1073741824)), (((float) v1_2.top) + (((float) v1_2.height()) / 1073741824)));
            com.yunke.helper.task.wework.b.A(1000);
            com.yunke.helper.task.wework.d.e();
            return;
        }
    }

    private static void d()
    {
        com.yunke.util.j.d("--clickShareBtn();--");
        com.yunke.helper.task.wework.b.A(2000);
        String v2_1 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v4_1 = v2_1.q("TextView").n0("发送").P(50);
        if (v4_1 == null) {
            com.yunke.helper.task.wework.b.A(2000);
            v4_1 = v2_1.q("TextView").n0("发送").P(50);
        }
        if (v4_1 == null) {
            com.yunke.util.j.d("---小程序转发搜索好友异常--44444");
            com.yunke.helper.task.wework.c.c(0, "小程序转发搜索好友异常", com.yunke.helper.task.data.u0.g());
            com.yunke.helper.task.wework.b.b(1);
            return;
        } else {
            v4_1.q0();
            com.yunke.helper.task.wework.c.c(1, "", com.yunke.helper.task.data.u0.g());
            com.yunke.helper.task.wework.b.A(1000);
            v2_1.f();
            return;
        }
    }

    private static void e()
    {
        com.yunke.util.j.d("---searchFriends---");
        String v0_1 = com.yunke.rpa.api.By.a;
        String v2_0 = v0_1.q("EditText").P(50);
        if (v2_0 == null) {
            com.yunke.helper.task.wework.b.A(2000);
            v2_0 = v0_1.q("EditText").P(50);
        }
        if (v2_0 != null) {
            v2_0.J0(com.yunke.helper.task.data.u0.j());
            com.yunke.helper.task.wework.b.A(2000);
        }
        String v2_2 = v0_1.q("ListView").P(50);
        if (v2_2 == null) {
            com.yunke.helper.task.wework.b.A(2000);
            v2_2 = v0_1.q("ListView").P(50);
        }
        if (v2_2 == null) {
            com.yunke.util.j.d("---小程序转发搜索好友异常--22222");
            com.yunke.helper.task.wework.c.c(0, "小程序转发搜索好友异常", com.yunke.helper.task.data.u0.g());
            v0_1.f();
            com.yunke.helper.task.wework.b.A(500);
            v0_1.f();
            return;
        } else {
            String v2_9 = v0_1.q("TextView").n0(com.yunke.helper.task.data.u0.j()).P(100);
            if (v2_9 == null) {
                com.yunke.util.j.d("---小程序转发搜索好友异常--33333");
                com.yunke.helper.task.wework.c.c(0, "小程序转发搜索好友异常", com.yunke.helper.task.data.u0.g());
                v0_1.f();
                com.yunke.helper.task.wework.b.A(500);
                v0_1.f();
                return;
            } else {
                com.yunke.util.j.d("---one != null---");
                v2_9.q0();
                com.yunke.helper.task.wework.b.A(2000);
                com.yunke.helper.task.wework.d.d();
                return;
            }
        }
    }

    public static void f()
    {
        com.yunke.util.j.d("---WeWorkShareMiniCard---staert");
        com.yunke.helper.task.wework.b.A(3000);
        String v2_1 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_ADDRESS_SEARCH);
        if (v2_1 == null) {
            com.yunke.helper.task.wework.b.A(1500);
            v2_1 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_ADDRESS_SEARCH);
        }
        if (v2_1 != null) {
            v2_1.q0();
            com.yunke.util.j.d("--点击通讯录");
            com.yunke.helper.task.wework.b.A(1500);
            String v2_4 = com.yunke.helper.task.wework.b.u(com.yunke.helper.task.data.u0.l());
            if (v2_4 == null) {
                com.yunke.helper.task.wework.c.c(0, "搜索小程序异常", com.yunke.helper.task.data.u0.g());
                com.yunke.helper.task.wework.b.b(1);
            } else {
                com.yunke.util.j.d("--点击搜索内容");
                v2_4.q0();
                com.yunke.helper.task.wework.b.A(3000);
                com.yunke.helper.task.wework.b.w(com.yunke.helper.task.data.u0.e());
                com.yunke.util.j.d("--输入短链--");
                com.yunke.helper.task.wework.b.A(3000);
                String v2_10 = com.yunke.rpa.api.By.a.R0(com.yunke.helper.task.data.u0.e()).P(50);
                if (v2_10 == null) {
                    com.yunke.helper.task.wework.c.c(0, "发送小程序异常", com.yunke.helper.task.data.u0.g());
                    com.yunke.helper.task.wework.b.b(1);
                    return;
                } else {
                    com.yunke.helper.accessibility.n.Y0(v2_10);
                    com.yunke.util.j.d("--查找点击短链--");
                    com.yunke.helper.task.wework.b.A(3000);
                    com.yunke.helper.task.wework.d.b(1);
                    com.yunke.helper.task.wework.d.a();
                    return;
                }
            }
        }
        return;
    }
}
