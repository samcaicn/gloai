package com.yunke.module_api.bean;
public final enum class DialogTypeEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.DialogTypeEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.DialogTypeEnum Normal;
    public static final enum com.yunke.module_api.bean.DialogTypeEnum TEST;
    private final int type;

    private static final synthetic com.yunke.module_api.bean.DialogTypeEnum[] $values()
    {
        return new com.yunke.module_api.bean.DialogTypeEnum[] {com.yunke.module_api.bean.DialogTypeEnum.Normal, com.yunke.module_api.bean.DialogTypeEnum.TEST});
    }

    static DialogTypeEnum()
    {
        com.yunke.module_api.bean.DialogTypeEnum.Normal = new com.yunke.module_api.bean.DialogTypeEnum("Normal", 0, 1);
        com.yunke.module_api.bean.DialogTypeEnum.TEST = new com.yunke.module_api.bean.DialogTypeEnum("TEST", 1, 2);
        kotlin.enums.EnumEntries v0_1 = com.yunke.module_api.bean.DialogTypeEnum.$values();
        com.yunke.module_api.bean.DialogTypeEnum.$VALUES = v0_1;
        com.yunke.module_api.bean.DialogTypeEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private DialogTypeEnum(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.DialogTypeEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.DialogTypeEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.DialogTypeEnum) Enum.valueOf(com.yunke.module_api.bean.DialogTypeEnum, p1));
    }

    public static com.yunke.module_api.bean.DialogTypeEnum[] values()
    {
        return ((com.yunke.module_api.bean.DialogTypeEnum[]) com.yunke.module_api.bean.DialogTypeEnum.$VALUES.clone());
    }

    public final int getType()
    {
        return this.type;
    }
}
