package com.yunke.home.ui.liveStream.interaction.remote;
public final class ChooseRemoteInteractionTypeFragment$a extends w4.a {
    public final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment b;

    public ChooseRemoteInteractionTypeFragment$a(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p1)
    {
        this.b = p1;
        return;
    }

    public static synthetic void h(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$a.i(p0, p1, p2);
        return;
    }

    public static final void i(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        ((com.yunke.home.databinding.FragmentChooseInteractionTypeBinding) p0.getVb()).vp.setCurrentItem(p1);
        return;
    }

    public int a()
    {
        return com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment.z(this.b).size();
    }

    public w4.c b(android.content.Context p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        return 0;
    }

    public w4.d c(android.content.Context p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView(this.b.requireContext());
        android.widget.TextView v1_7 = a3.b.a(p4, 2);
        x.c.q(v0_2, a3.b.a(p4, 69));
        v0_2.setPadding(v1_7, v1_7, v1_7, v1_7);
        com.yunke.home.ui.liveStream.interaction.remote.c v4_5 = android.view.LayoutInflater.from(this.b.requireContext()).inflate(com.yunke.home.R$layout.layout_group_type_tab, 0);
        android.widget.TextView v1_3 = ((android.widget.TextView) v4_5.findViewById(com.yunke.home.R$id.tv_title));
        v1_3.setText(((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment.z(this.b).get(p5)).getName());
        v0_2.setContentView(v4_5);
        v0_2.setOnPagerTitleChangeListener(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$a$a(v1_3, v4_5));
        v0_2.setOnClickListener(new com.yunke.home.ui.liveStream.interaction.remote.c(this.b, p5));
        return v0_2;
    }
}
