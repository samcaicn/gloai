package com.yunke.helper.action;
public class ActionChooseFriendFromDeleteFriend implements com.yunke.helper.action.Action {

    public ActionChooseFriendFromDeleteFriend()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        com.yunke.helper.w0.g();
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fts.ui.FTSMainUI")) {
            String v5_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
            if (v5_5 != null) {
                String v5_1 = com.yunke.helper.accessibility.n.g0(v5_5);
                com.yunke.helper.w0.j();
                com.yunke.helper.w0.j();
                android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_LIST_VIEW);
                if (v0_1 == null) {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_BACK_PUSH);
                } else {
                    int v1 = 0;
                    while (v1 < v0_1.getChildCount()) {
                        android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.N(v0_1.getChild(v1), com.yunke.helper.util.WechatUI.ID_SEARCH_OVER_TEXT_FROM_CARD);
                        if (android.text.TextUtils.equals(com.yunke.helper.accessibility.n.g0(v2_2), v5_1)) {
                            com.yunke.helper.accessibility.n.N0(v2_2);
                        }
                        v1++;
                    }
                }
            }
        }
        return;
    }
}
