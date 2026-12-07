package com.yunke.helper.task.wework;
public class a {
    private static int a;

    public a()
    {
        return;
    }

    public static void a(int p2)
    {
        if (p2 < 25) {
            if (com.yunke.helper.task.wework.g.a()) {
                com.yunke.helper.task.wework.a.d();
                return;
            } else {
                com.yunke.util.j.d("当前不是首页，去返回---");
                com.yunke.helper.w0.h(1000);
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.task.wework.a.a(p2);
                return;
            }
        } else {
            com.yunke.util.j.d("返回了25次还没开始，直接结束吧");
            com.yunke.helper.task.TaskId.stopWeWork("请手动返回企业微信首页");
            return;
        }
    }

    public static void b()
    {
        com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---clickAddFriendBtn---");
        if (!com.yunke.helper.task.wework.g.f()) {
            if (!com.yunke.helper.task.wework.g.c()) {
                com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---重试三次---");
                if (com.yunke.helper.task.wework.a.a > 3) {
                    com.yunke.helper.task.wework.a.m();
                    return;
                } else {
                    com.yunke.helper.w0.h(1500);
                    com.yunke.helper.task.wework.a.a = (com.yunke.helper.task.wework.a.a + 1);
                    com.yunke.helper.task.wework.a.b();
                    return;
                }
            } else {
                com.yunke.helper.task.wework.a.h();
                return;
            }
        } else {
            int v0_8 = com.yunke.rpa.api.By.a.q("TextView").n0("对方同时使用微信和企业微信").P(100);
            if (v0_8 == 0) {
                com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---对方同时使用微信和企业微信---??????");
                return;
            } else {
                com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---对方同时使用微信和企业微信---");
                com.yunke.helper.w0.h(1500);
                float v4_5 = new android.graphics.Rect();
                v0_8.getBoundsInScreen(v4_5);
                com.yunke.helper.accessibility.n.S0(((float) (v4_5.left + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 50))), ((float) (v4_5.bottom + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 80))));
                com.yunke.helper.w0.h(1500);
                if (!com.yunke.helper.task.wework.g.c()) {
                    com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---个人信息失败，结束任务---");
                    com.yunke.helper.task.wework.a.m();
                    return;
                } else {
                    com.yunke.helper.task.wework.a.h();
                    return;
                }
            }
        }
    }

    public static void c()
    {
        if (!com.yunke.helper.task.wework.g.b()) {
            if (com.yunke.helper.task.wework.a.a > 3) {
                com.yunke.helper.task.TaskId.stopWeWork("执行完毕");
                return;
            } else {
                com.yunke.helper.w0.h(1500);
                com.yunke.helper.task.wework.a.a = (com.yunke.helper.task.wework.a.a + 1);
                com.yunke.helper.task.wework.a.c();
                return;
            }
        } else {
            int v0_3 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v4_2 = v0_3.q("TextView").n0("搜索客户手机号添加").P(100);
            if (v4_2 == null) {
                v4_2 = v0_3.q("TextView").n0("搜索手机号添加").P(100);
            }
            if (v4_2 != null) {
                com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---搜索客户手机号添加---");
                com.yunke.helper.accessibility.n.Y0(v4_2);
                com.yunke.helper.w0.h(1500);
                com.yunke.helper.task.wework.a.a = 0;
                com.yunke.helper.task.wework.a.e();
            }
            return;
        }
    }

    public static void d()
    {
        com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---clickMainSearch");
        String v0_7 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_MAIN_BUTTOM);
        if (v0_7 != null) {
            String v0_1 = v0_7.N(com.yunke.rpa.api.By.a.q("TextView").n0("消息"));
            if (v0_1 != null) {
                com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---text(消息");
                if (!v0_1.s()) {
                    com.yunke.helper.accessibility.n.Y0(v0_1);
                }
                com.yunke.helper.w0.h(800);
            }
        }
        String v0_3 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_HOME_TOP_SEARCH);
        if (v0_3 == null) {
            com.yunke.helper.task.TaskId.stopWeWork("执行异常，请联系管理员");
            return;
        } else {
            com.yunke.helper.task.wework.a.j();
            com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---one != null");
            if (!v0_3.s()) {
                com.yunke.helper.accessibility.n.Y0(v0_3);
            }
            com.yunke.helper.w0.h(1500);
            String v0_5 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v6_2 = v0_5.q("ListView").P(100);
            if (v6_2 == null) {
                com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---没有找到加微信");
                com.yunke.helper.task.TaskId.stopWeWork("执行异常，请联系管理员");
                return;
            } else {
                com.yunke.rpa.uni.UiObject v3_8 = v6_2.N(v0_5.q("TextView").r0("添加"));
                if (v3_8 == null) {
                    com.yunke.util.j.c("wxz", "viewOne == null--加微信");
                    v3_8 = v6_2.N(v0_5.q("TextView").n0("加微信"));
                }
                if (v3_8 == null) {
                    com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---viewOne.NULLL---");
                    return;
                } else {
                    com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---添加---");
                    com.yunke.helper.accessibility.n.Y0(v3_8);
                    com.yunke.helper.w0.h(1500);
                    com.yunke.helper.task.wework.a.a = 0;
                    com.yunke.helper.task.wework.a.c();
                    return;
                }
            }
        }
    }

    public static void e()
    {
        if (!com.yunke.helper.task.wework.g.d()) {
            if (com.yunke.helper.task.wework.a.a > 3) {
                com.yunke.helper.task.TaskId.stopWeWork("执行完毕");
                return;
            } else {
                com.yunke.helper.w0.h(1500);
                com.yunke.helper.task.wework.a.a = (com.yunke.helper.task.wework.a.a + 1);
                com.yunke.helper.task.wework.a.e();
                return;
            }
        } else {
            int v0_3 = com.yunke.helper.task.data.a.e();
            if ((v0_3 == 0) || (android.text.TextUtils.isEmpty(v0_3.getFriendKey()))) {
                com.yunke.helper.task.TaskId.stopWeWork("执行完毕");
                return;
            } else {
                int v0_6 = com.yunke.rpa.api.By.a;
                boolean v1_3 = v0_6.q("EditText").P(100);
                if (v1_3) {
                    String v6_2 = com.yunke.helper.task.data.a.b.getFriendKey().trim();
                    com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---输入手机好中---");
                    v1_3.J0(v6_2);
                    com.yunke.helper.w0.h(1500);
                    int v0_10 = v0_6.q("TextView").r0("网络查找手机/邮箱").P(100);
                    if (v0_10 != 0) {
                        com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---网络查找手机/邮箱---");
                        if (!v0_10.s()) {
                            com.yunke.helper.accessibility.n.Y0(v0_10);
                            com.yunke.helper.w0.h(1500);
                            com.yunke.helper.task.wework.a.a = 0;
                            com.yunke.helper.task.wework.a.b();
                        }
                    }
                }
                return;
            }
        }
    }

    public static boolean f()
    {
        if ((!com.yunke.helper.task.wework.g.a()) && (com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_CHATTING_BACK_BUTTON) == null)) {
            return 0;
        } else {
            return 1;
        }
    }

    private static void g()
    {
        if (com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_CHATTING_BACK_BUTTON) != null) {
            com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---成功发送了");
            return;
        } else {
            com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---还在发送中");
            com.yunke.helper.w0.h(1000);
            com.yunke.helper.task.wework.a.g();
            return;
        }
    }

    public static void h()
    {
        com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---personalInformation---");
        String v0_4 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v3_0 = v0_4.q("TextView").n0("添加为联系人").P(100);
        if (v3_0 == null) {
            String v0_3 = v0_4.q("TextView").n0("发消息").P(100);
            if (v0_3 != null) {
                com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---发消息---");
                if (!com.yunke.helper.task.data.a.B()) {
                    com.yunke.helper.task.wework.a.m();
                } else {
                    if (!v0_3.s()) {
                        com.yunke.helper.accessibility.n.Y0(v0_3);
                    }
                    com.yunke.helper.task.TaskId.stopWeWork("执行完毕");
                    return;
                }
            }
            return;
        } else {
            com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---添加为联系人---");
            if (!v3_0.s()) {
                com.yunke.helper.accessibility.n.Y0(v3_0);
            }
            com.yunke.helper.w0.h(1500);
            com.yunke.helper.task.wework.a.i();
            return;
        }
    }

    public static void i()
    {
        com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---sendValidationMessagesUi---");
        long v0_1 = com.yunke.rpa.api.By.a.q("TextView").n0("发送添加邀请").P(100);
        if (v0_1 != 0) {
            com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---发送添加邀请---");
            if (!v0_1.s()) {
                com.yunke.helper.accessibility.n.Y0(v0_1);
            }
            com.yunke.helper.task.wework.a.g();
            com.yunke.helper.w0.h(1000);
            com.yunke.helper.task.wework.a.m();
        }
        return;
    }

    private static void j()
    {
        if (("1".equals(com.yunke.helper.task.data.a.t())) && (!com.yunke.helper.a0.n().p().W("function_cover_phone_jd"))) {
            com.yunke.helper.a0.n().p().T(1);
            com.yunke.helper.w0.i();
        }
        return;
    }

    private static void k(int p2)
    {
        if (p2 <= 15) {
            com.yunke.helper.w0.h(1000);
            com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---等待一秒，接着查看");
            if (com.yunke.helper.task.wework.g.a()) {
                com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---当前首页点击search");
                com.yunke.helper.task.wework.a.d();
            } else {
                com.yunke.helper.task.wework.a.k(p2);
                return;
            }
        }
        return;
    }

    public static void l()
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
        if (com.yunke.helper.task.wework.a.f()) {
            com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---不是第一次进来，直接看是否是首页");
            com.yunke.helper.task.wework.a.a(0);
            return;
        } else {
            com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---当前是第一次进来，需要等待");
            com.yunke.helper.task.wework.a.k(1);
            return;
        }
    }

    public static void m()
    {
        com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---stopBackWeWorkMain");
        com.yunke.helper.accessibility.n.L0();
        com.yunke.helper.w0.h(1000);
        com.yunke.helper.accessibility.n.L0();
        com.yunke.helper.w0.h(1000);
        com.yunke.helper.accessibility.n.L0();
        com.yunke.helper.w0.h(1000);
        com.yunke.helper.accessibility.n.L0();
        com.yunke.helper.task.TaskId.stopWeWork("执行完毕");
        return;
    }
}
