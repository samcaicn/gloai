package com.yunke.module_base.bean;
public final enum class SwitchEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_base.bean.SwitchEnum[] $VALUES;
    public static final enum com.yunke.module_base.bean.SwitchEnum CLOSE;
    public static final enum com.yunke.module_base.bean.SwitchEnum OPEN;
    private final int status;

    private static final synthetic com.yunke.module_base.bean.SwitchEnum[] $values()
    {
        return new com.yunke.module_base.bean.SwitchEnum[] {com.yunke.module_base.bean.SwitchEnum.OPEN, com.yunke.module_base.bean.SwitchEnum.CLOSE});
    }

    static SwitchEnum()
    {
        com.yunke.module_base.bean.SwitchEnum.OPEN = new com.yunke.module_base.bean.SwitchEnum("OPEN", 0, 0);
        com.yunke.module_base.bean.SwitchEnum.CLOSE = new com.yunke.module_base.bean.SwitchEnum("CLOSE", 1, 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.module_base.bean.SwitchEnum.$values();
        com.yunke.module_base.bean.SwitchEnum.$VALUES = v0_1;
        com.yunke.module_base.bean.SwitchEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private SwitchEnum(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.status = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_base.bean.SwitchEnum.$ENTRIES;
    }

    public static com.yunke.module_base.bean.SwitchEnum valueOf(String p1)
    {
        return ((com.yunke.module_base.bean.SwitchEnum) Enum.valueOf(com.yunke.module_base.bean.SwitchEnum, p1));
    }

    public static com.yunke.module_base.bean.SwitchEnum[] values()
    {
        return ((com.yunke.module_base.bean.SwitchEnum[]) com.yunke.module_base.bean.SwitchEnum.$VALUES.clone());
    }

    public final int getStatus()
    {
        return this.status;
    }
}
