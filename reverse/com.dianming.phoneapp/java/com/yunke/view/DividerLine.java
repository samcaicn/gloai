package com.yunke.view;
public class DividerLine extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    public static final int e = 0;
    public static final int f = 1;
    private android.graphics.Paint a;
    private int b;
    private int c;
    private int d;

    public DividerLine()
    {
        this(1);
        return;
    }

    public DividerLine(int p1)
    {
        this.b = p1;
        this.a = new android.graphics.Paint();
        return;
    }

    public void a(int p2)
    {
        this.c = p2;
        this.a.setColor(p2);
        return;
    }

    public void b(int p1)
    {
        this.d = p1;
        return;
    }

    protected void drawHorizontal(android.graphics.Canvas p13, androidx.recyclerview.widget.RecyclerView p14)
    {
        int v0 = p14.getPaddingLeft();
        int v1_1 = (p14.getWidth() - p14.getPaddingRight());
        int v2_1 = p14.getChildCount();
        int v3 = 0;
        while (v3 < (v2_1 - 1)) {
            int v4_1 = p14.getChildAt(v3);
            int v4_3 = (v4_1.getBottom() + ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v4_1.getLayoutParams()).bottomMargin);
            p13.drawRect(((float) v0), ((float) v4_3), ((float) v1_1), ((float) (this.d + v4_3)), this.a);
            v3++;
        }
        return;
    }

    protected void drawVertical(android.graphics.Canvas p13, androidx.recyclerview.widget.RecyclerView p14)
    {
        int v0 = p14.getPaddingTop();
        int v1_1 = (p14.getHeight() - p14.getPaddingBottom());
        int v2_1 = p14.getChildCount();
        int v3 = 0;
        while (v3 < v2_1) {
            int v4_0 = p14.getChildAt(v3);
            int v4_2 = (v4_0.getRight() + ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v4_0.getLayoutParams()).rightMargin);
            p13.drawRect(((float) v4_2), ((float) v0), ((float) (this.d + v4_2)), ((float) v1_1), this.a);
            v3++;
        }
        return;
    }

    public void onDrawOver(android.graphics.Canvas p2, androidx.recyclerview.widget.RecyclerView p3, androidx.recyclerview.widget.RecyclerView$State p4)
    {
        super.onDrawOver(p2, p3, p4);
        if (this.b != 1) {
            this.drawVertical(p2, p3);
            return;
        } else {
            this.drawHorizontal(p2, p3);
            return;
        }
    }
}
