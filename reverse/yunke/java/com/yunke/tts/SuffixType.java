package com.yunke.tts;
public final enum class SuffixType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.tts.SuffixType[] $VALUES;
    public static final enum com.yunke.tts.SuffixType BACK_TO_TOPIC;
    public static final enum com.yunke.tts.SuffixType CONTINUE_SCRIPT;
    public static final enum com.yunke.tts.SuffixType CUSTOM;
    public static final enum com.yunke.tts.SuffixType HOPE_HELPFUL;
    public static final enum com.yunke.tts.SuffixType NEXT_TOPIC;
    public static final enum com.yunke.tts.SuffixType NONE;
    public static final enum com.yunke.tts.SuffixType THANKS;

    private static final synthetic com.yunke.tts.SuffixType[] $values()
    {
        com.yunke.tts.SuffixType v2 = com.yunke.tts.SuffixType.BACK_TO_TOPIC;
        com.yunke.tts.SuffixType v4 = com.yunke.tts.SuffixType.THANKS;
        return new com.yunke.tts.SuffixType[] {com.yunke.tts.SuffixType.CUSTOM, com.yunke.tts.SuffixType.NONE});
    }

    static SuffixType()
    {
        com.yunke.tts.SuffixType.CUSTOM = new com.yunke.tts.SuffixType("CUSTOM", 0);
        com.yunke.tts.SuffixType.CONTINUE_SCRIPT = new com.yunke.tts.SuffixType("CONTINUE_SCRIPT", 1);
        com.yunke.tts.SuffixType.BACK_TO_TOPIC = new com.yunke.tts.SuffixType("BACK_TO_TOPIC", 2);
        com.yunke.tts.SuffixType.NEXT_TOPIC = new com.yunke.tts.SuffixType("NEXT_TOPIC", 3);
        com.yunke.tts.SuffixType.THANKS = new com.yunke.tts.SuffixType("THANKS", 4);
        com.yunke.tts.SuffixType.HOPE_HELPFUL = new com.yunke.tts.SuffixType("HOPE_HELPFUL", 5);
        com.yunke.tts.SuffixType.NONE = new com.yunke.tts.SuffixType("NONE", 6);
        kotlin.enums.a v0_12 = com.yunke.tts.SuffixType.$values();
        com.yunke.tts.SuffixType.$VALUES = v0_12;
        com.yunke.tts.SuffixType.$ENTRIES = kotlin.enums.b.a(v0_12);
        return;
    }

    private SuffixType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.tts.SuffixType.$ENTRIES;
    }

    public static com.yunke.tts.SuffixType valueOf(String p1)
    {
        return ((com.yunke.tts.SuffixType) Enum.valueOf(com.yunke.tts.SuffixType, p1));
    }

    public static com.yunke.tts.SuffixType[] values()
    {
        return ((com.yunke.tts.SuffixType[]) com.yunke.tts.SuffixType.$VALUES.clone());
    }
}
