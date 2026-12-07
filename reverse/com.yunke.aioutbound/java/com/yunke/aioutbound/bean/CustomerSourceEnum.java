package com.yunke.aioutbound.bean;
public final enum class CustomerSourceEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.aioutbound.bean.CustomerSourceEnum[] $VALUES;
    public static final enum com.yunke.aioutbound.bean.CustomerSourceEnum BAIRONG_TASK;
    public static final enum com.yunke.aioutbound.bean.CustomerSourceEnum CUSTOMER;
    public static final com.yunke.aioutbound.bean.CustomerSourceEnum$Companion Companion;
    public static final enum com.yunke.aioutbound.bean.CustomerSourceEnum HIGH_SEAS;
    public static final enum com.yunke.aioutbound.bean.CustomerSourceEnum JING_CLUE;
    public static final enum com.yunke.aioutbound.bean.CustomerSourceEnum MANUAL_CREATION;
    public static final enum com.yunke.aioutbound.bean.CustomerSourceEnum PRECISE_CLUE;
    public static final enum com.yunke.aioutbound.bean.CustomerSourceEnum SKB_CLUE;
    public static final enum com.yunke.aioutbound.bean.CustomerSourceEnum UNKNOWN;
    private final int msgRes;
    private final int type;

    private static final synthetic com.yunke.aioutbound.bean.CustomerSourceEnum[] $values()
    {
        com.yunke.aioutbound.bean.CustomerSourceEnum v2 = com.yunke.aioutbound.bean.CustomerSourceEnum.CUSTOMER;
        com.yunke.aioutbound.bean.CustomerSourceEnum v4 = com.yunke.aioutbound.bean.CustomerSourceEnum.PRECISE_CLUE;
        com.yunke.aioutbound.bean.CustomerSourceEnum v6 = com.yunke.aioutbound.bean.CustomerSourceEnum.JING_CLUE;
        return new com.yunke.aioutbound.bean.CustomerSourceEnum[] {com.yunke.aioutbound.bean.CustomerSourceEnum.UNKNOWN, com.yunke.aioutbound.bean.CustomerSourceEnum.SKB_CLUE});
    }

    static CustomerSourceEnum()
    {
        com.yunke.aioutbound.bean.CustomerSourceEnum.UNKNOWN = new com.yunke.aioutbound.bean.CustomerSourceEnum("UNKNOWN", 0, 0, com.yunke.lib_common.R$string.unknown);
        com.yunke.aioutbound.bean.CustomerSourceEnum.HIGH_SEAS = new com.yunke.aioutbound.bean.CustomerSourceEnum("HIGH_SEAS", 1, 1, com.yunke.lib_common.R$string.high_seas);
        com.yunke.aioutbound.bean.CustomerSourceEnum.CUSTOMER = new com.yunke.aioutbound.bean.CustomerSourceEnum("CUSTOMER", 2, 2, com.yunke.lib_common.R$string.customer_list);
        com.yunke.aioutbound.bean.CustomerSourceEnum.MANUAL_CREATION = new com.yunke.aioutbound.bean.CustomerSourceEnum("MANUAL_CREATION", 3, 3, com.yunke.lib_common.R$string.manual_import);
        com.yunke.aioutbound.bean.CustomerSourceEnum.PRECISE_CLUE = new com.yunke.aioutbound.bean.CustomerSourceEnum("PRECISE_CLUE", 4, 4, com.yunke.lib_common.R$string.bairong_precision_customer_acquisition);
        com.yunke.aioutbound.bean.CustomerSourceEnum.BAIRONG_TASK = new com.yunke.aioutbound.bean.CustomerSourceEnum("BAIRONG_TASK", 5, 5, com.yunke.lib_common.R$string.the_baidu_fusion_task);
        com.yunke.aioutbound.bean.CustomerSourceEnum.JING_CLUE = new com.yunke.aioutbound.bean.CustomerSourceEnum("JING_CLUE", 6, 6, com.yunke.lib_common.R$string.precise_clue_introduction);
        com.yunke.aioutbound.bean.CustomerSourceEnum.SKB_CLUE = new com.yunke.aioutbound.bean.CustomerSourceEnum("SKB_CLUE", 7, 7, com.yunke.lib_common.R$string.searchkebao_import);
        com.yunke.aioutbound.bean.CustomerSourceEnum$Companion v0_15 = com.yunke.aioutbound.bean.CustomerSourceEnum.$values();
        com.yunke.aioutbound.bean.CustomerSourceEnum.$VALUES = v0_15;
        com.yunke.aioutbound.bean.CustomerSourceEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_15);
        com.yunke.aioutbound.bean.CustomerSourceEnum.Companion = new com.yunke.aioutbound.bean.CustomerSourceEnum$Companion(0);
        return;
    }

    private CustomerSourceEnum(String p1, int p2, int p3, int p4)
    {
        super(p1, p2);
        super.type = p3;
        super.msgRes = p4;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.aioutbound.bean.CustomerSourceEnum.$ENTRIES;
    }

    public static com.yunke.aioutbound.bean.CustomerSourceEnum valueOf(String p1)
    {
        return ((com.yunke.aioutbound.bean.CustomerSourceEnum) Enum.valueOf(com.yunke.aioutbound.bean.CustomerSourceEnum, p1));
    }

    public static com.yunke.aioutbound.bean.CustomerSourceEnum[] values()
    {
        return ((com.yunke.aioutbound.bean.CustomerSourceEnum[]) com.yunke.aioutbound.bean.CustomerSourceEnum.$VALUES.clone());
    }

    public final String getMsg(android.content.Context p1)
    {
        p1.getClass();
        String v0_2 = p1.getString(this.msgRes);
        v0_2.getClass();
        return v0_2;
    }

    public final int getMsgRes()
    {
        return this.msgRes;
    }

    public final int getType()
    {
        return this.type;
    }
}
