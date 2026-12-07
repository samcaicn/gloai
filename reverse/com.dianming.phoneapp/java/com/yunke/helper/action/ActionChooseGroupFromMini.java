package com.yunke.helper.action;
public class ActionChooseGroupFromMini implements com.yunke.helper.action.Action {

    public ActionChooseGroupFromMini()
    {
        return;
    }

    private boolean b(String p6)
    {
        int v1 = 0;
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.o.j())) {
            return 0;
        } else {
            String[] v0_1 = com.yunke.helper.task.data.o.j().split(",");
            int v3 = 0;
            while (v1 < v0_1.length) {
                if (v0_1[v1].equals(p6)) {
                    v3 = 1;
                }
                v1++;
            }
            return v3;
        }
    }

    private void c(android.view.accessibility.AccessibilityNodeInfo p17, int p18, boolean p19, String p20, int p21)
    {
        com.yunke.util.j.c("wxz", "----进入--scrollChooseGroup");
        boolean v5_6 = "";
        int v7_0 = 0;
        int v3_0 = p18;
        while ((p17 != null) && (v7_0 < p17.getChildCount())) {
            boolean v5_0 = p17.getChild(v7_0);
            long v11_1 = com.yunke.helper.accessibility.n.N(v5_0, com.yunke.helper.util.WechatUI.ID_FRIEND_CHOOSE_BOX);
            String v12_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v5_0, com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_ITEM_GROUP_NAME));
            if (android.text.TextUtils.isEmpty(v12_2)) {
                if ((v3_0 <= 0) && ((com.yunke.helper.task.TaskId.assertTaskId(60)) || ((com.yunke.helper.task.TaskId.assertTaskId(61)) || (com.yunke.helper.task.TaskId.assertTaskId(104))))) {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    com.yunke.util.j.c("wxz", "----本次选够了----");
                    return;
                }
            } else {
                if (com.yunke.helper.task.data.o0.d()) {
                    boolean v13_2 = com.yunke.helper.task.data.o.k();
                    v13_2.getClass();
                    int v14 = -1;
                    switch (v13_2.hashCode()) {
                        case 48:
                            if (v13_2.equals("0")) {
                                v14 = 0;
                            } else {
                            }
                        case 49:
                            if (v13_2.equals("1")) {
                                v14 = 1;
                            } else {
                            }
                            break;
                        case 50:
                            if (v13_2.equals("2")) {
                                v14 = 2;
                            } else {
                            }
                            break;
                        default:
                    }
                    switch (v14) {
                        case 0:
                            if (com.yunke.helper.task.data.o.e(v12_2)) {
                            } else {
                                com.yunke.helper.task.data.o.a(v12_2);
                                if (((!com.yunke.helper.task.TaskId.assertTaskId(61)) && (!com.yunke.helper.task.TaskId.assertTaskId(104))) || (v11_1 != 0)) {
                                    com.yunke.helper.accessibility.n.N0(v11_1);
                                    v3_0 = Math.max(0, (v3_0 - 1));
                                    com.yunke.helper.task.data.o0.a();
                                    com.yunke.helper.task.data.n.e();
                                    com.yunke.helper.w0.g();
                                } else {
                                    com.yunke.helper.accessibility.n.N0(v5_0);
                                    return;
                                }
                            }
                        case 1:
                            if (com.yunke.helper.task.data.o.e(v12_2)) {
                            } else {
                                com.yunke.helper.task.data.o.a(v12_2);
                                if (!this.b(v12_2)) {
                                } else {
                                    if (((!com.yunke.helper.task.TaskId.assertTaskId(61)) && (!com.yunke.helper.task.TaskId.assertTaskId(104))) || (v11_1 != 0)) {
                                        com.yunke.helper.accessibility.n.N0(v11_1);
                                        v3_0 = Math.max(0, (v3_0 - 1));
                                        com.yunke.helper.task.data.o0.a();
                                        com.yunke.helper.task.data.n.e();
                                        com.yunke.helper.w0.g();
                                    } else {
                                        com.yunke.helper.accessibility.n.N0(v5_0);
                                        return;
                                    }
                                }
                            }
                        case 2:
                            if (com.yunke.helper.task.data.o.e(v12_2)) {
                            } else {
                                com.yunke.helper.task.data.o.a(v12_2);
                                if (this.b(v12_2)) {
                                } else {
                                    if (((!com.yunke.helper.task.TaskId.assertTaskId(61)) && (!com.yunke.helper.task.TaskId.assertTaskId(104))) || (v11_1 != 0)) {
                                        com.yunke.helper.accessibility.n.N0(v11_1);
                                        v3_0 = Math.max(0, (v3_0 - 1));
                                        com.yunke.helper.task.data.o0.a();
                                        com.yunke.helper.task.data.n.e();
                                        com.yunke.helper.w0.g();
                                    } else {
                                        com.yunke.helper.accessibility.n.N0(v5_0);
                                        return;
                                    }
                                }
                            }
                        default:
                    }
                    com.yunke.helper.w0.g();
                } else {
                    if (!com.yunke.helper.task.data.o.e(v12_2)) {
                        com.yunke.helper.task.data.o.a(v12_2);
                    }
                    com.yunke.util.j.c("wxz", "----continue----");
                }
            }
            v7_0++;
            v5_6 = v12_2;
        }
        String v4_3;
        if (!v5_6.equals(p20)) {
            v4_3 = p21;
        } else {
            v4_3 = (p21 + 1);
        }
        if ((v3_0 == 0) || (!com.yunke.helper.task.TaskId.assertTaskId(60))) {
            boolean v5_7 = v4_3;
            String v4_4 = v5_6;
            String v0_2 = 1;
            boolean v2_2 = v3_0;
        } else {
            if (v4_3 >= 3) {
                v5_7 = v4_3;
                v4_4 = v5_6;
                v0_2 = 1;
                v2_2 = v3_0;
                if (v2_2 != 9) {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    com.yunke.helper.task.data.o.E();
                } else {
                    com.yunke.helper.accessibility.n.L0();
                    com.yunke.helper.task.data.o0.K(1);
                    com.yunke.helper.task.TaskId.stop();
                }
            } else {
                com.yunke.helper.accessibility.n.z0(p17);
                com.yunke.helper.w0.h(1300);
                this.c(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP), v3_0, p19, v5_6, v4_3);
                return;
            }
        }
        if ((com.yunke.helper.task.TaskId.assertTaskId(61)) || (com.yunke.helper.task.TaskId.assertTaskId(104))) {
            if (v2_2 != 9) {
                if (v5_7 >= 3) {
                    com.yunke.util.j.c("wxz", "----当前没选够，无法滑动了，尝试重新滑动----");
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    com.yunke.helper.task.data.o.E();
                    return;
                } else {
                    com.yunke.helper.accessibility.n.z0(p17);
                    com.yunke.helper.w0.h(1300);
                    this.c(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP), v2_2, p19, v4_4, v5_7);
                    com.yunke.util.j.c("wxz", "----当前没选够，接着滑动----");
                    return;
                }
            } else {
                if (!p19) {
                    if (v5_7 >= 3) {
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.task.data.o0.K(v0_2);
                        com.yunke.util.j.c("wxz", "----没数据了停止任务----");
                        com.yunke.helper.task.TaskId.stop();
                    } else {
                        com.yunke.helper.accessibility.n.z0(p17);
                        com.yunke.helper.w0.h(1300);
                        this.c(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP), v2_2, 0, v4_4, v5_7);
                        com.yunke.util.j.c("wxz", "----滑动下一页数据----");
                        return;
                    }
                }
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p7)
    {
        com.yunke.util.j.c("wxz", "----进入--ActionChooseGroupFromMini");
        this.c(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_FROM_SEND_GROUP), 9, 0, "", 0);
        com.yunke.helper.task.data.o.w();
        com.yunke.helper.w0.h(((long) (com.yunke.helper.action.SayHelloMem.r() * 1000)));
        return;
    }
}
