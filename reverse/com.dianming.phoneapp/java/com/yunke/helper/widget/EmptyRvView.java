package com.yunke.helper.widget;
public class EmptyRvView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.content.Context a;
    private android.widget.TextView b;
    private android.widget.ImageView c;
    private String d;

    public EmptyRvView(android.content.Context p1, int p2, String p3)
    {
        super(p1);
        super.a = p1;
        super.d = p3;
        super.b(p2);
        return;
    }

    private void b(int p3)
    {
        android.view.LayoutInflater.from(this.a).inflate(2131560508, this);
        this.c = ((android.widget.ImageView) this.findViewById(2131363541));
        android.widget.ImageView v0_3 = ((android.widget.TextView) this.findViewById(2131365281));
        this.b = v0_3;
        v0_3.setText(this.d);
        this.c.setImageResource(p3);
        return;
    }
}
