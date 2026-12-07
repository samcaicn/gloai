package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryHomeActivity$initIndicator$1 extends v3.a {
    final synthetic java.util.List b;
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity c;

    ScriptLibraryHomeActivity$initIndicator$1(java.util.List p1, com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p2)
    {
        this.b = p1;
        this.c = p2;
        return;
    }

    public static synthetic void i(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p0, int p1, android.view.View p2)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initIndicator$1.j(p0, p1, p2);
        return;
    }

    private static final void j(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        androidx.viewpager2.widget.ViewPager2 v0_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.K(p0);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.vp.setCurrentItem(p1);
        return;
    }

    public int a()
    {
        return this.b.size();
    }

    public v3.c b(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        return 0;
    }

    public v3.d c(android.content.Context p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgePagerTitleView(p4);
        v0_2.setAutoCancelBadge(1);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView v1_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView(p4);
        v1_2.setPadding(com.yunke.helper.ui.DpUtil.a(p4, 8), 0, com.yunke.helper.ui.DpUtil.a(p4, 8), 0);
        v1_2.setTextSize(1097859072);
        v1_2.setNormalColor(android.graphics.Color.parseColor("#64748E"));
        v1_2.setSelectedColor(android.graphics.Color.parseColor("#1D7BFF"));
        v1_2.setText(((com.yunke.common.net.entity.ScriptGroupEntity) this.b.get(p5)).getName());
        v1_2.setOnClickListener(new com.yunke.helper.ui.wxWindows.scriptLibrary.e(this.c, p5));
        v0_2.setInnerPagerTitleView(v1_2);
        return v0_2;
    }
}
