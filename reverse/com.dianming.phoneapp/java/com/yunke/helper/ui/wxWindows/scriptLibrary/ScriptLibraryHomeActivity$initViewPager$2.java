package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryHomeActivity$initViewPager$2 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity a;
    final synthetic java.util.List b;

    ScriptLibraryHomeActivity$initViewPager$2(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onPageScrollStateChanged(int p2)
    {
        super.onPageScrollStateChanged(p2);
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.K(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.magicIndicator.a(p2);
        return;
    }

    public void onPageScrolled(int p2, float p3, int p4)
    {
        super.onPageScrolled(p2, p3, p4);
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.K(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.magicIndicator.b(p2, p3, p4);
        return;
    }

    public void onPageSelected(int p5)
    {
        super.onPageSelected(p5);
        String v0_6 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.K(this.a);
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.magicIndicator.c(p5);
        if ((p5 >= null) && (p5 < this.b.size())) {
            String v0_5 = ((com.yunke.common.net.entity.ScriptGroupEntity) this.b.get(p5));
            String v1_3 = ((com.yunke.common.net.entity.ScriptGroupEntity) this.b.get(p5)).getName();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("当前点击的  ");
            v2_1.append(v1_3);
            v2_1.append("     ---poooo");
            v2_1.append(p5);
            com.yunke.util.j.c("ScriptLibrary", v2_1.toString());
            com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.N(this.a).D(String.valueOf(v0_5.getId()));
        }
        return;
    }
}
