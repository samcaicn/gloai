package com.yunke.helper.ui.materialHome.aiWork;
public final class AddAutoSendGroupActivity$initTitle$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity a;

    AddAutoSendGroupActivity$initTitle$1(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        this.a.finish();
        return;
    }

    public void onTitleRightClick(android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "v");
        if (com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.Q(this.a) > 0) {
            new com.lxj.xpopup.XPopup$Builder(this.a).N(Boolean.FALSE).r(new com.yunke.helper.dialog.DeleteDialog(this.a, "是否删除", "是否删除当前方案", "删除").a0(new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$initTitle$1$onTitleRightClick$1(this.a))).P();
        }
        return;
    }
}
