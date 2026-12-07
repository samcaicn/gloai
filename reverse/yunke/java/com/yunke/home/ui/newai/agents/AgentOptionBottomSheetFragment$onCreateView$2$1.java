package com.yunke.home.ui.newai.agents;
final class AgentOptionBottomSheetFragment$onCreateView$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic String $agentId;
    final synthetic int $position;
    final synthetic com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment this$0;

    public AgentOptionBottomSheetFragment$onCreateView$2$1(com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment p1, String p2, int p3)
    {
        this.this$0 = p1;
        this.$agentId = p2;
        this.$position = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.lxj.xpopup.core.BasePopupView) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.lxj.xpopup.core.BasePopupView p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "popup");
        p5.p();
        androidx.fragment.app.FragmentManager v5_2 = this.this$0.getParentFragmentManager();
        android.os.Bundle v0_2 = new android.os.Bundle();
        int v2 = this.$position;
        v0_2.putString("agent_id", this.$agentId);
        v0_2.putInt("position", v2);
        v5_2.setFragmentResult("agent_option_request_delete", v0_2);
        this.this$0.dismiss();
        return;
    }
}
