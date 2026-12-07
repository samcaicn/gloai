package com.yunke.helper.action;
public class ActionLabelDialog implements com.yunke.helper.action.Action {

    public ActionLabelDialog()
    {
        return;
    }

    private boolean b()
    {
        int v0_4 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP));
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            String v1_0 = new StringBuilder();
            v1_0.append("dialogText:");
            v1_0.append(v0_4);
            com.yunke.util.j.c("wxz", v1_0.toString());
            if (!v0_4.contains("添加标签失败")) {
                v0_4.contains("是否保存本次编辑?");
            } else {
                com.yunke.helper.task.TaskId.stop("添加标签失败，请检查网络");
                return 1;
            }
        }
        return 0;
    }

    private void c()
    {
        com.yunke.helper.w0.h(1000);
        if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") == null) && (com.yunke.helper.accessibility.n.T("标签保存中...") == null)) {
            this.b();
            return;
        } else {
            com.yunke.helper.w0.h(2000);
            this.c();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p1)
    {
        if (!this.b()) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
            this.c();
        }
        return;
    }
}
