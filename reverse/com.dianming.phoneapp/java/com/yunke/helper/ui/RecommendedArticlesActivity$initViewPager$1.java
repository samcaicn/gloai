package com.yunke.helper.ui;
public final class RecommendedArticlesActivity$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic java.util.List a;

    RecommendedArticlesActivity$initViewPager$1(com.yunke.helper.ui.RecommendedArticlesActivity p1, java.util.List p2)
    {
        this.a = p2;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p2)
    {
        return new com.yunke.helper.ui.probe.frag.PlatformArticleFragment().v(((com.yunke.common.net.entity.NameIdEntity) this.a.get(p2)));
    }

    public int getItemCount()
    {
        return this.a.size();
    }
}
