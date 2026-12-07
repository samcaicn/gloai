package com.yunke.aioutbound.bean;
public final enum class CustomerTypeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.aioutbound.bean.CustomerTypeEnum[] $VALUES;
    public static final enum com.yunke.aioutbound.bean.CustomerTypeEnum LIST;
    public static final enum com.yunke.aioutbound.bean.CustomerTypeEnum TOP;

    private static final synthetic com.yunke.aioutbound.bean.CustomerTypeEnum[] $values()
    {
        return new com.yunke.aioutbound.bean.CustomerTypeEnum[] {com.yunke.aioutbound.bean.CustomerTypeEnum.TOP, com.yunke.aioutbound.bean.CustomerTypeEnum.LIST});
    }

    static CustomerTypeEnum()
    {
        com.yunke.aioutbound.bean.CustomerTypeEnum.TOP = new com.yunke.aioutbound.bean.CustomerTypeEnum("TOP", 0);
        com.yunke.aioutbound.bean.CustomerTypeEnum.LIST = new com.yunke.aioutbound.bean.CustomerTypeEnum("LIST", 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.aioutbound.bean.CustomerTypeEnum.$values();
        com.yunke.aioutbound.bean.CustomerTypeEnum.$VALUES = v0_1;
        com.yunke.aioutbound.bean.CustomerTypeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private CustomerTypeEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.aioutbound.bean.CustomerTypeEnum.$ENTRIES;
    }

    public static com.yunke.aioutbound.bean.CustomerTypeEnum valueOf(String p1)
    {
        return ((com.yunke.aioutbound.bean.CustomerTypeEnum) Enum.valueOf(com.yunke.aioutbound.bean.CustomerTypeEnum, p1));
    }

    public static com.yunke.aioutbound.bean.CustomerTypeEnum[] values()
    {
        return ((com.yunke.aioutbound.bean.CustomerTypeEnum[]) com.yunke.aioutbound.bean.CustomerTypeEnum.$VALUES.clone());
    }
}
