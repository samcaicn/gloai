package com.yunke.helper.ui.materialHome.frag;
public final class HomeMaterialFragment$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic java.util.List a;

    HomeMaterialFragment$initViewPager$1(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1, java.util.List p2)
    {
        this.a = p2;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p4)
    {
        return new com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment().E(com.yunke.util.GsonUtils.a.d(this.a.get(p4)));
    }

    public int getItemCount()
    {
        return this.a.size();
    }
}
