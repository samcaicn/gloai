package com.yunke.aioutbound.bean;
public final enum class ClueTypeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.aioutbound.bean.ClueTypeEnum[] $VALUES;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum ALL_EMPLOYEE;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum ALL_HIGH_SEAS;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum CLUE_USER_IDS;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum CREATE_USER;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum HIGH_INTENTION;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum INTERESTED_EMPLOYEE;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum INTERESTED_HIGH_SEAS;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum INTERESTED_LEADS;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum LOW_INTENTION;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum MEDIUM_INTENTION;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum NO_INTENTIONAL_CLUE;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum OTHER_CLUES;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum UNCLEAR_INTENTION;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum UNINTERESTED_EMPLOYEE;
    public static final enum com.yunke.aioutbound.bean.ClueTypeEnum UNINTERESTED_HIGH_SEAS;
    private final int type;

    private static final synthetic com.yunke.aioutbound.bean.ClueTypeEnum[] $values()
    {
        com.yunke.aioutbound.bean.ClueTypeEnum v2 = com.yunke.aioutbound.bean.ClueTypeEnum.OTHER_CLUES;
        com.yunke.aioutbound.bean.ClueTypeEnum v4 = com.yunke.aioutbound.bean.ClueTypeEnum.CREATE_USER;
        com.yunke.aioutbound.bean.ClueTypeEnum v6 = com.yunke.aioutbound.bean.ClueTypeEnum.UNCLEAR_INTENTION;
        com.yunke.aioutbound.bean.ClueTypeEnum v8 = com.yunke.aioutbound.bean.ClueTypeEnum.MEDIUM_INTENTION;
        com.yunke.aioutbound.bean.ClueTypeEnum v10 = com.yunke.aioutbound.bean.ClueTypeEnum.ALL_EMPLOYEE;
        com.yunke.aioutbound.bean.ClueTypeEnum v12 = com.yunke.aioutbound.bean.ClueTypeEnum.UNINTERESTED_HIGH_SEAS;
        return new com.yunke.aioutbound.bean.ClueTypeEnum[] {com.yunke.aioutbound.bean.ClueTypeEnum.HIGH_INTENTION, com.yunke.aioutbound.bean.ClueTypeEnum.UNINTERESTED_EMPLOYEE});
    }

    static ClueTypeEnum()
    {
        com.yunke.aioutbound.bean.ClueTypeEnum.HIGH_INTENTION = new com.yunke.aioutbound.bean.ClueTypeEnum("HIGH_INTENTION", 0, 1);
        com.yunke.aioutbound.bean.ClueTypeEnum.NO_INTENTIONAL_CLUE = new com.yunke.aioutbound.bean.ClueTypeEnum("NO_INTENTIONAL_CLUE", 1, 2);
        com.yunke.aioutbound.bean.ClueTypeEnum.OTHER_CLUES = new com.yunke.aioutbound.bean.ClueTypeEnum("OTHER_CLUES", 2, 3);
        com.yunke.aioutbound.bean.ClueTypeEnum.CLUE_USER_IDS = new com.yunke.aioutbound.bean.ClueTypeEnum("CLUE_USER_IDS", 3, 4);
        com.yunke.aioutbound.bean.ClueTypeEnum.CREATE_USER = new com.yunke.aioutbound.bean.ClueTypeEnum("CREATE_USER", 4, 5);
        com.yunke.aioutbound.bean.ClueTypeEnum.INTERESTED_HIGH_SEAS = new com.yunke.aioutbound.bean.ClueTypeEnum("INTERESTED_HIGH_SEAS", 5, 6);
        com.yunke.aioutbound.bean.ClueTypeEnum.UNCLEAR_INTENTION = new com.yunke.aioutbound.bean.ClueTypeEnum("UNCLEAR_INTENTION", 6, 7);
        com.yunke.aioutbound.bean.ClueTypeEnum.ALL_HIGH_SEAS = new com.yunke.aioutbound.bean.ClueTypeEnum("ALL_HIGH_SEAS", 7, 8);
        com.yunke.aioutbound.bean.ClueTypeEnum.MEDIUM_INTENTION = new com.yunke.aioutbound.bean.ClueTypeEnum("MEDIUM_INTENTION", 8, 9);
        com.yunke.aioutbound.bean.ClueTypeEnum.LOW_INTENTION = new com.yunke.aioutbound.bean.ClueTypeEnum("LOW_INTENTION", 9, 10);
        com.yunke.aioutbound.bean.ClueTypeEnum.ALL_EMPLOYEE = new com.yunke.aioutbound.bean.ClueTypeEnum("ALL_EMPLOYEE", 10, 11);
        com.yunke.aioutbound.bean.ClueTypeEnum.INTERESTED_LEADS = new com.yunke.aioutbound.bean.ClueTypeEnum("INTERESTED_LEADS", 11, 1);
        com.yunke.aioutbound.bean.ClueTypeEnum.UNINTERESTED_HIGH_SEAS = new com.yunke.aioutbound.bean.ClueTypeEnum("UNINTERESTED_HIGH_SEAS", 12, 7);
        com.yunke.aioutbound.bean.ClueTypeEnum.INTERESTED_EMPLOYEE = new com.yunke.aioutbound.bean.ClueTypeEnum("INTERESTED_EMPLOYEE", 13, 9);
        com.yunke.aioutbound.bean.ClueTypeEnum.UNINTERESTED_EMPLOYEE = new com.yunke.aioutbound.bean.ClueTypeEnum("UNINTERESTED_EMPLOYEE", 14, 10);
        kotlin.enums.EnumEntries v0_29 = com.yunke.aioutbound.bean.ClueTypeEnum.$values();
        com.yunke.aioutbound.bean.ClueTypeEnum.$VALUES = v0_29;
        com.yunke.aioutbound.bean.ClueTypeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_29);
        return;
    }

    private ClueTypeEnum(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.aioutbound.bean.ClueTypeEnum.$ENTRIES;
    }

    public static com.yunke.aioutbound.bean.ClueTypeEnum valueOf(String p1)
    {
        return ((com.yunke.aioutbound.bean.ClueTypeEnum) Enum.valueOf(com.yunke.aioutbound.bean.ClueTypeEnum, p1));
    }

    public static com.yunke.aioutbound.bean.ClueTypeEnum[] values()
    {
        return ((com.yunke.aioutbound.bean.ClueTypeEnum[]) com.yunke.aioutbound.bean.ClueTypeEnum.$VALUES.clone());
    }

    public final int getType()
    {
        return this.type;
    }
}
