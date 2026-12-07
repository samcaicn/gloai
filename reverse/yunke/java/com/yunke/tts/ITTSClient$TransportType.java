package com.yunke.tts;
public final enum class ITTSClient$TransportType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.tts.ITTSClient$TransportType[] $VALUES;
    public static final enum com.yunke.tts.ITTSClient$TransportType HTTP;
    public static final enum com.yunke.tts.ITTSClient$TransportType WEBSOCKET;

    private static final synthetic com.yunke.tts.ITTSClient$TransportType[] $values()
    {
        return new com.yunke.tts.ITTSClient$TransportType[] {com.yunke.tts.ITTSClient$TransportType.HTTP, com.yunke.tts.ITTSClient$TransportType.WEBSOCKET});
    }

    static ITTSClient$TransportType()
    {
        com.yunke.tts.ITTSClient$TransportType.HTTP = new com.yunke.tts.ITTSClient$TransportType("HTTP", 0);
        com.yunke.tts.ITTSClient$TransportType.WEBSOCKET = new com.yunke.tts.ITTSClient$TransportType("WEBSOCKET", 1);
        kotlin.enums.a v0_1 = com.yunke.tts.ITTSClient$TransportType.$values();
        com.yunke.tts.ITTSClient$TransportType.$VALUES = v0_1;
        com.yunke.tts.ITTSClient$TransportType.$ENTRIES = kotlin.enums.b.a(v0_1);
        return;
    }

    private ITTSClient$TransportType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.tts.ITTSClient$TransportType.$ENTRIES;
    }

    public static com.yunke.tts.ITTSClient$TransportType valueOf(String p1)
    {
        return ((com.yunke.tts.ITTSClient$TransportType) Enum.valueOf(com.yunke.tts.ITTSClient$TransportType, p1));
    }

    public static com.yunke.tts.ITTSClient$TransportType[] values()
    {
        return ((com.yunke.tts.ITTSClient$TransportType[]) com.yunke.tts.ITTSClient$TransportType.$VALUES.clone());
    }
}
