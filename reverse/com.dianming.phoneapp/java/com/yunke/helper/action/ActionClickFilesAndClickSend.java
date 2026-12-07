package com.yunke.helper.action;
public class ActionClickFilesAndClickSend implements com.yunke.helper.action.Action {

    public ActionClickFilesAndClickSend()
    {
        return;
    }

    private void b(String p5, com.yunke.util.h p6)
    {
        long v0_2 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
        if (v0_2 != 0) {
            p6.b = "";
            boolean v1_3 = 0;
            while (v1_3 < v0_2.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.N(v0_2.getChild(v1_3), com.yunke.helper.util.WechatUI.ID_SELECT_FILE_FILE_NAME_TEXT);
                boolean v3_1 = com.yunke.helper.accessibility.n.g0(v2_1);
                p6.b = v3_1;
                if ((v2_1 == null) || (!android.text.TextUtils.equals(v3_1, p5))) {
                    v1_3++;
                } else {
                    android.view.accessibility.AccessibilityNodeInfo v5_2 = com.yunke.helper.accessibility.n.N(v2_1.getParent(), com.yunke.helper.util.WechatUI.ID_SELECT_FILE_ITEM_CHECKBOX);
                    if ((v5_2 != null) && (!v5_2.isChecked())) {
                        com.yunke.helper.w0.g();
                        com.yunke.helper.accessibility.n.N0(v5_2);
                        return;
                    }
                }
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (!p6.c())) {
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.helper.w0.h(1300);
                com.yunke.helper.task.data.h0.n0();
            }
            com.yunke.helper.w0.g();
            this.b(p5, p6);
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if (!com.yunke.helper.task.data.h0.J()) {
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            String v4_11 = new java.util.ArrayList();
            String v0_0 = com.yunke.common.utils.b0.h("key_wechat_checked_file_names", "");
            if (!android.text.TextUtils.isEmpty(v0_0)) {
                v4_11.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_0, new com.yunke.helper.action.ActionClickFilesAndClickSend$1(this).getType())));
            }
            if (!com.yunke.helper.task.data.h0.n()) {
                com.yunke.helper.action.H.getInstance().updateOpreateTimeForward(10000);
                return;
            } else {
                String v4_2 = v4_11.iterator();
                while (v4_2.hasNext()) {
                    this.b(((String) v4_2.next()), new com.yunke.util.h());
                }
                if (!com.yunke.helper.util.g.q(com.yunke.helper.a0.n().p().a())) {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                } else {
                    String v4_10 = com.yunke.helper.accessibility.n.J("android.widget.Button", "发送");
                    if (v4_10 != null) {
                        com.yunke.helper.accessibility.n.N0(v4_10);
                    }
                }
                com.yunke.helper.task.data.h0.l();
                return;
            }
        }
    }
}
