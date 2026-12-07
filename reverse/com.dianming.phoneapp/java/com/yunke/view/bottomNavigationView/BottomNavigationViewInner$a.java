package com.yunke.view.bottomNavigationView;
 class BottomNavigationViewInner$a implements java.lang.Runnable {
    final synthetic android.widget.ImageView a;
    final synthetic com.yunke.view.bottomNavigationView.BottomNavigationViewInner b;

    BottomNavigationViewInner$a(com.yunke.view.bottomNavigationView.BottomNavigationViewInner p1, android.widget.ImageView p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void run()
    {
        com.yunke.view.bottomNavigationView.BottomNavigationViewInner v0 = this.b;
        v0.A((com.yunke.view.bottomNavigationView.BottomNavigationViewInner.a(v0) - this.a.getMeasuredHeight()));
        return;
    }
}
