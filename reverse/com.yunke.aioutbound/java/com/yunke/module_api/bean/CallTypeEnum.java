package com.yunke.module_api.bean;
public final enum class CallTypeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.CallTypeEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.CallTypeEnum CALL_IN;
    public static final enum com.yunke.module_api.bean.CallTypeEnum CALL_OUT;
    public static final enum com.yunke.module_api.bean.CallTypeEnum COMMON;
    private final int type;

    private static final synthetic com.yunke.module_api.bean.CallTypeEnum[] $values()
    {
        return new com.yunke.module_api.bean.CallTypeEnum[] {com.yunke.module_api.bean.CallTypeEnum.CALL_OUT, com.yunke.module_api.bean.CallTypeEnum.CALL_IN, com.yunke.module_api.bean.CallTypeEnum.COMMON});
    }

    static CallTypeEnum()
    {
        com.yunke.module_api.bean.CallTypeEnum.CALL_OUT = new com.yunke.module_api.bean.CallTypeEnum("CALL_OUT", 0, 1);
        com.yunke.module_api.bean.CallTypeEnum.CALL_IN = new com.yunke.module_api.bean.CallTypeEnum("CALL_IN", 1, 2);
        com.yunke.module_api.bean.CallTypeEnum.COMMON = new com.yunke.module_api.bean.CallTypeEnum("COMMON", 2, 0);
        kotlin.enums.EnumEntries v0_3 = com.yunke.module_api.bean.CallTypeEnum.$values();
        com.yunke.module_api.bean.CallTypeEnum.$VALUES = v0_3;
        com.yunke.module_api.bean.CallTypeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_3);
        return;
    }

    private CallTypeEnum(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.CallTypeEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.CallTypeEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.CallTypeEnum) Enum.valueOf(com.yunke.module_api.bean.CallTypeEnum, p1));
    }

    public static com.yunke.module_api.bean.CallTypeEnum[] values()
    {
        return ((com.yunke.module_api.bean.CallTypeEnum[]) com.yunke.module_api.bean.CallTypeEnum.$VALUES.clone());
    }

    public final int getType()
    {
        return this.type;
    }
}
