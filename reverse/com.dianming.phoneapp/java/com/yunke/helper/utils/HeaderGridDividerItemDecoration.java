package com.yunke.helper.utils;
public class HeaderGridDividerItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    private android.graphics.Paint a;
    private int b;
    private int c;

    public HeaderGridDividerItemDecoration(int p2)
    {
        this.b = p2;
        this.c = p2;
        android.graphics.Paint v2_2 = new android.graphics.Paint(1);
        this.a = v2_2;
        v2_2.setColor(0);
        this.a.setStyle(android.graphics.Paint$Style.FILL);
        return;
    }

    public HeaderGridDividerItemDecoration(int p2, int p3)
    {
        this.b = p2;
        this.c = p2;
        android.graphics.Paint v2_2 = new android.graphics.Paint(1);
        this.a = v2_2;
        v2_2.setColor(p3);
        this.a.setStyle(android.graphics.Paint$Style.FILL);
        return;
    }

    public HeaderGridDividerItemDecoration(int p1, int p2, int p3)
    {
        this.b = p1;
        this.c = p2;
        android.graphics.Paint v1_2 = new android.graphics.Paint(1);
        this.a = v1_2;
        v1_2.setColor(p3);
        this.a.setStyle(android.graphics.Paint$Style.FILL);
        return;
    }

    private void a(android.graphics.Canvas p23, androidx.recyclerview.widget.RecyclerView p24)
    {
        int v2 = p24.getChildCount();
        int v3 = 0;
        while (v3 < v2) {
            android.graphics.Paint v4_1 = p24.getChildAt(v3);
            float v5_1 = ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v4_1.getLayoutParams());
            float v6_1 = this.e(p24, v3, this.b(p24), v2);
            float v7_0 = v4_1.getLeft();
            int v8_0 = v4_1.getRight();
            int v9_1 = (v4_1.getBottom() + v5_1.bottomMargin);
            if (v6_1 == 0) {
                v9_1 = (this.c + v9_1);
            }
            android.graphics.Paint v15 = this.a;
            if (v15 != null) {
                p23.drawRect(((float) v7_0), 0, ((float) v8_0), ((float) v9_1), v15);
            }
            v4_1.getTop();
            float v7_2 = (v4_1.getBottom() + this.c);
            int v8_3 = (v4_1.getRight() + v5_1.rightMargin);
            float v5_4 = (this.b + v8_3);
            if (v6_1 != 0) {
                v7_2 = v4_1.getBottom();
            }
            android.graphics.Paint v4_0 = this.a;
            if (v4_0 != null) {
                p23.drawRect(((float) v8_3), 0, ((float) v5_4), ((float) v7_2), v4_0);
            }
            v3++;
        }
        return;
    }

    private int b(androidx.recyclerview.widget.RecyclerView p2)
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

    private boolean c(androidx.recyclerview.widget.RecyclerView p4, int p5, int p6, int p7)
    {
        int v4_1 = p4.getLayoutManager();
        if (!(v4_1 instanceof androidx.recyclerview.widget.GridLayoutManager)) {
            if ((v4_1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager)) {
                if (((androidx.recyclerview.widget.StaggeredGridLayoutManager) v4_1).getOrientation() != 1) {
                    if (((p5 + 1) % p6) == 0) {
                        return 1;
                    }
                } else {
                    if (p5 >= (p7 - (p7 % p6))) {
                        return 1;
                    }
                }
            }
            return 0;
        } else {
            if (((p5 / p6) + 1) != 1) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    private boolean d(androidx.recyclerview.widget.RecyclerView p3, int p4, int p5, int p6)
    {
        int v3_1 = p3.getLayoutManager();
        if (!(v3_1 instanceof androidx.recyclerview.widget.GridLayoutManager)) {
            if ((v3_1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager)) {
                if (((androidx.recyclerview.widget.StaggeredGridLayoutManager) v3_1).getOrientation() != 1) {
                    if (p4 >= (p6 - (p6 % p5))) {
                        return 1;
                    }
                } else {
                    if (((p4 + 1) % p5) == 0) {
                        return 1;
                    }
                }
            }
        } else {
            if (((p4 + 1) % p5) == 0) {
                return 1;
            }
        }
        return 0;
    }

    private boolean e(androidx.recyclerview.widget.RecyclerView p4, int p5, int p6, int p7)
    {
        int v4_1 = p4.getLayoutManager();
        if (!(v4_1 instanceof androidx.recyclerview.widget.GridLayoutManager)) {
            if ((v4_1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager)) {
                if (((androidx.recyclerview.widget.StaggeredGridLayoutManager) v4_1).getOrientation() != 1) {
                    if (((p5 + 1) % p6) == 0) {
                        return 1;
                    }
                } else {
                    if (p5 >= (p7 - (p7 % p6))) {
                        return 1;
                    }
                }
            }
            return 0;
        } else {
            int v7_2 = (p7 / p6);
            if ((p7 % p6) != 0) {
                v7_2++;
            }
            if (v7_2 != ((p5 / p6) + 1)) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public void getItemOffsets(android.graphics.Rect p3, android.view.View p4, androidx.recyclerview.widget.RecyclerView p5, androidx.recyclerview.widget.RecyclerView$State p6)
    {
        super.getItemOffsets(p3, p4, p5, p6);
        int v4_6 = ((androidx.recyclerview.widget.RecyclerView$LayoutParams) p4.getLayoutParams()).getViewLayoutPosition();
        if ((v4_6 != 0) && (v4_6 != p5.getChildCount())) {
            int v6_1 = this.b(p5);
            int v4_1 = (v4_6 - 1);
            int v1_0 = this.b;
            int v0_5 = (((v6_1 - 1) * v1_0) / v6_1);
            int v4_4 = ((v4_1 % v6_1) * (v1_0 - v0_5));
            int v6_2 = this.c;
            if (this.e(p5, v4_1, v6_1, (p5.getAdapter().getItemCount() - 2))) {
                v6_2 = 0;
            }
            p3.set(v4_4, 0, (v0_5 - v4_4), v6_2);
        }
        return;
    }

    public void onDraw(android.graphics.Canvas p1, androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView$State p3)
    {
        super.onDraw(p1, p2, p3);
        this.a(p1, p2);
        return;
    }
}
