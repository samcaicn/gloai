package com.yunke.material;
public final class WindowQuickReplyActivity$initViewPager$1 extends androidx.viewpager2.adapter.FragmentStateAdapter {
    final synthetic java.util.List a;

    WindowQuickReplyActivity$initViewPager$1(com.yunke.material.WindowQuickReplyActivity p1, java.util.List p2)
    {
        this.a = p2;
        super(p1);
        return;
    }

    public androidx.fragment.app.Fragment createFragment(int p3)
    {
        return new com.yunke.material.frag.WindowQuickReplyFragment().Q(((String) this.a.get(p3)));
    }

    public int getItemCount()
    {
        return this.a.size();
    }
}
