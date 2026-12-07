package com.yunke.module_api.bean;
public final enum class RechargeTypeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.RechargeTypeEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.RechargeTypeEnum CUSTOMIZED_RECHARGE;
    public static final enum com.yunke.module_api.bean.RechargeTypeEnum PACKAGE_PURCHASE;
    public static final enum com.yunke.module_api.bean.RechargeTypeEnum PERSONAL_RECHARGE;
    private final int type;

    private static final synthetic com.yunke.module_api.bean.RechargeTypeEnum[] $values()
    {
        return new com.yunke.module_api.bean.RechargeTypeEnum[] {com.yunke.module_api.bean.RechargeTypeEnum.CUSTOMIZED_RECHARGE, com.yunke.module_api.bean.RechargeTypeEnum.PACKAGE_PURCHASE, com.yunke.module_api.bean.RechargeTypeEnum.PERSONAL_RECHARGE});
    }

    static RechargeTypeEnum()
    {
        com.yunke.module_api.bean.RechargeTypeEnum.CUSTOMIZED_RECHARGE = new com.yunke.module_api.bean.RechargeTypeEnum("CUSTOMIZED_RECHARGE", 0, 1);
        com.yunke.module_api.bean.RechargeTypeEnum.PACKAGE_PURCHASE = new com.yunke.module_api.bean.RechargeTypeEnum("PACKAGE_PURCHASE", 1, 2);
        com.yunke.module_api.bean.RechargeTypeEnum.PERSONAL_RECHARGE = new com.yunke.module_api.bean.RechargeTypeEnum("PERSONAL_RECHARGE", 2, 7);
        kotlin.enums.EnumEntries v0_3 = com.yunke.module_api.bean.RechargeTypeEnum.$values();
        com.yunke.module_api.bean.RechargeTypeEnum.$VALUES = v0_3;
        com.yunke.module_api.bean.RechargeTypeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_3);
        return;
    }

    private RechargeTypeEnum(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.RechargeTypeEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.RechargeTypeEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.RechargeTypeEnum) Enum.valueOf(com.yunke.module_api.bean.RechargeTypeEnum, p1));
    }

    public static com.yunke.module_api.bean.RechargeTypeEnum[] values()
    {
        return ((com.yunke.module_api.bean.RechargeTypeEnum[]) com.yunke.module_api.bean.RechargeTypeEnum.$VALUES.clone());
    }

    public final int getType()
    {
        return this.type;
    }
}
