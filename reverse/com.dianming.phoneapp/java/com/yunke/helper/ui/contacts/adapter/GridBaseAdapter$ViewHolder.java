package com.yunke.helper.ui.contacts.adapter;
public class GridBaseAdapter$ViewHolder {
    private android.util.SparseArray a;
    private android.view.View b;
    private int c;
    private android.content.Context d;

    private GridBaseAdapter$ViewHolder(android.content.Context p2, android.view.ViewGroup p3, int p4)
    {
        this.a = new android.util.SparseArray();
        this.d = p2;
        android.view.View v2_2 = android.view.LayoutInflater.from(p2).inflate(p4, p3, 0);
        v2_2.setTag(this);
        this.b = v2_2;
        return;
    }

    public static com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder a(android.content.Context p0, android.view.View p1, android.view.ViewGroup p2, int p3, int p4)
    {
        com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder v1_1;
        if (p1 != null) {
            com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder v0_2 = ((com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder) p1.getTag());
            v0_2.b = p1;
            v1_1 = v0_2;
        } else {
            v1_1 = new com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder(p0, p2, p3);
        }
        v1_1.c = p4;
        return v1_1;
    }

    public int b()
    {
        return this.c;
    }

    public android.view.View c()
    {
        return this.b;
    }

    public android.view.View d(int p3)
    {
        android.view.View v0_2 = ((android.view.View) this.a.get(p3));
        if (v0_2 == null) {
            v0_2 = this.b.findViewById(p3);
            this.a.put(p3, v0_2);
        }
        return v0_2;
    }

    public com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder e(int p2, int p3)
    {
        android.widget.ImageView v2_1 = this.d(p2);
        if (!(v2_1 instanceof android.widget.ImageView)) {
            v2_1.setBackgroundResource(p3);
            return this;
        } else {
            ((android.widget.ImageView) v2_1).setImageResource(p3);
            return this;
        }
    }

    public com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder f(int p1, android.view.View$OnClickListener p2)
    {
        this.d(p1).setOnClickListener(p2);
        return this;
    }

    public void g(String p1)
    {
        return;
    }

    public com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder h(int p1, Object p2)
    {
        this.d(p1).setTag(p2);
        return this;
    }

    public com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder i(int p2, CharSequence p3)
    {
        android.widget.TextView v2_1 = this.d(p2);
        if ((v2_1 instanceof android.widget.TextView)) {
            ((android.widget.TextView) v2_1).setText(p3);
        }
        return this;
    }

    public com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder j(int p1, int p2)
    {
        this.d(p1).setVisibility(p2);
        return this;
    }
}
