package com.yunke.helper.action;
public class ActionSnsChooseOnlyLookFriends implements com.yunke.helper.action.Action {

    public ActionSnsChooseOnlyLookFriends()
    {
        return;
    }

    private boolean b(String p5, Boolean p6)
    {
        int v0_1 = b3.g.d(p5, com.yunke.helper.util.WechatUI.ID_RECIPIENT_TEXT_BOX, com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND, com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
        if (v0_1 == 0) {
            if (!p6.booleanValue()) {
                android.view.accessibility.AccessibilityNodeInfo v5_1 = b3.g.b(p5, com.yunke.helper.util.WechatUI.ID_LABLE_FRIEND, com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD, com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                if (v5_1 == null) {
                    return 0;
                } else {
                    com.yunke.helper.accessibility.n.N0(v5_1);
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            com.yunke.helper.accessibility.n.N0(v0_1);
            return 1;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        com.yunke.helper.w0.h(2000);
        int v3 = 0;
        if ((com.yunke.helper.task.data.y0.z() != null) && (!com.yunke.helper.task.data.y0.z().isEmpty())) {
            android.view.accessibility.AccessibilityNodeInfo v8_2 = com.yunke.helper.task.data.y0.z().iterator();
            while (v8_2.hasNext()) {
                boolean v4_2 = ((com.yunke.common.net.entity.WechatUser) v8_2.next());
                if (((!android.text.TextUtils.isEmpty(v4_2.getWechat())) && (this.b(v4_2.getWechat(), Boolean.TRUE))) || ((!android.text.TextUtils.isEmpty(v4_2.getNickName())) && (this.b(v4_2.getNickName(), Boolean.FALSE)))) {
                    v3 = 1;
                }
            }
        }
        com.yunke.helper.w0.h(2000);
        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON));
        if (v3 != 0) {
            com.yunke.helper.task.data.y0.N0(1);
            com.yunke.helper.task.data.y0.R0(Boolean.TRUE);
            com.yunke.helper.w0.h(2000);
            android.view.accessibility.AccessibilityNodeInfo v8_8 = com.yunke.helper.accessibility.n.T("忽略");
            if (v8_8 != null) {
                com.yunke.helper.accessibility.n.N0(v8_8);
            }
            return;
        } else {
            com.yunke.helper.w0.h(2000);
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.h(1000);
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.h(1000);
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("不保留"));
            com.yunke.helper.task.TaskId.stop();
            return;
        }
    }
}
