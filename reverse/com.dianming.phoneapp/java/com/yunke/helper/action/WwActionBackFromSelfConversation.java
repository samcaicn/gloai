package com.yunke.helper.action;
public class WwActionBackFromSelfConversation implements com.yunke.helper.action.Action {

    public WwActionBackFromSelfConversation()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.g();
        if (!com.yunke.helper.task.data.d1.s()) {
            if (com.yunke.helper.accessibility.n.L0()) {
                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.wework.launch.WwMainActivity");
            }
        } else {
            com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.I("android.widget.EditText"), com.yunke.helper.task.data.d1.x());
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CHAT_EDIT_ENTER));
            com.yunke.helper.w0.g();
            com.yunke.helper.task.data.d1.f();
            if (com.yunke.helper.accessibility.n.L0()) {
                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.wework.launch.WwMainActivity");
                return;
            }
        }
        return;
    }
}
