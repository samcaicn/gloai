package com.yunke.helper.ui.materialHome.view.progress;
public class DefaultMonthView extends com.haibin.calendarview.MonthView {
    private static final java.time.format.DateTimeFormatter I;
    private android.graphics.Paint E;
    private android.graphics.Paint F;
    private float G;
    private int H;

    static DefaultMonthView()
    {
        com.yunke.helper.ui.materialHome.view.progress.DefaultMonthView.I = java.time.format.DateTimeFormatter.ofPattern("yyyy-M-d");
        return;
    }

    public DefaultMonthView(android.content.Context p3)
    {
        super(p3);
        super.E = new android.graphics.Paint();
        super.F = new android.graphics.Paint();
        super.E.setTextSize(((float) com.yunke.helper.ui.materialHome.view.progress.DefaultMonthView.z(p3, 1090519040)));
        super.E.setColor(android.graphics.Color.parseColor("#FF1677FF"));
        super.E.setAntiAlias(1);
        super.E.setFakeBoldText(1);
        super.F.setAntiAlias(1);
        super.F.setStyle(android.graphics.Paint$Style.FILL);
        super.F.setTextAlign(android.graphics.Paint$Align.CENTER);
        super.F.setFakeBoldText(0);
        super.G = ((float) com.yunke.helper.ui.materialHome.view.progress.DefaultMonthView.z(super.getContext(), 1069547520));
        super.H = com.yunke.helper.ui.materialHome.view.progress.DefaultMonthView.z(super.getContext(), 1082130432);
        super.F.getFontMetrics();
        return;
    }

    private float A(String p2)
    {
        return this.E.measureText(p2);
    }

    private static int z(android.content.Context p0, float p1)
    {
        return ((int) ((p1 * p0.getResources().getDisplayMetrics().density) + 1056964608));
    }

    protected void w(android.graphics.Canvas p3, com.haibin.calendarview.c p4, int p5, int p6)
    {
        float v4_5;
        float v4_4 = com.yunke.common.utils.e.x(String.format("%d-%d-%d", new Object[] {Integer.valueOf(p4.C()), Integer.valueOf(p4.t()), Integer.valueOf(p4.j())})));
        float v0_2 = this.F;
        int v1_0 = this.getResources();
        if (v4_4 == 0) {
            v4_5 = 2131100601;
        } else {
            v4_5 = 2131100620;
        }
        v0_2.setColor(v1_0.getColor(v4_5));
        float v4_8 = this.H;
        float v0_4 = this.G;
        p3.drawCircle(((((float) ((p5 + this.q) - v4_8)) - (v0_4 / 1073741824)) - 1106247680), ((((float) (p6 + v4_8)) + v0_4) + 1092616192), v0_4, this.F);
        return;
    }

    protected boolean x(android.graphics.Canvas p7, com.haibin.calendarview.c p8, int p9, int p10, boolean p11)
    {
        this.i.setStyle(android.graphics.Paint$Style.FILL);
        this.i.setColor(-1);
        int v8_2 = this.H;
        p7.drawRect(((float) (p9 + v8_2)), ((float) (p10 + v8_2)), ((float) ((p9 + this.q) - v8_2)), ((float) ((p10 + this.p) - v8_2)), this.i);
        return 1;
    }

    protected void y(android.graphics.Canvas p7, com.haibin.calendarview.c p8, int p9, int p10, boolean p11, boolean p12)
    {
        String v11_9 = ((this.q / 2) + p9);
        android.graphics.Canvas v0_5 = (p10 - (this.p / 6));
        float v1_1 = this.d(p8);
        float v3_1 = "今";
        if (p12 == null) {
            if (!p8.F()) {
                v3_1 = String.valueOf(p8.j());
            }
            android.graphics.Paint v12_7;
            float v9_5 = ((float) v11_9);
            if (!p8.F()) {
                if ((!p8.G()) || (v1_1 == 0)) {
                    v12_7 = this.c;
                } else {
                    v12_7 = this.b;
                }
            } else {
                v12_7 = this.l;
            }
            android.graphics.Paint v8_4;
            p7.drawText(v3_1, v9_5, (this.r + ((float) v0_5)), v12_7);
            String v11_11 = p8.o();
            if ((!p8.F()) || (v1_1 == 0)) {
                if (!p8.G()) {
                    v8_4 = this.f;
                } else {
                    v8_4 = this.d;
                }
            } else {
                v8_4 = this.m;
            }
            p7.drawText(v11_11, v9_5, (((this.r + ((float) p10)) + ((float) (this.p / 8))) - 1092616192), v8_4);
            return;
        } else {
            if (!p8.F()) {
                v3_1 = String.valueOf(p8.j());
            }
            String v11_12 = ((float) v11_9);
            p7.drawText(v3_1, v11_12, (this.r + ((float) v0_5)), this.k);
            p7.drawText(p8.o(), v11_12, (((this.r + ((float) p10)) + ((float) (this.p / 8))) - 1092616192), this.e);
            this.F.setColor(android.graphics.Color.parseColor("#FF1677FF"));
            android.graphics.Paint v5_1 = new android.graphics.Paint();
            v5_1.setColor(this.getResources().getColor(2131100601));
            v5_1.setStrokeWidth(1086324736);
            v5_1.setStyle(android.graphics.Paint$Style.STROKE);
            v5_1.setStrokeCap(android.graphics.Paint$Cap.ROUND);
            android.graphics.Paint v8_12 = this.q;
            String v11_5 = this.r;
            android.graphics.Canvas v0_0 = this.p;
            p7.drawLine(((float) (((v8_12 / 2) + p9) - 6)), (((v11_5 + ((float) p10)) + ((float) (v0_0 / 10))) + 1095761920), ((float) ((p9 + (v8_12 / 2)) + 6)), (((v11_5 + ((float) p10)) + ((float) (v0_0 / 10))) + 1095761920), v5_1);
            return;
        }
    }
}
