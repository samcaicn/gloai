package com.yunke.tts;
public final enum class TTSAudioPlayerFactory$PlayerType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.tts.TTSAudioPlayerFactory$PlayerType[] $VALUES;
    public static final enum com.yunke.tts.TTSAudioPlayerFactory$PlayerType AUDIO_TRACK;
    public static final enum com.yunke.tts.TTSAudioPlayerFactory$PlayerType EXO_PLAYER;

    private static final synthetic com.yunke.tts.TTSAudioPlayerFactory$PlayerType[] $values()
    {
        return new com.yunke.tts.TTSAudioPlayerFactory$PlayerType[] {com.yunke.tts.TTSAudioPlayerFactory$PlayerType.AUDIO_TRACK, com.yunke.tts.TTSAudioPlayerFactory$PlayerType.EXO_PLAYER});
    }

    static TTSAudioPlayerFactory$PlayerType()
    {
        com.yunke.tts.TTSAudioPlayerFactory$PlayerType.AUDIO_TRACK = new com.yunke.tts.TTSAudioPlayerFactory$PlayerType("AUDIO_TRACK", 0);
        com.yunke.tts.TTSAudioPlayerFactory$PlayerType.EXO_PLAYER = new com.yunke.tts.TTSAudioPlayerFactory$PlayerType("EXO_PLAYER", 1);
        kotlin.enums.a v0_1 = com.yunke.tts.TTSAudioPlayerFactory$PlayerType.$values();
        com.yunke.tts.TTSAudioPlayerFactory$PlayerType.$VALUES = v0_1;
        com.yunke.tts.TTSAudioPlayerFactory$PlayerType.$ENTRIES = kotlin.enums.b.a(v0_1);
        return;
    }

    private TTSAudioPlayerFactory$PlayerType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.tts.TTSAudioPlayerFactory$PlayerType.$ENTRIES;
    }

    public static com.yunke.tts.TTSAudioPlayerFactory$PlayerType valueOf(String p1)
    {
        return ((com.yunke.tts.TTSAudioPlayerFactory$PlayerType) Enum.valueOf(com.yunke.tts.TTSAudioPlayerFactory$PlayerType, p1));
    }

    public static com.yunke.tts.TTSAudioPlayerFactory$PlayerType[] values()
    {
        return ((com.yunke.tts.TTSAudioPlayerFactory$PlayerType[]) com.yunke.tts.TTSAudioPlayerFactory$PlayerType.$VALUES.clone());
    }
}
