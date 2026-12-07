package com.yunke.helper.ui.materialHome.view.progress;
public class DefaultWeekView extends com.haibin.calendarview.WeekView {
    private float A;
    private int B;
    private android.graphics.Paint y;
    private android.graphics.Paint z;

    public DefaultWeekView(android.content.Context p3)
    {
        super(p3);
        super.y = new android.graphics.Paint();
        super.z = new android.graphics.Paint();
        super.y.setTextSize(((float) com.yunke.helper.ui.materialHome.view.progress.DefaultWeekView.z(p3, 1090519040)));
        super.y.setColor(-1);
        super.y.setAntiAlias(1);
        super.y.setFakeBoldText(1);
        super.z.setAntiAlias(1);
        super.z.setStyle(android.graphics.Paint$Style.FILL);
        super.z.setTextAlign(android.graphics.Paint$Align.CENTER);
        super.z.setColor(android.graphics.Color.parseColor("#FF1677FF"));
        super.z.setFakeBoldText(0);
        super.A = ((float) com.yunke.helper.ui.materialHome.view.progress.DefaultWeekView.z(super.getContext(), 1069547520));
        super.B = com.yunke.helper.ui.materialHome.view.progress.DefaultWeekView.z(super.getContext(), 1082130432);
        super.z.getFontMetrics();
        return;
    }

    private float A(String p2)
    {
        return this.y.measureText(p2);
    }

    private static int z(android.content.Context p0, float p1)
    {
        return ((int) ((p1 * p0.getResources().getDisplayMetrics().density) + 1056964608));
    }

    protected void w(android.graphics.Canvas p3, com.haibin.calendarview.c p4, int p5)
    {
        float v4_5;
        float v4_4 = com.yunke.common.utils.e.x(String.format("%d-%d-%d", new Object[] {Integer.valueOf(p4.C()), Integer.valueOf(p4.t()), Integer.valueOf(p4.j())})));
        float v0_2 = this.z;
        android.graphics.Paint v1_0 = this.getResources();
        if (v4_4 == 0) {
            v4_5 = 2131100601;
        } else {
            v4_5 = 2131100620;
        }
        v0_2.setColor(v1_0.getColor(v4_5));
        float v4_8 = this.B;
        float v0_4 = this.A;
        p3.drawCircle(((((float) ((p5 + this.q) - v4_8)) - (v0_4 / 1073741824)) - 1106247680), ((((float) v4_8) + v0_4) + 1092616192), v0_4, this.z);
        return;
    }

    protected boolean x(android.graphics.Canvas p7, com.haibin.calendarview.c p8, int p9, boolean p10)
    {
        this.i.setStyle(android.graphics.Paint$Style.FILL);
        this.i.setColor(-1);
        int v8_2 = this.B;
        p7.drawRect(((float) (p9 + v8_2)), ((float) v8_2), ((float) ((p9 + this.q) - v8_2)), ((float) (this.p - v8_2)), this.i);
        return 1;
    }

    protected void y(android.graphics.Canvas p7, com.haibin.calendarview.c p8, int p9, boolean p10, boolean p11)
    {
        String v10_4 = ((this.q / 2) + p9);
        boolean v0_11 = ((- this.p) / 6);
        float v1_0 = this.d(p8);
        float v3_1 = "今";
        if (p11 == null) {
            if (!p8.F()) {
                v3_1 = String.valueOf(p8.j());
            }
            android.graphics.Paint v11_6;
            float v9_5 = ((float) v10_4);
            if ((!p8.F()) || (v1_0 == 0)) {
                if ((!p8.G()) || (v1_0 == 0)) {
                    v11_6 = this.c;
                } else {
                    v11_6 = this.b;
                }
            } else {
                v11_6 = this.l;
            }
            android.graphics.Paint v8_4;
            p7.drawText(v3_1, v9_5, (this.r + ((float) v0_11)), v11_6);
            String v10_6 = p8.o();
            if ((!p8.F()) || (v1_0 == 0)) {
                if (!p8.G()) {
                    v8_4 = this.f;
                } else {
                    v8_4 = this.d;
                }
            } else {
                v8_4 = this.m;
            }
            p7.drawText(v10_6, v9_5, ((this.r + ((float) (this.p / 8))) - 1092616192), v8_4);
            return;
        } else {
            if (!p8.F()) {
                v3_1 = String.valueOf(p8.j());
            }
            String v10_7 = ((float) v10_4);
            p7.drawText(v3_1, v10_7, (this.r + ((float) v0_11)), this.k);
            p7.drawText(p8.o(), v10_7, ((this.r + ((float) (this.p / 8))) - 1092616192), this.e);
            this.z.setColor(android.graphics.Color.parseColor("#FF1677FF"));
            android.graphics.Paint v5_1 = new android.graphics.Paint();
            v5_1.setColor(android.graphics.Color.parseColor("#1677FF"));
            v5_1.setStrokeWidth(1086324736);
            v5_1.setStyle(android.graphics.Paint$Style.STROKE);
            v5_1.setStrokeCap(android.graphics.Paint$Cap.ROUND);
            android.graphics.Paint v8_12 = this.q;
            String v10_13 = this.r;
            android.graphics.Paint v11_1 = this.p;
            p7.drawLine(((float) (((v8_12 / 2) + p9) - 6)), ((((float) (v11_1 / 10)) + v10_13) + 1095761920), ((float) ((p9 + (v8_12 / 2)) + 6)), ((v10_13 + ((float) (v11_1 / 10))) + 1095761920), v5_1);
            return;
        }
    }
}
