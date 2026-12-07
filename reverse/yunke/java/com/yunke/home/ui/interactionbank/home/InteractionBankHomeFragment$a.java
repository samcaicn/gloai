package com.yunke.home.ui.interactionbank.home;
public final class InteractionBankHomeFragment$a extends w4.a {
    public final synthetic com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment b;

    public InteractionBankHomeFragment$a(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p1)
    {
        this.b = p1;
        return;
    }

    public static synthetic void h(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment$a.i(p0, p1, p2);
        return;
    }

    public static final void i(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) p0.getVb()).vp.setCurrentItem(p1);
        return;
    }

    public int a()
    {
        return com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment.C(this.b).length;
    }

    public w4.c b(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator(p4);
        v0_2.setMode(2);
        Integer v4_10 = this.b.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "requireContext(...)");
        v0_2.setLineWidth(com.android.lib.base.utils.j.a(v4_10, 1095761920));
        Integer v4_3 = this.b.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "requireContext(...)");
        v0_2.setLineHeight(com.android.lib.base.utils.j.a(v4_3, 1077936128));
        Integer[] v3_2 = this.b.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
        v0_2.setRoundRadius(com.android.lib.base.utils.j.a(v3_2, 1077936128));
        v0_2.setColors(new Integer[] {Integer.valueOf(android.graphics.Color.parseColor("#07ADFF")), Integer.valueOf(android.graphics.Color.parseColor("#0375FF"))}));
        return v0_2;
    }

    public w4.d c(android.content.Context p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView(p6);
        v0_2.setPadding(a3.b.a(p6, 25), 0, a3.b.a(p6, 25), 0);
        p2.d v6_2 = android.view.LayoutInflater.from(p6).inflate(com.yunke.home.R$layout.main_table_layout_centered, 0);
        android.widget.TextView v1_3 = ((android.widget.TextView) v6_2.findViewById(com.yunke.home.R$id.tv_title));
        android.widget.ImageView v2_3 = ((android.widget.ImageView) v6_2.findViewById(com.yunke.home.R$id.iv_bg));
        String v3_0 = this.b;
        v1_3.setText(v3_0.getString(((Number) com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment.C(v3_0)[p7].getFirst()).intValue()));
        v0_2.setContentView(v6_2);
        v0_2.setOnPagerTitleChangeListener(new com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment$a$a(v1_3, v2_3));
        v0_2.setOnClickListener(new p2.d(this.b, p7));
        return v0_2;
    }
}
