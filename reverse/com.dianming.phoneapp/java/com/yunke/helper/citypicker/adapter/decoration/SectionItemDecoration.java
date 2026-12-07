package com.yunke.helper.citypicker.adapter.decoration;
public class SectionItemDecoration extends androidx.recyclerview.widget.RecyclerView$ItemDecoration {
    private java.util.List a;
    private android.graphics.Paint b;
    private android.text.TextPaint c;
    private android.graphics.Rect d;
    private int e;
    private int f;
    private int g;
    private int h;

    public SectionItemDecoration(android.content.Context p4, java.util.List p5)
    {
        this.a = p5;
        int v5_2 = new android.util.TypedValue();
        p4.getTheme().resolveAttribute(2130968976, v5_2, 1);
        this.f = p4.getResources().getColor(v5_2.resourceId);
        p4.getTheme().resolveAttribute(2130968977, v5_2, 1);
        this.e = p4.getResources().getDimensionPixelSize(v5_2.resourceId);
        p4.getTheme().resolveAttribute(2130968979, v5_2, 1);
        this.h = p4.getResources().getDimensionPixelSize(v5_2.resourceId);
        p4.getTheme().resolveAttribute(2130968978, v5_2, 1);
        this.g = p4.getResources().getColor(v5_2.resourceId);
        android.graphics.Rect v4_4 = new android.graphics.Paint(1);
        this.b = v4_4;
        v4_4.setColor(this.f);
        android.graphics.Rect v4_6 = new android.text.TextPaint(1);
        this.c = v4_6;
        v4_6.setTextSize(((float) this.h));
        this.c.setColor(this.g);
        this.d = new android.graphics.Rect();
        return;
    }

    private void a(android.graphics.Canvas p7, int p8, int p9, android.view.View p10, androidx.recyclerview.widget.RecyclerView$LayoutParams p11, int p12)
    {
        p7.drawRect(((float) p8), ((float) ((p10.getTop() - p11.topMargin) - this.e)), ((float) p9), ((float) (p10.getTop() - p11.topMargin)), this.b);
        this.c.getTextBounds(((y2.a) this.a.get(p12)).e(), 0, ((y2.a) this.a.get(p12)).e().length(), this.d);
        p7.drawText(((y2.a) this.a.get(p12)).e(), ((float) p10.getPaddingLeft()), ((float) ((p10.getTop() - p11.topMargin) - ((this.e / 2) - (this.d.height() / 2)))), this.c);
        return;
    }

    public void b(java.util.List p1)
    {
        this.a = p1;
        return;
    }

    public void getItemOffsets(android.graphics.Rect p2, android.view.View p3, androidx.recyclerview.widget.RecyclerView p4, androidx.recyclerview.widget.RecyclerView$State p5)
    {
        super.getItemOffsets(p2, p3, p4, p5);
        int v3_10 = ((androidx.recyclerview.widget.RecyclerView$LayoutParams) p3.getLayoutParams()).getViewLayoutPosition();
        int v4_6 = this.a;
        if ((v4_6 != 0) && ((!v4_6.isEmpty()) && ((v3_10 <= (this.a.size() - 1)) && (v3_10 > -1)))) {
            if (v3_10 != 0) {
                if ((((y2.a) this.a.get(v3_10)).e() != null) && (!((y2.a) this.a.get(v3_10)).e().equals(((y2.a) this.a.get((v3_10 - 1))).e()))) {
                    p2.set(0, this.e, 0, 0);
                }
            } else {
                p2.set(0, this.e, 0, 0);
                return;
            }
        }
        return;
    }

    public void onDraw(android.graphics.Canvas p11, androidx.recyclerview.widget.RecyclerView p12, androidx.recyclerview.widget.RecyclerView$State p13)
    {
        super.onDraw(p11, p12, p13);
        int v2 = p12.getPaddingLeft();
        int v3 = (p12.getWidth() - p12.getPaddingRight());
        int v13_2 = p12.getChildCount();
        int v7 = 0;
        while (v7 < v13_2) {
            android.graphics.Canvas v1;
            android.view.View v4 = p12.getChildAt(v7);
            androidx.recyclerview.widget.RecyclerView$LayoutParams v5_1 = ((androidx.recyclerview.widget.RecyclerView$LayoutParams) v4.getLayoutParams());
            int v6 = v5_1.getViewLayoutPosition();
            void v0_2 = this.a;
            if ((v0_2 == 0) || ((v0_2.isEmpty()) || ((v6 > (this.a.size() - 1)) || (v6 <= -1)))) {
                v1 = p11;
            } else {
                if (v6 != 0) {
                    v1 = p11;
                    if ((((y2.a) this.a.get(v6)).e() != null) && (!((y2.a) this.a.get(v6)).e().equals(((y2.a) this.a.get((v6 - 1))).e()))) {
                        this.a(p11, v2, v3, v4, v5_1, v6);
                    }
                } else {
                    v1 = p11;
                    this.a(p11, v2, v3, v4, v5_1, v6);
                }
            }
            v7++;
            p11 = v1;
        }
        return;
    }

    public void onDrawOver(android.graphics.Canvas p12, androidx.recyclerview.widget.RecyclerView p13, androidx.recyclerview.widget.RecyclerView$State p14)
    {
        float v14_8 = ((androidx.recyclerview.widget.LinearLayoutManager) p13.getLayoutManager()).findFirstVisibleItemPosition();
        if (v14_8 >= 0) {
            String v0_4 = this.a;
            if ((v0_4 != null) && (!v0_4.isEmpty())) {
                String v0_3 = ((y2.a) this.a.get(v14_8)).e();
                int v1_1 = p13.findViewHolderForLayoutPosition(v14_8).itemView;
                int v2 = 1;
                float v14_2 = (v14_8 + 1);
                if ((v14_2 >= this.a.size()) || ((v0_3 == null) || ((v0_3.equals(((y2.a) this.a.get(v14_2)).e())) || ((v1_1.getHeight() + v1_1.getTop()) >= this.e)))) {
                    v2 = 0;
                } else {
                    p12.save();
                    p12.translate(0, ((float) ((v1_1.getHeight() + v1_1.getTop()) - this.e)));
                }
                p12.drawRect(((float) p13.getPaddingLeft()), ((float) p13.getPaddingTop()), ((float) (p13.getRight() - p13.getPaddingRight())), ((float) (p13.getPaddingTop() + this.e)), this.b);
                this.c.getTextBounds(v0_3, 0, v0_3.length(), this.d);
                float v14_21 = this.e;
                p12.drawText(v0_3, ((float) v1_1.getPaddingLeft()), ((float) ((p13.getPaddingTop() + v14_21) - ((v14_21 / 2) - (this.d.height() / 2)))), this.c);
                if (v2 != 0) {
                    p12.restore();
                }
            }
        }
        return;
    }
}
