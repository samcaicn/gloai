package com.yunke.home.ui.newai.agents;
public final class AgentOptionBottomSheetFragment$Companion {

    private AgentOptionBottomSheetFragment$Companion()
    {
        return;
    }

    public synthetic AgentOptionBottomSheetFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment newInstance(String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "agentId");
        com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment v2_1 = new com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment;
        v2_1();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("agent_id", p3);
        v0_1.putInt("position", p4);
        v2_1.setArguments(v0_1);
        return v2_1;
    }
}
