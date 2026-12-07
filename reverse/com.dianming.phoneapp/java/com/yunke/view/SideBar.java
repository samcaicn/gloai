package com.yunke.view;
public class SideBar extends android.view.View {
    public static String[] d;
    private com.yunke.view.SideBar$a a;
    private int b;
    private android.graphics.Paint c;

    static SideBar()
    {
        String v3 = "C";
        String v5 = "E";
        String v7 = "G";
        String v9 = "I";
        String v11 = "K";
        String v13 = "M";
        String v15 = "O";
        String v17 = "Q";
        String v19 = "S";
        String v21 = "U";
        String v23 = "W";
        String v25 = "Y";
        com.yunke.view.SideBar.d = new String[] {"A", "#"});
        return;
    }

    public SideBar(android.content.Context p1)
    {
        super(p1);
        super.b = -1;
        super.c = new android.graphics.Paint();
        return;
    }

    public SideBar(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.b = -1;
        super.c = new android.graphics.Paint();
        return;
    }

    public SideBar(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.b = -1;
        super.c = new android.graphics.Paint();
        return;
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent p5)
    {
        int v1_1 = this.b;
        com.yunke.view.SideBar$a v2 = this.a;
        int v5_2 = ((int) ((p5.getY() / ((float) this.getHeight())) * ((float) com.yunke.view.SideBar.d.length)));
        if (p5.getAction() == 1) {
            this.setBackground(new android.graphics.drawable.ColorDrawable(0));
            this.b = -1;
            this.invalidate();
        } else {
            this.setBackgroundResource(com.yunke.enterprise.R$drawable.sidebar_background);
            if ((v1_1 != v5_2) && (v5_2 >= 0)) {
                String v0_3 = com.yunke.view.SideBar.d;
                if (v5_2 < v0_3.length) {
                    if (v2 != null) {
                        v2.a(v0_3[v5_2]);
                    }
                    this.b = v5_2;
                    this.invalidate();
                }
            }
        }
        return 1;
    }

    protected void onDraw(android.graphics.Canvas p8)
    {
        super.onDraw(p8);
        int v0_0 = this.getHeight();
        int v1 = this.getWidth();
        int v0_1 = (v0_0 / com.yunke.view.SideBar.d.length);
        int v2_1 = 0;
        while (v2_1 < com.yunke.view.SideBar.d.length) {
            this.c.setColor(android.graphics.Color.rgb(33, 65, 98));
            this.c.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
            this.c.setAntiAlias(1);
            this.c.setTextSize(1106247680);
            if (v2_1 == this.b) {
                this.c.setColor(android.graphics.Color.parseColor("#3399ff"));
                this.c.setFakeBoldText(1);
            }
            p8.drawText(com.yunke.view.SideBar.d[v2_1], (((float) (v1 / 2)) - (this.c.measureText(com.yunke.view.SideBar.d[v2_1]) / 1073741824)), ((float) ((v0_1 * v2_1) + v0_1)), this.c);
            this.c.reset();
            v2_1++;
        }
        return;
    }

    public void setOnTouchingLetterChangedListener(com.yunke.view.SideBar$a p1)
    {
        this.a = p1;
        return;
    }
}
