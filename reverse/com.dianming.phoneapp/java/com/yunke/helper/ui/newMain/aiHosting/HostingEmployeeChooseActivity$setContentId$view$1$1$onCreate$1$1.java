package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeChooseActivity$setContentId$view$1$1$onCreate$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic boolean a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity b;

    HostingEmployeeChooseActivity$setContentId$view$1$1$onCreate$1$1(boolean p1, com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity p2)
    {
        this.a = p1;
        this.b = p2;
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
        if (!this.a) {
            String v3_0;
            androidx.activity.result.ActivityResultLauncher v0_2 = com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity.K(this.b);
            if (!com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
                v3_0 = "2";
            } else {
                v3_0 = "5";
            }
            v0_2.launch(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.f.a(this.b, "", "", v3_0, 1, 0, 1));
        }
        return;
    }
}
