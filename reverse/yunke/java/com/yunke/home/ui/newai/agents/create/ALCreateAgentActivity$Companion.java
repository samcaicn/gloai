package com.yunke.home.ui.newai.agents.create;
public final class ALCreateAgentActivity$Companion {

    private ALCreateAgentActivity$Companion()
    {
        return;
    }

    public synthetic ALCreateAgentActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void startForEdit$default(com.yunke.home.ui.newai.agents.create.ALCreateAgentActivity$Companion p0, android.content.Context p1, String p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.startForEdit(p1, p2, p3);
        return;
    }

    public final void start(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.newai.agents.create.ALCreateAgentActivity);
        p2.startActivity(v1_1);
        return;
    }

    public final void startForEdit(android.content.Context p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "agentJson");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2(p2, com.yunke.home.ui.newai.agents.create.ALCreateAgentActivity);
        v1_2.putExtra("agent_json", p3);
        v1_2.putExtra("is_current", p4);
        p2.startActivity(v1_2);
        return;
    }
}
