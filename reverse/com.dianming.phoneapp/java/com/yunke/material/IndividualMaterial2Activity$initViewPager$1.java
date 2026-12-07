package com.yunke.material;
public final class IndividualMaterial2Activity$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic java.util.ArrayList a;

    IndividualMaterial2Activity$initViewPager$1(com.yunke.material.IndividualMaterial2Activity p1, java.util.ArrayList p2)
    {
        this.a = p2;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p3)
    {
        return new com.yunke.material.frag.IndividualMaterialFragment().Z(((com.yunke.common.net.entity.MaterialTypeEnum) this.a.get(p3)).getType());
    }

    public int getItemCount()
    {
        return this.a.size();
    }
}
