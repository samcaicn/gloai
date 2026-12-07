package com.yunke.lib_call.postcall;
public final enum class ReportMode extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_call.postcall.ReportMode[] $VALUES;
    public static final enum com.yunke.lib_call.postcall.ReportMode AI_CONNECTED;
    public static final enum com.yunke.lib_call.postcall.ReportMode BARE_RECORD;
    public static final enum com.yunke.lib_call.postcall.ReportMode UNCONNECTED;

    private static final synthetic com.yunke.lib_call.postcall.ReportMode[] $values()
    {
        return new com.yunke.lib_call.postcall.ReportMode[] {com.yunke.lib_call.postcall.ReportMode.AI_CONNECTED, com.yunke.lib_call.postcall.ReportMode.UNCONNECTED, com.yunke.lib_call.postcall.ReportMode.BARE_RECORD});
    }

    static ReportMode()
    {
        com.yunke.lib_call.postcall.ReportMode.AI_CONNECTED = new com.yunke.lib_call.postcall.ReportMode("AI_CONNECTED", 0);
        com.yunke.lib_call.postcall.ReportMode.UNCONNECTED = new com.yunke.lib_call.postcall.ReportMode("UNCONNECTED", 1);
        com.yunke.lib_call.postcall.ReportMode.BARE_RECORD = new com.yunke.lib_call.postcall.ReportMode("BARE_RECORD", 2);
        kotlin.enums.EnumEntries v0_3 = com.yunke.lib_call.postcall.ReportMode.$values();
        com.yunke.lib_call.postcall.ReportMode.$VALUES = v0_3;
        com.yunke.lib_call.postcall.ReportMode.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_3);
        return;
    }

    private ReportMode(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_call.postcall.ReportMode.$ENTRIES;
    }

    public static com.yunke.lib_call.postcall.ReportMode valueOf(String p1)
    {
        return ((com.yunke.lib_call.postcall.ReportMode) Enum.valueOf(com.yunke.lib_call.postcall.ReportMode, p1));
    }

    public static com.yunke.lib_call.postcall.ReportMode[] values()
    {
        return ((com.yunke.lib_call.postcall.ReportMode[]) com.yunke.lib_call.postcall.ReportMode.$VALUES.clone());
    }
}
