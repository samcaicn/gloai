package com.yunke.helper.utils;
public class LinearDividerItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    public static final int f = 0;
    public static final int g = 1;
    private int a;
    private android.content.Context b;
    private android.text.TextPaint c;
    private float d;
    private int e;

    public LinearDividerItemDecoration(android.content.Context p2, int p3, int p4)
    {
        this.d = 1073741824;
        this.e = android.graphics.Color.parseColor("#eeeeee");
        this.b = p2;
        float v2_3 = new android.text.TextPaint();
        this.c = v2_3;
        v2_3.setColor(this.e);
        this.d = ((float) p4);
        this.setOrientation(p3);
        return;
    }

    public LinearDividerItemDecoration(android.content.Context p2, int p3, int p4, int p5)
    {
        this.d = 1073741824;
        this.e = android.graphics.Color.parseColor("#eeeeee");
        this.b = p2;
        float v2_3 = new android.text.TextPaint();
        this.c = v2_3;
        this.e = p5;
        v2_3.setColor(p5);
        this.d = ((float) p4);
        this.setOrientation(p3);
        return;
    }

    private void drawHorizontal(android.graphics.Canvas p12, androidx.recyclerview.widget.RecyclerView p13)
    {
        int v0 = p13.getPaddingTop();
        int v1_1 = (p13.getHeight() - p13.getPaddingBottom());
        int v2_1 = p13.getChildCount();
        int v3 = 0;
        while (v3 < v2_1) {
            float v4_0 = p13.getChildAt(v3);
            float v6 = ((float) (v4_0.getRight() + ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v4_0.getLayoutParams()).rightMargin));
            p12.drawRect(v6, ((float) v0), (v6 + this.d), ((float) v1_1), this.c);
            v3++;
        }
        return;
    }

    private void drawVertical(android.graphics.Canvas p12, androidx.recyclerview.widget.RecyclerView p13)
    {
        int v0 = p13.getPaddingLeft();
        int v1_1 = (p13.getWidth() - p13.getPaddingRight());
        int v2_1 = p13.getChildCount();
        int v3 = 0;
        while (v3 < v2_1) {
            float v4_0 = p13.getChildAt(v3);
            float v7 = ((float) (v4_0.getBottom() + ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v4_0.getLayoutParams()).bottomMargin));
            p12.drawRect(((float) v0), v7, ((float) v1_1), (v7 + this.d), this.c);
            v3++;
        }
        return;
    }

    public void getItemOffsets(android.graphics.Rect p1, android.view.View p2, androidx.recyclerview.widget.RecyclerView p3, androidx.recyclerview.widget.RecyclerView$State p4)
    {
        super.getItemOffsets(p1, p2, p3, p4);
        if (this.a != 1) {
            p1.set(0, 0, ((int) this.d), 0);
            return;
        } else {
            p1.set(0, 0, 0, ((int) this.d));
            return;
        }
    }

    public void onDraw(android.graphics.Canvas p2, androidx.recyclerview.widget.RecyclerView p3)
    {
        super.onDraw(p2, p3);
        if (this.a != 0) {
            this.drawVertical(p2, p3);
            return;
        } else {
            this.drawHorizontal(p2, p3);
            return;
        }
    }

    public void setOrientation(int p2)
    {
        if ((p2 != null) && (p2 != 1)) {
            throw new IllegalArgumentException("invalid orientation");
        } else {
            this.a = p2;
            return;
        }
    }
}
