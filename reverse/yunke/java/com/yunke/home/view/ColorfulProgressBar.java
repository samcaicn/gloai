package com.yunke.home.view;
public class ColorfulProgressBar extends android.view.View {
    public android.graphics.Paint a;
    public String b;
    public int c;
    public float d;
    public int e;
    public int f;
    public int g;

    public ColorfulProgressBar(android.content.Context p1)
    {
        super(p1);
        super.b = "抖音";
        super.c = 80;
        super.d = 1093664768;
        super.e = -1;
        super.f = 0;
        super.g = 0;
        super.a();
        return;
    }

    public ColorfulProgressBar(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.b = "抖音";
        super.c = 80;
        super.d = 1093664768;
        super.e = -1;
        super.f = 0;
        super.g = 0;
        super.a();
        return;
    }

    private String getText()
    {
        StringBuilder v0_0 = this.c;
        if (v0_0 != null) {
            if (v0_0 >= 100) {
                return this.b;
            } else {
                StringBuilder v0_4 = new StringBuilder();
                v0_4.append(this.b);
                v0_4.append(" ");
                v0_4.append(this.c);
                v0_4.append("%");
                return v0_4.toString();
            }
        } else {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append(this.b);
            v0_2.append(" 计算中...");
            return v0_2.toString();
        }
    }

    public final void a()
    {
        this.d = ((float) a3.b.a(this.getContext(), 11));
        int v0_10 = new android.graphics.Paint();
        this.a = v0_10;
        v0_10.setColor(-1);
        this.a.setTextSize(this.d);
        this.a.setAntiAlias(1);
        this.f = a3.b.a(this.getContext(), 1);
        this.g = a3.b.a(this.getContext(), 7);
        return;
    }

    public void onDraw(android.graphics.Canvas p7)
    {
        super.onDraw(p7);
        if (this.c >= 100) {
            this.a.setColor(this.e);
            p7.drawText(this.b, 0, this.a.getTextSize(), this.a);
            return;
        } else {
            int v0_9;
            int v0_1 = this.getWidth();
            float v1_1 = this.getText();
            int v3_0 = this.c;
            if (v3_0 >= 40) {
                int v0_5;
                int v3_2;
                if (v3_0 >= 70) {
                    v0_5 = ((int) (((float) (v0_1 * v3_0)) / 1120403456));
                    v3_2 = (this.f * 2);
                } else {
                    v0_5 = ((int) (((float) (v0_1 * v3_0)) / 1120403456));
                    v3_2 = this.f;
                }
                v0_9 = (v0_5 + v3_2);
            } else {
                v0_9 = (((int) (((float) (v0_1 * v3_0)) / 1120403456)) - (this.f * 2));
            }
            this.a.setColor(android.graphics.Color.parseColor("#999999"));
            p7.drawText(v1_1, 0, this.a.getTextSize(), this.a);
            if (v0_9 > 0) {
                p7.save();
                p7.clipRect(0, 0, v0_9, this.getHeight());
                this.a.setColor(this.e);
                p7.drawText(v1_1, 0, this.a.getTextSize(), this.a);
                p7.restore();
            }
            return;
        }
    }

    public void onMeasure(int p8, int p9)
    {
        int v0_1 = new android.graphics.Rect();
        int v1_2 = this.getText();
        this.a.getTextBounds(v1_2, 0, v1_2.length(), v0_1);
        int v1_0 = (v0_1.right - v0_1.left);
        int v2_2 = (v0_1.bottom - v0_1.top);
        int v0_3 = android.view.View$MeasureSpec.getMode(p8);
        int v8_1 = android.view.View$MeasureSpec.getSize(p8);
        int v3_0 = android.view.View$MeasureSpec.getMode(p9);
        int v9_1 = android.view.View$MeasureSpec.getSize(p9);
        if (v0_3 != 1073741824) {
            int v1_3 = ((v1_0 + this.getPaddingLeft()) + this.getPaddingRight());
            if (v0_3 != -2147483648) {
                v8_1 = v1_3;
            } else {
                v8_1 = Math.min(v1_3, v8_1);
            }
        }
        if (v3_0 != 1073741824) {
            int v2_5 = ((v2_2 + this.getPaddingTop()) + this.getPaddingBottom());
            if (v3_0 != -2147483648) {
                v9_1 = v2_5;
            } else {
                v9_1 = Math.min(v2_5, v9_1);
            }
        }
        this.setMeasuredDimension(v8_1, v9_1);
        return;
    }

    public void setProgress(int p1)
    {
        this.c = p1;
        this.invalidate();
        return;
    }

    public void setText(String p1)
    {
        this.b = p1;
        this.invalidate();
        return;
    }

    public void setTextColor(int p1)
    {
        this.e = p1;
        this.invalidate();
        return;
    }
}
