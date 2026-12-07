package com.yunke.helper.citypicker.view;
public class SideIndexBar extends android.view.View {
    private static final String[] o;
    private java.util.List a;
    private float b;
    private int c;
    private int d;
    private int e;
    private int f;
    private android.graphics.Paint g;
    private android.graphics.Paint h;
    private int i;
    private int j;
    private float k;
    private android.widget.TextView l;
    private com.yunke.helper.citypicker.view.SideIndexBar$a m;
    private int n;

    static SideIndexBar()
    {
        String v3 = "B";
        String v5 = "D";
        String v7 = "F";
        String v9 = "H";
        String v11 = "J";
        String v13 = "L";
        String v15 = "N";
        String v17 = "P";
        String v19 = "R";
        String v21 = "T";
        String v23 = "V";
        String v25 = "X";
        com.yunke.helper.citypicker.view.SideIndexBar.o = new String[] {"热门", "#"});
        return;
    }

    public SideIndexBar(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public SideIndexBar(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public SideIndexBar(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.f = -1;
        super.a(p1);
        return;
    }

    private void a(android.content.Context p5)
    {
        int v0_1 = new java.util.ArrayList();
        this.a = v0_1;
        v0_1.addAll(java.util.Arrays.asList(com.yunke.helper.citypicker.view.SideIndexBar.o));
        int v0_10 = new android.util.TypedValue();
        p5.getTheme().resolveAttribute(2130968962, v0_10, 1);
        this.c = p5.getResources().getDimensionPixelSize(v0_10.resourceId);
        p5.getTheme().resolveAttribute(2130968960, v0_10, 1);
        this.d = p5.getResources().getColor(v0_10.resourceId);
        p5.getTheme().resolveAttribute(2130968961, v0_10, 1);
        this.e = p5.getResources().getColor(v0_10.resourceId);
        android.graphics.Paint v5_4 = new android.graphics.Paint(1);
        this.g = v5_4;
        v5_4.setTextSize(((float) this.c));
        this.g.setColor(this.d);
        android.graphics.Paint v5_7 = new android.graphics.Paint(1);
        this.h = v5_7;
        v5_7.setTextSize(((float) this.c));
        this.h.setColor(this.e);
        return;
    }

    public com.yunke.helper.citypicker.view.SideIndexBar b(com.yunke.helper.citypicker.view.SideIndexBar$a p1)
    {
        this.m = p1;
        return this;
    }

    public com.yunke.helper.citypicker.view.SideIndexBar c(android.widget.TextView p1)
    {
        this.l = p1;
        return this;
    }

    protected void onDraw(android.graphics.Canvas p9)
    {
        super.onDraw(p9);
        int v0 = 0;
        while (v0 < this.a.size()) {
            android.graphics.Paint v2_8;
            String v1_0 = ((String) this.a.get(v0));
            android.graphics.Paint v2_1 = this.g.getFontMetrics();
            float v3_1 = ((float) this.i);
            float vtmp4 = this.g.measureText(v1_0);
            float v5_0 = this.b;
            float v7 = v2_1.bottom;
            if (v0 != this.f) {
                v2_8 = this.g;
            } else {
                v2_8 = this.h;
            }
            p9.drawText(v1_0, ((v3_1 - vtmp4) / 1073741824), (((((v5_0 / 1073741824) + ((v7 - v2_1.top) / 1073741824)) - v7) + (v5_0 * ((float) v0))) + this.k), v2_8);
            v0++;
        }
        return;
    }

    protected void onSizeChanged(int p1, int p2, int p3, int p4)
    {
        super.onSizeChanged(p1, p2, p3, p4);
        this.i = this.getWidth();
        if (Math.abs((p2 - p4)) != this.n) {
            this.j = Math.max(this.getHeight(), p4);
        } else {
            this.j = p2;
        }
        int v1_6 = ((float) (this.j / this.a.size()));
        this.b = v1_6;
        this.k = ((((float) this.j) - (v1_6 * ((float) this.a.size()))) / 1073741824);
        return;
    }

    public boolean onTouchEvent(android.view.MotionEvent p5)
    {
        this.performClick();
        com.yunke.helper.citypicker.view.SideIndexBar$a v0_2 = p5.getAction();
        if (v0_2 == null) {
            int v5_6 = p5.getY();
            com.yunke.helper.citypicker.view.SideIndexBar$a v0_1 = this.a.size();
            int v5_2 = ((int) (v5_6 / this.b));
            if (v5_2 >= 0) {
                if (v5_2 >= v0_1) {
                    v5_2 = (v0_1 - 1);
                }
            } else {
                v5_2 = 0;
            }
            if ((this.m == null) || ((v5_2 < 0) || ((v5_2 >= v0_1) || (v5_2 == this.f)))) {
                return 1;
            } else {
                this.f = v5_2;
                com.yunke.helper.citypicker.view.SideIndexBar$a v0_4 = this.l;
                if (v0_4 != null) {
                    v0_4.setVisibility(0);
                    this.l.setText(((CharSequence) this.a.get(v5_2)));
                }
                this.m.h(((String) this.a.get(v5_2)), v5_2);
                this.invalidate();
                return 1;
            }
            this.f = -1;
            int v5_5 = this.l;
            if (v5_5 != 0) {
                v5_5.setVisibility(8);
            }
            this.invalidate();
        } else {
            if (v0_2 != 1) {
                if (v0_2 == 2) {
                } else {
                    if (v0_2 != 3) {
                        return 1;
                    }
                }
            }
        }
        return 1;
    }

    public boolean performClick()
    {
        return super.performClick();
    }

    public void setNavigationBarHeight(int p1)
    {
        this.n = p1;
        return;
    }
}
