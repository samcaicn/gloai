package com.yunke.view;
 class c extends com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior {
    private com.google.android.material.appbar.AppBarLayout a;

    public c()
    {
        return;
    }

    public c(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        return;
    }

    private int a(com.google.android.material.appbar.AppBarLayout p2)
    {
        return (p2.getTotalScrollRange() + p2.getTop());
    }

    public boolean onDependentViewChanged(androidx.coordinatorlayout.widget.CoordinatorLayout p7, android.view.View p8, android.view.View p9)
    {
        if (this.a == null) {
            this.a = ((com.google.android.material.appbar.AppBarLayout) p9);
        }
        int v0_2;
        boolean v7_1 = super.onDependentViewChanged(p7, p8, p9);
        int v9_2 = this.a(this.a);
        if (v9_2 == p8.getPaddingBottom()) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        if (v0_2 != 0) {
            p8.setPadding(p8.getPaddingLeft(), p8.getPaddingTop(), p8.getPaddingRight(), v9_2);
            p8.requestLayout();
        }
        if ((v0_2 == 0) && (!v7_1)) {
            return 0;
        } else {
            return 1;
        }
    }
}
