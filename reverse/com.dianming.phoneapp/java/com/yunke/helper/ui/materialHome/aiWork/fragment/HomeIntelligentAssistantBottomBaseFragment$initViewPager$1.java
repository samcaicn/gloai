package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class HomeIntelligentAssistantBottomBaseFragment$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {

    HomeIntelligentAssistantBottomBaseFragment$initViewPager$1(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomBaseFragment p1)
    {
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p1)
    {
        if (p1 != null) {
            return new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment();
        } else {
            return new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment();
        }
    }

    public int getItemCount()
    {
        return 1;
    }
}
