package com.yunke.helper.ui.materialHome.frag;
public final class HomeMaterialFragment$initViewPager$2 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment a;
    final synthetic java.util.List b;

    HomeMaterialFragment$initViewPager$2(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onPageScrollStateChanged(int p2)
    {
        super.onPageScrollStateChanged(p2);
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tlArticleCategory.a(p2);
        return;
    }

    public void onPageScrolled(int p2, float p3, int p4)
    {
        super.onPageScrolled(p2, p3, p4);
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tlArticleCategory.b(p2, p3, p4);
        return;
    }

    public void onPageSelected(int p7)
    {
        super.onPageSelected(p7);
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(this.a);
        com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding v1 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        String v3_4;
        int v4 = 0;
        if (((com.yunke.common.net.entity.MaterialGroupNameEntity) this.b.get(p7)).getIsAuth() != 1) {
            v3_4 = 8;
        } else {
            v3_4 = 0;
        }
        v0_2.ivAdd.setVisibility(v3_4);
        if (((com.yunke.common.net.entity.MaterialGroupNameEntity) this.b.get(p7)).getIsAuth() == 1) {
            v4 = 1;
        }
        String v3_10 = new StringBuilder();
        v3_10.append("--show--");
        v3_10.append(v4);
        com.yunke.util.LogUtils.a.c(v3_10.toString());
        net.lucode.hackware.magicindicator.MagicIndicator v0_4 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.r(this.a);
        if (v0_4 != null) {
            v1 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tlArticleCategory.c(p7);
        return;
    }
}
