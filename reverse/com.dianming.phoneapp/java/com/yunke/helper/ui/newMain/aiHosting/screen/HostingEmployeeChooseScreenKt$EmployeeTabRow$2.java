package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingEmployeeChooseScreenKt$EmployeeTabRow$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic java.util.List a;
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic int d;

    HostingEmployeeChooseScreenKt$EmployeeTabRow$2(java.util.List p1, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p2, kotlin.jvm.functions.Function1 p3, int p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.access$EmployeeTabRow(this.a, this.b, this.c, p4, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.d | 1)));
        return;
    }
}
