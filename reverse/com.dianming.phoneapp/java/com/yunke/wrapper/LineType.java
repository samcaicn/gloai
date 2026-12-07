package com.yunke.wrapper;
public final enum class LineType extends java.lang.Enum {
    public static final enum com.yunke.wrapper.LineType a;
    public static final enum com.yunke.wrapper.LineType b;
    private static final synthetic com.yunke.wrapper.LineType[] c;

    static LineType()
    {
        com.yunke.wrapper.LineType.a = new com.yunke.wrapper.LineType("LINE_GRAPH", 0);
        com.yunke.wrapper.LineType.b = new com.yunke.wrapper.LineType("BAR_CHART", 1);
        com.yunke.wrapper.LineType.c = com.yunke.wrapper.LineType.a();
        return;
    }

    private LineType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.wrapper.LineType[] a()
    {
        return new com.yunke.wrapper.LineType[] {com.yunke.wrapper.LineType.a, com.yunke.wrapper.LineType.b});
    }

    public static com.yunke.wrapper.LineType valueOf(String p1)
    {
        return ((com.yunke.wrapper.LineType) Enum.valueOf(com.yunke.wrapper.LineType, p1));
    }

    public static com.yunke.wrapper.LineType[] values()
    {
        return ((com.yunke.wrapper.LineType[]) com.yunke.wrapper.LineType.c.clone());
    }
}
