package com.yunke.lib_call.earphone;
public final class BatteryIconView extends android.view.View {
    public final float a;
    public final float b;
    public final android.graphics.Paint c;
    public final android.graphics.Paint d;
    public final android.graphics.RectF e;
    public int f;

    public BatteryIconView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public BatteryIconView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public BatteryIconView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        p2.getClass();
        super(p2, p3, p4);
        int v2_9 = super.getResources().getDisplayMetrics().density;
        super.a = v2_9;
        int v2_10 = (v2_9 * 1067030938);
        super.b = v2_10;
        android.graphics.Paint$Style v3_2 = new android.graphics.Paint(1);
        v3_2.setStyle(android.graphics.Paint$Style.STROKE);
        v3_2.setStrokeWidth(v2_10);
        v3_2.setColor(-6381922);
        super.c = v3_2;
        int v2_3 = new android.graphics.Paint(1);
        v2_3.setStyle(android.graphics.Paint$Style.FILL);
        super.d = v2_3;
        super.e = new android.graphics.RectF();
        super.f = -1;
        return;
    }

    public synthetic BatteryIconView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public final int getLevel()
    {
        return this.f;
    }

    public final void onDraw(android.graphics.Canvas p15)
    {
        p15.getClass();
        int v0_1 = ((float) this.getWidth());
        float v1_8 = ((float) this.getHeight());
        int v2_6 = (1034147594 * v0_1);
        float v3_1 = this.b;
        float v5_0 = (v3_1 / 1073741824);
        float v6_1 = (1045220557 * v1_8);
        float v7 = (v0_1 - v2_6);
        float v8_0 = (v7 - v5_0);
        float v9_0 = (v1_8 - v5_0);
        android.graphics.RectF v10 = this.e;
        v10.set(v5_0, v5_0, v8_0, v9_0);
        p15.drawRoundRect(v10, v6_1, v6_1, this.c);
        android.graphics.Paint v12 = this.d;
        v12.setColor(-6381922);
        v10.set(v7, (1050253722 * v1_8), v0_1, (v1_8 * 1060320051));
        p15.drawRoundRect(v10, (v2_6 / 1073741824), (v2_6 / 1073741824), v12);
        int v0_2 = this.f;
        if ((v0_2 >= 0) && (v0_2 < 101)) {
            float v3_0 = (v3_1 * 1070386381);
            float v5_1 = (v5_0 + v3_0);
            float v1_5 = ((((float) v0_2) / 1120403456) * ((v8_0 - v3_0) - v5_1));
            if (v1_5 > 0) {
                int v0_3;
                if (v0_2 > 20) {
                    v0_3 = -13318311;
                } else {
                    v0_3 = -2937041;
                }
                v12.setColor(v0_3);
                v10.set(v5_1, v5_1, (v1_5 + v5_1), (v9_0 - v3_0));
                p15.drawRoundRect(v10, kotlin.ranges.RangesKt.coerceAtLeast((v6_1 - v3_0), (this.a * 1056964608)), kotlin.ranges.RangesKt.coerceAtLeast((v6_1 - v3_0), (this.a * 1056964608)), v12);
            } else {
                return;
            }
        }
        return;
    }

    public final void setLevel(int p2)
    {
        if (this.f != p2) {
            this.f = p2;
            this.invalidate();
            return;
        } else {
            return;
        }
    }
}
