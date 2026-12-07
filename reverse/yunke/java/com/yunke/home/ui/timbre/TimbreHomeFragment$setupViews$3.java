package com.yunke.home.ui.timbre;
public final class TimbreHomeFragment$setupViews$3 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    public final synthetic com.yunke.home.ui.timbre.TimbreHomeFragment a;

    public TimbreHomeFragment$setupViews$3(com.yunke.home.ui.timbre.TimbreHomeFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onPageScrollStateChanged(int p1)
    {
        super.onPageScrollStateChanged(p1);
        ((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.a.getVb()).magicIndicator.a(p1);
        return;
    }

    public void onPageScrolled(int p1, float p2, int p3)
    {
        super.onPageScrolled(p1, p2, p3);
        ((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.a.getVb()).magicIndicator.b(p1, p2, p3);
        return;
    }

    public void onPageSelected(int p2)
    {
        super.onPageSelected(p2);
        ((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.a.getVb()).magicIndicator.c(p2);
        com.yunke.home.ui.timbre.TimbreHomeFragment.C(this.a);
        return;
    }
}
