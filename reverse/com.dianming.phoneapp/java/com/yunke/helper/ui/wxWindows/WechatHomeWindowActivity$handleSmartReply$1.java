package com.yunke.helper.ui.wxWindows;
final class WechatHomeWindowActivity$handleSmartReply$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity a;

    WechatHomeWindowActivity$handleSmartReply$1(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p1)
    {
        this.a = p1;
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
        if (!com.yunke.helper.assistreply.AssistReplyEnableChecker.a.c()) {
            com.yunke.helper.floating.FloatingPanelManager v0_5 = com.yunke.helper.assistreply.AssistReplyManager.a;
            if (!v0_5.h0()) {
                if (com.yunke.common.utils.b0.b("key_assist_reply_reminder_dismissed", 0)) {
                    v0_5.H0();
                } else {
                    com.yunke.helper.floating.FloatingPanelManager.a.m(com.yunke.helper.assistreply.AssistReminderPanelKt.getAssistReminderPanel());
                }
            } else {
                v0_5.H0();
            }
        } else {
            com.yunke.common.util.a.b(this.a, "正在紧急适配，暂不可用");
        }
        this.a.finish();
        return;
    }
}
