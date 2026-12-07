package com.yunke.helper.ui.logsummary.view;
public final class CustomRangeWeekView extends com.haibin.calendarview.RangeWeekView {
    public static final int z = 8;
    private int y;

    static CustomRangeWeekView()
    {
        return;
    }

    public CustomRangeWeekView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    protected boolean A(android.graphics.Canvas p9, com.haibin.calendarview.c p10, int p11, boolean p12, boolean p13, boolean p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "calendar");
        float v2_7 = this.q;
        int v6 = (p11 + (v2_7 / 2));
        int v7_1 = (this.p / 2);
        if (!p13) {
            if (p14) {
                android.graphics.Paint v4_0 = this.y;
                p9.drawRect(((float) v6), ((float) (v7_1 - v4_0)), ((float) (v2_7 + p11)), ((float) (v4_0 + v7_1)), this.i);
            }
            p9.drawCircle(((float) v6), ((float) v7_1), ((float) this.y), this.i);
        } else {
            if (!p14) {
                int v0_1 = this.y;
                float v3_3 = ((float) v6);
                p9.drawRect(((float) p11), ((float) (v7_1 - v0_1)), v3_3, ((float) (v0_1 + v7_1)), this.i);
                p9.drawCircle(v3_3, ((float) v7_1), ((float) this.y), this.i);
            } else {
                android.graphics.Paint v4_6 = this.y;
                p9.drawRect(((float) p11), ((float) (v7_1 - v4_6)), ((float) (v2_7 + p11)), ((float) (v7_1 + v4_6)), this.i);
            }
        }
        return 0;
    }

    protected void B(android.graphics.Canvas p4, com.haibin.calendarview.c p5, int p6, boolean p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "calendar");
        float v0_2 = this.r;
        float v6_4 = (p6 + (this.q / 2));
        boolean v1_2 = this.d(p5);
        boolean v2 = this.f(p5);
        if (!p8) {
            if (p7 == null) {
                android.graphics.Paint v5_2;
                String v7_2 = String.valueOf(p5.j());
                if (!p5.F()) {
                    if ((!p5.G()) || ((!v1_2) || (v2))) {
                        v5_2 = this.c;
                    } else {
                        v5_2 = this.b;
                    }
                } else {
                    v5_2 = this.l;
                }
                p4.drawText(v7_2, ((float) v6_4), v0_2, v5_2);
                return;
            } else {
                android.graphics.Paint v5_4;
                String v7_4 = String.valueOf(p5.j());
                if (!p5.F()) {
                    if ((!p5.G()) || ((!v1_2) || (v2))) {
                        v5_4 = this.c;
                    } else {
                        v5_4 = this.j;
                    }
                } else {
                    v5_4 = this.l;
                }
                p4.drawText(v7_4, ((float) v6_4), v0_2, v5_4);
                return;
            }
        } else {
            p4.drawText(String.valueOf(p5.j()), ((float) v6_4), v0_2, this.k);
            return;
        }
    }

    protected void h()
    {
        this.y = ((Math.min(this.q, this.p) / 5) * 2);
        this.h.setStyle(android.graphics.Paint$Style.STROKE);
        return;
    }

    protected void z(android.graphics.Canvas p2, com.haibin.calendarview.c p3, int p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "calendar");
        p2.drawCircle(((float) (p4 + (this.q / 2))), ((float) (this.p / 2)), ((float) this.y), this.h);
        return;
    }
}
