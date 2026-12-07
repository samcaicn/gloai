package com.yunke.live.interaction.filter;
public final class ViolationWordCollector$a implements java.util.Comparator {
    public final synthetic java.util.Map a;

    public ViolationWordCollector$a(java.util.Map p1)
    {
        this.a = p1;
        return;
    }

    public final int compare(Object p2, Object p3)
    {
        return b4.a.a(((Integer) this.a.get(((String) p3))), ((Integer) this.a.get(((String) p2))));
    }
}
