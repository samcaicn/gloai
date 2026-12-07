package com.yunke.live.interaction;
public final enum class FilterStrength extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.live.interaction.FilterStrength[] $VALUES;
    public static final enum com.yunke.live.interaction.FilterStrength LENIENT;
    public static final enum com.yunke.live.interaction.FilterStrength MODERATE;
    public static final enum com.yunke.live.interaction.FilterStrength STRICT;

    private static final synthetic com.yunke.live.interaction.FilterStrength[] $values()
    {
        return new com.yunke.live.interaction.FilterStrength[] {com.yunke.live.interaction.FilterStrength.LENIENT, com.yunke.live.interaction.FilterStrength.MODERATE, com.yunke.live.interaction.FilterStrength.STRICT});
    }

    static FilterStrength()
    {
        com.yunke.live.interaction.FilterStrength.LENIENT = new com.yunke.live.interaction.FilterStrength("LENIENT", 0);
        com.yunke.live.interaction.FilterStrength.MODERATE = new com.yunke.live.interaction.FilterStrength("MODERATE", 1);
        com.yunke.live.interaction.FilterStrength.STRICT = new com.yunke.live.interaction.FilterStrength("STRICT", 2);
        kotlin.enums.a v0_3 = com.yunke.live.interaction.FilterStrength.$values();
        com.yunke.live.interaction.FilterStrength.$VALUES = v0_3;
        com.yunke.live.interaction.FilterStrength.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private FilterStrength(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.live.interaction.FilterStrength.$ENTRIES;
    }

    public static com.yunke.live.interaction.FilterStrength valueOf(String p1)
    {
        return ((com.yunke.live.interaction.FilterStrength) Enum.valueOf(com.yunke.live.interaction.FilterStrength, p1));
    }

    public static com.yunke.live.interaction.FilterStrength[] values()
    {
        return ((com.yunke.live.interaction.FilterStrength[]) com.yunke.live.interaction.FilterStrength.$VALUES.clone());
    }
}
