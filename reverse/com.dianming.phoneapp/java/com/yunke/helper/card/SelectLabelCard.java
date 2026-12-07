package com.yunke.helper.card;
public class SelectLabelCard extends com.yunke.view.YunkeCard {
    private android.widget.CheckBox c;
    private android.widget.TextView d;
    private android.widget.LinearLayout e;
    private java.util.ArrayList f;

    public SelectLabelCard(android.view.ViewGroup p2, android.app.Activity p3)
    {
        super(2131559700, p2, p3);
        super.c = ((android.widget.CheckBox) super.itemView.findViewById(2131362078));
        super.d = ((android.widget.TextView) super.itemView.findViewById(2131364149));
        super.e = ((android.widget.LinearLayout) super.itemView.findViewById(2131363389));
        return;
    }

    static bridge synthetic android.widget.CheckBox e(com.yunke.helper.card.SelectLabelCard p0)
    {
        return p0.c;
    }

    static bridge synthetic java.util.ArrayList f(com.yunke.helper.card.SelectLabelCard p0)
    {
        return p0.f;
    }

    private void j(com.yunke.helper.task.data.LabelEntity p2, android.view.View p3)
    {
        p3.setOnClickListener(new com.yunke.helper.card.SelectLabelCard$a(this, p2));
        return;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.h(((com.yunke.helper.task.data.LabelEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.i(p1, ((com.yunke.helper.task.data.LabelEntity) p2));
        return;
    }

    public void g(com.yunke.helper.task.data.LabelEntity p1, java.util.ArrayList p2)
    {
        this.f = p2;
        super.a(p1);
        return;
    }

    protected void h(com.yunke.helper.task.data.LabelEntity p4)
    {
        String v2_0;
        int v0_0 = this.d;
        boolean v1_2 = new StringBuilder();
        v1_2.append(p4.getLabelName());
        if (!android.text.TextUtils.isEmpty(p4.getLabelCount())) {
            v2_0 = p4.getLabelCount();
        } else {
            v2_0 = "";
        }
        v1_2.append(v2_0);
        v0_0.setText(v1_2.toString());
        p4.getFlag();
        this.c.setChecked(p4.getFlag().booleanValue());
        this.j(p4, this.e);
        this.j(p4, this.c);
        if (!android.text.TextUtils.isEmpty(p4.getLabelName())) {
            this.e.setVisibility(0);
            return;
        } else {
            this.e.setVisibility(4);
            return;
        }
    }

    protected void i(android.view.View p1, com.yunke.helper.task.data.LabelEntity p2)
    {
        return;
    }
}
