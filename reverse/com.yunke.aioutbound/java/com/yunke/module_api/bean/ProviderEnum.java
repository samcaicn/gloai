package com.yunke.module_api.bean;
public final enum class ProviderEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.ProviderEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.ProviderEnum DOUBAO;
    public static final enum com.yunke.module_api.bean.ProviderEnum QWEN;
    public static final enum com.yunke.module_api.bean.ProviderEnum QWEN_AUDIO;
    private final String type;

    private static final synthetic com.yunke.module_api.bean.ProviderEnum[] $values()
    {
        return new com.yunke.module_api.bean.ProviderEnum[] {com.yunke.module_api.bean.ProviderEnum.DOUBAO, com.yunke.module_api.bean.ProviderEnum.QWEN, com.yunke.module_api.bean.ProviderEnum.QWEN_AUDIO});
    }

    static ProviderEnum()
    {
        com.yunke.module_api.bean.ProviderEnum.DOUBAO = new com.yunke.module_api.bean.ProviderEnum("DOUBAO", 0, "doubao");
        com.yunke.module_api.bean.ProviderEnum.QWEN = new com.yunke.module_api.bean.ProviderEnum("QWEN", 1, "qwen");
        com.yunke.module_api.bean.ProviderEnum.QWEN_AUDIO = new com.yunke.module_api.bean.ProviderEnum("QWEN_AUDIO", 2, "qwen-audio");
        kotlin.enums.EnumEntries v0_4 = com.yunke.module_api.bean.ProviderEnum.$values();
        com.yunke.module_api.bean.ProviderEnum.$VALUES = v0_4;
        com.yunke.module_api.bean.ProviderEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_4);
        return;
    }

    private ProviderEnum(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.ProviderEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.ProviderEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.ProviderEnum) Enum.valueOf(com.yunke.module_api.bean.ProviderEnum, p1));
    }

    public static com.yunke.module_api.bean.ProviderEnum[] values()
    {
        return ((com.yunke.module_api.bean.ProviderEnum[]) com.yunke.module_api.bean.ProviderEnum.$VALUES.clone());
    }

    public final String getType()
    {
        return this.type;
    }
}
