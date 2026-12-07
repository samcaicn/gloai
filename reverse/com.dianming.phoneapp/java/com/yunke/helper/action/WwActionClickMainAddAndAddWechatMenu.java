package com.yunke.helper.action;
public class WwActionClickMainAddAndAddWechatMenu implements com.yunke.helper.action.Action {

    public WwActionClickMainAddAndAddWechatMenu()
    {
        return;
    }

    private void b(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        if (p3 != null) {
            com.yunke.helper.accessibility.n.N0(p3.getChild(0));
        }
        com.yunke.helper.w0.i();
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.wework.launch.WwMainActivity")) {
            if (!com.yunke.helper.util.i.b(com.yunke.helper.a0.n().p().a())) {
                com.yunke.helper.accessibility.n.S0(((float) (com.yunke.common.utils.e0.c(com.yunke.helper.a0.n().p().a()) - 20)), ((float) (com.yunke.common.utils.e0.d(com.yunke.helper.a0.n().p().a()) + 20)));
                com.yunke.helper.w0.g();
                com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("加微信"));
            } else {
                android.view.accessibility.AccessibilityNodeInfo v3_14 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_HOME_TOP_SEARCH);
                if (v3_14 != null) {
                    com.yunke.helper.accessibility.n.N0(v3_14);
                    com.yunke.helper.w0.j();
                    android.view.accessibility.AccessibilityNodeInfo v3_16 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
                    int v0_2 = com.yunke.helper.accessibility.n.S(v3_16, "加微信");
                    android.view.accessibility.AccessibilityNodeInfo v1_7 = com.yunke.helper.accessibility.n.R(v3_16, "添加");
                    if (v0_2 == 0) {
                        if (v1_7 == null) {
                            if (v3_16.getChild(1) == null) {
                                return;
                            } else {
                                com.yunke.helper.accessibility.n.N0(v3_16.getChild(1));
                            }
                        } else {
                            com.yunke.helper.accessibility.n.N0(v1_7);
                            return;
                        }
                    } else {
                        com.yunke.helper.accessibility.n.N0(v0_2);
                        return;
                    }
                }
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_MAIN_BUTTOM);
        if (com.yunke.helper.task.data.g.i() == 1) {
            com.yunke.helper.a0.n().p().T(1);
            com.yunke.helper.w0.g();
        }
        this.b(v3_1);
        return;
    }
}
