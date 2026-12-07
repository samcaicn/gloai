package com.yunke.module_api.bean;
public final enum class ConfigSettingTypeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.ConfigSettingTypeEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.ConfigSettingTypeEnum DOUDOU;
    public static final enum com.yunke.module_api.bean.ConfigSettingTypeEnum GENERAL;
    public static final enum com.yunke.module_api.bean.ConfigSettingTypeEnum XIAOOU;
    private final String type;

    private static final synthetic com.yunke.module_api.bean.ConfigSettingTypeEnum[] $values()
    {
        return new com.yunke.module_api.bean.ConfigSettingTypeEnum[] {com.yunke.module_api.bean.ConfigSettingTypeEnum.DOUDOU, com.yunke.module_api.bean.ConfigSettingTypeEnum.XIAOOU, com.yunke.module_api.bean.ConfigSettingTypeEnum.GENERAL});
    }

    static ConfigSettingTypeEnum()
    {
        com.yunke.module_api.bean.ConfigSettingTypeEnum.DOUDOU = new com.yunke.module_api.bean.ConfigSettingTypeEnum("DOUDOU", 0, "doudou");
        com.yunke.module_api.bean.ConfigSettingTypeEnum.XIAOOU = new com.yunke.module_api.bean.ConfigSettingTypeEnum("XIAOOU", 1, "xiaoou");
        com.yunke.module_api.bean.ConfigSettingTypeEnum.GENERAL = new com.yunke.module_api.bean.ConfigSettingTypeEnum("GENERAL", 2, "general");
        kotlin.enums.EnumEntries v0_4 = com.yunke.module_api.bean.ConfigSettingTypeEnum.$values();
        com.yunke.module_api.bean.ConfigSettingTypeEnum.$VALUES = v0_4;
        com.yunke.module_api.bean.ConfigSettingTypeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_4);
        return;
    }

    private ConfigSettingTypeEnum(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.ConfigSettingTypeEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.ConfigSettingTypeEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.ConfigSettingTypeEnum) Enum.valueOf(com.yunke.module_api.bean.ConfigSettingTypeEnum, p1));
    }

    public static com.yunke.module_api.bean.ConfigSettingTypeEnum[] values()
    {
        return ((com.yunke.module_api.bean.ConfigSettingTypeEnum[]) com.yunke.module_api.bean.ConfigSettingTypeEnum.$VALUES.clone());
    }

    public final String getType()
    {
        return this.type;
    }
}
