package com.yunke.module_auxiliary.bean;
public final enum class CallStatusEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_auxiliary.bean.CallStatusEnum[] $VALUES;
    public static final enum com.yunke.module_auxiliary.bean.CallStatusEnum CONNECT;
    public static final enum com.yunke.module_auxiliary.bean.CallStatusEnum DISCONNECT;

    private static final synthetic com.yunke.module_auxiliary.bean.CallStatusEnum[] $values()
    {
        com.yunke.module_auxiliary.bean.CallStatusEnum[] v0_1 = new com.yunke.module_auxiliary.bean.CallStatusEnum[2];
        v0_1[0] = com.yunke.module_auxiliary.bean.CallStatusEnum.CONNECT;
        v0_1[1] = com.yunke.module_auxiliary.bean.CallStatusEnum.DISCONNECT;
        return v0_1;
    }

    public static CallStatusEnum()
    {
        com.yunke.module_auxiliary.bean.CallStatusEnum.CONNECT = new com.yunke.module_auxiliary.bean.CallStatusEnum("CONNECT", 0);
        com.yunke.module_auxiliary.bean.CallStatusEnum.DISCONNECT = new com.yunke.module_auxiliary.bean.CallStatusEnum("DISCONNECT", 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.module_auxiliary.bean.CallStatusEnum.$values();
        com.yunke.module_auxiliary.bean.CallStatusEnum.$VALUES = v0_1;
        com.yunke.module_auxiliary.bean.CallStatusEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private CallStatusEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_auxiliary.bean.CallStatusEnum.$ENTRIES;
    }

    public static com.yunke.module_auxiliary.bean.CallStatusEnum valueOf(String p1)
    {
        return ((com.yunke.module_auxiliary.bean.CallStatusEnum) Enum.valueOf(com.yunke.module_auxiliary.bean.CallStatusEnum, p1));
    }

    public static com.yunke.module_auxiliary.bean.CallStatusEnum[] values()
    {
        return ((com.yunke.module_auxiliary.bean.CallStatusEnum[]) com.yunke.module_auxiliary.bean.CallStatusEnum.$VALUES.clone());
    }
}
