package com.yunke.helper.ui.logsummary.view;
public final class CustomRangeMonthView extends com.haibin.calendarview.RangeMonthView {
    public static final int F = 8;
    private int E;

    static CustomRangeMonthView()
    {
        return;
    }

    public CustomRangeMonthView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    protected boolean A(android.graphics.Canvas p9, com.haibin.calendarview.c p10, int p11, int p12, boolean p13, boolean p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "calendar");
        float v2_6 = this.q;
        float v3_7 = ((v2_6 / 2) + p11);
        android.graphics.Paint v4_6 = ((this.p / 2) + p12);
        if (p14 == 0) {
            if (p15 != null) {
                android.graphics.Paint v6_0 = this.E;
                p9.drawRect(((float) v3_7), ((float) (v4_6 - v6_0)), ((float) (p11 + v2_6)), ((float) (v6_0 + v4_6)), this.i);
            }
            p9.drawCircle(((float) v3_7), ((float) v4_6), ((float) this.E), this.i);
        } else {
            if (p15 == null) {
                float v1_3 = this.E;
                float v13_1 = ((float) v3_7);
                p9.drawRect(((float) p11), ((float) (v4_6 - v1_3)), v13_1, ((float) (v1_3 + v4_6)), this.i);
                p9.drawCircle(v13_1, ((float) v4_6), ((float) this.E), this.i);
            } else {
                float v5_2 = this.E;
                p9.drawRect(((float) p11), ((float) (v4_6 - v5_2)), ((float) (p11 + v2_6)), ((float) (v4_6 + v5_2)), this.i);
            }
        }
        return 0;
    }

    protected void B(android.graphics.Canvas p3, com.haibin.calendarview.c p4, int p5, int p6, boolean p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "calendar");
        float v0_3 = (this.r + ((float) p6));
        float v5_4 = (p5 + (this.q / 2));
        android.graphics.Paint v6_1 = this.d(p4);
        boolean v1 = this.f(p4);
        if (!p8) {
            if (p7 == null) {
                android.graphics.Paint v4_2;
                String v7_2 = String.valueOf(p4.j());
                if (!p4.F()) {
                    if ((!p4.G()) || ((v6_1 == null) || (v1))) {
                        v4_2 = this.c;
                    } else {
                        v4_2 = this.b;
                    }
                } else {
                    v4_2 = this.l;
                }
                p3.drawText(v7_2, ((float) v5_4), v0_3, v4_2);
                return;
            } else {
                android.graphics.Paint v4_4;
                String v7_4 = String.valueOf(p4.j());
                if (!p4.F()) {
                    if ((!p4.G()) || ((v6_1 == null) || (v1))) {
                        v4_4 = this.c;
                    } else {
                        v4_4 = this.j;
                    }
                } else {
                    v4_4 = this.l;
                }
                p3.drawText(v7_4, ((float) v5_4), v0_3, v4_4);
                return;
            }
        } else {
            p3.drawText(String.valueOf(p4.j()), ((float) v5_4), v0_3, this.k);
            return;
        }
    }

    protected void h()
    {
        this.E = ((Math.min(this.q, this.p) / 5) * 2);
        this.h.setStyle(android.graphics.Paint$Style.STROKE);
        return;
    }

    protected void z(android.graphics.Canvas p1, com.haibin.calendarview.c p2, int p3, int p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "calendar");
        p1.drawCircle(((float) (p3 + (this.q / 2))), ((float) (p4 + (this.p / 2))), ((float) this.E), this.h);
        return;
    }
}
