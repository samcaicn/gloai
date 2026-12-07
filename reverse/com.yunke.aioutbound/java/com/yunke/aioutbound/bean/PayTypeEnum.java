package com.yunke.aioutbound.bean;
public final enum class PayTypeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.aioutbound.bean.PayTypeEnum[] $VALUES;
    public static final enum com.yunke.aioutbound.bean.PayTypeEnum ALI;
    public static final enum com.yunke.aioutbound.bean.PayTypeEnum SCAN;
    public static final enum com.yunke.aioutbound.bean.PayTypeEnum WX;
    private final int type;

    private static final synthetic com.yunke.aioutbound.bean.PayTypeEnum[] $values()
    {
        return new com.yunke.aioutbound.bean.PayTypeEnum[] {com.yunke.aioutbound.bean.PayTypeEnum.WX, com.yunke.aioutbound.bean.PayTypeEnum.ALI, com.yunke.aioutbound.bean.PayTypeEnum.SCAN});
    }

    static PayTypeEnum()
    {
        com.yunke.aioutbound.bean.PayTypeEnum.WX = new com.yunke.aioutbound.bean.PayTypeEnum("WX", 0, 1);
        com.yunke.aioutbound.bean.PayTypeEnum.ALI = new com.yunke.aioutbound.bean.PayTypeEnum("ALI", 1, 2);
        com.yunke.aioutbound.bean.PayTypeEnum.SCAN = new com.yunke.aioutbound.bean.PayTypeEnum("SCAN", 2, 3);
        kotlin.enums.EnumEntries v0_3 = com.yunke.aioutbound.bean.PayTypeEnum.$values();
        com.yunke.aioutbound.bean.PayTypeEnum.$VALUES = v0_3;
        com.yunke.aioutbound.bean.PayTypeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_3);
        return;
    }

    private PayTypeEnum(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.aioutbound.bean.PayTypeEnum.$ENTRIES;
    }

    public static com.yunke.aioutbound.bean.PayTypeEnum valueOf(String p1)
    {
        return ((com.yunke.aioutbound.bean.PayTypeEnum) Enum.valueOf(com.yunke.aioutbound.bean.PayTypeEnum, p1));
    }

    public static com.yunke.aioutbound.bean.PayTypeEnum[] values()
    {
        return ((com.yunke.aioutbound.bean.PayTypeEnum[]) com.yunke.aioutbound.bean.PayTypeEnum.$VALUES.clone());
    }

    public final int getType()
    {
        return this.type;
    }
}
