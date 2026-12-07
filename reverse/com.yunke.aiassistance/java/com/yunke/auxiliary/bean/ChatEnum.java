package com.yunke.auxiliary.bean;
public final enum class ChatEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.auxiliary.bean.ChatEnum[] $VALUES;
    public static final enum com.yunke.auxiliary.bean.ChatEnum ME;
    public static final enum com.yunke.auxiliary.bean.ChatEnum OTHER;

    private static final synthetic com.yunke.auxiliary.bean.ChatEnum[] $values()
    {
        return new com.yunke.auxiliary.bean.ChatEnum[] {com.yunke.auxiliary.bean.ChatEnum.ME, com.yunke.auxiliary.bean.ChatEnum.OTHER});
    }

    static ChatEnum()
    {
        com.yunke.auxiliary.bean.ChatEnum.ME = new com.yunke.auxiliary.bean.ChatEnum("ME", 0);
        com.yunke.auxiliary.bean.ChatEnum.OTHER = new com.yunke.auxiliary.bean.ChatEnum("OTHER", 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.auxiliary.bean.ChatEnum.$values();
        com.yunke.auxiliary.bean.ChatEnum.$VALUES = v0_1;
        com.yunke.auxiliary.bean.ChatEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(((Enum[]) v0_1));
        return;
    }

    private ChatEnum(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.auxiliary.bean.ChatEnum.$ENTRIES;
    }

    public static com.yunke.auxiliary.bean.ChatEnum valueOf(String p1)
    {
        return ((com.yunke.auxiliary.bean.ChatEnum) Enum.valueOf(com.yunke.auxiliary.bean.ChatEnum, p1));
    }

    public static com.yunke.auxiliary.bean.ChatEnum[] values()
    {
        return ((com.yunke.auxiliary.bean.ChatEnum[]) com.yunke.auxiliary.bean.ChatEnum.$VALUES.clone());
    }
}
