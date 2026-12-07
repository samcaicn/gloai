package com.yunke.helper.assistreply;
final class AssistOverlayCoordinator$f extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.assistreply.AssistOverlayCoordinator$f a;

    static AssistOverlayCoordinator$f()
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator$f.a = new com.yunke.helper.assistreply.AssistOverlayCoordinator$f();
        return;
    }

    AssistOverlayCoordinator$f()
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
        com.yunke.util.j.d("AssistReply [OVERLAY] 无障碍脚本执行 → 命中浮层关闭（不自动恢复）");
        return;
    }
}
