package com.yunke.helper.action;
public class ActionClickSettingBtn implements com.yunke.helper.action.Action {

    public ActionClickSettingBtn()
    {
        return;
    }

    public static void b(String p7)
    {
        java.util.List v0_1 = com.yunke.helper.accessibility.n.W("android:id/list");
        if (v0_1 != null) {
            int v2 = 0;
            while (v2 < v0_1.size()) {
                android.view.accessibility.AccessibilityNodeInfo v3_1 = ((android.view.accessibility.AccessibilityNodeInfo) v0_1.get(v2));
                if (v3_1 != null) {
                    v3_1.getChildCount();
                    int v4 = 0;
                    while (v4 < v3_1.getChildCount()) {
                        android.view.accessibility.AccessibilityNodeInfo v5_1 = v3_1.getChild(v4);
                        if (v5_1 != null) {
                            android.view.accessibility.AccessibilityNodeInfo v5_2 = com.yunke.helper.accessibility.n.N(v5_1, com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE);
                            if ((v5_2 != null) && (android.text.TextUtils.equals(p7, com.yunke.helper.accessibility.n.g0(v5_2)))) {
                                com.yunke.helper.accessibility.n.N0(v5_2);
                            }
                        }
                        v4++;
                    }
                }
                v2++;
            }
        }
        return;
    }

    private static void c()
    {
        com.yunke.helper.accessibility.n.i1((com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2), (com.yunke.common.utils.h.b(com.yunke.helper.a0.n().p().a()) / 2), 300);
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.helper.action.ActionClickSettingBtn.b("通用");
        com.yunke.helper.w0.h(800);
        com.yunke.helper.action.ActionClickSettingBtn.c();
        com.yunke.helper.w0.h(800);
        android.view.accessibility.AccessibilityNodeInfo v0_0 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O("android:id/list"), "辅助功能");
        if (v0_0 == null) {
            com.yunke.helper.action.ActionClickSettingBtn.b("辅助功能");
        } else {
            com.yunke.helper.accessibility.n.N0(v0_0);
        }
        com.yunke.helper.w0.h(1000);
        android.view.accessibility.AccessibilityNodeInfo vtmp4 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O("android:id/list"), "群发助手");
        if (v0_0 == null) {
            com.yunke.helper.action.ActionClickSettingBtn.b("群发助手");
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(vtmp4);
            return;
        }
    }
}
