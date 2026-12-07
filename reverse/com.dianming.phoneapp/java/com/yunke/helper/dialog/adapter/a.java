package com.yunke.helper.dialog.adapter;
public class a implements v.a {
    private java.util.List a;

    public a(java.util.List p1)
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
            return this.a.get(p2);
        }
    }

    public int indexOf(Object p2)
    {
        return this.a.indexOf(p2);
    }
}
