package com.yunke.helper.action;
public class ActionSearchTargetOfShareLink implements com.yunke.helper.action.Action {

    public ActionSearchTargetOfShareLink()
    {
        return;
    }

    private void b(String p7, String p8, int p9)
    {
        long v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND);
        if (v0_2 != 0) {
            int v1_0 = 0;
            while (v1_0 < v0_2.getChildCount()) {
                boolean v2_0 = v0_2.getChild(v1_0);
                android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.S(v2_0, "更多联系人");
                boolean v2_1 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                String v4_1 = com.yunke.helper.accessibility.n.g0(v2_1);
                if ((!v2_1) || ((android.text.TextUtils.isEmpty(v4_1)) || (!p7.equals(v4_1)))) {
                    if (v3_1 == null) {
                        if (v1_0 == (v0_2.getChildCount() - 1)) {
                            if (!v4_1.equals(p8)) {
                                p8 = v4_1;
                            } else {
                                p9++;
                            }
                        }
                        v1_0++;
                    } else {
                        com.yunke.helper.accessibility.n.N0(v3_1);
                        com.yunke.helper.w0.j();
                        return;
                    }
                } else {
                    com.yunke.helper.accessibility.n.N0(v2_1);
                    return;
                }
            }
            if (p9 < 2) {
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.helper.w0.h(1300);
                this.b(p7, p8, p9);
            } else {
                com.yunke.helper.task.TaskId.stop("请手动添加文件传输助手");
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        if ((!com.yunke.helper.task.TaskId.assertTaskId(119)) && (!com.yunke.helper.task.TaskId.assertTaskId(122))) {
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("搜索"));
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT), com.yunke.helper.task.data.e0.a);
            com.yunke.helper.w0.i();
            float v8_29 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD).iterator();
            while (v8_29.hasNext()) {
                float v0_13 = ((android.view.accessibility.AccessibilityNodeInfo) v8_29.next());
                if (android.text.TextUtils.equals(com.yunke.helper.accessibility.n.g0(v0_13), com.yunke.helper.task.data.e0.a)) {
                    com.yunke.helper.accessibility.n.N0(v0_13);
                    com.yunke.helper.w0.i();
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                    com.yunke.helper.w0.i();
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                    break;
                }
            }
            if (com.yunke.helper.task.TaskId.assertTaskId(97)) {
                float v8_35 = new java.util.ArrayList();
                v8_35.add(com.yunke.helper.task.data.w.j());
                com.yunke.helper.a0.n().p().I(com.yunke.helper.task.TaskId.get().mTaskKey, v8_35, com.yunke.helper.task.data.e0.a);
            }
            if (com.yunke.helper.task.TaskId.assertTaskId(71)) {
                com.yunke.helper.task.TaskId.stop();
                return;
            }
        } else {
            com.yunke.helper.w0.h(2000);
            if (!com.yunke.helper.task.data.d.h()) {
                if (com.yunke.helper.task.data.d.k()) {
                    com.yunke.helper.w0.j();
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    return;
                } else {
                    com.yunke.helper.w0.g();
                    float v8_44 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    if (v8_44 == 0) {
                        com.yunke.helper.w0.j();
                        v8_44 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    }
                    if (v8_44 == 0) {
                        v8_44 = com.yunke.helper.accessibility.n.C("android.widget.TextView", "多选");
                    }
                    if (v8_44 != 0) {
                        String v4_1 = com.yunke.helper.accessibility.n.g0(v8_44);
                        if ((android.text.TextUtils.isEmpty(v4_1)) || ((!"多选".equals(v4_1.trim())) && (!"单选".equals(v4_1.trim())))) {
                            if ((!android.text.TextUtils.isEmpty(v4_1)) && (v4_1.trim().contains("发送"))) {
                                com.yunke.helper.accessibility.n.N0(v8_44);
                            }
                        } else {
                            if ("多选".equals(v4_1.trim())) {
                                com.yunke.helper.accessibility.n.N0(v8_44);
                                com.yunke.helper.w0.i();
                            }
                            com.yunke.helper.a0.n().p().o("fl_window_task_cancel");
                            com.yunke.helper.a0.n().p().p0(0);
                            com.yunke.helper.w0.h(2000);
                            float v8_8 = com.yunke.helper.accessibility.n.T("从通讯录选择");
                            if (v8_8 == 0) {
                                v8_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SHARE_CHOOSE_ADDRESS_BOOK_TEXT);
                            }
                            if (v8_8 != 0) {
                                float v8_10 = com.yunke.helper.accessibility.n.j0(v8_8);
                                com.yunke.helper.accessibility.n.S0(((float) v8_10.centerX()), ((float) (v8_10.bottom - (v8_10.height() / 3))));
                                return;
                            }
                        }
                    }
                }
            } else {
                com.yunke.helper.w0.i();
                if (!com.yunke.helper.task.data.d.j()) {
                    float v8_16 = com.yunke.helper.accessibility.n.T("搜索");
                    com.yunke.helper.w0.g();
                    if (v8_16 == 0) {
                        com.yunke.helper.w0.j();
                        v8_16 = com.yunke.helper.accessibility.n.T("搜索");
                    }
                    if (v8_16 != 0) {
                        com.yunke.helper.accessibility.n.N0(v8_16);
                        com.yunke.helper.w0.i();
                        com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT), "文件传输助手");
                        com.yunke.helper.w0.i();
                        this.b("文件传输助手", "", 0);
                        com.yunke.helper.w0.j();
                        float v8_21 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                        if (v8_21 != 0) {
                            com.yunke.helper.accessibility.n.N0(v8_21);
                            com.yunke.helper.w0.i();
                            float v8_24 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON), "留在微信");
                            if (v8_24 != 0) {
                                com.yunke.helper.accessibility.n.N0(v8_24);
                                com.yunke.helper.task.data.d.r(1);
                                return;
                            }
                        }
                    }
                } else {
                    return;
                }
            }
        }
        return;
    }
}
