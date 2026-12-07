package com.yunke.helper.ui.contacts.adapter;
public abstract class GridBaseAdapter extends android.widget.BaseAdapter {
    private java.util.ArrayList a;
    private int b;

    public GridBaseAdapter()
    {
        return;
    }

    public GridBaseAdapter(java.util.ArrayList p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(int p2, Object p3)
    {
        if (this.a == null) {
            this.a = new java.util.ArrayList();
        }
        this.a.add(p2, p3);
        this.notifyDataSetChanged();
        return;
    }

    public abstract void b(com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder p0, Object p1);

    public void c(java.util.ArrayList p1)
    {
        if (p1 != null) {
            this.a = p1;
        }
        this.notifyDataSetChanged();
        return;
    }

    public void d()
    {
        java.util.ArrayList v0 = this.a;
        if (v0 != null) {
            v0.clear();
        }
        this.notifyDataSetChanged();
        return;
    }

    public void e(int p2)
    {
        java.util.ArrayList v0 = this.a;
        if (v0 != null) {
            v0.remove(p2);
        }
        this.notifyDataSetChanged();
        return;
    }

    public void f(Object p2)
    {
        java.util.ArrayList v0 = this.a;
        if (v0 != null) {
            v0.remove(p2);
        }
        this.notifyDataSetChanged();
        return;
    }

    public int getCount()
    {
        int v0_0 = this.a;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.size();
        }
    }

    public Object getItem(int p2)
    {
        return this.a.get(p2);
    }

    public long getItemId(int p3)
    {
        return ((long) p3);
    }

    public android.view.View getView(int p3, android.view.View p4, android.view.ViewGroup p5)
    {
        com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder v4_1 = com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder.a(p5.getContext(), p4, p5, this.b, p3);
        this.b(v4_1, this.getItem(p3));
        return v4_1.c();
    }
}
