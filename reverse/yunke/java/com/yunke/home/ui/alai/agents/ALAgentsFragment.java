package com.yunke.home.ui.alai.agents;
public final class ALAgentsFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public String a;

    public ALAgentsFragment()
    {
        return;
    }

    public static final synthetic String A(com.yunke.home.ui.alai.agents.ALAgentsFragment p0)
    {
        return p0.a;
    }

    public static final void B(com.yunke.home.ui.alai.agents.ALAgentsFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.content.Context v1_1 = p1.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.newai.agents.create.ALCreateAgentActivity.Companion.start(v1_1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.alai.agents.ALAgentsFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.alai.agents.ALAgentsFragment.B(p0, p1);
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        int v3_3;
        super.onCreate(p3);
        int v3_2 = this.getArguments();
        String v0 = 0;
        if (v3_2 == 0) {
            v3_3 = 0;
        } else {
            v3_3 = v3_2.getSerializable("model");
        }
        int v3_1;
        if (!(v3_3 instanceof com.yunke.home.model.vo.ChooseRobotVO)) {
            v3_1 = 0;
        } else {
            v3_1 = ((com.yunke.home.model.vo.ChooseRobotVO) v3_3);
        }
        if (v3_1 != 0) {
            v0 = v3_1.getRobotId();
        }
        this.a = v0;
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        ((com.yunke.home.databinding.FragmentAiAgentsBinding) this.getVb()).clTable.setVisibility(8);
        ((com.yunke.home.databinding.FragmentAiAgentsBinding) this.getVb()).ivCreate.setVisibility(8);
        ((com.yunke.home.databinding.FragmentAiAgentsBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.alai.agents.ALAgentsFragment$a(this));
        ((com.yunke.home.databinding.FragmentAiAgentsBinding) this.getVb()).ivCreate.setOnClickListener(new com.yunke.home.ui.alai.agents.h(this));
        ((com.yunke.home.databinding.FragmentAiAgentsBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.alai.agents.ALAgentsFragment$onViewCreated$3(this));
        return;
    }
}
