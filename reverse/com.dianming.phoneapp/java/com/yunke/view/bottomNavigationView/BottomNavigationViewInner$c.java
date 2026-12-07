package com.yunke.view.bottomNavigationView;
 class BottomNavigationViewInner$c implements com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemSelectedListener {
    private com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemSelectedListener a;
    private final ref.WeakReference b;
    private boolean c;
    private android.util.SparseIntArray d;
    private int e;

    BottomNavigationViewInner$c(androidx.viewpager.widget.ViewPager p2, com.yunke.view.bottomNavigationView.BottomNavigationViewInner p3, boolean p4, com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemSelectedListener p5)
    {
        this.e = -1;
        this.b = new ref.WeakReference(p2);
        this.a = p5;
        this.c = p4;
        android.view.Menu v2_1 = p3.getMenu();
        int v3_1 = v2_1.size();
        this.d = new android.util.SparseIntArray(v3_1);
        int v4_3 = 0;
        while (v4_3 < v3_1) {
            this.d.put(v2_1.getItem(v4_3).getItemId(), v4_3);
            v4_3++;
        }
        return;
    }

    public boolean onNavigationItemSelected(android.view.MenuItem p6)
    {
        int v0_1 = this.d.get(p6.getItemId());
        if (this.e != v0_1) {
            androidx.viewpager.widget.ViewPager v1_6 = this.a;
            if ((v1_6 == null) || (v1_6.onNavigationItemSelected(p6))) {
                androidx.viewpager.widget.ViewPager v1_3 = ((androidx.viewpager.widget.ViewPager) this.b.get());
                if (v1_3 != null) {
                    com.yunke.view.bottomNavigationView.BottomNavigationViewInner.c(1);
                    v1_3.setCurrentItem(this.d.get(p6.getItemId()), this.c);
                    com.yunke.view.bottomNavigationView.BottomNavigationViewInner.c(0);
                    this.e = v0_1;
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public void setOnNavigationItemSelectedListener(com.google.android.material.bottomnavigation.BottomNavigationView$OnNavigationItemSelectedListener p1)
    {
        this.a = p1;
        return;
    }
}
