package com.yunke.module_auxiliary.bean;
public final enum class ChatEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_auxiliary.bean.ChatEnum[] $VALUES;
    public static final enum com.yunke.module_auxiliary.bean.ChatEnum ME;
    public static final enum com.yunke.module_auxiliary.bean.ChatEnum OTHER;

    private static final synthetic com.yunke.module_auxiliary.bean.ChatEnum[] $values()
    {
        com.yunke.module_auxiliary.bean.ChatEnum[] v0_1 = new com.yunke.module_auxiliary.bean.ChatEnum[2];
        v0_1[0] = com.yunke.module_auxiliary.bean.ChatEnum.ME;
        v0_1[1] = com.yunke.module_auxiliary.bean.ChatEnum.OTHER;
        return v0_1;
    }

    public static ChatEnum()
    {
        com.yunke.module_auxiliary.bean.ChatEnum.ME = new com.yunke.module_auxiliary.bean.ChatEnum("ME", 0);
        com.yunke.module_auxiliary.bean.ChatEnum.OTHER = new com.yunke.module_auxiliary.bean.ChatEnum("OTHER", 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.module_auxiliary.bean.ChatEnum.$values();
        com.yunke.module_auxiliary.bean.ChatEnum.$VALUES = v0_1;
        com.yunke.module_auxiliary.bean.ChatEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private ChatEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_auxiliary.bean.ChatEnum.$ENTRIES;
    }

    public static com.yunke.module_auxiliary.bean.ChatEnum valueOf(String p1)
    {
        return ((com.yunke.module_auxiliary.bean.ChatEnum) Enum.valueOf(com.yunke.module_auxiliary.bean.ChatEnum, p1));
    }

    public static com.yunke.module_auxiliary.bean.ChatEnum[] values()
    {
        return ((com.yunke.module_auxiliary.bean.ChatEnum[]) com.yunke.module_auxiliary.bean.ChatEnum.$VALUES.clone());
    }
}
