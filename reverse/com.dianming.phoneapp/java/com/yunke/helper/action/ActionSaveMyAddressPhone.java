package com.yunke.helper.action;
public class ActionSaveMyAddressPhone implements com.yunke.helper.action.Action {

    public ActionSaveMyAddressPhone()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        com.yunke.helper.w0.g();
        String v5_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_ADDRESS_LIST);
        if (v5_1 == null) {
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            int v0 = 0;
            while (v0 < v5_1.getChildCount()) {
                String v1_1 = com.yunke.helper.accessibility.n.N(v5_1.getChild(v0), com.yunke.helper.util.WechatUI.ID_MY_ADDRESS_PHONE);
                boolean v2_1 = com.yunke.helper.accessibility.n.g0(v1_1);
                if ((v1_1 != null) && (!android.text.TextUtils.isEmpty(v2_1))) {
                    String v1_4 = v2_1.lastIndexOf("，");
                    if (v1_4 != -1) {
                        String v1_6 = v2_1.substring((v1_4 + 1));
                        if (!android.text.TextUtils.isEmpty(v1_6)) {
                            com.yunke.helper.task.data.x0.m("phone", v1_6);
                            com.yunke.helper.accessibility.n.L0();
                            return;
                        }
                    }
                }
                v0++;
            }
            com.yunke.helper.accessibility.n.L0();
            return;
        }
    }
}
