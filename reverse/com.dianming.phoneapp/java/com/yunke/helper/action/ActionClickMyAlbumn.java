package com.yunke.helper.action;
public class ActionClickMyAlbumn implements com.yunke.helper.action.Action {

    public ActionClickMyAlbumn()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
            boolean v4_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
            int v0 = 0;
            while ((v4_5) && (v0 < v4_5.getChildCount())) {
                android.view.accessibility.AccessibilityNodeInfo v1_2 = com.yunke.helper.accessibility.n.S(v4_5.getChild(v0), "相册");
                if (v1_2 == null) {
                    v0++;
                } else {
                    if (!com.yunke.helper.o0.f("")) {
                        break;
                    }
                    com.yunke.helper.accessibility.n.N0(v1_2);
                    return;
                }
            }
        }
        return;
    }
}
