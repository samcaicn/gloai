package com.yunke.home.ui.alai.agents;
public final class ALAgentsBaseFragment$buildCreateCardAdapter$1 extends androidx.recyclerview.widget.RecyclerView$Adapter {
    public final synthetic com.yunke.home.ui.alai.agents.ALAgentsBaseFragment a;

    public ALAgentsBaseFragment$buildCreateCardAdapter$1(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void e(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$buildCreateCardAdapter$1.f(p0, p1);
        return;
    }

    public static final void f(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.content.Context v1_1 = p1.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.newai.agents.create.ALCreateAgentActivity.Companion.start(v1_1);
        return;
    }

    public int getItemCount()
    {
        return 1;
    }

    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "holder");
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        android.view.View v2_3 = com.yunke.home.databinding.ItemAgentCreateBinding.inflate(android.view.LayoutInflater.from(p2.getContext()), p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "inflate(...)");
        com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$buildCreateCardAdapter$1$onCreateViewHolder$holder$1 v3_2 = new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$buildCreateCardAdapter$1$onCreateViewHolder$holder$1(v2_3.getRoot());
        v3_2.itemView.setOnClickListener(new com.yunke.home.ui.alai.agents.g(this.a));
        return v3_2;
    }
}
