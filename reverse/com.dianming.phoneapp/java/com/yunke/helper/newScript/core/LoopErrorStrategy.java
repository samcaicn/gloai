package com.yunke.helper.newScript.core;
public final enum class LoopErrorStrategy extends java.lang.Enum {
    public static final enum com.yunke.helper.newScript.core.LoopErrorStrategy a;
    public static final enum com.yunke.helper.newScript.core.LoopErrorStrategy b;
    private static final synthetic com.yunke.helper.newScript.core.LoopErrorStrategy[] c;

    static LoopErrorStrategy()
    {
        com.yunke.helper.newScript.core.LoopErrorStrategy.a = new com.yunke.helper.newScript.core.LoopErrorStrategy("SKIP_AND_CONTINUE", 0);
        com.yunke.helper.newScript.core.LoopErrorStrategy.b = new com.yunke.helper.newScript.core.LoopErrorStrategy("ABORT_LOOP", 1);
        com.yunke.helper.newScript.core.LoopErrorStrategy.c = com.yunke.helper.newScript.core.LoopErrorStrategy.a();
        return;
    }

    private LoopErrorStrategy(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.newScript.core.LoopErrorStrategy[] a()
    {
        return new com.yunke.helper.newScript.core.LoopErrorStrategy[] {com.yunke.helper.newScript.core.LoopErrorStrategy.a, com.yunke.helper.newScript.core.LoopErrorStrategy.b});
    }

    public static com.yunke.helper.newScript.core.LoopErrorStrategy valueOf(String p1)
    {
        return ((com.yunke.helper.newScript.core.LoopErrorStrategy) Enum.valueOf(com.yunke.helper.newScript.core.LoopErrorStrategy, p1));
    }

    public static com.yunke.helper.newScript.core.LoopErrorStrategy[] values()
    {
        return ((com.yunke.helper.newScript.core.LoopErrorStrategy[]) com.yunke.helper.newScript.core.LoopErrorStrategy.c.clone());
    }
}
