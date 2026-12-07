package com.yunke.helper.condition;
public class ConditionFriendContacInfo implements com.yunke.helper.condition.Condition {

    public ConditionFriendContacInfo()
    {
        return;
    }

    public boolean c()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_NAME);
        android.view.accessibility.AccessibilityNodeInfo v1_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
        android.view.accessibility.AccessibilityNodeInfo v2_0 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.I("android.widget.Button"), "发消息");
        if ((!com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a())) || ((com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PERSONAL_INFORMATION_IMAGE_BACKGROUD) == null) || (v0_1 == null))) {
            if ((com.yunke.helper.accessibility.n.T("已关注公众号") == null) && (com.yunke.helper.accessibility.n.T("已关注服务号") == null)) {
                int v4_10 = 0;
            } else {
                v4_10 = 1;
            }
            android.view.accessibility.AccessibilityNodeInfo v7_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WEWORK_FRIEND_COMPANY);
            String v8 = com.yunke.helper.accessibility.n.g0(v1_3);
            if (((v0_1 == null) || ((v1_3 == null) || ((!android.text.TextUtils.equals("发消息", v8)) && ((!android.text.TextUtils.equals("添加到通讯录", v8)) && ((!android.text.TextUtils.equals("音视频通话", v8)) && (!android.text.TextUtils.equals("打招呼", v8))))))) && ((v4_10 == 0) && ((v2_0 == null) && ((v0_1 == null) || (android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v7_1))))))) {
                if ((com.yunke.helper.accessibility.n.A("头像") == null) || (v0_1 == null)) {
                    android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.accessibility.n.T("我能把你的通知、祝福等消息，分别发送给各个收件人");
                    android.view.accessibility.AccessibilityNodeInfo vtmp22 = com.yunke.helper.accessibility.n.T("群发助手");
                    if ((v0_3 == null) || (vtmp22 == null)) {
                        return 0;
                    } else {
                        return 1;
                    }
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }
}
