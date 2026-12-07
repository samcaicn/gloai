package com.yunke.module_api.bean;
public final enum class TaskEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.TaskEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.TaskEnum COMPLETE;
    public static final com.yunke.module_api.bean.TaskEnum$Companion Companion;
    public static final enum com.yunke.module_api.bean.TaskEnum EXPIRED;
    public static final enum com.yunke.module_api.bean.TaskEnum IN_PROGRESS;
    public static final enum com.yunke.module_api.bean.TaskEnum NOT_STARTED;
    public static final enum com.yunke.module_api.bean.TaskEnum PAUSE;
    public static final enum com.yunke.module_api.bean.TaskEnum TERMINATED;
    private final int msgRes;
    private final int status;

    private static final synthetic com.yunke.module_api.bean.TaskEnum[] $values()
    {
        com.yunke.module_api.bean.TaskEnum v2 = com.yunke.module_api.bean.TaskEnum.EXPIRED;
        com.yunke.module_api.bean.TaskEnum v4 = com.yunke.module_api.bean.TaskEnum.TERMINATED;
        return new com.yunke.module_api.bean.TaskEnum[] {com.yunke.module_api.bean.TaskEnum.NOT_STARTED, com.yunke.module_api.bean.TaskEnum.PAUSE});
    }

    static TaskEnum()
    {
        com.yunke.module_api.bean.TaskEnum.NOT_STARTED = new com.yunke.module_api.bean.TaskEnum("NOT_STARTED", 0, 1, com.yunke.lib_common.R$string.task_status_not_started);
        com.yunke.module_api.bean.TaskEnum.IN_PROGRESS = new com.yunke.module_api.bean.TaskEnum("IN_PROGRESS", 1, 2, com.yunke.lib_common.R$string.task_status_in_progress);
        com.yunke.module_api.bean.TaskEnum.EXPIRED = new com.yunke.module_api.bean.TaskEnum("EXPIRED", 2, 3, com.yunke.lib_common.R$string.task_status_expired);
        com.yunke.module_api.bean.TaskEnum.COMPLETE = new com.yunke.module_api.bean.TaskEnum("COMPLETE", 3, 4, com.yunke.lib_common.R$string.task_status_complete);
        com.yunke.module_api.bean.TaskEnum.TERMINATED = new com.yunke.module_api.bean.TaskEnum("TERMINATED", 4, 5, com.yunke.lib_common.R$string.task_status_terminated);
        com.yunke.module_api.bean.TaskEnum.PAUSE = new com.yunke.module_api.bean.TaskEnum("PAUSE", 5, 101, com.yunke.lib_common.R$string.task_status_pause);
        com.yunke.module_api.bean.TaskEnum$Companion v0_10 = com.yunke.module_api.bean.TaskEnum.$values();
        com.yunke.module_api.bean.TaskEnum.$VALUES = v0_10;
        com.yunke.module_api.bean.TaskEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_10);
        com.yunke.module_api.bean.TaskEnum.Companion = new com.yunke.module_api.bean.TaskEnum$Companion(0);
        return;
    }

    private TaskEnum(String p1, int p2, int p3, int p4)
    {
        super(p1, p2);
        super.status = p3;
        super.msgRes = p4;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.TaskEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.TaskEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.TaskEnum) Enum.valueOf(com.yunke.module_api.bean.TaskEnum, p1));
    }

    public static com.yunke.module_api.bean.TaskEnum[] values()
    {
        return ((com.yunke.module_api.bean.TaskEnum[]) com.yunke.module_api.bean.TaskEnum.$VALUES.clone());
    }

    public final int getKey()
    {
        return this.status;
    }

    public final String getValue(android.content.Context p1)
    {
        p1.getClass();
        String v0_2 = p1.getString(this.msgRes);
        v0_2.getClass();
        return v0_2;
    }
}
