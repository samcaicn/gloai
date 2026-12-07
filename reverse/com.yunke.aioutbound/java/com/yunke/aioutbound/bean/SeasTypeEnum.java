package com.yunke.aioutbound.bean;
public final enum class SeasTypeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.aioutbound.bean.SeasTypeEnum[] $VALUES;
    public static final enum com.yunke.aioutbound.bean.SeasTypeEnum EMPLOYEES;
    public static final enum com.yunke.aioutbound.bean.SeasTypeEnum HIGH_SEAS;
    public static final enum com.yunke.aioutbound.bean.SeasTypeEnum NO_ALLOCATE;
    private final int type;

    private static final synthetic com.yunke.aioutbound.bean.SeasTypeEnum[] $values()
    {
        return new com.yunke.aioutbound.bean.SeasTypeEnum[] {com.yunke.aioutbound.bean.SeasTypeEnum.HIGH_SEAS, com.yunke.aioutbound.bean.SeasTypeEnum.EMPLOYEES, com.yunke.aioutbound.bean.SeasTypeEnum.NO_ALLOCATE});
    }

    static SeasTypeEnum()
    {
        com.yunke.aioutbound.bean.SeasTypeEnum.HIGH_SEAS = new com.yunke.aioutbound.bean.SeasTypeEnum("HIGH_SEAS", 0, 1);
        com.yunke.aioutbound.bean.SeasTypeEnum.EMPLOYEES = new com.yunke.aioutbound.bean.SeasTypeEnum("EMPLOYEES", 1, 2);
        com.yunke.aioutbound.bean.SeasTypeEnum.NO_ALLOCATE = new com.yunke.aioutbound.bean.SeasTypeEnum("NO_ALLOCATE", 2, 3);
        kotlin.enums.EnumEntries v0_3 = com.yunke.aioutbound.bean.SeasTypeEnum.$values();
        com.yunke.aioutbound.bean.SeasTypeEnum.$VALUES = v0_3;
        com.yunke.aioutbound.bean.SeasTypeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_3);
        return;
    }

    private SeasTypeEnum(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.aioutbound.bean.SeasTypeEnum.$ENTRIES;
    }

    public static com.yunke.aioutbound.bean.SeasTypeEnum valueOf(String p1)
    {
        return ((com.yunke.aioutbound.bean.SeasTypeEnum) Enum.valueOf(com.yunke.aioutbound.bean.SeasTypeEnum, p1));
    }

    public static com.yunke.aioutbound.bean.SeasTypeEnum[] values()
    {
        return ((com.yunke.aioutbound.bean.SeasTypeEnum[]) com.yunke.aioutbound.bean.SeasTypeEnum.$VALUES.clone());
    }

    public final int getType()
    {
        return this.type;
    }
}
