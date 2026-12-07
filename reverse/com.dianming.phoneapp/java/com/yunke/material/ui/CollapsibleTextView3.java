package com.yunke.material.ui;
public class CollapsibleTextView3 extends android.widget.LinearLayout implements android.view.View$OnClickListener {
    private static final int g = 3;
    private static final int h = 0;
    private static final int i = 1;
    private static final int j = 2;
    private android.widget.TextView a;
    private android.widget.TextView b;
    private String c;
    private String d;
    private int e;
    private boolean f;

    public CollapsibleTextView3(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public CollapsibleTextView3(android.content.Context p2, android.util.AttributeSet p3)
    {
        super(p2, p3);
        super.c = "收起";
        super.d = "全文";
        android.widget.TextView v2_3 = android.view.View.inflate(p2, com.yunke.helper.material.R$layout.collapsible_textview, super);
        v2_3.setPadding(0, -1, 0, 0);
        super.a = ((android.widget.TextView) v2_3.findViewById(com.yunke.helper.material.R$id.desc_tv));
        android.widget.TextView v2_2 = ((android.widget.TextView) v2_3.findViewById(com.yunke.helper.material.R$id.desc_op_tv));
        super.b = v2_2;
        v2_2.setOnClickListener(super);
        return;
    }

    static bridge synthetic android.widget.TextView a(com.yunke.material.ui.CollapsibleTextView3 p0)
    {
        return p0.a;
    }

    static bridge synthetic android.widget.TextView b(com.yunke.material.ui.CollapsibleTextView3 p0)
    {
        return p0.b;
    }

    static bridge synthetic int c(com.yunke.material.ui.CollapsibleTextView3 p0)
    {
        return p0.e;
    }

    static bridge synthetic String d(com.yunke.material.ui.CollapsibleTextView3 p0)
    {
        return p0.c;
    }

    static bridge synthetic String e(com.yunke.material.ui.CollapsibleTextView3 p0)
    {
        return p0.d;
    }

    static bridge synthetic void f(com.yunke.material.ui.CollapsibleTextView3 p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public final void g(CharSequence p2, android.widget.TextView$BufferType p3)
    {
        this.a.setText(p2, p3);
        this.e = 2;
        this.f = 0;
        this.requestLayout();
        return;
    }

    public android.widget.TextView getTextView()
    {
        return this.a;
    }

    public void onClick(android.view.View p1)
    {
        this.f = 0;
        this.requestLayout();
        return;
    }

    protected void onLayout(boolean p1, int p2, int p3, int p4, int p5)
    {
        this = super.onLayout(p1, p2, p3, p4, p5);
        if (!this.f) {
            this.f = 1;
            if (this.a.getLineCount() > 3) {
                this.post(new com.yunke.material.ui.CollapsibleTextView3$a(this));
            } else {
                this.e = 0;
                this.b.setVisibility(8);
                this.a.setMaxLines(4);
                return;
            }
        }
        return;
    }

    public final void setTextColor(int p2)
    {
        this.a.setTextColor(p2);
        return;
    }
}
