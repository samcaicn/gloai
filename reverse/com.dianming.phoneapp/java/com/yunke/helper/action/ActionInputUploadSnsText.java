package com.yunke.helper.action;
public class ActionInputUploadSnsText implements com.yunke.helper.action.Action {

    public ActionInputUploadSnsText()
    {
        return;
    }

    private boolean b()
    {
        if ((!"0".equals(com.yunke.helper.task.data.y0.G())) && ((!"1".equals(com.yunke.helper.task.data.y0.G())) && (!"4".equals(com.yunke.helper.task.data.y0.G())))) {
            return 0;
        } else {
            return 1;
        }
    }

    private void c()
    {
        com.yunke.helper.w0.i();
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.T("正在加载");
        if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") != null) || (v1_1 != null)) {
            com.yunke.helper.w0.h(3000);
            android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.T("正在加载");
            if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") != null) || (v0_1 != null)) {
                com.yunke.helper.w0.h(3000);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p7)
    {
        com.yunke.helper.w0.h(1000);
        boolean v7_35 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if ((v7_35) && ("发表".equals(com.yunke.helper.accessibility.n.g0(v7_35)))) {
            if ((!com.yunke.helper.task.data.y0.M()) && (com.yunke.helper.task.data.y0.N())) {
                boolean v7_23 = com.yunke.helper.accessibility.n.T("提醒谁看");
                if (v7_23) {
                    com.yunke.helper.accessibility.n.N0(v7_23);
                    return;
                }
            }
            boolean v7_29 = com.yunke.helper.task.data.y0.x();
            if (((v7_29) && ((!v7_29.isEmpty()) && (!com.yunke.helper.task.data.y0.U()))) || ((com.yunke.helper.task.data.y0.z() != null) && ((!com.yunke.helper.task.data.y0.z().isEmpty()) && (!com.yunke.helper.task.data.y0.U())))) {
                boolean v7_38 = com.yunke.helper.accessibility.n.T("谁可以看");
                if (v7_38) {
                    com.yunke.helper.accessibility.n.N0(v7_38);
                    return;
                }
            }
            if (com.yunke.helper.task.TaskId.assertTaskId(39)) {
                com.yunke.common.utils.b0.s("key_new_wx_task_json", 0);
                com.yunke.util.j.d("ActionInputUploadSnsText----KEY_NEW_WX_TASK_JSON--null");
                int v2_7 = com.yunke.helper.task.data.y0.o();
                if (v2_7 != 0) {
                    com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.N(com.yunke.helper.accessibility.n.I("android.widget.EditText"), com.yunke.helper.util.WechatUI.ID_PUBLISH_EDITTEXT), v2_7.trim());
                    com.yunke.helper.w0.h(3000);
                    if (com.yunke.helper.task.data.y0.O()) {
                        com.yunke.helper.w0.g();
                    }
                }
            } else {
                int v2_13 = com.yunke.helper.accessibility.n.N(com.yunke.helper.accessibility.n.I("android.widget.EditText"), com.yunke.helper.util.WechatUI.ID_PUBLISH_EDITTEXT);
                boolean v3_9 = com.yunke.helper.task.data.y0.o();
                int v4_4 = new StringBuilder();
                v4_4.append("message: ");
                v4_4.append(v3_9);
                com.yunke.util.j.d(v4_4.toString());
                if (!android.text.TextUtils.isEmpty(v3_9)) {
                    com.yunke.helper.w0.h(1000);
                    com.yunke.helper.accessibility.n.C1(v2_13, v3_9.trim());
                    com.yunke.helper.w0.h(1300);
                    com.yunke.util.j.d("输入成功-----");
                    if (com.yunke.helper.task.data.y0.O()) {
                        com.yunke.helper.w0.g();
                    }
                }
            }
            com.yunke.helper.w0.h(1000);
            int v2_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
            if ((v2_2 == 0) || (!com.yunke.helper.task.data.y0.L())) {
                if (com.yunke.util.TaskAutoManager.a.k()) {
                    com.yunke.util.j.c("ActionInputUploadSnsText", "----当前托管，直接点击发送");
                    if (v2_2 != 0) {
                        com.yunke.util.j.c("ActionInputUploadSnsText", "----当前托管，直接点击发送11111");
                        com.yunke.helper.accessibility.n.N0(v2_2);
                    }
                }
            } else {
                com.yunke.util.j.d("----自动发送---");
                if ((!com.yunke.helper.task.TaskId.assertTaskId(42)) && (!com.yunke.helper.task.TaskId.assertTaskId(41))) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(40)) {
                        if (!com.yunke.helper.task.TaskId.assertTaskId(118)) {
                            com.yunke.helper.accessibility.n.N0(v2_2);
                            com.yunke.helper.w0.h(800);
                            if (((com.yunke.helper.task.TaskId.assertTaskId(43)) || ((com.yunke.helper.task.TaskId.assertTaskId(39)) || ((com.yunke.helper.task.TaskId.assertTaskId(35)) || (com.yunke.helper.task.TaskId.assertTaskId(38))))) && (com.yunke.helper.task.data.y0.F() != null)) {
                                boolean v7_13 = com.yunke.helper.task.data.y0.F().getMaterialId();
                                if (v7_13) {
                                    com.yunke.helper.a0.n().p().Z(String.valueOf(v7_13));
                                }
                            }
                            if (((com.yunke.helper.task.TaskId.assertTaskId(43)) || (com.yunke.helper.task.TaskId.assertTaskId(35))) && (com.yunke.helper.task.data.y0.I())) {
                                com.yunke.helper.task.data.y0.M0(1);
                                return;
                            }
                        } else {
                            com.yunke.helper.w0.i();
                            com.yunke.helper.task.data.y0.C0();
                            com.yunke.helper.accessibility.n.N0(v2_2);
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        }
                    } else {
                        com.yunke.helper.task.data.y0.T();
                        com.yunke.helper.task.data.y0.l0();
                        com.yunke.helper.task.data.y0.R0(Boolean.FALSE);
                        if (this.b()) {
                            com.yunke.util.j.c("wxz", "笔记类型的才在这设置值");
                            com.yunke.helper.task.data.y0.K0(1);
                        }
                        com.yunke.helper.task.data.n.e();
                        com.yunke.helper.accessibility.n.N0(v2_2);
                        if (!this.b()) {
                            return;
                        } else {
                            this.c();
                            return;
                        }
                    }
                } else {
                    com.yunke.helper.task.data.n.e();
                    if (!com.yunke.helper.task.data.y0.S()) {
                        com.yunke.helper.accessibility.n.N0(v2_2);
                        if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.C())) {
                            if (com.yunke.helper.task.TaskId.assertTaskId(41)) {
                                com.yunke.helper.w0.h(1000);
                                com.yunke.helper.accessibility.n.L0();
                                com.yunke.helper.w0.h(1000);
                            }
                            com.yunke.helper.task.data.y0.L0(1);
                            return;
                        }
                    } else {
                        com.yunke.helper.task.TaskId.stop();
                    }
                }
            }
            com.yunke.helper.task.TaskId.stop();
        }
        return;
    }
}
