package com.yunke.helper.ui.logsummary.view;
public final class CircleMonthView extends com.haibin.calendarview.MonthView {
    public static final int F = 8;
    private int E;

    static CircleMonthView()
    {
        return;
    }

    public CircleMonthView(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    protected void h()
    {
        this.E = ((Math.min(this.q, this.p) / 5) * 2);
        return;
    }

    protected void s(int p1, int p2)
    {
        return;
    }

    protected void w(android.graphics.Canvas p2, com.haibin.calendarview.c p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "calendar");
        p2.drawCircle(((float) (p4 + (this.q / 2))), ((float) (p5 + (this.p / 2))), ((float) this.E), this.h);
        return;
    }

    protected boolean x(android.graphics.Canvas p1, com.haibin.calendarview.c p2, int p3, int p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "calendar");
        p1.drawCircle(((float) (p3 + (this.q / 2))), ((float) (p4 + (this.p / 2))), ((float) this.E), this.i);
        return 0;
    }

    protected void y(android.graphics.Canvas p4, com.haibin.calendarview.c p5, int p6, int p7, boolean p8, boolean p9)
    {
        float v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "calendar");
        float v6_2 = (p6 + (this.q / 2));
        android.graphics.Paint v0_14 = (p7 - (this.p / 6));
        if (!p5.F()) {
            v1_2 = String.valueOf(p5.j());
        } else {
            v1_2 = "今";
        }
        android.graphics.Paint v0_5;
        float v6_1 = ((float) v6_2);
        if (!p9) {
            if (!p5.F()) {
                if (!p8) {
                    if (!p5.G()) {
                        v0_5 = this.c;
                    } else {
                        v0_5 = this.b;
                    }
                } else {
                    if (!p5.G()) {
                        v0_5 = this.c;
                    } else {
                        v0_5 = this.j;
                    }
                }
            } else {
                v0_5 = this.l;
            }
        } else {
            v0_5 = this.k;
        }
        p4.drawText(v1_2, v6_1, (this.r + ((float) v0_14)), v0_5);
        android.graphics.Paint v0_8 = p5.o();
        if ((v0_8 != null) && (v0_8.length() != 0)) {
            android.graphics.Paint v5_2;
            android.graphics.Paint v0_10 = p5.o();
            if (!p9) {
                if (!p5.F()) {
                    if (!p8) {
                        if (!p5.G()) {
                            v5_2 = this.f;
                        } else {
                            v5_2 = this.d;
                        }
                    } else {
                        if (!p5.G()) {
                            v5_2 = this.f;
                        } else {
                            v5_2 = this.g;
                        }
                    }
                } else {
                    v5_2 = this.m;
                }
            } else {
                v5_2 = this.e;
            }
            p4.drawText(v0_10, v6_1, (((this.r + ((float) p7)) + ((float) (this.p / 8))) - ((float) 10)), v5_2);
        }
        return;
    }
}
