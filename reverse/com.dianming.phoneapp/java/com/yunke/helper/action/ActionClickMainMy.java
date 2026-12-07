package com.yunke.helper.action;
public class ActionClickMainMy implements com.yunke.helper.action.Action {

    public ActionClickMainMy()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.helper.a0.n().p().c0(0);
        com.yunke.helper.accessibility.n.E1(3);
        com.yunke.helper.w0.g();
        com.yunke.helper.action.WechatCurrentActivity v4_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_MAIN_IWE_PAGER);
        String v0_0 = 0;
        while ((v4_1 != null) && (v0_0 < v4_1.getChildCount())) {
            android.view.accessibility.AccessibilityNodeInfo v1_2 = com.yunke.helper.accessibility.n.S(v4_1.getChild(v0_0), "设置");
            if (v1_2 == null) {
                v0_0++;
            } else {
                com.yunke.helper.accessibility.n.N0(v1_2);
                if (!com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
                    break;
                }
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.vas.VASCommonActivity");
                return;
            }
        }
        return;
    }
}
