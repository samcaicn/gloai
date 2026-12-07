package com.yunke.lib_call.postcall;
public final enum class StepStatus extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_call.postcall.StepStatus[] $VALUES;
    public static final enum com.yunke.lib_call.postcall.StepStatus FAILED;
    public static final enum com.yunke.lib_call.postcall.StepStatus PENDING;
    public static final enum com.yunke.lib_call.postcall.StepStatus RUNNING;
    public static final enum com.yunke.lib_call.postcall.StepStatus SKIPPED;
    public static final enum com.yunke.lib_call.postcall.StepStatus SUCCESS;

    private static final synthetic com.yunke.lib_call.postcall.StepStatus[] $values()
    {
        return new com.yunke.lib_call.postcall.StepStatus[] {com.yunke.lib_call.postcall.StepStatus.PENDING, com.yunke.lib_call.postcall.StepStatus.RUNNING, com.yunke.lib_call.postcall.StepStatus.SUCCESS, com.yunke.lib_call.postcall.StepStatus.SKIPPED, com.yunke.lib_call.postcall.StepStatus.FAILED});
    }

    static StepStatus()
    {
        com.yunke.lib_call.postcall.StepStatus.PENDING = new com.yunke.lib_call.postcall.StepStatus("PENDING", 0);
        com.yunke.lib_call.postcall.StepStatus.RUNNING = new com.yunke.lib_call.postcall.StepStatus("RUNNING", 1);
        com.yunke.lib_call.postcall.StepStatus.SUCCESS = new com.yunke.lib_call.postcall.StepStatus("SUCCESS", 2);
        com.yunke.lib_call.postcall.StepStatus.SKIPPED = new com.yunke.lib_call.postcall.StepStatus("SKIPPED", 3);
        com.yunke.lib_call.postcall.StepStatus.FAILED = new com.yunke.lib_call.postcall.StepStatus("FAILED", 4);
        kotlin.enums.EnumEntries v0_7 = com.yunke.lib_call.postcall.StepStatus.$values();
        com.yunke.lib_call.postcall.StepStatus.$VALUES = v0_7;
        com.yunke.lib_call.postcall.StepStatus.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_7);
        return;
    }

    private StepStatus(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_call.postcall.StepStatus.$ENTRIES;
    }

    public static com.yunke.lib_call.postcall.StepStatus valueOf(String p1)
    {
        return ((com.yunke.lib_call.postcall.StepStatus) Enum.valueOf(com.yunke.lib_call.postcall.StepStatus, p1));
    }

    public static com.yunke.lib_call.postcall.StepStatus[] values()
    {
        return ((com.yunke.lib_call.postcall.StepStatus[]) com.yunke.lib_call.postcall.StepStatus.$VALUES.clone());
    }
}
