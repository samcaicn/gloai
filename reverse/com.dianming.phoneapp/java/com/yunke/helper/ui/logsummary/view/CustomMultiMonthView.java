package com.yunke.helper.ui.logsummary.view;
public final class CustomMultiMonthView extends com.haibin.calendarview.MultiMonthView {
    public static final int F = 8;
    private int E;

    static CustomMultiMonthView()
    {
        return;
    }

    public CustomMultiMonthView(android.content.Context p2)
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

    protected void B(android.graphics.Canvas p6, com.haibin.calendarview.c p7, int p8, int p9, boolean p10, boolean p11)
    {
        float v3_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "calendar");
        float v8_2 = (p8 + (this.q / 2));
        android.graphics.Paint v0_14 = (p9 - (this.p / 6));
        boolean v1 = this.d(p7);
        boolean v2 = this.f(p7);
        if (!p7.F()) {
            v3_2 = String.valueOf(p7.j());
        } else {
            v3_2 = "今";
        }
        android.graphics.Paint v0_5;
        float v8_1 = ((float) v8_2);
        if (!p11) {
            if (!p7.F()) {
                if (!p10) {
                    if ((!p7.G()) || ((!v1) || (v2))) {
                        v0_5 = this.c;
                    } else {
                        v0_5 = this.b;
                    }
                } else {
                    if ((!p7.G()) || ((!v1) || (v2))) {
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
        p6.drawText(v3_2, v8_1, (this.r + ((float) v0_14)), v0_5);
        android.graphics.Paint v0_8 = p7.o();
        if ((v0_8 != null) && (v0_8.length() != 0)) {
            android.graphics.Paint v7_2;
            android.graphics.Paint v0_11 = p7.o();
            if (!p11) {
                if (!p7.F()) {
                    if (!p10) {
                        if ((!p7.G()) || ((!v1) || (v2))) {
                            v7_2 = this.f;
                        } else {
                            v7_2 = this.d;
                        }
                    } else {
                        if ((!p7.G()) || ((!v1) || (v2))) {
                            v7_2 = this.f;
                        } else {
                            v7_2 = this.g;
                        }
                    }
                } else {
                    v7_2 = this.m;
                }
            } else {
                v7_2 = this.e;
            }
            p6.drawText(v0_11, v8_1, (((this.r + ((float) p9)) + ((float) (this.p / 8))) - ((float) 10)), v7_2);
        }
        return;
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
