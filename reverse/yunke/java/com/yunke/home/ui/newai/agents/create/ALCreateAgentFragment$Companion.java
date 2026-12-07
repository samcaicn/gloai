package com.yunke.home.ui.newai.agents.create;
public final class ALCreateAgentFragment$Companion {

    private ALCreateAgentFragment$Companion()
    {
        return;
    }

    public synthetic ALCreateAgentFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment newInstance$default(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$Companion p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.newInstance(p1, p2);
    }

    public final com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment newInstance(String p3, boolean p4)
    {
        this = new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment;
        this();
        android.os.Bundle v0_1 = new android.os.Bundle();
        if (p3 != null) {
            v0_1.putString("agent_json", p3);
        }
        v0_1.putBoolean("is_current", p4);
        this.setArguments(v0_1);
        return this;
    }
}
