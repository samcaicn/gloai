package com.yunke.api.live.model;
public final enum class GreenMattingType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.live.model.GreenMattingType[] $VALUES;
    public static final enum com.yunke.api.live.model.GreenMattingType BLUE_MATTING;
    public static final enum com.yunke.api.live.model.GreenMattingType GREEN_MATTING;
    public static final enum com.yunke.api.live.model.GreenMattingType NONE;
    public static final enum com.yunke.api.live.model.GreenMattingType RED_MATTING;

    private static final synthetic com.yunke.api.live.model.GreenMattingType[] $values()
    {
        return new com.yunke.api.live.model.GreenMattingType[] {com.yunke.api.live.model.GreenMattingType.NONE, com.yunke.api.live.model.GreenMattingType.GREEN_MATTING, com.yunke.api.live.model.GreenMattingType.BLUE_MATTING, com.yunke.api.live.model.GreenMattingType.RED_MATTING});
    }

    static GreenMattingType()
    {
        com.yunke.api.live.model.GreenMattingType.NONE = new com.yunke.api.live.model.GreenMattingType("NONE", 0, 0);
        com.yunke.api.live.model.GreenMattingType.GREEN_MATTING = new com.yunke.api.live.model.GreenMattingType("GREEN_MATTING", 1, 1);
        com.yunke.api.live.model.GreenMattingType.BLUE_MATTING = new com.yunke.api.live.model.GreenMattingType("BLUE_MATTING", 2, 2);
        com.yunke.api.live.model.GreenMattingType.RED_MATTING = new com.yunke.api.live.model.GreenMattingType("RED_MATTING", 3, 3);
        kotlin.enums.a v0_5 = com.yunke.api.live.model.GreenMattingType.$values();
        com.yunke.api.live.model.GreenMattingType.$VALUES = v0_5;
        com.yunke.api.live.model.GreenMattingType.$ENTRIES = kotlin.enums.b.a(v0_5);
        return;
    }

    private GreenMattingType(String p1, int p2, int p3)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.live.model.GreenMattingType.$ENTRIES;
    }

    public static com.yunke.api.live.model.GreenMattingType valueOf(String p1)
    {
        return ((com.yunke.api.live.model.GreenMattingType) Enum.valueOf(com.yunke.api.live.model.GreenMattingType, p1));
    }

    public static com.yunke.api.live.model.GreenMattingType[] values()
    {
        return ((com.yunke.api.live.model.GreenMattingType[]) com.yunke.api.live.model.GreenMattingType.$VALUES.clone());
    }
}
