package com.yunke.helper.condition;
public class ConditionFriendCircle implements com.yunke.helper.condition.Condition {

    public ConditionFriendCircle()
    {
        return;
    }

    private android.view.accessibility.AccessibilityNodeInfo a()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
        if ((com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) && (v0_2 == null)) {
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_RECYCLERVIEW_8033);
        }
        return v0_2;
    }

    public boolean c()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_3;
        android.view.accessibility.AccessibilityNodeInfo v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
        if ((v0_4 == null) || ((!android.text.TextUtils.equals("拍照分享", com.yunke.helper.accessibility.n.f0(v0_4))) || (this.a() == null))) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        if ((v0_3 != null) || (!com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a()))) {
            return v0_3;
        } else {
            if ((com.yunke.helper.accessibility.n.A("拍照分享") == null) || (com.yunke.helper.accessibility.n.B("再点一次可以进入我的相册") == null)) {
                return 0;
            } else {
                return 1;
            }
        }
    }
}
