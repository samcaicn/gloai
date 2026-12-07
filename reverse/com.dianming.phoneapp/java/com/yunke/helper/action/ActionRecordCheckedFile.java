package com.yunke.helper.action;
public class ActionRecordCheckedFile implements com.yunke.helper.action.Action {

    public ActionRecordCheckedFile()
    {
        return;
    }

    private void b(String p6)
    {
        java.util.HashSet v0_1 = new java.util.HashSet();
        java.util.Collection v1_3 = com.yunke.common.utils.b0.h("key_wechat_checked_file_names", "");
        if (!android.text.TextUtils.isEmpty(v1_3)) {
            v0_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v1_3, new com.yunke.helper.action.ActionRecordCheckedFile$2(this).getType())));
        }
        v0_1.add(p6);
        com.yunke.common.utils.b0.s("key_wechat_checked_file_names", new com.google.gson.Gson().toJson(v0_1));
        return;
    }

    private void c(String p6)
    {
        java.util.HashSet v0_1 = new java.util.HashSet();
        java.util.Collection v1_3 = com.yunke.common.utils.b0.h("key_wechat_checked_file_names", "");
        if (!android.text.TextUtils.isEmpty(v1_3)) {
            v0_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v1_3, new com.yunke.helper.action.ActionRecordCheckedFile$3(this).getType())));
        }
        v0_1.remove(p6);
        com.yunke.common.utils.b0.s("key_wechat_checked_file_names", new com.google.gson.Gson().toJson(v0_1));
        return;
    }

    private void d(String p6)
    {
        java.util.HashSet v0_1 = new java.util.HashSet();
        boolean v1_4 = com.yunke.common.utils.b0.h("key_wechat_checked_file_names", "");
        if (!android.text.TextUtils.isEmpty(v1_4)) {
            v0_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v1_4, new com.yunke.helper.action.ActionRecordCheckedFile$1(this).getType())));
        }
        if (!v0_1.contains(p6)) {
            v0_1.add(p6);
        } else {
            v0_1.remove(p6);
        }
        com.yunke.common.utils.b0.s("key_wechat_checked_file_names", new com.google.gson.Gson().toJson(v0_1));
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        if ((!com.yunke.helper.task.data.h0.n()) && ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.pluginsdk.ui.tools.NewFileExplorerUI")) || ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI")) || (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.vas.VASCommonActivity"))))) {
            if ((com.yunke.helper.task.TaskId.assertTaskId(10)) && (!com.yunke.helper.task.data.h0.n())) {
                com.yunke.helper.task.data.h0.p0(1);
                com.yunke.helper.task.data.h0.l();
            }
            if (p3.getSource().getParent() != null) {
                boolean v0_12 = com.yunke.helper.accessibility.n.N(p3.getSource().getParent(), com.yunke.helper.util.WechatUI.ID_SELECT_FILE_FILE_NAME_TEXT);
                boolean v3_2 = com.yunke.helper.accessibility.n.N(p3.getSource(), com.yunke.helper.util.WechatUI.ID_SELECT_FILE_ITEM_CHECKBOX);
                String v1_2 = com.yunke.helper.accessibility.n.g0(v0_12);
                if ((v3_2) && ((v0_12) && (!android.text.TextUtils.isEmpty(v1_2)))) {
                    if (!com.yunke.helper.util.g.g(com.yunke.helper.a0.n().p().a())) {
                        if (!v3_2.isChecked()) {
                            this.c(v1_2);
                        } else {
                            this.b(v1_2);
                            return;
                        }
                    } else {
                        this.d(v1_2);
                        return;
                    }
                }
            }
        }
        return;
    }
}
