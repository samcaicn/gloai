package com.yunke.helper.ui.materialHome.view.progress;
public class ProgressWeekView extends com.haibin.calendarview.WeekView {
    private int A;
    private android.graphics.Paint y;
    private android.graphics.Paint z;

    public ProgressWeekView(android.content.Context p6)
    {
        super(p6);
        super.y = new android.graphics.Paint();
        super.z = new android.graphics.Paint();
        super.y.setAntiAlias(1);
        android.graphics.Paint$Style v2 = android.graphics.Paint$Style.STROKE;
        super.y.setStyle(v2);
        super.y.setStrokeWidth(((float) com.yunke.helper.ui.materialHome.view.progress.ProgressWeekView.z(p6, 1074580685)));
        super.y.setColor(-1141552640);
        super.z.setAntiAlias(1);
        super.z.setStyle(v2);
        super.z.setStrokeWidth(((float) com.yunke.helper.ui.materialHome.view.progress.ProgressWeekView.z(p6, 1074580685)));
        super.z.setColor(-1865429041);
        return;
    }

    private static int A(int p4)
    {
        return ((int) (((double) p4) * 4615288898129284301));
    }

    private static int z(android.content.Context p0, float p1)
    {
        return ((int) ((p1 * p0.getResources().getDisplayMetrics().density) + 1056964608));
    }

    protected void h()
    {
        this.A = ((Math.min(this.q, this.p) / 9) * 4);
        return;
    }

    protected void w(android.graphics.Canvas p17, com.haibin.calendarview.c p18, int p19)
    {
        int v1_2 = (p19 + (this.q / 2));
        float v2_3 = (this.p / 2);
        int v3_0 = com.yunke.helper.ui.materialHome.view.progress.ProgressWeekView.A(Integer.parseInt(p18.u()));
        int v4_0 = this.A;
        p17.drawArc(new android.graphics.RectF(((float) (v1_2 - v4_0)), ((float) (v2_3 - v4_0)), ((float) (v1_2 + v4_0)), ((float) (v4_0 + v2_3))), -1028390912, ((float) v3_0), 0, this.y);
        int v4_4 = this.A;
        p17.drawArc(new android.graphics.RectF(((float) (v1_2 - v4_4)), ((float) (v2_3 - v4_4)), ((float) (v1_2 + v4_4)), ((float) (v2_3 + v4_4))), ((float) (v3_0 - 90)), ((float) (360 - v3_0)), 0, this.z);
        return;
    }

    protected boolean x(android.graphics.Canvas p2, com.haibin.calendarview.c p3, int p4, boolean p5)
    {
        p2.drawCircle(((float) (p4 + (this.q / 2))), ((float) (this.p / 2)), ((float) this.A), this.i);
        return 0;
    }

    protected void y(android.graphics.Canvas p4, com.haibin.calendarview.c p5, int p6, boolean p7, boolean p8)
    {
        float v6_2 = (p6 + (this.q / 2));
        boolean v0_6 = p5.j();
        int v1_2 = ((- this.p) / 7);
        String v2 = "今";
        if (p8 == null) {
            if (p7 == null) {
                if (!p5.F()) {
                    v2 = String.valueOf(v0_6);
                }
                android.graphics.Paint v8_4;
                float v6_1 = ((float) v6_2);
                if (!p5.F()) {
                    if (!p5.G()) {
                        v8_4 = this.c;
                    } else {
                        v8_4 = this.b;
                    }
                } else {
                    v8_4 = this.l;
                }
                android.graphics.Paint v5_2;
                p4.drawText(v2, v6_1, (this.r + ((float) v1_2)), v8_4);
                String v7_4 = p5.o();
                if (!p5.F()) {
                    if (!p5.G()) {
                        v5_2 = this.f;
                    } else {
                        v5_2 = this.d;
                    }
                } else {
                    v5_2 = this.m;
                }
                p4.drawText(v7_4, v6_1, (this.r + ((float) (this.p / 10))), v5_2);
                return;
            } else {
                if (!p5.F()) {
                    v2 = String.valueOf(v0_6);
                }
                android.graphics.Paint v8_9;
                float v6_3 = ((float) v6_2);
                if (!p5.G()) {
                    v8_9 = this.c;
                } else {
                    v8_9 = this.j;
                }
                p4.drawText(v2, v6_3, (this.r + ((float) v1_2)), v8_9);
                p4.drawText(p5.o(), v6_3, (this.r + ((float) (this.p / 10))), this.g);
                return;
            }
        } else {
            if (!p5.F()) {
                v2 = String.valueOf(v0_6);
            }
            float v6_4 = ((float) v6_2);
            p4.drawText(v2, v6_4, (this.r + ((float) v1_2)), this.k);
            p4.drawText(p5.o(), v6_4, (this.r + ((float) (this.p / 10))), this.e);
            return;
        }
    }
}
