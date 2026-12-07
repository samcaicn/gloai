package com.yunke.api.live.model;
public final enum class RatioType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.live.model.RatioType[] $VALUES;
    public static final enum com.yunke.api.live.model.RatioType RATIO_16_9;
    public static final enum com.yunke.api.live.model.RatioType RATIO_4_3;
    public static final enum com.yunke.api.live.model.RatioType RATIO_SOURCE;

    private static final synthetic com.yunke.api.live.model.RatioType[] $values()
    {
        return new com.yunke.api.live.model.RatioType[] {com.yunke.api.live.model.RatioType.RATIO_SOURCE, com.yunke.api.live.model.RatioType.RATIO_4_3, com.yunke.api.live.model.RatioType.RATIO_16_9});
    }

    static RatioType()
    {
        com.yunke.api.live.model.RatioType.RATIO_SOURCE = new com.yunke.api.live.model.RatioType("RATIO_SOURCE", 0);
        com.yunke.api.live.model.RatioType.RATIO_4_3 = new com.yunke.api.live.model.RatioType("RATIO_4_3", 1);
        com.yunke.api.live.model.RatioType.RATIO_16_9 = new com.yunke.api.live.model.RatioType("RATIO_16_9", 2);
        kotlin.enums.a v0_3 = com.yunke.api.live.model.RatioType.$values();
        com.yunke.api.live.model.RatioType.$VALUES = v0_3;
        com.yunke.api.live.model.RatioType.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private RatioType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.live.model.RatioType.$ENTRIES;
    }

    public static com.yunke.api.live.model.RatioType valueOf(String p1)
    {
        return ((com.yunke.api.live.model.RatioType) Enum.valueOf(com.yunke.api.live.model.RatioType, p1));
    }

    public static com.yunke.api.live.model.RatioType[] values()
    {
        return ((com.yunke.api.live.model.RatioType[]) com.yunke.api.live.model.RatioType.$VALUES.clone());
    }
}
