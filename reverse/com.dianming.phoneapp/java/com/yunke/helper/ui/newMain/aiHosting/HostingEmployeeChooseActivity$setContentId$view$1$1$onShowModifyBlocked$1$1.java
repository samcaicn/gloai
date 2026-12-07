package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeChooseActivity$setContentId$view$1$1$onShowModifyBlocked$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity a;

    HostingEmployeeChooseActivity$setContentId$view$1$1$onShowModifyBlocked$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.helper.dialog.BackOneBtnToastDialog(this.a, "当前数智员工由企业管理员设置，不支持修改，详情请联系管理员。")).P();
        return;
    }
}
