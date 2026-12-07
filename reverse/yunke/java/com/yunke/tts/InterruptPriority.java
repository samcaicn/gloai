package com.yunke.tts;
public final enum class InterruptPriority extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.tts.InterruptPriority[] $VALUES;
    public static final enum com.yunke.tts.InterruptPriority AFTER_PARAGRAPH;
    public static final enum com.yunke.tts.InterruptPriority AFTER_SENTENCE;
    public static final enum com.yunke.tts.InterruptPriority IMMEDIATE;

    private static final synthetic com.yunke.tts.InterruptPriority[] $values()
    {
        return new com.yunke.tts.InterruptPriority[] {com.yunke.tts.InterruptPriority.IMMEDIATE, com.yunke.tts.InterruptPriority.AFTER_SENTENCE, com.yunke.tts.InterruptPriority.AFTER_PARAGRAPH});
    }

    static InterruptPriority()
    {
        com.yunke.tts.InterruptPriority.IMMEDIATE = new com.yunke.tts.InterruptPriority("IMMEDIATE", 0);
        com.yunke.tts.InterruptPriority.AFTER_SENTENCE = new com.yunke.tts.InterruptPriority("AFTER_SENTENCE", 1);
        com.yunke.tts.InterruptPriority.AFTER_PARAGRAPH = new com.yunke.tts.InterruptPriority("AFTER_PARAGRAPH", 2);
        kotlin.enums.a v0_3 = com.yunke.tts.InterruptPriority.$values();
        com.yunke.tts.InterruptPriority.$VALUES = v0_3;
        com.yunke.tts.InterruptPriority.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private InterruptPriority(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.tts.InterruptPriority.$ENTRIES;
    }

    public static com.yunke.tts.InterruptPriority valueOf(String p1)
    {
        return ((com.yunke.tts.InterruptPriority) Enum.valueOf(com.yunke.tts.InterruptPriority, p1));
    }

    public static com.yunke.tts.InterruptPriority[] values()
    {
        return ((com.yunke.tts.InterruptPriority[]) com.yunke.tts.InterruptPriority.$VALUES.clone());
    }
}
