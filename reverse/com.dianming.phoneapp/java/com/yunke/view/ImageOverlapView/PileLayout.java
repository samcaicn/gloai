package com.yunke.view.ImageOverlapView;
public class PileLayout extends android.view.ViewGroup {
    protected float a;
    protected float b;

    public PileLayout(android.content.Context p3)
    {
        this(p3, 0, 0);
        return;
    }

    public PileLayout(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public PileLayout(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        android.content.res.TypedArray v1_1 = p1.obtainStyledAttributes(p2, com.yunke.enterprise.R$styleable.PileLayout);
        super.a = v1_1.getDimension(com.yunke.enterprise.R$styleable.PileLayout_PileLayout_vertivalSpace, super.a(1082130432));
        super.b = v1_1.getDimension(com.yunke.enterprise.R$styleable.PileLayout_PileLayout_pileWidth, super.a(1092616192));
        v1_1.recycle();
        return;
    }

    public float a(float p3)
    {
        return android.util.TypedValue.applyDimension(1, p3, this.getResources().getDisplayMetrics());
    }

    protected android.view.ViewGroup$LayoutParams generateDefaultLayoutParams()
    {
        return new android.view.ViewGroup$MarginLayoutParams(-2, -2);
    }

    public android.view.ViewGroup$LayoutParams generateLayoutParams(android.util.AttributeSet p3)
    {
        return new android.view.ViewGroup$MarginLayoutParams(this.getContext(), p3);
    }

    protected android.view.ViewGroup$LayoutParams generateLayoutParams(android.view.ViewGroup$LayoutParams p2)
    {
        return new android.view.ViewGroup$MarginLayoutParams(p2);
    }

    protected void onLayout(boolean p18, int p19, int p20, int p21, int p22)
    {
        int v1 = (p21 - p19);
        int v2_0 = this.getPaddingLeft();
        int v3_2 = this.getPaddingTop();
        int v4 = this.getChildCount();
        int v6 = 0;
        int v7_0 = 0;
        int v8_0 = 0;
        while (v6 < v4) {
            float v9_0 = this.getChildAt(v6);
            if (v9_0.getVisibility() != 8) {
                android.view.ViewGroup$MarginLayoutParams v10_2 = ((android.view.ViewGroup$MarginLayoutParams) v9_0.getLayoutParams());
                int v11_3 = ((v10_2.leftMargin + v9_0.getMeasuredWidth()) + v10_2.rightMargin);
                if (((v2_0 + v11_3) + this.getPaddingRight()) > v1) {
                    v2_0 = this.getPaddingLeft();
                    v3_2 = ((int) (((float) v3_2) + (((float) v7_0) + this.a)));
                    v7_0 = 0;
                    v8_0 = 0;
                }
                int v12_4 = v10_2.leftMargin;
                v9_0.layout((v2_0 + v12_4), (v10_2.topMargin + v3_2), ((v12_4 + v2_0) + v9_0.getMeasuredWidth()), ((v10_2.topMargin + v3_2) + v9_0.getMeasuredHeight()));
                v2_0 += v11_3;
                int v11_4 = v10_2.topMargin;
                float v9_1 = v9_0.getMeasuredHeight();
                if (v8_0 != (v4 - 1)) {
                    v2_0 = ((int) (((float) v2_0) - this.b));
                }
                v7_0 = Math.max(v7_0, ((v11_4 + v9_1) + v10_2.bottomMargin));
                v8_0++;
            }
            v6++;
        }
        return;
    }

    protected void onMeasure(int p21, int p22)
    {
        super.onMeasure(p21, p22);
        int v6 = android.view.View$MeasureSpec.getMode(p21);
        int v7_0 = android.view.View$MeasureSpec.getSize(p21);
        int v8 = android.view.View$MeasureSpec.getMode(p22);
        int v9 = android.view.View$MeasureSpec.getSize(p22);
        int v10 = this.getChildCount();
        int v1_0 = 0;
        int v2_2 = 0;
        int v12 = 0;
        int v13_0 = 0;
        int v14_1 = 0;
        int v15 = 0;
        while (v12 < v10) {
            int v16_0;
            int v3_2 = v1_0;
            int v1_5 = this.getChildAt(v12);
            if (v1_5.getVisibility() != 8) {
                float v5_3;
                int v11_1 = v3_2;
                v16_0 = v7_0;
                int v7_2 = v2_2;
                this.measureChildWithMargins(v1_5, p21, 0, p22, 0);
                int v2_8 = ((android.view.ViewGroup$MarginLayoutParams) v1_5.getLayoutParams());
                int v3_6 = ((v1_5.getMeasuredWidth() + v2_8.leftMargin) + v2_8.rightMargin);
                int v1_8 = ((v1_5.getMeasuredHeight() + v2_8.topMargin) + v2_8.bottomMargin);
                int v2_10 = (v14_1 + v3_6);
                float v4_7 = ((float) v2_10);
                if (v15 <= 0) {
                    v5_3 = 0;
                } else {
                    v5_3 = this.b;
                }
                if ((v4_7 - v5_3) <= ((float) ((v16_0 - this.getPaddingLeft()) - this.getPaddingRight()))) {
                    int v2_14;
                    if (v15 <= 0) {
                        v2_14 = v2_10;
                    } else {
                        v2_14 = ((int) (v4_7 - this.b));
                    }
                    v14_1 = v2_14;
                    v2_2 = Math.max(v7_2, v1_8);
                    v1_0 = v11_1;
                } else {
                    v13_0 = Math.max(v13_0, v14_1);
                    v2_2 = v1_8;
                    v1_0 = ((int) (((float) v11_1) + (((float) v7_2) + this.a)));
                    v14_1 = v3_6;
                    v15 = 0;
                }
                if (v12 == (v10 - 1)) {
                    v1_0 += v2_2;
                    v13_0 = Math.max(v14_1, v13_0);
                }
                v15++;
            } else {
                if (v12 != (v10 - 1)) {
                    v1_0 = v3_2;
                } else {
                    v1_0 = (v3_2 + v2_2);
                    v13_0 = Math.max(v13_0, v14_1);
                }
                v16_0 = v7_0;
            }
            v12++;
            v7_0 = v16_0;
        }
        int v7_1;
        int v11_0 = v1_0;
        if (v6 != 1073741824) {
            v7_1 = ((v13_0 + this.getPaddingLeft()) + this.getPaddingRight());
        } else {
            v7_1 = v7_0;
        }
        if (v8 != 1073741824) {
            v9 = ((this.getPaddingTop() + v11_0) + this.getPaddingBottom());
        }
        this.setMeasuredDimension(v7_1, v9);
        return;
    }
}
