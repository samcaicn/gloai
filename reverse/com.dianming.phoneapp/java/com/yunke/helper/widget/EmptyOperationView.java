package com.yunke.helper.widget;
public class EmptyOperationView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.content.Context a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private String d;
    private String e;
    private Class f;

    public EmptyOperationView(android.content.Context p1, String p2)
    {
        super(p1);
        super.a = p1;
        super.e = p2;
        super.c();
        return;
    }

    public EmptyOperationView(android.content.Context p1, String p2, String p3, Class p4)
    {
        super(p1);
        super.a = p1;
        super.d = p2;
        super.e = p3;
        super.f = p4;
        super.c();
        return;
    }

    public static synthetic void b(com.yunke.helper.widget.EmptyOperationView p2, android.view.View p3)
    {
        p2.a.startActivity(new android.content.Intent(p2.a, p2.f));
        return;
    }

    private void c()
    {
        android.view.LayoutInflater.from(this.a).inflate(2131560507, this);
        this.b = ((android.widget.TextView) this.findViewById(2131365663));
        this.c = ((android.widget.TextView) this.findViewById(2131365281));
        if (android.text.TextUtils.isEmpty(this.e)) {
            this.c.setVisibility(8);
        } else {
            this.c.setText(this.e);
            this.c.setVisibility(0);
        }
        if (android.text.TextUtils.isEmpty(this.d)) {
            this.b.setVisibility(8);
        } else {
            this.b.setText(this.d);
            this.b.setVisibility(0);
        }
        if (this.f != null) {
            this.b.setOnClickListener(new com.yunke.helper.widget.a(this));
        }
        return;
    }
}
