package com.yunke.helper.ui.logsummary.view;
public final class CustomMultiWeekView extends com.haibin.calendarview.MultiWeekView {
    public static final int z = 8;
    private int y;

    static CustomMultiWeekView()
    {
        return;
    }

    public CustomMultiWeekView(android.content.Context p2)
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

    protected void B(android.graphics.Canvas p6, com.haibin.calendarview.c p7, int p8, boolean p9, boolean p10)
    {
        float v3_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "canvas");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "calendar");
        float v8_2 = (p8 + (this.q / 2));
        android.graphics.Paint v0_14 = ((- this.p) / 6);
        boolean v1 = this.d(p7);
        boolean v2 = this.f(p7);
        if (!p7.F()) {
            v3_2 = String.valueOf(p7.j());
        } else {
            v3_2 = "今";
        }
        android.graphics.Paint v0_5;
        float v8_1 = ((float) v8_2);
        if (!p10) {
            if (!p7.F()) {
                if (!p9) {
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
            if (!p10) {
                if (!p7.F()) {
                    if (!p9) {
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
            p6.drawText(v0_11, v8_1, ((this.r + ((float) (this.p / 8))) - ((float) 10)), v7_2);
        }
        return;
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
