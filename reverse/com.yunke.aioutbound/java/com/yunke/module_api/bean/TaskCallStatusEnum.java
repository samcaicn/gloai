package com.yunke.module_api.bean;
public final enum class TaskCallStatusEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.TaskCallStatusEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.TaskCallStatusEnum ALL;
    public static final enum com.yunke.module_api.bean.TaskCallStatusEnum CALL_MADE;
    public static final enum com.yunke.module_api.bean.TaskCallStatusEnum CONNECTED;
    public static final com.yunke.module_api.bean.TaskCallStatusEnum$Companion Companion;
    public static final enum com.yunke.module_api.bean.TaskCallStatusEnum GIVE_UP_CALLING;
    public static final enum com.yunke.module_api.bean.TaskCallStatusEnum NOT_CONNECTED;
    public static final enum com.yunke.module_api.bean.TaskCallStatusEnum NOT_SUBMITTED;
    public static final enum com.yunke.module_api.bean.TaskCallStatusEnum RECEIVED_ALREADY;
    public static final enum com.yunke.module_api.bean.TaskCallStatusEnum SUBMITTED;
    public static final enum com.yunke.module_api.bean.TaskCallStatusEnum UN_CALL;
    private final int msgRes;
    private final int status;

    private static final synthetic com.yunke.module_api.bean.TaskCallStatusEnum[] $values()
    {
        com.yunke.module_api.bean.TaskCallStatusEnum v2 = com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED;
        com.yunke.module_api.bean.TaskCallStatusEnum v4 = com.yunke.module_api.bean.TaskCallStatusEnum.RECEIVED_ALREADY;
        com.yunke.module_api.bean.TaskCallStatusEnum v6 = com.yunke.module_api.bean.TaskCallStatusEnum.SUBMITTED;
        return new com.yunke.module_api.bean.TaskCallStatusEnum[] {com.yunke.module_api.bean.TaskCallStatusEnum.ALL, com.yunke.module_api.bean.TaskCallStatusEnum.CALL_MADE});
    }

    static TaskCallStatusEnum()
    {
        com.yunke.module_api.bean.TaskCallStatusEnum.ALL = new com.yunke.module_api.bean.TaskCallStatusEnum("ALL", 0, -1, com.yunke.lib_common.R$string.call_status_all);
        com.yunke.module_api.bean.TaskCallStatusEnum.UN_CALL = new com.yunke.module_api.bean.TaskCallStatusEnum("UN_CALL", 1, 1, com.yunke.lib_common.R$string.not_dialed);
        com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED = new com.yunke.module_api.bean.TaskCallStatusEnum("NOT_CONNECTED", 2, 2, com.yunke.lib_common.R$string.not_connected);
        com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED = new com.yunke.module_api.bean.TaskCallStatusEnum("CONNECTED", 3, 3, com.yunke.lib_common.R$string.connected);
        com.yunke.module_api.bean.TaskCallStatusEnum.RECEIVED_ALREADY = new com.yunke.module_api.bean.TaskCallStatusEnum("RECEIVED_ALREADY", 4, 4, com.yunke.lib_common.R$string.call_status_received_already);
        com.yunke.module_api.bean.TaskCallStatusEnum.NOT_SUBMITTED = new com.yunke.module_api.bean.TaskCallStatusEnum("NOT_SUBMITTED", 5, 5, com.yunke.lib_common.R$string.call_status_not_submitted);
        com.yunke.module_api.bean.TaskCallStatusEnum.SUBMITTED = new com.yunke.module_api.bean.TaskCallStatusEnum("SUBMITTED", 6, 6, com.yunke.lib_common.R$string.call_status_submitted);
        com.yunke.module_api.bean.TaskCallStatusEnum.GIVE_UP_CALLING = new com.yunke.module_api.bean.TaskCallStatusEnum("GIVE_UP_CALLING", 7, 7, com.yunke.lib_common.R$string.give_up_calling);
        com.yunke.module_api.bean.TaskCallStatusEnum.CALL_MADE = new com.yunke.module_api.bean.TaskCallStatusEnum("CALL_MADE", 8, 999, com.yunke.lib_common.R$string.call_made);
        com.yunke.module_api.bean.TaskCallStatusEnum$Companion v0_17 = com.yunke.module_api.bean.TaskCallStatusEnum.$values();
        com.yunke.module_api.bean.TaskCallStatusEnum.$VALUES = v0_17;
        com.yunke.module_api.bean.TaskCallStatusEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_17);
        com.yunke.module_api.bean.TaskCallStatusEnum.Companion = new com.yunke.module_api.bean.TaskCallStatusEnum$Companion(0);
        return;
    }

    private TaskCallStatusEnum(String p1, int p2, int p3, int p4)
    {
        super(p1, p2);
        super.status = p3;
        super.msgRes = p4;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.TaskCallStatusEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.TaskCallStatusEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.TaskCallStatusEnum) Enum.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum, p1));
    }

    public static com.yunke.module_api.bean.TaskCallStatusEnum[] values()
    {
        return ((com.yunke.module_api.bean.TaskCallStatusEnum[]) com.yunke.module_api.bean.TaskCallStatusEnum.$VALUES.clone());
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
