package com.yunke.shenlanvoice.weight;
public class AudioView extends android.view.View {
    private static final int LUMP_COLOR = 0;
    private static final int LUMP_COUNT = 256;
    private static final int WAVE_SAMPLING_INTERVAL = 5;
    private int BAR_SPACE_PX;
    private int BAR_WIDTH_PX;
    private int LUMP_SIZE;
    private int MAX_BAR_HEIGHT_PX;
    private final java.util.List barHeights;
    private android.graphics.Paint baselinePaint;
    private int baselineY;
    private float density;
    private android.graphics.Paint lumpUpPaint;
    private int maxVisibleBars;

    static AudioView()
    {
        com.yunke.shenlanvoice.weight.AudioView.LUMP_COLOR = android.graphics.Color.parseColor("#1A78FF");
        return;
    }

    public AudioView(android.content.Context p1)
    {
        super(p1);
        super.maxVisibleBars = 0;
        super.baselineY = 0;
        super.barHeights = new java.util.ArrayList();
        super.init();
        return;
    }

    public AudioView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.maxVisibleBars = 0;
        super.baselineY = 0;
        super.barHeights = new java.util.ArrayList();
        super.init();
        return;
    }

    public AudioView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.maxVisibleBars = 0;
        super.baselineY = 0;
        super.barHeights = new java.util.ArrayList();
        super.init();
        return;
    }

    private int dp(int p2)
    {
        return ((int) ((((float) p2) * this.density) + 1056964608));
    }

    private void drawLump(android.graphics.Canvas p1, int p2, boolean p3)
    {
        return;
    }

    private void drawWave(android.graphics.Canvas p1, int p2, boolean p3)
    {
        return;
    }

    private void genSamplingPoint(byte[] p1)
    {
        return;
    }

    private void init()
    {
        this.density = this.getResources().getDisplayMetrics().density;
        this.BAR_WIDTH_PX = this.dp(5);
        this.BAR_SPACE_PX = this.dp(5);
        this.MAX_BAR_HEIGHT_PX = this.dp(32);
        this.LUMP_SIZE = (this.BAR_WIDTH_PX + this.BAR_SPACE_PX);
        android.graphics.Paint v0_7 = new android.graphics.Paint();
        this.lumpUpPaint = v0_7;
        v0_7.setAntiAlias(1);
        this.lumpUpPaint.setColor(com.yunke.shenlanvoice.weight.AudioView.LUMP_COLOR);
        this.lumpUpPaint.setStrokeWidth(1077936128);
        this.lumpUpPaint.setStyle(android.graphics.Paint$Style.FILL);
        android.graphics.Paint v0_13 = new android.graphics.Paint();
        this.baselinePaint = v0_13;
        v0_13.setAntiAlias(1);
        this.baselinePaint.setColor(android.graphics.Color.parseColor("#CCE0FF"));
        this.baselinePaint.setStrokeWidth(1077936128);
        return;
    }

    private static byte[] readyData(byte[] p4)
    {
        byte[] v1 = new byte[256];
        if (p4 != null) {
            int v2 = 0;
            while (v2 < Math.min(p4.length, 256)) {
                v1[v2] = ((byte) Math.abs(p4[v2]));
                v2++;
            }
            return v1;
        } else {
            return v1;
        }
    }

    protected void onDraw(android.graphics.Canvas p10)
    {
        super.onDraw(p10);
        p10.drawLine(((float) this.getPaddingLeft()), ((float) this.baselineY), ((float) (this.getWidth() - this.getPaddingRight())), ((float) this.baselineY), this.baselinePaint);
        if (!this.barHeights.isEmpty()) {
            int v0_7 = Math.min(this.barHeights.size(), this.maxVisibleBars);
            float v1_4 = ((this.getWidth() - this.getPaddingLeft()) - this.getPaddingRight());
            int v2_3 = this.getPaddingLeft();
            int v3_2 = 0;
            int vtmp11 = Math.max(0, (v1_4 - (this.LUMP_SIZE * v0_7)));
            while (v3_2 < v0_7) {
                android.graphics.Paint v4_4 = ((this.LUMP_SIZE * v3_2) + (v2_3 + vtmp11));
                p10.drawRoundRect(new android.graphics.RectF(((float) v4_4), ((float) Math.max(this.getPaddingTop(), (this.baselineY - ((Integer) this.barHeights.get(v3_2)).intValue()))), ((float) (this.BAR_WIDTH_PX + v4_4)), ((float) this.baselineY)), (((float) this.BAR_WIDTH_PX) / 1073741824), (((float) this.BAR_WIDTH_PX) / 1073741824), this.lumpUpPaint);
                v3_2++;
            }
        }
        return;
    }

    protected void onSizeChanged(int p2, int p3, int p4, int p5)
    {
        super.onSizeChanged(p2, p3, p4, p5);
        if (this.LUMP_SIZE <= 0) {
            this.LUMP_SIZE = Math.max(1, (this.BAR_WIDTH_PX + this.BAR_SPACE_PX));
        }
        this.maxVisibleBars = Math.max(0, (Math.max(0, ((p2 - this.getPaddingLeft()) - this.getPaddingRight())) / this.LUMP_SIZE));
        this.baselineY = Math.max(0, ((p3 - this.getPaddingBottom()) - 2));
        while (this.barHeights.size() > this.maxVisibleBars) {
            this.barHeights.remove(0);
        }
        return;
    }

    public void setWaveData(byte[] p5)
    {
        if ((p5 == null) || (p5.length <= 0)) {
            java.util.List v5_3 = 0;
        } else {
            int v1_10 = 0;
            int v2_2 = 0;
            while (v1_10 < p5.length) {
                int v3_3 = Math.abs(p5[v1_10]);
                if (v3_3 > v2_2) {
                    v2_2 = v3_3;
                }
                v1_10++;
            }
            java.util.List v5_1 = Math.min(this.MAX_BAR_HEIGHT_PX, Math.max(0, (this.baselineY - this.getPaddingTop())));
            v5_3 = Math.max(0, Math.min(v5_1, ((int) (((float) v5_1) * (((float) v2_2) / 1124073472)))));
        }
        if (this.maxVisibleBars > 0) {
            this.barHeights.add(Integer.valueOf(v5_3));
            if (this.barHeights.size() > this.maxVisibleBars) {
                this.barHeights.remove(0);
            }
            this.invalidate();
            return;
        } else {
            this.invalidate();
            return;
        }
    }
}
