package com.yunke.live.interaction.filter;
final synthetic class ViolationWordCollector$collect$2$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements j4.p {
    public static final com.yunke.live.interaction.filter.ViolationWordCollector$collect$2$1 INSTANCE;

    static ViolationWordCollector$collect$2$1()
    {
        com.yunke.live.interaction.filter.ViolationWordCollector$collect$2$1.INSTANCE = new com.yunke.live.interaction.filter.ViolationWordCollector$collect$2$1();
        return;
    }

    public ViolationWordCollector$collect$2$1()
    {
        super(2, Integer.TYPE, "plus", "plus(I)I", 0);
        return;
    }

    public final Integer invoke(int p1, int p2)
    {
        return Integer.valueOf((p1 + p2));
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((Number) p1).intValue(), ((Number) p2).intValue());
    }
}
