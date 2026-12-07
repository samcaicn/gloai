package com.yunke.home.ui.task;
public final class LiveTaskBaseFragment$a extends w4.a {
    public final synthetic com.yunke.home.ui.task.LiveTaskBaseFragment b;

    public LiveTaskBaseFragment$a(com.yunke.home.ui.task.LiveTaskBaseFragment p1)
    {
        this.b = p1;
        return;
    }

    public static synthetic void h(com.yunke.home.ui.task.LiveTaskBaseFragment p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.task.LiveTaskBaseFragment$a.i(p0, p1, p2);
        return;
    }

    public static final void i(com.yunke.home.ui.task.LiveTaskBaseFragment p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        ((com.yunke.home.databinding.FragmentLiveTaskBaseBinding) p0.getVb()).vp.setCurrentItem(p1);
        return;
    }

    public int a()
    {
        return com.yunke.home.ui.task.LiveTaskBaseFragment.A(this.b).size();
    }

    public w4.c b(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator(p5);
        v0_2.setYOffset(((float) a3.b.a(p5, 4)));
        v0_2.setRoundRadius(((float) a3.b.a(p5, 2)));
        v0_2.setColors(new Integer[] {Integer.valueOf(this.b.getResources().getColor(com.yunke.home.R$color.color_0375ff, 0))}));
        v0_2.setLineWidth(((float) a3.b.a(p5, 13)));
        v0_2.setLineHeight(((float) a3.b.a(p5, 3)));
        v0_2.setMode(2);
        return v0_2;
    }

    public w4.d c(android.content.Context p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView(this.b.requireContext());
        v0_2.setPadding(a3.b.a(p4, 15), 0, a3.b.a(p4, 15), 0);
        com.yunke.home.ui.task.c v4_4 = android.view.LayoutInflater.from(this.b.requireContext()).inflate(com.yunke.home.R$layout.main_table_layout_no_img, 0);
        android.widget.TextView v1_4 = ((android.widget.TextView) v4_4.findViewById(com.yunke.home.R$id.tv_title));
        v1_4.setText(((CharSequence) com.yunke.home.ui.task.LiveTaskBaseFragment.A(this.b).get(p5)));
        v0_2.setContentView(v4_4);
        v0_2.setOnPagerTitleChangeListener(new com.yunke.home.ui.task.LiveTaskBaseFragment$a$a(v1_4));
        v0_2.setOnClickListener(new com.yunke.home.ui.task.c(this.b, p5));
        return v0_2;
    }
}
