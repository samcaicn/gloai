package com.yunke.helper.dialog.adapter;
public class b implements v.a {
    private java.util.List a;

    public b(java.util.List p1)
    {
        this.a = p1;
        return;
    }

    public int a()
    {
        return this.a.size();
    }

    public Object getItem(int p2)
    {
        if ((p2 < null) || (p2 >= this.a.size())) {
            return "";
        } else {
            return ((com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity) this.a.get(p2)).b();
        }
    }

    public int indexOf(Object p2)
    {
        return this.a.indexOf(p2);
    }
}
