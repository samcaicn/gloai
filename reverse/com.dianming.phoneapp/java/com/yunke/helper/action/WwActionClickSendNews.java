package com.yunke.helper.action;
public class WwActionClickSendNews implements com.yunke.helper.action.Action {

    public WwActionClickSendNews()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        if ((com.yunke.helper.task.TaskId.assertTaskId(124)) && (com.yunke.helper.task.data.a.B())) {
            com.yunke.helper.action.WechatCurrentActivity v2_6 = com.yunke.helper.accessibility.n.T("发消息");
            if (v2_6 != null) {
                com.yunke.helper.accessibility.n.N0(v2_6);
                com.yunke.helper.task.TaskId.stop();
                return;
            }
        }
        if (!com.yunke.helper.task.data.d1.s()) {
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("发消息"));
            com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.wework.msg.controller.MessageListActivity");
            return;
        }
    }
}
