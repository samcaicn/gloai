package com.yunke.module_api.bean;
public final enum class AIocAuthEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.AIocAuthEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.AIocAuthEnum AIOC_ADVANCED;
    public static final enum com.yunke.module_api.bean.AIocAuthEnum AIOC_BASIC;
    public static final enum com.yunke.module_api.bean.AIocAuthEnum AIOC_PRO;
    public static final enum com.yunke.module_api.bean.AIocAuthEnum AIOC_STANDARD;
    private final String value;

    private static final synthetic com.yunke.module_api.bean.AIocAuthEnum[] $values()
    {
        return new com.yunke.module_api.bean.AIocAuthEnum[] {com.yunke.module_api.bean.AIocAuthEnum.AIOC_BASIC, com.yunke.module_api.bean.AIocAuthEnum.AIOC_STANDARD, com.yunke.module_api.bean.AIocAuthEnum.AIOC_ADVANCED, com.yunke.module_api.bean.AIocAuthEnum.AIOC_PRO});
    }

    static AIocAuthEnum()
    {
        com.yunke.module_api.bean.AIocAuthEnum.AIOC_BASIC = new com.yunke.module_api.bean.AIocAuthEnum("AIOC_BASIC", 0, "aioc_basic");
        com.yunke.module_api.bean.AIocAuthEnum.AIOC_STANDARD = new com.yunke.module_api.bean.AIocAuthEnum("AIOC_STANDARD", 1, "aioc_standard");
        com.yunke.module_api.bean.AIocAuthEnum.AIOC_ADVANCED = new com.yunke.module_api.bean.AIocAuthEnum("AIOC_ADVANCED", 2, "aioc_advanced");
        com.yunke.module_api.bean.AIocAuthEnum.AIOC_PRO = new com.yunke.module_api.bean.AIocAuthEnum("AIOC_PRO", 3, "aioc_pro");
        kotlin.enums.EnumEntries v0_6 = com.yunke.module_api.bean.AIocAuthEnum.$values();
        com.yunke.module_api.bean.AIocAuthEnum.$VALUES = v0_6;
        com.yunke.module_api.bean.AIocAuthEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_6);
        return;
    }

    private AIocAuthEnum(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.value = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.AIocAuthEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.AIocAuthEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.AIocAuthEnum) Enum.valueOf(com.yunke.module_api.bean.AIocAuthEnum, p1));
    }

    public static com.yunke.module_api.bean.AIocAuthEnum[] values()
    {
        return ((com.yunke.module_api.bean.AIocAuthEnum[]) com.yunke.module_api.bean.AIocAuthEnum.$VALUES.clone());
    }

    public final String getValue()
    {
        return this.value;
    }
}
