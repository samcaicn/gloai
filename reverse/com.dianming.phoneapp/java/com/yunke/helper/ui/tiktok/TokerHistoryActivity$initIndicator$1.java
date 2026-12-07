package com.yunke.helper.ui.tiktok;
public final class TokerHistoryActivity$initIndicator$1 extends v3.a {
    final synthetic com.yunke.helper.ui.tiktok.TokerHistoryActivity b;

    TokerHistoryActivity$initIndicator$1(com.yunke.helper.ui.tiktok.TokerHistoryActivity p1)
    {
        this.b = p1;
        return;
    }

    public static synthetic void i(com.yunke.helper.ui.tiktok.TokerHistoryActivity p0, int p1, android.view.View p2)
    {
        com.yunke.helper.ui.tiktok.TokerHistoryActivity$initIndicator$1.j(p0, p1, p2);
        return;
    }

    private static final void j(com.yunke.helper.ui.tiktok.TokerHistoryActivity p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        androidx.viewpager2.widget.ViewPager2 v0_1 = com.yunke.helper.ui.tiktok.TokerHistoryActivity.K(p0);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.vp.setCurrentItem(p1);
        return;
    }

    public int a()
    {
        return com.yunke.helper.ui.tiktok.TokerHistoryActivity.L(this.b).size();
    }

    public v3.c b(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        return 0;
    }

    public v3.d c(android.content.Context p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        com.yunke.helper.ui.tiktok.view.CommonSimplePagerTitleView v0_2 = new com.yunke.helper.ui.tiktok.view.CommonSimplePagerTitleView(p3);
        v0_2.setPadding(com.yunke.helper.ui.DpUtil.a(p3, 10), 0, com.yunke.helper.ui.DpUtil.a(p3, 10), 0);
        v0_2.setNormalColor(android.graphics.Color.parseColor("#666666"));
        v0_2.setSelectedColor(android.graphics.Color.parseColor("#333333"));
        v0_2.setTextSize(1097859072);
        v0_2.setText(((CharSequence) com.yunke.helper.ui.tiktok.TokerHistoryActivity.L(this.b).get(p4)));
        v0_2.setOnClickListener(new com.yunke.helper.ui.tiktok.u0(this.b, p4));
        return v0_2;
    }
}
