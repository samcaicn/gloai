package com.yunke.tts;
public final enum class ITTSAudioPlayer$PlayerState extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.tts.ITTSAudioPlayer$PlayerState[] $VALUES;
    public static final enum com.yunke.tts.ITTSAudioPlayer$PlayerState ERROR;
    public static final enum com.yunke.tts.ITTSAudioPlayer$PlayerState IDLE;
    public static final enum com.yunke.tts.ITTSAudioPlayer$PlayerState PAUSED;
    public static final enum com.yunke.tts.ITTSAudioPlayer$PlayerState PLAYING;
    public static final enum com.yunke.tts.ITTSAudioPlayer$PlayerState PREPARING;
    public static final enum com.yunke.tts.ITTSAudioPlayer$PlayerState STOPPED;

    private static final synthetic com.yunke.tts.ITTSAudioPlayer$PlayerState[] $values()
    {
        com.yunke.tts.ITTSAudioPlayer$PlayerState v2 = com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING;
        com.yunke.tts.ITTSAudioPlayer$PlayerState v4 = com.yunke.tts.ITTSAudioPlayer$PlayerState.STOPPED;
        return new com.yunke.tts.ITTSAudioPlayer$PlayerState[] {com.yunke.tts.ITTSAudioPlayer$PlayerState.IDLE, com.yunke.tts.ITTSAudioPlayer$PlayerState.ERROR});
    }

    static ITTSAudioPlayer$PlayerState()
    {
        com.yunke.tts.ITTSAudioPlayer$PlayerState.IDLE = new com.yunke.tts.ITTSAudioPlayer$PlayerState("IDLE", 0);
        com.yunke.tts.ITTSAudioPlayer$PlayerState.PREPARING = new com.yunke.tts.ITTSAudioPlayer$PlayerState("PREPARING", 1);
        com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING = new com.yunke.tts.ITTSAudioPlayer$PlayerState("PLAYING", 2);
        com.yunke.tts.ITTSAudioPlayer$PlayerState.PAUSED = new com.yunke.tts.ITTSAudioPlayer$PlayerState("PAUSED", 3);
        com.yunke.tts.ITTSAudioPlayer$PlayerState.STOPPED = new com.yunke.tts.ITTSAudioPlayer$PlayerState("STOPPED", 4);
        com.yunke.tts.ITTSAudioPlayer$PlayerState.ERROR = new com.yunke.tts.ITTSAudioPlayer$PlayerState("ERROR", 5);
        kotlin.enums.a v0_10 = com.yunke.tts.ITTSAudioPlayer$PlayerState.$values();
        com.yunke.tts.ITTSAudioPlayer$PlayerState.$VALUES = v0_10;
        com.yunke.tts.ITTSAudioPlayer$PlayerState.$ENTRIES = kotlin.enums.b.a(v0_10);
        return;
    }

    private ITTSAudioPlayer$PlayerState(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.tts.ITTSAudioPlayer$PlayerState.$ENTRIES;
    }

    public static com.yunke.tts.ITTSAudioPlayer$PlayerState valueOf(String p1)
    {
        return ((com.yunke.tts.ITTSAudioPlayer$PlayerState) Enum.valueOf(com.yunke.tts.ITTSAudioPlayer$PlayerState, p1));
    }

    public static com.yunke.tts.ITTSAudioPlayer$PlayerState[] values()
    {
        return ((com.yunke.tts.ITTSAudioPlayer$PlayerState[]) com.yunke.tts.ITTSAudioPlayer$PlayerState.$VALUES.clone());
    }
}
