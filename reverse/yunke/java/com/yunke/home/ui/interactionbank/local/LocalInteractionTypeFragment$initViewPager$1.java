package com.yunke.home.ui.interactionbank.local;
public final class LocalInteractionTypeFragment$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment a;

    public LocalInteractionTypeFragment$initViewPager$1(com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p4)
    {
        com.yunke.home.ui.interactionbank.local.LocalInteractionFragment v0_1 = new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment();
        String v3_4 = this.a;
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putParcelable("group_vo", ((android.os.Parcelable) com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment.A(v3_4).get(p4)));
        String v3_1 = com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment.B(v3_4);
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
            v3_1 = 0;
        }
        v1_1.putString("group_name", v3_1.getName());
        v0_1.setArguments(v1_1);
        return v0_1;
    }

    public int getItemCount()
    {
        return com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment.A(this.a).size();
    }
}
