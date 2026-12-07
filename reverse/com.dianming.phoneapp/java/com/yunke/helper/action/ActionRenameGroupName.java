package com.yunke.helper.action;
public class ActionRenameGroupName implements com.yunke.helper.action.Action {

    public ActionRenameGroupName()
    {
        return;
    }

    private void b()
    {
        long v0_1 = com.yunke.helper.accessibility.n.I("android.widget.ProgressBar");
        android.view.accessibility.AccessibilityNodeInfo vtmp2 = com.yunke.helper.accessibility.n.T("正在发布");
        if ((v0_1 == 0) && (vtmp2 == null)) {
            return;
        } else {
            com.yunke.helper.w0.h(500);
            this.b();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        String v6_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_NAME_FROM_BUSINESS_CARD);
        if (!com.yunke.helper.task.TaskId.assertTaskId(98)) {
            if (com.yunke.helper.task.TaskId.assertTaskId(145)) {
                com.yunke.helper.accessibility.n.C1(v6_3, "");
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_GROUP_BUSINESS_CARD_SAVE);
                com.yunke.helper.task.data.q.z(1);
                com.yunke.helper.task.data.n.e();
                this.b();
            }
            return;
        } else {
            boolean v0_1 = com.yunke.helper.action.CreateGroupMem.c();
            String v2 = com.yunke.helper.action.CreateGroupMem.d();
            String v3 = com.yunke.helper.action.CreateGroupMem.e();
            if (android.text.TextUtils.isEmpty(v0_1)) {
                if (android.text.TextUtils.isEmpty(v2)) {
                    if (!android.text.TextUtils.isEmpty(v3)) {
                        com.yunke.helper.accessibility.n.C1(v6_3, v3);
                        com.yunke.helper.w0.i();
                        com.yunke.helper.action.CreateGroupMem.q("");
                    }
                } else {
                    com.yunke.helper.accessibility.n.C1(v6_3, v2);
                    com.yunke.helper.action.CreateGroupMem.o("");
                }
            } else {
                com.yunke.helper.accessibility.n.C1(v6_3, v0_1);
                com.yunke.helper.action.CreateGroupMem.n("");
            }
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_GROUP_BUSINESS_CARD_SAVE);
            return;
        }
    }
}
