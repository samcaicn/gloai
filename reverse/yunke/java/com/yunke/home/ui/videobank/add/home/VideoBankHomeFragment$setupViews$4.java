package com.yunke.home.ui.videobank.add.home;
public final class VideoBankHomeFragment$setupViews$4 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final synthetic com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment a;

    public VideoBankHomeFragment$setupViews$4(com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p1)
    {
        if (p1 != null) {
            return com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.Companion.newInstance(1);
        } else {
            return com.yunke.home.ui.videobank.add.local.LocalVideoTabFragment.Companion.newInstance(1);
        }
    }

    public int getItemCount()
    {
        return com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment.C(this.a).length;
    }
}
