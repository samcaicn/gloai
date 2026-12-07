package com.yunke.helper.ui.materialHome.view.progress;
public class ProgressMonthView extends com.haibin.calendarview.MonthView {
    private android.graphics.Paint E;
    private android.graphics.Paint F;
    private int G;

    public ProgressMonthView(android.content.Context p6)
    {
        super(p6);
        super.E = new android.graphics.Paint();
        super.F = new android.graphics.Paint();
        super.E.setAntiAlias(1);
        android.graphics.Paint$Style v2 = android.graphics.Paint$Style.STROKE;
        super.E.setStyle(v2);
        super.E.setStrokeWidth(((float) com.yunke.helper.ui.materialHome.view.progress.ProgressMonthView.z(p6, 1074580685)));
        super.E.setColor(-1141552640);
        super.F.setAntiAlias(1);
        super.F.setStyle(v2);
        super.F.setStrokeWidth(((float) com.yunke.helper.ui.materialHome.view.progress.ProgressMonthView.z(p6, 1074580685)));
        super.F.setColor(-1865429041);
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
        this.G = ((Math.min(this.q, this.p) / 11) * 4);
        return;
    }

    protected void w(android.graphics.Canvas p17, com.haibin.calendarview.c p18, int p19, int p20)
    {
        int v1_2 = (p19 + (this.q / 2));
        float v2_4 = (p20 + (this.p / 2));
        int v3_1 = com.yunke.helper.ui.materialHome.view.progress.ProgressMonthView.A(Integer.parseInt(p18.u()));
        int v4_0 = this.G;
        p17.drawArc(new android.graphics.RectF(((float) (v1_2 - v4_0)), ((float) (v2_4 - v4_0)), ((float) (v1_2 + v4_0)), ((float) (v4_0 + v2_4))), -1028390912, ((float) v3_1), 0, this.E);
        int v4_4 = this.G;
        p17.drawArc(new android.graphics.RectF(((float) (v1_2 - v4_4)), ((float) (v2_4 - v4_4)), ((float) (v1_2 + v4_4)), ((float) (v2_4 + v4_4))), ((float) (v3_1 - 90)), ((float) (360 - v3_1)), 0, this.F);
        return;
    }

    protected boolean x(android.graphics.Canvas p1, com.haibin.calendarview.c p2, int p3, int p4, boolean p5)
    {
        p1.drawCircle(((float) (p3 + (this.q / 2))), ((float) (p4 + (this.p / 2))), ((float) this.G), this.i);
        return 0;
    }

    protected void y(android.graphics.Canvas p4, com.haibin.calendarview.c p5, int p6, int p7, boolean p8, boolean p9)
    {
        float v6_2 = (p6 + (this.q / 2));
        int v0_4 = (p7 - (this.p / 7));
        int v1 = p5.j();
        String v2 = "今";
        if (p9 == null) {
            if (p8 == null) {
                if (!p5.F()) {
                    v2 = String.valueOf(v1);
                }
                android.graphics.Paint v9_4;
                float v6_1 = ((float) v6_2);
                if (!p5.F()) {
                    if (!p5.G()) {
                        v9_4 = this.c;
                    } else {
                        v9_4 = this.b;
                    }
                } else {
                    v9_4 = this.l;
                }
                android.graphics.Paint v5_2;
                p4.drawText(v2, v6_1, (this.r + ((float) v0_4)), v9_4);
                String v8_4 = p5.o();
                if (!p5.F()) {
                    if (!p5.G()) {
                        v5_2 = this.f;
                    } else {
                        v5_2 = this.d;
                    }
                } else {
                    v5_2 = this.m;
                }
                p4.drawText(v8_4, v6_1, ((this.r + ((float) p7)) + ((float) (this.p / 10))), v5_2);
                return;
            } else {
                if (!p5.F()) {
                    v2 = String.valueOf(v1);
                }
                android.graphics.Paint v9_10;
                float v6_3 = ((float) v6_2);
                if (!p5.G()) {
                    v9_10 = this.c;
                } else {
                    v9_10 = this.j;
                }
                p4.drawText(v2, v6_3, (this.r + ((float) v0_4)), v9_10);
                p4.drawText(p5.o(), v6_3, ((this.r + ((float) p7)) + ((float) (this.p / 10))), this.g);
                return;
            }
        } else {
            if (!p5.F()) {
                v2 = String.valueOf(v1);
            }
            float v6_4 = ((float) v6_2);
            p4.drawText(v2, v6_4, (this.r + ((float) v0_4)), this.k);
            p4.drawText(p5.o(), v6_4, ((this.r + ((float) p7)) + ((float) (this.p / 10))), this.e);
            return;
        }
    }
}
