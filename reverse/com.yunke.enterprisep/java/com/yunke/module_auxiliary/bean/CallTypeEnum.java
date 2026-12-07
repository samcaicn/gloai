package com.yunke.module_auxiliary.bean;
public final enum class CallTypeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_auxiliary.bean.CallTypeEnum[] $VALUES;
    public static final enum com.yunke.module_auxiliary.bean.CallTypeEnum ACCEPT;
    public static final enum com.yunke.module_auxiliary.bean.CallTypeEnum DIAL;

    private static final synthetic com.yunke.module_auxiliary.bean.CallTypeEnum[] $values()
    {
        com.yunke.module_auxiliary.bean.CallTypeEnum[] v0_1 = new com.yunke.module_auxiliary.bean.CallTypeEnum[2];
        v0_1[0] = com.yunke.module_auxiliary.bean.CallTypeEnum.ACCEPT;
        v0_1[1] = com.yunke.module_auxiliary.bean.CallTypeEnum.DIAL;
        return v0_1;
    }

    public static CallTypeEnum()
    {
        com.yunke.module_auxiliary.bean.CallTypeEnum.ACCEPT = new com.yunke.module_auxiliary.bean.CallTypeEnum("ACCEPT", 0);
        com.yunke.module_auxiliary.bean.CallTypeEnum.DIAL = new com.yunke.module_auxiliary.bean.CallTypeEnum("DIAL", 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.module_auxiliary.bean.CallTypeEnum.$values();
        com.yunke.module_auxiliary.bean.CallTypeEnum.$VALUES = v0_1;
        com.yunke.module_auxiliary.bean.CallTypeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private CallTypeEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_auxiliary.bean.CallTypeEnum.$ENTRIES;
    }

    public static com.yunke.module_auxiliary.bean.CallTypeEnum valueOf(String p1)
    {
        return ((com.yunke.module_auxiliary.bean.CallTypeEnum) Enum.valueOf(com.yunke.module_auxiliary.bean.CallTypeEnum, p1));
    }

    public static com.yunke.module_auxiliary.bean.CallTypeEnum[] values()
    {
        return ((com.yunke.module_auxiliary.bean.CallTypeEnum[]) com.yunke.module_auxiliary.bean.CallTypeEnum.$VALUES.clone());
    }

    public final int getType()
    {
        kotlin.NoWhenBranchMatchedException v0_1 = com.yunke.module_auxiliary.bean.CallTypeEnum$WhenMappings.$EnumSwitchMapping$0[this.ordinal()];
        int v1_0 = 1;
        if (v0_1 != 1) {
            if (v0_1 != 2) {
                throw new kotlin.NoWhenBranchMatchedException();
            } else {
                v1_0 = 0;
            }
        }
        return v1_0;
    }
}
