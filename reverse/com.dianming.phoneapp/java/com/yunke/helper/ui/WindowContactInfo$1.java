package com.yunke.helper.ui;
 class WindowContactInfo$1 extends v3.a {
    final synthetic com.yunke.helper.ui.WindowContactInfo b;

    WindowContactInfo$1(com.yunke.helper.ui.WindowContactInfo p1)
    {
        this.b = p1;
        return;
    }

    public int a()
    {
        return com.yunke.helper.ui.WindowContactInfo.e(this.b).getCount();
    }

    public v3.c b(android.content.Context p6)
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator(p6);
        v0_1.setYOffset(((float) com.yunke.helper.ui.DpUtil.a(p6, 0)));
        v0_1.setRoundRadius(((float) i3.a.a(p6, 2)));
        v0_1.setColors(new Integer[] {Integer.valueOf(this.b.getResources().getColor(2131099987, 0))}));
        v0_1.setLineWidth(((float) i3.a.a(p6, 32)));
        v0_1.setLineHeight(((float) i3.a.a(p6, 2)));
        v0_1.setMode(2);
        return v0_1;
    }

    public v3.d c(android.content.Context p4, int p5)
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView(p4);
        v0_1.setIncludeFontPadding(0);
        v0_1.setPadding(com.yunke.helper.ui.DpUtil.a(p4, 5), 0, com.yunke.helper.ui.DpUtil.a(p4, 5), 0);
        v0_1.setTextSize(1097859072);
        v0_1.setNormalColor(android.graphics.Color.parseColor("#66333333"));
        v0_1.setSelectedColor(android.graphics.Color.parseColor("#FF333333"));
        v0_1.setText(String.valueOf(com.yunke.helper.ui.WindowContactInfo.e(this.b).getPageTitle(p5)));
        v0_1.setOnClickListener(new com.yunke.helper.ui.WindowContactInfo$1$1(this, p5));
        return v0_1;
    }
}
