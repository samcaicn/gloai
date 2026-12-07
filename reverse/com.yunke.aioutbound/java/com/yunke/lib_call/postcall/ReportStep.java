package com.yunke.lib_call.postcall;
public final enum class ReportStep extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_call.postcall.ReportStep[] $VALUES;
    public static final enum com.yunke.lib_call.postcall.ReportStep ADD_WECHAT;
    public static final enum com.yunke.lib_call.postcall.ReportStep ANALYZE_WAIT;
    public static final enum com.yunke.lib_call.postcall.ReportStep ASSISTANT_NOTIFY;
    public static final enum com.yunke.lib_call.postcall.ReportStep BILLING;
    public static final enum com.yunke.lib_call.postcall.ReportStep CHANNEL;
    public static final enum com.yunke.lib_call.postcall.ReportStep DIALOGUE;
    public static final enum com.yunke.lib_call.postcall.ReportStep LOCAL_INSERT;
    public static final enum com.yunke.lib_call.postcall.ReportStep MEDIA;
    public static final enum com.yunke.lib_call.postcall.ReportStep NON_TASK_CALL_REPORT;
    public static final enum com.yunke.lib_call.postcall.ReportStep POST_MESSAGE;
    public static final enum com.yunke.lib_call.postcall.ReportStep RESULT_SUBMIT;
    public static final enum com.yunke.lib_call.postcall.ReportStep TASK_STATUS;

    private static final synthetic com.yunke.lib_call.postcall.ReportStep[] $values()
    {
        com.yunke.lib_call.postcall.ReportStep v2 = com.yunke.lib_call.postcall.ReportStep.NON_TASK_CALL_REPORT;
        com.yunke.lib_call.postcall.ReportStep v4 = com.yunke.lib_call.postcall.ReportStep.MEDIA;
        com.yunke.lib_call.postcall.ReportStep v6 = com.yunke.lib_call.postcall.ReportStep.CHANNEL;
        com.yunke.lib_call.postcall.ReportStep v8 = com.yunke.lib_call.postcall.ReportStep.RESULT_SUBMIT;
        com.yunke.lib_call.postcall.ReportStep v10 = com.yunke.lib_call.postcall.ReportStep.ADD_WECHAT;
        return new com.yunke.lib_call.postcall.ReportStep[] {com.yunke.lib_call.postcall.ReportStep.LOCAL_INSERT, com.yunke.lib_call.postcall.ReportStep.POST_MESSAGE});
    }

    static ReportStep()
    {
        com.yunke.lib_call.postcall.ReportStep.LOCAL_INSERT = new com.yunke.lib_call.postcall.ReportStep("LOCAL_INSERT", 0);
        com.yunke.lib_call.postcall.ReportStep.TASK_STATUS = new com.yunke.lib_call.postcall.ReportStep("TASK_STATUS", 1);
        com.yunke.lib_call.postcall.ReportStep.NON_TASK_CALL_REPORT = new com.yunke.lib_call.postcall.ReportStep("NON_TASK_CALL_REPORT", 2);
        com.yunke.lib_call.postcall.ReportStep.BILLING = new com.yunke.lib_call.postcall.ReportStep("BILLING", 3);
        com.yunke.lib_call.postcall.ReportStep.MEDIA = new com.yunke.lib_call.postcall.ReportStep("MEDIA", 4);
        com.yunke.lib_call.postcall.ReportStep.DIALOGUE = new com.yunke.lib_call.postcall.ReportStep("DIALOGUE", 5);
        com.yunke.lib_call.postcall.ReportStep.CHANNEL = new com.yunke.lib_call.postcall.ReportStep("CHANNEL", 6);
        com.yunke.lib_call.postcall.ReportStep.ANALYZE_WAIT = new com.yunke.lib_call.postcall.ReportStep("ANALYZE_WAIT", 7);
        com.yunke.lib_call.postcall.ReportStep.RESULT_SUBMIT = new com.yunke.lib_call.postcall.ReportStep("RESULT_SUBMIT", 8);
        com.yunke.lib_call.postcall.ReportStep.ASSISTANT_NOTIFY = new com.yunke.lib_call.postcall.ReportStep("ASSISTANT_NOTIFY", 9);
        com.yunke.lib_call.postcall.ReportStep.ADD_WECHAT = new com.yunke.lib_call.postcall.ReportStep("ADD_WECHAT", 10);
        com.yunke.lib_call.postcall.ReportStep.POST_MESSAGE = new com.yunke.lib_call.postcall.ReportStep("POST_MESSAGE", 11);
        kotlin.enums.EnumEntries v0_23 = com.yunke.lib_call.postcall.ReportStep.$values();
        com.yunke.lib_call.postcall.ReportStep.$VALUES = v0_23;
        com.yunke.lib_call.postcall.ReportStep.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_23);
        return;
    }

    private ReportStep(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_call.postcall.ReportStep.$ENTRIES;
    }

    public static com.yunke.lib_call.postcall.ReportStep valueOf(String p1)
    {
        return ((com.yunke.lib_call.postcall.ReportStep) Enum.valueOf(com.yunke.lib_call.postcall.ReportStep, p1));
    }

    public static com.yunke.lib_call.postcall.ReportStep[] values()
    {
        return ((com.yunke.lib_call.postcall.ReportStep[]) com.yunke.lib_call.postcall.ReportStep.$VALUES.clone());
    }
}
