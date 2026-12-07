package com.yunke.helper.citypicker.adapter.decoration;
public class DividerItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    private float a;
    private android.graphics.Paint b;

    public DividerItemDecoration(android.content.Context p5)
    {
        this.b = new android.graphics.Paint(1);
        int v0_6 = new android.util.TypedValue();
        p5.getTheme().resolveAttribute(2130968976, v0_6, 1);
        this.b.setColor(p5.getResources().getColor(v0_6.resourceId));
        this.a = android.util.TypedValue.applyDimension(1, 1056964608, p5.getResources().getDisplayMetrics());
        return;
    }

    public void getItemOffsets(android.graphics.Rect p1, android.view.View p2, androidx.recyclerview.widget.RecyclerView p3, androidx.recyclerview.widget.RecyclerView$State p4)
    {
        super.getItemOffsets(p1, p2, p3, p4);
        p1.bottom = ((int) this.a);
        return;
    }

    public void onDraw(android.graphics.Canvas p12, androidx.recyclerview.widget.RecyclerView p13, androidx.recyclerview.widget.RecyclerView$State p14)
    {
        p14 = p13.getChildCount();
        int v0 = p13.getPaddingLeft();
        int v1_1 = (p13.getWidth() - p13.getPaddingRight());
        int v2_0 = 0;
        while (v2_0 < (p14 - 1)) {
            float v3_1 = p13.getChildAt(v2_0);
            p12.drawRect(((float) v0), ((float) v3_1.getBottom()), ((float) v1_1), (((float) v3_1.getBottom()) + this.a), this.b);
            v2_0++;
        }
        return;
    }
}
