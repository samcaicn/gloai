package com.yunke.rpa.business.scripts.aiimg;
public final enum class TextMatchMode extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.rpa.business.scripts.aiimg.TextMatchMode[] $VALUES;
    public static final enum com.yunke.rpa.business.scripts.aiimg.TextMatchMode CONTAINS;
    public static final enum com.yunke.rpa.business.scripts.aiimg.TextMatchMode ENDS_WITH;
    public static final enum com.yunke.rpa.business.scripts.aiimg.TextMatchMode EQUALS;
    public static final enum com.yunke.rpa.business.scripts.aiimg.TextMatchMode MATCHES;
    public static final enum com.yunke.rpa.business.scripts.aiimg.TextMatchMode STARTS_WITH;

    private static final synthetic com.yunke.rpa.business.scripts.aiimg.TextMatchMode[] $values()
    {
        return new com.yunke.rpa.business.scripts.aiimg.TextMatchMode[] {com.yunke.rpa.business.scripts.aiimg.TextMatchMode.EQUALS, com.yunke.rpa.business.scripts.aiimg.TextMatchMode.CONTAINS, com.yunke.rpa.business.scripts.aiimg.TextMatchMode.STARTS_WITH, com.yunke.rpa.business.scripts.aiimg.TextMatchMode.ENDS_WITH, com.yunke.rpa.business.scripts.aiimg.TextMatchMode.MATCHES});
    }

    static TextMatchMode()
    {
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.EQUALS = new com.yunke.rpa.business.scripts.aiimg.TextMatchMode("EQUALS", 0);
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.CONTAINS = new com.yunke.rpa.business.scripts.aiimg.TextMatchMode("CONTAINS", 1);
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.STARTS_WITH = new com.yunke.rpa.business.scripts.aiimg.TextMatchMode("STARTS_WITH", 2);
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.ENDS_WITH = new com.yunke.rpa.business.scripts.aiimg.TextMatchMode("ENDS_WITH", 3);
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.MATCHES = new com.yunke.rpa.business.scripts.aiimg.TextMatchMode("MATCHES", 4);
        kotlin.enums.a v0_7 = com.yunke.rpa.business.scripts.aiimg.TextMatchMode.$values();
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.$VALUES = v0_7;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.$ENTRIES = kotlin.enums.b.a(v0_7);
        return;
    }

    private TextMatchMode(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.rpa.business.scripts.aiimg.TextMatchMode.$ENTRIES;
    }

    public static com.yunke.rpa.business.scripts.aiimg.TextMatchMode valueOf(String p1)
    {
        return ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) Enum.valueOf(com.yunke.rpa.business.scripts.aiimg.TextMatchMode, p1));
    }

    public static com.yunke.rpa.business.scripts.aiimg.TextMatchMode[] values()
    {
        return ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode[]) com.yunke.rpa.business.scripts.aiimg.TextMatchMode.$VALUES.clone());
    }
}
