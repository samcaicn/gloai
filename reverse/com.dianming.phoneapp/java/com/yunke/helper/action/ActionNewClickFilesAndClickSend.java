package com.yunke.helper.action;
public class ActionNewClickFilesAndClickSend implements com.yunke.helper.action.Action {

    public ActionNewClickFilesAndClickSend()
    {
        return;
    }

    private void b(String p6, com.yunke.util.h p7)
    {
        long v0_2 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
        if (v0_2 != 0) {
            p7.b = "";
            boolean v1_4 = 0;
            while (v1_4 < v0_2.getChildCount()) {
                boolean v2_0 = v0_2.getChild(v1_4);
                if (v2_0) {
                    android.view.accessibility.AccessibilityNodeInfo v3_1 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_SELECT_FILE_ITEM_CHECKBOX);
                    boolean v2_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_SELECT_FILE_FILE_NAME_TEXT));
                    p7.b = v2_2;
                    if ((!android.text.TextUtils.isEmpty(v2_2)) && ((v3_1 != null) && ((!v3_1.isChecked()) && (p6.equals(v2_2))))) {
                        com.yunke.helper.w0.g();
                        com.yunke.helper.accessibility.n.N0(v3_1);
                        return;
                    }
                }
                v1_4++;
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (p7.c())) {
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.helper.w0.h(1300);
                this.b(p6, p7);
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if (!com.yunke.helper.task.data.h0.J()) {
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            if (!com.yunke.helper.task.data.h0.n()) {
                com.yunke.helper.a0.n().p().c0("请手动选择需要发送的文件，并点击发送按钮");
                com.yunke.helper.action.H.getInstance().updateOpreateTimeForward(10000);
                return;
            } else {
                String v4_4 = new java.util.ArrayList();
                long v0_3 = com.yunke.common.utils.b0.h("key_wechat_checked_file_names", "");
                if (!android.text.TextUtils.isEmpty(v0_3)) {
                    v4_4.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_3, new com.yunke.helper.action.ActionNewClickFilesAndClickSend$1(this).getType())));
                }
                String v4_5 = v4_4.iterator();
                while (v4_5.hasNext()) {
                    this.b(((String) v4_5.next()), new com.yunke.util.h());
                }
                this.b(v0_3, new com.yunke.util.h());
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                com.yunke.helper.task.data.h0.l();
                return;
            }
        }
    }
}
