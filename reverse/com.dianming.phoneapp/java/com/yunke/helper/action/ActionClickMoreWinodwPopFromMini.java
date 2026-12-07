package com.yunke.helper.action;
public class ActionClickMoreWinodwPopFromMini implements com.yunke.helper.action.Action {

    public ActionClickMoreWinodwPopFromMini()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        com.yunke.helper.w0.g();
        com.yunke.helper.a0$i v2_4 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DETAILS_RECYCLERVIEW), "发送给朋友");
        if (v2_4 == null) {
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.a0.n().p().c0("该小程序无法转发,请选择别的小程序");
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(v2_4);
            return;
        }
    }
}
