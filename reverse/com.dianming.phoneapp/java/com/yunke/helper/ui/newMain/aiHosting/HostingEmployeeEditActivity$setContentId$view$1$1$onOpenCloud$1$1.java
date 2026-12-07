package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeEditActivity$setContentId$view$1$1$onOpenCloud$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity a;

    HostingEmployeeEditActivity$setContentId$view$1$1$onOpenCloud$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p1)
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
        androidx.activity.result.ActivityResultLauncher v0_1 = com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.K(this.a);
        android.content.Intent v1_1 = new android.content.Intent();
        com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity v2 = this.a;
        v1_1.putExtra("chooseJson", com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.O(v2).m());
        v1_1.putExtra("robotType", com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.O(v2).F());
        v1_1.setClass(v2, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiKnowledgeBaseChooseActivity);
        v0_1.launch(v1_1);
        return;
    }
}
