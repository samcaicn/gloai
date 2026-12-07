package com.yunke.helper.ui.wxcontacts;
public final class AddressBookCustomerDetailsActivity$initIndicator$1 extends v3.a {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity b;

    AddressBookCustomerDetailsActivity$initIndicator$1(com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity p1)
    {
        this.b = p1;
        return;
    }

    public static synthetic void i(com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity p0, int p1, android.view.View p2)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity$initIndicator$1.j(p0, p1, p2);
        return;
    }

    private static final void j(com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        androidx.viewpager2.widget.ViewPager2 v0_1 = com.yunke.helper.ui.wxcontacts.AddressBookCustomerDetailsActivity.K(p0);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.viewPager.setCurrentItem(p1);
        return;
    }

    public int a()
    {
        return this.b.R().size();
    }

    public v3.c b(android.content.Context p7)
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator(p7);
        v0_1.setYOffset(((float) com.yunke.helper.ui.DpUtil.a(p7, 4)));
        v0_1.setRoundRadius(((float) i3.a.a(p7, 2)));
        v0_1.setColors(new Integer[] {Integer.valueOf(this.b.getResources().getColor(2131099987, 0))}));
        v0_1.setLineWidth(((float) i3.a.a(p7, 8)));
        v0_1.setLineHeight(((float) i3.a.a(p7, 4)));
        v0_1.setMode(2);
        return v0_1;
    }

    public v3.d c(android.content.Context p4, int p5)
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView(p4);
        v0_1.setAutoCancelBadge(1);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView v1_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView(p4);
        v1_2.setPadding(com.yunke.helper.ui.DpUtil.a(p4, 15), 0, com.yunke.helper.ui.DpUtil.a(p4, 15), 0);
        v1_2.setTextSize(1099431936);
        v1_2.setNormalColor(android.graphics.Color.parseColor("#999999"));
        v1_2.setSelectedColor(android.graphics.Color.parseColor("#1A1A1A"));
        v1_2.setText(((CharSequence) this.b.R().get(p5)));
        v1_2.setOnClickListener(new com.yunke.helper.ui.wxcontacts.b(this.b, p5));
        v0_1.setInnerPagerTitleView(v1_2);
        return v0_1;
    }
}
