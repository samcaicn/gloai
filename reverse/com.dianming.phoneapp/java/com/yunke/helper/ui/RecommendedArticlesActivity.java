package com.yunke.helper.ui;
public final class RecommendedArticlesActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ActivityRecommendedArticlesBinding a;
    private net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator b;

    static RecommendedArticlesActivity()
    {
        return;
    }

    public RecommendedArticlesActivity()
    {
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityRecommendedArticlesBinding J(com.yunke.helper.ui.RecommendedArticlesActivity p0)
    {
        return p0.a;
    }

    public static final synthetic void K(com.yunke.helper.ui.RecommendedArticlesActivity p0, java.util.List p1)
    {
        p0.M(p1);
        return;
    }

    public static final synthetic void L(com.yunke.helper.ui.RecommendedArticlesActivity p0, java.util.List p1)
    {
        p0.N(p1);
        return;
    }

    private final void M(java.util.List p5)
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this);
        this.b = v0_1;
        v0_1.setFollowTouch(1);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_2 = this.b;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_2 = 0;
        }
        v0_2.setFollowTouch(1);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_3 = 0;
        }
        v0_3.setSkimOver(1);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_4 = 0;
        }
        v0_4.setScrollPivotX(1050253722);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_5 = 0;
        }
        v0_5.setAdapter(new com.yunke.helper.ui.RecommendedArticlesActivity$initIndicator$1(p5, this));
        net.lucode.hackware.magicindicator.MagicIndicator v5_1 = this.b;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v5_1 = 0;
        }
        v5_1.o();
        net.lucode.hackware.magicindicator.MagicIndicator v5_2 = this.a;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        net.lucode.hackware.magicindicator.MagicIndicator v5_4 = v5_2.tlArticleCategory;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_6 = this.b;
        if (v0_6 != null) {
            v3 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v5_4.setNavigator(v3);
        return;
    }

    private final void N(java.util.List p5)
    {
        com.yunke.helper.ui.RecommendedArticlesActivity$initViewPager$2 v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityRecommendedArticlesBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vpArticle.setAdapter(new com.yunke.helper.ui.RecommendedArticlesActivity$initViewPager$1(this, p5));
        androidx.viewpager2.widget.ViewPager2 v5_1 = this.a;
        if (v5_1 != null) {
            v1 = v5_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.vpArticle.registerOnPageChangeCallback(new com.yunke.helper.ui.RecommendedArticlesActivity$initViewPager$2(this));
        return;
    }

    protected void initView()
    {
        retrofit2.Call v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "推荐文章");
        com.yunke.common.net.d.witchNewWxz().V1().enqueue(new com.yunke.helper.ui.RecommendedArticlesActivity$initView$1(this));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityRecommendedArticlesBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…mmendedArticlesActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
