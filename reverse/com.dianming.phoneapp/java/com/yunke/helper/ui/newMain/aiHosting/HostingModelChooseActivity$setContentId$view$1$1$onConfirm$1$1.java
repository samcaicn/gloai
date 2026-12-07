package com.yunke.helper.ui.newMain.aiHosting;
final class HostingModelChooseActivity$setContentId$view$1$1$onConfirm$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity a;

    HostingModelChooseActivity$setContentId$view$1$1$onConfirm$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingModelChooseActivity p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final void a(String p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "icon");
        com.demon.corektx.ActivityResultApiKt.finishResult(this.a, new kotlin.Pair[] {kotlin.TuplesKt.to("id", p5), kotlin.TuplesKt.to("name", p6), kotlin.TuplesKt.to("icon", p7)}));
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((String) p1), ((String) p2), ((String) p3));
        return kotlin.Unit.INSTANCE;
    }
}
