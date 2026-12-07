package com.yunke.tts;
public abstract synthetic class TextSegmenter$c {
    public static final synthetic int[] a;

    static TextSegmenter$c()
    {
        int[] v0_2 = new int[com.yunke.tts.TextSegmenter$SegmentType.values().length];
        com.yunke.tts.TextSegmenter$SegmentType.SENTENCE.ordinal()[int v1_4] = 1;
        com.yunke.tts.TextSegmenter$SegmentType.HALF_SENTENCE.ordinal()[int v1_0] = 2;
        try {
            com.yunke.tts.TextSegmenter$SegmentType.PARAGRAPH.ordinal()[int v1_2] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.tts.TextSegmenter$c.a = v0_2;
        return;
    }
}
