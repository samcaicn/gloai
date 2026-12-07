package com.yunke.repository.entity;
public final enum class FunctionalFrequencyType extends java.lang.Enum {
    private static final synthetic com.yunke.repository.entity.FunctionalFrequencyType[] $VALUES;
    public static final enum com.yunke.repository.entity.FunctionalFrequencyType ADD_FRIEND;
    public static final enum com.yunke.repository.entity.FunctionalFrequencyType ASS_FRIEND;
    public static final enum com.yunke.repository.entity.FunctionalFrequencyType AUTO_VERIFY;
    public static final enum com.yunke.repository.entity.FunctionalFrequencyType BATCH_MSG;
    public static final enum com.yunke.repository.entity.FunctionalFrequencyType SNS_LIKE;
    public static final enum com.yunke.repository.entity.FunctionalFrequencyType WXZ_FUNCTIONAL;

    private static final synthetic com.yunke.repository.entity.FunctionalFrequencyType[] $values()
    {
        com.yunke.repository.entity.FunctionalFrequencyType v2 = com.yunke.repository.entity.FunctionalFrequencyType.AUTO_VERIFY;
        com.yunke.repository.entity.FunctionalFrequencyType v4 = com.yunke.repository.entity.FunctionalFrequencyType.ASS_FRIEND;
        return new com.yunke.repository.entity.FunctionalFrequencyType[] {com.yunke.repository.entity.FunctionalFrequencyType.WXZ_FUNCTIONAL, com.yunke.repository.entity.FunctionalFrequencyType.SNS_LIKE});
    }

    static FunctionalFrequencyType()
    {
        com.yunke.repository.entity.FunctionalFrequencyType.WXZ_FUNCTIONAL = new com.yunke.repository.entity.FunctionalFrequencyType("WXZ_FUNCTIONAL", 0);
        com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND = new com.yunke.repository.entity.FunctionalFrequencyType("ADD_FRIEND", 1);
        com.yunke.repository.entity.FunctionalFrequencyType.AUTO_VERIFY = new com.yunke.repository.entity.FunctionalFrequencyType("AUTO_VERIFY", 2);
        com.yunke.repository.entity.FunctionalFrequencyType.BATCH_MSG = new com.yunke.repository.entity.FunctionalFrequencyType("BATCH_MSG", 3);
        com.yunke.repository.entity.FunctionalFrequencyType.ASS_FRIEND = new com.yunke.repository.entity.FunctionalFrequencyType("ASS_FRIEND", 4);
        com.yunke.repository.entity.FunctionalFrequencyType.SNS_LIKE = new com.yunke.repository.entity.FunctionalFrequencyType("SNS_LIKE", 5);
        com.yunke.repository.entity.FunctionalFrequencyType.$VALUES = com.yunke.repository.entity.FunctionalFrequencyType.$values();
        return;
    }

    private FunctionalFrequencyType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static com.yunke.repository.entity.FunctionalFrequencyType valueOf(String p1)
    {
        return ((com.yunke.repository.entity.FunctionalFrequencyType) Enum.valueOf(com.yunke.repository.entity.FunctionalFrequencyType, p1));
    }

    public static com.yunke.repository.entity.FunctionalFrequencyType[] values()
    {
        return ((com.yunke.repository.entity.FunctionalFrequencyType[]) com.yunke.repository.entity.FunctionalFrequencyType.$VALUES.clone());
    }
}
