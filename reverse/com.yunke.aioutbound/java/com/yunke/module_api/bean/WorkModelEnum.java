package com.yunke.module_api.bean;
public final enum class WorkModelEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.WorkModelEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.WorkModelEnum BAI_RONG;
    public static final com.yunke.module_api.bean.WorkModelEnum$Companion Companion;
    public static final enum com.yunke.module_api.bean.WorkModelEnum DOU_DOU;
    public static final enum com.yunke.module_api.bean.WorkModelEnum DOU_DOU_2;
    public static final enum com.yunke.module_api.bean.WorkModelEnum LOCAL;
    public static final enum com.yunke.module_api.bean.WorkModelEnum TAN_TAN;
    public static final enum com.yunke.module_api.bean.WorkModelEnum XIAO_LI;
    public static final enum com.yunke.module_api.bean.WorkModelEnum XIAO_MI;
    public static final enum com.yunke.module_api.bean.WorkModelEnum XIAO_OU;
    public static final enum com.yunke.module_api.bean.WorkModelEnum XIAO_OU_2;
    public static final enum com.yunke.module_api.bean.WorkModelEnum XIAO_TIAN;
    private final String code;

    private static final synthetic com.yunke.module_api.bean.WorkModelEnum[] $values()
    {
        com.yunke.module_api.bean.WorkModelEnum v2 = com.yunke.module_api.bean.WorkModelEnum.DOU_DOU;
        com.yunke.module_api.bean.WorkModelEnum v4 = com.yunke.module_api.bean.WorkModelEnum.XIAO_OU;
        com.yunke.module_api.bean.WorkModelEnum v6 = com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN;
        com.yunke.module_api.bean.WorkModelEnum v8 = com.yunke.module_api.bean.WorkModelEnum.TAN_TAN;
        return new com.yunke.module_api.bean.WorkModelEnum[] {com.yunke.module_api.bean.WorkModelEnum.LOCAL, com.yunke.module_api.bean.WorkModelEnum.BAI_RONG});
    }

    static WorkModelEnum()
    {
        com.yunke.module_api.bean.WorkModelEnum.LOCAL = new com.yunke.module_api.bean.WorkModelEnum("LOCAL", 0, "local_script");
        com.yunke.module_api.bean.WorkModelEnum.XIAO_LI = new com.yunke.module_api.bean.WorkModelEnum("XIAO_LI", 1, "xiaoli");
        com.yunke.module_api.bean.WorkModelEnum.DOU_DOU = new com.yunke.module_api.bean.WorkModelEnum("DOU_DOU", 2, "doudou");
        com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2 = new com.yunke.module_api.bean.WorkModelEnum("DOU_DOU_2", 3, "doudou2");
        com.yunke.module_api.bean.WorkModelEnum.XIAO_OU = new com.yunke.module_api.bean.WorkModelEnum("XIAO_OU", 4, "xiaoou");
        com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2 = new com.yunke.module_api.bean.WorkModelEnum("XIAO_OU_2", 5, "xiaoou2");
        com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN = new com.yunke.module_api.bean.WorkModelEnum("XIAO_TIAN", 6, "xiaotian");
        com.yunke.module_api.bean.WorkModelEnum.XIAO_MI = new com.yunke.module_api.bean.WorkModelEnum("XIAO_MI", 7, "xiaomi");
        com.yunke.module_api.bean.WorkModelEnum.TAN_TAN = new com.yunke.module_api.bean.WorkModelEnum("TAN_TAN", 8, "tantan");
        com.yunke.module_api.bean.WorkModelEnum.BAI_RONG = new com.yunke.module_api.bean.WorkModelEnum("BAI_RONG", 9, "bairong");
        com.yunke.module_api.bean.WorkModelEnum$Companion v0_20 = com.yunke.module_api.bean.WorkModelEnum.$values();
        com.yunke.module_api.bean.WorkModelEnum.$VALUES = v0_20;
        com.yunke.module_api.bean.WorkModelEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_20);
        com.yunke.module_api.bean.WorkModelEnum.Companion = new com.yunke.module_api.bean.WorkModelEnum$Companion(0);
        return;
    }

    private WorkModelEnum(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.code = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.WorkModelEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.WorkModelEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.WorkModelEnum) Enum.valueOf(com.yunke.module_api.bean.WorkModelEnum, p1));
    }

    public static com.yunke.module_api.bean.WorkModelEnum[] values()
    {
        return ((com.yunke.module_api.bean.WorkModelEnum[]) com.yunke.module_api.bean.WorkModelEnum.$VALUES.clone());
    }

    public final String getCode()
    {
        return this.code;
    }
}
