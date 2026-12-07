package com.yunke.helper.action;
public class ActionChooseCountLabelFriend implements com.yunke.helper.action.Action {

    public ActionChooseCountLabelFriend()
    {
        return;
    }

    private void b(String p7, int p8)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 != null) {
            String v1_1 = "";
            long v2_1 = 0;
            while (v2_1 < v0_1.getChildCount()) {
                String v1_0 = v0_1.getChild(v2_1);
                String v3_1 = com.yunke.helper.accessibility.n.N(v1_0, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                long v4_1 = com.yunke.helper.accessibility.n.N(v1_0, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                String v3_2 = com.yunke.helper.accessibility.n.g0(v3_1);
                if ((!android.text.TextUtils.isEmpty(v3_2)) && ((v4_1 != 0) && (!v4_1.isChecked()))) {
                    com.yunke.helper.accessibility.n.N0(v1_0);
                    com.yunke.helper.w0.h(1000);
                }
                v2_1++;
                v1_1 = v3_2;
            }
            if (p8 >= 3) {
                android.view.accessibility.AccessibilityNodeInfo v7_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                if (v7_2 != null) {
                    if (!v7_2.isEnabled()) {
                        com.yunke.helper.accessibility.n.L0();
                    } else {
                        com.yunke.helper.accessibility.n.N0(v7_2);
                        return;
                    }
                }
            } else {
                if (v1_1.equals(p7)) {
                    p8++;
                }
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                this.b(v1_1, p8);
                return;
            }
        }
        return;
    }

    private boolean c()
    {
        int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if ((v0_2 == 0) || (!v0_2.isEnabled())) {
            return 0;
        } else {
            com.yunke.helper.accessibility.n.N0(v0_2);
            return 1;
        }
    }

    private void d(String p8, int p9)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 != 0) {
            int v2_1 = "";
            int v3_2 = 0;
            while (v3_2 < v0_1.getChildCount()) {
                int v2_0 = v0_1.getChild(v3_2);
                int v4_3 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD));
                if (!android.text.TextUtils.isEmpty(v4_3)) {
                    if (!com.yunke.helper.task.data.j.t(v4_3)) {
                        com.yunke.helper.task.data.j.c(v4_3);
                        if (com.yunke.helper.task.data.j.r() <= 0) {
                            com.yunke.helper.accessibility.n.N0(v2_0);
                            com.yunke.helper.task.data.j.a();
                            com.yunke.helper.task.data.j.b();
                            com.yunke.helper.task.data.n.e();
                            com.yunke.helper.w0.h(1000);
                        } else {
                            com.yunke.helper.task.data.j.G();
                            v3_2++;
                            v2_1 = v4_3;
                        }
                    }
                    if (com.yunke.helper.task.data.j.e() == 9) {
                        com.yunke.helper.task.data.j.F(1);
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                        return;
                    }
                }
            }
            if ((p9 >= 3) || (v0_1.getChildCount() <= 4)) {
                com.yunke.helper.task.data.j.g(0);
                String v8_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                if ((v8_2 == null) || (!v8_2.isEnabled())) {
                    com.yunke.helper.accessibility.n.L0();
                } else {
                    com.yunke.helper.accessibility.n.N0(v8_2);
                    return;
                }
            } else {
                if (v2_1.equals(p8)) {
                    p9++;
                }
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                this.d(v2_1, p9);
                return;
            }
        }
        return;
    }

    private void e(String p7, int p8)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 != null) {
            String v1_0 = "";
            long v2_3 = 0;
            while ((v2_3 < v0_1.getChildCount()) && (com.yunke.helper.task.data.d.e() > 0)) {
                String v1_1 = v0_1.getChild(v2_3);
                String v3_3 = com.yunke.helper.accessibility.n.N(v1_1, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                long v4_1 = com.yunke.helper.accessibility.n.N(v1_1, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                String v3_4 = com.yunke.helper.accessibility.n.g0(v3_3);
                if ((!android.text.TextUtils.isEmpty(v3_4)) && ((v4_1 != 0) && (!com.yunke.helper.task.data.d.o(v3_4)))) {
                    com.yunke.helper.task.data.d.a(v3_4);
                    if (!v4_1.isChecked()) {
                        com.yunke.helper.accessibility.n.N0(v1_1);
                        com.yunke.helper.task.data.d.u();
                        com.yunke.helper.w0.h(1000);
                    }
                }
                v2_3++;
                v1_0 = v3_4;
            }
            if (com.yunke.helper.task.data.d.e() <= 0) {
                com.yunke.helper.task.data.d.s(1);
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
            } else {
                if (p8 >= 3) {
                    com.yunke.helper.task.data.d.n();
                    android.view.accessibility.AccessibilityNodeInfo v7_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    if (v7_3 != null) {
                        if (!v7_3.isEnabled()) {
                            com.yunke.helper.accessibility.n.L0();
                            return;
                        } else {
                            com.yunke.helper.task.data.d.s(1);
                            com.yunke.helper.accessibility.n.N0(v7_3);
                            return;
                        }
                    }
                } else {
                    if (v1_0.equals(p7)) {
                        p8++;
                    }
                    com.yunke.helper.accessibility.n.z0(v0_1);
                    com.yunke.helper.w0.h(1300);
                    this.e(v1_0, p8);
                    return;
                }
            }
        }
        return;
    }

    private void f(String p8, int p9)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_1 != null) {
            boolean v1_2 = "";
            long v2_1 = 0;
            while (v2_1 < v0_1.getChildCount()) {
                boolean v1_0 = v0_1.getChild(v2_1);
                int v3_1 = com.yunke.helper.accessibility.n.N(v1_0, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                boolean v1_1 = com.yunke.helper.accessibility.n.N(v1_0, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
                String v4_1 = com.yunke.helper.accessibility.n.g0(v3_1);
                if ((!android.text.TextUtils.isEmpty(v4_1)) && ((v1_1) && (!com.yunke.helper.task.data.o.e(v4_1)))) {
                    com.yunke.helper.task.data.o.a(v4_1);
                    if ((!v1_1.isChecked()) && (com.yunke.helper.task.data.o.x())) {
                        com.yunke.helper.accessibility.n.N0(v3_1);
                        com.yunke.helper.task.data.o.d();
                        com.yunke.helper.task.data.o0.a();
                        com.yunke.helper.task.data.n.e();
                        com.yunke.helper.task.data.o.l();
                        com.yunke.helper.w0.h(1000);
                    }
                }
                if (com.yunke.helper.task.data.o.l() < 9) {
                    v2_1++;
                    v1_2 = v4_1;
                } else {
                    if (!this.c()) {
                        com.yunke.helper.task.TaskId.stop();
                        return;
                    }
                }
            }
            if (p9 >= 3) {
                com.yunke.helper.task.data.o.O();
                if (!this.c()) {
                    com.yunke.helper.accessibility.n.L0();
                }
            } else {
                if (v1_2.equals(p8)) {
                    p9++;
                }
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.helper.w0.h(1300);
                this.f(v1_2, p9);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.h(3000);
        if ((!com.yunke.helper.task.TaskId.assertTaskId(136)) && (!com.yunke.helper.task.TaskId.assertTaskId(148))) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(40)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(53)) {
                    this.e("", 0);
                    return;
                } else {
                    com.yunke.helper.task.data.o.l();
                    this.f("", 0);
                    return;
                }
            } else {
                this.b("", 0);
                return;
            }
        } else {
            this.d("", 0);
            return;
        }
    }
}
