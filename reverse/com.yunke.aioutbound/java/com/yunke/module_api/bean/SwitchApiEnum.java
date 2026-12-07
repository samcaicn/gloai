package com.yunke.module_api.bean;
public final enum class SwitchApiEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.SwitchApiEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.SwitchApiEnum CLOSE;
    public static final enum com.yunke.module_api.bean.SwitchApiEnum OPEN;
    private final int type;

    private static final synthetic com.yunke.module_api.bean.SwitchApiEnum[] $values()
    {
        return new com.yunke.module_api.bean.SwitchApiEnum[] {com.yunke.module_api.bean.SwitchApiEnum.OPEN, com.yunke.module_api.bean.SwitchApiEnum.CLOSE});
    }

    static SwitchApiEnum()
    {
        com.yunke.module_api.bean.SwitchApiEnum.OPEN = new com.yunke.module_api.bean.SwitchApiEnum("OPEN", 0, 1);
        com.yunke.module_api.bean.SwitchApiEnum.CLOSE = new com.yunke.module_api.bean.SwitchApiEnum("CLOSE", 1, 0);
        kotlin.enums.EnumEntries v0_1 = com.yunke.module_api.bean.SwitchApiEnum.$values();
        com.yunke.module_api.bean.SwitchApiEnum.$VALUES = v0_1;
        com.yunke.module_api.bean.SwitchApiEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private SwitchApiEnum(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.SwitchApiEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.SwitchApiEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.SwitchApiEnum) Enum.valueOf(com.yunke.module_api.bean.SwitchApiEnum, p1));
    }

    public static com.yunke.module_api.bean.SwitchApiEnum[] values()
    {
        return ((com.yunke.module_api.bean.SwitchApiEnum[]) com.yunke.module_api.bean.SwitchApiEnum.$VALUES.clone());
    }

    public final int getType()
    {
        return this.type;
    }
}
