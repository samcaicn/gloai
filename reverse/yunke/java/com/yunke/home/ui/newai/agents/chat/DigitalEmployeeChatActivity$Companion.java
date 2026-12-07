package com.yunke.home.ui.newai.agents.chat;
public final class DigitalEmployeeChatActivity$Companion {

    private DigitalEmployeeChatActivity$Companion()
    {
        return;
    }

    public synthetic DigitalEmployeeChatActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void start$default(com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity$Companion p0, android.content.Context p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.start(p1, p2, p3, p4);
        return;
    }

    public final void start(android.content.Context p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "agentId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "agentName");
        android.content.Intent v1_3 = new android.content.Intent;
        v1_3(p2, com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity);
        v1_3.putExtra("agent_id", p3);
        v1_3.putExtra("agent_name", p4);
        v1_3.putExtra("agent_avatar", p5);
        p2.startActivity(v1_3);
        return;
    }
}
