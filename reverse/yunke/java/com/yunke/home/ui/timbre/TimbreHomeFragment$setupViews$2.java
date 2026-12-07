package com.yunke.home.ui.timbre;
public final class TimbreHomeFragment$setupViews$2 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final synthetic com.yunke.home.ui.timbre.TimbreHomeFragment a;

    public TimbreHomeFragment$setupViews$2(com.yunke.home.ui.timbre.TimbreHomeFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p1)
    {
        if (p1 != 0) {
            com.yunke.home.ui.timbre.SystemSpeakListFragment v0_0 = new com.yunke.home.ui.timbre.SystemSpeakListFragment;
            v0_0();
            return v0_0;
        } else {
            com.yunke.home.ui.timbre.SystemSpeakListFragment v0_1 = new com.yunke.home.ui.timbre.MySpeakListFragment;
            v0_1();
            return v0_1;
        }
    }

    public int getItemCount()
    {
        return com.yunke.home.ui.timbre.TimbreHomeFragment.B(this.a).length;
    }
}
