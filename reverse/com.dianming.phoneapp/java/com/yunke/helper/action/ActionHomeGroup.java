package com.yunke.helper.action;
public class ActionHomeGroup implements com.yunke.helper.action.Action {

    public ActionHomeGroup()
    {
        return;
    }

    private void b(com.yunke.util.h p9)
    {
        com.yunke.helper.w0.h(1000);
        com.yunke.util.j.c("wxz", "-----clickGroup----");
        long v0_4 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
        if (v0_4 != 0) {
            p9.b = "";
            int v2_0 = 0;
            while ((v2_0 < v0_4.getChildCount()) && (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.contact.ChatroomContactUI"))) {
                android.view.accessibility.AccessibilityNodeInfo v3_3 = v0_4.getChild(v2_0);
                if (v3_3 != null) {
                    android.view.accessibility.AccessibilityNodeInfo v3_4 = this.c(v3_3);
                    boolean v4_0 = com.yunke.helper.accessibility.n.g0(v3_4);
                    p9.b = v4_0;
                    if ((!android.text.TextUtils.isEmpty(v4_0)) && (!com.yunke.helper.task.data.q.q(v4_0))) {
                        com.yunke.helper.task.data.q.t(v4_0);
                        if (((v2_0 != 0) || (!"群聊".equals(v4_0))) && ((!v4_0.endsWith("个群聊")) && (!com.yunke.helper.task.data.q.o()))) {
                            if (!"0".equals(com.yunke.helper.task.data.q.k())) {
                                if (!"1".equals(com.yunke.helper.task.data.q.k())) {
                                    if (("2".equals(com.yunke.helper.task.data.q.k())) && (!com.yunke.helper.task.data.q.p(v4_0))) {
                                        com.yunke.helper.accessibility.n.N0(v3_4);
                                        com.yunke.util.j.c("wxz", "-----clickGroup----333");
                                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.chatroom.ui.ChatroomInfoUI");
                                        return;
                                    }
                                } else {
                                    if (com.yunke.helper.task.data.q.p(v4_0)) {
                                        com.yunke.helper.accessibility.n.N0(v3_4);
                                        com.yunke.util.j.c("wxz", "-----clickGroup----222");
                                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.chatroom.ui.ChatroomInfoUI");
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.helper.accessibility.n.N0(v3_4);
                                com.yunke.util.j.c("wxz", "-----clickGroup----111");
                                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.chatroom.ui.ChatroomInfoUI");
                                return;
                            }
                        }
                    }
                }
                v2_0++;
            }
        }
        if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p9.c())) {
            com.yunke.helper.task.data.q.y(1);
            com.yunke.util.j.c("wxz", "-----clickGroup--stop--");
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            com.yunke.helper.accessibility.n.z0(v0_4);
            com.yunke.helper.w0.h(1300);
            this.b(p9);
            return;
        }
    }

    private android.view.accessibility.AccessibilityNodeInfo c(android.view.accessibility.AccessibilityNodeInfo p5)
    {
        java.util.Iterator v1_0 = com.yunke.helper.accessibility.n.D(p5, "android.widget.TextView");
        if ((v1_0 != null) && (!v1_0.isEmpty())) {
            java.util.Iterator v1_1 = v1_0.iterator();
            while (v1_1.hasNext()) {
                android.view.accessibility.AccessibilityNodeInfo v2_2 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.next());
                if (!android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v2_2))) {
                    return v2_2;
                }
            }
        }
        int v5_1 = com.yunke.helper.accessibility.n.G(p5, "android.widget.TextView");
        if (android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v5_1))) {
            return 0;
        } else {
            return v5_1;
        }
    }

    private void d(com.yunke.util.h p8)
    {
        long v0_1 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
        if (v0_1 == 0) {
            com.yunke.util.j.c("wxz", "nodeInfosByClassName ====== null");
            return;
        } else {
            p8.b = "";
            com.yunke.util.j.c("wxz", "nodeInfosByClassName != null");
            boolean v2_1 = 0;
            while (v2_1 < v0_1.getChildCount()) {
                String v3_1 = v0_1.getChild(v2_1);
                if (v3_1 != null) {
                    com.yunke.util.j.c("wxz", "child != null");
                    if (v2_1) {
                        String v3_2 = com.yunke.helper.accessibility.n.G(v3_1, "android.widget.TextView");
                        String v4_8 = com.yunke.helper.accessibility.n.g0(v3_2);
                        p8.b = v4_8;
                        if ((v3_2 != null) && (!android.text.TextUtils.isEmpty(v4_8))) {
                            String v3_5 = new StringBuilder();
                            v3_5.append("groupName:");
                            v3_5.append(v4_8);
                            com.yunke.util.j.c("wxz", v3_5.toString());
                            if ((!com.yunke.helper.task.data.w.h(v4_8)) && (!v4_8.contains("个群聊"))) {
                                com.yunke.helper.task.data.w.b(v4_8);
                                com.yunke.helper.task.data.n.e();
                                com.yunke.util.j.c("wxz", "groupName添加");
                            }
                        }
                    } else {
                        String v3_11 = com.yunke.helper.accessibility.n.D(v3_1, "android.widget.TextView");
                        if ((v3_11 != null) && (!v3_11.isEmpty())) {
                            String v3_12 = v3_11.iterator();
                            while (v3_12.hasNext()) {
                                String v4_12 = ((android.view.accessibility.AccessibilityNodeInfo) v3_12.next());
                                String v5_1 = com.yunke.helper.accessibility.n.g0(v4_12);
                                p8.b = v5_1;
                                if ((v4_12 != null) && ((!"群聊".equals(v5_1)) && (!com.yunke.helper.task.data.w.h(v5_1)))) {
                                    com.yunke.helper.task.data.w.b(v5_1);
                                    com.yunke.helper.task.data.n.e();
                                    String v4_4 = new StringBuilder();
                                    v4_4.append("groupName22222添加");
                                    v4_4.append(v5_1);
                                    com.yunke.util.j.c("wxz", v4_4.toString());
                                }
                            }
                        }
                    }
                }
                v2_1++;
            }
            com.yunke.helper.w0.g();
            if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p8.c())) {
                com.yunke.util.j.c("wxz", "node翻页结束-----");
                com.yunke.helper.w0.i();
                com.yunke.common.utils.b0.s("key_wechat_group_name", new com.google.gson.Gson().toJson(com.yunke.helper.task.data.w.n()));
                com.yunke.helper.accessibility.n.L0();
                com.yunke.util.j.c("wxz", "put结束-----");
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                com.yunke.helper.accessibility.n.z0(v0_1);
                com.yunke.util.j.c("wxz", "node翻页-----");
                com.yunke.helper.w0.h(1300);
                this.d(p8);
                return;
            }
        }
    }

    private void e()
    {
        long v0_0 = com.yunke.helper.task.data.q.e();
        if (android.text.TextUtils.isEmpty(v0_0)) {
            com.yunke.helper.task.data.q.y(1);
            com.yunke.helper.accessibility.n.L0();
            com.yunke.util.j.c("wxz", "-----searchGroup--stop---");
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT), v0_0);
            com.yunke.helper.w0.j();
            android.view.accessibility.AccessibilityNodeInfo v2_0 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
            if (v2_0 == null) {
                com.yunke.helper.w0.h(2000);
                v2_0 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
            }
            if (v2_0 != null) {
                String v1_3 = 0;
                while (v1_3 < v2_0.getChildCount()) {
                    android.view.accessibility.AccessibilityNodeInfo v3_2 = com.yunke.helper.accessibility.n.G(v2_0.getChild(v1_3), "android.widget.TextView");
                    long v4_1 = com.yunke.helper.accessibility.n.g0(v3_2);
                    if ((android.text.TextUtils.isEmpty(v4_1)) || (!v0_0.equals(v4_1))) {
                        v1_3++;
                    } else {
                        if (!"0".equals(com.yunke.helper.task.data.q.l())) {
                            com.yunke.helper.w0.h((((long) Integer.parseInt(com.yunke.helper.task.data.q.l())) * 1000));
                        }
                        com.yunke.helper.w0.g();
                        com.yunke.helper.accessibility.n.N0(v3_2);
                        return;
                    }
                }
            }
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.util.j.c("wxz", "ActionHomeGroup-----");
        com.yunke.helper.w0.g();
        if (!com.yunke.helper.task.TaskId.assertTaskId(146)) {
            this.d(new com.yunke.util.h());
            return;
        } else {
            com.yunke.helper.w0.h(1500);
            String v4_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
            if ((v4_2 != null) && ("群聊".equals(com.yunke.helper.accessibility.n.g0(v4_2)))) {
                com.yunke.helper.task.data.q.z(0);
                com.yunke.helper.a0.n().p().U(0);
                if ((!"1".equals(com.yunke.helper.task.data.q.k())) || (!"1".equals(com.yunke.helper.task.data.q.d()))) {
                    this.b(new com.yunke.util.h());
                } else {
                    com.yunke.util.j.c("wxz", "-----搜索指定群组---");
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_FILE_TOP_SEARCH);
                    com.yunke.helper.w0.i();
                    this.e();
                    return;
                }
            }
            return;
        }
    }
}
