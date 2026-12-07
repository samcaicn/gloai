package com.yunke.home.ui.newai.agents;
public final class AgentOptionBottomSheetFragment extends com.google.android.material.bottomsheet.BottomSheetDialogFragment {
    public static final com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment$Companion Companion;

    static AgentOptionBottomSheetFragment()
    {
        com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment.Companion = new com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment$Companion(0);
        return;
    }

    public AgentOptionBottomSheetFragment()
    {
        return;
    }

    public static final void A(com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment p2, String p3, int p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$agentId");
        androidx.fragment.app.FragmentManager v5_2 = p2.getParentFragmentManager();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("agent_id", p3);
        v0_1.putInt("position", p4);
        v5_2.setFragmentResult("agent_option_request_edit", v0_1);
        p2.dismiss();
        return;
    }

    public static final void B(com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment p16, String p17, int p18, android.view.View p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "$agentId");
        y1.a$a v2_3 = new y1.a$a(p16.requireContext());
        android.content.Context v5 = p16.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "requireContext(...)");
        v2_3.d(new com.yunke.home.ui.dialog.CommonDialog(v5, "确认删除", "确定删除该数智员工吗？", 1, 0, "删除", 0, new com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment$onCreateView$2$1(p16, p17, p18), 0, 336, 0)).J();
        return;
    }

    public static synthetic void w(com.google.android.material.bottomsheet.BottomSheetDialog p0, android.content.DialogInterface p1)
    {
        com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment.z(p0, p1);
        return;
    }

    public static synthetic void x(com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment p0, String p1, int p2, android.view.View p3)
    {
        com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment.A(p0, p1, p2, p3);
        return;
    }

    public static synthetic void y(com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment p0, String p1, int p2, android.view.View p3)
    {
        com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment.B(p0, p1, p2, p3);
        return;
    }

    public static final void z(com.google.android.material.bottomsheet.BottomSheetDialog p0, android.content.DialogInterface p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$dialog");
        android.view.View v0_1 = p0.findViewById(com.google.android.material.R$id.design_bottom_sheet);
        if (v0_1 != null) {
            v0_1.setBackgroundColor(0);
        }
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setStyle(1, com.yunke.home.R$style.BottomDialog);
        return;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p1)
    {
        com.google.android.material.bottomsheet.BottomSheetDialog v0_0 = super.onCreateDialog(p1);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        com.google.android.material.bottomsheet.BottomSheetDialog v0_1 = ((com.google.android.material.bottomsheet.BottomSheetDialog) v0_0);
        v0_1.setOnShowListener(new com.yunke.home.ui.newai.agents.c(v0_1));
        return v0_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p4, android.view.ViewGroup p5, android.os.Bundle p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "inflater");
        com.yunke.home.databinding.BottomSheetAgentOptionBinding v4_1 = com.yunke.home.databinding.BottomSheetAgentOptionBinding.inflate(p4, p5, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "inflate(...)");
        String v5_3 = this.getArguments();
        if (v5_3 != null) {
            String v5_1 = v5_3.getString("agent_id");
            if (v5_1 != null) {
                android.widget.TextView v0_1 = this.getArguments();
                int v1 = -1;
                if (v0_1 != null) {
                    v1 = v0_1.getInt("position", -1);
                }
                v4_1.tvEditAgent.setOnClickListener(new com.yunke.home.ui.newai.agents.a(this, v5_1, v1));
                v4_1.tvDeleteAgent.setOnClickListener(new com.yunke.home.ui.newai.agents.b(this, v5_1, v1));
                androidx.constraintlayout.widget.ConstraintLayout v3_1 = v4_1.getRoot();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getRoot(...)");
                return v3_1;
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = v4_1.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getRoot(...)");
        return v3_2;
    }
}
