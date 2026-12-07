package com.yunke.helper.action;
public class ActionCheckOrClickFirstSns implements com.yunke.helper.action.Action {

    public ActionCheckOrClickFirstSns()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.util.j.d("---ActionCheckOrClickFirstSns---");
        if (!com.yunke.helper.task.data.h0.J()) {
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsUserUI")) {
                com.yunke.helper.accessibility.n.L0();
            }
            return;
        } else {
            com.yunke.helper.w0.h(3000);
            if (com.yunke.rpa.api.By.a.S0("正在加载").w0(1).P(-1) != null) {
                com.yunke.util.j.d("---ActionCheckOrClickFirstSns---111");
                com.yunke.helper.w0.h(2500);
            }
            com.yunke.util.j.d("---ActionCheckOrClickFirstSns---222");
            boolean v4_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_SPECIAL_LINE_BLACK);
            if ((!v4_9) || ((!v4_9.isVisibleToUser()) || ((!v4_9.isVisibleToUser()) || ((com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_PIC_OR_VIDEO) != null) || (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_TEXT_OR_LINK) != null))))) {
                com.yunke.util.j.d("---ActionCheckOrClickFirstSns---444");
                boolean v4_18 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_PIC_OR_VIDEO);
                if (!v4_18) {
                    boolean v4_20 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_TEXT_OR_LINK);
                    if (!v4_20) {
                        com.yunke.helper.task.data.h0.l();
                        com.yunke.helper.accessibility.n.L0();
                        return;
                    } else {
                        com.yunke.helper.accessibility.n.N0(v4_20);
                        return;
                    }
                } else {
                    com.yunke.helper.accessibility.n.N0(v4_18);
                    return;
                }
            } else {
                com.yunke.util.j.d("---ActionCheckOrClickFirstSns---333");
                com.yunke.helper.task.data.h0.l();
                com.yunke.helper.task.data.h0.p0(1);
                if ("1".equals(com.yunke.helper.task.data.h0.G())) {
                    com.yunke.helper.task.data.h0.j();
                }
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
    }
}
