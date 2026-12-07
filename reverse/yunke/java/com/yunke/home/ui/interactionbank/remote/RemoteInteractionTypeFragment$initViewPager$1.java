package com.yunke.home.ui.interactionbank.remote;
public final class RemoteInteractionTypeFragment$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionTypeFragment a;

    public RemoteInteractionTypeFragment$initViewPager$1(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTypeFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p3)
    {
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment v0_1 = new com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment();
        android.os.Parcelable v2_1 = this.a;
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putParcelable("group_vo", ((android.os.Parcelable) com.yunke.home.ui.interactionbank.remote.RemoteInteractionTypeFragment.A(v2_1).get(p3)));
        v0_1.setArguments(v1_1);
        return v0_1;
    }

    public int getItemCount()
    {
        return com.yunke.home.ui.interactionbank.remote.RemoteInteractionTypeFragment.A(this.a).size();
    }
}
