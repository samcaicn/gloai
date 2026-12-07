package com.yunke.helper.ui.materialHome.frag;
public final class HomeIntelligentAssistantFragment$initVp$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {

    HomeIntelligentAssistantFragment$initVp$1(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p1)
    {
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p1)
    {
        return new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomBaseFragment();
    }

    public int getItemCount()
    {
        return 1;
    }
}
