package com.yunke.material;
public class MultiSelectGridLayout extends android.widget.GridLayout implements android.view.View$OnClickListener {
    private java.util.ArrayList a;
    private com.yunke.material.MultiSelectGridLayout$a b;
    private boolean c;
    private int d;

    public MultiSelectGridLayout(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public MultiSelectGridLayout(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public MultiSelectGridLayout(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.a();
        return;
    }

    private void a()
    {
        this.c = 0;
        this.setColumnCount(4);
        this.setBackgroundColor(android.graphics.Color.parseColor("#eeeeee"));
        this.setPadding(i3.a.a(this.getContext(), 12), i3.a.a(this.getContext(), 20), i3.a.a(this.getContext(), 12), i3.a.a(this.getContext(), 20));
        this.a = new java.util.ArrayList();
        this.d = ((com.yunke.common.utils.e0.c(this.getContext()) - i3.a.a(this.getContext(), 24)) / 4);
        return;
    }

    public void b()
    {
        java.util.Iterator v0_1 = this.a.iterator();
        while (v0_1.hasNext()) {
            ((com.yunke.material.MultiSelectSprite) v0_1.next()).setSelected(0);
        }
        return;
    }

    public void c(java.util.List p5, java.util.List p6)
    {
        if (p6 == null) {
            p6 = new java.util.ArrayList();
        }
        this.a.clear();
        this.removeAllViews();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            int v0_1 = ((String) v5_1.next());
            com.yunke.material.MultiSelectSprite v1_1 = new com.yunke.material.MultiSelectSprite(v0_1, this.getContext(), p6.contains(v0_1));
            v1_1.setOnClickListener(this);
            this.a.add(v1_1);
            this.addView(v1_1, this.d, -2);
        }
        return;
    }

    public void d()
    {
        this.c = 1;
        return;
    }

    public java.util.List getSelectedLable()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1_1 = this.a.iterator();
        while (v1_1.hasNext()) {
            String v2_1 = ((com.yunke.material.MultiSelectSprite) v1_1.next());
            if (v2_1.isSelected()) {
                v0_1.add(v2_1.getData());
            }
        }
        return v0_1;
    }

    public void onClick(android.view.View p5)
    {
        if ((p5 instanceof com.yunke.material.MultiSelectSprite)) {
            ((com.yunke.material.MultiSelectSprite) p5).a();
            if (this.c) {
                java.util.Iterator v1_2 = this.a.iterator();
                while (v1_2.hasNext()) {
                    com.yunke.material.MultiSelectSprite v2_2 = ((com.yunke.material.MultiSelectSprite) v1_2.next());
                    if (p5 != v2_2) {
                        v2_2.setSelected(0);
                    }
                }
            }
            com.yunke.material.MultiSelectGridLayout$a v5_1 = this.b;
            if (v5_1 != null) {
                v5_1.a(((com.yunke.material.MultiSelectSprite) p5));
            }
        }
        return;
    }

    public void setOnLableGridItemClickListenenr(com.yunke.material.MultiSelectGridLayout$a p1)
    {
        this.b = p1;
        return;
    }
}
