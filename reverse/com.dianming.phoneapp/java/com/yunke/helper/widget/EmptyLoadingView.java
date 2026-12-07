package com.yunke.helper.widget;
public class EmptyLoadingView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.content.Context a;
    private android.widget.TextView b;
    private android.widget.ImageView c;
    private android.widget.ImageView d;
    private String e;

    public EmptyLoadingView(android.content.Context p1, int p2, String p3)
    {
        super(p1);
        super.a = p1;
        super.e = p3;
        super.b(p2, 0);
        return;
    }

    public EmptyLoadingView(android.content.Context p1, int p2, String p3, int p4)
    {
        super(p1);
        super.a = p1;
        super.e = p3;
        super.b(p2, p4);
        return;
    }

    private void b(int p3, int p4)
    {
        android.view.LayoutInflater.from(this.a).inflate(2131560506, this);
        this.c = ((android.widget.ImageView) this.findViewById(2131363541));
        this.d = ((android.widget.ImageView) this.findViewById(2131363542));
        android.widget.ImageView v0_6 = ((android.widget.TextView) this.findViewById(2131365281));
        this.b = v0_6;
        v0_6.setText(this.e);
        this.c.setImageResource(p3);
        this.c.setVisibility(0);
        this.d.setVisibility(8);
        com.bumptech.glide.b.F(this.a).x().w1(Integer.valueOf(2131231133)).p1(this.d);
        if (p4 > null) {
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams v3_9 = ((androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) this.c.getLayoutParams());
            v3_9.topMargin = p4;
            this.c.setLayoutParams(v3_9);
        }
        return;
    }

    public void c(boolean p4)
    {
        if ((this.a != null) && (this.d != null)) {
            android.widget.TextView v0_4 = this.c;
            if ((v0_4 != null) && (this.b != null)) {
                int v2;
                int v1_0 = 0;
                if (p4 != null) {
                    v2 = 4;
                } else {
                    v2 = 0;
                }
                v0_4.setVisibility(v2);
                if (p4 == null) {
                    v1_0 = 8;
                }
                String v4_1;
                this.d.setVisibility(v1_0);
                if (p4 != null) {
                    v4_1 = "正在加载中，请耐心等候…";
                } else {
                    v4_1 = this.e;
                }
                this.b.setText(v4_1);
            }
        }
        return;
    }
}
