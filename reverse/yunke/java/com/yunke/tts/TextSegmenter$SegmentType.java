package com.yunke.tts;
public final enum class TextSegmenter$SegmentType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.tts.TextSegmenter$SegmentType[] $VALUES;
    public static final enum com.yunke.tts.TextSegmenter$SegmentType HALF_SENTENCE;
    public static final enum com.yunke.tts.TextSegmenter$SegmentType PARAGRAPH;
    public static final enum com.yunke.tts.TextSegmenter$SegmentType SENTENCE;

    private static final synthetic com.yunke.tts.TextSegmenter$SegmentType[] $values()
    {
        return new com.yunke.tts.TextSegmenter$SegmentType[] {com.yunke.tts.TextSegmenter$SegmentType.SENTENCE, com.yunke.tts.TextSegmenter$SegmentType.HALF_SENTENCE, com.yunke.tts.TextSegmenter$SegmentType.PARAGRAPH});
    }

    static TextSegmenter$SegmentType()
    {
        com.yunke.tts.TextSegmenter$SegmentType.SENTENCE = new com.yunke.tts.TextSegmenter$SegmentType("SENTENCE", 0);
        com.yunke.tts.TextSegmenter$SegmentType.HALF_SENTENCE = new com.yunke.tts.TextSegmenter$SegmentType("HALF_SENTENCE", 1);
        com.yunke.tts.TextSegmenter$SegmentType.PARAGRAPH = new com.yunke.tts.TextSegmenter$SegmentType("PARAGRAPH", 2);
        kotlin.enums.a v0_3 = com.yunke.tts.TextSegmenter$SegmentType.$values();
        com.yunke.tts.TextSegmenter$SegmentType.$VALUES = v0_3;
        com.yunke.tts.TextSegmenter$SegmentType.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private TextSegmenter$SegmentType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.tts.TextSegmenter$SegmentType.$ENTRIES;
    }

    public static com.yunke.tts.TextSegmenter$SegmentType valueOf(String p1)
    {
        return ((com.yunke.tts.TextSegmenter$SegmentType) Enum.valueOf(com.yunke.tts.TextSegmenter$SegmentType, p1));
    }

    public static com.yunke.tts.TextSegmenter$SegmentType[] values()
    {
        return ((com.yunke.tts.TextSegmenter$SegmentType[]) com.yunke.tts.TextSegmenter$SegmentType.$VALUES.clone());
    }
}
