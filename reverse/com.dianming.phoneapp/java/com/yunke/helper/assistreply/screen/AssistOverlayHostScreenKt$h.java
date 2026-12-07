package com.yunke.helper.assistreply.screen;
final class AssistOverlayHostScreenKt$h extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$h a;

    static AssistOverlayHostScreenKt$h()
    {
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$h.a = new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$h();
        return;
    }

    AssistOverlayHostScreenKt$h()
    {
        super(1);
        return;
    }

    public final void a(com.yunke.helper.assistreply.timeline.Suggestion p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "s");
        com.yunke.helper.assistreply.AssistOverlayCoordinator.a.v(p2.u());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.helper.assistreply.timeline.Suggestion) p1));
        return kotlin.Unit.INSTANCE;
    }
}
