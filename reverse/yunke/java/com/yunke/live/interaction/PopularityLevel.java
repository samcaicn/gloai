package com.yunke.live.interaction;
public final enum class PopularityLevel extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.live.interaction.PopularityLevel[] $VALUES;
    public static final enum com.yunke.live.interaction.PopularityLevel COLD;
    public static final enum com.yunke.live.interaction.PopularityLevel HIGH;
    public static final enum com.yunke.live.interaction.PopularityLevel LOW;
    public static final enum com.yunke.live.interaction.PopularityLevel MEDIUM;

    private static final synthetic com.yunke.live.interaction.PopularityLevel[] $values()
    {
        return new com.yunke.live.interaction.PopularityLevel[] {com.yunke.live.interaction.PopularityLevel.COLD, com.yunke.live.interaction.PopularityLevel.LOW, com.yunke.live.interaction.PopularityLevel.MEDIUM, com.yunke.live.interaction.PopularityLevel.HIGH});
    }

    static PopularityLevel()
    {
        com.yunke.live.interaction.PopularityLevel.COLD = new com.yunke.live.interaction.PopularityLevel("COLD", 0);
        com.yunke.live.interaction.PopularityLevel.LOW = new com.yunke.live.interaction.PopularityLevel("LOW", 1);
        com.yunke.live.interaction.PopularityLevel.MEDIUM = new com.yunke.live.interaction.PopularityLevel("MEDIUM", 2);
        com.yunke.live.interaction.PopularityLevel.HIGH = new com.yunke.live.interaction.PopularityLevel("HIGH", 3);
        kotlin.enums.a v0_5 = com.yunke.live.interaction.PopularityLevel.$values();
        com.yunke.live.interaction.PopularityLevel.$VALUES = v0_5;
        com.yunke.live.interaction.PopularityLevel.$ENTRIES = kotlin.enums.b.a(v0_5);
        return;
    }

    private PopularityLevel(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.live.interaction.PopularityLevel.$ENTRIES;
    }

    public static com.yunke.live.interaction.PopularityLevel valueOf(String p1)
    {
        return ((com.yunke.live.interaction.PopularityLevel) Enum.valueOf(com.yunke.live.interaction.PopularityLevel, p1));
    }

    public static com.yunke.live.interaction.PopularityLevel[] values()
    {
        return ((com.yunke.live.interaction.PopularityLevel[]) com.yunke.live.interaction.PopularityLevel.$VALUES.clone());
    }
}
