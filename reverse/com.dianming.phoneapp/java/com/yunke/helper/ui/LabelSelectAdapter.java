package com.yunke.helper.ui;
public abstract class LabelSelectAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    protected final android.content.Context a;
    private java.util.ArrayList b;
    protected java.util.ArrayList c;

    public LabelSelectAdapter(android.content.Context p1)
    {
        this.a = p1;
        this.b = new java.util.ArrayList();
        this.c = new java.util.ArrayList();
        return;
    }

    public void a(boolean p4)
    {
        java.util.Iterator v0_1 = this.b.iterator();
        while (v0_1.hasNext()) {
            com.yunke.helper.task.data.LabelEntity v1_4 = ((com.yunke.helper.task.data.LabelEntity) v0_1.next());
            if (!android.text.TextUtils.isEmpty(v1_4.getLabelName())) {
                v1_4.setFlag(Boolean.valueOf(p4));
            }
        }
        java.util.Iterator v0_3 = this.c.iterator();
        while (v0_3.hasNext()) {
            com.yunke.helper.task.data.LabelEntity v1_2 = ((com.yunke.helper.task.data.LabelEntity) v0_3.next());
            if ((this.b.contains(v1_2)) && (!android.text.TextUtils.isEmpty(v1_2.getLabelName()))) {
                v1_2.getLabelName();
                v1_2.setFlag(Boolean.valueOf(p4));
            }
        }
        this.notifyDataSetChanged();
        return;
    }

    public java.util.ArrayList b()
    {
        return this.c;
    }

    public java.util.ArrayList c()
    {
        return this.b;
    }

    public java.util.ArrayList d()
    {
        return this.b;
    }

    public void e(com.yunke.helper.card.SelectLabelCard p2, int p3)
    {
        try {
            if ((p3 >= null) && (p3 < this.b.size())) {
                p2.g(((com.yunke.helper.task.data.LabelEntity) this.b.get(p3)), this.b);
            }
        } catch (Exception) {
        }
        return;
    }

    public com.yunke.helper.card.SelectLabelCard f(android.view.ViewGroup p1, int p2)
    {
        return this.g(p1, p2);
    }

    protected abstract com.yunke.helper.card.SelectLabelCard g(android.view.ViewGroup p0, int p1);

    public int getItemCount()
    {
        return this.b.size();
    }

    public void h(java.util.ArrayList p1)
    {
        this.b = p1;
        return;
    }

    public void i()
    {
        this.b = this.c;
        return;
    }

    public void j(java.util.List p2)
    {
        this.b.clear();
        this.b.addAll(p2);
        this.c = this.b;
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.e(((com.yunke.helper.card.SelectLabelCard) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.f(p1, p2);
    }
}
