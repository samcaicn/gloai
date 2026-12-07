package com.yunke.helper.ui.tiktok;
public final class TokerHistoryActivity$initViewPager$2 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    final synthetic com.yunke.helper.ui.tiktok.TokerHistoryActivity a;

    TokerHistoryActivity$initViewPager$2(com.yunke.helper.ui.tiktok.TokerHistoryActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onPageScrollStateChanged(int p2)
    {
        super.onPageScrollStateChanged(p2);
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = com.yunke.helper.ui.tiktok.TokerHistoryActivity.K(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.magicIndicator.a(p2);
        return;
    }

    public void onPageScrolled(int p2, float p3, int p4)
    {
        super.onPageScrolled(p2, p3, p4);
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = com.yunke.helper.ui.tiktok.TokerHistoryActivity.K(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.magicIndicator.b(p2, p3, p4);
        return;
    }

    public void onPageSelected(int p2)
    {
        super.onPageSelected(p2);
        com.yunke.helper.ui.tiktok.TokerHistoryActivity.M(this.a, p2);
        net.lucode.hackware.magicindicator.MagicIndicator v0_3 = com.yunke.helper.ui.tiktok.TokerHistoryActivity.K(this.a);
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.magicIndicator.c(p2);
        return;
    }
}
