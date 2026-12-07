package com.yunke.yunxiaozhi.widget;
public class EdgeSwipeIndicatorView extends android.view.View {
    public static final int MODE_BACK = 0;
    public static final int MODE_DRAWER = 1;
    private float anchorY;
    private final android.graphics.Paint bgPaint;
    private final android.graphics.Path bgPath;
    private final android.graphics.Paint iconPaint;
    private final android.graphics.Path iconPath;
    private int mode;
    private final android.graphics.RectF pillRect;
    private float progress;
    private boolean ready;

    public EdgeSwipeIndicatorView(android.content.Context p2)
    {
        super(p2);
        super.bgPaint = new android.graphics.Paint(1);
        super.iconPaint = new android.graphics.Paint(1);
        super.bgPath = new android.graphics.Path();
        super.iconPath = new android.graphics.Path();
        super.pillRect = new android.graphics.RectF();
        super.progress = 0;
        super.anchorY = -1082130432;
        super.ready = 0;
        super.mode = 0;
        super.init();
        return;
    }

    public EdgeSwipeIndicatorView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.bgPaint = new android.graphics.Paint(1);
        super.iconPaint = new android.graphics.Paint(1);
        super.bgPath = new android.graphics.Path();
        super.iconPath = new android.graphics.Path();
        super.pillRect = new android.graphics.RectF();
        super.progress = 0;
        super.anchorY = -1082130432;
        super.ready = 0;
        super.mode = 0;
        super.init();
        return;
    }

    public EdgeSwipeIndicatorView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.bgPaint = new android.graphics.Paint(1);
        super.iconPaint = new android.graphics.Paint(1);
        super.bgPath = new android.graphics.Path();
        super.iconPath = new android.graphics.Path();
        super.pillRect = new android.graphics.RectF();
        super.progress = 0;
        super.anchorY = -1082130432;
        super.ready = 0;
        super.mode = 0;
        super.init();
        return;
    }

    private void init()
    {
        this.bgPaint.setStyle(android.graphics.Paint$Style.FILL);
        this.iconPaint.setStyle(android.graphics.Paint$Style.STROKE);
        this.iconPaint.setStrokeCap(android.graphics.Paint$Cap.ROUND);
        this.iconPaint.setStrokeJoin(android.graphics.Paint$Join.ROUND);
        this.setVisibility(8);
        return;
    }

    public void hide()
    {
        this.progress = 0;
        this.ready = 0;
        if (this.getVisibility() != 8) {
            this.setVisibility(8);
        }
        return;
    }

    protected void onDraw(android.graphics.Canvas p13)
    {
        super.onDraw(p13);
        if ((this.progress > 1008981770) && ((this.getWidth() != 0) && (this.getHeight() != 0))) {
            android.graphics.Path v0_5 = this.getResources().getDisplayMetrics().density;
            android.graphics.Paint v1_10 = Math.max((1092616192 * v0_5), ((1107820544 * v0_5) * ((this.progress * 1059481190) + 1051931443)));
            android.graphics.Path v2_14 = (1119879168 * v0_5);
            float v3_5 = this.anchorY;
            if (v3_5 <= 0) {
                v3_5 = (((float) this.getHeight()) * 1056964608);
            }
            float v7_7 = (v2_14 * 1058642330);
            float v8_4 = (((float) this.getHeight()) - v7_7);
            if (v8_4 > v7_7) {
                v3_5 = Math.max(v7_7, Math.min(v8_4, v3_5));
            }
            float v7_9;
            if (!this.ready) {
                v7_9 = -1205847972;
            } else {
                v7_9 = -434275329;
            }
            float v8_7;
            this.bgPaint.setColor(v7_9);
            if (!this.ready) {
                v8_7 = 184;
            } else {
                v8_7 = 232;
            }
            this.bgPaint.setAlpha(Math.round((((float) v8_7) * Math.min(1065353216, (this.progress * 1067869798)))));
            android.graphics.Path v2_15 = (v2_14 / 1073741824);
            float v7_12 = (v3_5 - v2_15);
            android.graphics.Path v2_16 = (v2_15 + v3_5);
            float v8_13 = Math.min(v1_10, (1101004800 * v0_5));
            this.pillRect.set((- v8_13), v7_12, v1_10, v2_16);
            this.bgPath.reset();
            this.bgPath.addRoundRect(this.pillRect, v8_13, v8_13, android.graphics.Path$Direction.CW);
            p13.drawPath(this.bgPath, this.bgPaint);
            if (this.progress > 1045220557) {
                this.iconPaint.setColor(-1);
                this.iconPaint.setStrokeWidth((1074580685 * v0_5));
                this.iconPaint.setAlpha(Math.round((Math.min(1065353216, ((this.progress - 1041865114) / 1056964608)) * 1132396544)));
                android.graphics.Paint v1_0 = (v1_10 * 1055622431);
                this.iconPath.reset();
                if (this.mode != 1) {
                    android.graphics.Path v0_2 = (v0_5 * 1083808154);
                    float v5_0 = (1058642330 * v0_2);
                    float v4_0 = (v1_0 + v5_0);
                    this.iconPath.moveTo(v4_0, (v3_5 - v0_2));
                    this.iconPath.lineTo((v1_0 - v5_0), v3_5);
                    this.iconPath.lineTo(v4_0, (v3_5 + v0_2));
                } else {
                    android.graphics.Path v2_9 = (1085276160 * v0_5);
                    android.graphics.Path v0_3 = (v0_5 * 1082549862);
                    float v6_5 = (v1_0 - v2_9);
                    float v7_6 = (v3_5 - v0_3);
                    this.iconPath.moveTo(v6_5, v7_6);
                    float v8_1 = (v1_0 + v2_9);
                    this.iconPath.lineTo(v8_1, v7_6);
                    this.iconPath.moveTo(v6_5, v3_5);
                    this.iconPath.lineTo((v1_0 + (v2_9 * 1059481190)), v3_5);
                    float v3_1 = (v3_5 + v0_3);
                    this.iconPath.moveTo(v6_5, v3_1);
                    this.iconPath.lineTo(v8_1, v3_1);
                }
                p13.drawPath(this.iconPath, this.iconPaint);
            }
        }
        return;
    }

    public void showProgress(float p1, float p2, boolean p3, int p4)
    {
        this.anchorY = p1;
        this.progress = Math.max(0, Math.min(1065353216, p2));
        this.ready = p3;
        this.mode = p4;
        if (this.getVisibility() != 0) {
            this.setVisibility(0);
        }
        this.invalidate();
        return;
    }
}
