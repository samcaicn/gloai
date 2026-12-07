package com.yunke.home.ui.liveStream.paster;
public final class ChoosePasterTabFragment$a extends w4.a {
    public final synthetic com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment b;

    public ChoosePasterTabFragment$a(com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment p1)
    {
        this.b = p1;
        return;
    }

    public static synthetic void h(com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment$a.i(p0, p1, p2);
        return;
    }

    public static final void i(com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        ((com.yunke.home.databinding.FragmentChooseVoiceBankBinding) p0.getVb()).vp.setCurrentItem(p1);
        return;
    }

    public int a()
    {
        return com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment.A(this.b).size();
    }

    public w4.c b(android.content.Context p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        return 0;
    }

    public w4.d c(android.content.Context p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView(this.b.requireContext());
        v0_2.setPadding(a3.b.a(p5, 25), 0, a3.b.a(p5, 25), 0);
        q2.a v5_4 = android.view.LayoutInflater.from(this.b.requireContext()).inflate(com.yunke.home.R$layout.main_table_layout, 0);
        android.widget.TextView v1_4 = ((android.widget.TextView) v5_4.findViewById(com.yunke.home.R$id.tv_title));
        android.widget.ImageView v2_3 = ((android.widget.ImageView) v5_4.findViewById(com.yunke.home.R$id.iv_bg));
        v1_4.setText(((CharSequence) com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment.A(this.b).get(p6)));
        v0_2.setContentView(v5_4);
        v0_2.setOnPagerTitleChangeListener(new com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment$a$a(v1_4, v2_3));
        v0_2.setOnClickListener(new q2.a(this.b, p6));
        return v0_2;
    }
}
