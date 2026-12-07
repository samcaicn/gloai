package com.yunke.helper.action;
public class ActionClickIdAbnormal implements com.yunke.helper.action.Action {

    public ActionClickIdAbnormal()
    {
        return;
    }

    private boolean b()
    {
        if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") == null) && ((com.yunke.helper.accessibility.n.T("请稍候...") == null) && ((com.yunke.helper.accessibility.n.T("正在发送...") == null) && (com.yunke.helper.accessibility.n.T("正在发送") == null)))) {
            return 0;
        } else {
            return 1;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p9)
    {
        if ((com.yunke.helper.task.TaskId.assertTaskId(91)) || (com.yunke.helper.task.TaskId.assertTaskId(111))) {
            com.yunke.util.j.c("wxz", "-----到了 ActionClickIdAbnormal 界面，删除死账号异常弹窗 ,添加群组好友 [提示, 由于对方的隐私设置，你无法通过群聊将其添加至通讯录。, 确定]");
            com.yunke.helper.w0.h(1000);
            String v0_8 = com.yunke.rpa.api.By.a.q("TextView").E();
            if ((v0_8 != null) && (!v0_8.isEmpty())) {
                String v5_9 = new StringBuilder();
                v5_9.append("textView.size()");
                v5_9.append(v0_8.size());
                com.yunke.util.j.d(v5_9.toString());
                String v0_10 = v0_8.iterator();
                while (v0_10.hasNext()) {
                    String v5_3 = ((com.yunke.rpa.uni.UiObject) v0_10.next());
                    if (v5_3.getText() != null) {
                        StringBuilder v6_2 = new StringBuilder();
                        v6_2.append("uiObject.getText()");
                        v6_2.append(v5_3.getText().toString());
                        com.yunke.util.j.d(v6_2.toString());
                    }
                }
            }
        }
        if (!com.yunke.helper.task.TaskId.assertTaskId(98)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(2)) {
                if ((com.yunke.helper.task.TaskId.assertTaskId(58)) || ((com.yunke.helper.task.TaskId.assertTaskId(91)) || ((com.yunke.helper.task.TaskId.assertTaskId(111)) || (com.yunke.helper.task.TaskId.assertTaskId(113))))) {
                    com.yunke.helper.task.data.a.f();
                    com.yunke.helper.w0.i();
                    if (com.yunke.helper.task.TaskId.assertTaskId(58)) {
                        com.yunke.util.j.d("----ActionClickIdAbnormal---AddFriendBySearchTaskMem.getCurrent(false)----输入验证消息的时候就--了不用在减数量了");
                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.fts.ui.FTSMainUI");
                    }
                }
            } else {
                com.yunke.helper.task.data.k.g();
            }
            String v0_20 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
            if ((!com.yunke.helper.task.TaskId.assertTaskId(91)) && (!com.yunke.helper.task.TaskId.assertTaskId(111))) {
                if (v0_20 != null) {
                    com.yunke.helper.accessibility.n.d1(v0_20);
                }
            } else {
                if (("1".equals(com.yunke.helper.task.data.a.t())) && ((com.yunke.helper.task.TaskId.assertTaskId(91)) || (com.yunke.helper.task.TaskId.assertTaskId(111)))) {
                    if (v0_20 == null) {
                        com.yunke.util.j.c("wxz", "------没有弹窗按钮，不去处理----");
                        com.yunke.helper.a0$i v9_1 = com.yunke.helper.action.WechatCurrentActivity.j().i();
                        if (v9_1 != null) {
                            String v0_2 = new StringBuilder();
                            v0_2.append("------当前currentActivity----");
                            v0_2.append(v9_1);
                            com.yunke.util.j.c("wxz", v0_2.toString());
                        }
                    } else {
                        com.yunke.util.j.c("wxz", "------有弹窗按钮，直接返回----");
                        com.yunke.helper.accessibility.n.d1(v0_20);
                        if (com.yunke.helper.task.TaskId.assertTaskId(111)) {
                            com.yunke.helper.util.f.a("账号异常");
                        }
                        if (com.yunke.helper.task.TaskId.assertTaskId(91)) {
                            com.yunke.helper.a0.n().p().u0("账号异常。");
                        }
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.w0.h(1000);
                        com.yunke.helper.accessibility.n.L0();
                        com.yunke.helper.w0.h(1000);
                    }
                }
            }
            if (com.yunke.helper.task.TaskId.assertTaskId(1)) {
                com.yunke.helper.task.data.b.h();
                com.yunke.helper.w0.g();
                com.yunke.helper.accessibility.n.L0();
            }
            return;
        } else {
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
            com.yunke.helper.w0.i();
            return;
        }
    }
}
