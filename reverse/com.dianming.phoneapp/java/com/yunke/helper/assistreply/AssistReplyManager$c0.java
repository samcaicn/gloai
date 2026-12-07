package com.yunke.helper.assistreply;
final class AssistReplyManager$c0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.assistreply.AssistReplyManager$c0 a;

    static AssistReplyManager$c0()
    {
        com.yunke.helper.assistreply.AssistReplyManager$c0.a = new com.yunke.helper.assistreply.AssistReplyManager$c0();
        return;
    }

    AssistReplyManager$c0()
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
        if (!com.yunke.helper.floating.FloatingPanelManager.a.m(com.yunke.helper.assistreply.AssistReplyPanelKt.getAssistOverlayPanel())) {
            com.yunke.util.j.d("AssistReply [PANEL] show 返回 false（无悬浮窗权限，已跳授权页）");
        }
        return;
    }
}
