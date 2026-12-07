package com.yunke.helper.action;
public class ActionCLickDeleteFromProfile implements com.yunke.helper.action.Action {

    public ActionCLickDeleteFromProfile()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.helper.action.WechatCurrentActivity v4_1 = new StringBuilder();
        v4_1.append("deleteTitleBtn===11222222==");
        v4_1.append(com.yunke.helper.task.TaskId.get().mCurrentId);
        com.yunke.util.j.a("删除弹窗", v4_1.toString());
        com.yunke.helper.w0.h(1500);
        if ((!com.yunke.helper.task.TaskId.assertTaskId(114)) && (!com.yunke.helper.task.TaskId.assertTaskId(115))) {
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.J("android.widget.TextView", "删除"));
            com.yunke.helper.w0.h(1500);
            com.yunke.helper.action.WechatCurrentActivity v4_9 = com.yunke.helper.accessibility.n.J("android.widget.TextView", "删除联系人");
            android.view.accessibility.AccessibilityNodeInfo vtmp10 = com.yunke.helper.accessibility.n.J("android.widget.TextView", "删除联系人并投诉");
            if ((v4_9 != null) && (vtmp10 != null)) {
                com.yunke.helper.accessibility.n.N0(v4_9);
                com.yunke.helper.w0.h(2000);
                return;
            }
        } else {
            com.yunke.util.j.a("删除弹窗", "deleteTitleBtn===33333");
            if (!com.yunke.helper.task.data.a0.s()) {
                com.yunke.helper.action.WechatCurrentActivity v4_13 = com.yunke.helper.accessibility.n.T("设置备注和标签");
                if (v4_13 != null) {
                    com.yunke.helper.accessibility.n.N0(v4_13);
                    com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.ui.contact.ModRemarkNameUI");
                }
            } else {
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
        return;
    }
}
