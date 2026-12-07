package com.yunke.api.live.model;
public final enum class DataSizeType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.live.model.DataSizeType[] $VALUES;
    public static final enum com.yunke.api.live.model.DataSizeType TYPE_1080P;
    public static final enum com.yunke.api.live.model.DataSizeType TYPE_640P;
    public static final enum com.yunke.api.live.model.DataSizeType TYPE_720P;
    public static final enum com.yunke.api.live.model.DataSizeType TYPE_FULL;

    private static final synthetic com.yunke.api.live.model.DataSizeType[] $values()
    {
        return new com.yunke.api.live.model.DataSizeType[] {com.yunke.api.live.model.DataSizeType.TYPE_640P, com.yunke.api.live.model.DataSizeType.TYPE_720P, com.yunke.api.live.model.DataSizeType.TYPE_1080P, com.yunke.api.live.model.DataSizeType.TYPE_FULL});
    }

    static DataSizeType()
    {
        com.yunke.api.live.model.DataSizeType.TYPE_640P = new com.yunke.api.live.model.DataSizeType("TYPE_640P", 0);
        com.yunke.api.live.model.DataSizeType.TYPE_720P = new com.yunke.api.live.model.DataSizeType("TYPE_720P", 1);
        com.yunke.api.live.model.DataSizeType.TYPE_1080P = new com.yunke.api.live.model.DataSizeType("TYPE_1080P", 2);
        com.yunke.api.live.model.DataSizeType.TYPE_FULL = new com.yunke.api.live.model.DataSizeType("TYPE_FULL", 3);
        kotlin.enums.a v0_5 = com.yunke.api.live.model.DataSizeType.$values();
        com.yunke.api.live.model.DataSizeType.$VALUES = v0_5;
        com.yunke.api.live.model.DataSizeType.$ENTRIES = kotlin.enums.b.a(v0_5);
        return;
    }

    private DataSizeType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.live.model.DataSizeType.$ENTRIES;
    }

    public static com.yunke.api.live.model.DataSizeType valueOf(String p1)
    {
        return ((com.yunke.api.live.model.DataSizeType) Enum.valueOf(com.yunke.api.live.model.DataSizeType, p1));
    }

    public static com.yunke.api.live.model.DataSizeType[] values()
    {
        return ((com.yunke.api.live.model.DataSizeType[]) com.yunke.api.live.model.DataSizeType.$VALUES.clone());
    }
}
