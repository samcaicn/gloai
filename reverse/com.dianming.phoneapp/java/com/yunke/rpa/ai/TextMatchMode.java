package com.yunke.rpa.ai;
public final enum class TextMatchMode extends java.lang.Enum {
    private static final synthetic com.yunke.rpa.ai.TextMatchMode[] $VALUES;
    public static final enum com.yunke.rpa.ai.TextMatchMode CONTAINS;
    public static final enum com.yunke.rpa.ai.TextMatchMode ENDS_WITH;
    public static final enum com.yunke.rpa.ai.TextMatchMode EQUALS;
    public static final enum com.yunke.rpa.ai.TextMatchMode MATCHES;
    public static final enum com.yunke.rpa.ai.TextMatchMode STARTS_WITH;

    private static final synthetic com.yunke.rpa.ai.TextMatchMode[] $values()
    {
        return new com.yunke.rpa.ai.TextMatchMode[] {com.yunke.rpa.ai.TextMatchMode.EQUALS, com.yunke.rpa.ai.TextMatchMode.CONTAINS, com.yunke.rpa.ai.TextMatchMode.STARTS_WITH, com.yunke.rpa.ai.TextMatchMode.ENDS_WITH, com.yunke.rpa.ai.TextMatchMode.MATCHES});
    }

    static TextMatchMode()
    {
        com.yunke.rpa.ai.TextMatchMode.EQUALS = new com.yunke.rpa.ai.TextMatchMode("EQUALS", 0);
        com.yunke.rpa.ai.TextMatchMode.CONTAINS = new com.yunke.rpa.ai.TextMatchMode("CONTAINS", 1);
        com.yunke.rpa.ai.TextMatchMode.STARTS_WITH = new com.yunke.rpa.ai.TextMatchMode("STARTS_WITH", 2);
        com.yunke.rpa.ai.TextMatchMode.ENDS_WITH = new com.yunke.rpa.ai.TextMatchMode("ENDS_WITH", 3);
        com.yunke.rpa.ai.TextMatchMode.MATCHES = new com.yunke.rpa.ai.TextMatchMode("MATCHES", 4);
        com.yunke.rpa.ai.TextMatchMode.$VALUES = com.yunke.rpa.ai.TextMatchMode.$values();
        return;
    }

    private TextMatchMode(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static com.yunke.rpa.ai.TextMatchMode valueOf(String p1)
    {
        return ((com.yunke.rpa.ai.TextMatchMode) Enum.valueOf(com.yunke.rpa.ai.TextMatchMode, p1));
    }

    public static com.yunke.rpa.ai.TextMatchMode[] values()
    {
        return ((com.yunke.rpa.ai.TextMatchMode[]) com.yunke.rpa.ai.TextMatchMode.$VALUES.clone());
    }
}
