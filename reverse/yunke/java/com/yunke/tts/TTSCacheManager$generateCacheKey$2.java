package com.yunke.tts;
final class TTSCacheManager$generateCacheKey$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.tts.TTSCacheManager$generateCacheKey$2 INSTANCE;

    static TTSCacheManager$generateCacheKey$2()
    {
        com.yunke.tts.TTSCacheManager$generateCacheKey$2.INSTANCE = new com.yunke.tts.TTSCacheManager$generateCacheKey$2();
        return;
    }

    public TTSCacheManager$generateCacheKey$2()
    {
        super(1);
        return;
    }

    public final CharSequence invoke(byte p1)
    {
        String v0_3 = String.format("%02x", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(p1)}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "format(...)");
        return v0_3;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((Number) p1).byteValue());
    }
}
