package com.yunke.aioutbound.bean;
public final enum class AITaskStatusEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.aioutbound.bean.AITaskStatusEnum[] $VALUES;
    public static final enum com.yunke.aioutbound.bean.AITaskStatusEnum CURRENT;
    public static final enum com.yunke.aioutbound.bean.AITaskStatusEnum DIALED;
    public static final enum com.yunke.aioutbound.bean.AITaskStatusEnum NEXT;
    public static final enum com.yunke.aioutbound.bean.AITaskStatusEnum NOT_DIALED;

    private static final synthetic com.yunke.aioutbound.bean.AITaskStatusEnum[] $values()
    {
        return new com.yunke.aioutbound.bean.AITaskStatusEnum[] {com.yunke.aioutbound.bean.AITaskStatusEnum.NOT_DIALED, com.yunke.aioutbound.bean.AITaskStatusEnum.NEXT, com.yunke.aioutbound.bean.AITaskStatusEnum.DIALED, com.yunke.aioutbound.bean.AITaskStatusEnum.CURRENT});
    }

    static AITaskStatusEnum()
    {
        com.yunke.aioutbound.bean.AITaskStatusEnum.NOT_DIALED = new com.yunke.aioutbound.bean.AITaskStatusEnum("NOT_DIALED", 0);
        com.yunke.aioutbound.bean.AITaskStatusEnum.NEXT = new com.yunke.aioutbound.bean.AITaskStatusEnum("NEXT", 1);
        com.yunke.aioutbound.bean.AITaskStatusEnum.DIALED = new com.yunke.aioutbound.bean.AITaskStatusEnum("DIALED", 2);
        com.yunke.aioutbound.bean.AITaskStatusEnum.CURRENT = new com.yunke.aioutbound.bean.AITaskStatusEnum("CURRENT", 3);
        kotlin.enums.EnumEntries v0_5 = com.yunke.aioutbound.bean.AITaskStatusEnum.$values();
        com.yunke.aioutbound.bean.AITaskStatusEnum.$VALUES = v0_5;
        com.yunke.aioutbound.bean.AITaskStatusEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_5);
        return;
    }

    private AITaskStatusEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.aioutbound.bean.AITaskStatusEnum.$ENTRIES;
    }

    public static com.yunke.aioutbound.bean.AITaskStatusEnum valueOf(String p1)
    {
        return ((com.yunke.aioutbound.bean.AITaskStatusEnum) Enum.valueOf(com.yunke.aioutbound.bean.AITaskStatusEnum, p1));
    }

    public static com.yunke.aioutbound.bean.AITaskStatusEnum[] values()
    {
        return ((com.yunke.aioutbound.bean.AITaskStatusEnum[]) com.yunke.aioutbound.bean.AITaskStatusEnum.$VALUES.clone());
    }
}
