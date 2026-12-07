package com.yunke.module_api.bean;
public final enum class TaskOperationEnum extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.module_api.bean.TaskOperationEnum[] $VALUES;
    public static final enum com.yunke.module_api.bean.TaskOperationEnum TASK_CREATE;
    public static final enum com.yunke.module_api.bean.TaskOperationEnum TASK_PAUSE;
    public static final enum com.yunke.module_api.bean.TaskOperationEnum TASK_START;
    private final String type;

    private static final synthetic com.yunke.module_api.bean.TaskOperationEnum[] $values()
    {
        return new com.yunke.module_api.bean.TaskOperationEnum[] {com.yunke.module_api.bean.TaskOperationEnum.TASK_CREATE, com.yunke.module_api.bean.TaskOperationEnum.TASK_START, com.yunke.module_api.bean.TaskOperationEnum.TASK_PAUSE});
    }

    static TaskOperationEnum()
    {
        com.yunke.module_api.bean.TaskOperationEnum.TASK_CREATE = new com.yunke.module_api.bean.TaskOperationEnum("TASK_CREATE", 0, "task_create");
        com.yunke.module_api.bean.TaskOperationEnum.TASK_START = new com.yunke.module_api.bean.TaskOperationEnum("TASK_START", 1, "task_start");
        com.yunke.module_api.bean.TaskOperationEnum.TASK_PAUSE = new com.yunke.module_api.bean.TaskOperationEnum("TASK_PAUSE", 2, "task_pause");
        kotlin.enums.EnumEntries v0_4 = com.yunke.module_api.bean.TaskOperationEnum.$values();
        com.yunke.module_api.bean.TaskOperationEnum.$VALUES = v0_4;
        com.yunke.module_api.bean.TaskOperationEnum.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_4);
        return;
    }

    private TaskOperationEnum(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.module_api.bean.TaskOperationEnum.$ENTRIES;
    }

    public static com.yunke.module_api.bean.TaskOperationEnum valueOf(String p1)
    {
        return ((com.yunke.module_api.bean.TaskOperationEnum) Enum.valueOf(com.yunke.module_api.bean.TaskOperationEnum, p1));
    }

    public static com.yunke.module_api.bean.TaskOperationEnum[] values()
    {
        return ((com.yunke.module_api.bean.TaskOperationEnum[]) com.yunke.module_api.bean.TaskOperationEnum.$VALUES.clone());
    }

    public final String getType()
    {
        return this.type;
    }
}
