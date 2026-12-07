package com.yunke.home.ui.task;
public final class LiveTaskBaseFragment$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    public final synthetic com.yunke.home.ui.task.LiveTaskBaseFragment a;

    public LiveTaskBaseFragment$initViewPager$1(com.yunke.home.ui.task.LiveTaskBaseFragment p1)
    {
        this.a = p1;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p3)
    {
        com.yunke.home.ui.task.LiveTaskListFragment v0_1 = new com.yunke.home.ui.task.LiveTaskListFragment();
        int v2_2 = this.a;
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putInt("type", ((Number) com.yunke.home.ui.task.LiveTaskBaseFragment.z(v2_2).get(p3)).intValue());
        v0_1.setArguments(v1_1);
        return v0_1;
    }

    public int getItemCount()
    {
        return com.yunke.home.ui.task.LiveTaskBaseFragment.A(this.a).size();
    }
}
