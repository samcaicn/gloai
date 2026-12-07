package com.yunke.home.ui.alai.agents;
public final class ALAgentsFragment$onViewCreated$3 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final synthetic com.yunke.home.ui.alai.agents.ALAgentsFragment a;

    public ALAgentsFragment$onViewCreated$3(com.yunke.home.ui.alai.agents.ALAgentsFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p3)
    {
        com.yunke.home.ui.alai.agents.ALAgentsBaseFragment v3_1 = new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment();
        String v2_1 = this.a;
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("id", com.yunke.home.ui.alai.agents.ALAgentsFragment.A(v2_1));
        v3_1.setArguments(v0_1);
        return v3_1;
    }

    public int getItemCount()
    {
        return 1;
    }
}
