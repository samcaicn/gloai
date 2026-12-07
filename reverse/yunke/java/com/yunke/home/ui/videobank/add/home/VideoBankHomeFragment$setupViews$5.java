package com.yunke.home.ui.videobank.add.home;
public final class VideoBankHomeFragment$setupViews$5 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    public final synthetic com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment a;

    public VideoBankHomeFragment$setupViews$5(com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onPageScrollStateChanged(int p1)
    {
        super.onPageScrollStateChanged(p1);
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.a.getVb()).magicIndicator.a(p1);
        return;
    }

    public void onPageScrolled(int p1, float p2, int p3)
    {
        super.onPageScrolled(p1, p2, p3);
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.a.getVb()).magicIndicator.b(p1, p2, p3);
        return;
    }

    public void onPageSelected(int p2)
    {
        super.onPageSelected(p2);
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.a.getVb()).magicIndicator.c(p2);
        com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment.E(this.a);
        return;
    }
}
