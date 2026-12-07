package com.yunke.home.ui.liveStream.interaction.remote;
public final class ChooseRemoteInteractionTypeFragment$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment a;

    public ChooseRemoteInteractionTypeFragment$initViewPager$1(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p4)
    {
        com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment v0_1 = new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment();
        com.yunke.api.live.model.RoomType v3_1 = this.a;
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putParcelable("group_vo", ((android.os.Parcelable) com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment.z(v3_1).get(p4)));
        String v4_1 = com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment.A(v3_1);
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
            v4_1 = 0;
        }
        v1_1.putString("group_name", v4_1.getName());
        v1_1.putSerializable("live_platform", com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment.B(v3_1));
        v1_1.putSerializable("room_type", com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment.C(v3_1));
        v0_1.setArguments(v1_1);
        return v0_1;
    }

    public int getItemCount()
    {
        return com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment.z(this.a).size();
    }
}
