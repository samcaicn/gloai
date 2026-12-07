package com.yunke.helper.action;
public class ActionScrollGroupAllMemberGridView implements com.yunke.helper.action.Action {

    public ActionScrollGroupAllMemberGridView()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.g();
        int v3_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_SEE_ALL_MEMBER_GRIDVIEW);
        if (v3_5 != 0) {
            if (!com.yunke.helper.task.data.b.x()) {
                com.yunke.helper.task.data.b.K(v3_5, new com.yunke.util.h());
                com.yunke.helper.task.data.b.Q(0);
                com.yunke.helper.task.data.b.M();
            }
            com.yunke.helper.task.data.b.Q(0);
            if (com.yunke.helper.task.data.b.s() <= 0) {
                com.yunke.helper.task.data.o0.K(1);
                com.yunke.helper.task.TaskId.stop();
            } else {
                com.yunke.helper.task.data.b.e(new com.yunke.util.h());
                return;
            }
        }
        return;
    }
}
