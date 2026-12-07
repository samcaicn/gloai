package com.yunke.tts;
public final enum class TTSConfig$InterruptTransitionMode extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.tts.TTSConfig$InterruptTransitionMode[] $VALUES;
    public static final enum com.yunke.tts.TTSConfig$InterruptTransitionMode IMMEDIATE;
    public static final enum com.yunke.tts.TTSConfig$InterruptTransitionMode NATURAL;

    private static final synthetic com.yunke.tts.TTSConfig$InterruptTransitionMode[] $values()
    {
        return new com.yunke.tts.TTSConfig$InterruptTransitionMode[] {com.yunke.tts.TTSConfig$InterruptTransitionMode.NATURAL, com.yunke.tts.TTSConfig$InterruptTransitionMode.IMMEDIATE});
    }

    static TTSConfig$InterruptTransitionMode()
    {
        com.yunke.tts.TTSConfig$InterruptTransitionMode.NATURAL = new com.yunke.tts.TTSConfig$InterruptTransitionMode("NATURAL", 0);
        com.yunke.tts.TTSConfig$InterruptTransitionMode.IMMEDIATE = new com.yunke.tts.TTSConfig$InterruptTransitionMode("IMMEDIATE", 1);
        kotlin.enums.a v0_1 = com.yunke.tts.TTSConfig$InterruptTransitionMode.$values();
        com.yunke.tts.TTSConfig$InterruptTransitionMode.$VALUES = v0_1;
        com.yunke.tts.TTSConfig$InterruptTransitionMode.$ENTRIES = kotlin.enums.b.a(v0_1);
        return;
    }

    private TTSConfig$InterruptTransitionMode(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.tts.TTSConfig$InterruptTransitionMode.$ENTRIES;
    }

    public static com.yunke.tts.TTSConfig$InterruptTransitionMode valueOf(String p1)
    {
        return ((com.yunke.tts.TTSConfig$InterruptTransitionMode) Enum.valueOf(com.yunke.tts.TTSConfig$InterruptTransitionMode, p1));
    }

    public static com.yunke.tts.TTSConfig$InterruptTransitionMode[] values()
    {
        return ((com.yunke.tts.TTSConfig$InterruptTransitionMode[]) com.yunke.tts.TTSConfig$InterruptTransitionMode.$VALUES.clone());
    }
}
