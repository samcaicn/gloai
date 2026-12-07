package com.yunke.helper.assistreply.aggregate;
public final enum class TriggerSource extends java.lang.Enum {
    public static final enum com.yunke.helper.assistreply.aggregate.TriggerSource a;
    public static final enum com.yunke.helper.assistreply.aggregate.TriggerSource b;
    public static final enum com.yunke.helper.assistreply.aggregate.TriggerSource c;
    public static final enum com.yunke.helper.assistreply.aggregate.TriggerSource d;
    private static final synthetic com.yunke.helper.assistreply.aggregate.TriggerSource[] e;

    static TriggerSource()
    {
        com.yunke.helper.assistreply.aggregate.TriggerSource.a = new com.yunke.helper.assistreply.aggregate.TriggerSource("INITIAL", 0);
        com.yunke.helper.assistreply.aggregate.TriggerSource.b = new com.yunke.helper.assistreply.aggregate.TriggerSource("AUTO", 1);
        com.yunke.helper.assistreply.aggregate.TriggerSource.c = new com.yunke.helper.assistreply.aggregate.TriggerSource("BACKLOG", 2);
        com.yunke.helper.assistreply.aggregate.TriggerSource.d = new com.yunke.helper.assistreply.aggregate.TriggerSource("REFRESH", 3);
        com.yunke.helper.assistreply.aggregate.TriggerSource.e = com.yunke.helper.assistreply.aggregate.TriggerSource.a();
        return;
    }

    private TriggerSource(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.assistreply.aggregate.TriggerSource[] a()
    {
        return new com.yunke.helper.assistreply.aggregate.TriggerSource[] {com.yunke.helper.assistreply.aggregate.TriggerSource.a, com.yunke.helper.assistreply.aggregate.TriggerSource.b, com.yunke.helper.assistreply.aggregate.TriggerSource.c, com.yunke.helper.assistreply.aggregate.TriggerSource.d});
    }

    public static com.yunke.helper.assistreply.aggregate.TriggerSource valueOf(String p1)
    {
        return ((com.yunke.helper.assistreply.aggregate.TriggerSource) Enum.valueOf(com.yunke.helper.assistreply.aggregate.TriggerSource, p1));
    }

    public static com.yunke.helper.assistreply.aggregate.TriggerSource[] values()
    {
        return ((com.yunke.helper.assistreply.aggregate.TriggerSource[]) com.yunke.helper.assistreply.aggregate.TriggerSource.e.clone());
    }
}
