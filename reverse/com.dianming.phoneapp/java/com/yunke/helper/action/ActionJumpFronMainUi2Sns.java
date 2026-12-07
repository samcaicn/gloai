package com.yunke.helper.action;
public class ActionJumpFronMainUi2Sns implements com.yunke.helper.action.Action {

    public ActionJumpFronMainUi2Sns()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p9)
    {
        com.yunke.util.j.d("--ActionJumpFronMainUi2Sns-----");
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI")) {
            com.yunke.util.j.d("--ActionJumpFronMainUi2Sns-----当前是朋友圈界面---界面异常---");
        }
        int v2 = 0;
        if (!com.yunke.helper.task.TaskId.assertTaskId(40)) {
            com.yunke.util.j.d("--ActionJumpFronMainUi2Sns-----22222");
            if ((!com.yunke.helper.task.TaskId.assertTaskId(68)) || (com.yunke.helper.action.LabelSettingMem.q())) {
                if (com.yunke.helper.task.TaskId.assertTaskId(43)) {
                    com.yunke.util.j.d("--ActionJumpFronMainUi2Sns-----33333");
                    com.yunke.helper.a0.n().p().c0("正在执行，请勿操作");
                }
                com.yunke.helper.accessibility.n.E1(2);
                com.yunke.helper.w0.j();
                com.yunke.helper.action.WechatCurrentActivity v0_16 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_MAIN_IWE_PAGER);
                int v4_1 = 0;
                while ((v0_16 != null) && (v4_1 < v0_16.getChildCount())) {
                    android.view.accessibility.AccessibilityNodeInfo v5_1 = v0_16.getChild(v4_1);
                    android.view.accessibility.AccessibilityNodeInfo v6 = com.yunke.helper.accessibility.n.S(v5_1, "朋友圈");
                    if (v6 == null) {
                        v4_1++;
                    } else {
                        if (!v6.isVisibleToUser()) {
                            try {
                                com.yunke.helper.action.WechatCurrentActivity v0_18 = com.blankj.utilcode.util.g1.d();
                                int v4_3 = (com.blankj.utilcode.util.g1.c() / 2);
                                com.yunke.helper.accessibility.n.y0((v0_18 / 2), v4_3, (v0_18 / 2), (v4_3 + 300));
                                com.yunke.helper.w0.h(1000);
                                v6 = com.yunke.helper.accessibility.n.S(v5_1, "朋友圈");
                                com.yunke.helper.action.WechatCurrentActivity v0_22 = new StringBuilder();
                                v0_22.append("--ActionJumpFronMainUi2Sns-----44444--nodeInfosByText--");
                                v0_22.append(v6.isVisibleToUser());
                                com.yunke.util.j.d(v0_22.toString());
                            } catch (com.yunke.helper.action.WechatCurrentActivity v0_24) {
                                StringBuilder v1_4 = new StringBuilder();
                                v1_4.append("--ActionJumpFronMainUi2Sns-----44444--error--");
                                v1_4.append(v0_24.getMessage());
                                com.yunke.util.j.d(v1_4.toString());
                            }
                        }
                        com.yunke.util.j.d("--ActionJumpFronMainUi2Sns-----44444");
                        com.yunke.helper.accessibility.n.N0(v6);
                        if (com.yunke.helper.task.TaskId.assertTaskId(142)) {
                            com.yunke.helper.task.data.f.o(0);
                        }
                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                        break;
                    }
                }
                com.yunke.util.j.d("--ActionJumpFronMainUi2Sns-----55555");
            }
        } else {
            if (!com.yunke.helper.task.data.y0.T()) {
                String v9_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_HOME_MAIN_BOTTOM);
                if (v9_4 != null) {
                    com.yunke.helper.accessibility.n.N0(v9_4.getChild(0));
                }
                if (b3.h.d()) {
                    com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.fts.ui.FTSMainUI");
                    return;
                }
            } else {
                if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE) == null) {
                    com.yunke.helper.accessibility.n.E1(2);
                    com.yunke.helper.w0.j();
                    String v9_11 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_MAIN_IWE_PAGER);
                    while ((v9_11 != null) && (v2 < v9_11.getChildCount())) {
                        com.yunke.helper.action.WechatCurrentActivity v0_4 = com.yunke.helper.accessibility.n.S(v9_11.getChild(v2), "朋友圈");
                        if (v0_4 == null) {
                            v2++;
                        } else {
                            com.yunke.helper.accessibility.n.N0(v0_4);
                            return;
                        }
                    }
                } else {
                    com.yunke.helper.accessibility.n.L0();
                    return;
                }
            }
        }
        return;
    }
}
