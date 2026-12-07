package com.yunke.helper.widget;
public class EmptyTaskView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.content.Context a;
    private android.widget.TextView b;
    private android.widget.ImageView c;
    private String d;

    public EmptyTaskView(android.content.Context p1, int p2, String p3)
    {
        super(p1);
        super.a = p1;
        super.d = p3;
        super.b(p2, 0);
        return;
    }

    public EmptyTaskView(android.content.Context p1, int p2, String p3, int p4)
    {
        super(p1);
        super.a = p1;
        super.d = p3;
        super.b(p2, p4);
        return;
    }

    private void b(int p3, int p4)
    {
        android.view.LayoutInflater.from(this.a).inflate(2131560509, this);
        this.c = ((android.widget.ImageView) this.findViewById(2131363541));
        android.widget.ImageView v0_3 = ((android.widget.TextView) this.findViewById(2131365281));
        this.b = v0_3;
        v0_3.setText(this.d);
        this.c.setImageResource(p3);
        if (p4 > null) {
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams v3_3 = ((androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) this.c.getLayoutParams());
            v3_3.topMargin = p4;
            this.c.setLayoutParams(v3_3);
        }
        return;
    }
}
