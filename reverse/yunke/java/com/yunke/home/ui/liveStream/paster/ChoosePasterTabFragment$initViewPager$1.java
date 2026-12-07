package com.yunke.home.ui.liveStream.paster;
public final class ChoosePasterTabFragment$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final synthetic com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment a;

    public ChoosePasterTabFragment$initViewPager$1(com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p1)
    {
        return ((androidx.fragment.app.Fragment) com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment.z(this.a).get(p1));
    }

    public int getItemCount()
    {
        return com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment.A(this.a).size();
    }
}
