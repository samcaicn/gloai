package com.yunke.aioutbound.bean;
public final enum class ChatEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.aioutbound.bean.ChatEnum[] $VALUES;
    public static final enum com.yunke.aioutbound.bean.ChatEnum ME;
    public static final enum com.yunke.aioutbound.bean.ChatEnum OTHER;
    private final int type;

    private static final synthetic com.yunke.aioutbound.bean.ChatEnum[] $values()
    {
        return new com.yunke.aioutbound.bean.ChatEnum[] {com.yunke.aioutbound.bean.ChatEnum.ME, com.yunke.aioutbound.bean.ChatEnum.OTHER});
    }

    static ChatEnum()
    {
        com.yunke.aioutbound.bean.ChatEnum.ME = new com.yunke.aioutbound.bean.ChatEnum("ME", 0, 0);
        com.yunke.aioutbound.bean.ChatEnum.OTHER = new com.yunke.aioutbound.bean.ChatEnum("OTHER", 1, 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.aioutbound.bean.ChatEnum.$values();
        com.yunke.aioutbound.bean.ChatEnum.$VALUES = v0_1;
        com.yunke.aioutbound.bean.ChatEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private ChatEnum(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.aioutbound.bean.ChatEnum.$ENTRIES;
    }

    public static com.yunke.aioutbound.bean.ChatEnum valueOf(String p1)
    {
        return ((com.yunke.aioutbound.bean.ChatEnum) Enum.valueOf(com.yunke.aioutbound.bean.ChatEnum, p1));
    }

    public static com.yunke.aioutbound.bean.ChatEnum[] values()
    {
        return ((com.yunke.aioutbound.bean.ChatEnum[]) com.yunke.aioutbound.bean.ChatEnum.$VALUES.clone());
    }

    public final int getType()
    {
        return this.type;
    }
}
