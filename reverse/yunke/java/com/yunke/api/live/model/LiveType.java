package com.yunke.api.live.model;
public final enum class LiveType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.live.model.LiveType[] $VALUES;
    public static final enum com.yunke.api.live.model.LiveType LIVE_ACTION;
    public static final enum com.yunke.api.live.model.LiveType LIVE_DIGITAL;
    public static final enum com.yunke.api.live.model.LiveType LIVE_GREEN;
    public static final enum com.yunke.api.live.model.LiveType LIVE_MIX;
    public static final enum com.yunke.api.live.model.LiveType LIVE_STUDIO;
    public static final enum com.yunke.api.live.model.LiveType LIVE_VIDEO;
    private final int value;

    private static final synthetic com.yunke.api.live.model.LiveType[] $values()
    {
        com.yunke.api.live.model.LiveType v2 = com.yunke.api.live.model.LiveType.LIVE_MIX;
        com.yunke.api.live.model.LiveType v4 = com.yunke.api.live.model.LiveType.LIVE_DIGITAL;
        return new com.yunke.api.live.model.LiveType[] {com.yunke.api.live.model.LiveType.LIVE_VIDEO, com.yunke.api.live.model.LiveType.LIVE_STUDIO});
    }

    static LiveType()
    {
        com.yunke.api.live.model.LiveType.LIVE_VIDEO = new com.yunke.api.live.model.LiveType("LIVE_VIDEO", 0, 1);
        com.yunke.api.live.model.LiveType.LIVE_ACTION = new com.yunke.api.live.model.LiveType("LIVE_ACTION", 1, 2);
        com.yunke.api.live.model.LiveType.LIVE_MIX = new com.yunke.api.live.model.LiveType("LIVE_MIX", 2, 3);
        com.yunke.api.live.model.LiveType.LIVE_GREEN = new com.yunke.api.live.model.LiveType("LIVE_GREEN", 3, 4);
        com.yunke.api.live.model.LiveType.LIVE_DIGITAL = new com.yunke.api.live.model.LiveType("LIVE_DIGITAL", 4, 5);
        com.yunke.api.live.model.LiveType.LIVE_STUDIO = new com.yunke.api.live.model.LiveType("LIVE_STUDIO", 5, 6);
        kotlin.enums.a v0_9 = com.yunke.api.live.model.LiveType.$values();
        com.yunke.api.live.model.LiveType.$VALUES = v0_9;
        com.yunke.api.live.model.LiveType.$ENTRIES = kotlin.enums.b.a(v0_9);
        return;
    }

    private LiveType(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.value = p3;
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.live.model.LiveType.$ENTRIES;
    }

    public static com.yunke.api.live.model.LiveType valueOf(String p1)
    {
        return ((com.yunke.api.live.model.LiveType) Enum.valueOf(com.yunke.api.live.model.LiveType, p1));
    }

    public static com.yunke.api.live.model.LiveType[] values()
    {
        return ((com.yunke.api.live.model.LiveType[]) com.yunke.api.live.model.LiveType.$VALUES.clone());
    }

    public final int getValue()
    {
        return this.value;
    }
}
