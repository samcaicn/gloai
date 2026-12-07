package com.yunke.helper.ui.window.frag;
public final class WxCustomerInformationFragment$initIndicator$1 extends v3.a {
    final synthetic com.yunke.helper.ui.window.frag.WxCustomerInformationFragment b;

    WxCustomerInformationFragment$initIndicator$1(com.yunke.helper.ui.window.frag.WxCustomerInformationFragment p1)
    {
        this.b = p1;
        return;
    }

    public static synthetic void i(com.yunke.helper.ui.window.frag.WxCustomerInformationFragment p0, int p1, android.view.View p2)
    {
        com.yunke.helper.ui.window.frag.WxCustomerInformationFragment$initIndicator$1.j(p0, p1, p2);
        return;
    }

    private static final void j(com.yunke.helper.ui.window.frag.WxCustomerInformationFragment p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        androidx.viewpager.widget.ViewPager v0_1 = com.yunke.helper.ui.window.frag.WxCustomerInformationFragment.q(p0);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.viewPager.setCurrentItem(p1);
        return;
    }

    public int a()
    {
        int v0_1 = com.yunke.helper.ui.window.frag.WxCustomerInformationFragment.r(this.b);
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        return v0_1.getCount();
    }

    public v3.c b(android.content.Context p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator(p7);
        v0_2.setYOffset(((float) com.yunke.helper.ui.DpUtil.a(p7, 4)));
        v0_2.setRoundRadius(((float) com.yunke.helper.ui.DpUtil.a(p7, 2)));
        v0_2.setColors(new Integer[] {Integer.valueOf(this.b.getResources().getColor(2131099987, 0))}));
        v0_2.setLineWidth(((float) com.yunke.helper.ui.DpUtil.a(p7, 8)));
        v0_2.setLineHeight(((float) com.yunke.helper.ui.DpUtil.a(p7, 4)));
        v0_2.setMode(2);
        return v0_2;
    }

    public v3.d c(android.content.Context p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView(p3);
        v0_2.setPadding(com.yunke.helper.ui.DpUtil.a(p3, 5), 0, com.yunke.helper.ui.DpUtil.a(p3, 5), 0);
        v0_2.setTextSize(1098907648);
        v0_2.setNormalColor(android.graphics.Color.parseColor("#ADADAD"));
        v0_2.setSelectedColor(android.graphics.Color.parseColor("#333333"));
        v0_2.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        com.yunke.helper.ui.window.frag.WxCustomerInformationFragment v3_7 = com.yunke.helper.ui.window.frag.WxCustomerInformationFragment.r(this.b);
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_7 = 0;
        }
        v0_2.setText(String.valueOf(v3_7.getPageTitle(p4)));
        v0_2.setOnClickListener(new com.yunke.helper.ui.window.frag.b(this.b, p4));
        return v0_2;
    }
}
