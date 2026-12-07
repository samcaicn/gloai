package com.yunke.home.view.flow;
public abstract class a {
    public java.util.List a;
    public com.yunke.home.view.flow.a$a b;
    public java.util.HashSet c;

    public a(java.util.List p2)
    {
        this.c = new java.util.HashSet();
        this.a = p2;
        return;
    }

    public int a()
    {
        int v0_1 = this.a;
        if (v0_1 != 0) {
            return v0_1.size();
        } else {
            return 0;
        }
    }

    public Object b(int p1)
    {
        return this.a.get(p1);
    }

    public java.util.HashSet c()
    {
        return this.c;
    }

    public abstract android.view.View d(com.yunke.home.view.flow.FlowLayout p0, int p1, Object p2);

    public void e()
    {
        com.yunke.home.view.flow.a$a v0_1 = this.b;
        if (v0_1 != null) {
            v0_1.onChanged();
        }
        return;
    }

    public void f(int p1, android.view.View p2)
    {
        return;
    }

    public boolean g(int p1, Object p2)
    {
        return 0;
    }

    public void h(int p1, android.view.View p2)
    {
        return;
    }

    public void setOnDataChangedListener(com.yunke.home.view.flow.a$a p1)
    {
        this.b = p1;
        return;
    }
}
