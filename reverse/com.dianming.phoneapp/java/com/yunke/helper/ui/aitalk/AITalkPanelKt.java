package com.yunke.helper.ui.aitalk;
public final class AITalkPanelKt {
    public static final float AITALK_HEADER_HEIGHT_DP = 16944;
    public static final String AITALK_PANEL_TAG = "aitalk_panel";
    private static final com.yunke.helper.floating.PanelDescriptor aitalkPanel;

    static AITalkPanelKt()
    {
        com.yunke.helper.ui.aitalk.AITalkPanelKt.aitalkPanel = new com.yunke.helper.floating.PanelDescriptor("aitalk_panel", new com.yunke.helper.floating.PanelConfig(0, 0, 0, 0, Float.valueOf(1110441984), 0, 0, Float.valueOf(1134559232), 0, Integer.valueOf(32), 0, 0, 3439, 0), kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel), com.yunke.helper.ui.aitalk.AITalkPanelKt$aitalkPanel$1.a, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-375050050, 1, new com.yunke.helper.ui.aitalk.AITalkPanelKt$special$$inlined$panelDescriptor$1(com.yunke.helper.ui.aitalk.ComposableSingletons$AITalkPanelKt.INSTANCE.getLambda-1$ui_yxz_dRelease())));
        return;
    }

    public static final com.yunke.helper.floating.PanelDescriptor getAitalkPanel()
    {
        return com.yunke.helper.ui.aitalk.AITalkPanelKt.aitalkPanel;
    }
}
