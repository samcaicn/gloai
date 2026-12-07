package com.yunke.view.stickyhead;
public class SmallPinnedHeaderItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    private int A;
    private int B;
    private int C;
    private boolean D;
    private androidx.recyclerview.widget.RecyclerView E;
    private androidx.recyclerview.widget.RecyclerView$Adapter a;
    private int b;
    private com.yunke.view.stickyhead.callback.b c;
    private int[] d;
    private int e;
    private boolean f;
    private boolean g;
    private android.graphics.drawable.Drawable h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private com.yunke.view.stickyhead.callback.OnItemTouchListener q;
    private int r;
    private int s;
    private int t;
    private int u;
    private android.view.View v;
    private android.view.View w;
    private int x;
    private int y;
    private android.graphics.Rect z;

    private SmallPinnedHeaderItemDecoration(com.yunke.view.stickyhead.SmallPinnedHeaderItemDecoration$b p2)
    {
        this.a = 0;
        this.w = 0;
        this.x = -1;
        this.f = com.yunke.view.stickyhead.SmallPinnedHeaderItemDecoration$b.c(p2);
        this.c = com.yunke.view.stickyhead.SmallPinnedHeaderItemDecoration$b.d(p2);
        this.e = com.yunke.view.stickyhead.SmallPinnedHeaderItemDecoration$b.b(p2);
        this.b = com.yunke.view.stickyhead.SmallPinnedHeaderItemDecoration$b.e(p2);
        this.d = com.yunke.view.stickyhead.SmallPinnedHeaderItemDecoration$b.a(p2);
        this.g = p2.a;
        this.C = com.yunke.view.stickyhead.SmallPinnedHeaderItemDecoration$b.f(p2);
        return;
    }

    synthetic SmallPinnedHeaderItemDecoration(com.yunke.view.stickyhead.SmallPinnedHeaderItemDecoration$b p1, com.yunke.view.stickyhead.b p2)
    {
        this(p1);
        return;
    }

    static bridge synthetic void a(com.yunke.view.stickyhead.SmallPinnedHeaderItemDecoration p0)
    {
        p0.o();
        return;
    }

    private void b(androidx.recyclerview.widget.RecyclerView p2)
    {
        if (this.E != p2) {
            this.E = p2;
        }
        androidx.recyclerview.widget.RecyclerView$Adapter v2_1 = p2.getAdapter();
        if (this.a != v2_1) {
            this.w = 0;
            this.x = -1;
            this.a = v2_1;
            v2_1.registerAdapterDataObserver(new com.yunke.view.stickyhead.SmallPinnedHeaderItemDecoration$a(this));
        }
        return;
    }

    private void c(androidx.recyclerview.widget.RecyclerView p7)
    {
        if (this.a != null) {
            int v0_12 = p7.getLayoutManager();
            int v1_1 = 0;
            this.A = 0;
            if (!(v0_12 instanceof androidx.recyclerview.widget.GridLayoutManager)) {
                if ((v0_12 instanceof androidx.recyclerview.widget.LinearLayoutManager)) {
                    this.A = ((androidx.recyclerview.widget.LinearLayoutManager) v0_12).findFirstVisibleItemPosition();
                }
            } else {
                this.A = ((androidx.recyclerview.widget.GridLayoutManager) v0_12).findFirstVisibleItemPosition();
            }
            int v0_11 = this.f(this.A);
            if ((v0_11 >= 0) && (this.x != v0_11)) {
                this.x = v0_11;
                com.yunke.view.stickyhead.callback.OnItemTouchListener v2_4 = this.a.createViewHolder(p7, this.a.getItemViewType(v0_11));
                this.a.bindViewHolder(v2_4, v0_11);
                this.v = v2_4.itemView;
                this.m(p7);
                this.n();
                this.r = ((this.j + this.i) + this.m);
                this.t = (this.w.getMeasuredWidth() + this.r);
                this.s = ((this.l + this.k) + this.o);
                com.yunke.view.stickyhead.callback.OnItemTouchListener v2_10 = this.s;
                int v0_25 = (this.w.getMeasuredHeight() + v2_10);
                this.u = v0_25;
                this.w.layout(this.r, v2_10, this.t, v0_25);
                if ((this.q == null) && (this.c != null)) {
                    this.q = new com.yunke.view.stickyhead.callback.OnItemTouchListener(p7.getContext());
                    try {
                        int v0_31 = p7.getClass().getDeclaredField("mOnItemTouchListeners");
                        v0_31.setAccessible(1);
                        ((java.util.ArrayList) v0_31.get(p7)).add(0, this.q);
                    } catch (NoSuchFieldException) {
                        p7.addOnItemTouchListener(this.q);
                    } catch (IllegalAccessException) {
                        p7.addOnItemTouchListener(this.q);
                    }
                    this.q.setHeaderClickListener(this.c);
                    this.q.j(this.g);
                    this.q.l(-1, this.w);
                }
                if (this.c != null) {
                    this.q.l(-1, this.w);
                    if (this.c != null) {
                        com.yunke.view.stickyhead.callback.OnItemTouchListener v7_4 = this.d;
                        if ((v7_4 != null) && (v7_4.length > 0)) {
                            int v0_4 = v7_4.length;
                            while (v1_1 < v0_4) {
                                com.yunke.view.stickyhead.callback.OnItemTouchListener v2_0 = v7_4[v1_1];
                                android.view.View v3_1 = this.w.findViewById(v2_0);
                                if ((v3_1 != null) && (v3_1.getVisibility() == 0)) {
                                    this.q.l(v2_0, v3_1);
                                }
                                v1_1++;
                            }
                        }
                    }
                    this.q.n((this.x - this.B));
                }
            }
        }
        return;
    }

    private void e(android.graphics.Canvas p6, androidx.recyclerview.widget.RecyclerView p7)
    {
        if (this.a != null) {
            p6.clipRect(p7.getPaddingLeft(), p7.getPaddingTop(), (p7.getWidth() - p7.getPaddingRight()), (p7.getHeight() - p7.getPaddingBottom()));
            int v0_1 = p7.getChildCount();
            int v1_0 = 0;
            while (v1_0 < v0_1) {
                android.view.View v2_1 = p7.getChildAt(v1_0);
                com.yunke.view.stickyhead.utils.a.b(p6, this.h, v2_1, ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v2_1.getLayoutParams()));
                v1_0++;
            }
        }
        return;
    }

    private int f(int p2)
    {
        while (p2 >= 0) {
            if (!this.l(this.a.getItemViewType(p2))) {
                p2--;
            } else {
                return p2;
            }
        }
        return -1;
    }

    private boolean k(androidx.recyclerview.widget.RecyclerView p1, android.view.View p2)
    {
        boolean v1_1 = p1.getChildAdapterPosition(p2);
        if (v1_1 != -1) {
            return this.l(this.a.getItemViewType(v1_1));
        } else {
            return 0;
        }
    }

    private boolean l(int p2)
    {
        if (p2 != this.C) {
            return 0;
        } else {
            return 1;
        }
    }

    private void m(androidx.recyclerview.widget.RecyclerView p7)
    {
        int v0_1 = this.v.getLayoutParams();
        if (v0_1 == 0) {
            v0_1 = new android.view.ViewGroup$LayoutParams(-2, -2);
            this.v.setLayoutParams(v0_1);
        }
        int v1_1;
        int v1_0 = android.view.View$MeasureSpec.getMode(-2);
        android.view.View v2_1 = android.view.View$MeasureSpec.getSize(v0_1.height);
        if ((v1_0 == 0) || (v1_0 == 1073741824)) {
            v1_1 = 1073741824;
        } else {
            v1_1 = -2147483648;
        }
        this.v.measure(android.view.View$MeasureSpec.makeMeasureSpec(((p7.getWidth() - p7.getPaddingLeft()) - p7.getPaddingRight()), 1073741824), android.view.View$MeasureSpec.makeMeasureSpec(Math.min(v2_1, ((p7.getHeight() - p7.getPaddingTop()) - p7.getPaddingBottom())), v1_1));
        this.j = p7.getPaddingLeft();
        this.i = this.v.getPaddingLeft();
        this.l = p7.getPaddingTop();
        this.k = this.v.getPaddingTop();
        if ((v0_1 instanceof androidx.recyclerview.widget.RecyclerView$LayoutParams)) {
            int v0_3 = ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v0_1);
            this.j = (this.j + v0_3.leftMargin);
            this.l = (this.l + v0_3.topMargin);
        }
        return;
    }

    private void n()
    {
        int v0_2 = this.v.findViewById(this.b);
        this.w = v0_2;
        int v0_1 = v0_2.getLayoutParams();
        if (v0_1 == 0) {
            v0_1 = new android.view.ViewGroup$LayoutParams(-2, -2);
            this.w.setLayoutParams(v0_1);
        }
        if ((v0_1 instanceof android.view.ViewGroup$MarginLayoutParams)) {
            int v1_4 = ((android.view.ViewGroup$MarginLayoutParams) v0_1);
            this.m = v1_4.leftMargin;
            this.n = v1_4.rightMargin;
            this.o = v1_4.topMargin;
            this.p = v1_4.bottomMargin;
        }
        int v1_8;
        int v1_7 = android.view.View$MeasureSpec.getMode(v0_1.height);
        android.view.View v2_4 = android.view.View$MeasureSpec.getSize(v0_1.height);
        int v3 = 1073741824;
        if ((v1_7 != -2147483648) && ((v1_7 == 0) || (v1_7 == 1073741824))) {
            v1_8 = 1073741824;
        } else {
            v1_8 = -2147483648;
        }
        int v1_9 = android.view.View$MeasureSpec.makeMeasureSpec(Math.min(v2_4, ((this.v.getMeasuredHeight() - this.v.getPaddingTop()) - this.v.getPaddingBottom())), v1_8);
        android.view.View v2_7 = android.view.View$MeasureSpec.getMode(v0_1.width);
        int v0_4 = android.view.View$MeasureSpec.getSize(v0_1.width);
        if ((v2_7 == -2147483648) || ((v2_7 != null) && (v2_7 != 1073741824))) {
            v3 = -2147483648;
        }
        this.w.measure(android.view.View$MeasureSpec.makeMeasureSpec(Math.min(v0_4, ((this.v.getMeasuredWidth() - this.v.getPaddingLeft()) - this.v.getPaddingRight())), v3), v1_9);
        return;
    }

    private void o()
    {
        this.x = -1;
        this.w = 0;
        return;
    }

    public void d(boolean p1)
    {
        this.D = p1;
        androidx.recyclerview.widget.RecyclerView v1_1 = this.E;
        if (v1_1 != null) {
            v1_1.invalidateItemDecorations();
        }
        return;
    }

    public int g()
    {
        return this.B;
    }

    public void getItemOffsets(android.graphics.Rect p1, android.view.View p2, androidx.recyclerview.widget.RecyclerView p3, androidx.recyclerview.widget.RecyclerView$State p4)
    {
        this.b(p3);
        if (this.f) {
            if (this.h == null) {
                android.graphics.drawable.Drawable v2_5 = p3.getContext();
                int v3_2 = this.e;
                if (v3_2 == 0) {
                    v3_2 = com.yunke.enterprise.R$drawable.divider;
                }
                this.h = androidx.core.content.ContextCompat.getDrawable(v2_5, v3_2);
            }
            p1.set(0, 0, 0, this.h.getIntrinsicHeight());
            return;
        } else {
            return;
        }
    }

    public int h()
    {
        return this.x;
    }

    public android.view.View i()
    {
        return this.w;
    }

    public boolean j()
    {
        return this.D;
    }

    public void onDraw(android.graphics.Canvas p5, androidx.recyclerview.widget.RecyclerView p6, androidx.recyclerview.widget.RecyclerView$State p7)
    {
        if (this.f) {
            this.e(p5, p6);
        }
        if (((!(p6.getLayoutManager() instanceof androidx.recyclerview.widget.GridLayoutManager)) || (((androidx.recyclerview.widget.GridLayoutManager) p6.getLayoutManager()).getSpanCount() <= 1)) && (!(p6.getLayoutManager() instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager))) {
            this.c(p6);
            if ((!this.D) && ((this.w != null) && (this.A >= this.x))) {
                android.graphics.Rect v7_15 = p6.findChildViewUnder(((float) (p5.getWidth() / 2)), ((float) (((this.v.getTop() + this.v.getMeasuredHeight()) + this.l) + 1)));
                if ((!this.k(p6, v7_15)) || (v7_15.getTop() > ((this.w.getHeight() + this.l) + this.k))) {
                    this.y = 0;
                } else {
                    this.y = (v7_15.getTop() - ((this.l + this.k) + this.w.getHeight()));
                }
                android.graphics.Rect v7_19 = p5.getClipBounds();
                this.z = v7_19;
                v7_19.left = 0;
                v7_19.right = p6.getWidth();
                android.graphics.Rect v7_20 = this.z;
                v7_20.top = (this.l + this.k);
                v7_20.bottom = p6.getHeight();
                p5.clipRect(this.z);
            }
        }
        return;
    }

    public void onDrawOver(android.graphics.Canvas p2, androidx.recyclerview.widget.RecyclerView p3, androidx.recyclerview.widget.RecyclerView$State p4)
    {
        if ((this.D) || ((this.w == null) || (this.A < this.x))) {
            com.yunke.view.stickyhead.callback.OnItemTouchListener v2_1 = this.q;
            if (v2_1 != null) {
                v2_1.k(-1000);
            }
            return;
        } else {
            p2.save();
            android.view.View v3_1 = this.z;
            float v4_2 = ((this.j + this.i) + this.m);
            v3_1.left = v4_2;
            v3_1.right = (v4_2 + this.w.getWidth());
            android.view.View v3_3 = this.z;
            v3_3.top = ((this.l + this.k) + this.o);
            v3_3.bottom = ((this.y + this.w.getHeight()) + this.z.top);
            android.view.View v3_5 = this.q;
            if (v3_5 != null) {
                v3_5.k(this.y);
            }
            p2.clipRect(this.z, android.graphics.Region$Op.INTERSECT);
            p2.translate(((float) ((this.j + this.i) + this.m)), ((float) (((this.y + this.l) + this.k) + this.o)));
            this.w.draw(p2);
            p2.restore();
            return;
        }
    }

    public void p(int p1)
    {
        this.B = p1;
        return;
    }
}
