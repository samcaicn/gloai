package com.yunke.home.ui.voicebank.add.home;
public final class VoiceBankHomeFragment$setupViews$4 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final synthetic com.yunke.home.ui.voicebank.add.home.VoiceBankHomeFragment a;

    public VoiceBankHomeFragment$setupViews$4(com.yunke.home.ui.voicebank.add.home.VoiceBankHomeFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p1)
    {
        if (p1 != null) {
            return com.yunke.home.ui.voicebank.add.cloud.CloudAudioByGroupFragment.Companion.newInstance(1);
        } else {
            return com.yunke.home.ui.voicebank.add.local.LocalAudioTabFragment.Companion.newInstance(1);
        }
    }

    public int getItemCount()
    {
        return com.yunke.home.ui.voicebank.add.home.VoiceBankHomeFragment.C(this.a).length;
    }
}
