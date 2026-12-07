package com.yunke.module_api.bean;
public final enum class TaskStatusEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.TaskStatusEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.TaskStatusEnum PAUSE;
    public static final enum com.yunke.module_api.bean.TaskStatusEnum START;
    private final int type;

    private static final synthetic com.yunke.module_api.bean.TaskStatusEnum[] $values()
    {
        return new com.yunke.module_api.bean.TaskStatusEnum[] {com.yunke.module_api.bean.TaskStatusEnum.START, com.yunke.module_api.bean.TaskStatusEnum.PAUSE});
    }

    static TaskStatusEnum()
    {
        com.yunke.module_api.bean.TaskStatusEnum.START = new com.yunke.module_api.bean.TaskStatusEnum("START", 0, 0);
        com.yunke.module_api.bean.TaskStatusEnum.PAUSE = new com.yunke.module_api.bean.TaskStatusEnum("PAUSE", 1, 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.module_api.bean.TaskStatusEnum.$values();
        com.yunke.module_api.bean.TaskStatusEnum.$VALUES = v0_1;
        com.yunke.module_api.bean.TaskStatusEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private TaskStatusEnum(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.TaskStatusEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.TaskStatusEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.TaskStatusEnum) Enum.valueOf(com.yunke.module_api.bean.TaskStatusEnum, p1));
    }

    public static com.yunke.module_api.bean.TaskStatusEnum[] values()
    {
        return ((com.yunke.module_api.bean.TaskStatusEnum[]) com.yunke.module_api.bean.TaskStatusEnum.$VALUES.clone());
    }

    public final int getType()
    {
        return this.type;
    }
}
