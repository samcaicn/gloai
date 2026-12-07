package com.yunke.lib_call.window;
public final class MicLevelBarsView extends android.view.View {
    private final float barCornerDp;
    private final float barGapDp;
    private final float barWidthDp;
    private final int boostedHigh;
    private final int boostedLow;
    private final int boostedMid;
    private final int dimColor;
    private volatile float level;
    private final int normalHigh;
    private final int normalLow;
    private final int normalMid;
    private final android.graphics.Paint paint;
    private volatile com.yunke.lib_call.window.MicLevelBarsView$Palette palette;
    private final android.graphics.RectF rect;
    private final int reducedHigh;
    private final int reducedLow;
    private final int reducedMid;

    public MicLevelBarsView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public MicLevelBarsView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public MicLevelBarsView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2, p3);
        super.barWidthDp = 1077936128;
        super.barGapDp = 1073741824;
        super.barCornerDp = 1069547520;
        super.dimColor = android.graphics.Color.parseColor("#1F6C7B92");
        super.normalLow = android.graphics.Color.parseColor("#22C55E");
        super.normalMid = android.graphics.Color.parseColor("#F59E0B");
        super.normalHigh = android.graphics.Color.parseColor("#EF4444");
        super.boostedLow = android.graphics.Color.parseColor("#22D3EE");
        super.boostedMid = android.graphics.Color.parseColor("#3B82F6");
        super.boostedHigh = android.graphics.Color.parseColor("#8B5CF6");
        super.reducedLow = android.graphics.Color.parseColor("#FBBF24");
        super.reducedMid = android.graphics.Color.parseColor("#FB923C");
        super.reducedHigh = android.graphics.Color.parseColor("#EA580C");
        com.yunke.lib_call.window.MicLevelBarsView$Palette v1_23 = new android.graphics.Paint(1);
        v1_23.setStyle(android.graphics.Paint$Style.FILL);
        super.paint = v1_23;
        super.rect = new android.graphics.RectF();
        super.palette = com.yunke.lib_call.window.MicLevelBarsView$Palette.NORMAL;
        return;
    }

    public synthetic MicLevelBarsView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public void onDraw(android.graphics.Canvas p17)
    {
        com.yunke.lib_call.window.MicLevelBarsView v0 = this;
        p17.getClass();
        float v1_2 = ((float) this.getWidth());
        float v2_1 = ((float) this.getHeight());
        if ((v1_2 > 0) && (v2_1 > 0)) {
            kotlin.Triple v9_0;
            float v4_2 = (this.barWidthDp * this.getResources().getDisplayMetrics().density);
            int v5_4 = (this.barGapDp * this.getResources().getDisplayMetrics().density);
            float v6_4 = (this.barCornerDp * this.getResources().getDisplayMetrics().density);
            float v8 = (v4_2 + v5_4);
            int v7_6 = Math.max(1, ((int) ((v1_2 + v5_4) / v8)));
            float v10 = ((float) v7_6);
            float v1_0 = ((v1_2 - ((((float) (v7_6 - 1)) * v5_4) + (v10 * v4_2))) / 1073741824);
            kotlin.Triple v11_7 = 0;
            int v5_10 = kotlin.ranges.RangesKt.coerceIn(((int) ((float) Math.ceil(((double) (this.level * v10))))), 0, v7_6);
            Integer v12_9 = com.yunke.lib_call.window.MicLevelBarsView$WhenMappings.$EnumSwitchMapping$0[this.palette.ordinal()];
            if (v12_9 == 1) {
                v9_0 = new kotlin.Triple(Integer.valueOf(this.normalLow), Integer.valueOf(this.normalMid), Integer.valueOf(this.normalHigh));
            } else {
                if (v12_9 == 2) {
                    v9_0 = new kotlin.Triple(Integer.valueOf(this.boostedLow), Integer.valueOf(this.boostedMid), Integer.valueOf(this.boostedHigh));
                } else {
                    if (v12_9 != 3) {
                        wq1.q();
                        return;
                    } else {
                        v9_0 = new kotlin.Triple(Integer.valueOf(this.reducedLow), Integer.valueOf(this.reducedMid), Integer.valueOf(this.reducedHigh));
                    }
                }
            }
            Integer v12_2 = ((Number) v9_0.component1()).intValue();
            Integer v13_3 = ((Number) v9_0.component2()).intValue();
            kotlin.Triple v9_3 = ((Number) v9_0.component3()).intValue();
            while (v11_7 < v7_6) {
                kotlin.Triple v11_0;
                int v14_2 = (v11_7 + 1);
                android.graphics.Canvas v15_1 = (((float) v14_2) / v10);
                if (v11_7 >= v5_10) {
                    v11_0 = this.dimColor;
                } else {
                    if (v15_1 > 1058642330) {
                        if (v15_1 > 1062836634) {
                            v11_0 = v9_3;
                        } else {
                            v11_0 = v13_3;
                        }
                    } else {
                        v11_0 = v12_2;
                    }
                }
                this.paint.setColor(v11_0);
                this.rect.set(v1_0, 0, (v1_0 + v4_2), v2_1);
                p17.drawRoundRect(v0.rect, v6_4, v6_4, v0.paint);
                v1_0 += v8;
                v11_7 = v14_2;
            }
        }
        return;
    }

    public final void setGain(float p2)
    {
        com.yunke.lib_call.window.MicLevelBarsView$Palette v2_1;
        if (!Float.isNaN(p2)) {
            if (p2 <= 1065437102) {
                if (p2 >= 1065185444) {
                    v2_1 = com.yunke.lib_call.window.MicLevelBarsView$Palette.NORMAL;
                } else {
                    v2_1 = com.yunke.lib_call.window.MicLevelBarsView$Palette.REDUCED;
                }
            } else {
                v2_1 = com.yunke.lib_call.window.MicLevelBarsView$Palette.BOOSTED;
            }
        } else {
            v2_1 = com.yunke.lib_call.window.MicLevelBarsView$Palette.NORMAL;
        }
        if (v2_1 != this.palette) {
            this.palette = v2_1;
            this.invalidate();
            return;
        } else {
            return;
        }
    }

    public final void setLevel(float p3)
    {
        if ((!Float.isNaN(p3)) && (p3 >= 0)) {
            if (p3 > 1065353216) {
                p3 = 1065353216;
            }
        } else {
            p3 = 0;
        }
        if (p3 != this.level) {
            this.level = p3;
            this.invalidate();
            return;
        } else {
            return;
        }
    }
}
