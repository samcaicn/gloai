package com.yunke.home.ui.liveStream.interaction.remote;
public final class ChooseRemoteInteractionTypeFragment$initViewPager$2 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    public final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment a;

    public ChooseRemoteInteractionTypeFragment$initViewPager$2(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onPageScrollStateChanged(int p1)
    {
        super.onPageScrollStateChanged(p1);
        ((com.yunke.home.databinding.FragmentChooseInteractionTypeBinding) this.a.getVb()).magicIndicator.a(p1);
        return;
    }

    public void onPageScrolled(int p1, float p2, int p3)
    {
        super.onPageScrolled(p1, p2, p3);
        ((com.yunke.home.databinding.FragmentChooseInteractionTypeBinding) this.a.getVb()).magicIndicator.b(p1, p2, p3);
        return;
    }

    public void onPageSelected(int p2)
    {
        super.onPageSelected(p2);
        com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment.F(this.a, p2);
        ((com.yunke.home.databinding.FragmentChooseInteractionTypeBinding) this.a.getVb()).magicIndicator.c(p2);
        return;
    }
}
