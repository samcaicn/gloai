package com.yunke.module_api.bean;
public final enum class HangupTaskEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.HangupTaskEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.HangupTaskEnum SMS;
    public static final enum com.yunke.module_api.bean.HangupTaskEnum WECHAT;
    public static final enum com.yunke.module_api.bean.HangupTaskEnum WECOM;
    public static final enum com.yunke.module_api.bean.HangupTaskEnum WHATSAPP;
    private final String type;

    private static final synthetic com.yunke.module_api.bean.HangupTaskEnum[] $values()
    {
        return new com.yunke.module_api.bean.HangupTaskEnum[] {com.yunke.module_api.bean.HangupTaskEnum.WHATSAPP, com.yunke.module_api.bean.HangupTaskEnum.WECHAT, com.yunke.module_api.bean.HangupTaskEnum.WECOM, com.yunke.module_api.bean.HangupTaskEnum.SMS});
    }

    static HangupTaskEnum()
    {
        com.yunke.module_api.bean.HangupTaskEnum.WHATSAPP = new com.yunke.module_api.bean.HangupTaskEnum("WHATSAPP", 0, "whatsapp");
        com.yunke.module_api.bean.HangupTaskEnum.WECHAT = new com.yunke.module_api.bean.HangupTaskEnum("WECHAT", 1, "wechat");
        com.yunke.module_api.bean.HangupTaskEnum.WECOM = new com.yunke.module_api.bean.HangupTaskEnum("WECOM", 2, "wecom");
        com.yunke.module_api.bean.HangupTaskEnum.SMS = new com.yunke.module_api.bean.HangupTaskEnum("SMS", 3, "sms");
        kotlin.enums.EnumEntries v0_6 = com.yunke.module_api.bean.HangupTaskEnum.$values();
        com.yunke.module_api.bean.HangupTaskEnum.$VALUES = v0_6;
        com.yunke.module_api.bean.HangupTaskEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_6);
        return;
    }

    private HangupTaskEnum(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.HangupTaskEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.HangupTaskEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.HangupTaskEnum) Enum.valueOf(com.yunke.module_api.bean.HangupTaskEnum, p1));
    }

    public static com.yunke.module_api.bean.HangupTaskEnum[] values()
    {
        return ((com.yunke.module_api.bean.HangupTaskEnum[]) com.yunke.module_api.bean.HangupTaskEnum.$VALUES.clone());
    }

    public final String getType()
    {
        return this.type;
    }
}
