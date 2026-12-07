package com.yunke.home.view.flow;
public class FlowLayout extends android.view.ViewGroup {
    public java.util.List a;
    public java.util.List b;
    public java.util.List c;
    public int d;
    public java.util.List e;

    public FlowLayout(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public FlowLayout(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public FlowLayout(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        super(p2, p3, p4);
        super.a = new java.util.ArrayList();
        super.b = new java.util.ArrayList();
        super.c = new java.util.ArrayList();
        super.e = new java.util.ArrayList();
        android.content.res.TypedArray v2_1 = p2.obtainStyledAttributes(p3, com.yunke.home.R$styleable.TagFlowLayout);
        super.d = v2_1.getInt(com.yunke.home.R$styleable.TagFlowLayout_tag_gravity, -1);
        if (androidx.core.text.TextUtilsCompat.getLayoutDirectionFromLocale(java.util.Locale.getDefault()) == 1) {
            if (super.d != -1) {
                super.d = -1;
            } else {
                super.d = 1;
            }
        }
        v2_1.recycle();
        return;
    }

    public android.view.ViewGroup$LayoutParams generateDefaultLayoutParams()
    {
        this = new android.view.ViewGroup$MarginLayoutParams;
        this(-2, -2);
        return this;
    }

    public android.view.ViewGroup$LayoutParams generateLayoutParams(android.util.AttributeSet p2)
    {
        return new android.view.ViewGroup$MarginLayoutParams(this.getContext(), p2);
    }

    public android.view.ViewGroup$LayoutParams generateLayoutParams(android.view.ViewGroup$LayoutParams p1)
    {
        this = new android.view.ViewGroup$MarginLayoutParams;
        this(p1);
        return this;
    }

    public void onLayout(boolean p11, int p12, int p13, int p14, int p15)
    {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.e.clear();
        int v11_4 = this.getWidth();
        int v12_0 = this.getChildCount();
        int v14_0 = 0;
        int v15_0 = 0;
        int v0_1 = 0;
        while (v14_0 < v12_0) {
            int v2_0 = this.getChildAt(v14_0);
            if (v2_0.getVisibility() != 8) {
                java.util.List v1_1 = ((android.view.ViewGroup$MarginLayoutParams) v2_0.getLayoutParams());
                int v3_2 = v2_0.getMeasuredWidth();
                int v4_3 = v2_0.getMeasuredHeight();
                if ((((v3_2 + v0_1) + v1_1.leftMargin) + v1_1.rightMargin) > ((v11_4 - this.getPaddingLeft()) - this.getPaddingRight())) {
                    this.b.add(Integer.valueOf(v15_0));
                    this.a.add(this.e);
                    this.c.add(Integer.valueOf(v0_1));
                    v15_0 = ((v1_1.topMargin + v4_3) + v1_1.bottomMargin);
                    this.e = new java.util.ArrayList();
                    v0_1 = 0;
                }
                v0_1 += ((v3_2 + v1_1.leftMargin) + v1_1.rightMargin);
                v15_0 = Math.max(v15_0, ((v4_3 + v1_1.topMargin) + v1_1.bottomMargin));
                this.e.add(v2_0);
            }
            v14_0++;
        }
        this.b.add(Integer.valueOf(v15_0));
        this.c.add(Integer.valueOf(v0_1));
        this.a.add(this.e);
        int v12_1 = this.getPaddingLeft();
        int v14_4 = this.getPaddingTop();
        int v15_7 = this.a.size();
        int v0_5 = 0;
        while (v0_5 < v15_7) {
            this.e = ((java.util.List) this.a.get(v0_5));
            int v2_7 = ((Integer) this.b.get(v0_5)).intValue();
            int v3_9 = ((Integer) this.c.get(v0_5)).intValue();
            int v4_6 = this.d;
            if (v4_6 == -1) {
                v12_1 = this.getPaddingLeft();
            } else {
                if (v4_6 == 0) {
                    v12_1 = (((v11_4 - v3_9) / 2) + this.getPaddingLeft());
                } else {
                    if (v4_6 == 1) {
                        v12_1 = ((v11_4 - (v3_9 + this.getPaddingLeft())) - this.getPaddingRight());
                        java.util.Collections.reverse(this.e);
                    }
                }
            }
            int v3_0 = 0;
            while (v3_0 < this.e.size()) {
                int v4_11 = ((android.view.View) this.e.get(v3_0));
                if (v4_11.getVisibility() != 8) {
                    int v5_12 = ((android.view.ViewGroup$MarginLayoutParams) v4_11.getLayoutParams());
                    int v6_7 = (v5_12.leftMargin + v12_1);
                    int v7_2 = (v5_12.topMargin + v14_4);
                    v4_11.layout(v6_7, v7_2, (v4_11.getMeasuredWidth() + v6_7), (v4_11.getMeasuredHeight() + v7_2));
                    v12_1 += ((v4_11.getMeasuredWidth() + v5_12.leftMargin) + v5_12.rightMargin);
                }
                v3_0++;
            }
            v14_4 += v2_7;
            v0_5++;
        }
        return;
    }

    public void onMeasure(int p19, int p20)
    {
        int v1_1 = android.view.View$MeasureSpec.getSize(p19);
        int v2_3 = android.view.View$MeasureSpec.getMode(p19);
        int v3 = android.view.View$MeasureSpec.getSize(p20);
        int v4 = android.view.View$MeasureSpec.getMode(p20);
        int v5 = this.getChildCount();
        int v6 = 0;
        int v7_0 = 0;
        int v8_0 = 0;
        int v9 = 0;
        int v10_0 = 0;
        while (v6 < v5) {
            int v16_1;
            int v11_0 = this.getChildAt(v6);
            if (v11_0.getVisibility() != 8) {
                this.measureChild(v11_0, p19, p20);
                int v14_1 = ((android.view.ViewGroup$MarginLayoutParams) v11_0.getLayoutParams());
                v16_1 = v1_1;
                int v15_2 = ((v11_0.getMeasuredWidth() + v14_1.leftMargin) + v14_1.rightMargin);
                int v1_8 = ((v11_0.getMeasuredHeight() + v14_1.topMargin) + v14_1.bottomMargin);
                int v11_3 = (v8_0 + v15_2);
                if (v11_3 <= ((v16_1 - this.getPaddingLeft()) - this.getPaddingRight())) {
                    v1_8 = Math.max(v9, v1_8);
                    v15_2 = v11_3;
                } else {
                    v7_0 = Math.max(v7_0, v8_0);
                    v10_0 += v9;
                }
                if (v6 == (v5 - 1)) {
                    v7_0 = Math.max(v15_2, v7_0);
                    v10_0 += v1_8;
                }
                v9 = v1_8;
                v8_0 = v15_2;
            } else {
                if (v6 == (v5 - 1)) {
                    v7_0 = Math.max(v8_0, v7_0);
                    v10_0 += v9;
                }
                int v13 = p20;
                v16_1 = v1_1;
            }
            v6++;
            v1_1 = v16_1;
        }
        int v2_2;
        if (v2_3 != 1073741824) {
            v2_2 = (this.getPaddingRight() + (v7_0 + this.getPaddingLeft()));
        } else {
            v2_2 = v1_1;
        }
        if (v4 != 1073741824) {
            v3 = ((v10_0 + this.getPaddingTop()) + this.getPaddingBottom());
        }
        this.setMeasuredDimension(v2_2, v3);
        return;
    }
}
