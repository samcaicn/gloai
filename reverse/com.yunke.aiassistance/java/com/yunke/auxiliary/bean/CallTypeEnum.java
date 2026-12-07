package com.yunke.auxiliary.bean;
public final enum class CallTypeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.auxiliary.bean.CallTypeEnum[] $VALUES;
    public static final enum com.yunke.auxiliary.bean.CallTypeEnum ACCEPT;
    public static final enum com.yunke.auxiliary.bean.CallTypeEnum DIAL;

    private static final synthetic com.yunke.auxiliary.bean.CallTypeEnum[] $values()
    {
        return new com.yunke.auxiliary.bean.CallTypeEnum[] {com.yunke.auxiliary.bean.CallTypeEnum.ACCEPT, com.yunke.auxiliary.bean.CallTypeEnum.DIAL});
    }

    static CallTypeEnum()
    {
        com.yunke.auxiliary.bean.CallTypeEnum.ACCEPT = new com.yunke.auxiliary.bean.CallTypeEnum("ACCEPT", 0);
        com.yunke.auxiliary.bean.CallTypeEnum.DIAL = new com.yunke.auxiliary.bean.CallTypeEnum("DIAL", 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.auxiliary.bean.CallTypeEnum.$values();
        com.yunke.auxiliary.bean.CallTypeEnum.$VALUES = v0_1;
        com.yunke.auxiliary.bean.CallTypeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(((Enum[]) v0_1));
        return;
    }

    private CallTypeEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.auxiliary.bean.CallTypeEnum.$ENTRIES;
    }

    public static com.yunke.auxiliary.bean.CallTypeEnum valueOf(String p1)
    {
        return ((com.yunke.auxiliary.bean.CallTypeEnum) Enum.valueOf(com.yunke.auxiliary.bean.CallTypeEnum, p1));
    }

    public static com.yunke.auxiliary.bean.CallTypeEnum[] values()
    {
        return ((com.yunke.auxiliary.bean.CallTypeEnum[]) com.yunke.auxiliary.bean.CallTypeEnum.$VALUES.clone());
    }

    public final int getType()
    {
        kotlin.NoWhenBranchMatchedException v0_3 = com.yunke.auxiliary.bean.CallTypeEnum$WhenMappings.$EnumSwitchMapping$0[this.ordinal()];
        if (v0_3 == 1) {
            return 1;
        } else {
            if (v0_3 != 2) {
                throw new kotlin.NoWhenBranchMatchedException();
            } else {
                return 0;
            }
        }
    }
}
