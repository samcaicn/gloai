package com.yunke.live.interaction.filter;
public final synthetic class b implements java.util.function.BiFunction {
    public final synthetic j4.p a;

    public synthetic b(j4.p p1)
    {
        this.a = p1;
        return;
    }

    public final Object apply(Object p1, Object p2)
    {
        return com.yunke.live.interaction.filter.ViolationWordCollector.a(this.a, p1, p2);
    }
}
