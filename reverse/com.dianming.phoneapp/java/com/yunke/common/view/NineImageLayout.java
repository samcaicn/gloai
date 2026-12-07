package com.yunke.common.view;
public final class NineImageLayout extends android.view.ViewGroup {
    private int a;
    private final float b;
    private float c;
    private float d;
    private final float e;
    private int f;
    private int g;

    public NineImageLayout(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public NineImageLayout(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public NineImageLayout(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        super.b = 1084227584;
        super.e = 1061518424;
        super.c = android.util.TypedValue.applyDimension(1, 1084227584, p2.getResources().getDisplayMetrics());
        return;
    }

    public synthetic NineImageLayout(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic void a(android.view.View p0)
    {
        com.yunke.common.view.NineImageLayout.setImageUrls$lambda$0(p0);
        return;
    }

    private final int b(int p4)
    {
        int v0_1 = (this.getPaddingTop() + this.getPaddingBottom());
        float v1_4 = this.getChildCount();
        if (v1_4 > 0) {
            float v1_0 = ((v1_4 - 1) / this.a);
            v0_1 += ((int) (((float) ((v1_0 + 1) * p4)) + (((float) v1_0) * this.c)));
        }
        return v0_1;
    }

    private final int c(int p4)
    {
        int v0_2 = (this.getPaddingLeft() + this.getPaddingRight());
        float v1_3 = this.getChildCount();
        return (v0_2 + ((int) (((float) (p4 * v1_3)) + (((float) (v1_3 - 1)) * this.c))));
    }

    private static final void setImageUrls$lambda$0(android.view.View p0)
    {
        return;
    }

    public final int getColumnCount()
    {
        return this.a;
    }

    public final float getItemAspectRatio()
    {
        return this.d;
    }

    public final int getItemHeight()
    {
        return this.g;
    }

    public final int getItemWidth()
    {
        return this.f;
    }

    public final float getSpacing()
    {
        return this.c;
    }

    protected void measureChild(android.view.View p4, int p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "child");
        int v0_2 = p4.getLayoutParams();
        p4.measure(android.view.ViewGroup.getChildMeasureSpec(p5, (this.getPaddingLeft() + this.getPaddingRight()), v0_2.width), android.view.ViewGroup.getChildMeasureSpec(p6, (this.getPaddingLeft() + this.getPaddingRight()), v0_2.height));
        return;
    }

    protected void onLayout(boolean p5, int p6, int p7, int p8, int p9)
    {
        p5 = this.getChildCount();
        p6 = 0;
        while (p6 < p5) {
            int v8_3 = this.a;
            int v9_2 = ((int) (((float) this.getPaddingLeft()) + (((float) (p6 % v8_3)) * (this.c + ((float) this.f)))));
            int v2_2 = this.g;
            int v8_2 = ((int) (((float) this.getPaddingTop()) + (((float) (p6 / v8_3)) * (this.c + ((float) v2_2)))));
            this.getChildAt(p6).layout(v9_2, v8_2, (this.f + v9_2), (v2_2 + v8_2));
            p6++;
        }
        return;
    }

    protected void onMeasure(int p6, int p7)
    {
        int v0_0 = this.getChildCount();
        int v1_5 = android.view.View$MeasureSpec.getSize(p6);
        if (v0_0 != 1) {
            if ((v0_0 <= 3) || (v0_0 != 4)) {
                int v0_1 = 3;
            } else {
                v0_1 = 2;
            }
            this.a = v0_1;
            int v0_7 = ((int) ((((float) ((v1_5 - this.getPaddingLeft()) - this.getPaddingRight())) - (((float) 2) * this.c)) / ((float) 3)));
            this.f = v0_7;
            this.g = ((int) (((float) v0_7) / this.d));
        } else {
            this.a = 1;
            int v0_13 = ((int) (((float) v1_5) * this.e));
            int v1_8 = this.d;
            if (v1_8 >= 1065353216) {
                this.f = v0_13;
                this.g = ((int) (((float) v0_13) / v1_8));
            } else {
                this.g = v0_13;
                this.f = ((int) (((float) v0_13) * v1_8));
            }
        }
        int v0_20 = this.getChildCount();
        int v1_9 = 0;
        while (v1_9 < v0_20) {
            int v2_6 = this.getChildAt(v1_9);
            String v3_1 = v2_6.getLayoutParams();
            v3_1.width = this.f;
            v3_1.height = this.g;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "view");
            this.measureChild(v2_6, p6, p7);
            v1_9++;
        }
        int v0_21 = android.view.View$MeasureSpec.getMode(p7);
        if ((v0_21 == -2147483648) || (v0_21 == 0)) {
            p7 = android.view.View$MeasureSpec.makeMeasureSpec(this.b(this.g), 1073741824);
        }
        int v0_22 = android.view.View$MeasureSpec.getMode(p6);
        if ((v0_22 == -2147483648) || (v0_22 == 0)) {
            super.onMeasure(android.view.View$MeasureSpec.makeMeasureSpec(this.c(this.f), 1073741824), p7);
            return;
        } else {
            super.onMeasure(p6, p7);
            return;
        }
    }

    public final void setColumnCount(int p1)
    {
        this.a = p1;
        this.invalidate();
        return;
    }

    public final void setImageUrls(java.util.List p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "imageUrls");
        this.removeAllViews();
        if (p12.size() != 0) {
            int v0_1;
            if (p12.size() != 1) {
                v0_1 = 1065353216;
            } else {
                v0_1 = 1060768744;
            }
            this.d = v0_1;
            int v0_2 = p12.size();
            int v2 = 0;
            while (v2 < v0_2) {
                android.widget.ImageView v6_1 = new android.widget.ImageView(this.getContext());
                if (p12.size() != 1) {
                    v6_1.setScaleType(android.widget.ImageView$ScaleType.CENTER);
                    android.content.Context v4_0 = this.getContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "context");
                    com.yunke.common.util.GlideUtils.z(com.yunke.common.util.GlideUtils.a, v4_0, ((String) p12.get(v2)), v6_1, 1084227584, 0, 16, 0);
                } else {
                    com.bumptech.glide.b.F(this.getContext()).u().y1(((String) p12.get(v2))).m1(new com.yunke.common.view.NineImageLayout$setImageUrls$1(v6_1));
                }
                this.addView(v6_1);
                v6_1.setOnClickListener(new com.yunke.common.view.b());
                v2++;
            }
            return;
        } else {
            return;
        }
    }

    public final void setItemAspectRatio(float p1)
    {
        this.d = p1;
        return;
    }

    public final void setSpacing(float p1)
    {
        this.c = p1;
        this.invalidate();
        return;
    }
}
