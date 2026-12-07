package com.yunke.home.ui.newai.agents;
public final class AgentsChooseActivity$Companion {

    private AgentsChooseActivity$Companion()
    {
        return;
    }

    public synthetic AgentsChooseActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void start(android.content.Context p2, com.yunke.home.model.vo.ChooseRobotVO p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "vo");
        android.content.Intent v1_2 = new android.content.Intent;
        v1_2(p2, com.yunke.home.ui.newai.agents.AgentsChooseActivity);
        v1_2.putExtra("model", p3);
        p2.startActivity(v1_2);
        return;
    }
}
