package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeEditActivity$setContentId$view$1$1$onOpenModelChoose$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity a;

    HostingEmployeeEditActivity$setContentId$view$1$1$onOpenModelChoose$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p1)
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

    public final void invoke(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "currentModelId");
        com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity v2 = this.a;
        com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.N(this.a).launch(com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity.b.a(v2, com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.O(v2).F(), p5));
        return;
    }
}
