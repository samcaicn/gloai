package com.yunke.helper.ui.newMain.aiHosting;
final class HostingAiReplyActivity$setContentId$view$1$1$onSaved$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity a;

    HostingAiReplyActivity$setContentId$view$1$1$onSaved$1$1(com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((String) p1), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "robotId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "robotName");
        com.demon.corektx.ActivityResultApiKt.finishResult(this.a, new kotlin.Pair[] {kotlin.TuplesKt.to("robotId", p4), kotlin.TuplesKt.to("robotName", p5)}));
        return;
    }
}
