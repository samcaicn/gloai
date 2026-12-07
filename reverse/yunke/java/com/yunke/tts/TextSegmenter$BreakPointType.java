package com.yunke.tts;
public final enum class TextSegmenter$BreakPointType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.tts.TextSegmenter$BreakPointType[] $VALUES;
    public static final enum com.yunke.tts.TextSegmenter$BreakPointType HALF_SENTENCE_END;
    public static final enum com.yunke.tts.TextSegmenter$BreakPointType PARAGRAPH_END;
    public static final enum com.yunke.tts.TextSegmenter$BreakPointType SENTENCE_END;

    private static final synthetic com.yunke.tts.TextSegmenter$BreakPointType[] $values()
    {
        return new com.yunke.tts.TextSegmenter$BreakPointType[] {com.yunke.tts.TextSegmenter$BreakPointType.HALF_SENTENCE_END, com.yunke.tts.TextSegmenter$BreakPointType.SENTENCE_END, com.yunke.tts.TextSegmenter$BreakPointType.PARAGRAPH_END});
    }

    static TextSegmenter$BreakPointType()
    {
        com.yunke.tts.TextSegmenter$BreakPointType.HALF_SENTENCE_END = new com.yunke.tts.TextSegmenter$BreakPointType("HALF_SENTENCE_END", 0);
        com.yunke.tts.TextSegmenter$BreakPointType.SENTENCE_END = new com.yunke.tts.TextSegmenter$BreakPointType("SENTENCE_END", 1);
        com.yunke.tts.TextSegmenter$BreakPointType.PARAGRAPH_END = new com.yunke.tts.TextSegmenter$BreakPointType("PARAGRAPH_END", 2);
        kotlin.enums.a v0_3 = com.yunke.tts.TextSegmenter$BreakPointType.$values();
        com.yunke.tts.TextSegmenter$BreakPointType.$VALUES = v0_3;
        com.yunke.tts.TextSegmenter$BreakPointType.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private TextSegmenter$BreakPointType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.tts.TextSegmenter$BreakPointType.$ENTRIES;
    }

    public static com.yunke.tts.TextSegmenter$BreakPointType valueOf(String p1)
    {
        return ((com.yunke.tts.TextSegmenter$BreakPointType) Enum.valueOf(com.yunke.tts.TextSegmenter$BreakPointType, p1));
    }

    public static com.yunke.tts.TextSegmenter$BreakPointType[] values()
    {
        return ((com.yunke.tts.TextSegmenter$BreakPointType[]) com.yunke.tts.TextSegmenter$BreakPointType.$VALUES.clone());
    }
}
