package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeChooseActivity$setContentId$view$1$1$onChosen$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity a;

    HostingEmployeeChooseActivity$setContentId$view$1$1$onChosen$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity p1)
    {
        this.a = p1;
        super(4);
        return;
    }

    public final void a(String p5, String p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "robotName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "robotType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "robotDesc");
        com.demon.corektx.ActivityResultApiKt.finishResult(this.a, new kotlin.Pair[] {kotlin.TuplesKt.to("robotId", p5), kotlin.TuplesKt.to("robotName", p6), kotlin.TuplesKt.to("robotType", p7), kotlin.TuplesKt.to("robotDescription", p8)}));
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((String) p1), ((String) p2), ((String) p3), ((String) p4));
        return kotlin.Unit.INSTANCE;
    }
}
