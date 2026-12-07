package com.yunke.module_api.bean;
public final enum class DialModeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.DialModeEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.DialModeEnum AXB;
    public static final enum com.yunke.module_api.bean.DialModeEnum KHB;
    public static final enum com.yunke.module_api.bean.DialModeEnum RELAY;
    public static final enum com.yunke.module_api.bean.DialModeEnum SIM;
    public static final enum com.yunke.module_api.bean.DialModeEnum SIP;
    private final String code;

    private static final synthetic com.yunke.module_api.bean.DialModeEnum[] $values()
    {
        return new com.yunke.module_api.bean.DialModeEnum[] {com.yunke.module_api.bean.DialModeEnum.SIM, com.yunke.module_api.bean.DialModeEnum.SIP, com.yunke.module_api.bean.DialModeEnum.RELAY, com.yunke.module_api.bean.DialModeEnum.AXB, com.yunke.module_api.bean.DialModeEnum.KHB});
    }

    static DialModeEnum()
    {
        com.yunke.module_api.bean.DialModeEnum.SIM = new com.yunke.module_api.bean.DialModeEnum("SIM", 0, "sim");
        com.yunke.module_api.bean.DialModeEnum.SIP = new com.yunke.module_api.bean.DialModeEnum("SIP", 1, "sip");
        com.yunke.module_api.bean.DialModeEnum.RELAY = new com.yunke.module_api.bean.DialModeEnum("RELAY", 2, "relay");
        com.yunke.module_api.bean.DialModeEnum.AXB = new com.yunke.module_api.bean.DialModeEnum("AXB", 3, "axb");
        com.yunke.module_api.bean.DialModeEnum.KHB = new com.yunke.module_api.bean.DialModeEnum("KHB", 4, "khb");
        kotlin.enums.EnumEntries v0_8 = com.yunke.module_api.bean.DialModeEnum.$values();
        com.yunke.module_api.bean.DialModeEnum.$VALUES = v0_8;
        com.yunke.module_api.bean.DialModeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_8);
        return;
    }

    private DialModeEnum(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.code = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.DialModeEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.DialModeEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.DialModeEnum) Enum.valueOf(com.yunke.module_api.bean.DialModeEnum, p1));
    }

    public static com.yunke.module_api.bean.DialModeEnum[] values()
    {
        return ((com.yunke.module_api.bean.DialModeEnum[]) com.yunke.module_api.bean.DialModeEnum.$VALUES.clone());
    }

    public final String getCode()
    {
        return this.code;
    }
}
