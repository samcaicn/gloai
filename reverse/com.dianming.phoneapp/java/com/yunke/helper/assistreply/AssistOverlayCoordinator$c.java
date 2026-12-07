package com.yunke.helper.assistreply;
final class AssistOverlayCoordinator$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.assistreply.AssistOverlayCoordinator$c a;

    static AssistOverlayCoordinator$c()
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator$c.a = new com.yunke.helper.assistreply.AssistOverlayCoordinator$c();
        return;
    }

    AssistOverlayCoordinator$c()
    {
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
        com.yunke.helper.assistreply.AssistOverlayCoordinator.g().setValue(Boolean.FALSE);
        com.yunke.helper.ui.newMain.material.match.MatchResultController.a.b();
        com.yunke.helper.floating.FloatingPanelManager.e("assist_overlay_panel");
        com.yunke.util.j.d("AssistReply [OVERLAY] closeMatch（destroy 全拆+命中集清态）");
        return;
    }
}
