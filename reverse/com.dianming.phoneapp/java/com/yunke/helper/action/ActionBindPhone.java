package com.yunke.helper.action;
public class ActionBindPhone implements com.yunke.helper.action.Action {

    public ActionBindPhone()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p1)
    {
        com.yunke.helper.w0.i();
        com.yunke.helper.accessibility.n.T("上传你的手机通讯录后，可查看你通讯录中哪些朋友注册了微信。");
        com.yunke.helper.accessibility.n.T("上传通讯录");
        com.yunke.helper.task.TaskId.stop("请手动上传通讯录后，再次导入通讯录");
        return;
    }
}
