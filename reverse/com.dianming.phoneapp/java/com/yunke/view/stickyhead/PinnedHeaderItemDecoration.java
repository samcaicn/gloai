package com.yunke.view.stickyhead;
public class PinnedHeaderItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    private androidx.recyclerview.widget.RecyclerView A;
    private com.yunke.view.stickyhead.callback.b a;
    private boolean b;
    private boolean c;
    private int d;
    private int[] e;
    private android.graphics.drawable.Drawable f;
    private androidx.recyclerview.widget.RecyclerView$Adapter g;
    private android.view.View h;
    private int i;
    private int j;
    private android.graphics.Rect k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private com.yunke.view.stickyhead.callback.OnItemTouchListener r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private boolean z;

    private PinnedHeaderItemDecoration(com.yunke.view.stickyhead.PinnedHeaderItemDecoration$b p2)
    {
        this.i = -1;
        this.b = com.yunke.view.stickyhead.PinnedHeaderItemDecoration$b.d(p2);
        this.a = com.yunke.view.stickyhead.PinnedHeaderItemDecoration$b.e(p2);
        this.d = com.yunke.view.stickyhead.PinnedHeaderItemDecoration$b.c(p2);
        this.e = com.yunke.view.stickyhead.PinnedHeaderItemDecoration$b.a(p2);
        this.c = com.yunke.view.stickyhead.PinnedHeaderItemDecoration$b.b(p2);
        this.y = com.yunke.view.stickyhead.PinnedHeaderItemDecoration$b.f(p2);
        return;
    }

    synthetic PinnedHeaderItemDecoration(com.yunke.view.stickyhead.PinnedHeaderItemDecoration$b p1, com.yunke.view.stickyhead.a p2)
    {
        this(p1);
        return;
    }

    static bridge synthetic void a(com.yunke.view.stickyhead.PinnedHeaderItemDecoration p0)
    {
        p0.p();
        return;
    }

    private void b(androidx.recyclerview.widget.RecyclerView p2)
    {
        if (this.A != p2) {
            this.A = p2;
        }
        androidx.recyclerview.widget.RecyclerView$Adapter v2_1 = p2.getAdapter();
        if (this.g != v2_1) {
            this.h = 0;
            this.i = -1;
            this.g = v2_1;
            v2_1.registerAdapterDataObserver(new com.yunke.view.stickyhead.PinnedHeaderItemDecoration$a(this));
        }
        return;
    }

    private void c(androidx.recyclerview.widget.RecyclerView p9)
    {
        if (this.g != null) {
            int v0_27 = this.f(p9.getLayoutManager());
            this.w = v0_27;
            int v0_34 = this.g(v0_27);
            if ((v0_34 >= 0) && (this.i != v0_34)) {
                this.i = v0_34;
                int v0_22 = this.g.createViewHolder(p9, this.g.getItemViewType(v0_34));
                this.g.bindViewHolder(v0_22, this.i);
                int v0_23 = v0_22.itemView;
                this.h = v0_23;
                int v0_24 = v0_23.getLayoutParams();
                if (v0_24 == 0) {
                    v0_24 = new android.view.ViewGroup$LayoutParams(-1, -2);
                    this.h.setLayoutParams(v0_24);
                }
                int v2_6 = android.view.View$MeasureSpec.getMode(v0_24.height);
                android.view.View v3_8 = android.view.View$MeasureSpec.getSize(v0_24.height);
                if (v2_6 == 0) {
                    v2_6 = 1073741824;
                }
                this.l = p9.getPaddingLeft();
                int v5_2 = p9.getPaddingRight();
                this.m = p9.getPaddingTop();
                int v6_1 = p9.getPaddingBottom();
                if ((v0_24 instanceof android.view.ViewGroup$MarginLayoutParams)) {
                    int v0_28 = ((android.view.ViewGroup$MarginLayoutParams) v0_24);
                    this.n = v0_28.leftMargin;
                    this.o = v0_28.topMargin;
                    this.p = v0_28.rightMargin;
                    this.q = v0_28.bottomMargin;
                }
                this.h.measure(android.view.View$MeasureSpec.makeMeasureSpec(((((p9.getWidth() - this.l) - v5_2) - this.n) - this.p), 1073741824), android.view.View$MeasureSpec.makeMeasureSpec(Math.min(v3_8, ((p9.getHeight() - this.m) - v6_1)), v2_6));
                this.s = (this.l + this.n);
                this.u = (this.h.getMeasuredWidth() + this.s);
                this.t = (this.m + this.o);
                int v2_0 = this.t;
                int v0_2 = (this.h.getMeasuredHeight() + v2_0);
                this.v = v0_2;
                this.h.layout(this.s, v2_0, this.u, v0_2);
                int v2_1 = 0;
                if ((this.r == null) && (this.a != null)) {
                    this.r = new com.yunke.view.stickyhead.callback.OnItemTouchListener(p9.getContext());
                    try {
                        int v0_8 = p9.getClass().getDeclaredField("mOnItemTouchListeners");
                        v0_8.setAccessible(1);
                        ((java.util.ArrayList) v0_8.get(p9)).add(0, this.r);
                    } catch (NoSuchFieldException) {
                        p9.addOnItemTouchListener(this.r);
                    } catch (IllegalAccessException) {
                        p9.addOnItemTouchListener(this.r);
                    }
                    this.r.setHeaderClickListener(this.a);
                    this.r.j(this.c);
                    this.r.l(-1, this.h);
                }
                if (this.a != null) {
                    this.r.l(-1, this.h);
                    if (this.a != null) {
                        com.yunke.view.stickyhead.callback.OnItemTouchListener v9_7 = this.e;
                        if ((v9_7 != null) && (v9_7.length > 0)) {
                            int v0_19 = v9_7.length;
                            while (v2_1 < v0_19) {
                                com.yunke.view.stickyhead.callback.OnItemTouchListener v1_4 = v9_7[v2_1];
                                android.view.View v3_6 = this.h.findViewById(v1_4);
                                if ((v3_6 != null) && (v3_6.getVisibility() == 0)) {
                                    this.r.l(v1_4, v3_6);
                                }
                                v2_1++;
                            }
                        }
                    }
                    this.r.n((this.i - this.x));
                }
            }
        }
        return;
    }

    private void e(android.graphics.Canvas p8, androidx.recyclerview.widget.RecyclerView p9)
    {
        if (this.g != null) {
            p8.clipRect(p9.getPaddingLeft(), p9.getPaddingTop(), (p9.getWidth() - p9.getPaddingRight()), (p9.getHeight() - p9.getPaddingBottom()));
            int v1_0 = 0;
            if (!(p9.getLayoutManager() instanceof androidx.recyclerview.widget.GridLayoutManager)) {
                if (!(p9.getLayoutManager() instanceof androidx.recyclerview.widget.LinearLayoutManager)) {
                    if ((p9.getLayoutManager() instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager)) {
                        int v0_8 = p9.getChildCount();
                        while (v1_0 < v0_8) {
                            android.view.View v2_1 = p9.getChildAt(v1_0);
                            androidx.recyclerview.widget.RecyclerView$LayoutParams v3_3 = ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v2_1.getLayoutParams());
                            if (!this.n(p9, v2_1)) {
                                com.yunke.view.stickyhead.utils.a.c(p8, this.f, v2_1, v3_3);
                                com.yunke.view.stickyhead.utils.a.a(p8, this.f, v2_1, v3_3);
                                com.yunke.view.stickyhead.utils.a.e(p8, this.f, v2_1, v3_3);
                            } else {
                                com.yunke.view.stickyhead.utils.a.b(p8, this.f, v2_1, v3_3);
                            }
                            v1_0++;
                        }
                    }
                } else {
                    int v0_9 = p9.getChildCount();
                    while (v1_0 < v0_9) {
                        android.view.View v2_2 = p9.getChildAt(v1_0);
                        com.yunke.view.stickyhead.utils.a.b(p8, this.f, v2_2, ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v2_2.getLayoutParams()));
                        v1_0++;
                    }
                }
            } else {
                int v0_10 = p9.getChildCount();
                android.view.View v2_3 = this.k(p9);
                while (v1_0 < v0_10) {
                    androidx.recyclerview.widget.RecyclerView$LayoutParams v3_6 = p9.getChildAt(v1_0);
                    android.graphics.drawable.Drawable v4_8 = ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v3_6.getLayoutParams());
                    android.graphics.drawable.Drawable v5_0 = p9.getChildAdapterPosition(v3_6);
                    if (!this.o(this.g.getItemViewType(v5_0))) {
                        if (this.m(p9, v5_0, v2_3)) {
                            com.yunke.view.stickyhead.utils.a.c(p8, this.f, v3_6, v4_8);
                        }
                        com.yunke.view.stickyhead.utils.a.a(p8, this.f, v3_6, v4_8);
                        com.yunke.view.stickyhead.utils.a.e(p8, this.f, v3_6, v4_8);
                    } else {
                        com.yunke.view.stickyhead.utils.a.b(p8, this.f, v3_6, v4_8);
                    }
                    v1_0++;
                }
            }
        }
        return;
    }

    private int f(androidx.recyclerview.widget.RecyclerView$LayoutManager p5)
    {
        if (!(p5 instanceof androidx.recyclerview.widget.GridLayoutManager)) {
            if (!(p5 instanceof androidx.recyclerview.widget.LinearLayoutManager)) {
                int v1 = 0;
                if (!(p5 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager)) {
                    return 0;
                } else {
                    int v0_1 = ((androidx.recyclerview.widget.StaggeredGridLayoutManager) p5).getSpanCount();
                    int[] v2 = new int[v0_1];
                    ((androidx.recyclerview.widget.StaggeredGridLayoutManager) p5).findFirstVisibleItemPositions(v2);
                    int v5_1 = 2147483647;
                    while (v1 < v0_1) {
                        v5_1 = Math.min(v2[v1], v5_1);
                        v1++;
                    }
                    return v5_1;
                }
            } else {
                return ((androidx.recyclerview.widget.LinearLayoutManager) p5).findFirstVisibleItemPosition();
            }
        } else {
            return ((androidx.recyclerview.widget.GridLayoutManager) p5).findFirstVisibleItemPosition();
        }
    }

    private int g(int p2)
    {
        while (p2 >= 0) {
            if (!this.o(this.g.getItemViewType(p2))) {
                p2--;
            } else {
                return p2;
            }
        }
        return -1;
    }

    private int k(androidx.recyclerview.widget.RecyclerView p2)
    {
        int v2_1 = p2.getLayoutManager();
        if (!(v2_1 instanceof androidx.recyclerview.widget.GridLayoutManager)) {
            if (!(v2_1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager)) {
                return -1;
            } else {
                return ((androidx.recyclerview.widget.StaggeredGridLayoutManager) v2_1).getSpanCount();
            }
        } else {
            return ((androidx.recyclerview.widget.GridLayoutManager) v2_1).getSpanCount();
        }
    }

    private boolean m(androidx.recyclerview.widget.RecyclerView p2, int p3, int p4)
    {
        if ((p2.getLayoutManager() instanceof androidx.recyclerview.widget.GridLayoutManager)) {
            int v2_4 = this.g(p3);
            if ((v2_4 >= 0) && (((p3 - (v2_4 + 1)) % p4) == 0)) {
                return 1;
            }
        }
        return 0;
    }

    private boolean n(androidx.recyclerview.widget.RecyclerView p1, android.view.View p2)
    {
        boolean v1_1 = p1.getChildAdapterPosition(p2);
        if (v1_1 != -1) {
            return this.o(this.g.getItemViewType(v1_1));
        } else {
            return 0;
        }
    }

    private boolean o(int p2)
    {
        if (this.y != p2) {
            return 0;
        } else {
            return 1;
        }
    }

    private void p()
    {
        this.i = -1;
        this.h = 0;
        return;
    }

    public void d(boolean p1)
    {
        this.z = p1;
        androidx.recyclerview.widget.RecyclerView v1_1 = this.A;
        if (v1_1 != null) {
            v1_1.invalidateItemDecorations();
        }
        return;
    }

    public void getItemOffsets(android.graphics.Rect p2, android.view.View p3, androidx.recyclerview.widget.RecyclerView p4, androidx.recyclerview.widget.RecyclerView$State p5)
    {
        this.b(p4);
        if (this.b) {
            if (this.f == null) {
                int v5_11 = p4.getContext();
                int v0_1 = this.d;
                if (v0_1 == 0) {
                    v0_1 = com.yunke.enterprise.R$drawable.divider;
                }
                this.f = androidx.core.content.ContextCompat.getDrawable(v5_11, v0_1);
            }
            if (!(p4.getLayoutManager() instanceof androidx.recyclerview.widget.GridLayoutManager)) {
                if (!(p4.getLayoutManager() instanceof androidx.recyclerview.widget.LinearLayoutManager)) {
                    if ((p4.getLayoutManager() instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager)) {
                        if (!this.n(p4, p3)) {
                            if (((androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) p3.getLayoutParams()).getSpanIndex() != 0) {
                                p2.set(0, 0, this.f.getIntrinsicWidth(), this.f.getIntrinsicHeight());
                            } else {
                                p2.set(this.f.getIntrinsicWidth(), 0, this.f.getIntrinsicWidth(), this.f.getIntrinsicHeight());
                                return;
                            }
                        } else {
                            p2.set(0, 0, 0, this.f.getIntrinsicHeight());
                            return;
                        }
                    }
                } else {
                    p2.set(0, 0, 0, this.f.getIntrinsicHeight());
                    return;
                }
            } else {
                if (this.n(p4, p3)) {
                    p2.set(0, 0, 0, this.f.getIntrinsicHeight());
                    return;
                } else {
                    if (!this.m(p4, p4.getChildAdapterPosition(p3), this.k(p4))) {
                        p2.set(0, 0, this.f.getIntrinsicWidth(), this.f.getIntrinsicHeight());
                        return;
                    } else {
                        p2.set(this.f.getIntrinsicWidth(), 0, this.f.getIntrinsicWidth(), this.f.getIntrinsicHeight());
                        return;
                    }
                }
            }
        }
        return;
    }

    public int h()
    {
        return this.x;
    }

    public int i()
    {
        return this.i;
    }

    public android.view.View j()
    {
        return this.h;
    }

    public boolean l()
    {
        return this.z;
    }

    public void onDraw(android.graphics.Canvas p3, androidx.recyclerview.widget.RecyclerView p4, androidx.recyclerview.widget.RecyclerView$State p5)
    {
        this.c(p4);
        if ((!this.z) && ((this.h != null) && (this.w >= this.i))) {
            this.k = p3.getClipBounds();
            android.graphics.Rect v5_6 = p4.findChildViewUnder(((float) (p3.getWidth() / 2)), ((float) ((this.h.getTop() + this.h.getHeight()) + 1)));
            if (!this.n(p4, v5_6)) {
                this.j = 0;
                this.k.top = this.m;
            } else {
                this.j = (v5_6.getTop() - ((this.m + this.h.getHeight()) + this.o));
                this.k.top = this.m;
            }
            p3.clipRect(this.k);
        }
        if (this.b) {
            this.e(p3, p4);
        }
        return;
    }

    public void onDrawOver(android.graphics.Canvas p2, androidx.recyclerview.widget.RecyclerView p3, androidx.recyclerview.widget.RecyclerView$State p4)
    {
        if ((this.z) || ((this.h == null) || (this.w < this.i))) {
            com.yunke.view.stickyhead.callback.OnItemTouchListener v2_1 = this.r;
            if (v2_1 != null) {
                v2_1.k(-1000);
            }
            return;
        } else {
            p2.save();
            android.view.View v3_1 = this.r;
            if (v3_1 != null) {
                v3_1.k(this.j);
            }
            android.view.View v3_2 = this.k;
            v3_2.top = (this.m + this.o);
            p2.clipRect(v3_2, android.graphics.Region$Op.INTERSECT);
            p2.translate(((float) (this.l + this.n)), ((float) ((this.j + this.m) + this.o)));
            this.h.draw(p2);
            p2.restore();
            return;
        }
    }

    public void q(int p1)
    {
        this.x = p1;
        return;
    }
}
