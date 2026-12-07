package com.yunke.helper.condition;
public class ConditionModRemarkRoomName implements com.yunke.helper.condition.Condition {

    public ConditionModRemarkRoomName()
    {
        return;
    }

    public boolean c()
    {
        boolean v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_GROUP_MODIFY_NAME);
        String v1 = com.yunke.helper.accessibility.n.g0(v0_6);
        if ((!v0_6) || ((!android.text.TextUtils.equals("修改群聊名称", v1)) && ((!android.text.TextUtils.equals("备注", v1)) && (!android.text.TextUtils.equals("我在群里的昵称", v1))))) {
            return 0;
        } else {
            return 1;
        }
    }
}
