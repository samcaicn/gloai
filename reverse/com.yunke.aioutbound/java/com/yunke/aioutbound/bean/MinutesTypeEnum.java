package com.yunke.aioutbound.bean;
public final enum class MinutesTypeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.aioutbound.bean.MinutesTypeEnum[] $VALUES;
    public static final enum com.yunke.aioutbound.bean.MinutesTypeEnum CONSUMPTION;
    public static final enum com.yunke.aioutbound.bean.MinutesTypeEnum RECHARGE;
    private final int type;

    private static final synthetic com.yunke.aioutbound.bean.MinutesTypeEnum[] $values()
    {
        return new com.yunke.aioutbound.bean.MinutesTypeEnum[] {com.yunke.aioutbound.bean.MinutesTypeEnum.CONSUMPTION, com.yunke.aioutbound.bean.MinutesTypeEnum.RECHARGE});
    }

    static MinutesTypeEnum()
    {
        com.yunke.aioutbound.bean.MinutesTypeEnum.CONSUMPTION = new com.yunke.aioutbound.bean.MinutesTypeEnum("CONSUMPTION", 0, 1);
        com.yunke.aioutbound.bean.MinutesTypeEnum.RECHARGE = new com.yunke.aioutbound.bean.MinutesTypeEnum("RECHARGE", 1, 2);
        kotlin.enums.EnumEntries v0_1 = com.yunke.aioutbound.bean.MinutesTypeEnum.$values();
        com.yunke.aioutbound.bean.MinutesTypeEnum.$VALUES = v0_1;
        com.yunke.aioutbound.bean.MinutesTypeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private MinutesTypeEnum(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.aioutbound.bean.MinutesTypeEnum.$ENTRIES;
    }

    public static com.yunke.aioutbound.bean.MinutesTypeEnum valueOf(String p1)
    {
        return ((com.yunke.aioutbound.bean.MinutesTypeEnum) Enum.valueOf(com.yunke.aioutbound.bean.MinutesTypeEnum, p1));
    }

    public static com.yunke.aioutbound.bean.MinutesTypeEnum[] values()
    {
        return ((com.yunke.aioutbound.bean.MinutesTypeEnum[]) com.yunke.aioutbound.bean.MinutesTypeEnum.$VALUES.clone());
    }

    public final int getType()
    {
        return this.type;
    }
}
