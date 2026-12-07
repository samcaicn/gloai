package com.yunke.api.live.model;
public final enum class ScaleType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.live.model.ScaleType[] $VALUES;
    public static final enum com.yunke.api.live.model.ScaleType CROP_FILL_COMPOSITION;
    public static final enum com.yunke.api.live.model.ScaleType FILL_COMPOSITION;
    public static final enum com.yunke.api.live.model.ScaleType NONE;
    public static final enum com.yunke.api.live.model.ScaleType ORIGINAL;
    public static final enum com.yunke.api.live.model.ScaleType PIP_TYPE;
    public static final enum com.yunke.api.live.model.ScaleType VIDEO_SCALE_TYPE;

    private static final synthetic com.yunke.api.live.model.ScaleType[] $values()
    {
        com.yunke.api.live.model.ScaleType v2 = com.yunke.api.live.model.ScaleType.FILL_COMPOSITION;
        com.yunke.api.live.model.ScaleType v4 = com.yunke.api.live.model.ScaleType.VIDEO_SCALE_TYPE;
        return new com.yunke.api.live.model.ScaleType[] {com.yunke.api.live.model.ScaleType.NONE, com.yunke.api.live.model.ScaleType.PIP_TYPE});
    }

    static ScaleType()
    {
        com.yunke.api.live.model.ScaleType.NONE = new com.yunke.api.live.model.ScaleType("NONE", 0);
        com.yunke.api.live.model.ScaleType.ORIGINAL = new com.yunke.api.live.model.ScaleType("ORIGINAL", 1);
        com.yunke.api.live.model.ScaleType.FILL_COMPOSITION = new com.yunke.api.live.model.ScaleType("FILL_COMPOSITION", 2);
        com.yunke.api.live.model.ScaleType.CROP_FILL_COMPOSITION = new com.yunke.api.live.model.ScaleType("CROP_FILL_COMPOSITION", 3);
        com.yunke.api.live.model.ScaleType.VIDEO_SCALE_TYPE = new com.yunke.api.live.model.ScaleType("VIDEO_SCALE_TYPE", 4);
        com.yunke.api.live.model.ScaleType.PIP_TYPE = new com.yunke.api.live.model.ScaleType("PIP_TYPE", 5);
        kotlin.enums.a v0_10 = com.yunke.api.live.model.ScaleType.$values();
        com.yunke.api.live.model.ScaleType.$VALUES = v0_10;
        com.yunke.api.live.model.ScaleType.$ENTRIES = kotlin.enums.b.a(v0_10);
        return;
    }

    private ScaleType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.live.model.ScaleType.$ENTRIES;
    }

    public static com.yunke.api.live.model.ScaleType valueOf(String p1)
    {
        return ((com.yunke.api.live.model.ScaleType) Enum.valueOf(com.yunke.api.live.model.ScaleType, p1));
    }

    public static com.yunke.api.live.model.ScaleType[] values()
    {
        return ((com.yunke.api.live.model.ScaleType[]) com.yunke.api.live.model.ScaleType.$VALUES.clone());
    }
}
