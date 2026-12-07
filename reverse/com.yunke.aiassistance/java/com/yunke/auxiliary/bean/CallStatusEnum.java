package com.yunke.auxiliary.bean;
public final enum class CallStatusEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.auxiliary.bean.CallStatusEnum[] $VALUES;
    public static final enum com.yunke.auxiliary.bean.CallStatusEnum CONNECT;
    public static final enum com.yunke.auxiliary.bean.CallStatusEnum DISCONNECT;

    private static final synthetic com.yunke.auxiliary.bean.CallStatusEnum[] $values()
    {
        return new com.yunke.auxiliary.bean.CallStatusEnum[] {com.yunke.auxiliary.bean.CallStatusEnum.CONNECT, com.yunke.auxiliary.bean.CallStatusEnum.DISCONNECT});
    }

    static CallStatusEnum()
    {
        com.yunke.auxiliary.bean.CallStatusEnum.CONNECT = new com.yunke.auxiliary.bean.CallStatusEnum("CONNECT", 0);
        com.yunke.auxiliary.bean.CallStatusEnum.DISCONNECT = new com.yunke.auxiliary.bean.CallStatusEnum("DISCONNECT", 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.auxiliary.bean.CallStatusEnum.$values();
        com.yunke.auxiliary.bean.CallStatusEnum.$VALUES = v0_1;
        com.yunke.auxiliary.bean.CallStatusEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(((Enum[]) v0_1));
        return;
    }

    private CallStatusEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.auxiliary.bean.CallStatusEnum.$ENTRIES;
    }

    public static com.yunke.auxiliary.bean.CallStatusEnum valueOf(String p1)
    {
        return ((com.yunke.auxiliary.bean.CallStatusEnum) Enum.valueOf(com.yunke.auxiliary.bean.CallStatusEnum, p1));
    }

    public static com.yunke.auxiliary.bean.CallStatusEnum[] values()
    {
        return ((com.yunke.auxiliary.bean.CallStatusEnum[]) com.yunke.auxiliary.bean.CallStatusEnum.$VALUES.clone());
    }
}
