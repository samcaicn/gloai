package com.yunke.lib_call.remote;
public final enum class CallState extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_call.remote.CallState[] $VALUES;
    public static final enum com.yunke.lib_call.remote.CallState CONNECTED;
    public static final o60 Companion;
    public static final enum com.yunke.lib_call.remote.CallState DIALING;
    public static final enum com.yunke.lib_call.remote.CallState DISCONNECTED;
    public static final enum com.yunke.lib_call.remote.CallState IDLE;
    public static final enum com.yunke.lib_call.remote.CallState RINGING;
    private final String value;

    private static final synthetic com.yunke.lib_call.remote.CallState[] $values()
    {
        return new com.yunke.lib_call.remote.CallState[] {com.yunke.lib_call.remote.CallState.IDLE, com.yunke.lib_call.remote.CallState.DIALING, com.yunke.lib_call.remote.CallState.RINGING, com.yunke.lib_call.remote.CallState.CONNECTED, com.yunke.lib_call.remote.CallState.DISCONNECTED});
    }

    static CallState()
    {
        com.yunke.lib_call.remote.CallState.IDLE = new com.yunke.lib_call.remote.CallState("IDLE", 0, "idle");
        com.yunke.lib_call.remote.CallState.DIALING = new com.yunke.lib_call.remote.CallState("DIALING", 1, "dialing");
        com.yunke.lib_call.remote.CallState.RINGING = new com.yunke.lib_call.remote.CallState("RINGING", 2, "ringing");
        com.yunke.lib_call.remote.CallState.CONNECTED = new com.yunke.lib_call.remote.CallState("CONNECTED", 3, "connected");
        com.yunke.lib_call.remote.CallState.DISCONNECTED = new com.yunke.lib_call.remote.CallState("DISCONNECTED", 4, "disconnected");
        o60 v0_8 = com.yunke.lib_call.remote.CallState.$values();
        com.yunke.lib_call.remote.CallState.$VALUES = v0_8;
        com.yunke.lib_call.remote.CallState.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_8);
        com.yunke.lib_call.remote.CallState.Companion = new o60();
        return;
    }

    private CallState(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.value = p3;
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_call.remote.CallState.$ENTRIES;
    }

    public static com.yunke.lib_call.remote.CallState valueOf(String p1)
    {
        return ((com.yunke.lib_call.remote.CallState) Enum.valueOf(com.yunke.lib_call.remote.CallState, p1));
    }

    public static com.yunke.lib_call.remote.CallState[] values()
    {
        return ((com.yunke.lib_call.remote.CallState[]) com.yunke.lib_call.remote.CallState.$VALUES.clone());
    }

    public final String getValue()
    {
        return this.value;
    }
}
