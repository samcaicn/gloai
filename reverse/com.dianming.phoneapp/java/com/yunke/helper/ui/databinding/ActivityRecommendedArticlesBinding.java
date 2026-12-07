package com.yunke.helper.ui.databinding;
public final class ActivityRecommendedArticlesBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.TitlebarUI titleBar;
    public final net.lucode.hackware.magicindicator.MagicIndicator tlArticleCategory;
    public final android.view.View vLine;
    public final androidx.viewpager2.widget.ViewPager2 vpArticle;

    private ActivityRecommendedArticlesBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.view.TitlebarUI p2, net.lucode.hackware.magicindicator.MagicIndicator p3, android.view.View p4, androidx.viewpager2.widget.ViewPager2 p5)
    {
        this.rootView = p1;
        this.titleBar = p2;
        this.tlArticleCategory = p3;
        this.vLine = p4;
        this.vpArticle = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityRecommendedArticlesBinding bind(android.view.View p8)
    {
        int v0_0 = 2131364887;
        com.yunke.view.TitlebarUI v4_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364887));
        if (v4_1 != null) {
            v0_0 = 2131364894;
            net.lucode.hackware.magicindicator.MagicIndicator v5_0 = ((net.lucode.hackware.magicindicator.MagicIndicator) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364894));
            if (v5_0 != null) {
                v0_0 = 2131366258;
                android.view.View v6 = androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366258);
                if (v6 != null) {
                    v0_0 = 2131366364;
                    androidx.viewpager2.widget.ViewPager2 v7_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366364));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ActivityRecommendedArticlesBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityRecommendedArticlesBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityRecommendedArticlesBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityRecommendedArticlesBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityRecommendedArticlesBinding v2_1 = p2.inflate(2131558642, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityRecommendedArticlesBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
