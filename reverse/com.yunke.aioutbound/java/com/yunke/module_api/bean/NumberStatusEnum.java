package com.yunke.module_api.bean;
public final enum class NumberStatusEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.NumberStatusEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.NumberStatusEnum AI_ANSWER;
    public static final enum com.yunke.module_api.bean.NumberStatusEnum BLACKLIST;
    public static final com.yunke.module_api.bean.NumberStatusEnum$Companion Companion;
    public static final enum com.yunke.module_api.bean.NumberStatusEnum RISK_NUMBER;
    private final int msgRes;
    private final int status;

    private static final synthetic com.yunke.module_api.bean.NumberStatusEnum[] $values()
    {
        return new com.yunke.module_api.bean.NumberStatusEnum[] {com.yunke.module_api.bean.NumberStatusEnum.RISK_NUMBER, com.yunke.module_api.bean.NumberStatusEnum.BLACKLIST, com.yunke.module_api.bean.NumberStatusEnum.AI_ANSWER});
    }

    static NumberStatusEnum()
    {
        com.yunke.module_api.bean.NumberStatusEnum.RISK_NUMBER = new com.yunke.module_api.bean.NumberStatusEnum("RISK_NUMBER", 0, 2, com.yunke.lib_common.R$string.risk_number);
        com.yunke.module_api.bean.NumberStatusEnum.BLACKLIST = new com.yunke.module_api.bean.NumberStatusEnum("BLACKLIST", 1, 3, com.yunke.lib_common.R$string.blacklist);
        com.yunke.module_api.bean.NumberStatusEnum.AI_ANSWER = new com.yunke.module_api.bean.NumberStatusEnum("AI_ANSWER", 2, 4, com.yunke.lib_common.R$string.ai_answer);
        com.yunke.module_api.bean.NumberStatusEnum$Companion v0_4 = com.yunke.module_api.bean.NumberStatusEnum.$values();
        com.yunke.module_api.bean.NumberStatusEnum.$VALUES = v0_4;
        com.yunke.module_api.bean.NumberStatusEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_4);
        com.yunke.module_api.bean.NumberStatusEnum.Companion = new com.yunke.module_api.bean.NumberStatusEnum$Companion(0);
        return;
    }

    private NumberStatusEnum(String p1, int p2, int p3, int p4)
    {
        super(p1, p2);
        super.status = p3;
        super.msgRes = p4;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.NumberStatusEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.NumberStatusEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.NumberStatusEnum) Enum.valueOf(com.yunke.module_api.bean.NumberStatusEnum, p1));
    }

    public static com.yunke.module_api.bean.NumberStatusEnum[] values()
    {
        return ((com.yunke.module_api.bean.NumberStatusEnum[]) com.yunke.module_api.bean.NumberStatusEnum.$VALUES.clone());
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

    public final int getStatus()
    {
        return this.status;
    }
}
