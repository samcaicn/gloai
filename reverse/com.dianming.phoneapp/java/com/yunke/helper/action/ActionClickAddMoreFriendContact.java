package com.yunke.helper.action;
public class ActionClickAddMoreFriendContact implements com.yunke.helper.action.Action {

    public ActionClickAddMoreFriendContact()
    {
        return;
    }

    private void b()
    {
        if (com.yunke.helper.accessibility.n.T("正在获取朋友信息") != null) {
            com.yunke.helper.w0.i();
            this.b();
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("手机联系人"));
        com.yunke.helper.w0.j();
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON) == null) {
            this.b();
            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.account.bind.ui.MobileFriendUI");
            return;
        } else {
            com.yunke.helper.task.TaskId.stop("请开启权限后重新执行！");
            return;
        }
    }
}
