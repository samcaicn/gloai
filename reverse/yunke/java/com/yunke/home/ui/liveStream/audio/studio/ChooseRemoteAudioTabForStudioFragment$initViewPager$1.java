package com.yunke.home.ui.liveStream.audio.studio;
public final class ChooseRemoteAudioTabForStudioFragment$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final synthetic com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment a;

    public ChooseRemoteAudioTabForStudioFragment$initViewPager$1(com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p3)
    {
        com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseAudioRemoteByGroupFragment v0_1 = new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseAudioRemoteByGroupFragment();
        String v2_2 = this.a;
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("group_id", ((com.yunke.home.model.vo.GroupVO) com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment.A(v2_2).get(p3)).getGroupId());
        v0_1.setArguments(v1_1);
        return v0_1;
    }

    public int getItemCount()
    {
        return com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment.A(this.a).size();
    }
}
