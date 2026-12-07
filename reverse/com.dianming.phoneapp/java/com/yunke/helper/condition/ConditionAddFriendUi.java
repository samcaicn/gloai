package com.yunke.helper.condition;
public class ConditionAddFriendUi implements com.yunke.helper.condition.Condition {

    public ConditionAddFriendUi()
    {
        return;
    }

    public boolean c()
    {
        int v0_2 = com.yunke.helper.accessibility.n.T("添加朋友");
        android.view.accessibility.AccessibilityNodeInfo vtmp2 = com.yunke.helper.accessibility.n.T("添加或邀请通讯录中的朋友");
        if ((v0_2 == 0) || (vtmp2 == null)) {
            return 0;
        } else {
            return 1;
        }
    }
}
