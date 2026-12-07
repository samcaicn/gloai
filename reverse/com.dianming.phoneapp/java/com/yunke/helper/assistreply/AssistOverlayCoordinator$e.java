package com.yunke.helper.assistreply;
final class AssistOverlayCoordinator$e extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.assistreply.AssistOverlayCoordinator$e a;

    static AssistOverlayCoordinator$e()
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator$e.a = new com.yunke.helper.assistreply.AssistOverlayCoordinator$e();
        return;
    }

    AssistOverlayCoordinator$e()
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
        com.yunke.util.j.d("AssistReply [OVERLAY] 无障碍脚本执行 → 素材面板关闭（不自动恢复）");
        return;
    }
}
