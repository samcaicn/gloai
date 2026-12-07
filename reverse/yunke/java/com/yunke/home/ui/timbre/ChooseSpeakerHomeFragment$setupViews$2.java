package com.yunke.home.ui.timbre;
public final class ChooseSpeakerHomeFragment$setupViews$2 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final synthetic com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment a;

    public ChooseSpeakerHomeFragment$setupViews$2(com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p1)
    {
        int v1_1;
        if (p1 != 0) {
            v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        return com.yunke.home.ui.timbre.ChooseSpeakerTabFragment.Companion.newInstance(v1_1);
    }

    public int getItemCount()
    {
        return com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment.C(this.a).length;
    }
}
