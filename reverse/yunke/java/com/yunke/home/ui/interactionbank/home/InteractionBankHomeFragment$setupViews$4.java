package com.yunke.home.ui.interactionbank.home;
public final class InteractionBankHomeFragment$setupViews$4 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final synthetic com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment a;

    public InteractionBankHomeFragment$setupViews$4(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p1)
    {
        if (p1 != null) {
            return com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.Companion.newInstance(1);
        } else {
            return com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment.Companion.newInstance(1);
        }
    }

    public int getItemCount()
    {
        return com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment.C(this.a).length;
    }
}
