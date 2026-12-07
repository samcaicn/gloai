package com.yunke.helper.ui.logsummary.view;
public final class CircleWeekView extends com.haibin.calendarview.WeekView {
    public static final int z = 8;
    private int y;

    static CircleWeekView()
    {
        return;
    }

    public CircleWeekView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    protected void h()
    {
        this.y = ((Math.min(this.q, this.p) / 5) * 2);
        return;
    }

    protected void w(android.graphics.Canvas p3, com.haibin.calendarview.c p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "calendar");
        p3.drawCircle(((float) (p5 + (this.q / 2))), ((float) (this.p / 2)), ((float) this.y), this.h);
        return;
    }

    protected boolean x(android.graphics.Canvas p2, com.haibin.calendarview.c p3, int p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "calendar");
        p2.drawCircle(((float) (p4 + (this.q / 2))), ((float) (this.p / 2)), ((float) this.y), this.i);
        return 0;
    }

    protected void y(android.graphics.Canvas p4, com.haibin.calendarview.c p5, int p6, boolean p7, boolean p8)
    {
        float v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "calendar");
        float v6_2 = (p6 + (this.q / 2));
        String v0_12 = ((- this.p) / 6);
        if (!p5.F()) {
            v1_2 = String.valueOf(p5.j());
        } else {
            v1_2 = "今";
        }
        String v0_4;
        float v6_1 = ((float) v6_2);
        if (!p8) {
            if (!p5.F()) {
                if (!p7) {
                    v0_4 = this.b;
                } else {
                    v0_4 = this.j;
                }
            } else {
                v0_4 = this.l;
            }
        } else {
            v0_4 = this.k;
        }
        p4.drawText(v1_2, v6_1, (this.r + ((float) v0_12)), v0_4);
        String v0_5 = p5.o();
        if ((v0_5 != null) && (v0_5.length() != 0)) {
            android.graphics.Paint v5_2;
            String v0_7 = p5.o();
            if (!p8) {
                if (!p5.F()) {
                    if (!p7) {
                        v5_2 = this.d;
                    } else {
                        v5_2 = this.g;
                    }
                } else {
                    v5_2 = this.m;
                }
            } else {
                v5_2 = this.e;
            }
            p4.drawText(v0_7, v6_1, ((this.r + ((float) (this.p / 8))) - ((float) 10)), v5_2);
        }
        return;
    }
}
