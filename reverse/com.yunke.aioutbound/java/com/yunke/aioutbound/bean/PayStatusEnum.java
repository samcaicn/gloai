package com.yunke.aioutbound.bean;
public final enum class PayStatusEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.aioutbound.bean.PayStatusEnum[] $VALUES;
    public static final enum com.yunke.aioutbound.bean.PayStatusEnum CLOSED;
    public static final enum com.yunke.aioutbound.bean.PayStatusEnum IN_PROCESSING;
    public static final enum com.yunke.aioutbound.bean.PayStatusEnum PAY_FAILED;
    public static final enum com.yunke.aioutbound.bean.PayStatusEnum PAY_SUCCESS;
    private final int msgRes;
    private final int type;

    private static final synthetic com.yunke.aioutbound.bean.PayStatusEnum[] $values()
    {
        return new com.yunke.aioutbound.bean.PayStatusEnum[] {com.yunke.aioutbound.bean.PayStatusEnum.PAY_SUCCESS, com.yunke.aioutbound.bean.PayStatusEnum.PAY_FAILED, com.yunke.aioutbound.bean.PayStatusEnum.IN_PROCESSING, com.yunke.aioutbound.bean.PayStatusEnum.CLOSED});
    }

    static PayStatusEnum()
    {
        com.yunke.aioutbound.bean.PayStatusEnum.PAY_SUCCESS = new com.yunke.aioutbound.bean.PayStatusEnum("PAY_SUCCESS", 0, 2, com.yunke.lib_common.R$string.pay_success);
        com.yunke.aioutbound.bean.PayStatusEnum.PAY_FAILED = new com.yunke.aioutbound.bean.PayStatusEnum("PAY_FAILED", 1, 3, com.yunke.lib_common.R$string.pay_failed);
        com.yunke.aioutbound.bean.PayStatusEnum.IN_PROCESSING = new com.yunke.aioutbound.bean.PayStatusEnum("IN_PROCESSING", 2, 1, com.yunke.lib_common.R$string.in_processing);
        com.yunke.aioutbound.bean.PayStatusEnum.CLOSED = new com.yunke.aioutbound.bean.PayStatusEnum("CLOSED", 3, 4, com.yunke.lib_common.R$string.pay_closed);
        kotlin.enums.EnumEntries v0_6 = com.yunke.aioutbound.bean.PayStatusEnum.$values();
        com.yunke.aioutbound.bean.PayStatusEnum.$VALUES = v0_6;
        com.yunke.aioutbound.bean.PayStatusEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_6);
        return;
    }

    private PayStatusEnum(String p1, int p2, int p3, int p4)
    {
        super(p1, p2);
        super.type = p3;
        super.msgRes = p4;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.aioutbound.bean.PayStatusEnum.$ENTRIES;
    }

    public static com.yunke.aioutbound.bean.PayStatusEnum valueOf(String p1)
    {
        return ((com.yunke.aioutbound.bean.PayStatusEnum) Enum.valueOf(com.yunke.aioutbound.bean.PayStatusEnum, p1));
    }

    public static com.yunke.aioutbound.bean.PayStatusEnum[] values()
    {
        return ((com.yunke.aioutbound.bean.PayStatusEnum[]) com.yunke.aioutbound.bean.PayStatusEnum.$VALUES.clone());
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
