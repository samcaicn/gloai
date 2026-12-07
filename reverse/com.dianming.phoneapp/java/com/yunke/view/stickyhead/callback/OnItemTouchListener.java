package com.yunke.view.stickyhead.callback;
public class OnItemTouchListener implements androidx.recyclerview.widget.RecyclerView$OnItemTouchListener {
    private static final String l = "OnItemTouchListener";
    public static final int m = 255;
    private o3.a a;
    private android.view.View b;
    private int c;
    private android.view.GestureDetector d;
    private android.util.SparseArray e;
    private boolean f;
    private com.yunke.view.stickyhead.callback.b g;
    private int h;
    private boolean i;
    private androidx.recyclerview.widget.RecyclerView$Adapter j;
    private androidx.recyclerview.widget.RecyclerView k;

    public OnItemTouchListener(android.content.Context p3)
    {
        this.e = new android.util.SparseArray();
        this.d = new android.view.GestureDetector(p3, new com.yunke.view.stickyhead.callback.OnItemTouchListener$a(this, 0));
        return;
    }

    static bridge synthetic androidx.recyclerview.widget.RecyclerView$Adapter a(com.yunke.view.stickyhead.callback.OnItemTouchListener p0)
    {
        return p0.j;
    }

    static bridge synthetic boolean b(com.yunke.view.stickyhead.callback.OnItemTouchListener p0)
    {
        return p0.i;
    }

    static bridge synthetic android.view.GestureDetector c(com.yunke.view.stickyhead.callback.OnItemTouchListener p0)
    {
        return p0.d;
    }

    static bridge synthetic com.yunke.view.stickyhead.callback.b d(com.yunke.view.stickyhead.callback.OnItemTouchListener p0)
    {
        return p0.g;
    }

    static bridge synthetic boolean e(com.yunke.view.stickyhead.callback.OnItemTouchListener p0)
    {
        return p0.f;
    }

    static bridge synthetic int f(com.yunke.view.stickyhead.callback.OnItemTouchListener p0)
    {
        return p0.h;
    }

    static bridge synthetic int g(com.yunke.view.stickyhead.callback.OnItemTouchListener p0)
    {
        return p0.c;
    }

    static bridge synthetic android.view.View h(com.yunke.view.stickyhead.callback.OnItemTouchListener p0)
    {
        return p0.b;
    }

    static bridge synthetic void i(com.yunke.view.stickyhead.callback.OnItemTouchListener p0, android.view.MotionEvent p1)
    {
        p0.o(p1);
        return;
    }

    private void o(android.view.MotionEvent p7)
    {
        int v0_0 = p7.getX();
        int v7_7 = p7.getY();
        int v2 = 0;
        while (v2 < this.e.size()) {
            o3.a v3_2 = ((o3.a) this.e.valueAt(v2));
            if ((v0_0 < ((float) v3_2.d())) || ((v0_0 > ((float) v3_2.e())) || ((v7_7 < ((float) v3_2.f())) || (v7_7 > ((float) v3_2.a()))))) {
                if (this.a == null) {
                    this.f = 0;
                }
            } else {
                this.f = 1;
                if (this.a != null) {
                    if ((v3_2.d() >= this.a.d()) && ((v3_2.e() <= this.a.e()) && ((v3_2.f() >= this.a.f()) && (v3_2.a() <= this.a.a())))) {
                        this.a = v3_2;
                    }
                } else {
                    this.a = v3_2;
                }
            }
            v2++;
        }
        if (this.f) {
            int v7_2 = this.e;
            this.c = v7_2.keyAt(v7_2.indexOfValue(this.a));
            this.b = this.a.g();
            this.a = 0;
        }
        return;
    }

    public void j(boolean p1)
    {
        this.i = p1;
        return;
    }

    public void k(int p4)
    {
        int v0 = 0;
        while (v0 < this.e.size()) {
            o3.a v1_4 = ((o3.a) this.e.valueAt(v0));
            v1_4.l((v1_4.c() + p4));
            v1_4.h((v1_4.b() + p4));
            v0++;
        }
        return;
    }

    public void l(int p8, android.view.View p9)
    {
        if (this.e.get(p8) != null) {
            ((o3.a) this.e.get(p8)).i(p9.getLeft(), p9.getTop(), (p9.getLeft() + p9.getMeasuredWidth()), (p9.getTop() + p9.getMeasuredHeight()));
            return;
        } else {
            this.e.put(p8, new o3.a(p9, p9.getLeft(), p9.getTop(), (p9.getLeft() + p9.getMeasuredWidth()), (p9.getTop() + p9.getMeasuredHeight())));
            return;
        }
    }

    public void m(int p2, o3.a p3)
    {
        this.e.put(p2, p3);
        return;
    }

    public void n(int p1)
    {
        this.h = p1;
        return;
    }

    public boolean onInterceptTouchEvent(androidx.recyclerview.widget.RecyclerView p3, android.view.MotionEvent p4)
    {
        if (this.k != p3) {
            this.k = p3;
        }
        if (this.j != p3.getAdapter()) {
            this.j = p3.getAdapter();
        }
        this.d.setIsLongpressEnabled(1);
        this.d.onTouchEvent(p4);
        return this.f;
    }

    public void onRequestDisallowInterceptTouchEvent(boolean p1)
    {
        return;
    }

    public void onTouchEvent(androidx.recyclerview.widget.RecyclerView p1, android.view.MotionEvent p2)
    {
        p2.toString();
        this.d.onTouchEvent(p2);
        return;
    }

    public void setHeaderClickListener(com.yunke.view.stickyhead.callback.b p1)
    {
        this.g = p1;
        return;
    }
}
