package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeEditActivity$setContentId$view$1$1$onOpenFullScreen$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity a;

    HostingEmployeeEditActivity$setContentId$view$1$1$onOpenFullScreen$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "text");
        androidx.activity.result.ActivityResultLauncher v1_1 = com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.M(this.a);
        android.content.Intent v2_1 = new android.content.Intent();
        com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity v3 = this.a;
        v2_1.putExtra("isOnlyOne", com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.O(v3).D());
        v2_1.putExtra("text", p7);
        v2_1.setClass(v3, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiModelTemplateSettingActivity);
        v1_1.launch(v2_1);
        return;
    }
}
