package com.yunke.helper.assistreply;
final class AssistOverlayCoordinator$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.assistreply.AssistOverlayCoordinator$d a;

    static AssistOverlayCoordinator$d()
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator$d.a = new com.yunke.helper.assistreply.AssistOverlayCoordinator$d();
        return;
    }

    AssistOverlayCoordinator$d()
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
        com.yunke.helper.assistreply.AssistOverlayCoordinator.h().setValue(Boolean.FALSE);
        com.yunke.helper.floating.FloatingPanelManager.e("assist_overlay_panel");
        com.yunke.util.j.d("AssistReply [OVERLAY] closeMaterial（destroy 全拆，controller 轻状态保留）");
        return;
    }
}
