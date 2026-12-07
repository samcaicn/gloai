package com.yunke.helper.assistreply;
public final class AssistReminderPanelKt {
    public static final String ASSIST_REMINDER_PANEL_TAG = "assist_reply_reminder_panel";
    public static final float ASSIST_REMINDER_WIDTH_DP = 17302;
    private static final com.yunke.helper.floating.PanelDescriptor assistReminderPanel;

    static AssistReminderPanelKt()
    {
        com.yunke.helper.assistreply.AssistReminderPanelKt.assistReminderPanel = com.yunke.helper.floating.PanelDescriptorKt.panelDescriptor("assist_reply_reminder_panel", new com.yunke.helper.floating.PanelConfig(new com.petterp.floatingx.core.layout.FxAnchor(com.petterp.floatingx.core.layout.FxGravity.h, 0, 0, 6, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2000, 0), com.yunke.helper.assistreply.ComposableSingletons$AssistReminderPanelKt.INSTANCE.getLambda-1$ui_yxz_dRelease());
        return;
    }

    public static final synthetic void access$onReminderConfirmed(boolean p0)
    {
        com.yunke.helper.assistreply.AssistReminderPanelKt.onReminderConfirmed(p0);
        return;
    }

    public static final com.yunke.helper.floating.PanelDescriptor getAssistReminderPanel()
    {
        return com.yunke.helper.assistreply.AssistReminderPanelKt.assistReminderPanel;
    }

    private static final void onReminderConfirmed(boolean p1)
    {
        if (p1 != null) {
            com.yunke.common.utils.b0.p("key_assist_reply_reminder_dismissed", 1);
        }
        com.yunke.helper.floating.FloatingPanelManager.c("assist_reply_reminder_panel");
        com.yunke.helper.assistreply.AssistReplyManager.a.H0();
        return;
    }
}
