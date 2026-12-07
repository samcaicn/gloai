package com.yunke.view.bottomNavigationView;
 class BottomNavigationViewInner$b implements androidx.viewpager.widget.ViewPager$OnPageChangeListener {
    private final ref.WeakReference a;

    public BottomNavigationViewInner$b(com.yunke.view.bottomNavigationView.BottomNavigationViewInner p2)
    {
        this.a = new ref.WeakReference(p2);
        return;
    }

    public void onPageScrollStateChanged(int p1)
    {
        return;
    }

    public void onPageScrolled(int p1, float p2, int p3)
    {
        return;
    }

    public void onPageSelected(int p3)
    {
        com.yunke.view.bottomNavigationView.BottomNavigationViewInner v0_2 = ((com.yunke.view.bottomNavigationView.BottomNavigationViewInner) this.a.get());
        if ((v0_2 != null) && (!com.yunke.view.bottomNavigationView.BottomNavigationViewInner.b())) {
            v0_2.q(p3);
        }
        return;
    }
}
