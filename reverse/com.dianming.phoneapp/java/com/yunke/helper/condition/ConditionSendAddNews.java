package com.yunke.helper.condition;
public class ConditionSendAddNews implements com.yunke.helper.condition.Condition {

    public ConditionSendAddNews()
    {
        return;
    }

    public boolean c()
    {
        boolean v0_1;
        if (!com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a())) {
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FRIEND_TEXT);
        } else {
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
        }
        String v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_REMARK);
        if ((v1_1 != null) && (!android.text.TextUtils.equals(v1_1.getClassName(), "android.widget.EditText"))) {
            v1_1 = com.yunke.helper.accessibility.n.G(v1_1, "android.widget.EditText");
        }
        boolean v0_3 = com.yunke.helper.accessibility.n.g0(v0_1);
        if (((!"申请添加朋友".equals(v0_3)) && ((!"通过朋友验证".equals(v0_3)) && (!"添加到通讯录".equals(v0_3)))) || (v1_1 == null)) {
            boolean v0_7 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
            String v1_2 = com.yunke.helper.accessibility.n.g0(v0_7);
            if ((!v0_7) || ((!android.text.TextUtils.equals("验证申请", v1_2)) && (!android.text.TextUtils.equals("朋友验证", v1_2)))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }
}
