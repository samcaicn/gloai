package com.yunke.home.ui.goods;
public final class GoodsDetailActivity$setupMainPager$2 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    public final synthetic com.yunke.home.ui.goods.GoodsDetailActivity a;
    public final synthetic java.util.List b;

    public GoodsDetailActivity$setupMainPager$2(com.yunke.home.ui.goods.GoodsDetailActivity p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onPageSelected(int p3)
    {
        android.widget.TextView v0_1 = com.yunke.home.ui.goods.GoodsDetailActivity.n(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_1 = 0;
        }
        android.widget.TextView v0_3 = v0_1.tvPageIndicator;
        String v3_2 = (p3 + 1);
        String v2_1 = this.b.size();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v3_2);
        v1_1.append("/");
        v1_1.append(v2_1);
        v0_3.setText(v1_1.toString());
        return;
    }
}
