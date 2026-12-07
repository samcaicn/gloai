package com.yunke.capture;
public class a$b implements com.yunke.capture.a {
    private android.util.SparseArray a;
    private java.util.List b;

    public a$b()
    {
        this.a = new android.util.SparseArray();
        this.b = new java.util.ArrayList();
        return;
    }

    public void a(int p2, com.yunke.capture.a p3)
    {
        this.a.put(p2, p3);
        return;
    }

    public void b(int p3, int p4, android.content.Intent p5)
    {
        java.util.Iterator v0_2 = ((com.yunke.capture.a) this.a.get(p3));
        if (v0_2 != null) {
            v0_2.b(p3, p4, p5);
        }
        java.util.Iterator v0_4 = this.b.iterator();
        while (v0_4.hasNext()) {
            ((com.yunke.capture.a) v0_4.next()).b(p3, p4, p5);
        }
        return;
    }

    public void c(com.yunke.capture.a p2)
    {
        this.b.add(p2);
        return;
    }

    public void d(com.yunke.capture.a p2)
    {
        if (this.b.remove(p2)) {
            android.util.SparseArray v0_2 = this.a;
            v0_2.removeAt(v0_2.indexOfValue(p2));
        }
        return;
    }
}
