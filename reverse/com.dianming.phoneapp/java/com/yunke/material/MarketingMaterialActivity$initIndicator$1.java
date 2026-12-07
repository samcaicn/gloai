package com.yunke.material;
public final class MarketingMaterialActivity$initIndicator$1 extends v3.a {
    final synthetic java.util.ArrayList b;
    final synthetic com.yunke.material.MarketingMaterialActivity c;

    MarketingMaterialActivity$initIndicator$1(java.util.ArrayList p1, com.yunke.material.MarketingMaterialActivity p2)
    {
        this.b = p1;
        this.c = p2;
        return;
    }

    public static synthetic void i(com.yunke.material.MarketingMaterialActivity p0, int p1, android.view.View p2)
    {
        com.yunke.material.MarketingMaterialActivity$initIndicator$1.j(p0, p1, p2);
        return;
    }

    private static final void j(com.yunke.material.MarketingMaterialActivity p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        androidx.viewpager2.widget.ViewPager2 v0_1 = com.yunke.material.MarketingMaterialActivity.M(p0);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.vpMaterial.setCurrentItem(p1);
        return;
    }

    public int a()
    {
        return this.b.size();
    }

    public v3.c b(android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator(p6);
        v0_2.setYOffset(((float) i3.a.a(p6, 4)));
        v0_2.setRoundRadius(((float) i3.a.a(this.c, 2)));
        v0_2.setColors(new Integer[] {Integer.valueOf(this.c.getResources().getColor(com.yunke.material.R$color.individualMaterialColor, 0))}));
        v0_2.setLineWidth(((float) i3.a.a(this.c, 8)));
        v0_2.setLineHeight(((float) i3.a.a(this.c, 4)));
        v0_2.setMode(2);
        return v0_2;
    }

    public v3.d c(android.content.Context p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView(p3);
        v0_2.setPadding(com.blankj.utilcode.util.k1.b(1084227584), 0, com.blankj.utilcode.util.k1.b(1084227584), 0);
        v0_2.setTextSize(1098907648);
        v0_2.setNormalColor(android.graphics.Color.parseColor("#ADADAD"));
        v0_2.setSelectedColor(android.graphics.Color.parseColor("#333333"));
        v0_2.setText(((com.yunke.common.net.entity.MaterialTypeEnum) this.b.get(p4)).getTypeName());
        v0_2.setOnClickListener(new com.yunke.material.x(this.c, p4));
        return v0_2;
    }
}
