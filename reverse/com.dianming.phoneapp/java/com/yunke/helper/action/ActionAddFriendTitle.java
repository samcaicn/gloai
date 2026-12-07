package com.yunke.helper.action;
public class ActionAddFriendTitle implements com.yunke.helper.action.Action {

    public ActionAddFriendTitle()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.h(1000);
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mmsssssssssssss")) {
            String v3_1 = com.yunke.helper.accessibility.n.T("帐号/手机号");
            if (v3_1 == null) {
                v3_1 = com.yunke.helper.accessibility.n.T("微信号/手机号");
            }
            if (v3_1 == null) {
                v3_1 = com.yunke.helper.accessibility.n.T("/手机号");
            }
            if (v3_1 != null) {
                com.yunke.util.j.c("wxz", "帐号/手机号111");
                com.yunke.helper.accessibility.n.d1(v3_1);
                com.yunke.util.j.c("wxz", "-----到达了搜索界面111");
            }
        }
        return;
    }
}
