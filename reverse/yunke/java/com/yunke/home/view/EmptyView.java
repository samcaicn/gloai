package com.yunke.home.view;
public class EmptyView extends androidx.constraintlayout.widget.ConstraintLayout {
    public android.content.Context a;
    public android.widget.TextView b;
    public android.widget.ImageView c;
    public String d;

    public EmptyView(android.content.Context p1, int p2, String p3, int p4)
    {
        super(p1);
        super.a = p1;
        super.d = p3;
        super.a(p2, p4);
        return;
    }

    public final void a(int p3, int p4)
    {
        android.view.LayoutInflater.from(this.a).inflate(com.yunke.home.R$layout.widget_empty_task, this);
        this.c = ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_empty));
        android.widget.ImageView v0_3 = ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_describe));
        this.b = v0_3;
        v0_3.setText(this.d);
        this.c.setImageResource(p3);
        if (p4 > 0) {
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams v3_3 = ((androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) this.c.getLayoutParams());
            v3_3.topMargin = p4;
            this.c.setLayoutParams(v3_3);
        }
        return;
    }
}
