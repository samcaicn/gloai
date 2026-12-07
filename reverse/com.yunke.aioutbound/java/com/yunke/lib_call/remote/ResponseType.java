package com.yunke.lib_call.remote;
public final enum class ResponseType extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_call.remote.ResponseType[] $VALUES;
    public static final enum com.yunke.lib_call.remote.ResponseType ACK;
    public static final enum com.yunke.lib_call.remote.ResponseType DIALOG;
    public static final enum com.yunke.lib_call.remote.ResponseType HEARTBEAT;
    public static final enum com.yunke.lib_call.remote.ResponseType LOG_TRANSFER;
    public static final enum com.yunke.lib_call.remote.ResponseType OFFLINE;
    public static final enum com.yunke.lib_call.remote.ResponseType STATUS;
    public static final enum com.yunke.lib_call.remote.ResponseType TASK_SUMMARY;
    private final String value;

    private static final synthetic com.yunke.lib_call.remote.ResponseType[] $values()
    {
        com.yunke.lib_call.remote.ResponseType v2 = com.yunke.lib_call.remote.ResponseType.HEARTBEAT;
        com.yunke.lib_call.remote.ResponseType v4 = com.yunke.lib_call.remote.ResponseType.DIALOG;
        return new com.yunke.lib_call.remote.ResponseType[] {com.yunke.lib_call.remote.ResponseType.ACK, com.yunke.lib_call.remote.ResponseType.LOG_TRANSFER});
    }

    static ResponseType()
    {
        com.yunke.lib_call.remote.ResponseType.ACK = new com.yunke.lib_call.remote.ResponseType("ACK", 0, "ack");
        com.yunke.lib_call.remote.ResponseType.STATUS = new com.yunke.lib_call.remote.ResponseType("STATUS", 1, "status");
        com.yunke.lib_call.remote.ResponseType.HEARTBEAT = new com.yunke.lib_call.remote.ResponseType("HEARTBEAT", 2, "heartbeat");
        com.yunke.lib_call.remote.ResponseType.OFFLINE = new com.yunke.lib_call.remote.ResponseType("OFFLINE", 3, "offline");
        com.yunke.lib_call.remote.ResponseType.DIALOG = new com.yunke.lib_call.remote.ResponseType("DIALOG", 4, "dialog");
        com.yunke.lib_call.remote.ResponseType.TASK_SUMMARY = new com.yunke.lib_call.remote.ResponseType("TASK_SUMMARY", 5, "task_summary");
        com.yunke.lib_call.remote.ResponseType.LOG_TRANSFER = new com.yunke.lib_call.remote.ResponseType("LOG_TRANSFER", 6, "log_transfer");
        kotlin.enums.EnumEntries v0_13 = com.yunke.lib_call.remote.ResponseType.$values();
        com.yunke.lib_call.remote.ResponseType.$VALUES = v0_13;
        com.yunke.lib_call.remote.ResponseType.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_13);
        return;
    }

    private ResponseType(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.value = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_call.remote.ResponseType.$ENTRIES;
    }

    public static com.yunke.lib_call.remote.ResponseType valueOf(String p1)
    {
        return ((com.yunke.lib_call.remote.ResponseType) Enum.valueOf(com.yunke.lib_call.remote.ResponseType, p1));
    }

    public static com.yunke.lib_call.remote.ResponseType[] values()
    {
        return ((com.yunke.lib_call.remote.ResponseType[]) com.yunke.lib_call.remote.ResponseType.$VALUES.clone());
    }

    public final String getValue()
    {
        return this.value;
    }
}
