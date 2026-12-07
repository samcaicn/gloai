package com.yunke.aioutbound.view.main.customer.detail;
public final class MonthRangeView extends android.view.View {
    public static final synthetic int m;
    public java.time.YearMonth a;
    public java.time.LocalDate b;
    public java.time.LocalDate c;
    public kotlin.jvm.functions.Function0 d;
    public kotlin.jvm.functions.Function1 e;
    public boolean f;
    public final float g;
    public final float h;
    public final android.graphics.Paint i;
    public final android.graphics.Paint j;
    public final android.graphics.Paint k;
    public final android.view.GestureDetector l;

    public MonthRangeView(android.content.Context p3)
    {
        p3.getClass();
        this(p3, 0, 2, 0);
        return;
    }

    public MonthRangeView(android.content.Context p4, android.util.AttributeSet p5)
    {
        p4.getClass();
        super(p4, p5);
        android.view.GestureDetector v5_5 = java.time.YearMonth.now();
        v5_5.getClass();
        super.a = v5_5;
        android.view.GestureDetector v5_1 = super.getResources().getDisplayMetrics().density;
        super.g = v5_1;
        super.h = (1110966272 * v5_1);
        android.view.GestureDetector v5_3 = new android.graphics.Paint(1);
        v5_3.setTextAlign(android.graphics.Paint$Align.CENTER);
        v5_3.setTextSize((1097859072 * super.getResources().getDisplayMetrics().scaledDensity));
        super.i = v5_3;
        android.view.GestureDetector v5_6 = new android.graphics.Paint(1);
        v5_6.setColor(android.graphics.Color.parseColor("#006AFF"));
        super.j = v5_6;
        android.view.GestureDetector v5_8 = new android.graphics.Paint(1);
        v5_8.setColor(android.graphics.Color.parseColor("#E5F0FF"));
        super.k = v5_8;
        super.l = new android.view.GestureDetector(p4, new bp2(super, 0));
        return;
    }

    public synthetic MonthRangeView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public final int a()
    {
        return (this.a.atDay(1).getDayOfWeek().getValue() % 7);
    }

    public final java.time.LocalDate getEnd()
    {
        return this.c;
    }

    public final java.time.YearMonth getMonth()
    {
        return this.a;
    }

    public final kotlin.jvm.functions.Function0 getOnRangeChange()
    {
        return this.d;
    }

    public final kotlin.jvm.functions.Function1 getOnSwipe()
    {
        return this.e;
    }

    public final java.time.LocalDate getStart()
    {
        return this.b;
    }

    public final void onDraw(android.graphics.Canvas p22)
    {
        p22.getClass();
        float v7_0 = (((float) this.getWidth()) / 1088421888);
        float v8 = this.h;
        float v9_0 = 1073741824;
        float v10 = ((Math.min(v7_0, v8) / 1073741824) - (1082130432 * this.g));
        java.time.LocalDate v11 = this.b;
        java.time.LocalDate v12 = this.c;
        android.graphics.Paint v13 = this.i;
        float v14 = ((v13.ascent() + v13.descent()) / 1073741824);
        int v15 = this.a.lengthOfMonth();
        android.graphics.Canvas v1_1 = 1;
        if (1 <= v15) {
            float v2_4 = 1;
            while(true) {
                int v16_2;
                float v3_3 = ((this.a() + v2_4) - v1_1);
                float v5_0 = (v7_0 / v9_0);
                float v4_3 = ((((float) (v3_3 % 7)) * v7_0) + v5_0);
                android.graphics.Paint v6_2 = ((v8 / v9_0) + (((float) (v3_3 / 7)) * v8));
                float v3_8 = this.a.atDay(v2_4);
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_8, v11)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_8, v12))) {
                    v16_2 = 0;
                } else {
                    v16_2 = v1_1;
                }
                if ((v11 == null) || ((v12 == null) || ((v3_8.isBefore(v11)) || ((v3_8.isAfter(v12)) || (kotlin.jvm.internal.Intrinsics.areEqual(v11, v12)))))) {
                    int v19_0 = v1_1;
                    int v20 = v2_4;
                    float v9_1 = v4_3;
                    float v18_0 = v7_0;
                    android.graphics.Canvas v1_6 = p22;
                    float v7_1 = v6_2;
                } else {
                    float v17_4;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_8, v11)) {
                        v17_4 = (v4_3 - v5_0);
                    } else {
                        v17_4 = v4_3;
                    }
                    float v5_1;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_8, v12)) {
                        v5_1 = (v5_0 + v4_3);
                    } else {
                        v5_1 = v4_3;
                    }
                    v20 = v2_4;
                    v9_1 = v4_3;
                    v18_0 = v7_0;
                    v7_1 = v6_2;
                    v19_0 = v1_1;
                    v1_6 = p22;
                    p22.drawRect(v17_4, (v6_2 - v10), v5_1, (v6_2 + v10), this.k);
                }
                if (v16_2 != 0) {
                    v1_6.drawCircle(v9_1, v7_1, v10, this.j);
                }
                float v2_1;
                if (v16_2 == 0) {
                    v2_1 = android.graphics.Color.parseColor("#333333");
                } else {
                    v2_1 = -1;
                }
                v13.setColor(v2_1);
                v1_6.drawText(String.valueOf(v20), v9_1, (v7_1 - v14), v13);
                float v2_3 = v20;
                if (v2_3 == v15) {
                    break;
                }
                v2_4 = (v2_3 + 1);
                v7_0 = v18_0;
                v1_1 = v19_0;
                v9_0 = 1073741824;
            }
        }
        return;
    }

    public final void onMeasure(int p2, int p3)
    {
        this.setMeasuredDimension(android.view.View$MeasureSpec.getSize(p2), ((int) (((float) (((this.a.lengthOfMonth() + this.a()) + 6) / 7)) * this.h)));
        return;
    }

    public final boolean onTouchEvent(android.view.MotionEvent p1)
    {
        p1.getClass();
        return this.l.onTouchEvent(p1);
    }

    public final void setMonth(java.time.YearMonth p1)
    {
        p1.getClass();
        this.a = p1;
        this.requestLayout();
        this.invalidate();
        return;
    }

    public final void setOnRangeChange(kotlin.jvm.functions.Function0 p1)
    {
        this.d = p1;
        return;
    }

    public final void setOnSwipe(kotlin.jvm.functions.Function1 p1)
    {
        this.e = p1;
        return;
    }
}
