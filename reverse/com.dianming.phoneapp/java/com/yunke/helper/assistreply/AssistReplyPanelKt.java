package com.yunke.helper.assistreply;
public final class AssistReplyPanelKt {
    public static final float ASSIST_COLLAPSED_HEIGHT_DP = 16956;
    public static final float ASSIST_DRAG_HANDLE_HEIGHT_DP = 16956;
    public static final float ASSIST_HEADER_HEIGHT_DP = 16956;
    public static final String ASSIST_OVERLAY_PANEL_TAG = "assist_overlay_panel";
    public static final float ASSIST_PANEL_SIDE_MARGIN_DP = 16712;
    private static final com.yunke.helper.floating.PanelDescriptor assistOverlayPanel;

    static AssistReplyPanelKt()
    {
        com.yunke.helper.assistreply.AssistReplyPanelKt.assistOverlayPanel = new com.yunke.helper.floating.PanelDescriptor("assist_overlay_panel", new com.yunke.helper.floating.PanelConfig(new com.petterp.floatingx.core.layout.FxAnchor(com.petterp.floatingx.core.layout.FxGravity.e, 0, 0, 6, 0), 0, 0, 0, Float.valueOf(1111228416), 0, 0, 0, 0, Integer.valueOf(32), 1, 0, 2440, 0), kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.assistreply.viewModel.AssistPanelViewModel), com.yunke.helper.assistreply.AssistReplyPanelKt$a.a, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-375050050, 1, new com.yunke.helper.assistreply.AssistReplyPanelKt$special$$inlined$panelDescriptor$1(com.yunke.helper.assistreply.ComposableSingletons$AssistReplyPanelKt.INSTANCE.getLambda-1$ui_yxz_dRelease())));
        return;
    }

    public static final com.yunke.helper.floating.PanelDescriptor getAssistOverlayPanel()
    {
        return com.yunke.helper.assistreply.AssistReplyPanelKt.assistOverlayPanel;
    }
}
