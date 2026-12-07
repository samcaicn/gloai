package com.yunke.tts;
public final enum class TTSEmotion$VoiceCategory extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.tts.TTSEmotion$VoiceCategory[] $VALUES;
    public static final enum com.yunke.tts.TTSEmotion$VoiceCategory CHINESE;
    public static final enum com.yunke.tts.TTSEmotion$VoiceCategory ENGLISH;
    private final String label;

    private static final synthetic com.yunke.tts.TTSEmotion$VoiceCategory[] $values()
    {
        return new com.yunke.tts.TTSEmotion$VoiceCategory[] {com.yunke.tts.TTSEmotion$VoiceCategory.CHINESE, com.yunke.tts.TTSEmotion$VoiceCategory.ENGLISH});
    }

    static TTSEmotion$VoiceCategory()
    {
        com.yunke.tts.TTSEmotion$VoiceCategory.CHINESE = new com.yunke.tts.TTSEmotion$VoiceCategory("CHINESE", 0, "中文音色");
        com.yunke.tts.TTSEmotion$VoiceCategory.ENGLISH = new com.yunke.tts.TTSEmotion$VoiceCategory("ENGLISH", 1, "英文音色");
        kotlin.enums.a v0_2 = com.yunke.tts.TTSEmotion$VoiceCategory.$values();
        com.yunke.tts.TTSEmotion$VoiceCategory.$VALUES = v0_2;
        com.yunke.tts.TTSEmotion$VoiceCategory.$ENTRIES = kotlin.enums.b.a(v0_2);
        return;
    }

    private TTSEmotion$VoiceCategory(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.label = p3;
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.tts.TTSEmotion$VoiceCategory.$ENTRIES;
    }

    public static com.yunke.tts.TTSEmotion$VoiceCategory valueOf(String p1)
    {
        return ((com.yunke.tts.TTSEmotion$VoiceCategory) Enum.valueOf(com.yunke.tts.TTSEmotion$VoiceCategory, p1));
    }

    public static com.yunke.tts.TTSEmotion$VoiceCategory[] values()
    {
        return ((com.yunke.tts.TTSEmotion$VoiceCategory[]) com.yunke.tts.TTSEmotion$VoiceCategory.$VALUES.clone());
    }

    public final String getLabel()
    {
        return this.label;
    }
}
