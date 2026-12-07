package com.yunke.common.view;
public final class NineGridImageView extends android.view.ViewGroup {
    public static final com.yunke.common.view.NineGridImageView$Companion k = None;
    public static final int l = 0;
    public static final int m = 1;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private final java.util.List h;
    private java.util.List i;
    private com.yunke.common.view.adapter.NineGridImageViewAdapter j;

    static NineGridImageView()
    {
        com.yunke.common.view.NineGridImageView.k = new com.yunke.common.view.NineGridImageView$Companion(0);
        return;
    }

    public NineGridImageView(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        this(p3, 0, 2, 0);
        return;
    }

    public NineGridImageView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.h = new java.util.ArrayList();
        android.content.res.TypedArray v2_1 = p2.obtainStyledAttributes(p3, com.yunke.common.R$styleable.NineGridImageView);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "context.obtainStyledAttr…leable.NineGridImageView)");
        super.e = ((int) v2_1.getDimension(com.yunke.common.R$styleable.NineGridImageView_imgGap, 0));
        super.f = v2_1.getDimensionPixelSize(com.yunke.common.R$styleable.NineGridImageView_singleImgSize, -1);
        super.d = v2_1.getInt(com.yunke.common.R$styleable.NineGridImageView_showStyle, 0);
        super.c = v2_1.getInt(com.yunke.common.R$styleable.NineGridImageView_maxSize, 9);
        v2_1.recycle();
        return;
    }

    public synthetic NineGridImageView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void a(com.yunke.common.view.NineGridImageView p0, int p1, android.view.View p2)
    {
        com.yunke.common.view.NineGridImageView.c(p0, p1, p2);
        return;
    }

    private final android.widget.ImageView b(int p3)
    {
        if (p3 >= this.h.size()) {
            android.widget.ImageView v0_4 = this.j;
            if (v0_4 == null) {
                return 0;
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
                android.widget.ImageView v0_1 = v0_4.a(this.getContext());
                this.h.add(v0_1);
                v0_1.setOnClickListener(new com.yunke.common.view.a(this, p3));
                return v0_1;
            }
        } else {
            return ((android.widget.ImageView) this.h.get(p3));
        }
    }

    private static final void c(com.yunke.common.view.NineGridImageView p1, int p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.common.view.adapter.NineGridImageViewAdapter v3_1 = p1.j;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
        v3_1.c(p1.getContext(), p2, p1.i);
        return;
    }

    private final void d()
    {
        int v0_0 = this.i;
        if (v0_0 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            int v0_1 = v0_0.size();
            int v1 = 0;
            while (v1 < v0_1) {
                android.widget.ImageView v2_1 = this.getChildAt(v1);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type android.widget.ImageView");
                android.widget.ImageView v2_0 = ((android.widget.ImageView) v2_1);
                int v3_0 = this.j;
                if (v3_0 != 0) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_0);
                    int v4_0 = this.getContext();
                    int v5_0 = this.i;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_0);
                    v3_0.b(v4_0, v2_0, v5_0.get(v1));
                }
                int v3_1 = this.b;
                int v4_1 = (v1 / v3_1);
                int v5_5 = (((this.g + this.e) * (v1 % v3_1)) + this.getPaddingLeft());
                int v3_7 = (((this.g + this.e) * v4_1) + this.getPaddingTop());
                int v4_3 = this.g;
                v2_0.layout(v5_5, v3_7, (v5_5 + v4_3), (v4_3 + v3_7));
                v1++;
            }
        }
        return;
    }

    protected void onLayout(boolean p1, int p2, int p3, int p4, int p5)
    {
        this.d();
        return;
    }

    protected void onMeasure(int p5, int p6)
    {
        super.onMeasure(p5, p6);
        int v5_1 = android.view.View$MeasureSpec.getSize(p5);
        int v6_4 = ((v5_1 - this.getPaddingLeft()) - this.getPaddingRight());
        int v0_14 = this.i;
        if (v0_14 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_14);
            if (v0_14.size() > 0) {
                int v0_1 = this.i;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                if (v0_1.size() != 1) {
                    ((android.widget.ImageView) this.h.get(0)).setScaleType(android.widget.ImageView$ScaleType.CENTER_CROP);
                    int v2_3 = this.b;
                    this.g = ((v6_4 - (this.e * (v2_3 - 1))) / v2_3);
                } else {
                    int v0_3 = this.f;
                    if (v0_3 == -1) {
                    } else {
                        if (v0_3 <= v6_4) {
                            v6_4 = v0_3;
                        }
                        this.g = v6_4;
                    }
                }
                int v0_9 = this.a;
                this.setMeasuredDimension(v5_1, ((((this.g * v0_9) + (this.e * (v0_9 - 1))) + this.getPaddingTop()) + this.getPaddingBottom()));
                return;
            }
        }
        this.setMeasuredDimension(v5_1, v5_1);
        return;
    }

    public final void setAdapter(com.yunke.common.view.adapter.NineGridImageViewAdapter p1)
    {
        this.j = p1;
        return;
    }

    public final void setGap(int p1)
    {
        this.e = p1;
        return;
    }

    public final void setImagesData(java.util.List p5)
    {
        if ((p5 != null) && (!p5.isEmpty())) {
            int v0_2 = 0;
            this.setVisibility(0);
            if (this.c > 0) {
                android.widget.ImageView v2_0 = this.c;
                if (p5.size() > v2_0) {
                    p5 = p5.subList(0, v2_0);
                }
            }
            android.widget.ImageView v1_1 = com.yunke.common.view.NineGridImageView.k.a(p5.size(), this.d);
            this.a = v1_1[0];
            this.b = v1_1[1];
            android.widget.ImageView v1_3 = this.i;
            if (v1_3 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                int v0_1 = v1_3.size();
                android.widget.ImageView v1_4 = p5.size();
                if (v0_1 <= v1_4) {
                    if (v0_1 >= v1_4) {
                        this.i = kotlin.jvm.internal.TypeIntrinsics.asMutableList(p5);
                        this.requestLayout();
                        return;
                    }
                    while (v0_1 < v1_4) {
                        android.widget.ImageView v2_4 = this.b(v0_1);
                        if (v2_4 != null) {
                            this.addView(v2_4, this.generateDefaultLayoutParams());
                            v0_1++;
                        } else {
                            return;
                        }
                    }
                } else {
                    this.removeViews(v1_4, (v0_1 - v1_4));
                }
            } else {
                while (v0_2 < p5.size()) {
                    android.widget.ImageView v1_6 = this.b(v0_2);
                    if (v1_6 != null) {
                        this.addView(v1_6, this.generateDefaultLayoutParams());
                        v0_2++;
                    }
                }
            }
            this.i = kotlin.jvm.internal.TypeIntrinsics.asMutableList(p5);
            this.requestLayout();
            return;
        } else {
            this.setVisibility(8);
            return;
        }
    }

    public final void setMaxSize(int p1)
    {
        this.c = p1;
        return;
    }

    public final void setShowStyle(int p1)
    {
        this.d = p1;
        return;
    }

    public final void setSingleImgSize(int p1)
    {
        this.f = p1;
        return;
    }
}
