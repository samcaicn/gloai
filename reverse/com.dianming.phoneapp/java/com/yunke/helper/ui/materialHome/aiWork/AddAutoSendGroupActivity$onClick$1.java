package com.yunke.helper.ui.materialHome.aiWork;
public final class AddAutoSendGroupActivity$onClick$1 implements com.yunke.helper.dialog.PushTextDialog$c {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity a;

    AddAutoSendGroupActivity$onClick$1(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel vtmp2 = com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.U(this.a);
            if (p2 == null) {
                p2 = "";
            }
            vtmp2.c(p2);
        }
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}
