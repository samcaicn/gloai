package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeChooseActivity$setContentId$view$1$1$onCard$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic boolean a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity b;

    HostingEmployeeChooseActivity$setContentId$view$1$1$onCard$1$1(boolean p1, com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "card");
        if (!this.a) {
            com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity.M(this.b, p2);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
