package com.yunke.live.interaction;
public final enum class LiveContentType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.live.interaction.LiveContentType[] $VALUES;
    public static final enum com.yunke.live.interaction.LiveContentType ENTERTAINMENT;
    public static final enum com.yunke.live.interaction.LiveContentType E_COMMERCE;
    public static final enum com.yunke.live.interaction.LiveContentType GENERAL;
    public static final enum com.yunke.live.interaction.LiveContentType KNOWLEDGE;

    private static final synthetic com.yunke.live.interaction.LiveContentType[] $values()
    {
        return new com.yunke.live.interaction.LiveContentType[] {com.yunke.live.interaction.LiveContentType.ENTERTAINMENT, com.yunke.live.interaction.LiveContentType.E_COMMERCE, com.yunke.live.interaction.LiveContentType.KNOWLEDGE, com.yunke.live.interaction.LiveContentType.GENERAL});
    }

    static LiveContentType()
    {
        com.yunke.live.interaction.LiveContentType.ENTERTAINMENT = new com.yunke.live.interaction.LiveContentType("ENTERTAINMENT", 0);
        com.yunke.live.interaction.LiveContentType.E_COMMERCE = new com.yunke.live.interaction.LiveContentType("E_COMMERCE", 1);
        com.yunke.live.interaction.LiveContentType.KNOWLEDGE = new com.yunke.live.interaction.LiveContentType("KNOWLEDGE", 2);
        com.yunke.live.interaction.LiveContentType.GENERAL = new com.yunke.live.interaction.LiveContentType("GENERAL", 3);
        kotlin.enums.a v0_5 = com.yunke.live.interaction.LiveContentType.$values();
        com.yunke.live.interaction.LiveContentType.$VALUES = v0_5;
        com.yunke.live.interaction.LiveContentType.$ENTRIES = kotlin.enums.b.a(v0_5);
        return;
    }

    private LiveContentType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.live.interaction.LiveContentType.$ENTRIES;
    }

    public static com.yunke.live.interaction.LiveContentType valueOf(String p1)
    {
        return ((com.yunke.live.interaction.LiveContentType) Enum.valueOf(com.yunke.live.interaction.LiveContentType, p1));
    }

    public static com.yunke.live.interaction.LiveContentType[] values()
    {
        return ((com.yunke.live.interaction.LiveContentType[]) com.yunke.live.interaction.LiveContentType.$VALUES.clone());
    }
}
